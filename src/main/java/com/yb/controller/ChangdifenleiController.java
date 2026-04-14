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
import com.yb.entity.ChangdifenleiEntity;
import com.yb.entity.view.ChangdifenleiView;

import com.yb.service.ChangdifenleiService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 场地分类
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:39
 */
@RestController
@RequestMapping("/changdifenlei")
public class ChangdifenleiController {
    @Autowired
    private ChangdifenleiService changdifenleiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChangdifenleiEntity changdifenlei,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ChangdifenleiEntity> ew = new QueryWrapper<ChangdifenleiEntity>();


        //查询结果
		PageUtils page = changdifenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changdifenlei), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ChangdifenleiEntity changdifenlei,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ChangdifenleiEntity> ew = new QueryWrapper<ChangdifenleiEntity>();

        //查询结果
		PageUtils page = changdifenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changdifenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChangdifenleiEntity changdifenlei){
       	QueryWrapper<ChangdifenleiEntity> ew = new QueryWrapper<ChangdifenleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( changdifenlei, "changdifenlei"));
        return R.ok().put("data", changdifenleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChangdifenleiEntity changdifenlei){
        QueryWrapper< ChangdifenleiEntity> ew = new QueryWrapper< ChangdifenleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( changdifenlei, "changdifenlei"));
		ChangdifenleiView changdifenleiView =  changdifenleiService.selectView(ew);
		return R.ok("查询场地分类成功").put("data", changdifenleiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChangdifenleiEntity changdifenlei = changdifenleiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changdifenlei,deSens);
        return R.ok().put("data", changdifenlei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChangdifenleiEntity changdifenlei = changdifenleiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changdifenlei,deSens);
        return R.ok().put("data", changdifenlei);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ChangdifenleiEntity changdifenlei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(changdifenleiService.count(new QueryWrapper<ChangdifenleiEntity>().eq("changdifenlei", changdifenlei.getChangdifenlei()))>0) {
            return R.error("场地分类已存在");
        }
        //ValidatorUtils.validateEntity(changdifenlei);
        changdifenleiService.save(changdifenlei);
        return R.ok().put("data",changdifenlei.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ChangdifenleiEntity changdifenlei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(changdifenleiService.count(new QueryWrapper<ChangdifenleiEntity>().eq("changdifenlei", changdifenlei.getChangdifenlei()))>0) {
            return R.error("场地分类已存在");
        }
        //ValidatorUtils.validateEntity(changdifenlei);
        changdifenleiService.save(changdifenlei);
        return R.ok().put("data",changdifenlei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ChangdifenleiEntity changdifenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changdifenlei);
        //验证字段唯一性，否则返回错误信息
        if(changdifenleiService.count(new QueryWrapper<ChangdifenleiEntity>().ne("id", changdifenlei.getId()).eq("changdifenlei", changdifenlei.getChangdifenlei()))>0) {
            return R.error("场地分类已存在");
        }
        //全部更新
        changdifenleiService.updateById(changdifenlei);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        changdifenleiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
