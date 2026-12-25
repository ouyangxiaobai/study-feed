/**
 * -----------------------------------
 * 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.app.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.modules.admin.entity.AppUserEntity;
import io.xxjlpt.modules.app.entity.PostCollectionEntity;
import io.xxjlpt.modules.app.form.AddCollectionForm;

import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author wyf

 * @date 2022-10-24 20:49:32
 */
public interface PostCollectionService extends IService<PostCollectionEntity> {

    PageUtils queryPage(Map<String, Object> params);

    Integer collectCount(Integer postId);

    Boolean isCollection(Integer uid,Integer postId);

    void cancelCollection(AddCollectionForm request, AppUserEntity user);

    List<Integer> getPostListByUid(Integer uid);
}

