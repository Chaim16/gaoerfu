package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ZhuangbeileixingEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ZhuangbeileixingVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ZhuangbeileixingView;


/**
 * 装备类型
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:38
 */
public interface ZhuangbeileixingService extends IService<ZhuangbeileixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhuangbeileixingVO> selectListVO(QueryWrapper<ZhuangbeileixingEntity> wrapper);
   	
   	ZhuangbeileixingVO selectVO(@Param("ew") QueryWrapper<ZhuangbeileixingEntity> wrapper);
   	
   	List<ZhuangbeileixingView> selectListView(QueryWrapper<ZhuangbeileixingEntity> wrapper);
   	
   	ZhuangbeileixingView selectView(@Param("ew") QueryWrapper<ZhuangbeileixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ZhuangbeileixingEntity> wrapper);

   	

}

