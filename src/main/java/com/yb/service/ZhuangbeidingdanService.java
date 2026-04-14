package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ZhuangbeidingdanEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ZhuangbeidingdanVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ZhuangbeidingdanView;


/**
 * 装备订单
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:42
 */
public interface ZhuangbeidingdanService extends IService<ZhuangbeidingdanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhuangbeidingdanVO> selectListVO(QueryWrapper<ZhuangbeidingdanEntity> wrapper);
   	
   	ZhuangbeidingdanVO selectVO(@Param("ew") QueryWrapper<ZhuangbeidingdanEntity> wrapper);
   	
   	List<ZhuangbeidingdanView> selectListView(QueryWrapper<ZhuangbeidingdanEntity> wrapper);
   	
   	ZhuangbeidingdanView selectView(@Param("ew") QueryWrapper<ZhuangbeidingdanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ZhuangbeidingdanEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<ZhuangbeidingdanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<ZhuangbeidingdanEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<ZhuangbeidingdanEntity> wrapper);



}

