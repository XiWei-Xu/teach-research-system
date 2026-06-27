<template>
  <div class="system-menu-container">
    <el-dialog v-model="isShowDialog" width="720px">
      <template #title>
        <div style="font-size: large" v-drag="['.system-menu-container .el-dialog', '.system-menu-container .el-dialog__header']">{{ title }}</div>
      </template>
      <el-form
        :model="ruleForm"
        size="small"
        :rules="ruleRules"
        ref="ruleFormRef"
        label-width="90px"
      >
        <el-row :gutter="20">
          <el-col :span="24" class="mb20">
            <el-form-item label="论文标题" prop="Title">
              <el-input v-model="ruleForm.Title" placeholder="请输入论文标题" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="作者" prop="Author">
              <el-input v-model="ruleForm.Author" placeholder="请输入作者" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="论文编号" prop="Code">
              <el-input v-model="ruleForm.Code" placeholder="请输入论文编号（可空）" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="论文类型" prop="Type">
              <el-select v-model="ruleForm.Type" placeholder="请选择/输入类型" filterable allow-create default-first-option style="width: 100%">
                <el-option v-for="t in typeOptions" :key="t" :label="t" :value="t" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="论文级别" prop="Level">
              <el-select v-model="ruleForm.Level" placeholder="请选择/输入级别" filterable allow-create default-first-option style="width: 100%">
                <el-option v-for="l in levelOptions" :key="l" :label="l" :value="l" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="期刊/会议" prop="Journal">
              <el-input v-model="ruleForm.Journal" placeholder="请输入期刊或会议名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="发表日期" prop="PublishDate">
              <el-date-picker v-model="ruleForm.PublishDate" type="date" value-format="YYYY-MM-DD" placeholder="选择发表日期" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="24" class="mb20">
            <el-form-item label="收录机构" prop="Orgnization">
              <el-input v-model="ruleForm.Orgnization" type="textarea" :rows="2" placeholder="请输入收录机构 / 主办单位" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="onCancel" size="small">取 消</el-button>
          <el-button type="primary" @click="onSubmit" size="small">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script lang="ts">
import { reactive, toRefs, ref, unref, getCurrentInstance } from "vue";
import { updatePaper, addPaper } from "/@/api/research/paper";
import { ElMessage } from "element-plus";

export default {
  name: "editPaper",
  props: {
    // 弹窗标题
    title: {
      type: String,
      default: () => "",
    },
  },
  setup() {
    const { proxy } = getCurrentInstance() as any;
    const ruleFormRef = ref<HTMLElement | null>(null);
    const state = reactive({
      // 是否显示弹出层
      isShowDialog: false,
      // 科研论文对象
      ruleForm: {
        Id: 0,
        Title: "",
        Author: "",
        Type: "",
        Code: "",
        PublishDate: "",
        Journal: "",
        Orgnization: "",
        Level: "",
      },
      // 论文类型下拉（本地字典，可自定义输入）
      typeOptions: ["期刊论文", "会议论文", "学位论文", "专著", "专利"],
      // 论文级别下拉（本地字典，可自定义输入）
      levelOptions: ["SCI", "EI", "中文核心", "CSSCI", "普通"],
      // 表单校验
      ruleRules: {
        Title: [{ required: true, message: "论文标题不能为空", trigger: "blur" }],
        Author: [{ required: true, message: "作者不能为空", trigger: "blur" }],
      },
    });

    // 打开弹窗
    const openDialog = (row: any) => {
      if (row && row.Id && row.Id != undefined && row.Id != "") {
        // 逐字段复制一份独立副本，避免表单 v-model 直接污染表格里的行对象（引用污染坑）
        state.ruleForm = {
          Id: row.Id,
          Title: row.Title,
          Author: row.Author,
          Type: row.Type,
          Code: row.Code,
          PublishDate: row.PublishDate,
          Journal: row.Journal,
          Orgnization: row.Orgnization,
          Level: row.Level,
        };
      } else {
        initForm();
      }
      state.isShowDialog = true;
    };

    // 关闭弹窗（通知列表刷新）
    const closeDialog = (row?: object) => {
      proxy.mittBus.emit("onEditPostModule", row);
      state.isShowDialog = false;
    };
    // 取消
    const onCancel = () => {
      closeDialog();
    };

    // 保存
    const onSubmit = () => {
      const formWrap = unref(ruleFormRef) as any;
      if (!formWrap) return;
      formWrap.validate((valid: boolean) => {
        if (!valid) return;
        // 空日期转 null，避免后端把 "" 解析成日期报错
        const payload: any = { ...state.ruleForm };
        if (!payload.PublishDate) payload.PublishDate = null;

        if (payload.Id != undefined && payload.Id != 0) {
          updatePaper(payload)
            .then(() => {
              ElMessage.success("修改成功");
              closeDialog(payload);
            })
            .catch(() => {}); // 论文编号重复等后端 400 已弹提示，这里兜底，弹窗保持打开可改
        } else {
          addPaper(payload)
            .then(() => {
              ElMessage.success("新增成功");
              closeDialog(payload);
            })
            .catch(() => {});
        }
      });
    };

    // 表单初始化
    const initForm = () => {
      state.ruleForm.Id = 0;
      state.ruleForm.Title = "";
      state.ruleForm.Author = "";
      state.ruleForm.Type = "";
      state.ruleForm.Code = "";
      state.ruleForm.PublishDate = "";
      state.ruleForm.Journal = "";
      state.ruleForm.Orgnization = "";
      state.ruleForm.Level = "";
    };

    return {
      ruleFormRef,
      openDialog,
      closeDialog,
      onCancel,
      initForm,
      onSubmit,
      ...toRefs(state),
    };
  },
};
</script>
