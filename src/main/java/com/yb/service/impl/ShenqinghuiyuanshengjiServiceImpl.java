package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ShenqinghuiyuanshengjiDao;
import com.yb.entity.ShenqinghuiyuanshengjiEntity;
import com.yb.service.ShenqinghuiyuanshengjiService;
import com.yb.entity.vo.ShenqinghuiyuanshengjiVO;
import com.yb.entity.view.ShenqinghuiyuanshengjiView;

@Service("shenqinghuiyuanshengjiService")
public class ShenqinghuiyuanshengjiServiceImpl extends ServiceImpl<ShenqinghuiyuanshengjiDao, ShenqinghuiyuanshengjiEntity> implements ShenqinghuiyuanshengjiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShenqinghuiyuanshengjiEntity> page = baseMapper.selectPage(new Query<ShenqinghuiyuanshengjiEntity>(params).getPage(),new QueryWrapper<ShenqinghuiyuanshengjiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper) {
        Page<ShenqinghuiyuanshengjiEntity> page = baseMapper.selectPage(new Query<ShenqinghuiyuanshengjiEntity>(params).getPage(),wrapper);
        Page<ShenqinghuiyuanshengjiView> pageVo = (Page<ShenqinghuiyuanshengjiView>)page.convert(ShenqinghuiyuanshengjiView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ShenqinghuiyuanshengjiVO> selectListVO(QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ShenqinghuiyuanshengjiVO selectVO(QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ShenqinghuiyuanshengjiView> selectListView(QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShenqinghuiyuanshengjiView selectView(QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper) {
        ShenqinghuiyuanshengjiEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ShenqinghuiyuanshengjiView(entity);
        } else {
            return null;
        }
	}


}
