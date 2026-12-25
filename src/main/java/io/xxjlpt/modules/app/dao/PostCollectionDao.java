/**
 * -----------------------------------
* 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.app.dao;

import io.xxjlpt.modules.app.entity.PostCollectionEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 
 * 
 * @author wyf

 * @date 2022-10-24 20:49:32
 */
@Mapper
public interface PostCollectionDao extends BaseMapper<PostCollectionEntity> {
	
}
