package com.ruoyi.chat.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.chat.entity.KgRelation;
import com.ruoyi.chat.service.IKgRelationService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 知识图谱关系Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/chat/kg/relation")
public class KgRelationController extends com.ruoyi.framework.web.base.BaseController
{
    @Autowired
    private IKgRelationService kgRelationService;

    /**
     * 查询知识图谱关系列表
     */
    @GetMapping("/list")
    public TableDataInfo list(KgRelation kgRelation)
    {
        startPage();
        List<KgRelation> list = kgRelationService.selectKgRelationList(kgRelation);
        return getDataTable(list);
    }

    /**
     * 新增知识图谱关系
     */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody KgRelation kgRelation)
    {
        return toAjax(kgRelationService.insertKgRelation(kgRelation));
    }

    /**
     * 修改知识图谱关系
     */
    @PostMapping("/edit")
    public AjaxResult edit(@RequestBody KgRelation kgRelation)
    {
        return toAjax(kgRelationService.updateKgRelation(kgRelation));
    }

    /**
     * 删除知识图谱关系
     */
    @PostMapping("/remove")
    public AjaxResult remove(@RequestParam("ids") String ids)
    {
        return toAjax(kgRelationService.deleteKgRelationByIds(ids));
    }

    /**
     * 根据源实体ID查询关系
     */
    @GetMapping("/bySourceEntity")
    public AjaxResult bySourceEntity(@RequestParam("sourceEntityId") Long sourceEntityId)
    {
        List<KgRelation> list = kgRelationService.selectKgRelationBySourceEntityId(sourceEntityId);
        return AjaxResult.success(list);
    }

    /**
     * 根据目标实体ID查询关系
     */
    @GetMapping("/byTargetEntity")
    public AjaxResult byTargetEntity(@RequestParam("targetEntityId") Long targetEntityId)
    {
        List<KgRelation> list = kgRelationService.selectKgRelationByTargetEntityId(targetEntityId);
        return AjaxResult.success(list);
    }

    /**
     * 根据源实体和目标实体ID查询关系
     */
    @GetMapping("/bySourceAndTarget")
    public AjaxResult bySourceAndTarget(@RequestParam("sourceEntityId") Long sourceEntityId, @RequestParam("targetEntityId") Long targetEntityId)
    {
        KgRelation relation = kgRelationService.selectKgRelationBySourceAndTarget(sourceEntityId, targetEntityId);
        if (relation != null) {
            return AjaxResult.success(relation);
        } else {
            return AjaxResult.error("未找到该关系");
        }
    }
}