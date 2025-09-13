package com.ruoyi.web.SsqPeriod.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.web.SsqPeriod.domain.SsqPeriod;
import com.ruoyi.web.SsqPeriod.service.ISsqPeriodService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * SsqPeriodController
 * 
 * @author YY
 * @date 2025-09-13
 */
@RestController
@RequestMapping("/SsqPeriod/SsqPeriod")
public class SsqPeriodController extends BaseController
{
    @Autowired
    private ISsqPeriodService ssqPeriodService;

    /**
     * 查询SsqPeriod列表
     */
    @PreAuthorize("@ss.hasPermi('SsqPeriod:SsqPeriod:list')")
    @GetMapping("/list")
    public TableDataInfo list(SsqPeriod ssqPeriod)
    {
        startPage();
        List<SsqPeriod> list = ssqPeriodService.selectSsqPeriodList(ssqPeriod);
        return getDataTable(list);
    }

    /**
     * 导出SsqPeriod列表
     */
    @PreAuthorize("@ss.hasPermi('SsqPeriod:SsqPeriod:export')")
    @Log(title = "SsqPeriod", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SsqPeriod ssqPeriod)
    {
        List<SsqPeriod> list = ssqPeriodService.selectSsqPeriodList(ssqPeriod);
        ExcelUtil<SsqPeriod> util = new ExcelUtil<SsqPeriod>(SsqPeriod.class);
        util.exportExcel(response, list, "SsqPeriod数据");
    }

    /**
     * 获取SsqPeriod详细信息
     */
    @PreAuthorize("@ss.hasPermi('SsqPeriod:SsqPeriod:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(ssqPeriodService.selectSsqPeriodById(id));
    }

    /**
     * 新增SsqPeriod
     */
    @PreAuthorize("@ss.hasPermi('SsqPeriod:SsqPeriod:add')")
    @Log(title = "SsqPeriod", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SsqPeriod ssqPeriod)
    {
        return toAjax(ssqPeriodService.insertSsqPeriod(ssqPeriod));
    }

    /**
     * 修改SsqPeriod
     */
    @PreAuthorize("@ss.hasPermi('SsqPeriod:SsqPeriod:edit')")
    @Log(title = "SsqPeriod", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SsqPeriod ssqPeriod)
    {
        return toAjax(ssqPeriodService.updateSsqPeriod(ssqPeriod));
    }

    /**
     * 删除SsqPeriod
     */
    @PreAuthorize("@ss.hasPermi('SsqPeriod:SsqPeriod:remove')")
    @Log(title = "SsqPeriod", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(ssqPeriodService.deleteSsqPeriodByIds(ids));
    }
}
