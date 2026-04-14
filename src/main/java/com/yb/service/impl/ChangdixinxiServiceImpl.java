package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ChangdixinxiDao;
import com.yb.entity.ChangdixinxiEntity;
import com.yb.service.ChangdixinxiService;
import com.yb.entity.vo.ChangdixinxiVO;
import com.yb.entity.view.ChangdixinxiView;

@Service("changdixinxiService")
public class ChangdixinxiServiceImpl extends ServiceImpl<ChangdixinxiDao, ChangdixinxiEntity> implements ChangdixinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChangdixinxiEntity> page = baseMapper.selectPage(new Query<ChangdixinxiEntity>(params).getPage(),new QueryWrapper<ChangdixinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ChangdixinxiEntity> wrapper) {
        Page<ChangdixinxiEntity> page = baseMapper.selectPage(new Query<ChangdixinxiEntity>(params).getPage(),wrapper);
        Page<ChangdixinxiView> pageVo = (Page<ChangdixinxiView>)page.convert(ChangdixinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ChangdixinxiVO> selectListVO(QueryWrapper<ChangdixinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChangdixinxiVO selectVO(QueryWrapper<ChangdixinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChangdixinxiView> selectListView(QueryWrapper<ChangdixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChangdixinxiView selectView(QueryWrapper<ChangdixinxiEntity> wrapper) {
        ChangdixinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ChangdixinxiView(entity);
        } else {
            return null;
        }
	}


}
