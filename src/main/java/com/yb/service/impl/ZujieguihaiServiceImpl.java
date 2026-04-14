package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ZujieguihaiDao;
import com.yb.entity.ZujieguihaiEntity;
import com.yb.service.ZujieguihaiService;
import com.yb.entity.vo.ZujieguihaiVO;
import com.yb.entity.view.ZujieguihaiView;

@Service("zujieguihaiService")
public class ZujieguihaiServiceImpl extends ServiceImpl<ZujieguihaiDao, ZujieguihaiEntity> implements ZujieguihaiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZujieguihaiEntity> page = baseMapper.selectPage(new Query<ZujieguihaiEntity>(params).getPage(),new QueryWrapper<ZujieguihaiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ZujieguihaiEntity> wrapper) {
        Page<ZujieguihaiEntity> page = baseMapper.selectPage(new Query<ZujieguihaiEntity>(params).getPage(),wrapper);
        Page<ZujieguihaiView> pageVo = (Page<ZujieguihaiView>)page.convert(ZujieguihaiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ZujieguihaiVO> selectListVO(QueryWrapper<ZujieguihaiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZujieguihaiVO selectVO(QueryWrapper<ZujieguihaiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZujieguihaiView> selectListView(QueryWrapper<ZujieguihaiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZujieguihaiView selectView(QueryWrapper<ZujieguihaiEntity> wrapper) {
        ZujieguihaiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ZujieguihaiView(entity);
        } else {
            return null;
        }
	}


}
