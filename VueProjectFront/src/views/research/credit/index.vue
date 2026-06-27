<!-- 科研业绩点排行榜：从论文 + 项目自动汇总每位科研人员的业绩点 -->
<template>
  <div class="app-container">
    <!-- 顶部统计卡片 -->
    <el-row :gutter="16" class="stat-row">
      <el-col :span="6">
        <div class="stat-card stat-blue">
          <div class="stat-label">参评人数</div>
          <div class="stat-value">{{ stat.people }}</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card stat-purple">
          <div class="stat-label">总业绩点</div>
          <div class="stat-value">{{ stat.totalPoints }}</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card stat-green">
          <div class="stat-label">论文合计</div>
          <div class="stat-value">{{ stat.papers }}</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card stat-orange">
          <div class="stat-label">项目合计</div>
          <div class="stat-value">{{ stat.projects }}</div>
        </div>
      </el-col>
    </el-row>

    <el-card shadow="always">
      <!-- 查询区 + 计分规则说明 -->
      <el-form :inline="true" label-width="68px">
        <el-form-item label="科研人员">
          <el-input
            placeholder="请输入姓名"
            clearable
            size="small"
            @keyup.enter="handleQuery"
            style="width: 200px"
            v-model="person"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
          <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport">导出</el-button>
          <el-popover placement="bottom" width="320" trigger="click">
            <template #reference>
              <el-button icon="el-icon-question" size="mini">计分规则</el-button>
            </template>
            <div class="rule-pop">
              <p class="rule-title">论文（按级别）</p>
              <p>SCI = 10 ｜ EI = 8 ｜ 核心/CSSCI = 5 ｜ 其它 = 2</p>
              <p class="rule-title">项目（按类型）</p>
              <p>国家级 = 20 ｜ 省部级 = 15 ｜ 市厅级 = 10 ｜ 横向课题 = 8 ｜ 校级 = 5 ｜ 其它 = 2</p>
              <p class="rule-note">总业绩点 = 论文业绩点 + 项目业绩点，按论文作者 / 项目负责人姓名自动归集。</p>
            </div>
          </el-popover>
        </el-form-item>
      </el-form>

      <!-- 排行表格 -->
      <el-table v-loading="loading" :data="tableData" border>
        <el-table-column label="名次" align="center" width="80">
          <template #default="scope">
            <span v-if="scope.row.Rank <= 3" class="medal" :class="'medal-' + scope.row.Rank">{{ scope.row.Rank }}</span>
            <span v-else>{{ scope.row.Rank }}</span>
          </template>
        </el-table-column>
        <el-table-column label="科研人员" align="center" prop="Person" min-width="120" />
        <el-table-column label="论文篇数" align="center" prop="PaperCount" width="100" />
        <el-table-column label="论文业绩点" align="center" prop="PaperPoints" width="110" />
        <el-table-column label="项目个数" align="center" prop="ProjectCount" width="100" />
        <el-table-column label="项目业绩点" align="center" prop="ProjectPoints" width="110" />
        <el-table-column label="总业绩点" align="center" min-width="200">
          <template #default="scope">
            <div class="bar-wrap">
              <div class="bar-track">
                <div class="bar-fill" :style="{ width: barWidth(scope.row.TotalPoints) }"></div>
              </div>
              <span class="bar-num">{{ scope.row.TotalPoints }}</span>
            </div>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script lang="ts">
import { ref, toRefs, reactive, onMounted, onUnmounted, getCurrentInstance } from "vue";
import { ElMessage } from "element-plus";
import { listCredit } from "/@/api/research/credit";

