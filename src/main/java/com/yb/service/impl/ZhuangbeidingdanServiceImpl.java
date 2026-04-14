package com.yb.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yb.utils.PageUtils;
import com.yb.utils.Query;


import com.yb.dao.ZhuangbeidingdanDao;
import com.yb.entity.ZhuangbeidingdanEntity;
import com.yb.service.ZhuangbeidingdanService;
import com.yb.entity.vo.ZhuangbeidingdanVO;
import com.yb.entity.view.ZhuangbeidingdanView;

@Service("zhuangbeidingdanService")
public class ZhuangbeidingdanServiceImpl extends ServiceImpl<ZhuangbeidingdanDao, ZhuangbeidingdanEntity> implements ZhuangbeidingdanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhuangbeidingdanEntity> page = baseMapper.selectPage(new Query<ZhuangbeidingdanEntity>(params).getPage(),new QueryWrapper<ZhuangbeidingdanEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ZhuangbeidingdanEntity> wrapper) {
        Page<ZhuangbeidingdanEntity> page = baseMapper.selectPage(new Query<ZhuangbeidingdanEntity>(params).getPage(),wrapper);
        Page<ZhuangbeidingdanView> pageVo = (Page<ZhuangbeidingdanView>)page.convert(ZhuangbeidingdanView::new);
        return new PageUtils(pageVo);
 	}

    
    @Override
	public List<ZhuangbeidingdanVO> selectListVO(QueryWrapper<ZhuangbeidingdanEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZhuangbeidingdanVO selectVO(QueryWrapper<ZhuangbeidingdanEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZhuangbeidingdanView> selectListView(QueryWrapper<ZhuangbeidingdanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhuangbeidingdanView selectView(QueryWrapper<ZhuangbeidingdanEntity> wrapper) {
        ZhuangbeidingdanEntity entity = baseMapper.selectOne(wrapper);
        if (null != entity) {
            return new ZhuangbeidingdanView(entity);
        } else {
            return null;
        }
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<ZhuangbeidingdanEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<ZhuangbeidingdanEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<ZhuangbeidingdanEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
