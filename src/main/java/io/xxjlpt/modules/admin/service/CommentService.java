/**
 * -----------------------------------
* 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.xxjlpt.common.utils.AppPageUtils;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.modules.admin.entity.CommentEntity;

import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author wyf

 * @date 2022-10-24 21:29:22
 */
public interface CommentService extends IService<CommentEntity> {

    PageUtils queryPage(Map<String, Object> params);

    Integer getCountByTopicId(Integer id);

    void deleteByAdmin(List<Long> longs);

    Integer getCountByPostId(Integer id);

    AppPageUtils queryCommentPage(Integer postId, Integer page);
}

