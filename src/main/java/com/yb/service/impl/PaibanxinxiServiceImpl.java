package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.PaibanxinxiDao;
import com.yb.entity.PaibanxinxiEntity;
import com.yb.service.PaibanxinxiService;
import com.yb.entity.vo.PaibanxinxiVO;
import com.yb.entity.view.PaibanxinxiView;

@Service("paibanxinxiService")
public class PaibanxinxiServiceImpl extends ServiceImpl<PaibanxinxiDao, PaibanxinxiEntity> implements PaibanxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<PaibanxinxiEntity> page = baseMapper.selectPage(new Query<PaibanxinxiEntity>(params).getPage(),new QueryWrapper<PaibanxinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<PaibanxinxiEntity> wrapper) {
        Page<PaibanxinxiEntity> page = baseMapper.selectPage(new Query<PaibanxinxiEntity>(params).getPage(),wrapper);
        Page<PaibanxinxiView> pageVo = (Page<PaibanxinxiView>)page.convert(PaibanxinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<PaibanxinxiVO> selectListVO(QueryWrapper<PaibanxinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public PaibanxinxiVO selectVO(QueryWrapper<PaibanxinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<PaibanxinxiView> selectListView(QueryWrapper<PaibanxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public PaibanxinxiView selectView(QueryWrapper<PaibanxinxiEntity> wrapper) {
        PaibanxinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new PaibanxinxiView(entity);
        } else {
            return null;
        }
	}


}
