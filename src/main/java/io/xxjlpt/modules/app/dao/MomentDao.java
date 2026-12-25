/**
 * -----------------------------------
* 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.app.dao;

import io.xxjlpt.modules.app.entity.MomentEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 动态表
 * 
 * @author wyf

 * @date 2022-10-05 14:23:11
 */
@Mapper
public interface MomentDao extends BaseMapper<MomentEntity> {
	
}
