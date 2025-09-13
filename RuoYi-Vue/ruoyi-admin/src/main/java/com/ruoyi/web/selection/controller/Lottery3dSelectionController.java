package com.ruoyi.web.selection.controller;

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
import com.ruoyi.web.selection.domain.Lottery3dSelection;
import com.ruoyi.web.selection.service.ILottery3dSelectionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * selectionController
 * 
 * @author YY
 * @date 2025-09-13
 */
@RestController
@RequestMapping("/selection/selection")
public class Lottery3dSelectionController extends BaseController
{
    @Autowired
    private ILottery3dSelectionService lottery3dSelectionService;

    /**
     * 查询selection列表
     */
    @PreAuthorize("@ss.hasPermi('selection:selection:list')")
    @GetMapping("/list")
    public TableDataInfo list(Lottery3dSelection lottery3dSelection)
    {
        startPage();
        List<Lottery3dSelection> list = lottery3dSelectionService.selectLottery3dSelectionList(lottery3dSelection);
        return getDataTable(list);
    }

    /**
     * 导出selection列表
     */
    @PreAuthorize("@ss.hasPermi('selection:selection:export')")
    @Log(title = "selection", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Lottery3dSelection lottery3dSelection)
    {
        List<Lottery3dSelection> list = lottery3dSelectionService.selectLottery3dSelectionList(lottery3dSelection);
        ExcelUtil<Lottery3dSelection> util = new ExcelUtil<Lottery3dSelection>(Lottery3dSelection.class);
        util.exportExcel(response, list, "selection数据");
    }

    /**
     * 获取selection详细信息
     */
    @PreAuthorize("@ss.hasPermi('selection:selection:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(lottery3dSelectionService.selectLottery3dSelectionById(id));
    }

    /**
     * 新增selection
     */
    @PreAuthorize("@ss.hasPermi('selection:selection:add')")
    @Log(title = "selection", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Lottery3dSelection lottery3dSelection)
    {
        return toAjax(lottery3dSelectionService.insertLottery3dSelection(lottery3dSelection));
    }

    /**
     * 修改selection
     */
    @PreAuthorize("@ss.hasPermi('selection:selection:edit')")
    @Log(title = "selection", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Lottery3dSelection lottery3dSelection)
    {
        return toAjax(lottery3dSelectionService.updateLottery3dSelection(lottery3dSelection));
    }

    /**
     * 删除selection
     */
    @PreAuthorize("@ss.hasPermi('selection:selection:remove')")
    @Log(title = "selection", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(lottery3dSelectionService.deleteLottery3dSelectionByIds(ids));
    }
}
