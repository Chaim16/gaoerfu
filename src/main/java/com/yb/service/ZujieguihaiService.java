package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ZujieguihaiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ZujieguihaiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ZujieguihaiView;


/**
 * 租借归还
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:45
 */
public interface ZujieguihaiService extends IService<ZujieguihaiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZujieguihaiVO> selectListVO(QueryWrapper<ZujieguihaiEntity> wrapper);
   	
   	ZujieguihaiVO selectVO(@Param("ew") QueryWrapper<ZujieguihaiEntity> wrapper);
   	
   	List<ZujieguihaiView> selectListView(QueryWrapper<ZujieguihaiEntity> wrapper);
   	
   	ZujieguihaiView selectView(@Param("ew") QueryWrapper<ZujieguihaiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ZujieguihaiEntity> wrapper);

   	

}

