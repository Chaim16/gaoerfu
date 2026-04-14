package com.yb.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.yb.utils.*;
import com.yb.service.*;
import com.yb.entity.*;
import com.yb.entity.view.*;
import java.util.stream.Collectors;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.yb.annotation.IgnoreAuth;
import com.yb.entity.ZhuangbeileixingEntity;
import com.yb.entity.view.ZhuangbeileixingView;

import com.yb.service.ZhuangbeileixingService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 装备类型
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:38
 */
@RestController
@RequestMapping("/zhuangbeileixing")
public class ZhuangbeileixingController {
    @Autowired
    private ZhuangbeileixingService zhuangbeileixingService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhuangbeileixingEntity zhuangbeileixing,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ZhuangbeileixingEntity> ew = new QueryWrapper<ZhuangbeileixingEntity>();


        //查询结果
		PageUtils page = zhuangbeileixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhuangbeileixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ZhuangbeileixingEntity zhuangbeileixing,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ZhuangbeileixingEntity> ew = new QueryWrapper<ZhuangbeileixingEntity>();

        //查询结果
		PageUtils page = zhuangbeileixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhuangbeileixing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhuangbeileixingEntity zhuangbeileixing){
       	QueryWrapper<ZhuangbeileixingEntity> ew = new QueryWrapper<ZhuangbeileixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhuangbeileixing, "zhuangbeileixing"));
        return R.ok().put("data", zhuangbeileixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhuangbeileixingEntity zhuangbeileixing){
        QueryWrapper< ZhuangbeileixingEntity> ew = new QueryWrapper< ZhuangbeileixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhuangbeileixing, "zhuangbeileixing"));
		ZhuangbeileixingView zhuangbeileixingView =  zhuangbeileixingService.selectView(ew);
		return R.ok("查询装备类型成功").put("data", zhuangbeileixingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhuangbeileixingEntity zhuangbeileixing = zhuangbeileixingService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhuangbeileixing,deSens);
        return R.ok().put("data", zhuangbeileixing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhuangbeileixingEntity zhuangbeileixing = zhuangbeileixingService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zhuangbeileixing,deSens);
        return R.ok().put("data", zhuangbeileixing);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZhuangbeileixingEntity zhuangbeileixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(zhuangbeileixingService.count(new QueryWrapper<ZhuangbeileixingEntity>().eq("zhuangbeileixing", zhuangbeileixing.getZhuangbeileixing()))>0) {
            return R.error("装备类型已存在");
        }
        //ValidatorUtils.validateEntity(zhuangbeileixing);
        zhuangbeileixingService.save(zhuangbeileixing);
        return R.ok().put("data",zhuangbeileixing.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZhuangbeileixingEntity zhuangbeileixing, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(zhuangbeileixingService.count(new QueryWrapper<ZhuangbeileixingEntity>().eq("zhuangbeileixing", zhuangbeileixing.getZhuangbeileixing()))>0) {
            return R.error("装备类型已存在");
        }
        //ValidatorUtils.validateEntity(zhuangbeileixing);
        zhuangbeileixingService.save(zhuangbeileixing);
        return R.ok().put("data",zhuangbeileixing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZhuangbeileixingEntity zhuangbeileixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhuangbeileixing);
        //验证字段唯一性，否则返回错误信息
        if(zhuangbeileixingService.count(new QueryWrapper<ZhuangbeileixingEntity>().ne("id", zhuangbeileixing.getId()).eq("zhuangbeileixing", zhuangbeileixing.getZhuangbeileixing()))>0) {
            return R.error("装备类型已存在");
        }
        //全部更新
        zhuangbeileixingService.updateById(zhuangbeileixing);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zhuangbeileixingService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
