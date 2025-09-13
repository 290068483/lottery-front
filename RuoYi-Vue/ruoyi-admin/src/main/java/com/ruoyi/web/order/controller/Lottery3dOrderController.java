package com.ruoyi.web.order.controller;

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
import com.ruoyi.web.order.domain.Lottery3dOrder;
import com.ruoyi.web.order.service.ILottery3dOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * orderController
 * 
 * @author YY
 * @date 2025-09-13
 */
@RestController
@RequestMapping("/order/order")
public class Lottery3dOrderController extends BaseController
{
    @Autowired
    private ILottery3dOrderService lottery3dOrderService;

    /**
     * 查询order列表
     */
    @PreAuthorize("@ss.hasPermi('order:order:list')")
    @GetMapping("/list")
    public TableDataInfo list(Lottery3dOrder lottery3dOrder)
    {
        startPage();
        List<Lottery3dOrder> list = lottery3dOrderService.selectLottery3dOrderList(lottery3dOrder);
        return getDataTable(list);
    }

    /**
     * 导出order列表
     */
    @PreAuthorize("@ss.hasPermi('order:order:export')")
    @Log(title = "order", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Lottery3dOrder lottery3dOrder)
    {
        List<Lottery3dOrder> list = lottery3dOrderService.selectLottery3dOrderList(lottery3dOrder);
        ExcelUtil<Lottery3dOrder> util = new ExcelUtil<Lottery3dOrder>(Lottery3dOrder.class);
        util.exportExcel(response, list, "order数据");
    }

    /**
     * 获取order详细信息
     */
    @PreAuthorize("@ss.hasPermi('order:order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(lottery3dOrderService.selectLottery3dOrderById(id));
    }

    /**
     * 新增order
     */
    @PreAuthorize("@ss.hasPermi('order:order:add')")
    @Log(title = "order", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Lottery3dOrder lottery3dOrder)
    {
        return toAjax(lottery3dOrderService.insertLottery3dOrder(lottery3dOrder));
    }

    /**
     * 修改order
     */
    @PreAuthorize("@ss.hasPermi('order:order:edit')")
    @Log(title = "order", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Lottery3dOrder lottery3dOrder)
    {
        return toAjax(lottery3dOrderService.updateLottery3dOrder(lottery3dOrder));
    }

    /**
     * 删除order
     */
    @PreAuthorize("@ss.hasPermi('order:order:remove')")
    @Log(title = "order", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(lottery3dOrderService.deleteLottery3dOrderByIds(ids));
    }
}
