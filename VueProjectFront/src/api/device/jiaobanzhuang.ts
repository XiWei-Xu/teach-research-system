import request from '/@/utils/request';

// 查询搅拌桩列表
export function listPile(query: any) {
    return request({
        url: '/device/jiaobanzhuang/list',
        method: 'get',
        params: query
    });
}

// 查询搅拌桩详情（编辑回显 / 查看用）
export function getPile(Id: number) {
    return request({
        url: '/device/jiaobanzhuang/detail?Id=' + Id,
        method: 'get'
    });
}

// 新增搅拌桩
export function addPile(data: any) {
    return request({
        url: '/device/jiaobanzhuang/add',
        method: 'post',
        data: data
    });
}

// 修改搅拌桩
export function updatePile(data: any) {
    return request({
        url: '/device/jiaobanzhuang/update',
        method: 'post',
        data: data
    });
}

// 删除搅拌桩（传主键数组）
export function delPile(ids: any) {
    return request({
        url: '/device/jiaobanzhuang/delete',
        method: 'post',
        data: ids
    });
}
