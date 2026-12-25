/**
 * -----------------------------------
* 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.modules.admin.entity.TopicEntity;

import java.util.Map;

/**
 * 
 *
 * @author wyf

 * @date 2022-10-21 17:01:12
 */
public interface TopicService extends IService<TopicEntity> {

    PageUtils queryPage(Map<String, Object> params);



}

