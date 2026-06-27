package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.dto.vo.ResearchCreditVo;
import com.ruoyi.teach.domain.entity.ResearchPaper;
import com.ruoyi.teach.domain.entity.TeachProjectInfo;
import com.ruoyi.teach.mapper.ResearchPaperMapper;
import com.ruoyi.teach.mapper.TeachProjectInfoMapper;
import com.ruoyi.teach.service.IResearchCreditService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ResearchCreditServiceImpl implements IResearchCreditService {

    private final ResearchPaperMapper researchPaperMapper;
    private final TeachProjectInfoMapper teachProjectInfoMapper;

    @Override
    public List<ResearchCreditVo> rank(String person) {
        // 以姓名为 key 聚合，LinkedHashMap 仅为稳定遍历，最终会重新排序
        Map<String, ResearchCreditVo> map = new LinkedHashMap<>();

        // 1) 论文按作者累加
        for (ResearchPaper p : researchPaperMapper.selectAll()) {
            String name = trim(p.getAuthor());
            if (name == null) {
                continue;
            }
            ResearchCreditVo vo = obtain(map, name);
            vo.setPaperCount(vo.getPaperCount() + 1);
            vo.setPaperPoints(vo.getPaperPoints() + paperPoints(p.getLevel()));
        }

        // 2) 项目按负责人累加
        for (TeachProjectInfo prj : teachProjectInfoMapper.selectAll()) {
            String name = trim(prj.getManager());
            if (name == null) {
                continue;
            }
            ResearchCreditVo vo = obtain(map, name);
            vo.setProjectCount(vo.getProjectCount() + 1);
            vo.setProjectPoints(vo.getProjectPoints() + projectPoints(prj.getPrjType()));
        }

        // 3) 汇总、可选模糊过滤、排序、填名次
        List<ResearchCreditVo> list = new ArrayList<>();
        String keyword = trim(person);
        for (ResearchCreditVo vo : map.values()) {
            vo.setTotalPoints(vo.getPaperPoints() + vo.getProjectPoints());
            if (keyword == null || vo.getPerson().contains(keyword)) {
                list.add(vo);
            }
        }
        list.sort(Comparator.comparingInt(ResearchCreditVo::getTotalPoints).reversed());
        for (int i = 0; i < list.size(); i++) {
            list.get(i).setRank(i + 1);
        }
        return list;
    }

    private ResearchCreditVo obtain(Map<String, ResearchCreditVo> map, String name) {
        return map.computeIfAbsent(name, k -> {
            ResearchCreditVo vo = new ResearchCreditVo();
            vo.setPerson(k);
            return vo;
        });
    }

    /** 论文业绩点：按级别。SCI=10，EI=8，核心/CSSCI/CSCD=5，其它=2 */
    private int paperPoints(String level) {
        if (level == null) {
            return 2;
        }
        String l = level.toUpperCase();
        if (l.contains("SCI")) {
            return 10;
        }
        if (l.contains("EI")) {
            return 8;
        }
        if (l.contains("核心") || l.contains("CSSCI") || l.contains("CSCD")) {
            return 5;
        }
        return 2;
    }

    /** 项目业绩点：按类型。国家级=20，省部级=15，市厅级=10，横向课题=8，校级=5，其它=2 */
    private int projectPoints(Long prjType) {
        if (prjType == null) {
            return 2;
        }
        switch (prjType.intValue()) {
            case 1: return 20;
            case 2: return 15;
            case 3: return 10;
            case 5: return 8;
            case 4: return 5;
            default: return 2;
        }
    }

    private String trim(String s) {
        if (s == null) {
            return null;
        }
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}
