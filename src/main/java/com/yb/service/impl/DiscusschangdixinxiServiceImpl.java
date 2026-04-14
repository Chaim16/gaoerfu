package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscusschangdixinxiDao;
import com.yb.entity.DiscusschangdixinxiEntity;
import com.yb.service.DiscusschangdixinxiService;
import com.yb.entity.vo.DiscusschangdixinxiVO;
import com.yb.entity.view.DiscusschangdixinxiView;

@Service("discusschangdixinxiService")
public class DiscusschangdixinxiServiceImpl extends ServiceImpl<DiscusschangdixinxiDao, DiscusschangdixinxiEntity> implements DiscusschangdixinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusschangdixinxiEntity> page = baseMapper.selectPage(new Query<DiscusschangdixinxiEntity>(params).getPage(),new QueryWrapper<DiscusschangdixinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscusschangdixinxiEntity> wrapper) {
        Page<DiscusschangdixinxiEntity> page = baseMapper.selectPage(new Query<DiscusschangdixinxiEntity>(params).getPage(),wrapper);
        Page<DiscusschangdixinxiView> pageVo = (Page<DiscusschangdixinxiView>)page.convert(DiscusschangdixinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscusschangdixinxiVO> selectListVO(QueryWrapper<DiscusschangdixinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusschangdixinxiVO selectVO(QueryWrapper<DiscusschangdixinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusschangdixinxiView> selectListView(QueryWrapper<DiscusschangdixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusschangdixinxiView selectView(QueryWrapper<DiscusschangdixinxiEntity> wrapper) {
        DiscusschangdixinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscusschangdixinxiView(entity);
        } else {
            return null;
        }
	}


}
