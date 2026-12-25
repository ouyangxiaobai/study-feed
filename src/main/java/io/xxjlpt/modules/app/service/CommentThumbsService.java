/**
 * -----------------------------------
 * 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.modules.admin.entity.AppUserEntity;
import io.xxjlpt.modules.app.entity.CommentThumbsEntity;
import io.xxjlpt.modules.app.form.AddThumbsForm;

import java.util.Map;

/**
 * 
 *
 * @author wyf

 * @date 2022-10-25 19:00:24
 */
public interface CommentThumbsService extends IService<CommentThumbsEntity> {

    PageUtils queryPage(Map<String, Object> params);

    Boolean isThumbs(Integer uid, Long id);

    Integer getThumbsCount(Long id);

    void addThumbs(AddThumbsForm request, AppUserEntity user);

    void cancelThumbs(AddThumbsForm request, AppUserEntity user);
}

