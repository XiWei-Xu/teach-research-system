import request from '/@/utils/request';

// 查询科研论文列表
export function listPaper(query: any) {
    return request({
        url: '/research/paper/list',
        method: 'get',
        params: query
    });
}

// 查询科研论文详情（编辑回显 / 查看用）
export function getPaper(Id: number) {
    return request({
        url: '/research/paper/detail?Id=' + Id,
        method: 'get'
    });
}

// 新增科研论文
export function addPaper(data: any) {
    return request({
        url: '/research/paper/add',
        method: 'post',
        data: data
    });
}

// 修改科研论文
export function updatePaper(data: any) {
    return request({
        url: '/research/paper/update',
        method: 'post',
        data: data
    });
}

// 删除科研论文（传主键数组）
export function delPaper(ids: any) {
    return request({
        url: '/research/paper/delete',
        method: 'post',
        data: ids
    });
}
