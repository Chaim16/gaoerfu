package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ZhuangbeiquxiaoDao;
import com.yb.entity.ZhuangbeiquxiaoEntity;
import com.yb.service.ZhuangbeiquxiaoService;
import com.yb.entity.vo.ZhuangbeiquxiaoVO;
import com.yb.entity.view.ZhuangbeiquxiaoView;

@Service("zhuangbeiquxiaoService")
public class ZhuangbeiquxiaoServiceImpl extends ServiceImpl<ZhuangbeiquxiaoDao, ZhuangbeiquxiaoEntity> implements ZhuangbeiquxiaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhuangbeiquxiaoEntity> page = baseMapper.selectPage(new Query<ZhuangbeiquxiaoEntity>(params).getPage(),new QueryWrapper<ZhuangbeiquxiaoEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ZhuangbeiquxiaoEntity> wrapper) {
        Page<ZhuangbeiquxiaoEntity> page = baseMapper.selectPage(new Query<ZhuangbeiquxiaoEntity>(params).getPage(),wrapper);
        Page<ZhuangbeiquxiaoView> pageVo = (Page<ZhuangbeiquxiaoView>)page.convert(ZhuangbeiquxiaoView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ZhuangbeiquxiaoVO> selectListVO(QueryWrapper<ZhuangbeiquxiaoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZhuangbeiquxiaoVO selectVO(QueryWrapper<ZhuangbeiquxiaoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZhuangbeiquxiaoView> selectListView(QueryWrapper<ZhuangbeiquxiaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhuangbeiquxiaoView selectView(QueryWrapper<ZhuangbeiquxiaoEntity> wrapper) {
        ZhuangbeiquxiaoEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ZhuangbeiquxiaoView(entity);
        } else {
            return null;
        }
	}


}
