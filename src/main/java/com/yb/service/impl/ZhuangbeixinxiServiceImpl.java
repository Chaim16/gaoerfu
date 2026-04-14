package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ZhuangbeixinxiDao;
import com.yb.entity.ZhuangbeixinxiEntity;
import com.yb.service.ZhuangbeixinxiService;
import com.yb.entity.vo.ZhuangbeixinxiVO;
import com.yb.entity.view.ZhuangbeixinxiView;

@Service("zhuangbeixinxiService")
public class ZhuangbeixinxiServiceImpl extends ServiceImpl<ZhuangbeixinxiDao, ZhuangbeixinxiEntity> implements ZhuangbeixinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhuangbeixinxiEntity> page = baseMapper.selectPage(new Query<ZhuangbeixinxiEntity>(params).getPage(),new QueryWrapper<ZhuangbeixinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ZhuangbeixinxiEntity> wrapper) {
        Page<ZhuangbeixinxiEntity> page = baseMapper.selectPage(new Query<ZhuangbeixinxiEntity>(params).getPage(),wrapper);
        Page<ZhuangbeixinxiView> pageVo = (Page<ZhuangbeixinxiView>)page.convert(ZhuangbeixinxiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ZhuangbeixinxiVO> selectListVO(QueryWrapper<ZhuangbeixinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZhuangbeixinxiVO selectVO(QueryWrapper<ZhuangbeixinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZhuangbeixinxiView> selectListView(QueryWrapper<ZhuangbeixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhuangbeixinxiView selectView(QueryWrapper<ZhuangbeixinxiEntity> wrapper) {
        ZhuangbeixinxiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ZhuangbeixinxiView(entity);
        } else {
            return null;
        }
	}


}
