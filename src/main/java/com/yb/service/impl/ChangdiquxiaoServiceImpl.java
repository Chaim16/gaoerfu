package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ChangdiquxiaoDao;
import com.yb.entity.ChangdiquxiaoEntity;
import com.yb.service.ChangdiquxiaoService;
import com.yb.entity.vo.ChangdiquxiaoVO;
import com.yb.entity.view.ChangdiquxiaoView;

@Service("changdiquxiaoService")
public class ChangdiquxiaoServiceImpl extends ServiceImpl<ChangdiquxiaoDao, ChangdiquxiaoEntity> implements ChangdiquxiaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChangdiquxiaoEntity> page = baseMapper.selectPage(new Query<ChangdiquxiaoEntity>(params).getPage(),new QueryWrapper<ChangdiquxiaoEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ChangdiquxiaoEntity> wrapper) {
        Page<ChangdiquxiaoEntity> page = baseMapper.selectPage(new Query<ChangdiquxiaoEntity>(params).getPage(),wrapper);
        Page<ChangdiquxiaoView> pageVo = (Page<ChangdiquxiaoView>)page.convert(ChangdiquxiaoView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ChangdiquxiaoVO> selectListVO(QueryWrapper<ChangdiquxiaoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChangdiquxiaoVO selectVO(QueryWrapper<ChangdiquxiaoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChangdiquxiaoView> selectListView(QueryWrapper<ChangdiquxiaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChangdiquxiaoView selectView(QueryWrapper<ChangdiquxiaoEntity> wrapper) {
        ChangdiquxiaoEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ChangdiquxiaoView(entity);
        } else {
            return null;
        }
	}


}
