package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.TeachProjectInfo;
import com.ruoyi.teach.mapper.TeachProjectInfoMapper;
import com.ruoyi.teach.service.ITeachProjectInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeachProjectInfoServiceImpl implements ITeachProjectInfoService {

    private final TeachProjectInfoMapper teachProjectInfoMapper;

    @Override
    public List<TeachProjectInfo> findByConditions(String prjName, String manager, String prjStatus, Integer pageNum, Integer pageSize) {
        if (pageNum == null || pageSize == null) {
            return Collections.emptyList();
        }
        return teachProjectInfoMapper.findByConditions(prjName, manager, prjStatus, pageNum, pageSize);
    }

    @Override
    public TeachProjectInfo getById(Integer id) {
        return teachProjectInfoMapper.selectProjectById(id);
    }

    @Override
    public int add(TeachProjectInfo project) {
        project.setCreateTime(new Date());
        return teachProjectInfoMapper.insertProject(project);
    }

    @Override
    public int update(TeachProjectInfo project) {
        project.setUpdateTime(new Date());
        return teachProjectInfoMapper.updateProject(project);
    }

    @Override
    public int deleteByIds(Long[] ids) {
        return teachProjectInfoMapper.deleteProjectByIds(ids);
    }

    @Override
    public boolean checkPrjCodeUnique(String prjCode, Integer excludeId) {
        return teachProjectInfoMapper.countByPrjCode(prjCode, excludeId) == 0;
    }
}
