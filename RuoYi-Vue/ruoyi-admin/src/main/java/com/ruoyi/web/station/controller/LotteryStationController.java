package com.ruoyi.web.station.controller;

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
import com.ruoyi.web.station.domain.LotteryStation;
import com.ruoyi.web.station.service.ILotteryStationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 彩票投注站信息Controller
 * 
 * @author YY
 * @date 2025-09-13
 */
@RestController
@RequestMapping("/station/station")
public class LotteryStationController extends BaseController
{
    @Autowired
    private ILotteryStationService lotteryStationService;

    /**
     * 查询彩票投注站信息列表
     */
    @PreAuthorize("@ss.hasPermi('station:station:list')")
    @GetMapping("/list")
    public TableDataInfo list(LotteryStation lotteryStation)
    {
        startPage();
        List<LotteryStation> list = lotteryStationService.selectLotteryStationList(lotteryStation);
        return getDataTable(list);
    }

    /**
     * 导出彩票投注站信息列表
     */
    @PreAuthorize("@ss.hasPermi('station:station:export')")
    @Log(title = "彩票投注站信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LotteryStation lotteryStation)
    {
        List<LotteryStation> list = lotteryStationService.selectLotteryStationList(lotteryStation);
        ExcelUtil<LotteryStation> util = new ExcelUtil<LotteryStation>(LotteryStation.class);
        util.exportExcel(response, list, "彩票投注站信息数据");
    }

    /**
     * 获取彩票投注站信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('station:station:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(lotteryStationService.selectLotteryStationById(id));
    }

    /**
     * 新增彩票投注站信息
     */
    @PreAuthorize("@ss.hasPermi('station:station:add')")
    @Log(title = "彩票投注站信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LotteryStation lotteryStation)
    {
        return toAjax(lotteryStationService.insertLotteryStation(lotteryStation));
    }

    /**
     * 修改彩票投注站信息
     */
    @PreAuthorize("@ss.hasPermi('station:station:edit')")
    @Log(title = "彩票投注站信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LotteryStation lotteryStation)
    {
        return toAjax(lotteryStationService.updateLotteryStation(lotteryStation));
    }

    /**
     * 删除彩票投注站信息
     */
    @PreAuthorize("@ss.hasPermi('station:station:remove')")
    @Log(title = "彩票投注站信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(lotteryStationService.deleteLotteryStationByIds(ids));
    }
}
