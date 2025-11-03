package com.ruoyi.chat.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.support.Convert;
import com.ruoyi.chat.entity.KgRelation;
import com.ruoyi.chat.mapper.KgRelationMapper;
import com.ruoyi.chat.service.IKgRelationService;

/**
 * 知识图谱关系Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class KgRelationServiceImpl implements IKgRelationService
{
    @Autowired
    private KgRelationMapper kgRelationMapper;

    /**
     * 查询知识图谱关系
     * 
     * @param relationId 知识图谱关系ID
     * @return 知识图谱关系
     */
    @Override
    public KgRelation selectKgRelationById(Long relationId)
    {
        return kgRelationMapper.selectKgRelationById(relationId);
    }

    /**
     * 查询知识图谱关系列表
     * 
     * @param kgRelation 知识图谱关系
     * @return 知识图谱关系集合
     */
    @Override
    public List<KgRelation> selectKgRelationList(KgRelation kgRelation)
    {
        return kgRelationMapper.selectKgRelationList(kgRelation);
    }

    /**
     * 新增知识图谱关系
     * 
     * @param kgRelation 知识图谱关系
     * @return 结果
     */
    @Override
    public int insertKgRelation(KgRelation kgRelation)
    {
        return kgRelationMapper.insertKgRelation(kgRelation);
    }

    /**
     * 修改知识图谱关系
     * 
     * @param kgRelation 知识图谱关系
     * @return 结果
     */
    @Override
    public int updateKgRelation(KgRelation kgRelation)
    {
        return kgRelationMapper.updateKgRelation(kgRelation);
    }

    /**
     * 批量删除知识图谱关系
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteKgRelationByIds(String ids)
    {
        return kgRelationMapper.deleteKgRelationByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除知识图谱关系信息
     * 
     * @param relationId 知识图谱关系ID
     * @return 结果
     */
    @Override
    public int deleteKgRelationById(Long relationId)
    {
        return kgRelationMapper.deleteKgRelationById(relationId);
    }

    /**
     * 根据源实体ID查询关系
     * 
     * @param sourceEntityId 源实体ID
     * @return 关系集合
     */
    @Override
    public List<KgRelation> selectKgRelationBySourceEntityId(Long sourceEntityId)
    {
        return kgRelationMapper.selectKgRelationBySourceEntityId(sourceEntityId);
    }

    /**
     * 根据目标实体ID查询关系
     * 
     * @param targetEntityId 目标实体ID
     * @return 关系集合
     */
    @Override
    public List<KgRelation> selectKgRelationByTargetEntityId(Long targetEntityId)
    {
        return kgRelationMapper.selectKgRelationByTargetEntityId(targetEntityId);
    }

    /**
     * 根据源实体和目标实体ID查询关系
     * 
     * @param sourceEntityId 源实体ID
     * @param targetEntityId 目标实体ID
     * @return 关系
     */
    @Override
    public KgRelation selectKgRelationBySourceAndTarget(Long sourceEntityId, Long targetEntityId)
    {
        return kgRelationMapper.selectKgRelationBySourceAndTarget(sourceEntityId, targetEntityId);
    }
}
