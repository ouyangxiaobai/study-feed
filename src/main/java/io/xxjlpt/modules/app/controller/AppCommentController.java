/**
 * -----------------------------------
 * 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.app.controller;


import io.xxjlpt.common.utils.AppPageUtils;
import io.xxjlpt.common.utils.R;
import io.xxjlpt.modules.admin.entity.AppUserEntity;
import io.xxjlpt.modules.admin.service.CommentService;
import io.xxjlpt.modules.app.annotation.Login;
import io.xxjlpt.modules.app.annotation.LoginUser;
import io.xxjlpt.modules.app.form.AddThumbsForm;
import io.xxjlpt.modules.app.service.CommentThumbsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author wyf
 * @date 2022/7/27 15:35
 *
 */
@RestController
@RequestMapping("app/comment")
public class AppCommentController {

    @Autowired
    private CommentService commentService;
    @Autowired
    private CommentThumbsService commentThumbsService;

    /**
     * 评论列表
     */
    @GetMapping("/list")
    public R list(@RequestParam("postId")Integer postId,@RequestParam("page")Integer page){
        AppPageUtils pages =commentService.queryCommentPage(postId,page);

        return R.ok().put("result", pages);
    }


    /**
     * 评论区的点赞
     */
    @Login
    @PostMapping("/thumbs")
    public R thumbs(@RequestBody AddThumbsForm request, @LoginUser AppUserEntity user){

        commentThumbsService.addThumbs(request,user);
        return R.ok();
    }

    /**
     * 取消评论区的点赞
     */
    @Login
    @PostMapping("/cancelThumbs")
    public R cancelThumbs(@RequestBody AddThumbsForm request,@LoginUser AppUserEntity user){

        commentThumbsService.cancelThumbs(request,user);
        return R.ok();
    }
}
