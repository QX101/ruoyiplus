package com.ruoyi.chat.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.support.Convert;
import com.ruoyi.chat.entity.ChatSegment;
import com.ruoyi.chat.mapper.ChatSegmentMapper;
import com.ruoyi.chat.service.IChatSegmentService;

/**
 * 对话片段Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class ChatSegmentServiceImpl implements IChatSegmentService
{
    @Autowired
    private ChatSegmentMapper chatSegmentMapper;

    /**
     * 查询对话片段
     * 
     * @param segmentId 对话片段ID
     * @return 对话片段
     */
    @Override
    public ChatSegment selectChatSegmentById(Long segmentId)
    {
        return chatSegmentMapper.selectChatSegmentById(segmentId);
    }

    /**
     * 查询对话片段列表
     * 
     * @param chatSegment 对话片段
     * @return 对话片段集合
     */
    @Override
    public List<ChatSegment> selectChatSegmentList(ChatSegment chatSegment)
    {
        return chatSegmentMapper.selectChatSegmentList(chatSegment);
    }

    /**
     * 新增对话片段
     * 
     * @param chatSegment 对话片段
     * @return 结果
     */
    @Override
    public int insertChatSegment(ChatSegment chatSegment)
    {
        return chatSegmentMapper.insertChatSegment(chatSegment);
    }

    /**
     * 修改对话片段
     * 
     * @param chatSegment 对话片段
     * @return 结果
     */
    @Override
    public int updateChatSegment(ChatSegment chatSegment)
    {
        return chatSegmentMapper.updateChatSegment(chatSegment);
    }

    /**
     * 批量删除对话片段
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteChatSegmentByIds(String ids)
    {
        return chatSegmentMapper.deleteChatSegmentByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除对话片段信息
     * 
     * @param segmentId 对话片段ID
     * @return 结果
     */
    @Override
    public int deleteChatSegmentById(Long segmentId)
    {
        return chatSegmentMapper.deleteChatSegmentById(segmentId);
    }

    /**
     * 根据会话ID查询对话片段
     * 
     * @param conversationId 会话ID
     * @return 对话片段集合
     */
    @Override
    public List<ChatSegment> selectChatSegmentByConversationId(Long conversationId)
    {
        return chatSegmentMapper.selectChatSegmentByConversationId(conversationId);
    }
}