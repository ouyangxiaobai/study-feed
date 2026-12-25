/**
 * -----------------------------------
 * 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.modules.app.entity.TopicTopEntity;

import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author wyf

 * @date 2022-10-23 20:33:29
 */
public interface TopicTopService extends IService<TopicTopEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<TopicTopEntity> findByTopicId(Integer id);
}

