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
          <el-col :span="12" class="mb20">
            <el-form-item label="项目名称" prop="PrjName">
              <el-input v-model="ruleForm.PrjName" placeholder="请输入项目名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="项目编号" prop="PrjCode">
              <el-input v-model="ruleForm.PrjCode" placeholder="请输入项目编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="项目类型" prop="PrjType">
              <el-select v-model="ruleForm.PrjType" placeholder="请选择项目类型" style="width: 100%">
                <el-option v-for="t in typeOptions" :key="t.value" :label="t.label" :value="t.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="项目状态" prop="PrjStatus">
              <el-select v-model="ruleForm.PrjStatus" placeholder="请选择项目状态" style="width: 100%">
                <el-option v-for="s in statusOptions" :key="s.value" :label="s.label" :value="s.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="负责人" prop="Manager">
              <el-input v-model="ruleForm.Manager" placeholder="请输入负责人" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="项目经费" prop="Money">
              <el-input-number v-model="ruleForm.Money" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="开始日期" prop="StartDate">
              <el-date-picker v-model="ruleForm.StartDate" type="date" value-format="YYYY-MM-DD" placeholder="选择开始日期" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="结束日期" prop="EndDate">
              <el-date-picker v-model="ruleForm.EndDate" type="date" value-format="YYYY-MM-DD" placeholder="选择结束日期" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="24" class="mb20">
            <el-form-item label="项目简介" prop="PrjDesc">
              <el-input v-model="ruleForm.PrjDesc" type="textarea" :rows="2" placeholder="请输入项目简介" />
            </el-form-item>
          </el-col>
          <el-col :span="24" class="mb20">
            <el-form-item label="备注" prop="Remark">
              <el-input v-model="ruleForm.Remark" type="textarea" :rows="2" placeholder="请输入备注" />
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
import { updateProject, addProject } from "/@/api/research/project";
import { ElMessage } from "element-plus";

export default {
  name: "editProject",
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
      // 科研项目对象
      ruleForm: {
        Id: 0,
        PrjName: "",
        PrjCode: "",
        PrjType: undefined as any,
        PrjStatus: "0",
        PrjDesc: "",
        StartDate: "",
        EndDate: "",
        Manager: "",
        Money: 0 as any,
        Remark: "",
      },
      // 项目类型下拉（本地字典）
      typeOptions: [
        { value: 1, label: "国家级" },
        { value: 2, label: "省部级" },
        { value: 3, label: "市厅级" },
        { value: 4, label: "校级" },
        { value: 5, label: "横向课题" },
      ],
      // 项目状态下拉（本地字典）
      statusOptions: [
        { value: "0", label: "进行中" },
        { value: "1", label: "已结题" },
        { value: "2", label: "已暂停" },
      ],
      // 表单校验
      ruleRules: {
        PrjName: [{ required: true, message: "项目名称不能为空", trigger: "blur" }],
        PrjCode: [{ required: true, message: "项目编号不能为空", trigger: "blur" }],
        Manager: [{ required: true, message: "负责人不能为空", trigger: "blur" }],
      },
    });

    // 打开弹窗
    const openDialog = (row: any) => {
      if (row && row.Id && row.Id != undefined && row.Id != "") {
        // 逐字段复制一份独立副本，避免表单 v-model 直接污染表格里的行对象（引用污染坑）
        state.ruleForm = {
          Id: row.Id,
          PrjName: row.PrjName,
          PrjCode: row.PrjCode,
          PrjType: row.PrjType,
          PrjStatus: row.PrjStatus,
          PrjDesc: row.PrjDesc,
          StartDate: row.StartDate,
          EndDate: row.EndDate,
          Manager: row.Manager,
          Money: row.Money,
          Remark: row.Remark,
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
        if (!payload.StartDate) payload.StartDate = null;
        if (!payload.EndDate) payload.EndDate = null;

        if (payload.Id != undefined && payload.Id != 0) {
          updateProject(payload)
            .then(() => {
              ElMessage.success("修改成功");
              closeDialog(payload);
            })
            .catch(() => {}); // 项目编号重复等后端 400 已弹提示，这里兜底，弹窗保持打开可改
        } else {
          addProject(payload)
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
      state.ruleForm.PrjName = "";
      state.ruleForm.PrjCode = "";
      state.ruleForm.PrjType = undefined;
      state.ruleForm.PrjStatus = "0";
      state.ruleForm.PrjDesc = "";
      state.ruleForm.StartDate = "";
      state.ruleForm.EndDate = "";
      state.ruleForm.Manager = "";
      state.ruleForm.Money = 0;
      state.ruleForm.Remark = "";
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
