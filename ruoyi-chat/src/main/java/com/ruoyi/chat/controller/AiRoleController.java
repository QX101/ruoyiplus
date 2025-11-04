package com.ruoyi.chat.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.base.AjaxResult;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.chat.entity.AiRole;
import com.ruoyi.chat.service.IAiRoleService;

/**
 * AI角色Controller
 * 
 * @author ruoyi
 */
@Controller
@RequestMapping("/chat/aiRole")
public class AiRoleController
{
    private String prefix = "chat/aiRole";

    @Autowired
    private IAiRoleService aiRoleService;

    /**
     * 查询AI角色列表
     */
    @PostMapping("/list")
    @ResponseBody
    public List<AiRole> list(AiRole aiRole)
    {
        return aiRoleService.selectAiRoleList(aiRole);
    }
    
    /**
     * 查询所有可用的AI角色
     */
    @GetMapping("/activeList")
    @ResponseBody
    public List<AiRole> activeList()
    {
        return aiRoleService.selectActiveAiRoles();
    }
    
    /**
     * 根据会话ID查询该会话中的AI角色
     */
    @GetMapping("/listByConversationId")
    @ResponseBody
    public List<AiRole> listByConversationId(Long conversationId)
    {
        return aiRoleService.selectAiRolesByConversationId(conversationId);
    }

    /**
     * 新增保存AI角色
     */
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(AiRole aiRole)
    {
        return toAjax(aiRoleService.insertAiRole(aiRole));
    }

    /**
     * 修改保存AI角色
     */
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(AiRole aiRole)
    {
        return toAjax(aiRoleService.updateAiRole(aiRole));
    }

    /**
     * 删除AI角色
     */
    @PostMapping("/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(aiRoleService.deleteAiRoleByIds(ids));
    }
    
    /**
     * 为会话添加AI角色
     */
    @PostMapping("/addRoleToConversation")
    @ResponseBody
    public AjaxResult addRoleToConversation(Long conversationId, Long roleId)
    {
        return toAjax(aiRoleService.addRoleToConversation(conversationId, roleId));
    }
    
    /**
     * 从会话中移除AI角色
     */
    @PostMapping("/removeRoleFromConversation")
    @ResponseBody
    public AjaxResult removeRoleFromConversation(Long conversationId, Long roleId)
    {
        return toAjax(aiRoleService.removeRoleFromConversation(conversationId, roleId));
    }
    
    /**
     * 激活会话中的AI角色
     */
    @PostMapping("/activateRoleInConversation")
    @ResponseBody
    public AjaxResult activateRoleInConversation(Long conversationId, Long roleId)
    {
        return toAjax(aiRoleService.activateRoleInConversation(conversationId, roleId));
    }
    
    /**
     * 停用会话中的AI角色
     */
    @PostMapping("/deactivateRoleInConversation")
    @ResponseBody
    public AjaxResult deactivateRoleInConversation(Long conversationId, Long roleId)
    {
        return toAjax(aiRoleService.deactivateRoleInConversation(conversationId, roleId));
    }
    
    /**
     * 响应请求结果
     * 
     * @param rows 影响行数
     * @return 响应结果
     */
    private AjaxResult toAjax(int rows)
    {
        return rows > 0 ? AjaxResult.success() : AjaxResult.error();
    }
}