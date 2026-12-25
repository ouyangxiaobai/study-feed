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

 * @date 2022-10-19 16:29:48
 */
@Data
@TableName("lf_system")
public class SystemEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@TableId
	private String config;
	/**
	 * 
	 */
	private String value;
	/**
	 * 
	 */
	private String extend;
	/**
	 * 
	 */
	private String intro;

}
