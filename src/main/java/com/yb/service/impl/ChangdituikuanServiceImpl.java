package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ChangdituikuanDao;
import com.yb.entity.ChangdituikuanEntity;
import com.yb.service.ChangdituikuanService;
import com.yb.entity.vo.ChangdituikuanVO;
import com.yb.entity.view.ChangdituikuanView;

@Service("changdituikuanService")
public class ChangdituikuanServiceImpl extends ServiceImpl<ChangdituikuanDao, ChangdituikuanEntity> implements ChangdituikuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChangdituikuanEntity> page = baseMapper.selectPage(new Query<ChangdituikuanEntity>(params).getPage(),new QueryWrapper<ChangdituikuanEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ChangdituikuanEntity> wrapper) {
        Page<ChangdituikuanEntity> page = baseMapper.selectPage(new Query<ChangdituikuanEntity>(params).getPage(),wrapper);
        Page<ChangdituikuanView> pageVo = (Page<ChangdituikuanView>)page.convert(ChangdituikuanView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ChangdituikuanVO> selectListVO(QueryWrapper<ChangdituikuanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ChangdituikuanVO selectVO(QueryWrapper<ChangdituikuanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ChangdituikuanView> selectListView(QueryWrapper<ChangdituikuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChangdituikuanView selectView(QueryWrapper<ChangdituikuanEntity> wrapper) {
        ChangdituikuanEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ChangdituikuanView(entity);
        } else {
            return null;
        }
	}


}
