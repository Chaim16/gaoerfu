package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ZujietuikuanDao;
import com.yb.entity.ZujietuikuanEntity;
import com.yb.service.ZujietuikuanService;
import com.yb.entity.vo.ZujietuikuanVO;
import com.yb.entity.view.ZujietuikuanView;

@Service("zujietuikuanService")
public class ZujietuikuanServiceImpl extends ServiceImpl<ZujietuikuanDao, ZujietuikuanEntity> implements ZujietuikuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZujietuikuanEntity> page = baseMapper.selectPage(new Query<ZujietuikuanEntity>(params).getPage(),new QueryWrapper<ZujietuikuanEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ZujietuikuanEntity> wrapper) {
        Page<ZujietuikuanEntity> page = baseMapper.selectPage(new Query<ZujietuikuanEntity>(params).getPage(),wrapper);
        Page<ZujietuikuanView> pageVo = (Page<ZujietuikuanView>)page.convert(ZujietuikuanView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ZujietuikuanVO> selectListVO(QueryWrapper<ZujietuikuanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZujietuikuanVO selectVO(QueryWrapper<ZujietuikuanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZujietuikuanView> selectListView(QueryWrapper<ZujietuikuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZujietuikuanView selectView(QueryWrapper<ZujietuikuanEntity> wrapper) {
        ZujietuikuanEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ZujietuikuanView(entity);
        } else {
            return null;
        }
	}


}
