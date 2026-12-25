/**
 * -----------------------------------
* 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.admin.dao;

import io.xxjlpt.modules.admin.entity.AppUserEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 
 * 
 * @author wyf

 * @date 2022-10-20 12:10:43
 */
@Mapper
public interface AppUserDao extends BaseMapper<AppUserEntity> {
	
}
