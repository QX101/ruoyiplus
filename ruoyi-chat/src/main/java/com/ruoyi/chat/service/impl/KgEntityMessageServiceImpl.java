package com.ruoyi.chat.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.support.Convert;
import com.ruoyi.chat.entity.KgEntityMessage;
import com.ruoyi.chat.mapper.KgEntityMessageMapper;
import com.ruoyi.chat.service.IKgEntityMessageService;

/**
 * 实体-消息关联Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class KgEntityMessageServiceImpl implements IKgEntityMessageService
{
    @Autowired
    private KgEntityMessageMapper kgEntityMessageMapper;

    /**
     * 查询实体-消息关联
     * 
     * @param associationId 实体-消息关联ID
     * @return 实体-消息关联
     */
    @Override
    public KgEntityMessage selectKgEntityMessageById(Long associationId)
    {
        return kgEntityMessageMapper.selectKgEntityMessageById(associationId);
    }

    /**
     * 查询实体-消息关联列表
     * 
     * @param kgEntityMessage 实体-消息关联
     * @return 实体-消息关联集合
     */
    @Override
    public List<KgEntityMessage> selectKgEntityMessageList(KgEntityMessage kgEntityMessage)
    {
        return kgEntityMessageMapper.selectKgEntityMessageList(kgEntityMessage);
    }

    /**
     * 新增实体-消息关联
     * 
     * @param kgEntityMessage 实体-消息关联
     * @return 结果
     */
    @Override
    public int insertKgEntityMessage(KgEntityMessage kgEntityMessage)
    {
        return kgEntityMessageMapper.insertKgEntityMessage(kgEntityMessage);
    }

    /**
     * 修改实体-消息关联
     * 
     * @param kgEntityMessage 实体-消息关联
     * @return 结果
     */
    @Override
    public int updateKgEntityMessage(KgEntityMessage kgEntityMessage)
    {
        return kgEntityMessageMapper.updateKgEntityMessage(kgEntityMessage);
    }

    /**
     * 批量删除实体-消息关联
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteKgEntityMessageByIds(String ids)
    {
        return kgEntityMessageMapper.deleteKgEntityMessageByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除实体-消息关联信息
     * 
     * @param associationId 实体-消息关联ID
     * @return 结果
     */
    @Override
    public int deleteKgEntityMessageById(Long associationId)
    {
        return kgEntityMessageMapper.deleteKgEntityMessageById(associationId);
    }

    /**
     * 根据实体ID查询关联消息
     * 
     * @param entityId 实体ID
     * @return 关联列表
     */
    @Override
    public List<KgEntityMessage> selectKgEntityMessageByEntityId(Long entityId)
    {
        return kgEntityMessageMapper.selectKgEntityMessageByEntityId(entityId);
    }

    /**
     * 根据消息ID查询关联实体
     * 
     * @param messageId 消息ID
     * @return 关联列表
     */
    @Override
    public List<KgEntityMessage> selectKgEntityMessageByMessageId(Long messageId)
    {
        return kgEntityMessageMapper.selectKgEntityMessageByMessageId(messageId);
    }

    /**
     * 批量新增实体-消息关联
     * 
     * @param kgEntityMessageList 实体-消息关联列表
     * @return 结果
     */
    @Override
    public int batchInsertKgEntityMessage(List<KgEntityMessage> kgEntityMessageList)
    {
        return kgEntityMessageMapper.batchInsertKgEntityMessage(kgEntityMessageList);
    }
}