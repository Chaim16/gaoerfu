package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ZhuangbeituikuanDao;
import com.yb.entity.ZhuangbeituikuanEntity;
import com.yb.service.ZhuangbeituikuanService;
import com.yb.entity.vo.ZhuangbeituikuanVO;
import com.yb.entity.view.ZhuangbeituikuanView;

@Service("zhuangbeituikuanService")
public class ZhuangbeituikuanServiceImpl extends ServiceImpl<ZhuangbeituikuanDao, ZhuangbeituikuanEntity> implements ZhuangbeituikuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhuangbeituikuanEntity> page = baseMapper.selectPage(new Query<ZhuangbeituikuanEntity>(params).getPage(),new QueryWrapper<ZhuangbeituikuanEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ZhuangbeituikuanEntity> wrapper) {
        Page<ZhuangbeituikuanEntity> page = baseMapper.selectPage(new Query<ZhuangbeituikuanEntity>(params).getPage(),wrapper);
        Page<ZhuangbeituikuanView> pageVo = (Page<ZhuangbeituikuanView>)page.convert(ZhuangbeituikuanView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ZhuangbeituikuanVO> selectListVO(QueryWrapper<ZhuangbeituikuanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZhuangbeituikuanVO selectVO(QueryWrapper<ZhuangbeituikuanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZhuangbeituikuanView> selectListView(QueryWrapper<ZhuangbeituikuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhuangbeituikuanView selectView(QueryWrapper<ZhuangbeituikuanEntity> wrapper) {
        ZhuangbeituikuanEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ZhuangbeituikuanView(entity);
        } else {
            return null;
        }
	}


}
