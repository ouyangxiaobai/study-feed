/**
 * -----------------------------------
 * 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.modules.app.entity.UserTopicEntity;

import java.util.Map;

/**
 * 
 *
 * @author wyf

 * @date 2022-10-23 21:24:46
 */
public interface UserTopicService extends IService<UserTopicEntity> {

    PageUtils queryPage(Map<String, Object> params);

}

