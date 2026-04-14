package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ZujiedingdanDao;
import com.yb.entity.ZujiedingdanEntity;
import com.yb.service.ZujiedingdanService;
import com.yb.entity.vo.ZujiedingdanVO;
import com.yb.entity.view.ZujiedingdanView;

@Service("zujiedingdanService")
public class ZujiedingdanServiceImpl extends ServiceImpl<ZujiedingdanDao, ZujiedingdanEntity> implements ZujiedingdanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZujiedingdanEntity> page = baseMapper.selectPage(new Query<ZujiedingdanEntity>(params).getPage(),new QueryWrapper<ZujiedingdanEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ZujiedingdanEntity> wrapper) {
        Page<ZujiedingdanEntity> page = baseMapper.selectPage(new Query<ZujiedingdanEntity>(params).getPage(),wrapper);
        Page<ZujiedingdanView> pageVo = (Page<ZujiedingdanView>)page.convert(ZujiedingdanView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ZujiedingdanVO> selectListVO(QueryWrapper<ZujiedingdanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZujiedingdanVO selectVO(QueryWrapper<ZujiedingdanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZujiedingdanView> selectListView(QueryWrapper<ZujiedingdanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZujiedingdanView selectView(QueryWrapper<ZujiedingdanEntity> wrapper) {
        ZujiedingdanEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ZujiedingdanView(entity);
        } else {
            return null;
        }
	}


}
