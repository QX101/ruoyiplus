package com.ruoyi.chat.mapper;

import java.util.List;
import com.ruoyi.chat.entity.ChatReviewRule;

/**
 * 审查规则Mapper接口
 * 
 * @author ruoyi
 */
public interface ChatReviewRuleMapper
{
    /**
     * 查询审查规则
     * 
     * @param ruleId 审查规则ID
     * @return 审查规则
     */
    public ChatReviewRule selectChatReviewRuleById(Long ruleId);

    /**
     * 查询审查规则列表
     * 
     * @param chatReviewRule 审查规则
     * @return 审查规则集合
     */
    public List<ChatReviewRule> selectChatReviewRuleList(ChatReviewRule chatReviewRule);

    /**
     * 新增审查规则
     * 
     * @param chatReviewRule 审查规则
     * @return 结果
     */
    public int insertChatReviewRule(ChatReviewRule chatReviewRule);

    /**
     * 修改审查规则
     * 
     * @param chatReviewRule 审查规则
     * @return 结果
     */
    public int updateChatReviewRule(ChatReviewRule chatReviewRule);

    /**
     * 批量删除审查规则
     * 
     * @param ruleIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteChatReviewRuleByIds(String ruleIds);

    /**
     * 删除审查规则信息
     * 
     * @param ruleId 审查规则ID
     * @return 结果
     */
    public int deleteChatReviewRuleById(Long ruleId);
    
    /**
     * 查询所有启用的审查规则
     * 
     * @return 审查规则集合
     */
    public List<ChatReviewRule> selectAllActiveReviewRules();
    
    /**
     * 根据类型查询审查规则
     * 
     * @param ruleType 规则类型
     * @return 审查规则集合
     */
    public List<ChatReviewRule> selectReviewRulesByType(String ruleType);
}