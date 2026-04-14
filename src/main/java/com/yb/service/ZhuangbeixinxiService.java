package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ZhuangbeixinxiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ZhuangbeixinxiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ZhuangbeixinxiView;


/**
 * 装备信息
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:39
 */
public interface ZhuangbeixinxiService extends IService<ZhuangbeixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhuangbeixinxiVO> selectListVO(QueryWrapper<ZhuangbeixinxiEntity> wrapper);
   	
   	ZhuangbeixinxiVO selectVO(@Param("ew") QueryWrapper<ZhuangbeixinxiEntity> wrapper);
   	
   	List<ZhuangbeixinxiView> selectListView(QueryWrapper<ZhuangbeixinxiEntity> wrapper);
   	
   	ZhuangbeixinxiView selectView(@Param("ew") QueryWrapper<ZhuangbeixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ZhuangbeixinxiEntity> wrapper);

   	

}

