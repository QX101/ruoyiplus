package com.ruoyi.chat.mapper;

import java.util.List;
import com.ruoyi.chat.entity.ChatIndustrySensitive;

/**
 * 行业敏感词Mapper接口
 * 
 * @author ruoyi
 */
public interface ChatIndustrySensitiveMapper
{
    /**
     * 查询行业敏感词
     * 
     * @param industryWordId 行业敏感词ID
     * @return 行业敏感词
     */
    public ChatIndustrySensitive selectChatIndustrySensitiveById(Long industryWordId);

    /**
     * 查询行业敏感词列表
     * 
     * @param chatIndustrySensitive 行业敏感词
     * @return 行业敏感词集合
     */
    public List<ChatIndustrySensitive> selectChatIndustrySensitiveList(ChatIndustrySensitive chatIndustrySensitive);

    /**
     * 新增行业敏感词
     * 
     * @param chatIndustrySensitive 行业敏感词
     * @return 结果
     */
    public int insertChatIndustrySensitive(ChatIndustrySensitive chatIndustrySensitive);

    /**
     * 修改行业敏感词
     * 
     * @param chatIndustrySensitive 行业敏感词
     * @return 结果
     */
    public int updateChatIndustrySensitive(ChatIndustrySensitive chatIndustrySensitive);

    /**
     * 批量删除行业敏感词
     * 
     * @param industryWordIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteChatIndustrySensitiveByIds(String industryWordIds);

    /**
     * 删除行业敏感词信息
     * 
     * @param industryWordId 行业敏感词ID
     * @return 结果
     */
    public int deleteChatIndustrySensitiveById(Long industryWordId);
    
    /**
     * 查询所有启用的行业敏感词
     * 
     * @return 行业敏感词集合
     */
    public List<ChatIndustrySensitive> selectAllActiveIndustrySensitive();
    
    /**
     * 根据行业类型查询敏感词
     * 
     * @param industryType 行业类型
     * @return 敏感词集合
     */
    public List<ChatIndustrySensitive> selectIndustrySensitiveByType(String industryType);
}