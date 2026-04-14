package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ZhuangbeileixingDao;
import com.yb.entity.ZhuangbeileixingEntity;
import com.yb.service.ZhuangbeileixingService;
import com.yb.entity.vo.ZhuangbeileixingVO;
import com.yb.entity.view.ZhuangbeileixingView;

@Service("zhuangbeileixingService")
public class ZhuangbeileixingServiceImpl extends ServiceImpl<ZhuangbeileixingDao, ZhuangbeileixingEntity> implements ZhuangbeileixingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhuangbeileixingEntity> page = baseMapper.selectPage(new Query<ZhuangbeileixingEntity>(params).getPage(),new QueryWrapper<ZhuangbeileixingEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ZhuangbeileixingEntity> wrapper) {
        Page<ZhuangbeileixingEntity> page = baseMapper.selectPage(new Query<ZhuangbeileixingEntity>(params).getPage(),wrapper);
        Page<ZhuangbeileixingView> pageVo = (Page<ZhuangbeileixingView>)page.convert(ZhuangbeileixingView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ZhuangbeileixingVO> selectListVO(QueryWrapper<ZhuangbeileixingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZhuangbeileixingVO selectVO(QueryWrapper<ZhuangbeileixingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZhuangbeileixingView> selectListView(QueryWrapper<ZhuangbeileixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhuangbeileixingView selectView(QueryWrapper<ZhuangbeileixingEntity> wrapper) {
        ZhuangbeileixingEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ZhuangbeileixingView(entity);
        } else {
            return null;
        }
	}


}
