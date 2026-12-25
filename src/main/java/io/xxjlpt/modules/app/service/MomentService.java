/**
 * -----------------------------------
 * 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.modules.app.entity.MomentEntity;

import java.util.Map;

/**
 * 动态表
 *
 * @author wyf

 * @date 2022-10-05 14:23:11
 */
public interface MomentService extends IService<MomentEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

