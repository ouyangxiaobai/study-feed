/**
 * -----------------------------------
* 学习交流平台
 */
package io.xxjlpt.modules.admin.dao;

import io.xxjlpt.modules.admin.entity.CommentEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 
 * 
 * @author wyf

 * @date 2022-10-24 21:29:22
 */
@Mapper
public interface CommentDao extends BaseMapper<CommentEntity> {
	
}
