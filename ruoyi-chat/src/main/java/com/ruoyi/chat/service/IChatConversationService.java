package com.ruoyi.chat.service;

import java.util.List;
import com.ruoyi.chat.entity.ChatConversation;

/**
 * 对话会话Service接口
 * 
 * @author ruoyi
 */
public interface IChatConversationService
{
    /**
     * 查询对话会话
     * 
     * @param conversationId 对话会话ID
     * @return 对话会话
     */
    public ChatConversation selectChatConversationById(Long conversationId);

    /**
     * 查询对话会话列表
     * 
     * @param chatConversation 对话会话
     * @return 对话会话集合
     */
    public List<ChatConversation> selectChatConversationList(ChatConversation chatConversation);

    /**
     * 新增对话会话
     * 
     * @param chatConversation 对话会话
     * @return 结果
     */
    public int insertChatConversation(ChatConversation chatConversation);

    /**
     * 修改对话会话
     * 
     * @param chatConversation 对话会话
     * @return 结果
     */
    public int updateChatConversation(ChatConversation chatConversation);

    /**
     * 批量删除对话会话
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteChatConversationByIds(String ids);

    /**
     * 删除对话会话信息
     * 
     * @param conversationId 对话会话ID
     * @return 结果
     */
    public int deleteChatConversationById(Long conversationId);
}
