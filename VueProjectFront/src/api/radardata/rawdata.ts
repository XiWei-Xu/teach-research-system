import request from '/@/utils/request';

// 查询原始数据列表
export function listRawData(query: any) {
	return request({
		url: '/radardata/rawdata/list',
		method: 'get',
		params: query
	})
}

// 查询原始数据详情
export function getRawData(Id: number) {
	return request({
		url: '/radardata/rawdata/detail?Id=' + Id,
		method: 'get'
	})
}

// 新增原始数据
export function addRawData(data: any) {
	return request({
		url: '/radardata/rawdata/add',
		method: 'post',
		data: data
	})
}

// 修改原始数据
export function updateRawData(data: any) {
	return request({
		url: '/radardata/rawdata/update',
		method: 'post',
		data: data
	})
}

// 删除原始数据
export function delRawData(Ids: any) {
	return request({
		url: '/radardata/rawdata/delete',
		method: 'post',
		data: Ids
	})
}
