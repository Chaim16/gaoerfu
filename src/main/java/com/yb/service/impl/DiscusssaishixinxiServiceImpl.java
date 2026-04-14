package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.DiscusssaishixinxiDao;
import com.yb.entity.DiscusssaishixinxiEntity;
import com.yb.service.DiscusssaishixinxiService;
import com.yb.entity.vo.DiscusssaishixinxiVO;
import com.yb.entity.view.DiscusssaishixinxiView;

@Service("discusssaishixinxiService")
public class DiscusssaishixinxiServiceImpl extends ServiceImpl<DiscusssaishixinxiDao, DiscusssaishixinxiEntity> implements DiscusssaishixinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusssaishixinxiEntity> page = baseMapper.selectPage(new Query<DiscusssaishixinxiEntity>(params).getPage(),new QueryWrapper<DiscusssaishixinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<DiscusssaishixinxiEntity> wrapper) {
        Page<DiscusssaishixinxiEntity> page = baseMapper.selectPage(new Query<DiscusssaishixinxiEntity>(params).getPage(),wrapper);
        Page<DiscusssaishixinxiView> pageVo = (Page<DiscusssaishixinxiView>)page.convert(DiscusssaishixinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<DiscusssaishixinxiVO> selectListVO(QueryWrapper<DiscusssaishixinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusssaishixinxiVO selectVO(QueryWrapper<DiscusssaishixinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusssaishixinxiView> selectListView(QueryWrapper<DiscusssaishixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusssaishixinxiView selectView(QueryWrapper<DiscusssaishixinxiEntity> wrapper) {
        DiscusssaishixinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new DiscusssaishixinxiView(entity);
        } else {
            return null;
        }
	}


}
