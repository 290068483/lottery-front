package com.ruoyi.web.ssq_order.controller;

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
import com.ruoyi.web.ssq_order.domain.SsqOrder;
import com.ruoyi.web.ssq_order.service.ISsqOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * ssq_orderController
 * 
 * @author YY
 * @date 2025-09-13
 */
@RestController
@RequestMapping("/ssq_order/order")
public class SsqOrderController extends BaseController
{
    @Autowired
    private ISsqOrderService ssqOrderService;

    /**
     * 查询ssq_order列表
     */
    @PreAuthorize("@ss.hasPermi('ssq_order:order:list')")
    @GetMapping("/list")
    public TableDataInfo list(SsqOrder ssqOrder)
    {
        startPage();
        List<SsqOrder> list = ssqOrderService.selectSsqOrderList(ssqOrder);
        return getDataTable(list);
    }

    /**
     * 导出ssq_order列表
     */
    @PreAuthorize("@ss.hasPermi('ssq_order:order:export')")
    @Log(title = "ssq_order", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SsqOrder ssqOrder)
    {
        List<SsqOrder> list = ssqOrderService.selectSsqOrderList(ssqOrder);
        ExcelUtil<SsqOrder> util = new ExcelUtil<SsqOrder>(SsqOrder.class);
        util.exportExcel(response, list, "ssq_order数据");
    }

    /**
     * 获取ssq_order详细信息
     */
    @PreAuthorize("@ss.hasPermi('ssq_order:order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(ssqOrderService.selectSsqOrderById(id));
    }

    /**
     * 新增ssq_order
     */
    @PreAuthorize("@ss.hasPermi('ssq_order:order:add')")
    @Log(title = "ssq_order", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SsqOrder ssqOrder)
    {
        return toAjax(ssqOrderService.insertSsqOrder(ssqOrder));
    }

    /**
     * 修改ssq_order
     */
    @PreAuthorize("@ss.hasPermi('ssq_order:order:edit')")
    @Log(title = "ssq_order", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SsqOrder ssqOrder)
    {
        return toAjax(ssqOrderService.updateSsqOrder(ssqOrder));
    }

    /**
     * 删除ssq_order
     */
    @PreAuthorize("@ss.hasPermi('ssq_order:order:remove')")
    @Log(title = "ssq_order", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(ssqOrderService.deleteSsqOrderByIds(ids));
    }
}
