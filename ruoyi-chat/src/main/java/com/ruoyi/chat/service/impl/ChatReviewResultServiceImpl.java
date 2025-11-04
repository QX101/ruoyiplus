package com.ruoyi.chat.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.support.Convert;
import com.ruoyi.chat.entity.ChatReviewResult;
import com.ruoyi.chat.mapper.ChatReviewResultMapper;
import com.ruoyi.chat.service.IChatReviewResultService;

/**
 * 审查结果Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class ChatReviewResultServiceImpl implements IChatReviewResultService
{
    @Autowired
    private ChatReviewResultMapper chatReviewResultMapper;

    /**
     * 查询审查结果
     * 
     * @param resultId 审查结果ID
     * @return 审查结果
     */
    @Override
    public ChatReviewResult selectChatReviewResultById(Long resultId)
    {
        return chatReviewResultMapper.selectChatReviewResultById(resultId);
    }

    /**
     * 查询审查结果列表
     * 
     * @param chatReviewResult 审查结果
     * @return 审查结果集合
     */
    @Override
    public List<ChatReviewResult> selectChatReviewResultList(ChatReviewResult chatReviewResult)
    {
        return chatReviewResultMapper.selectChatReviewResultList(chatReviewResult);
    }

    /**
     * 新增审查结果
     * 
     * @param chatReviewResult 审查结果
     * @return 结果
     */
    @Override
    public int insertChatReviewResult(ChatReviewResult chatReviewResult)
    {
        return chatReviewResultMapper.insertChatReviewResult(chatReviewResult);
    }

    /**
     * 修改审查结果
     * 
     * @param chatReviewResult 审查结果
     * @return 结果
     */
    @Override
    public int updateChatReviewResult(ChatReviewResult chatReviewResult)
    {
        return chatReviewResultMapper.updateChatReviewResult(chatReviewResult);
    }

    /**
     * 批量删除审查结果
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteChatReviewResultByIds(String ids)
    {
        return chatReviewResultMapper.deleteChatReviewResultByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除审查结果信息
     * 
     * @param resultId 审查结果ID
     * @return 结果
     */
    @Override
    public int deleteChatReviewResultById(Long resultId)
    {
        return chatReviewResultMapper.deleteChatReviewResultById(resultId);
    }
    
    /**
     * 根据消息ID查询审查结果
     * 
     * @param messageId 消息ID
     * @return 审查结果集合
     */
    @Override
    public List<ChatReviewResult> selectReviewResultsByMessageId(Long messageId)
    {
        ChatReviewResult chatReviewResult = new ChatReviewResult();
        chatReviewResult.setMessageId(messageId);
        return chatReviewResultMapper.selectChatReviewResultList(chatReviewResult);
    }
}