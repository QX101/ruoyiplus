package com.ruoyi.chat.entity;

import com.ruoyi.common.base.BaseEntity;

/**
 * 知识图谱关系实体类
 * 
 * @author ruoyi
 */
public class KgRelation extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 关系ID */
    private Long relationId;

    /** 源实体ID */
    private Long sourceEntityId;

    /** 目标实体ID */
    private Long targetEntityId;

    /** 关系类型 */
    private String relationType;

    /** 关系权重 */
    private Double weight;

    public Long getRelationId()
    {
        return relationId;
    }

    public void setRelationId(Long relationId)
    {
        this.relationId = relationId;
    }

    public Long getSourceEntityId()
    {
        return sourceEntityId;
    }

    public void setSourceEntityId(Long sourceEntityId)
    {
        this.sourceEntityId = sourceEntityId;
    }

    public Long getTargetEntityId()
    {
        return targetEntityId;
    }

    public void setTargetEntityId(Long targetEntityId)
    {
        this.targetEntityId = targetEntityId;
    }

    public String getRelationType()
    {
        return relationType;
    }

    public void setRelationType(String relationType)
    {
        this.relationType = relationType;
    }

    public Double getWeight()
    {
        return weight;
    }

    public void setWeight(Double weight)
    {
        this.weight = weight;
    }
}
