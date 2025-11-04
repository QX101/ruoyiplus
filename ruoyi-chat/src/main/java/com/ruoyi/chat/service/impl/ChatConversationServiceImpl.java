package com.ruoyi.chat.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.support.Convert;
import com.ruoyi.chat.entity.ChatConversation;
import com.ruoyi.chat.mapper.ChatConversationMapper;
import com.ruoyi.chat.service.IChatConversationService;

/**
 * 对话会话Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class ChatConversationServiceImpl implements IChatConversationService
{
    @Autowired
    private ChatConversationMapper chatConversationMapper;

    /**
     * 查询对话会话
     * 
     * @param conversationId 对话会话ID
     * @return 对话会话
     */
    @Override
    public ChatConversation selectChatConversationById(Long conversationId)
    {
        return chatConversationMapper.selectChatConversationById(conversationId);
    }

    /**
     * 查询对话会话列表
     * 
     * @param chatConversation 对话会话
     * @return 对话会话集合
     */
    @Override
    public List<ChatConversation> selectChatConversationList(ChatConversation chatConversation)
    {
        return chatConversationMapper.selectChatConversationList(chatConversation);
    }

    /**
     * 新增对话会话
     * 
     * @param chatConversation 对话会话
     * @return 结果
     */
    @Override
    public int insertChatConversation(ChatConversation chatConversation)
    {
        return chatConversationMapper.insertChatConversation(chatConversation);
    }

    /**
     * 修改对话会话
     * 
     * @param chatConversation 对话会话
     * @return 结果
     */
    @Override
    public int updateChatConversation(ChatConversation chatConversation)
    {
        return chatConversationMapper.updateChatConversation(chatConversation);
    }

    /**
     * 批量删除对话会话
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteChatConversationByIds(String ids)
    {
        return chatConversationMapper.deleteChatConversationByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除对话会话信息
     * 
     * @param conversationId 对话会话ID
     * @return 结果
     */
    @Override
    public int deleteChatConversationById(Long conversationId)
    {
        return chatConversationMapper.deleteChatConversationById(conversationId);
    }
}
