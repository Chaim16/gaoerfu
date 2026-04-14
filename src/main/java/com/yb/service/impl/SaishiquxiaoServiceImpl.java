package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.SaishiquxiaoDao;
import com.yb.entity.SaishiquxiaoEntity;
import com.yb.service.SaishiquxiaoService;
import com.yb.entity.vo.SaishiquxiaoVO;
import com.yb.entity.view.SaishiquxiaoView;

@Service("saishiquxiaoService")
public class SaishiquxiaoServiceImpl extends ServiceImpl<SaishiquxiaoDao, SaishiquxiaoEntity> implements SaishiquxiaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SaishiquxiaoEntity> page = baseMapper.selectPage(new Query<SaishiquxiaoEntity>(params).getPage(),new QueryWrapper<SaishiquxiaoEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<SaishiquxiaoEntity> wrapper) {
        Page<SaishiquxiaoEntity> page = baseMapper.selectPage(new Query<SaishiquxiaoEntity>(params).getPage(),wrapper);
        Page<SaishiquxiaoView> pageVo = (Page<SaishiquxiaoView>)page.convert(SaishiquxiaoView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<SaishiquxiaoVO> selectListVO(QueryWrapper<SaishiquxiaoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public SaishiquxiaoVO selectVO(QueryWrapper<SaishiquxiaoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<SaishiquxiaoView> selectListView(QueryWrapper<SaishiquxiaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SaishiquxiaoView selectView(QueryWrapper<SaishiquxiaoEntity> wrapper) {
        SaishiquxiaoEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new SaishiquxiaoView(entity);
        } else {
            return null;
        }
	}


}
