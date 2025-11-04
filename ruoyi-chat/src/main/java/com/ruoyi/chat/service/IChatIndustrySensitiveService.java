package com.ruoyi.chat.service;

import java.util.List;
import com.ruoyi.chat.entity.ChatIndustrySensitive;

/**
 * 行业敏感词Service接口
 * 
 * @author ruoyi
 */
public interface IChatIndustrySensitiveService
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
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteChatIndustrySensitiveByIds(String ids);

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
    
    /**
     * 检查文本中是否包含行业敏感词
     * 
     * @param text 要检查的文本
     * @param industryType 行业类型
     * @return 包含的敏感词列表
     */
    public List<ChatIndustrySensitive> checkIndustrySensitiveWords(String text, String industryType);
}