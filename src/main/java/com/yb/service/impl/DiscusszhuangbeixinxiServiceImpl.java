package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscusszhuangbeixinxiDao;
import com.yb.entity.DiscusszhuangbeixinxiEntity;
import com.yb.service.DiscusszhuangbeixinxiService;
import com.yb.entity.vo.DiscusszhuangbeixinxiVO;
import com.yb.entity.view.DiscusszhuangbeixinxiView;

@Service("discusszhuangbeixinxiService")
public class DiscusszhuangbeixinxiServiceImpl extends ServiceImpl<DiscusszhuangbeixinxiDao, DiscusszhuangbeixinxiEntity> implements DiscusszhuangbeixinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusszhuangbeixinxiEntity> page = baseMapper.selectPage(new Query<DiscusszhuangbeixinxiEntity>(params).getPage(),new QueryWrapper<DiscusszhuangbeixinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper) {
        Page<DiscusszhuangbeixinxiEntity> page = baseMapper.selectPage(new Query<DiscusszhuangbeixinxiEntity>(params).getPage(),wrapper);
        Page<DiscusszhuangbeixinxiView> pageVo = (Page<DiscusszhuangbeixinxiView>)page.convert(DiscusszhuangbeixinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscusszhuangbeixinxiVO> selectListVO(QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusszhuangbeixinxiVO selectVO(QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusszhuangbeixinxiView> selectListView(QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusszhuangbeixinxiView selectView(QueryWrapper<DiscusszhuangbeixinxiEntity> wrapper) {
        DiscusszhuangbeixinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscusszhuangbeixinxiView(entity);
        } else {
            return null;
        }
	}


}
