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
import com.yb.entity.DiaobanshenqingEntity;
import com.yb.entity.view.DiaobanshenqingView;

import com.yb.service.DiaobanshenqingService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 调班申请
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
@RestController
@RequestMapping("/diaobanshenqing")
public class DiaobanshenqingController {
    @Autowired
    private DiaobanshenqingService diaobanshenqingService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DiaobanshenqingEntity diaobanshenqing,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jiaolian")) {
			diaobanshenqing.setJiaoliangonghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<DiaobanshenqingEntity> ew = new QueryWrapper<DiaobanshenqingEntity>();


        //查询结果
		PageUtils page = diaobanshenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, diaobanshenqing), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DiaobanshenqingEntity diaobanshenqing,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date shenqingshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date shenqingshijianend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date diaobanriqistart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date diaobanriqiend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<DiaobanshenqingEntity> ew = new QueryWrapper<DiaobanshenqingEntity>();
        if(shenqingshijianstart!=null) ew.ge("shenqingshijian", shenqingshijianstart);
        if(shenqingshijianend!=null) ew.le("shenqingshijian", shenqingshijianend);
        if(diaobanriqistart!=null) ew.ge("diaobanriqi", diaobanriqistart);
        if(diaobanriqiend!=null) ew.le("diaobanriqi", diaobanriqiend);

        //查询结果
		PageUtils page = diaobanshenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, diaobanshenqing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DiaobanshenqingEntity diaobanshenqing){
       	QueryWrapper<DiaobanshenqingEntity> ew = new QueryWrapper<DiaobanshenqingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( diaobanshenqing, "diaobanshenqing"));
        return R.ok().put("data", diaobanshenqingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DiaobanshenqingEntity diaobanshenqing){
        QueryWrapper< DiaobanshenqingEntity> ew = new QueryWrapper< DiaobanshenqingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( diaobanshenqing, "diaobanshenqing"));
		DiaobanshenqingView diaobanshenqingView =  diaobanshenqingService.selectView(ew);
		return R.ok("查询调班申请成功").put("data", diaobanshenqingView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DiaobanshenqingEntity diaobanshenqing = diaobanshenqingService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(diaobanshenqing,deSens);
        return R.ok().put("data", diaobanshenqing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DiaobanshenqingEntity diaobanshenqing = diaobanshenqingService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(diaobanshenqing,deSens);
        return R.ok().put("data", diaobanshenqing);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DiaobanshenqingEntity diaobanshenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(diaobanshenqing);
        diaobanshenqingService.save(diaobanshenqing);
        return R.ok().put("data",diaobanshenqing.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DiaobanshenqingEntity diaobanshenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(diaobanshenqing);
        diaobanshenqingService.save(diaobanshenqing);
        return R.ok().put("data",diaobanshenqing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DiaobanshenqingEntity diaobanshenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(diaobanshenqing);
        //全部更新
        diaobanshenqingService.updateById(diaobanshenqing);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<DiaobanshenqingEntity> list = new ArrayList<DiaobanshenqingEntity>();
        for(Long id : ids) {
            DiaobanshenqingEntity diaobanshenqing = diaobanshenqingService.getById(id);
            diaobanshenqing.setSfsh(sfsh);
            diaobanshenqing.setShhf(shhf);
            list.add(diaobanshenqing);
        }
        diaobanshenqingService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        diaobanshenqingService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
