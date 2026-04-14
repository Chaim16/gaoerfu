package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiaobanshenqingDao;
import com.yb.entity.DiaobanshenqingEntity;
import com.yb.service.DiaobanshenqingService;
import com.yb.entity.vo.DiaobanshenqingVO;
import com.yb.entity.view.DiaobanshenqingView;

@Service("diaobanshenqingService")
public class DiaobanshenqingServiceImpl extends ServiceImpl<DiaobanshenqingDao, DiaobanshenqingEntity> implements DiaobanshenqingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiaobanshenqingEntity> page = baseMapper.selectPage(new Query<DiaobanshenqingEntity>(params).getPage(),new QueryWrapper<DiaobanshenqingEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiaobanshenqingEntity> wrapper) {
        Page<DiaobanshenqingEntity> page = baseMapper.selectPage(new Query<DiaobanshenqingEntity>(params).getPage(),wrapper);
        Page<DiaobanshenqingView> pageVo = (Page<DiaobanshenqingView>)page.convert(DiaobanshenqingView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiaobanshenqingVO> selectListVO(QueryWrapper<DiaobanshenqingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiaobanshenqingVO selectVO(QueryWrapper<DiaobanshenqingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiaobanshenqingView> selectListView(QueryWrapper<DiaobanshenqingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiaobanshenqingView selectView(QueryWrapper<DiaobanshenqingEntity> wrapper) {
        DiaobanshenqingEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiaobanshenqingView(entity);
        } else {
            return null;
        }
	}


}
