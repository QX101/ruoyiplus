package com.ruoyi.chat.mapper;

import java.util.List;
import com.ruoyi.chat.entity.ChatMessage;

/**
 * 对话消息Mapper接口
 * 
 * @author ruoyi
 */
public interface ChatMessageMapper
{
    /**
     * 查询对话消息
     * 
     * @param messageId 对话消息ID
     * @return 对话消息
     */
    public ChatMessage selectChatMessageById(Long messageId);

    /**
     * 查询对话消息列表
     * 
     * @param chatMessage 对话消息
     * @return 对话消息集合
     */
    public List<ChatMessage> selectChatMessageList(ChatMessage chatMessage);

    /**
     * 新增对话消息
     * 
     * @param chatMessage 对话消息
     * @return 结果
     */
    public int insertChatMessage(ChatMessage chatMessage);

    /**
     * 修改对话消息
     * 
     * @param chatMessage 对话消息
     * @return 结果
     */
    public int updateChatMessage(ChatMessage chatMessage);

    /**
     * 批量删除对话消息
     * 
     * @param messageIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteChatMessageByIds(Long[] messageIds);

    /**
     * 删除对话消息信息
     * 
     * @param messageId 对话消息ID
     * @return 结果
     */
    public int deleteChatMessageById(Long messageId);

    /**
     * 根据会话ID查询对话消息
     * 
     * @param conversationId 会话ID
     * @return 对话消息集合
     */
    public List<ChatMessage> selectChatMessageByConversationId(Long conversationId);
}
