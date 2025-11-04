package com.ruoyi.chat.mapper;

import java.util.List;
import com.ruoyi.chat.entity.KgEntityMessage;

/**
 * 实体-消息关联Mapper接口
 * 
 * @author ruoyi
 */
public interface KgEntityMessageMapper
{
    /**
     * 查询实体-消息关联
     * 
     * @param associationId 实体-消息关联ID
     * @return 实体-消息关联
     */
    public KgEntityMessage selectKgEntityMessageById(Long associationId);

    /**
     * 查询实体-消息关联列表
     * 
     * @param kgEntityMessage 实体-消息关联
     * @return 实体-消息关联集合
     */
    public List<KgEntityMessage> selectKgEntityMessageList(KgEntityMessage kgEntityMessage);

    /**
     * 新增实体-消息关联
     * 
     * @param kgEntityMessage 实体-消息关联
     * @return 结果
     */
    public int insertKgEntityMessage(KgEntityMessage kgEntityMessage);

    /**
     * 修改实体-消息关联
     * 
     * @param kgEntityMessage 实体-消息关联
     * @return 结果
     */
    public int updateKgEntityMessage(KgEntityMessage kgEntityMessage);

    /**
     * 批量删除实体-消息关联
     * 
     * @param associationIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteKgEntityMessageByIds(Long[] associationIds);

    /**
     * 删除实体-消息关联信息
     * 
     * @param associationId 实体-消息关联ID
     * @return 结果
     */
    public int deleteKgEntityMessageById(Long associationId);

    /**
     * 根据实体ID查询关联的消息
     * 
     * @param entityId 实体ID
     * @return 关联的消息集合
     */
    public List<KgEntityMessage> selectKgEntityMessageByEntityId(Long entityId);

    /**
     * 根据消息ID查询关联的实体
     * 
     * @param messageId 消息ID
     * @return 关联的实体集合
     */
    public List<KgEntityMessage> selectKgEntityMessageByMessageId(Long messageId);

    /**
     * 批量新增实体-消息关联
     * 
     * @param kgEntityMessageList 实体-消息关联列表
     * @return 结果
     */
    public int batchInsertKgEntityMessage(List<KgEntityMessage> kgEntityMessageList);
}
