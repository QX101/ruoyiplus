package com.ruoyi.chat.service;

import java.util.List;
import com.ruoyi.chat.entity.ChatSensitiveWord;

/**
 * 敏感词库Service接口
 * 
 * @author ruoyi
 */
public interface IChatSensitiveWordService
{
    /**
     * 查询敏感词库
     * 
     * @param wordId 敏感词库ID
     * @return 敏感词库
     */
    public ChatSensitiveWord selectChatSensitiveWordById(Long wordId);

    /**
     * 查询敏感词库列表
     * 
     * @param chatSensitiveWord 敏感词库
     * @return 敏感词库集合
     */
    public List<ChatSensitiveWord> selectChatSensitiveWordList(ChatSensitiveWord chatSensitiveWord);

    /**
     * 新增敏感词库
     * 
     * @param chatSensitiveWord 敏感词库
     * @return 结果
     */
    public int insertChatSensitiveWord(ChatSensitiveWord chatSensitiveWord);

    /**
     * 修改敏感词库
     * 
     * @param chatSensitiveWord 敏感词库
     * @return 结果
     */
    public int updateChatSensitiveWord(ChatSensitiveWord chatSensitiveWord);

    /**
     * 批量删除敏感词库
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteChatSensitiveWordByIds(String ids);

    /**
     * 删除敏感词库信息
     * 
     * @param wordId 敏感词库ID
     * @return 结果
     */
    public int deleteChatSensitiveWordById(Long wordId);
    
    /**
     * 查询所有启用的敏感词
     * 
     * @return 敏感词集合
     */
    public List<ChatSensitiveWord> selectAllActiveSensitiveWords();
    
    /**
     * 根据类型查询敏感词
     * 
     * @param wordType 敏感词类型
     * @return 敏感词集合
     */
    public List<ChatSensitiveWord> selectSensitiveWordsByType(String wordType);
    
    /**
     * 检查文本中是否包含敏感词
     * 
     * @param text 要检查的文本
     * @return 包含的敏感词列表
     */
    public List<ChatSensitiveWord> checkSensitiveWords(String text);
}