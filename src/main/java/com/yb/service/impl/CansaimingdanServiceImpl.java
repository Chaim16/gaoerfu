package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.CansaimingdanDao;
import com.yb.entity.CansaimingdanEntity;
import com.yb.service.CansaimingdanService;
import com.yb.entity.vo.CansaimingdanVO;
import com.yb.entity.view.CansaimingdanView;

@Service("cansaimingdanService")
public class CansaimingdanServiceImpl extends ServiceImpl<CansaimingdanDao, CansaimingdanEntity> implements CansaimingdanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CansaimingdanEntity> page = baseMapper.selectPage(new Query<CansaimingdanEntity>(params).getPage(),new QueryWrapper<CansaimingdanEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<CansaimingdanEntity> wrapper) {
        Page<CansaimingdanEntity> page = baseMapper.selectPage(new Query<CansaimingdanEntity>(params).getPage(),wrapper);
        Page<CansaimingdanView> pageVo = (Page<CansaimingdanView>)page.convert(CansaimingdanView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<CansaimingdanVO> selectListVO(QueryWrapper<CansaimingdanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public CansaimingdanVO selectVO(QueryWrapper<CansaimingdanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<CansaimingdanView> selectListView(QueryWrapper<CansaimingdanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CansaimingdanView selectView(QueryWrapper<CansaimingdanEntity> wrapper) {
        CansaimingdanEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new CansaimingdanView(entity);
        } else {
            return null;
        }
	}


}
