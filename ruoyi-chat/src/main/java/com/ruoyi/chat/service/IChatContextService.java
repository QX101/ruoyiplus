package com.ruoyi.chat.service;

import java.util.List;
import com.ruoyi.chat.entity.ChatMessage;

/**
 * 聊天上下文管理Service接口
 * 
 * @author ruoyi
 */
public interface IChatContextService {
    
    /**
     * 获取会话的上下文信息
     * 
     * @param conversationId 会话ID
     * @return 上下文信息
     */
    String getContext(Long conversationId);
    
    /**
     * 更新会话的上下文信息
     * 
     * @param conversationId 会话ID
     * @param message 新的消息
     * @return 更新后的上下文信息
     */
    String updateContext(Long conversationId, ChatMessage message);
    
    /**
     * 重置会话的上下文信息
     * 
     * @param conversationId 会话ID
     */
    void resetContext(Long conversationId);
    
    /**
     * 获取会话的历史消息
     * 
     * @param conversationId 会话ID
     * @return 历史消息列表
     */
    List<ChatMessage> getHistoryMessages(Long conversationId);
    
    /**
     * 分析消息中的关键信息并更新上下文
     * 
     * @param message 消息
     * @return 分析结果
     */
    String analyzeMessage(ChatMessage message);
}