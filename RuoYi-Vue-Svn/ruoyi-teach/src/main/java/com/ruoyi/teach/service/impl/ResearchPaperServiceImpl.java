package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.ResearchPaper;
import com.ruoyi.teach.mapper.ResearchPaperMapper;
import com.ruoyi.teach.service.IResearchPaperService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ResearchPaperServiceImpl implements IResearchPaperService {

    private final ResearchPaperMapper researchPaperMapper;

    @Override
    public List<ResearchPaper> findByConditions(String title, String author, String level, Integer pageNum, Integer pageSize) {
        if (pageNum == null || pageSize == null) {
            return Collections.emptyList();
        }
        return researchPaperMapper.findByConditions(title, author, level, pageNum, pageSize);
    }

    @Override
    public List<ResearchPaper> listAll() {
        return researchPaperMapper.selectAll();
    }

    @Override
    public ResearchPaper getById(Integer id) {
        return researchPaperMapper.selectPaperById(id);
    }

    @Override
    public int add(ResearchPaper paper) {
        paper.setCreateTime(new Date());
        return researchPaperMapper.insertPaper(paper);
    }

    @Override
    public int update(ResearchPaper paper) {
        paper.setUpdateTime(new Date());
        return researchPaperMapper.updatePaper(paper);
    }

    @Override
    public int deleteByIds(Long[] ids) {
        return researchPaperMapper.deletePaperByIds(ids);
    }

    @Override
    public boolean checkCodeUnique(String code, Integer excludeId) {
        // 论文编号允许为空，为空时不做唯一约束
        if (code == null || code.trim().isEmpty()) {
            return true;
        }
        return researchPaperMapper.countByCode(code, excludeId) == 0;
    }
}
