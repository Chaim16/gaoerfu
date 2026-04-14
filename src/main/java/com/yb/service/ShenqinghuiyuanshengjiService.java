package com.yb.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yb.utils.PageUtils;
import com.yb.entity.ShenqinghuiyuanshengjiEntity;
import java.util.List;
import java.util.Map;
import com.yb.entity.vo.ShenqinghuiyuanshengjiVO;
import org.apache.ibatis.annotations.Param;
import com.yb.entity.view.ShenqinghuiyuanshengjiView;


/**
 * 申请会员升级
 *
 * @author 
 * @email 
 * @date 2026-04-06 18:15:45
 */
public interface ShenqinghuiyuanshengjiService extends IService<ShenqinghuiyuanshengjiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShenqinghuiyuanshengjiVO> selectListVO(QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper);
   	
   	ShenqinghuiyuanshengjiVO selectVO(@Param("ew") QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper);
   	
   	List<ShenqinghuiyuanshengjiView> selectListView(QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper);
   	
   	ShenqinghuiyuanshengjiView selectView(@Param("ew") QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ShenqinghuiyuanshengjiEntity> wrapper);

   	

}

