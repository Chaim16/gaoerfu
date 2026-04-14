package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.KechengyuyueDao;
import com.yb.entity.KechengyuyueEntity;
import com.yb.service.KechengyuyueService;
import com.yb.entity.vo.KechengyuyueVO;
import com.yb.entity.view.KechengyuyueView;

@Service("kechengyuyueService")
public class KechengyuyueServiceImpl extends ServiceImpl<KechengyuyueDao, KechengyuyueEntity> implements KechengyuyueService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KechengyuyueEntity> page = baseMapper.selectPage(new Query<KechengyuyueEntity>(params).getPage(),new QueryWrapper<KechengyuyueEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<KechengyuyueEntity> wrapper) {
        Page<KechengyuyueEntity> page = baseMapper.selectPage(new Query<KechengyuyueEntity>(params).getPage(),wrapper);
        Page<KechengyuyueView> pageVo = (Page<KechengyuyueView>)page.convert(KechengyuyueView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<KechengyuyueVO> selectListVO(QueryWrapper<KechengyuyueEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public KechengyuyueVO selectVO(QueryWrapper<KechengyuyueEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<KechengyuyueView> selectListView(QueryWrapper<KechengyuyueEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KechengyuyueView selectView(QueryWrapper<KechengyuyueEntity> wrapper) {
        KechengyuyueEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new KechengyuyueView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<KechengyuyueEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<KechengyuyueEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<KechengyuyueEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
