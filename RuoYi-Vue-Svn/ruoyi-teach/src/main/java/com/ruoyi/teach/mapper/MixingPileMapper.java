package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.MixingPile;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MixingPileMapper {

    /** 按条件分页查询（桩号/位置模糊，状态精确） */
    List<MixingPile> findByConditions(
            @Param("pileNo") String pileNo,
            @Param("location") String location,
            @Param("status") String status,
            @Param("pageNum") Integer pageNum,
            @Param("pageSize") Integer pageSize
    );

    /** 根据主键查询单条（编辑回显用） */
    MixingPile selectPileById(@Param("id") Integer id);

    /** 新增 */
    int insertPile(MixingPile pile);

    /** 修改 */
    int updatePile(MixingPile pile);

    /** 根据主键数组批量删除 */
    int deletePileByIds(@Param("ids") Long[] ids);

    /** 统计指定桩号的数量（excludeId 不为空时排除自身，用于修改场景的唯一校验） */
    int countByPileNo(@Param("pileNo") String pileNo, @Param("excludeId") Integer excludeId);

}
