package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.KechengtuikuanDao;
import com.yb.entity.KechengtuikuanEntity;
import com.yb.service.KechengtuikuanService;
import com.yb.entity.vo.KechengtuikuanVO;
import com.yb.entity.view.KechengtuikuanView;

@Service("kechengtuikuanService")
public class KechengtuikuanServiceImpl extends ServiceImpl<KechengtuikuanDao, KechengtuikuanEntity> implements KechengtuikuanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KechengtuikuanEntity> page = baseMapper.selectPage(new Query<KechengtuikuanEntity>(params).getPage(),new QueryWrapper<KechengtuikuanEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<KechengtuikuanEntity> wrapper) {
        Page<KechengtuikuanEntity> page = baseMapper.selectPage(new Query<KechengtuikuanEntity>(params).getPage(),wrapper);
        Page<KechengtuikuanView> pageVo = (Page<KechengtuikuanView>)page.convert(KechengtuikuanView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<KechengtuikuanVO> selectListVO(QueryWrapper<KechengtuikuanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public KechengtuikuanVO selectVO(QueryWrapper<KechengtuikuanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<KechengtuikuanView> selectListView(QueryWrapper<KechengtuikuanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KechengtuikuanView selectView(QueryWrapper<KechengtuikuanEntity> wrapper) {
        KechengtuikuanEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new KechengtuikuanView(entity);
        } else {
            return null;
        }
	}


}
