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
import com.yb.entity.HuiyuandengjitixiEntity;
import com.yb.entity.view.HuiyuandengjitixiView;

import com.yb.service.HuiyuandengjitixiService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;
import com.yb.service.StoreupService;
import com.yb.entity.StoreupEntity;

/**
 * 会员等级体系
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
@RestController
@RequestMapping("/huiyuandengjitixi")
public class HuiyuandengjitixiController {
    @Autowired
    private HuiyuandengjitixiService huiyuandengjitixiService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,HuiyuandengjitixiEntity huiyuandengjitixi,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<HuiyuandengjitixiEntity> ew = new QueryWrapper<HuiyuandengjitixiEntity>();


        //查询结果
		PageUtils page = huiyuandengjitixiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huiyuandengjitixi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,HuiyuandengjitixiEntity huiyuandengjitixi,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<HuiyuandengjitixiEntity> ew = new QueryWrapper<HuiyuandengjitixiEntity>();
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = huiyuandengjitixiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, huiyuandengjitixi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( HuiyuandengjitixiEntity huiyuandengjitixi){
       	QueryWrapper<HuiyuandengjitixiEntity> ew = new QueryWrapper<HuiyuandengjitixiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( huiyuandengjitixi, "huiyuandengjitixi"));
        return R.ok().put("data", huiyuandengjitixiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(HuiyuandengjitixiEntity huiyuandengjitixi){
        QueryWrapper< HuiyuandengjitixiEntity> ew = new QueryWrapper< HuiyuandengjitixiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( huiyuandengjitixi, "huiyuandengjitixi"));
		HuiyuandengjitixiView huiyuandengjitixiView =  huiyuandengjitixiService.selectView(ew);
		return R.ok("查询会员等级体系成功").put("data", huiyuandengjitixiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        HuiyuandengjitixiEntity huiyuandengjitixi = huiyuandengjitixiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(huiyuandengjitixi,deSens);
        return R.ok().put("data", huiyuandengjitixi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        HuiyuandengjitixiEntity huiyuandengjitixi = huiyuandengjitixiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(huiyuandengjitixi,deSens);
        return R.ok().put("data", huiyuandengjitixi);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody HuiyuandengjitixiEntity huiyuandengjitixi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huiyuandengjitixi);
        huiyuandengjitixiService.save(huiyuandengjitixi);
        return R.ok().put("data",huiyuandengjitixi.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody HuiyuandengjitixiEntity huiyuandengjitixi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huiyuandengjitixi);
        huiyuandengjitixiService.save(huiyuandengjitixi);
        return R.ok().put("data",huiyuandengjitixi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody HuiyuandengjitixiEntity huiyuandengjitixi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(huiyuandengjitixi);
        //全部更新
        huiyuandengjitixiService.updateById(huiyuandengjitixi);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        huiyuandengjitixiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
