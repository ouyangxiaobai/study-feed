/**
 * -----------------------------------
 * 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.app.controller;

import cn.hutool.core.util.ObjectUtil;
import io.xxjlpt.common.response.PostDetailResponse;
import io.xxjlpt.common.utils.AppPageUtils;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.common.utils.R;
import io.xxjlpt.common.validator.ValidatorUtils;
import io.xxjlpt.modules.admin.entity.AppUserEntity;
import io.xxjlpt.modules.admin.service.PostService;
import io.xxjlpt.modules.app.annotation.Login;
import io.xxjlpt.modules.app.annotation.LoginUser;
import io.xxjlpt.modules.app.form.AddCollectionForm;
import io.xxjlpt.modules.app.form.AddCommentForm;
import io.xxjlpt.modules.app.form.AddPostForm;
import io.xxjlpt.modules.app.form.PostListForm;
import io.xxjlpt.modules.app.service.PostCollectionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.xxjlpt.modules.oss.service.SysOssService;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * @author wyf
 * @date 2022/7/27 14:18
 */
@Api(tags = "用户端——帖子")
@RestController
@RequestMapping("app/post")
public class AppPostController {

    @Autowired
    private PostService postService;
    @Autowired
    private PostCollectionService postCollectionService;

    @Autowired
    private SysOssService sysOssService;


    @GetMapping("/lastPost")
    @ApiOperation("最新动态列表")
    public R lastPost(@RequestParam Integer page){

        AppPageUtils pages =postService.lastPost(page);
        return R.ok().put("result", pages);
    }
    /**
     * 列表
     */
    @ApiOperation("文件列表")
    @GetMapping("/list")
    public R list(@RequestParam Map<String, Object> params){
        PageUtils page = sysOssService.queryPage(params);

        return R.ok().put("page", page);
    }



    @Login
    @GetMapping("/followUserPost")
    @ApiOperation("获取关注用户帖子")
    public R followUserPost(@RequestParam Integer page, @LoginUser AppUserEntity user){

        AppPageUtils pages =postService.followUserPost(page,user);
        if(ObjectUtil.isNull(page)){
            return R.error("您没有关注的用户");
        }
        return R.ok().put("result", pages);
    }



    /**
     * 帖子点赞收藏
     */
    @Login
    @PostMapping("/addCollection")
    @ApiOperation("帖子点赞收藏")
    public R addCollection(@RequestBody AddCollectionForm request, @LoginUser AppUserEntity user){
        postService.addCollection(request,user);

        return R.ok();
    }

    /**
     * 帖子取消点赞收藏
     */
    @Login
    @PostMapping("/cancelCollection")
    @ApiOperation("帖子取消点赞收藏")
    public R cancelCollection(@RequestBody AddCollectionForm request, @LoginUser AppUserEntity user){
        postCollectionService.cancelCollection(request,user);
        return R.ok();
        
    }

    @Login
    @GetMapping("/myPost")
    @ApiOperation("我的帖子")
    public R myPost(@RequestParam("page") Integer page, @LoginUser AppUserEntity user){

        AppPageUtils pages =postService.myPost(page,user);
        return R.ok().put("result", pages);
    }


    @Login
    @GetMapping("/myCollectPost")
    @ApiOperation("我点赞收藏的帖子")
    public R myCollectPost(@RequestParam("page") Integer page, @LoginUser AppUserEntity user){

        AppPageUtils pages =postService.myCollectPost(page,user);
        return R.ok().put("result", pages);
    }


    @GetMapping("/detail")
    @ApiOperation("获取帖子详情")
    public R detail(@RequestParam Integer id){

        PostDetailResponse response=postService.detail(id);
        return R.ok().put("result", response);
    }


    @Login
    @PostMapping("/addComment")
    @ApiOperation("添加评论")
    public R addComment(@RequestBody AddCommentForm request, @LoginUser AppUserEntity user){
        ValidatorUtils.validateEntity(request);
        postService.addComment(request,user);

        return R.ok();
    }

    @Login
    @PostMapping("/addPost")
    @ApiOperation("发帖子")
    public R addPost(@RequestBody AddPostForm request, @LoginUser AppUserEntity user){
        ValidatorUtils.validateEntity(request);
        Integer id=postService.addPost(request,user);
        if(id==0){
            return R.error("发帖失败");
        }
        return R.ok().put("result",id);
    }

    @Login
    @PostMapping("/list")
    @ApiOperation("帖子列表分页")
    public R list(@RequestBody PostListForm request, @LoginUser AppUserEntity user){

        AppPageUtils page = postService.queryPageList(request,user);

        return R.ok().put("result", page);
    }
}