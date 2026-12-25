/**
 * -----------------------------------
* 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.modules.admin.entity.SensitiveEntity;

import java.util.Map;

/**
 * 敏感词库信息表
 *
 * @author wyf

 * @date 2022-10-28 13:40:57
 */
public interface SensitiveService extends IService<SensitiveEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

