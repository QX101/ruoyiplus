package com.ruoyi.chat.mapper;

import java.util.List;
import com.ruoyi.chat.entity.AiRole;

/**
 * AI角色Mapper接口
 * 
 * @author ruoyi
 */
public interface AiRoleMapper
{
    /**
     * 查询AI角色
     * 
     * @param roleId AI角色ID
     * @return AI角色
     */
    public AiRole selectAiRoleById(Long roleId);

    /**
     * 查询AI角色列表
     * 
     * @param aiRole AI角色
     * @return AI角色集合
     */
    public List<AiRole> selectAiRoleList(AiRole aiRole);

    /**
     * 新增AI角色
     * 
     * @param aiRole AI角色
     * @return 结果
     */
    public int insertAiRole(AiRole aiRole);

    /**
     * 修改AI角色
     * 
     * @param aiRole AI角色
     * @return 结果
     */
    public int updateAiRole(AiRole aiRole);

    /**
     * 批量删除AI角色
     * 
     * @param roleIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteAiRoleByIds(Long[] roleIds);

    /**
     * 删除AI角色信息
     * 
     * @param roleId AI角色ID
     * @return 结果
     */
    public int deleteAiRoleById(Long roleId);
    
    /**
     * 查询所有可用的AI角色
     * 
     * @return AI角色集合
     */
    public List<AiRole> selectActiveAiRoles();
    
    /**
     * 根据会话ID查询该会话中的AI角色
     * 
     * @param conversationId 会话ID
     * @return AI角色集合
     */
    public List<AiRole> selectAiRolesByConversationId(Long conversationId);
    
    /**
     * 为会话添加AI角色
     * 
     * @param conversationId 会话ID
     * @param roleId AI角色ID
     * @return 结果
     */
    public int addRoleToConversation(Long conversationId, Long roleId);
    
    /**
     * 从会话中移除AI角色
     * 
     * @param conversationId 会话ID
     * @param roleId AI角色ID
     * @return 结果
     */
    public int removeRoleFromConversation(Long conversationId, Long roleId);
    
    /**
     * 激活会话中的AI角色
     * 
     * @param conversationId 会话ID
     * @param roleId AI角色ID
     * @return 结果
     */
    public int activateRoleInConversation(Long conversationId, Long roleId);
    
    /**
     * 停用会话中的AI角色
     * 
     * @param conversationId 会话ID
     * @param roleId AI角色ID
     * @return 结果
     */
    public int deactivateRoleInConversation(Long conversationId, Long roleId);
}