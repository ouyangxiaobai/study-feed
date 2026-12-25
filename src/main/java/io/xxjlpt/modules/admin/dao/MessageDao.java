/**
 * -----------------------------------
* 学习交流平台
 */
package io.xxjlpt.modules.admin.dao;

import io.xxjlpt.modules.admin.entity.MessageEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 
 * 
 * @author wyf

 * @date 2022-10-26 13:15:30
 */
@Mapper
public interface MessageDao extends BaseMapper<MessageEntity> {
	
}
