package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ZhuangbeiquxiaoEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ZhuangbeiquxiaoVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ZhuangbeiquxiaoView;


/**
 * 装备取消
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:43
 */
public interface ZhuangbeiquxiaoService extends IService<ZhuangbeiquxiaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhuangbeiquxiaoVO> selectListVO(QueryWrapper<ZhuangbeiquxiaoEntity> wrapper);
   	
   	ZhuangbeiquxiaoVO selectVO(@Param("ew") QueryWrapper<ZhuangbeiquxiaoEntity> wrapper);
   	
   	List<ZhuangbeiquxiaoView> selectListView(QueryWrapper<ZhuangbeiquxiaoEntity> wrapper);
   	
   	ZhuangbeiquxiaoView selectView(@Param("ew") QueryWrapper<ZhuangbeiquxiaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ZhuangbeiquxiaoEntity> wrapper);

   	

}

