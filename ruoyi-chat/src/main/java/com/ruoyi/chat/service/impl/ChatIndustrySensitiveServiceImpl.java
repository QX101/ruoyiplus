package com.ruoyi.chat.service.impl;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.support.Convert;
import com.ruoyi.chat.entity.ChatIndustrySensitive;
import com.ruoyi.chat.mapper.ChatIndustrySensitiveMapper;
import com.ruoyi.chat.service.IChatIndustrySensitiveService;

/**
 * 行业敏感词Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class ChatIndustrySensitiveServiceImpl implements IChatIndustrySensitiveService
{
    @Autowired
    private ChatIndustrySensitiveMapper chatIndustrySensitiveMapper;

    /**
     * 查询行业敏感词
     * 
     * @param industryWordId 行业敏感词ID
     * @return 行业敏感词
     */
    @Override
    public ChatIndustrySensitive selectChatIndustrySensitiveById(Long industryWordId)
    {
        return chatIndustrySensitiveMapper.selectChatIndustrySensitiveById(industryWordId);
    }

    /**
     * 查询行业敏感词列表
     * 
     * @param chatIndustrySensitive 行业敏感词
     * @return 行业敏感词集合
     */
    @Override
    public List<ChatIndustrySensitive> selectChatIndustrySensitiveList(ChatIndustrySensitive chatIndustrySensitive)
    {
        return chatIndustrySensitiveMapper.selectChatIndustrySensitiveList(chatIndustrySensitive);
    }

    /**
     * 新增行业敏感词
     * 
     * @param chatIndustrySensitive 行业敏感词
     * @return 结果
     */
    @Override
    public int insertChatIndustrySensitive(ChatIndustrySensitive chatIndustrySensitive)
    {
        return chatIndustrySensitiveMapper.insertChatIndustrySensitive(chatIndustrySensitive);
    }

    /**
     * 修改行业敏感词
     * 
     * @param chatIndustrySensitive 行业敏感词
     * @return 结果
     */
    @Override
    public int updateChatIndustrySensitive(ChatIndustrySensitive chatIndustrySensitive)
    {
        return chatIndustrySensitiveMapper.updateChatIndustrySensitive(chatIndustrySensitive);
    }

    /**
     * 批量删除行业敏感词
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteChatIndustrySensitiveByIds(String ids)
    {
        return chatIndustrySensitiveMapper.deleteChatIndustrySensitiveByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除行业敏感词信息
     * 
     * @param industryWordId 行业敏感词ID
     * @return 结果
     */
    @Override
    public int deleteChatIndustrySensitiveById(Long industryWordId)
    {
        return chatIndustrySensitiveMapper.deleteChatIndustrySensitiveById(industryWordId);
    }
    
    /**
     * 查询所有启用的行业敏感词
     * 
     * @return 行业敏感词集合
     */
    @Override
    public List<ChatIndustrySensitive> selectAllActiveIndustrySensitive()
    {
        ChatIndustrySensitive chatIndustrySensitive = new ChatIndustrySensitive();
        chatIndustrySensitive.setStatus("0");
        return chatIndustrySensitiveMapper.selectChatIndustrySensitiveList(chatIndustrySensitive);
    }
    
    /**
     * 根据行业类型查询敏感词
     * 
     * @param industryType 行业类型
     * @return 敏感词集合
     */
    @Override
    public List<ChatIndustrySensitive> selectIndustrySensitiveByType(String industryType)
    {
        ChatIndustrySensitive chatIndustrySensitive = new ChatIndustrySensitive();
        chatIndustrySensitive.setStatus("0");
        chatIndustrySensitive.setIndustryType(industryType);
        return chatIndustrySensitiveMapper.selectChatIndustrySensitiveList(chatIndustrySensitive);
    }
    
    /**
     * 检查文本中是否包含行业敏感词
     * 
     * @param text 要检查的文本
     * @param industryType 行业类型
     * @return 包含的敏感词列表
     */
    @Override
    public List<ChatIndustrySensitive> checkIndustrySensitiveWords(String text, String industryType)
    {
        if (text == null || text.isEmpty() || industryType == null || industryType.isEmpty())
        {
            return new ArrayList<>();
        }
        
        List<ChatIndustrySensitive> industrySensitiveWords = selectIndustrySensitiveByType(industryType);
        List<ChatIndustrySensitive> foundWords = new ArrayList<>();
        
        for (ChatIndustrySensitive word : industrySensitiveWords)
        {
            if (text.contains(word.getWordContent()))
            {
                foundWords.add(word);
            }
        }
        
        return foundWords;
    }
}