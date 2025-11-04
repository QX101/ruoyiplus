package com.ruoyi.chat.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.chat.entity.KgEntity;
import com.ruoyi.chat.service.IKgEntityService;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 知识图谱实体Controller
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/chat/kg/entity")
public class KgEntityController extends com.ruoyi.framework.web.base.BaseController
{
    @Autowired
    private IKgEntityService kgEntityService;

    /**
     * 查询知识图谱实体列表
     */
    @GetMapping("/list")
    public TableDataInfo list(KgEntity kgEntity)
    {
        startPage();
        List<KgEntity> list = kgEntityService.selectKgEntityList(kgEntity);
        return getDataTable(list);
    }

    /**
     * 新增知识图谱实体
     */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody KgEntity kgEntity)
    {
        return toAjax(kgEntityService.insertKgEntity(kgEntity));
    }

    /**
     * 修改知识图谱实体
     */
    @PostMapping("/edit")
    public AjaxResult edit(@RequestBody KgEntity kgEntity)
    {
        return toAjax(kgEntityService.updateKgEntity(kgEntity));
    }

    /**
     * 删除知识图谱实体
     */
    @PostMapping("/remove")
    public AjaxResult remove(@RequestParam("ids") String ids)
    {
        return toAjax(kgEntityService.deleteKgEntityByIds(ids));
    }

    /**
     * 根据实体名称查询实体
     */
    @GetMapping("/searchByName")
    public AjaxResult searchByName(@RequestParam("entityName") String entityName)
    {
        KgEntity entity = kgEntityService.selectKgEntityByName(entityName);
        if (entity != null) {
            return AjaxResult.success(entity);
        } else {
            return AjaxResult.error("未找到该实体");
        }
    }

    /**
     * 批量新增知识图谱实体
     */
    @PostMapping("/batchAdd")
    public AjaxResult batchAdd(@RequestBody List<KgEntity> kgEntityList)
    {
        return toAjax(kgEntityService.batchInsertKgEntity(kgEntityList));
    }
}