import request from '/@/utils/request';

// 查询科研业绩点排行榜（可按姓名模糊过滤）
export function listCredit(query: any) {
    return request({
        url: '/research/credit/list',
        method: 'get',
        params: query
    });
}
