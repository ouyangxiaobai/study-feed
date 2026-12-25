/**
 * -----------------------------------
* 学习交流平台
 */
package io.xxjlpt.modules.admin.dao;

import io.xxjlpt.modules.admin.entity.PostEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

/**
 * 
 * 
 * @author wyf

 * @date 2022-10-23 20:49:55
 */
@Mapper
public interface PostDao extends BaseMapper<PostEntity> {
    List<HashMap> homeEcharts();
	
}
