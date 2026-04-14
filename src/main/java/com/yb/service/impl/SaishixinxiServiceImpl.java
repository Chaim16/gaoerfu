package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.SaishixinxiDao;
import com.yb.entity.SaishixinxiEntity;
import com.yb.service.SaishixinxiService;
import com.yb.entity.vo.SaishixinxiVO;
import com.yb.entity.view.SaishixinxiView;

@Service("saishixinxiService")
public class SaishixinxiServiceImpl extends ServiceImpl<SaishixinxiDao, SaishixinxiEntity> implements SaishixinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SaishixinxiEntity> page = baseMapper.selectPage(new Query<SaishixinxiEntity>(params).getPage(),new QueryWrapper<SaishixinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<SaishixinxiEntity> wrapper) {
        Page<SaishixinxiEntity> page = baseMapper.selectPage(new Query<SaishixinxiEntity>(params).getPage(),wrapper);
        Page<SaishixinxiView> pageVo = (Page<SaishixinxiView>)page.convert(SaishixinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<SaishixinxiVO> selectListVO(QueryWrapper<SaishixinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public SaishixinxiVO selectVO(QueryWrapper<SaishixinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<SaishixinxiView> selectListView(QueryWrapper<SaishixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SaishixinxiView selectView(QueryWrapper<SaishixinxiEntity> wrapper) {
        SaishixinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new SaishixinxiView(entity);
        } else {
            return null;
        }
	}


}
