package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.teach.domain.entity.TeachProjectInfo;
import com.ruoyi.teach.service.ITeachProjectInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/research/project")
public class ProjectController extends TeachBaseController {

    private final ITeachProjectInfoService teachProjectInfoService;

    /** 分页列表查询 */
    @GetMapping("/list")
    public AjaxResult list(
            @RequestParam(value = "prjName", required = false) String prjName,
            @RequestParam(value = "manager", required = false) String manager,
            @RequestParam(value = "prjStatus", required = false) String prjStatus,
            @RequestParam(value = "pageNum", required = false) Integer pageNum,
            @RequestParam(value = "pageSize", required = false) Integer pageSize
    ) {
        startPage(pageNum, pageSize);
        return getPagedData(
                teachProjectInfoService.findByConditions(prjName, manager, prjStatus, pageNum, pageSize),
                pageNum,
                pageSize
        );
    }

    /** 查询单条详情（编辑回显 / 查看用） */
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("Id") Integer id) {
        return success(teachProjectInfoService.getById(id));
    }

    /** 新增 */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody TeachProjectInfo project) {
        if (!teachProjectInfoService.checkPrjCodeUnique(project.getPrjCode(), null)) {
            return AjaxResult.error(400, "项目编号已存在，请勿重复");
        }
        return toAjax(teachProjectInfoService.add(project));
    }

    /** 修改 */
    @PostMapping("/update")
    public AjaxResult update(@RequestBody TeachProjectInfo project) {
        if (!teachProjectInfoService.checkPrjCodeUnique(project.getPrjCode(), project.getId())) {
            return AjaxResult.error(400, "项目编号已存在，请勿重复");
        }
        return toAjax(teachProjectInfoService.update(project));
    }

    /** 删除（前端传主键数组） */
    @PostMapping("/delete")
    public AjaxResult delete(@RequestBody Long[] ids) {
        return toAjax(teachProjectInfoService.deleteByIds(ids));
    }

}
