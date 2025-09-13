package com.ruoyi.web.ssq_win_rule.controller;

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
import com.ruoyi.web.ssq_win_rule.domain.SsqWinRule;
import com.ruoyi.web.ssq_win_rule.service.ISsqWinRuleService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 双色球中奖规则Controller
 * 
 * @author YY
 * @date 2025-09-13
 */
@RestController
@RequestMapping("/ssq_win_rule/rule")
public class SsqWinRuleController extends BaseController
{
    @Autowired
    private ISsqWinRuleService ssqWinRuleService;

    /**
     * 查询双色球中奖规则列表
     */
    @PreAuthorize("@ss.hasPermi('ssq_win_rule:rule:list')")
    @GetMapping("/list")
    public TableDataInfo list(SsqWinRule ssqWinRule)
    {
        startPage();
        List<SsqWinRule> list = ssqWinRuleService.selectSsqWinRuleList(ssqWinRule);
        return getDataTable(list);
    }

    /**
     * 导出双色球中奖规则列表
     */
    @PreAuthorize("@ss.hasPermi('ssq_win_rule:rule:export')")
    @Log(title = "双色球中奖规则", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SsqWinRule ssqWinRule)
    {
        List<SsqWinRule> list = ssqWinRuleService.selectSsqWinRuleList(ssqWinRule);
        ExcelUtil<SsqWinRule> util = new ExcelUtil<SsqWinRule>(SsqWinRule.class);
        util.exportExcel(response, list, "双色球中奖规则数据");
    }

    /**
     * 获取双色球中奖规则详细信息
     */
    @PreAuthorize("@ss.hasPermi('ssq_win_rule:rule:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(ssqWinRuleService.selectSsqWinRuleById(id));
    }

    /**
     * 新增双色球中奖规则
     */
    @PreAuthorize("@ss.hasPermi('ssq_win_rule:rule:add')")
    @Log(title = "双色球中奖规则", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SsqWinRule ssqWinRule)
    {
        return toAjax(ssqWinRuleService.insertSsqWinRule(ssqWinRule));
    }

    /**
     * 修改双色球中奖规则
     */
    @PreAuthorize("@ss.hasPermi('ssq_win_rule:rule:edit')")
    @Log(title = "双色球中奖规则", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SsqWinRule ssqWinRule)
    {
        return toAjax(ssqWinRuleService.updateSsqWinRule(ssqWinRule));
    }

    /**
     * 删除双色球中奖规则
     */
    @PreAuthorize("@ss.hasPermi('ssq_win_rule:rule:remove')")
    @Log(title = "双色球中奖规则", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(ssqWinRuleService.deleteSsqWinRuleByIds(ids));
    }
}
