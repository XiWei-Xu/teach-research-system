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
            <el-form-item label="桩号" prop="PileNo">
              <el-input v-model="ruleForm.PileNo" placeholder="请输入桩号" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="施工位置" prop="Location">
              <el-input v-model="ruleForm.Location" placeholder="请输入施工位置/区域" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="桩深(m)" prop="Depth">
              <el-input-number v-model="ruleForm.Depth" :min="0" :precision="2" :step="0.5" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="桩径(mm)" prop="Diameter">
              <el-input-number v-model="ruleForm.Diameter" :min="0" :step="50" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="水泥用量(kg)" prop="CementUsage">
              <el-input-number v-model="ruleForm.CementUsage" :min="0" :precision="2" :step="50" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="状态" prop="Status">
              <el-select v-model="ruleForm.Status" placeholder="请选择状态" style="width: 100%">
                <el-option v-for="s in statusOptions" :key="s.value" :label="s.label" :value="s.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="施工人员" prop="Constructor">
              <el-input v-model="ruleForm.Constructor" placeholder="请输入施工人员" />
            </el-form-item>
          </el-col>
          <el-col :span="12" class="mb20">
            <el-form-item label="施工日期" prop="ConstructDate">
              <el-date-picker v-model="ruleForm.ConstructDate" type="date" value-format="YYYY-MM-DD" placeholder="选择施工日期" style="width: 100%" />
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
import { updatePile, addPile } from "/@/api/device/jiaobanzhuang";
import { ElMessage } from "element-plus";

export default {
  name: "editPile",
  props: {
    title: {
      type: String,
      default: () => "",
    },
  },
  setup() {
    const { proxy } = getCurrentInstance() as any;
    const ruleFormRef = ref<HTMLElement | null>(null);
    const state = reactive({
      isShowDialog: false,
      // 搅拌桩对象
      ruleForm: {
        Id: 0,
        PileNo: "",
        Location: "",
        Depth: 0 as any,
        Diameter: 0 as any,
        CementUsage: 0 as any,
        Status: "0",
        Constructor: "",
        ConstructDate: "",
        Remark: "",
      },
      // 状态下拉（本地字典）
      statusOptions: [
        { value: "0", label: "待施工" },
        { value: "1", label: "施工中" },
        { value: "2", label: "已完成" },
      ],
      ruleRules: {
        PileNo: [{ required: true, message: "桩号不能为空", trigger: "blur" }],
      },
    });

    // 打开弹窗
    const openDialog = (row: any) => {
      if (row && row.Id && row.Id != undefined && row.Id != "") {
        // 逐字段复制独立副本，避免引用污染表格行对象
        state.ruleForm = {
          Id: row.Id,
          PileNo: row.PileNo,
          Location: row.Location,
          Depth: row.Depth,
          Diameter: row.Diameter,
          CementUsage: row.CementUsage,
          Status: row.Status,
          Constructor: row.Constructor,
          ConstructDate: row.ConstructDate,
          Remark: row.Remark,
        };
      } else {
        initForm();
      }
      state.isShowDialog = true;
    };

    const closeDialog = (row?: object) => {
      proxy.mittBus.emit("onEditPostModule", row);
      state.isShowDialog = false;
    };
    const onCancel = () => {
      closeDialog();
    };

    // 保存
    const onSubmit = () => {
      const formWrap = unref(ruleFormRef) as any;
      if (!formWrap) return;
      formWrap.validate((valid: boolean) => {
        if (!valid) return;
        const payload: any = { ...state.ruleForm };
        if (!payload.ConstructDate) payload.ConstructDate = null;

        if (payload.Id != undefined && payload.Id != 0) {
          updatePile(payload)
            .then(() => {
              ElMessage.success("修改成功");
              closeDialog(payload);
            })
            .catch(() => {}); // 桩号重复等后端 400 已弹提示，这里兜底
        } else {
          addPile(payload)
            .then(() => {
              ElMessage.success("新增成功");
              closeDialog(payload);
            })
            .catch(() => {});
        }
      });
    };

    const initForm = () => {
      state.ruleForm.Id = 0;
      state.ruleForm.PileNo = "";
      state.ruleForm.Location = "";
      state.ruleForm.Depth = 0;
      state.ruleForm.Diameter = 0;
      state.ruleForm.CementUsage = 0;
      state.ruleForm.Status = "0";
      state.ruleForm.Constructor = "";
      state.ruleForm.ConstructDate = "";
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
