package com.ruoyi.chat.mapper;

import java.util.List;
import com.ruoyi.chat.entity.KgEntity;

/**
 * 知识图谱实体Mapper接口
 * 
 * @author ruoyi
 */
public interface KgEntityMapper
{
    /**
     * 查询知识图谱实体
     * 
     * @param entityId 知识图谱实体ID
     * @return 知识图谱实体
     */
    public KgEntity selectKgEntityById(Long entityId);

    /**
     * 查询知识图谱实体列表
     * 
     * @param kgEntity 知识图谱实体
     * @return 知识图谱实体集合
     */
    public List<KgEntity> selectKgEntityList(KgEntity kgEntity);

    /**
     * 新增知识图谱实体
     * 
     * @param kgEntity 知识图谱实体
     * @return 结果
     */
    public int insertKgEntity(KgEntity kgEntity);

    /**
     * 修改知识图谱实体
     * 
     * @param kgEntity 知识图谱实体
     * @return 结果
     */
    public int updateKgEntity(KgEntity kgEntity);

    /**
     * 批量删除知识图谱实体
     * 
     * @param entityIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteKgEntityByIds(Long[] entityIds);

    /**
     * 删除知识图谱实体信息
     * 
     * @param entityId 知识图谱实体ID
     * @return 结果
     */
    public int deleteKgEntityById(Long entityId);

    /**
     * 根据实体名称查询知识图谱实体
     * 
     * @param entityName 实体名称
     * @return 知识图谱实体
     */
    public KgEntity selectKgEntityByName(String entityName);

    /**
     * 批量新增知识图谱实体
     * 
     * @param kgEntityList 知识图谱实体列表
     * @return 结果
     */
    public int batchInsertKgEntity(List<KgEntity> kgEntityList);
}
