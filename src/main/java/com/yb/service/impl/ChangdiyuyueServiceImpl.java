package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ChangdiyuyueDao;
import com.yb.entity.ChangdiyuyueEntity;
import com.yb.service.ChangdiyuyueService;
import com.yb.entity.vo.ChangdiyuyueVO;
import com.yb.entity.view.ChangdiyuyueView;

@Service("changdiyuyueService")
public class ChangdiyuyueServiceImpl extends ServiceImpl<ChangdiyuyueDao, ChangdiyuyueEntity> implements ChangdiyuyueService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChangdiyuyueEntity> page = baseMapper.selectPage(new Query<ChangdiyuyueEntity>(params).getPage(),new QueryWrapper<ChangdiyuyueEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ChangdiyuyueEntity> wrapper) {
        Page<ChangdiyuyueEntity> page = baseMapper.selectPage(new Query<ChangdiyuyueEntity>(params).getPage(),wrapper);
        Page<ChangdiyuyueView> pageVo = (Page<ChangdiyuyueView>)page.convert(ChangdiyuyueView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ChangdiyuyueVO> selectListVO(QueryWrapper<ChangdiyuyueEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChangdiyuyueVO selectVO(QueryWrapper<ChangdiyuyueEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChangdiyuyueView> selectListView(QueryWrapper<ChangdiyuyueEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChangdiyuyueView selectView(QueryWrapper<ChangdiyuyueEntity> wrapper) {
        ChangdiyuyueEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ChangdiyuyueView(entity);
        } else {
            return null;
        }
	}


}
