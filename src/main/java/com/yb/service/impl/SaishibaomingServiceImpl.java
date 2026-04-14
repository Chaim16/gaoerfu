package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.SaishibaomingDao;
import com.yb.entity.SaishibaomingEntity;
import com.yb.service.SaishibaomingService;
import com.yb.entity.vo.SaishibaomingVO;
import com.yb.entity.view.SaishibaomingView;

@Service("saishibaomingService")
public class SaishibaomingServiceImpl extends ServiceImpl<SaishibaomingDao, SaishibaomingEntity> implements SaishibaomingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SaishibaomingEntity> page = baseMapper.selectPage(new Query<SaishibaomingEntity>(params).getPage(),new QueryWrapper<SaishibaomingEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<SaishibaomingEntity> wrapper) {
        Page<SaishibaomingEntity> page = baseMapper.selectPage(new Query<SaishibaomingEntity>(params).getPage(),wrapper);
        Page<SaishibaomingView> pageVo = (Page<SaishibaomingView>)page.convert(SaishibaomingView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<SaishibaomingVO> selectListVO(QueryWrapper<SaishibaomingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public SaishibaomingVO selectVO(QueryWrapper<SaishibaomingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<SaishibaomingView> selectListView(QueryWrapper<SaishibaomingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SaishibaomingView selectView(QueryWrapper<SaishibaomingEntity> wrapper) {
        SaishibaomingEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new SaishibaomingView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<SaishibaomingEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<SaishibaomingEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<SaishibaomingEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
