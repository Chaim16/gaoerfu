package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ZujiequxiaoEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ZujiequxiaoVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ZujiequxiaoView;


/**
 * 租借取消
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
public interface ZujiequxiaoService extends IService<ZujiequxiaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZujiequxiaoVO> selectListVO(QueryWrapper<ZujiequxiaoEntity> wrapper);
   	
   	ZujiequxiaoVO selectVO(@Param("ew") QueryWrapper<ZujiequxiaoEntity> wrapper);
   	
   	List<ZujiequxiaoView> selectListView(QueryWrapper<ZujiequxiaoEntity> wrapper);
   	
   	ZujiequxiaoView selectView(@Param("ew") QueryWrapper<ZujiequxiaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ZujiequxiaoEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<ZujiequxiaoEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<ZujiequxiaoEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<ZujiequxiaoEntity> wrapper);



}

