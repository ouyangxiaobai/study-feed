/**
 * -----------------------------------
 * 学校交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.app.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import io.xxjlpt.modules.app.entity.UserEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户
 *
 */
@Mapper
public interface UserDao extends BaseMapper<UserEntity> {

}
