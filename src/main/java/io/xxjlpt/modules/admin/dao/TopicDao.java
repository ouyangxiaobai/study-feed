/**
 * -----------------------------------
* 学习交流平台
 */
package io.xxjlpt.modules.admin.dao;

import io.xxjlpt.modules.admin.entity.TopicEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 
 * 
 * @author wyf

 * @date 2022-10-21 17:01:12
 */
@Mapper
public interface TopicDao extends BaseMapper<TopicEntity> {
	
}
