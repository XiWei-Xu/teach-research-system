<!-- 报警器地图：把 falldown_location 的报警器点位标在高德地图上 -->
<template>
  <div class="app-container">
    <el-card shadow="always">
      <div class="map-toolbar">
        <span class="map-title">报警器分布地图</span>
        <el-tag type="info" effect="plain">点位总数：{{ points.length }}</el-tag>
        <el-button size="mini" icon="el-icon-refresh" @click="loadData" :loading="loading" style="margin-left: auto">刷新</el-button>
      </div>

      <!-- 地图容器 -->
      <div v-show="!errorMsg" id="alarm-map" class="map-box"></div>

      <!-- 未配置 key / 加载失败 的友好提示 -->
      <div v-if="errorMsg" class="map-tip">
        <el-icon style="font-size: 40px; color: #e6a23c"><i class="el-icon-warning-outline" /></el-icon>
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
  name: "deviceAlarmMap",
  setup() {
    const state = reactive({
      loading: false,
      errorMsg: "",
      points: [] as any[],
    });

    let map: any = null;
    let AMap: any = null;
    let markers: any[] = [];

    const STATUS_TEXT: any = { "1": "报警", "0": "正常" };

    // 渲染标记点
    const renderMarkers = () => {
      if (!map || !AMap) return;
      // 清除旧标记
      if (markers.length) {
        map.remove(markers);
        markers = [];
      }
      const positions: any[] = [];
      state.points.forEach((p) => {
        const lng = Number(p.Lon);
        const lat = Number(p.Lat);
        if (!lng || !lat) return;
        const isAlarm = p.Status === "1";
        const marker = new AMap.Marker({
          position: [lng, lat],
          title: p.DeviceCode || "报警器",
        });
        const status = STATUS_TEXT[p.Status] || "正常";
        marker.on("click", () => {
          const info = new AMap.InfoWindow({
            content:
              '<div style="padding:4px 8px;line-height:1.8">' +
              '<b>' + (p.DeviceCode || "报警器") + '</b><br/>' +
              '状态：<span style="color:' + (isAlarm ? "#f56c6c" : "#67c23a") + '">' + status + '</span><br/>' +
              '经度：' + lng + '<br/>纬度：' + lat +
              (p.Remark ? '<br/>备注：' + p.Remark : '') +
              '</div>',
            offset: new AMap.Pixel(0, -30),
          });
          info.open(map, [lng, lat]);
        });
        markers.push(marker);
        positions.push([lng, lat]);
      });
      map.add(markers);
      if (positions.length) {
        map.setFitView(markers);
      }
    };

    // 初始化地图
    const initMap = () => {
      loadAMap()
        .then((amap) => {
          AMap = amap;
          if (!map) {
            map = new AMap.Map("alarm-map", {
              zoom: 13,
              center: [120.2, 30.25], // 默认杭州，加载点位后会自动 fitView
            });
            map.addControl(new AMap.ToolBar());
            map.addControl(new AMap.Scale());
          }
          renderMarkers();
        })
        .catch((e) => {
          state.errorMsg =
            e && e.message === "NO_KEY" ? "尚未配置高德地图 Key" : "高德地图加载失败";
        });
    };

    // 拉取点位数据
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

    return { loadData, ...toRefs(state) };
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
