/**
 * -----------------------------------
* 学习交流平台
 * -----------------------------------
 */
package io.xxjlpt.modules.admin.service.impl;

import org.springframework.stereotype.Service;

import java.util.Map;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.xxjlpt.common.utils.PageUtils;
import io.xxjlpt.common.utils.Query;

import io.xxjlpt.modules.admin.dao.SensitiveDao;
import io.xxjlpt.modules.admin.entity.SensitiveEntity;
import io.xxjlpt.modules.admin.service.SensitiveService;


@Service("sensitiveService")
public class SensitiveServiceImpl extends ServiceImpl<SensitiveDao, SensitiveEntity> implements SensitiveService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<SensitiveEntity> page = this.page(
                new Query<SensitiveEntity>().getPage(params),
                new QueryWrapper<>()
        );

        return new PageUtils(page);
    }



}