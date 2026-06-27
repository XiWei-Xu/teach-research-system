<!-- 科研论文管理 -->
<template>
  <div class="app-container">
    <!-- 顶部统计卡片 -->
    <el-row :gutter="16" class="stat-row">
      <el-col :span="6">
        <div class="stat-card stat-blue">
          <div class="stat-label">论文总数</div>
          <div class="stat-value">{{ stat.total }}</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card stat-red">
          <div class="stat-label">SCI 收录</div>
          <div class="stat-value">{{ stat.sci }}</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card stat-orange">
          <div class="stat-label">EI 收录</div>
          <div class="stat-value">{{ stat.ei }}</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card stat-green">
          <div class="stat-label">核心期刊</div>
          <div class="stat-value">{{ stat.core }}</div>
        </div>
      </el-col>
    </el-row>

    <el-card shadow="always">
      <!-- 查询区 -->
      <el-form :model="queryParams" ref="queryForm" :inline="true" label-width="68px">
        <el-form-item label="论文标题" prop="title">
          <el-input
            placeholder="请输入论文标题"
            clearable
            size="small"
            @keyup.enter="handleQuery"
            style="width: 200px"
            v-model="queryParams.title"
          />
        </el-form-item>
        <el-form-item label="作者" prop="author">
          <el-input
            placeholder="请输入作者"
            clearable
            size="small"
            @keyup.enter="handleQuery"
            style="width: 200px"
            v-model="queryParams.author"
          />
        </el-form-item>
        <el-form-item label="论文级别" prop="level">
          <el-select v-model="queryParams.level" placeholder="全部级别" clearable size="small" style="width: 160px">
            <el-option v-for="s in levelOptions" :key="s" :label="s" :value="s" />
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
        <el-table-column label="论文标题" align="center" prop="Title" min-width="160" show-overflow-tooltip />
        <el-table-column label="作者" align="center" prop="Author" width="100" />
        <el-table-column label="论文类型" align="center" prop="Type" width="110" show-overflow-tooltip />
        <el-table-column label="论文级别" align="center" width="100">
          <template #default="scope">
            <el-tag :type="levelTagType(scope.row.Level)" disable-transitions>{{ levelFormat(scope.row.Level) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="期刊/会议" align="center" prop="Journal" min-width="120" show-overflow-tooltip />
        <el-table-column label="发表日期" align="center" prop="PublishDate" width="110" />
        <el-table-column label="论文编号" align="center" prop="Code" width="110" show-overflow-tooltip />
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
    <el-dialog v-model="viewVisible" title="论文详情" width="640px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="论文标题" :span="2">{{ viewData.Title }}</el-descriptions-item>
        <el-descriptions-item label="作者">{{ viewData.Author }}</el-descriptions-item>
        <el-descriptions-item label="论文编号">{{ viewData.Code || '-' }}</el-descriptions-item>
        <el-descriptions-item label="论文类型">{{ viewData.Type || '-' }}</el-descriptions-item>
        <el-descriptions-item label="论文级别">{{ levelFormat(viewData.Level) }}</el-descriptions-item>
        <el-descriptions-item label="期刊/会议">{{ viewData.Journal || '-' }}</el-descriptions-item>
        <el-descriptions-item label="发表日期">{{ viewData.PublishDate || '-' }}</el-descriptions-item>
        <el-descriptions-item label="收录机构" :span="2">{{ viewData.Orgnization || '-' }}</el-descriptions-item>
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
import { listPaper, delPaper } from "/@/api/research/paper";
import EditModule from "./component/editModule.vue";

export default {
  name: "researchPaper",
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
      stat: { total: 0, sci: 0, ei: 0, core: 0 },
      // 查询级别下拉
      levelOptions: ["SCI", "EI", "中文核心", "CSSCI", "普通"],
      // 详情弹窗
      viewVisible: false,
      viewData: {} as any,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        title: undefined,
        author: undefined,
        level: undefined,
      },
    });

    // 级别格式化与配色：根据级别字符串匹配（兼容历史自由文本数据）
    const levelKind = (v: any): string => {
      if (v == null || v === "") return "";
      const s = String(v).toUpperCase();
      if (s.includes("SCI")) return "SCI";
      if (s.includes("EI")) return "EI";
      if (s.includes("核心") || s.includes("CSSCI") || s.includes("CSCD")) return "核心";
      return "其它";
    };
    const levelFormat = (v: any) => (v == null || v === "" ? "-" : v);
    const levelTagType = (v: any) => {
      const k = levelKind(v);
      return k === "SCI" ? "danger" : k === "EI" ? "warning" : k === "核心" ? "success" : "info";
    };

    /** 查询列表 */
    const handleQuery = () => {
      state.loading = true;
      listPaper(state.queryParams).then((response) => {
        state.tableData = response.data.data;
        state.total = response.data.total;
        state.loading = false;
      }).catch(() => { state.loading = false; });
    };

    /** 加载顶部统计（全量） */
    const loadStats = () => {
      listPaper({ pageNum: 1, pageSize: 9999 }).then((response) => {
        const list: any[] = response.data.data || [];
        state.stat.total = response.data.total || list.length;
        state.stat.sci = list.filter((i) => levelKind(i.Level) === "SCI").length;
        state.stat.ei = list.filter((i) => levelKind(i.Level) === "EI").length;
        state.stat.core = list.filter((i) => levelKind(i.Level) === "核心").length;
      });
    };

    const refresh = () => {
      handleQuery();
      loadStats();
    };

    const resetQuery = () => {
      state.queryParams.title = undefined;
      state.queryParams.author = undefined;
      state.queryParams.level = undefined;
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
      state.title = "新增科研论文";
      editModuleRef.value.openDialog({});
    };
    // 修改
    const onOpenEditModule = (row: object) => {
      state.title = "修改科研论文";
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
        ElMessage.warning("请先选择要删除的论文");
        return;
      }
      ElMessageBox({
        message: '是否确认删除选中的 ' + ids.length + ' 篇科研论文?',
        title: "警告",
        showCancelButton: true,
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      }).then(function () {
        return delPaper(ids).then(() => {
          refresh();
          ElMessage.success("删除成功");
        });
      }).catch(() => {});
    };

    /** 导出 CSV（全量） */
    const handleExport = () => {
      listPaper({ pageNum: 1, pageSize: 9999 }).then((response) => {
        const list: any[] = response.data.data || [];
        const headers = ["论文标题", "作者", "论文类型", "论文级别", "期刊/会议", "发表日期", "论文编号", "收录机构"];
        const rows = list.map((i) => [
          i.Title, i.Author, i.Type, levelFormat(i.Level),
          i.Journal, i.PublishDate, i.Code, i.Orgnization,
        ]);
        const csv = [headers, ...rows]
          .map((r) => r.map((c) => `"${c == null ? "" : c}"`).join(","))
          .join("\n");
        const blob = new Blob(["﻿" + csv], { type: "text/csv;charset=utf-8" });
        const link = document.createElement("a");
        link.href = URL.createObjectURL(blob);
        link.download = "科研论文_" + new Date().getTime() + ".csv";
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
      levelFormat,
      levelTagType,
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
.stat-red {
  background: linear-gradient(135deg, #f56c6c, #f89898);
}
.stat-orange {
  background: linear-gradient(135deg, #e6a23c, #ebb563);
}
.stat-green {
  background: linear-gradient(135deg, #67c23a, #85ce61);
}
</style>
