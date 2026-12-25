/**
 * -----------------------------------
* 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.modules.admin.entity.MessageEntity;

import java.util.Map;

/**
 * 
 *
 * @author wyf

 * @date 2022-10-26 13:15:30
 */
public interface MessageService extends IService<MessageEntity> {

    PageUtils queryPage(Map<String, Object> params);


}

