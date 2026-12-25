
package io.xxjlpt.modules.oss.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.common.utils.Query;
import io.xxjlpt.modules.oss.dao.SysOssDao;
import io.xxjlpt.modules.oss.entity.SysOssEntity;
import io.xxjlpt.modules.oss.service.SysOssService;
import org.springframework.stereotype.Service;

import java.util.Map;


@Service("sysOssService")
public class SysOssServiceImpl extends ServiceImpl<SysOssDao, SysOssEntity> implements SysOssService {

	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		IPage<SysOssEntity> page = this.page(
			new Query<SysOssEntity>().getPage(params,"id",false)
		);

		return new PageUtils(page);
	}
	
}

