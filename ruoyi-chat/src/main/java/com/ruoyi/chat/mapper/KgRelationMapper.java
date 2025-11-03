package com.ruoyi.chat.mapper;

import java.util.List;
import com.ruoyi.chat.entity.KgRelation;

/**
 * 知识图谱关系Mapper接口
 * 
 * @author ruoyi
 */
public interface KgRelationMapper
{
    /**
     * 查询知识图谱关系
     * 
     * @param relationId 知识图谱关系ID
     * @return 知识图谱关系
     */
    public KgRelation selectKgRelationById(Long relationId);

    /**
     * 查询知识图谱关系列表
     * 
     * @param kgRelation 知识图谱关系
     * @return 知识图谱关系集合
     */
    public List<KgRelation> selectKgRelationList(KgRelation kgRelation);

    /**
     * 新增知识图谱关系
     * 
     * @param kgRelation 知识图谱关系
     * @return 结果
     */
    public int insertKgRelation(KgRelation kgRelation);

    /**
     * 修改知识图谱关系
     * 
     * @param kgRelation 知识图谱关系
     * @return 结果
     */
    public int updateKgRelation(KgRelation kgRelation);

    /**
     * 批量删除知识图谱关系
     * 
     * @param relationIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteKgRelationByIds(Long[] relationIds);

    /**
     * 删除知识图谱关系信息
     * 
     * @param relationId 知识图谱关系ID
     * @return 结果
     */
    public int deleteKgRelationById(Long relationId);

    /**
     * 根据源实体ID查询关系
     * 
     * @param sourceEntityId 源实体ID
     * @return 关系集合
     */
    public List<KgRelation> selectKgRelationBySourceEntityId(Long sourceEntityId);

    /**
     * 根据目标实体ID查询关系
     * 
     * @param targetEntityId 目标实体ID
     * @return 关系集合
     */
    public List<KgRelation> selectKgRelationByTargetEntityId(Long targetEntityId);

    /**
     * 根据源实体和目标实体ID查询关系
     * 
     * @param sourceEntityId 源实体ID
     * @param targetEntityId 目标实体ID
     * @return 关系
     */
    public KgRelation selectKgRelationBySourceAndTarget(Long sourceEntityId, Long targetEntityId);
}
