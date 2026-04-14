package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ZujiedingdanEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ZujiedingdanVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ZujiedingdanView;


/**
 * 租借订单
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:42
 */
public interface ZujiedingdanService extends IService<ZujiedingdanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZujiedingdanVO> selectListVO(QueryWrapper<ZujiedingdanEntity> wrapper);
   	
   	ZujiedingdanVO selectVO(@Param("ew") QueryWrapper<ZujiedingdanEntity> wrapper);
   	
   	List<ZujiedingdanView> selectListView(QueryWrapper<ZujiedingdanEntity> wrapper);
   	
   	ZujiedingdanView selectView(@Param("ew") QueryWrapper<ZujiedingdanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ZujiedingdanEntity> wrapper);

   	

}

