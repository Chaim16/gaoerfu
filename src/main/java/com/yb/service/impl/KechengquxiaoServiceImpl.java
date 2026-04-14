package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.KechengquxiaoDao;
import com.yb.entity.KechengquxiaoEntity;
import com.yb.service.KechengquxiaoService;
import com.yb.entity.vo.KechengquxiaoVO;
import com.yb.entity.view.KechengquxiaoView;

@Service("kechengquxiaoService")
public class KechengquxiaoServiceImpl extends ServiceImpl<KechengquxiaoDao, KechengquxiaoEntity> implements KechengquxiaoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KechengquxiaoEntity> page = baseMapper.selectPage(new Query<KechengquxiaoEntity>(params).getPage(),new QueryWrapper<KechengquxiaoEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<KechengquxiaoEntity> wrapper) {
        Page<KechengquxiaoEntity> page = baseMapper.selectPage(new Query<KechengquxiaoEntity>(params).getPage(),wrapper);
        Page<KechengquxiaoView> pageVo = (Page<KechengquxiaoView>)page.convert(KechengquxiaoView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<KechengquxiaoVO> selectListVO(QueryWrapper<KechengquxiaoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public KechengquxiaoVO selectVO(QueryWrapper<KechengquxiaoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<KechengquxiaoView> selectListView(QueryWrapper<KechengquxiaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KechengquxiaoView selectView(QueryWrapper<KechengquxiaoEntity> wrapper) {
        KechengquxiaoEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new KechengquxiaoView(entity);
        } else {
            return null;
        }
	}


}
