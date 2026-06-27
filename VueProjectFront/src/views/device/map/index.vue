<!-- 地图模式：报警器点位的热力图 / 标记切换展示 -->
<template>
  <div class="app-container">
    <el-card shadow="always">
      <div class="map-toolbar">
        <span class="map-title">报警器地图模式</span>
        <el-radio-group v-model="mode" size="small" @change="applyMode">
          <el-radio-button label="heat">热力图</el-radio-button>
          <el-radio-button label="mark">标记点</el-radio-button>
        </el-radio-group>
        <el-tag type="info" effect="plain">点位总数：{{ points.length }}</el-tag>
        <el-button size="mini" icon="el-icon-refresh" @click="loadData" :loading="loading" style="margin-left: auto">刷新</el-button>
      </div>

      <div v-show="!errorMsg" id="mode-map" class="map-box"></div>

      <div v-if="errorMsg" class="map-tip">
        <p class="tip-main">{{ errorMsg }}</p>
        <p class="tip-sub">请到 <b>src/utils/amap.ts</b> 填入高德 Web 端 Key 后刷新页面。</p>
      </div>
    </el-card>
  </div>
</template>

<script lang="ts">
import { reactive, toRefs, onMounted, onUnmounted } from "vue";
import { listLocation } from "/@/api/device/location";
import { loadAMap } from "/@/utils/amap";

export default {
  name: "deviceMap",
  setup() {
    const state = reactive({
      loading: false,
      errorMsg: "",
      mode: "heat",
      points: [] as any[],
    });

    let map: any = null;
    let AMap: any = null;
    let heatmap: any = null;
    let markers: any[] = [];

    // 有效经纬度点
    const validPoints = () =>
      state.points
        .map((p) => ({ lng: Number(p.Lon), lat: Number(p.Lat), code: p.DeviceCode }))
        .filter((p) => p.lng && p.lat);

    // 应用当前模式（热力图 / 标记点）
    const applyMode = () => {
      if (!map || !AMap) return;
      const pts = validPoints();

      // 清理标记
      if (markers.length) {
        map.remove(markers);
        markers = [];
      }
      // 清理热力图
      if (heatmap) {
        heatmap.setMap(null);
        heatmap = null;
      }

      if (state.mode === "heat") {
        heatmap = new AMap.HeatMap(map, { radius: 40, opacity: [0, 0.85] });
        heatmap.setDataSet({
          data: pts.map((p) => ({ lng: p.lng, lat: p.lat, count: 5 })),
          max: 8,
        });
      } else {
        pts.forEach((p) => {
          const m = new AMap.Marker({ position: [p.lng, p.lat], title: p.code || "报警器" });
          markers.push(m);
        });
        map.add(markers);
      }
      if (pts.length) {
        map.setFitView();
      }
    };

    const initMap = () => {
      loadAMap()
        .then((amap) => {
          AMap = amap;
          if (!map) {
            map = new AMap.Map("mode-map", {
              zoom: 13,
              center: [120.2, 30.25],
            });
            map.addControl(new AMap.ToolBar());
            map.addControl(new AMap.Scale());
          }
          applyMode();
        })
        .catch((e) => {
          state.errorMsg =
            e && e.message === "NO_KEY" ? "尚未配置高德地图 Key" : "高德地图加载失败";
        });
    };

    const loadData = () => {
      state.loading = true;
      listLocation()
        .then((res) => {
          state.points = res.data || [];
          state.loading = false;
          initMap();
        })
        .catch(() => {
          state.loading = false;
        });
    };

    onMounted(() => {
      loadData();
    });
    onUnmounted(() => {
      if (map) {
        map.destroy();
        map = null;
      }
    });

    return { applyMode, loadData, ...toRefs(state) };
  },
};
</script>

<style scoped>
.map-toolbar {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 12px;
}
.map-title {
  font-size: 16px;
  font-weight: 700;
}
.map-box {
  width: 100%;
  height: 600px;
  border-radius: 6px;
  overflow: hidden;
}
.map-tip {
  height: 600px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  background: #fafafa;
  border-radius: 6px;
}
.tip-main {
  font-size: 16px;
  color: #e6a23c;
  margin-top: 12px;
}
.tip-sub {
  font-size: 13px;
  color: #909399;
}
</style>
