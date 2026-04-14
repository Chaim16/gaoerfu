package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ChangdifenleiDao;
import com.yb.entity.ChangdifenleiEntity;
import com.yb.service.ChangdifenleiService;
import com.yb.entity.vo.ChangdifenleiVO;
import com.yb.entity.view.ChangdifenleiView;

@Service("changdifenleiService")
public class ChangdifenleiServiceImpl extends ServiceImpl<ChangdifenleiDao, ChangdifenleiEntity> implements ChangdifenleiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChangdifenleiEntity> page = baseMapper.selectPage(new Query<ChangdifenleiEntity>(params).getPage(),new QueryWrapper<ChangdifenleiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ChangdifenleiEntity> wrapper) {
        Page<ChangdifenleiEntity> page = baseMapper.selectPage(new Query<ChangdifenleiEntity>(params).getPage(),wrapper);
        Page<ChangdifenleiView> pageVo = (Page<ChangdifenleiView>)page.convert(ChangdifenleiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ChangdifenleiVO> selectListVO(QueryWrapper<ChangdifenleiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChangdifenleiVO selectVO(QueryWrapper<ChangdifenleiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChangdifenleiView> selectListView(QueryWrapper<ChangdifenleiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChangdifenleiView selectView(QueryWrapper<ChangdifenleiEntity> wrapper) {
        ChangdifenleiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ChangdifenleiView(entity);
        } else {
            return null;
        }
	}


}
