/**
 * -----------------------------------
 * 学校交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.admin.controller;

import java.util.Arrays;
import java.util.Map;

import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import io.xxjlpt.modules.admin.entity.CategoryEntity;
import io.xxjlpt.modules.admin.service.CategoryService;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.common.utils.R;



/**
 * 
 * @author wyf

 * @date 2022-10-21 14:32:52
 */
@RestController
@RequestMapping("admin/category")
public class CategoryController {


    @Autowired
    private CategoryService categoryService;

    /**
     * 列表
     */
    @GetMapping("/list")
    @RequiresPermissions("admin:category:list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = categoryService.queryPage(params);

        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @GetMapping("/info/{cateId}")
    @RequiresPermissions("admin:category:info")
    public R info(@PathVariable("cateId") Integer cateId){
		CategoryEntity category = categoryService.getById(cateId);

        return R.ok().put("category", category);
    }

    /**
     * 保存
     */
    @PostMapping("/save")
    @RequiresPermissions("admin:category:save")
    public R save(@RequestBody CategoryEntity category){

		categoryService.saveCategory(category);

        return R.ok();
    }

    /**
     * 修改
     */
    @PostMapping("/update")
    @RequiresPermissions("admin:category:update")
    public R update(@RequestBody CategoryEntity category){
		categoryService.updateById(category);

        return R.ok();
    }

    /**
     * 删除
     */
    @PostMapping("/delete")
    @RequiresPermissions("admin:category:delete")
    public R delete(@RequestBody Integer[] cateIds){
		categoryService.removeByIds(Arrays.asList(cateIds));

        return R.ok();
    }

}
