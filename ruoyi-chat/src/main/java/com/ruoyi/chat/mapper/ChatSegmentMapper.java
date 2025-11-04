package com.ruoyi.chat.mapper;

import java.util.List;
import com.ruoyi.chat.entity.ChatSegment;

/**
 * 对话片段Mapper接口
 * 
 * @author ruoyi
 */
public interface ChatSegmentMapper
{
    /**
     * 查询对话片段
     * 
     * @param segmentId 对话片段ID
     * @return 对话片段
     */
    public ChatSegment selectChatSegmentById(Long segmentId);

    /**
     * 查询对话片段列表
     * 
     * @param chatSegment 对话片段
     * @return 对话片段集合
     */
    public List<ChatSegment> selectChatSegmentList(ChatSegment chatSegment);

    /**
     * 新增对话片段
     * 
     * @param chatSegment 对话片段
     * @return 结果
     */
    public int insertChatSegment(ChatSegment chatSegment);

    /**
     * 修改对话片段
     * 
     * @param chatSegment 对话片段
     * @return 结果
     */
    public int updateChatSegment(ChatSegment chatSegment);

    /**
     * 批量删除对话片段
     * 
     * @param segmentIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteChatSegmentByIds(Long[] segmentIds);

    /**
     * 删除对话片段信息
     * 
     * @param segmentId 对话片段ID
     * @return 结果
     */
    public int deleteChatSegmentById(Long segmentId);

    /**
     * 根据会话ID查询对话片段
     * 
     * @param conversationId 会话ID
     * @return 对话片段集合
     */
    public List<ChatSegment> selectChatSegmentByConversationId(Long conversationId);
}
