/**
 * -----------------------------------
* 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.admin.controller;

import java.util.Map;

import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.xxjlpt.modules.admin.entity.SensitiveEntity;
import io.xxjlpt.modules.admin.service.SensitiveService;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.common.utils.R;



/**
 * 敏感词库信息表
 *
 * @author wyf

 * @date 2022-10-28 13:40:57
 */
@RestController
@RequestMapping("admin/sensitive")
public class SensitiveController {
    @Autowired
    private SensitiveService sensitiveService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    @RequiresPermissions("admin:sensitive:list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = sensitiveService.queryPage(params);

        return R.ok().put("page", page);
    }


    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
    @RequiresPermissions("admin:sensitive:info")
    public R info(@PathVariable("id") Long id){
		SensitiveEntity sensitive = sensitiveService.getById(id);

        return R.ok().put("sensitive", sensitive);
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @RequiresPermissions("admin:sensitive:update")
    public R update(@RequestBody SensitiveEntity sensitive){
		sensitiveService.updateById(sensitive);

        return R.ok();
    }



}
