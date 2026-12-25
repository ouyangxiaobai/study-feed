/**
 * -----------------------------------
 * 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.app.controller;

import io.xxjlpt.common.utils.R;
import io.xxjlpt.modules.admin.entity.SystemEntity;
import io.xxjlpt.modules.admin.service.SystemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author wyf
 * @date 2022/8/17 12:07
 */

@RestController
@RequestMapping("app/system")
public class AppSystemConfigController {

    @Autowired
    private SystemService systemService;

    @GetMapping("/miniConfig")
    public R miniConfig(){
        SystemEntity system = systemService.lambdaQuery()
                .eq(SystemEntity::getConfig, "miniapp")
                .one();
        return R.ok().put("logo",system.getIntro());
    }

}
