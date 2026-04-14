package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.HuiyuandengjitixiDao;
import com.yb.entity.HuiyuandengjitixiEntity;
import com.yb.service.HuiyuandengjitixiService;
import com.yb.entity.vo.HuiyuandengjitixiVO;
import com.yb.entity.view.HuiyuandengjitixiView;

@Service("huiyuandengjitixiService")
public class HuiyuandengjitixiServiceImpl extends ServiceImpl<HuiyuandengjitixiDao, HuiyuandengjitixiEntity> implements HuiyuandengjitixiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<HuiyuandengjitixiEntity> page = baseMapper.selectPage(new Query<HuiyuandengjitixiEntity>(params).getPage(),new QueryWrapper<HuiyuandengjitixiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<HuiyuandengjitixiEntity> wrapper) {
        Page<HuiyuandengjitixiEntity> page = baseMapper.selectPage(new Query<HuiyuandengjitixiEntity>(params).getPage(),wrapper);
        Page<HuiyuandengjitixiView> pageVo = (Page<HuiyuandengjitixiView>)page.convert(HuiyuandengjitixiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<HuiyuandengjitixiVO> selectListVO(QueryWrapper<HuiyuandengjitixiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public HuiyuandengjitixiVO selectVO(QueryWrapper<HuiyuandengjitixiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<HuiyuandengjitixiView> selectListView(QueryWrapper<HuiyuandengjitixiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public HuiyuandengjitixiView selectView(QueryWrapper<HuiyuandengjitixiEntity> wrapper) {
        HuiyuandengjitixiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new HuiyuandengjitixiView(entity);
        } else {
            return null;
        }
	}


}
