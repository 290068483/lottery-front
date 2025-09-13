package com.ruoyi.web.DltWinRule.controller;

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
import com.ruoyi.web.DltWinRule.domain.DltWinRule;
import com.ruoyi.web.DltWinRule.service.IDltWinRuleService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 大乐透中奖规则Controller
 * 
 * @author YY
 * @date 2025-09-13
 */
@RestController
@RequestMapping("/DltWinRule/DltWinRule")
public class DltWinRuleController extends BaseController
{
    @Autowired
    private IDltWinRuleService dltWinRuleService;

    /**
     * 查询大乐透中奖规则列表
     */
    @PreAuthorize("@ss.hasPermi('DltWinRule:DltWinRule:list')")
    @GetMapping("/list")
    public TableDataInfo list(DltWinRule dltWinRule)
    {
        startPage();
        List<DltWinRule> list = dltWinRuleService.selectDltWinRuleList(dltWinRule);
        return getDataTable(list);
    }

    /**
     * 导出大乐透中奖规则列表
     */
    @PreAuthorize("@ss.hasPermi('DltWinRule:DltWinRule:export')")
    @Log(title = "大乐透中奖规则", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DltWinRule dltWinRule)
    {
        List<DltWinRule> list = dltWinRuleService.selectDltWinRuleList(dltWinRule);
        ExcelUtil<DltWinRule> util = new ExcelUtil<DltWinRule>(DltWinRule.class);
        util.exportExcel(response, list, "大乐透中奖规则数据");
    }

    /**
     * 获取大乐透中奖规则详细信息
     */
    @PreAuthorize("@ss.hasPermi('DltWinRule:DltWinRule:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(dltWinRuleService.selectDltWinRuleById(id));
    }

    /**
     * 新增大乐透中奖规则
     */
    @PreAuthorize("@ss.hasPermi('DltWinRule:DltWinRule:add')")
    @Log(title = "大乐透中奖规则", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DltWinRule dltWinRule)
    {
        return toAjax(dltWinRuleService.insertDltWinRule(dltWinRule));
    }

    /**
     * 修改大乐透中奖规则
     */
    @PreAuthorize("@ss.hasPermi('DltWinRule:DltWinRule:edit')")
    @Log(title = "大乐透中奖规则", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DltWinRule dltWinRule)
    {
        return toAjax(dltWinRuleService.updateDltWinRule(dltWinRule));
    }

    /**
     * 删除大乐透中奖规则
     */
    @PreAuthorize("@ss.hasPermi('DltWinRule:DltWinRule:remove')")
    @Log(title = "大乐透中奖规则", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(dltWinRuleService.deleteDltWinRuleByIds(ids));
    }
}
