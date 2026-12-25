/**
 * -----------------------------------
* 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.admin.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;

import lombok.Data;

/**
 * 
 * 
 * @author wyf

 * @date 2022-10-21 14:32:52
 */
@Data
@TableName("lf_category")
public class CategoryEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 分类id
	 */
	@TableId
	private Integer cateId;
	/**
	 * 分类名称
	 */
	private String cateName;
	/**
	 * 是否推荐(1推荐)
	 */
	private Integer isTop;
	/**
	 * 图片
	 */
	private String coverImage;

}
