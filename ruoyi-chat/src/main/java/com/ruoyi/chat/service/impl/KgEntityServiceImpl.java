package com.ruoyi.chat.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.support.Convert;
import com.ruoyi.chat.entity.KgEntity;
import com.ruoyi.chat.mapper.KgEntityMapper;
import com.ruoyi.chat.service.IKgEntityService;

/**
 * 知识图谱实体Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class KgEntityServiceImpl implements IKgEntityService
{
    @Autowired
    private KgEntityMapper kgEntityMapper;

    /**
     * 查询知识图谱实体
     * 
     * @param entityId 知识图谱实体ID
     * @return 知识图谱实体
     */
    @Override
    public KgEntity selectKgEntityById(Long entityId)
    {
        return kgEntityMapper.selectKgEntityById(entityId);
    }

    /**
     * 查询知识图谱实体列表
     * 
     * @param kgEntity 知识图谱实体
     * @return 知识图谱实体集合
     */
    @Override
    public List<KgEntity> selectKgEntityList(KgEntity kgEntity)
    {
        return kgEntityMapper.selectKgEntityList(kgEntity);
    }

    /**
     * 新增知识图谱实体
     * 
     * @param kgEntity 知识图谱实体
     * @return 结果
     */
    @Override
    public int insertKgEntity(KgEntity kgEntity)
    {
        return kgEntityMapper.insertKgEntity(kgEntity);
    }

    /**
     * 修改知识图谱实体
     * 
     * @param kgEntity 知识图谱实体
     * @return 结果
     */
    @Override
    public int updateKgEntity(KgEntity kgEntity)
    {
        return kgEntityMapper.updateKgEntity(kgEntity);
    }

    /**
     * 批量删除知识图谱实体
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteKgEntityByIds(String ids)
    {
        return kgEntityMapper.deleteKgEntityByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除知识图谱实体信息
     * 
     * @param entityId 知识图谱实体ID
     * @return 结果
     */
    @Override
    public int deleteKgEntityById(Long entityId)
    {
        return kgEntityMapper.deleteKgEntityById(entityId);
    }

    /**
     * 根据实体名称查询知识图谱实体
     * 
     * @param entityName 实体名称
     * @return 知识图谱实体
     */
    @Override
    public KgEntity selectKgEntityByName(String entityName)
    {
        return kgEntityMapper.selectKgEntityByName(entityName);
    }

    /**
     * 批量新增知识图谱实体
     * 
     * @param kgEntityList 知识图谱实体列表
     * @return 结果
     */
    @Override
    public int batchInsertKgEntity(List<KgEntity> kgEntityList)
    {
        return kgEntityMapper.batchInsertKgEntity(kgEntityList);
    }
}
