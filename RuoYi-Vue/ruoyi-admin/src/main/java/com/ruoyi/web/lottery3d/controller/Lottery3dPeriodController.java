package com.ruoyi.web.lottery3d.controller;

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
import com.ruoyi.web.lottery3d.domain.Lottery3dPeriod;
import com.ruoyi.web.lottery3d.service.ILottery3dPeriodService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 福彩3DController
 * 
 * @author YY
 * @date 2025-09-13
 */
@RestController
@RequestMapping("/period/period")
public class Lottery3dPeriodController extends BaseController
{
    @Autowired
    private ILottery3dPeriodService lottery3dPeriodService;

    /**
     * 查询福彩3D列表
     */
    @PreAuthorize("@ss.hasPermi('period:period:list')")
    @GetMapping("/list")
    public TableDataInfo list(Lottery3dPeriod lottery3dPeriod)
    {
        startPage();
        List<Lottery3dPeriod> list = lottery3dPeriodService.selectLottery3dPeriodList(lottery3dPeriod);
        return getDataTable(list);
    }

    /**
     * 导出福彩3D列表
     */
    @PreAuthorize("@ss.hasPermi('period:period:export')")
    @Log(title = "福彩3D", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Lottery3dPeriod lottery3dPeriod)
    {
        List<Lottery3dPeriod> list = lottery3dPeriodService.selectLottery3dPeriodList(lottery3dPeriod);
        ExcelUtil<Lottery3dPeriod> util = new ExcelUtil<Lottery3dPeriod>(Lottery3dPeriod.class);
        util.exportExcel(response, list, "福彩3D数据");
    }

    /**
     * 获取福彩3D详细信息
     */
    @PreAuthorize("@ss.hasPermi('period:period:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(lottery3dPeriodService.selectLottery3dPeriodById(id));
    }

    /**
     * 新增福彩3D
     */
    @PreAuthorize("@ss.hasPermi('period:period:add')")
    @Log(title = "福彩3D", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Lottery3dPeriod lottery3dPeriod)
    {
        return toAjax(lottery3dPeriodService.insertLottery3dPeriod(lottery3dPeriod));
    }

    /**
     * 修改福彩3D
     */
    @PreAuthorize("@ss.hasPermi('period:period:edit')")
    @Log(title = "福彩3D", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Lottery3dPeriod lottery3dPeriod)
    {
        return toAjax(lottery3dPeriodService.updateLottery3dPeriod(lottery3dPeriod));
    }

    /**
     * 删除福彩3D
     */
    @PreAuthorize("@ss.hasPermi('period:period:remove')")
    @Log(title = "福彩3D", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(lottery3dPeriodService.deleteLottery3dPeriodByIds(ids));
    }
}
