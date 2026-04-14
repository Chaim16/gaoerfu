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
import com.yb.entity.ShenqinghuiyuanshengjiEntity;
import com.yb.entity.view.ShenqinghuiyuanshengjiView;

import com.yb.service.ShenqinghuiyuanshengjiService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 申请会员升级
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:45
 */
@RestController
@RequestMapping("/shenqinghuiyuanshengji")
public class ShenqinghuiyuanshengjiController {
    @Autowired
    private ShenqinghuiyuanshengjiService shenqinghuiyuanshengjiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShenqinghuiyuanshengjiEntity shenqinghuiyuanshengji,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			shenqinghuiyuanshengji.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<ShenqinghuiyuanshengjiEntity> ew = new QueryWrapper<ShenqinghuiyuanshengjiEntity>();


        //查询结果
		PageUtils page = shenqinghuiyuanshengjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shenqinghuiyuanshengji), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ShenqinghuiyuanshengjiEntity shenqinghuiyuanshengji,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date shenqingshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date shenqingshijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ShenqinghuiyuanshengjiEntity> ew = new QueryWrapper<ShenqinghuiyuanshengjiEntity>();
        if(shenqingshijianstart!=null) ew.ge("shenqingshijian", shenqingshijianstart);
        if(shenqingshijianend!=null) ew.le("shenqingshijian", shenqingshijianend);

        //查询结果
		PageUtils page = shenqinghuiyuanshengjiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shenqinghuiyuanshengji), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShenqinghuiyuanshengjiEntity shenqinghuiyuanshengji){
       	QueryWrapper<ShenqinghuiyuanshengjiEntity> ew = new QueryWrapper<ShenqinghuiyuanshengjiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shenqinghuiyuanshengji, "shenqinghuiyuanshengji"));
        return R.ok().put("data", shenqinghuiyuanshengjiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShenqinghuiyuanshengjiEntity shenqinghuiyuanshengji){
        QueryWrapper< ShenqinghuiyuanshengjiEntity> ew = new QueryWrapper< ShenqinghuiyuanshengjiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shenqinghuiyuanshengji, "shenqinghuiyuanshengji"));
		ShenqinghuiyuanshengjiView shenqinghuiyuanshengjiView =  shenqinghuiyuanshengjiService.selectView(ew);
		return R.ok("查询申请会员升级成功").put("data", shenqinghuiyuanshengjiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShenqinghuiyuanshengjiEntity shenqinghuiyuanshengji = shenqinghuiyuanshengjiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shenqinghuiyuanshengji,deSens);
        return R.ok().put("data", shenqinghuiyuanshengji);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShenqinghuiyuanshengjiEntity shenqinghuiyuanshengji = shenqinghuiyuanshengjiService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(shenqinghuiyuanshengji,deSens);
        return R.ok().put("data", shenqinghuiyuanshengji);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShenqinghuiyuanshengjiEntity shenqinghuiyuanshengji, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shenqinghuiyuanshengji);
        shenqinghuiyuanshengjiService.save(shenqinghuiyuanshengji);
        return R.ok().put("data",shenqinghuiyuanshengji.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShenqinghuiyuanshengjiEntity shenqinghuiyuanshengji, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shenqinghuiyuanshengji);
        shenqinghuiyuanshengjiService.save(shenqinghuiyuanshengji);
        return R.ok().put("data",shenqinghuiyuanshengji.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ShenqinghuiyuanshengjiEntity shenqinghuiyuanshengji, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shenqinghuiyuanshengji);
        //全部更新
        shenqinghuiyuanshengjiService.updateById(shenqinghuiyuanshengji);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ShenqinghuiyuanshengjiEntity> list = new ArrayList<ShenqinghuiyuanshengjiEntity>();
        for(Long id : ids) {
            ShenqinghuiyuanshengjiEntity shenqinghuiyuanshengji = shenqinghuiyuanshengjiService.getById(id);
            shenqinghuiyuanshengji.setSfsh(sfsh);
            shenqinghuiyuanshengji.setShhf(shhf);
            list.add(shenqinghuiyuanshengji);
        }
        shenqinghuiyuanshengjiService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shenqinghuiyuanshengjiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
