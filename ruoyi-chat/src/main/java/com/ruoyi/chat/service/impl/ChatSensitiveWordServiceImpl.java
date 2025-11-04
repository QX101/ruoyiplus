package com.ruoyi.chat.service.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.support.Convert;
import com.ruoyi.chat.entity.ChatSensitiveWord;
import com.ruoyi.chat.mapper.ChatSensitiveWordMapper;
import com.ruoyi.chat.service.IChatSensitiveWordService;

/**
 * 敏感词库Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class ChatSensitiveWordServiceImpl implements IChatSensitiveWordService
{
    @Autowired
    private ChatSensitiveWordMapper chatSensitiveWordMapper;

    /**
     * 查询敏感词库
     * 
     * @param wordId 敏感词库ID
     * @return 敏感词库
     */
    @Override
    public ChatSensitiveWord selectChatSensitiveWordById(Long wordId)
    {
        return chatSensitiveWordMapper.selectChatSensitiveWordById(wordId);
    }

    /**
     * 查询敏感词库列表
     * 
     * @param chatSensitiveWord 敏感词库
     * @return 敏感词库集合
     */
    @Override
    public List<ChatSensitiveWord> selectChatSensitiveWordList(ChatSensitiveWord chatSensitiveWord)
    {
        return chatSensitiveWordMapper.selectChatSensitiveWordList(chatSensitiveWord);
    }

    /**
     * 新增敏感词库
     * 
     * @param chatSensitiveWord 敏感词库
     * @return 结果
     */
    @Override
    public int insertChatSensitiveWord(ChatSensitiveWord chatSensitiveWord)
    {
        return chatSensitiveWordMapper.insertChatSensitiveWord(chatSensitiveWord);
    }

    /**
     * 修改敏感词库
     * 
     * @param chatSensitiveWord 敏感词库
     * @return 结果
     */
    @Override
    public int updateChatSensitiveWord(ChatSensitiveWord chatSensitiveWord)
    {
        return chatSensitiveWordMapper.updateChatSensitiveWord(chatSensitiveWord);
    }

    /**
     * 批量删除敏感词库
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteChatSensitiveWordByIds(String ids)
    {
        return chatSensitiveWordMapper.deleteChatSensitiveWordByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除敏感词库信息
     * 
     * @param wordId 敏感词库ID
     * @return 结果
     */
    @Override
    public int deleteChatSensitiveWordById(Long wordId)
    {
        return chatSensitiveWordMapper.deleteChatSensitiveWordById(wordId);
    }
    
    /**
     * 查询所有启用的敏感词
     * 
     * @return 敏感词集合
     */
    @Override
    public List<ChatSensitiveWord> selectAllActiveSensitiveWords()
    {
        ChatSensitiveWord chatSensitiveWord = new ChatSensitiveWord();
        chatSensitiveWord.setStatus("0");
        return chatSensitiveWordMapper.selectChatSensitiveWordList(chatSensitiveWord);
    }
    
    /**
     * 根据类型查询敏感词
     * 
     * @param wordType 敏感词类型
     * @return 敏感词集合
     */
    @Override
    public List<ChatSensitiveWord> selectSensitiveWordsByType(String wordType)
    {
        ChatSensitiveWord chatSensitiveWord = new ChatSensitiveWord();
        chatSensitiveWord.setStatus("0");
        chatSensitiveWord.setWordType(wordType);
        return chatSensitiveWordMapper.selectChatSensitiveWordList(chatSensitiveWord);
    }
    
    /**
     * 检查文本中是否包含敏感词
     * 
     * @param text 要检查的文本
     * @return 包含的敏感词列表
     */
    @Override
    public List<ChatSensitiveWord> checkSensitiveWords(String text)
    {
        if (text == null || text.isEmpty())
        {
            return new ArrayList<>();
        }
        
        List<ChatSensitiveWord> allSensitiveWords = selectAllActiveSensitiveWords();
        List<ChatSensitiveWord> foundWords = new ArrayList<>();
        
        for (ChatSensitiveWord word : allSensitiveWords)
        {
            if (text.contains(word.getWordContent()))
            {
                foundWords.add(word);
            }
        }
        
        return foundWords;
    }
}