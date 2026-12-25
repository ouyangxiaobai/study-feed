
package io.xxjlpt.modules.oss.service;

import com.baomidou.mybatisplus.extension.service.IService;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.modules.oss.entity.SysOssEntity;

import java.util.Map;

/**
 * 文件上传
 *
 */
public interface SysOssService extends IService<SysOssEntity> {

	PageUtils queryPage(Map<String, Object> params);
}
