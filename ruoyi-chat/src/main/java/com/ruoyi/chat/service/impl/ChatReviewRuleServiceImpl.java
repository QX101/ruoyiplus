package com.ruoyi.chat.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.support.Convert;
import com.ruoyi.chat.entity.ChatReviewRule;
import com.ruoyi.chat.mapper.ChatReviewRuleMapper;
import com.ruoyi.chat.service.IChatReviewRuleService;

/**
 * 审查规则Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class ChatReviewRuleServiceImpl implements IChatReviewRuleService
{
    @Autowired
    private ChatReviewRuleMapper chatReviewRuleMapper;

    /**
     * 查询审查规则
     * 
     * @param ruleId 审查规则ID
     * @return 审查规则
     */
    @Override
    public ChatReviewRule selectChatReviewRuleById(Long ruleId)
    {
        return chatReviewRuleMapper.selectChatReviewRuleById(ruleId);
    }

    /**
     * 查询审查规则列表
     * 
     * @param chatReviewRule 审查规则
     * @return 审查规则集合
     */
    @Override
    public List<ChatReviewRule> selectChatReviewRuleList(ChatReviewRule chatReviewRule)
    {
        return chatReviewRuleMapper.selectChatReviewRuleList(chatReviewRule);
    }

    /**
     * 新增审查规则
     * 
     * @param chatReviewRule 审查规则
     * @return 结果
     */
    @Override
    public int insertChatReviewRule(ChatReviewRule chatReviewRule)
    {
        return chatReviewRuleMapper.insertChatReviewRule(chatReviewRule);
    }

    /**
     * 修改审查规则
     * 
     * @param chatReviewRule 审查规则
     * @return 结果
     */
    @Override
    public int updateChatReviewRule(ChatReviewRule chatReviewRule)
    {
        return chatReviewRuleMapper.updateChatReviewRule(chatReviewRule);
    }

    /**
     * 批量删除审查规则
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteChatReviewRuleByIds(String ids)
    {
        return chatReviewRuleMapper.deleteChatReviewRuleByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除审查规则信息
     * 
     * @param ruleId 审查规则ID
     * @return 结果
     */
    @Override
    public int deleteChatReviewRuleById(Long ruleId)
    {
        return chatReviewRuleMapper.deleteChatReviewRuleById(ruleId);
    }
    
    /**
     * 查询所有启用的审查规则
     * 
     * @return 审查规则集合
     */
    @Override
    public List<ChatReviewRule> selectAllActiveReviewRules()
    {
        ChatReviewRule chatReviewRule = new ChatReviewRule();
        chatReviewRule.setStatus("0");
        return chatReviewRuleMapper.selectChatReviewRuleList(chatReviewRule);
    }
    
    /**
     * 根据类型查询审查规则
     * 
     * @param ruleType 规则类型
     * @return 审查规则集合
     */
    @Override
    public List<ChatReviewRule> selectReviewRulesByType(String ruleType)
    {
        ChatReviewRule chatReviewRule = new ChatReviewRule();
        chatReviewRule.setStatus("0");
        chatReviewRule.setRuleType(ruleType);
        return chatReviewRuleMapper.selectChatReviewRuleList(chatReviewRule);
    }
}