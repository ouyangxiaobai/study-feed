/**
 * -----------------------------------
* 学习交流平台
 */
package io.xxjlpt.modules.admin.dao;

import io.xxjlpt.modules.admin.entity.SensitiveEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 敏感词库信息表
 * 
 * @author wyf

 * @date 2022-10-28 13:40:57
 */
@Mapper
public interface SensitiveDao extends BaseMapper<SensitiveEntity> {
	
}
