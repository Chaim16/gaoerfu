package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ZujiequxiaoDao;
import com.yb.entity.ZujiequxiaoEntity;
import com.yb.service.ZujiequxiaoService;
import com.yb.entity.vo.ZujiequxiaoVO;
import com.yb.entity.view.ZujiequxiaoView;

@Service("zujiequxiaoService")
public class ZujiequxiaoServiceImpl extends ServiceImpl<ZujiequxiaoDao, ZujiequxiaoEntity> implements ZujiequxiaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZujiequxiaoEntity> page = baseMapper.selectPage(new Query<ZujiequxiaoEntity>(params).getPage(),new QueryWrapper<ZujiequxiaoEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ZujiequxiaoEntity> wrapper) {
        Page<ZujiequxiaoEntity> page = baseMapper.selectPage(new Query<ZujiequxiaoEntity>(params).getPage(),wrapper);
        Page<ZujiequxiaoView> pageVo = (Page<ZujiequxiaoView>)page.convert(ZujiequxiaoView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ZujiequxiaoVO> selectListVO(QueryWrapper<ZujiequxiaoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZujiequxiaoVO selectVO(QueryWrapper<ZujiequxiaoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZujiequxiaoView> selectListView(QueryWrapper<ZujiequxiaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZujiequxiaoView selectView(QueryWrapper<ZujiequxiaoEntity> wrapper) {
        ZujiequxiaoEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ZujiequxiaoView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<ZujiequxiaoEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<ZujiequxiaoEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<ZujiequxiaoEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
