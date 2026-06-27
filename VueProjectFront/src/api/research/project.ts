import request from '/@/utils/request';

// 查询科研项目列表
export function listProject(query: any) {
    return request({
        url: '/research/project/list',
        method: 'get',
        params: query
    });
}

// 查询科研项目详情（编辑回显 / 查看用）
export function getProject(Id: number) {
    return request({
        url: '/research/project/detail?Id=' + Id,
        method: 'get'
    });
}

// 新增科研项目
export function addProject(data: any) {
    return request({
        url: '/research/project/add',
        method: 'post',
        data: data
    });
}

// 修改科研项目
export function updateProject(data: any) {
    return request({
        url: '/research/project/update',
        method: 'post',
        data: data
    });
}

// 删除科研项目（传主键数组）
export function delProject(ids: any) {
    return request({
        url: '/research/project/delete',
        method: 'post',
        data: ids
    });
}
