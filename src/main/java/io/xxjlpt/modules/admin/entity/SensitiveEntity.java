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
 * 敏感词库信息表
 * 
 * @author wyf

 * @date 2022-10-28 13:40:57
 */
@Data
@TableName("lf_sensitive")
public class SensitiveEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 主键
	 */
	@TableId
	private Long id;
	/**
	 * 敏感词库
	 */
	private String sensitiveWord;
	/**
	 * 是否开启 1-是 0-否
	 */
	private Integer state;
	/**
	 * 处理措施  1-禁止发布 2-需审核
	 */
	private Integer handleMeasures;

}
