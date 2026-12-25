/**
 * -----------------------------------
 * 学校交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.app.dao;

import io.xxjlpt.modules.app.entity.UserTopicEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 
 * 
 * @author wyf

 * @date 2022-10-23 21:24:46
 */
@Mapper
public interface UserTopicDao extends BaseMapper<UserTopicEntity> {
	
}
