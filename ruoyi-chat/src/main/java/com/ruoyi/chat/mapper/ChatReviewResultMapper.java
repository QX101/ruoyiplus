package com.ruoyi.chat.mapper;

import java.util.List;
import com.ruoyi.chat.entity.ChatReviewResult;

/**
 * 审查结果Mapper接口
 * 
 * @author ruoyi
 */
public interface ChatReviewResultMapper
{
    /**
     * 查询审查结果
     * 
     * @param resultId 审查结果ID
     * @return 审查结果
     */
    public ChatReviewResult selectChatReviewResultById(Long resultId);

    /**
     * 查询审查结果列表
     * 
     * @param chatReviewResult 审查结果
     * @return 审查结果集合
     */
    public List<ChatReviewResult> selectChatReviewResultList(ChatReviewResult chatReviewResult);

    /**
     * 新增审查结果
     * 
     * @param chatReviewResult 审查结果
     * @return 结果
     */
    public int insertChatReviewResult(ChatReviewResult chatReviewResult);

    /**
     * 修改审查结果
     * 
     * @param chatReviewResult 审查结果
     * @return 结果
     */
    public int updateChatReviewResult(ChatReviewResult chatReviewResult);

    /**
     * 批量删除审查结果
     * 
     * @param resultIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteChatReviewResultByIds(String resultIds);

    /**
     * 删除审查结果信息
     * 
     * @param resultId 审查结果ID
     * @return 结果
     */
    public int deleteChatReviewResultById(Long resultId);
    
    /**
     * 根据消息ID查询审查结果
     * 
     * @param messageId 消息ID
     * @return 审查结果集合
     */
    public List<ChatReviewResult> selectReviewResultsByMessageId(Long messageId);
}