export default {
  name: "researchCredit",
  setup() {
    const { proxy } = getCurrentInstance() as any;
    const state = reactive({
      loading: true,
      person: "",
      tableData: [] as any[],
      maxPoints: 1,
      stat: { people: 0, totalPoints: 0, papers: 0, projects: 0 },
    });

    /** 查询排行榜 */
    const handleQuery = () => {
      state.loading = true;
      listCredit({ person: state.person }).then((response) => {
        const list: any[] = response.data || [];
        state.tableData = list;
        state.maxPoints = Math.max(1, ...list.map((i) => Number(i.TotalPoints) || 0));
        // 统计（基于当前过滤结果）
        state.stat.people = list.length;
        state.stat.totalPoints = list.reduce((s, i) => s + (Number(i.TotalPoints) || 0), 0);
        state.stat.papers = list.reduce((s, i) => s + (Number(i.PaperCount) || 0), 0);
        state.stat.projects = list.reduce((s, i) => s + (Number(i.ProjectCount) || 0), 0);
        state.loading = false;
      }).catch(() => { state.loading = false; });
    };

    const resetQuery = () => {
      state.person = "";
      handleQuery();
    };

    // 进度条宽度：相对最高分
    const barWidth = (v: any) => {
      const pct = Math.round(((Number(v) || 0) / state.maxPoints) * 100);
      return Math.max(pct, 3) + "%";
    };

    /** 导出 CSV */
    const handleExport = () => {
      const headers = ["名次", "科研人员", "论文篇数", "论文业绩点", "项目个数", "项目业绩点", "总业绩点"];
      const rows = state.tableData.map((i) => [
        i.Rank, i.Person, i.PaperCount, i.PaperPoints, i.ProjectCount, i.ProjectPoints, i.TotalPoints,
      ]);
      const csv = [headers, ...rows]
        .map((r) => r.map((c) => `"${c == null ? "" : c}"`).join(","))
        .join("\n");
      const blob = new Blob(["﻿" + csv], { type: "text/csv;charset=utf-8" });
      const link = document.createElement("a");
      link.href = URL.createObjectURL(blob);
      link.download = "科研业绩点排行_" + new Date().getTime() + ".csv";
      link.click();
      URL.revokeObjectURL(link.href);
      ElMessage.success("导出成功");
    };

    onMounted(() => {
      handleQuery();
      // 论文 / 项目变动后回到本页可手动刷新；这里也监听通用刷新事件
      proxy.mittBus.on("onEditPostModule", () => handleQuery());
    });
    onUnmounted(() => {
      proxy.mittBus.off("onEditPostModule");
    });

    return {
      handleQuery,
      resetQuery,
      barWidth,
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
.stat-purple {
  background: linear-gradient(135deg, #8e44ad, #b07cc6);
}
.stat-green {
  background: linear-gradient(135deg, #67c23a, #85ce61);
}
.stat-orange {
  background: linear-gradient(135deg, #e6a23c, #ebb563);
}
/* 前三名奖牌 */
.medal {
  display: inline-block;
  width: 26px;
  height: 26px;
  line-height: 26px;
  border-radius: 50%;
  color: #fff;
  font-weight: 700;
}
.medal-1 {
  background: linear-gradient(135deg, #f6d365, #e6a23c);
}
.medal-2 {
  background: linear-gradient(135deg, #d7d7d7, #a6a9ad);
}
.medal-3 {
  background: linear-gradient(135deg, #e0a370, #cd7f32);
}
/* 业绩点进度条 */
.bar-wrap {
  display: flex;
  align-items: center;
}
.bar-track {
  flex: 1;
  height: 14px;
  background: #f0f2f5;
  border-radius: 7px;
  overflow: hidden;
  margin-right: 8px;
}
.bar-fill {
  height: 100%;
  border-radius: 7px;
  background: linear-gradient(90deg, #409eff, #67c23a);
  transition: width 0.4s;
}
.bar-num {
  min-width: 36px;
  text-align: right;
  font-weight: 700;
  color: #303133;
}
.rule-pop p {
  margin: 4px 0;
  font-size: 13px;
}
.rule-title {
  font-weight: 700;
  color: #409eff;
}
.rule-note {
  color: #909399;
  margin-top: 8px !important;
}
</style>
