<!-- 科研项目管理 -->
<template>
  <div class="app-container">
    <!-- 顶部统计卡片 -->
    <el-row :gutter="16" class="stat-row">
      <el-col :span="6">
        <div class="stat-card stat-blue">
          <div class="stat-label">项目总数</div>
          <div class="stat-value">{{ stat.total }}</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card stat-green">
          <div class="stat-label">进行中</div>
          <div class="stat-value">{{ stat.running }}</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card stat-gray">
          <div class="stat-label">已结题</div>
          <div class="stat-value">{{ stat.done }}</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card stat-orange">
          <div class="stat-label">总经费（元）</div>
          <div class="stat-value">{{ stat.money.toLocaleString() }}</div>
        </div>
      </el-col>
    </el-row>

    <el-card shadow="always">
      <!-- 查询区 -->
      <el-form :model="queryParams" ref="queryForm" :inline="true" label-width="68px">
        <el-form-item label="项目名称" prop="prjName">
          <el-input
            placeholder="请输入项目名称"
            clearable
            size="small"
            @keyup.enter="handleQuery"
            style="width: 200px"
            v-model="queryParams.prjName"
          />
        </el-form-item>
        <el-form-item label="负责人" prop="manager">
          <el-input
            placeholder="请输入负责人"
            clearable
            size="small"
            @keyup.enter="handleQuery"
            style="width: 200px"
            v-model="queryParams.manager"
          />
        </el-form-item>
        <el-form-item label="项目状态" prop="prjStatus">
          <el-select v-model="queryParams.prjStatus" placeholder="全部状态" clearable size="small" style="width: 160px">
            <el-option v-for="s in statusOptions" :key="s.value" :label="s.label" :value="s.value" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>

      <!-- 操作按钮 -->
      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="onOpenAddModule">新增</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="onTabelRowDel">删除</el-button>
        </el-col>
        <el-col :span="1.5">
          <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport">导出</el-button>
        </el-col>
      </el-row>

      <!-- 数据表格 -->
      <el-table v-loading="loading" :data="tableData" border @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="50" align="center" />
        <el-table-column type="index" label="序号" width="60" align="center" />
        <el-table-column label="项目名称" align="center" prop="PrjName" min-width="140" show-overflow-tooltip />
        <el-table-column label="项目编号" align="center" prop="PrjCode" min-width="110" />
        <el-table-column label="项目类型" align="center" width="100">
          <template #default="scope">
            <el-tag :type="typeTagType(scope.row.PrjType)" disable-transitions>{{ typeFormat(scope.row.PrjType) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="负责人" align="center" prop="Manager" width="90" />
        <el-table-column label="项目经费" align="center" width="120">
          <template #default="scope">
            <span>{{ moneyFormat(scope.row.Money) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="项目状态" align="center" width="90">
          <template #default="scope">
            <el-tag :type="statusTagType(scope.row.PrjStatus)" disable-transitions>{{ statusFormat(scope.row.PrjStatus) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="开始日期" align="center" prop="StartDate" width="110" />
        <el-table-column label="结束日期" align="center" prop="EndDate" width="110" />
        <el-table-column label="操作" align="center" width="180" class-name="small-padding fixed-width">
          <template #default="scope">
            <el-button size="mini" type="text" icon="el-icon-view" @click="onOpenView(scope.row)">查看</el-button>
            <el-button size="mini" type="text" icon="el-icon-edit" @click="onOpenEditModule(scope.row)">修改</el-button>
            <el-button size="mini" type="text" icon="el-icon-delete" @click="onTabelRowDel(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div v-show="total > 0">
        <el-divider></el-divider>
        <el-pagination
          background
          :total="total"
          :current-page="queryParams.pageNum"
          :page-size="queryParams.pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>

    <!-- 新增/修改弹窗 -->
    <EditModule ref="editModuleRef" :title="title" />

    <!-- 详情查看弹窗 -->
    <el-dialog v-model="viewVisible" title="项目详情" width="640px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="项目名称">{{ viewData.PrjName }}</el-descriptions-item>
        <el-descriptions-item label="项目编号">{{ viewData.PrjCode }}</el-descriptions-item>
        <el-descriptions-item label="项目类型">{{ typeFormat(viewData.PrjType) }}</el-descriptions-item>
        <el-descriptions-item label="项目状态">{{ statusFormat(viewData.PrjStatus) }}</el-descriptions-item>
        <el-descriptions-item label="负责人">{{ viewData.Manager }}</el-descriptions-item>
        <el-descriptions-item label="项目经费">{{ moneyFormat(viewData.Money) }}</el-descriptions-item>
        <el-descriptions-item label="开始日期">{{ viewData.StartDate || '-' }}</el-descriptions-item>
        <el-descriptions-item label="结束日期">{{ viewData.EndDate || '-' }}</el-descriptions-item>
        <el-descriptions-item label="项目简介" :span="2">{{ viewData.PrjDesc || '-' }}</el-descriptions-item>
        <el-descriptions-item label="备注" :span="2">{{ viewData.Remark || '-' }}</el-descriptions-item>
      </el-descriptions>
      <template #footer>
        <el-button size="small" @click="viewVisible = false">关 闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script lang="ts">
import { ref, toRefs, reactive, onMounted, getCurrentInstance, onUnmounted } from "vue";
import { ElMessageBox, ElMessage } from "element-plus";
import { listProject, delProject } from "/@/api/research/project";
import EditModule from "./component/editModule.vue";

// 本地字典：项目类型、项目状态
const TYPE_MAP: any = { 1: "国家级", 2: "省部级", 3: "市厅级", 4: "校级", 5: "横向课题" };
const STATUS_MAP: any = { "0": "进行中", "1": "已结题", "2": "已暂停" };

export default {
  name: "researchProject",
  components: { EditModule },
  setup() {
    const { proxy } = getCurrentInstance() as any;
    const editModuleRef = ref();
    const state = reactive({
      loading: true,
      ids: [] as any[],
      single: true,
      multiple: true,
      title: "",
      tableData: [] as any[],
      total: 0,
      // 顶部统计
      stat: { total: 0, running: 0, done: 0, money: 0 },
      // 查询状态下拉
      statusOptions: [
        { value: "0", label: "进行中" },
        { value: "1", label: "已结题" },
        { value: "2", label: "已暂停" },
      ],
      // 详情弹窗
      viewVisible: false,
      viewData: {} as any,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        prjName: undefined,
        manager: undefined,
        prjStatus: undefined,
      },
    });

    // 字典格式化
    const typeFormat = (v: any) => TYPE_MAP[v] || (v == null || v === "" ? "-" : v);
    const statusFormat = (v: any) => STATUS_MAP[v] || (v == null || v === "" ? "-" : v);
    const moneyFormat = (v: any) => (v == null || v === "" ? "-" : "¥" + Number(v).toLocaleString());
    const typeTagType = (v: any) => (["", "danger", "warning", "primary", "success", "info"][v] || "info");
    const statusTagType = (v: any) => (v === "0" ? "success" : v === "1" ? "info" : v === "2" ? "warning" : "info");

    /** 查询列表 */
    const handleQuery = () => {
      state.loading = true;
      listProject(state.queryParams).then((response) => {
        state.tableData = response.data.data;
        state.total = response.data.total;
        state.loading = false;
      }).catch(() => { state.loading = false; });
    };

    /** 加载顶部统计（全量） */
    const loadStats = () => {
      listProject({ pageNum: 1, pageSize: 9999 }).then((response) => {
        const list: any[] = response.data.data || [];
        state.stat.total = response.data.total || list.length;
        state.stat.running = list.filter((i) => i.PrjStatus === "0").length;
        state.stat.done = list.filter((i) => i.PrjStatus === "1").length;
        state.stat.money = list.reduce((s, i) => s + (Number(i.Money) || 0), 0);
      });
    };

    const refresh = () => {
      handleQuery();
      loadStats();
    };

    const resetQuery = () => {
      state.queryParams.prjName = undefined;
      state.queryParams.manager = undefined;
      state.queryParams.prjStatus = undefined;
      state.queryParams.pageNum = 1;
      handleQuery();
    };

    const handleCurrentChange = (val: number) => {
      state.queryParams.pageNum = val;
      handleQuery();
    };
    const handleSizeChange = (val: number) => {
      state.queryParams.pageSize = val;
      handleQuery();
    };

    // 新增
    const onOpenAddModule = () => {
      state.title = "新增科研项目";
      editModuleRef.value.openDialog({});
    };
    // 修改
    const onOpenEditModule = (row: object) => {
      state.title = "修改科研项目";
      editModuleRef.value.openDialog(row);
    };
    // 查看详情
    const onOpenView = (row: any) => {
      state.viewData = row;
      state.viewVisible = true;
    };

    /** 删除 */
    const onTabelRowDel = (row: any) => {
      let ids = row.Id ? [row.Id] : state.ids;
      if (!ids || ids.length === 0) {
        ElMessage.warning("请先选择要删除的项目");
        return;
      }
      ElMessageBox({
        message: '是否确认删除选中的 ' + ids.length + ' 个科研项目?',
        title: "警告",
        showCancelButton: true,
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      }).then(function () {
        return delProject(ids).then(() => {
          refresh();
          ElMessage.success("删除成功");
        });
      }).catch(() => {});
    };

    /** 导出 CSV（全量） */
    const handleExport = () => {
      listProject({ pageNum: 1, pageSize: 9999 }).then((response) => {
        const list: any[] = response.data.data || [];
        const headers = ["项目名称", "项目编号", "项目类型", "负责人", "项目经费", "项目状态", "开始日期", "结束日期"];
        const rows = list.map((i) => [
          i.PrjName, i.PrjCode, typeFormat(i.PrjType), i.Manager,
          i.Money, statusFormat(i.PrjStatus), i.StartDate, i.EndDate,
        ]);
        const csv = [headers, ...rows]
          .map((r) => r.map((c) => `"${c == null ? "" : c}"`).join(","))
          .join("\n");
        const blob = new Blob(["﻿" + csv], { type: "text/csv;charset=utf-8" });
        const link = document.createElement("a");
        link.href = URL.createObjectURL(blob);
        link.download = "科研项目_" + new Date().getTime() + ".csv";
        link.click();
        URL.revokeObjectURL(link.href);
        ElMessage.success("导出成功");
      });
    };

    // 多选
    const handleSelectionChange = (selection: any) => {
      state.ids = selection.map((item: any) => item.Id);
      state.single = selection.length != 1;
      state.multiple = !selection.length;
    };

    onMounted(() => {
      refresh();
      proxy.mittBus.on("onEditPostModule", () => {
        refresh();
      });
    });
    onUnmounted(() => {
      proxy.mittBus.off("onEditPostModule");
    });

    return {
      editModuleRef,
      typeFormat,
      statusFormat,
      moneyFormat,
      typeTagType,
      statusTagType,
      handleSelectionChange,
      handleQuery,
      handleCurrentChange,
      handleSizeChange,
      resetQuery,
      onOpenAddModule,
      onOpenEditModule,
      onOpenView,
      onTabelRowDel,
      handleExport,
      ...toRefs(state),
    };
  },
};
</script>

<style scoped>
.stat-row {
  margin-bottom: 16px;
}
.stat-card {
  border-radius: 8px;
  padding: 18px 20px;
  color: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}
.stat-label {
  font-size: 14px;
  opacity: 0.9;
}
.stat-value {
  font-size: 28px;
  font-weight: 700;
  margin-top: 6px;
}
.stat-blue {
  background: linear-gradient(135deg, #409eff, #66b1ff);
}
.stat-green {
  background: linear-gradient(135deg, #67c23a, #85ce61);
}
.stat-gray {
  background: linear-gradient(135deg, #909399, #a6a9ad);
}
.stat-orange {
  background: linear-gradient(135deg, #e6a23c, #ebb563);
}
</style>
