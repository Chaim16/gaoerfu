package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.SaishihuojiangDao;
import com.yb.entity.SaishihuojiangEntity;
import com.yb.service.SaishihuojiangService;
import com.yb.entity.vo.SaishihuojiangVO;
import com.yb.entity.view.SaishihuojiangView;

@Service("saishihuojiangService")
public class SaishihuojiangServiceImpl extends ServiceImpl<SaishihuojiangDao, SaishihuojiangEntity> implements SaishihuojiangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SaishihuojiangEntity> page = baseMapper.selectPage(new Query<SaishihuojiangEntity>(params).getPage(),new QueryWrapper<SaishihuojiangEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<SaishihuojiangEntity> wrapper) {
        Page<SaishihuojiangEntity> page = baseMapper.selectPage(new Query<SaishihuojiangEntity>(params).getPage(),wrapper);
        Page<SaishihuojiangView> pageVo = (Page<SaishihuojiangView>)page.convert(SaishihuojiangView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<SaishihuojiangVO> selectListVO(QueryWrapper<SaishihuojiangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public SaishihuojiangVO selectVO(QueryWrapper<SaishihuojiangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<SaishihuojiangView> selectListView(QueryWrapper<SaishihuojiangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SaishihuojiangView selectView(QueryWrapper<SaishihuojiangEntity> wrapper) {
        SaishihuojiangEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new SaishihuojiangView(entity);
        } else {
            return null;
        }
	}


}
