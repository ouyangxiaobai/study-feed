/**
 * -----------------------------------
* 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.xxjlpt.common.response.PostDetailResponse;
import io.xxjlpt.common.response.PostListResponse;
import io.xxjlpt.common.utils.AppPageUtils;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.modules.admin.entity.AppUserEntity;
import io.xxjlpt.modules.admin.entity.PostEntity;
import io.xxjlpt.modules.app.form.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 
 *
 * @author wyf

 * @date 2022-10-23 20:49:55
 */
public interface PostService extends IService<PostEntity> {

    PageUtils queryPage(Map<String, Object> params);
    List<HashMap> homeEcharts(Map<String, Object> params);

    void deleteByAdmin(List<Integer> integers);

    Integer getPostNumByUid(Integer uid);

    AppPageUtils lastPost(Integer page);

    AppPageUtils followUserPost(Integer page, AppUserEntity user);

    void addCollection(AddCollectionForm request, AppUserEntity user);

    AppPageUtils myPost(Integer page, AppUserEntity user);

    AppPageUtils myCollectPost(Integer page,AppUserEntity user);

    PostDetailResponse detail(Integer id);

    void addComment(AddCommentForm request, AppUserEntity user);

    Integer addPost(AddPostForm request, AppUserEntity user);

    AppPageUtils queryPageList(PostListForm request, AppUserEntity user);
}

