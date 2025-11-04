package com.ruoyi.chat.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.support.Convert;
import com.ruoyi.chat.entity.ChatMessage;
import com.ruoyi.chat.mapper.ChatMessageMapper;
import com.ruoyi.chat.service.IChatMessageService;

/**
 * 对话消息Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class ChatMessageServiceImpl implements IChatMessageService
{
    @Autowired
    private ChatMessageMapper chatMessageMapper;

    /**
     * 查询对话消息
     * 
     * @param messageId 对话消息ID
     * @return 对话消息
     */
    @Override
    public ChatMessage selectChatMessageById(Long messageId)
    {
        return chatMessageMapper.selectChatMessageById(messageId);
    }

    /**
     * 查询对话消息列表
     * 
     * @param chatMessage 对话消息
     * @return 对话消息集合
     */
    @Override
    public List<ChatMessage> selectChatMessageList(ChatMessage chatMessage)
    {
        return chatMessageMapper.selectChatMessageList(chatMessage);
    }

    /**
     * 新增对话消息
     * 
     * @param chatMessage 对话消息
     * @return 结果
     */
    @Override
    public int insertChatMessage(ChatMessage chatMessage)
    {
        return chatMessageMapper.insertChatMessage(chatMessage);
    }

    /**
     * 修改对话消息
     * 
     * @param chatMessage 对话消息
     * @return 结果
     */
    @Override
    public int updateChatMessage(ChatMessage chatMessage)
    {
        return chatMessageMapper.updateChatMessage(chatMessage);
    }

    /**
     * 批量删除对话消息
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteChatMessageByIds(String ids)
    {
        return chatMessageMapper.deleteChatMessageByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除对话消息信息
     * 
     * @param messageId 对话消息ID
     * @return 结果
     */
    @Override
    public int deleteChatMessageById(Long messageId)
    {
        return chatMessageMapper.deleteChatMessageById(messageId);
    }

    /**
     * 根据会话ID查询对话消息
     * 
     * @param conversationId 会话ID
     * @return 对话消息集合
     */
    @Override
    public List<ChatMessage> selectChatMessageByConversationId(Long conversationId)
    {
        return chatMessageMapper.selectChatMessageByConversationId(conversationId);
    }
}
