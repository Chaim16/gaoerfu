package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ZhuangbeituikuanEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ZhuangbeituikuanVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ZhuangbeituikuanView;


/**
 * 装备退款
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
public interface ZhuangbeituikuanService extends IService<ZhuangbeituikuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhuangbeituikuanVO> selectListVO(QueryWrapper<ZhuangbeituikuanEntity> wrapper);
   	
   	ZhuangbeituikuanVO selectVO(@Param("ew") QueryWrapper<ZhuangbeituikuanEntity> wrapper);
   	
   	List<ZhuangbeituikuanView> selectListView(QueryWrapper<ZhuangbeituikuanEntity> wrapper);
   	
   	ZhuangbeituikuanView selectView(@Param("ew") QueryWrapper<ZhuangbeituikuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ZhuangbeituikuanEntity> wrapper);

   	

}

