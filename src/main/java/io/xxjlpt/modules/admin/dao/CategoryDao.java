/**
 * -----------------------------------
* 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.admin.dao;

import io.xxjlpt.modules.admin.entity.CategoryEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 
 * 
 * @author wyf

 * @date 2022-10-21 14:32:52
 */
@Mapper
public interface CategoryDao extends BaseMapper<CategoryEntity> {
	
}
