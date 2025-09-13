package com.ruoyi.web.Lottery3dWinRule.controller;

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
import com.ruoyi.web.Lottery3dWinRule.domain.Lottery3dWinRule;
import com.ruoyi.web.Lottery3dWinRule.service.ILottery3dWinRuleService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 福彩3D中奖规则Controller
 * 
 * @author YY
 * @date 2025-09-13
 */
@RestController
@RequestMapping("/Lottery3dWinRule/Lottery3dWinRule")
public class Lottery3dWinRuleController extends BaseController
{
    @Autowired
    private ILottery3dWinRuleService lottery3dWinRuleService;

    /**
     * 查询福彩3D中奖规则列表
     */
    @PreAuthorize("@ss.hasPermi('Lottery3dWinRule:Lottery3dWinRule:list')")
    @GetMapping("/list")
    public TableDataInfo list(Lottery3dWinRule lottery3dWinRule)
    {
        startPage();
        List<Lottery3dWinRule> list = lottery3dWinRuleService.selectLottery3dWinRuleList(lottery3dWinRule);
        return getDataTable(list);
    }

    /**
     * 导出福彩3D中奖规则列表
     */
    @PreAuthorize("@ss.hasPermi('Lottery3dWinRule:Lottery3dWinRule:export')")
    @Log(title = "福彩3D中奖规则", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Lottery3dWinRule lottery3dWinRule)
    {
        List<Lottery3dWinRule> list = lottery3dWinRuleService.selectLottery3dWinRuleList(lottery3dWinRule);
        ExcelUtil<Lottery3dWinRule> util = new ExcelUtil<Lottery3dWinRule>(Lottery3dWinRule.class);
        util.exportExcel(response, list, "福彩3D中奖规则数据");
    }

    /**
     * 获取福彩3D中奖规则详细信息
     */
    @PreAuthorize("@ss.hasPermi('Lottery3dWinRule:Lottery3dWinRule:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(lottery3dWinRuleService.selectLottery3dWinRuleById(id));
    }

    /**
     * 新增福彩3D中奖规则
     */
    @PreAuthorize("@ss.hasPermi('Lottery3dWinRule:Lottery3dWinRule:add')")
    @Log(title = "福彩3D中奖规则", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Lottery3dWinRule lottery3dWinRule)
    {
        return toAjax(lottery3dWinRuleService.insertLottery3dWinRule(lottery3dWinRule));
    }

    /**
     * 修改福彩3D中奖规则
     */
    @PreAuthorize("@ss.hasPermi('Lottery3dWinRule:Lottery3dWinRule:edit')")
    @Log(title = "福彩3D中奖规则", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Lottery3dWinRule lottery3dWinRule)
    {
        return toAjax(lottery3dWinRuleService.updateLottery3dWinRule(lottery3dWinRule));
    }

    /**
     * 删除福彩3D中奖规则
     */
    @PreAuthorize("@ss.hasPermi('Lottery3dWinRule:Lottery3dWinRule:remove')")
    @Log(title = "福彩3D中奖规则", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(lottery3dWinRuleService.deleteLottery3dWinRuleByIds(ids));
    }
}
