<template>
  <div class="system-menu-container">
    <el-dialog v-model="isShowDialog" width="769px">
      <template #title>
        <div style="font-size: large" v-drag="['.system-menu-container .el-dialog', '.system-menu-container .el-dialog__header']">{{title}}</div>
      </template>
      <el-form
        :model="ruleForm"
        size="small"
        :rules="ruleRules"
        ref="ruleFormRef"
        label-width="80px"
      >
        <el-row :gutter="35">
          <el-col :span="24" class="mb20">
            <el-form-item label="名称" prop="Name">
              <el-input
                v-model="ruleForm.Name"
                placeholder="请输入名称"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8" class="mb20">
            <el-form-item label="亮度" prop="Brightness">
              <el-input-number
                v-model="ruleForm.Brightness"
                :precision="2"
                :step="0.1"
                controls-position="right"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8" class="mb20">
            <el-form-item label="红绿" prop="RedGreen">
              <el-input-number
                v-model="ruleForm.RedGreen"
                :precision="2"
                :step="0.1"
                controls-position="right"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8" class="mb20">
            <el-form-item label="黄蓝" prop="YellowBlue">
              <el-input-number
                v-model="ruleForm.YellowBlue"
                :precision="2"
                :step="0.1"
                controls-position="right"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24" class="mb20">
            <el-form-item label="图片" prop="Image">
              <el-input
                v-model="ruleForm.Image"
                type="textarea"
                :rows="3"
                placeholder="粘贴图片 base64（可带 data:image 前缀，也可纯 base64）"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24" class="mb20" v-if="ruleForm.Image">
            <el-form-item label="预览">
              <el-image
                style="width: 120px; height: 120px"
                :src="toImageSrc(ruleForm.Image)"
                fit="cover"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="onCancel" size="small">取 消</el-button>
          <el-button type="primary" @click="onSubmit" size="small"
            >确 定</el-button
          >
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script lang="ts">
import { reactive, toRefs, ref, unref, getCurrentInstance } from "vue";
import { updateRawData, addRawData } from "/@/api/radardata/rawdata";
import { toImageSrc } from "/@/api/radardata/rawdata.helper";
import { ElMessage } from "element-plus";

export default {
  name: "editRawData",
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
      ruleForm: {
        Id: 0,
        Name: "",
        Brightness: 0,
        RedGreen: 0,
        YellowBlue: 0,
        Image: "",
      },
      ruleRules: {
        Name: [
          { required: true, message: "名称不能为空", trigger: "blur" }
        ],
      },
    });
    // 打开弹窗
    const openDialog = (row: any) => {
      if (row.Id && row.Id != undefined && row.Id != "") {
        // 用独立副本，避免表单 v-model 污染表格里的行对象
        state.ruleForm = {
          Id: row.Id,
          Name: row.Name,
          Brightness: row.Brightness,
          RedGreen: row.RedGreen,
          YellowBlue: row.YellowBlue,
          Image: row.Image,
        };
      } else {
        initForm();
      }
      state.isShowDialog = true;
    };

    // 关闭弹窗
    const closeDialog = () => {
      proxy.mittBus.emit("onEditRawDataModule");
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
        if (valid) {
          if (state.ruleForm.Id != undefined && state.ruleForm.Id != 0) {
            updateRawData(state.ruleForm).then(() => {
              ElMessage.success("修改成功");
              closeDialog();
            }).catch(() => {});
          } else {
            addRawData(state.ruleForm).then(() => {
              ElMessage.success("新增成功");
              closeDialog();
            }).catch(() => {});
          }
        }
      });
    };
    // 表单初始化
    const initForm = () => {
      state.ruleForm.Id = 0;
      state.ruleForm.Name = "";
      state.ruleForm.Brightness = 0;
      state.ruleForm.RedGreen = 0;
      state.ruleForm.YellowBlue = 0;
      state.ruleForm.Image = "";
    };

    return {
      ruleFormRef,
      toImageSrc,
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
