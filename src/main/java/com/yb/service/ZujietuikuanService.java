package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ZujietuikuanEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ZujietuikuanVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ZujietuikuanView;


/**
 * 租借退款
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
public interface ZujietuikuanService extends IService<ZujietuikuanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZujietuikuanVO> selectListVO(QueryWrapper<ZujietuikuanEntity> wrapper);
   	
   	ZujietuikuanVO selectVO(@Param("ew") QueryWrapper<ZujietuikuanEntity> wrapper);
   	
   	List<ZujietuikuanView> selectListView(QueryWrapper<ZujietuikuanEntity> wrapper);
   	
   	ZujietuikuanView selectView(@Param("ew") QueryWrapper<ZujietuikuanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ZujietuikuanEntity> wrapper);

   	

}

