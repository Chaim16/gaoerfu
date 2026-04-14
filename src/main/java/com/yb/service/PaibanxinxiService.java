package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.PaibanxinxiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.PaibanxinxiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.PaibanxinxiView;


/**
 * 排班信息
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
public interface PaibanxinxiService extends IService<PaibanxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<PaibanxinxiVO> selectListVO(QueryWrapper<PaibanxinxiEntity> wrapper);
   	
   	PaibanxinxiVO selectVO(@Param("ew") QueryWrapper<PaibanxinxiEntity> wrapper);
   	
   	List<PaibanxinxiView> selectListView(QueryWrapper<PaibanxinxiEntity> wrapper);
   	
   	PaibanxinxiView selectView(@Param("ew") QueryWrapper<PaibanxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<PaibanxinxiEntity> wrapper);

   	

}

