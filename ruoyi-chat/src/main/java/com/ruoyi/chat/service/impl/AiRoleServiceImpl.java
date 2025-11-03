package com.ruoyi.chat.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.support.Convert;
import com.ruoyi.chat.entity.AiRole;
import com.ruoyi.chat.mapper.AiRoleMapper;
import com.ruoyi.chat.service.IAiRoleService;

/**
 * AI角色Service业务层处理
 * 
 * @author ruoyi
 */
@Service
public class AiRoleServiceImpl implements IAiRoleService
{
    @Autowired
    private AiRoleMapper aiRoleMapper;

    /**
     * 查询AI角色
     * 
     * @param roleId AI角色ID
     * @return AI角色
     */
    @Override
    public AiRole selectAiRoleById(Long roleId)
    {
        return aiRoleMapper.selectAiRoleById(roleId);
    }

    /**
     * 查询AI角色列表
     * 
     * @param aiRole AI角色
     * @return AI角色集合
     */
    @Override
    public List<AiRole> selectAiRoleList(AiRole aiRole)
    {
        return aiRoleMapper.selectAiRoleList(aiRole);
    }

    /**
     * 新增AI角色
     * 
     * @param aiRole AI角色
     * @return 结果
     */
    @Override
    public int insertAiRole(AiRole aiRole)
    {
        return aiRoleMapper.insertAiRole(aiRole);
    }

    /**
     * 修改AI角色
     * 
     * @param aiRole AI角色
     * @return 结果
     */
    @Override
    public int updateAiRole(AiRole aiRole)
    {
        return aiRoleMapper.updateAiRole(aiRole);
    }

    /**
     * 批量删除AI角色
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteAiRoleByIds(String ids)
    {
        return aiRoleMapper.deleteAiRoleByIds(Convert.toLongArray(ids));
    }

    /**
     * 删除AI角色信息
     * 
     * @param roleId AI角色ID
     * @return 结果
     */
    @Override
    public int deleteAiRoleById(Long roleId)
    {
        return aiRoleMapper.deleteAiRoleById(roleId);
    }
    
    /**
     * 查询所有可用的AI角色
     * 
     * @return AI角色集合
     */
    @Override
    public List<AiRole> selectActiveAiRoles()
    {
        AiRole aiRole = new AiRole();
        aiRole.setStatus("0"); // 0表示正常状态
        return aiRoleMapper.selectAiRoleList(aiRole);
    }
    
    /**
     * 根据会话ID查询该会话中的AI角色
     * 
     * @param conversationId 会话ID
     * @return AI角色集合
     */
    @Override
    public List<AiRole> selectAiRolesByConversationId(Long conversationId)
    {
        return aiRoleMapper.selectAiRolesByConversationId(conversationId);
    }
    
    /**
     * 为会话添加AI角色
     * 
     * @param conversationId 会话ID
     * @param roleId AI角色ID
     * @return 结果
     */
    @Override
    public int addRoleToConversation(Long conversationId, Long roleId)
    {
        return aiRoleMapper.addRoleToConversation(conversationId, roleId);
    }
    
    /**
     * 从会话中移除AI角色
     * 
     * @param conversationId 会话ID
     * @param roleId AI角色ID
     * @return 结果
     */
    @Override
    public int removeRoleFromConversation(Long conversationId, Long roleId)
    {
        return aiRoleMapper.removeRoleFromConversation(conversationId, roleId);
    }
    
    /**
     * 激活会话中的AI角色
     * 
     * @param conversationId 会话ID
     * @param roleId AI角色ID
     * @return 结果
     */
    @Override
    public int activateRoleInConversation(Long conversationId, Long roleId)
    {
        return aiRoleMapper.activateRoleInConversation(conversationId, roleId);
    }
    
    /**
     * 停用会话中的AI角色
     * 
     * @param conversationId 会话ID
     * @param roleId AI角色ID
     * @return 结果
     */
    @Override
    public int deactivateRoleInConversation(Long conversationId, Long roleId)
    {
        return aiRoleMapper.deactivateRoleInConversation(conversationId, roleId);
    }
}