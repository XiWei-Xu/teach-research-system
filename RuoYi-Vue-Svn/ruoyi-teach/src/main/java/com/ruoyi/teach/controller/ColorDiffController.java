package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.teach.domain.entity.ColorDiff;
import com.ruoyi.teach.service.IColorDiffService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 原始数据（color_diff）管理
 * 路由前缀 /radardata/rawdata，与菜单权限 radarData:rawData:* 对应
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/radardata/rawdata")
public class ColorDiffController extends TeachBaseController {

    private final IColorDiffService colorDiffService;

    @GetMapping("/list")
    public AjaxResult list(
            @RequestParam(value = "Name", required = false) String name,
            @RequestParam(value = "pageNum", required = false) Integer pageNum,
            @RequestParam(value = "pageSize", required = false) Integer pageSize
    ) {
        startPage(pageNum, pageSize);
        return getPagedData(
                colorDiffService.findByConditions(name, pageNum, pageSize),
                pageNum,
                pageSize
        );
    }

    /** 查询单条详情（编辑回显用） */
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("Id") Long id) {
        return success(colorDiffService.getById(id));
    }

    /** 新增 */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody ColorDiff colorDiff) {
        return toAjax(colorDiffService.add(colorDiff));
    }

    /** 修改 */
    @PostMapping("/update")
    public AjaxResult update(@RequestBody ColorDiff colorDiff) {
        return toAjax(colorDiffService.update(colorDiff));
    }

    /** 删除（前端传主键数组） */
    @PostMapping("/delete")
    public AjaxResult delete(@RequestBody Long[] ids) {
        return toAjax(colorDiffService.deleteByIds(ids));
    }

}
