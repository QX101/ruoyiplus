package com.ruoyi.chat.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.chat.entity.KgEntityMessage;
import com.ruoyi.chat.service.IKgEntityMessageService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 实体消息关联Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/chat/kg/entityMessage")
public class KgEntityMessageController extends com.ruoyi.framework.web.base.BaseController
{
    @Autowired
    private IKgEntityMessageService kgEntityMessageService;

    /**
     * 查询实体消息关联列表
     */
    @GetMapping("/list")
    public TableDataInfo list(KgEntityMessage kgEntityMessage)
    {
        startPage();
        List<KgEntityMessage> list = kgEntityMessageService.selectKgEntityMessageList(kgEntityMessage);
        return getDataTable(list);
    }

    /**
     * 新增实体消息关联
     */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody KgEntityMessage kgEntityMessage)
    {
        return toAjax(kgEntityMessageService.insertKgEntityMessage(kgEntityMessage));
    }

    /**
     * 修改实体消息关联
     */
    @PostMapping("/edit")
    public AjaxResult edit(@RequestBody KgEntityMessage kgEntityMessage)
    {
        return toAjax(kgEntityMessageService.updateKgEntityMessage(kgEntityMessage));
    }

    /**
     * 删除实体消息关联
     */
    @PostMapping("/remove")
    public AjaxResult remove(@RequestParam("ids") String ids)
    {
        return toAjax(kgEntityMessageService.deleteKgEntityMessageByIds(ids));
    }

    /**
     * 根据实体ID查询关联消息
     */
    @GetMapping("/byEntity")
    public AjaxResult byEntity(@RequestParam("entityId") Long entityId)
    {
        List<KgEntityMessage> list = kgEntityMessageService.selectKgEntityMessageByEntityId(entityId);
        return AjaxResult.success(list);
    }

    /**
     * 根据消息ID查询关联实体
     */
    @GetMapping("/byMessage")
    public AjaxResult byMessage(@RequestParam("messageId") Long messageId)
    {
        List<KgEntityMessage> list = kgEntityMessageService.selectKgEntityMessageByMessageId(messageId);
        return AjaxResult.success(list);
    }

    /**
     * 批量新增实体消息关联
     */
    @PostMapping("/batchAdd")
    public AjaxResult batchAdd(@RequestBody List<KgEntityMessage> kgEntityMessageList)
    {
        return toAjax(kgEntityMessageService.batchInsertKgEntityMessage(kgEntityMessageList));
    }
}