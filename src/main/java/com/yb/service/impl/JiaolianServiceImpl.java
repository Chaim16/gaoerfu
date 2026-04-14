package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.JiaolianDao;
import com.yb.entity.JiaolianEntity;
import com.yb.service.JiaolianService;
import com.yb.entity.vo.JiaolianVO;
import com.yb.entity.view.JiaolianView;
import com.yb.service.TokenService;
import com.yb.entity.TokenEntity;

@Service("jiaolianService")
public class JiaolianServiceImpl extends ServiceImpl<JiaolianDao, JiaolianEntity> implements JiaolianService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiaolianEntity> page = baseMapper.selectPage(new Query<JiaolianEntity>(params).getPage(),new QueryWrapper<JiaolianEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<JiaolianEntity> wrapper) {
        Page<JiaolianEntity> page = baseMapper.selectPage(new Query<JiaolianEntity>(params).getPage(),wrapper);
        Page<JiaolianView> pageVo = (Page<JiaolianView>)page.convert(JiaolianView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<JiaolianVO> selectListVO(QueryWrapper<JiaolianEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JiaolianVO selectVO(QueryWrapper<JiaolianEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JiaolianView> selectListView(QueryWrapper<JiaolianEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiaolianView selectView(QueryWrapper<JiaolianEntity> wrapper) {
        JiaolianEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new JiaolianView(entity);
        } else {
            return null;
        }
	}


}
