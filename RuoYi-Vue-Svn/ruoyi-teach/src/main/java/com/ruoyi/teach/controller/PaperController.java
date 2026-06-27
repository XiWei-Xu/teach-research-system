package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.teach.domain.entity.ResearchPaper;
import com.ruoyi.teach.service.IResearchPaperService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/research/paper")
public class PaperController extends TeachBaseController {

    private final IResearchPaperService researchPaperService;

    /** 分页列表查询 */
    @GetMapping("/list")
    public AjaxResult list(
            @RequestParam(value = "title", required = false) String title,
            @RequestParam(value = "author", required = false) String author,
            @RequestParam(value = "level", required = false) String level,
            @RequestParam(value = "pageNum", required = false) Integer pageNum,
            @RequestParam(value = "pageSize", required = false) Integer pageSize
    ) {
        startPage(pageNum, pageSize);
        return getPagedData(
                researchPaperService.findByConditions(title, author, level, pageNum, pageSize),
                pageNum,
                pageSize
        );
    }

    /** 查询单条详情（编辑回显 / 查看用） */
    @GetMapping("/detail")
    public AjaxResult detail(@RequestParam("Id") Integer id) {
        return success(researchPaperService.getById(id));
    }

    /** 新增 */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody ResearchPaper paper) {
        if (!researchPaperService.checkCodeUnique(paper.getCode(), null)) {
            return AjaxResult.error(400, "论文编号已存在，请勿重复");
        }
        return toAjax(researchPaperService.add(paper));
    }

    /** 修改 */
    @PostMapping("/update")
    public AjaxResult update(@RequestBody ResearchPaper paper) {
        if (!researchPaperService.checkCodeUnique(paper.getCode(), paper.getId())) {
            return AjaxResult.error(400, "论文编号已存在，请勿重复");
        }
        return toAjax(researchPaperService.update(paper));
    }

    /** 删除（前端传主键数组） */
    @PostMapping("/delete")
    public AjaxResult delete(@RequestBody Long[] ids) {
        return toAjax(researchPaperService.deleteByIds(ids));
    }

}
