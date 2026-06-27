package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.ColorDiff;
import com.ruoyi.teach.mapper.ColorDiffMapper;
import com.ruoyi.teach.service.IColorDiffService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ColorDiffServiceImpl implements IColorDiffService {

    private final ColorDiffMapper colorDiffMapper;

    @Override
    public List<ColorDiff> findByConditions(String name, Integer pageNum, Integer pageSize) {
        if (pageNum == null || pageSize == null) {
            return Collections.emptyList();
        }
        return colorDiffMapper.findByConditions(name, pageNum, pageSize);
    }

    @Override
    public ColorDiff getById(Long id) {
        return colorDiffMapper.selectColorDiffById(id);
    }

    @Override
    public int add(ColorDiff colorDiff) {
        return colorDiffMapper.insertColorDiff(colorDiff);
    }

    @Override
    public int update(ColorDiff colorDiff) {
        return colorDiffMapper.updateColorDiff(colorDiff);
    }

    @Override
    public int deleteByIds(Long[] ids) {
        return colorDiffMapper.deleteColorDiffByIds(ids);
    }
}
