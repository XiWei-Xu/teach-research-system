import request from '/@/utils/request';

// 查询全部报警器点位（地图标点 / 热力图用）
export function listLocation() {
    return request({
        url: '/device/location/list',
        method: 'get'
    });
}
