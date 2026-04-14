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
import com.yb.entity.CansaimingdanEntity;
import com.yb.entity.view.CansaimingdanView;

import com.yb.service.CansaimingdanService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 参赛名单
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:44
 */
@RestController
@RequestMapping("/cansaimingdan")
public class CansaimingdanController {
    @Autowired
    private CansaimingdanService cansaimingdanService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CansaimingdanEntity cansaimingdan,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			cansaimingdan.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<CansaimingdanEntity> ew = new QueryWrapper<CansaimingdanEntity>();


        //查询结果
		PageUtils page = cansaimingdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cansaimingdan), params), params));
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
    public R list(@RequestParam Map<String, Object> params,CansaimingdanEntity cansaimingdan,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fabushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date fabushijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<CansaimingdanEntity> ew = new QueryWrapper<CansaimingdanEntity>();
        if(fabushijianstart!=null) ew.ge("fabushijian", fabushijianstart);
        if(fabushijianend!=null) ew.le("fabushijian", fabushijianend);

        //查询结果
		PageUtils page = cansaimingdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, cansaimingdan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CansaimingdanEntity cansaimingdan){
       	QueryWrapper<CansaimingdanEntity> ew = new QueryWrapper<CansaimingdanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( cansaimingdan, "cansaimingdan"));
        return R.ok().put("data", cansaimingdanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CansaimingdanEntity cansaimingdan){
        QueryWrapper< CansaimingdanEntity> ew = new QueryWrapper< CansaimingdanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( cansaimingdan, "cansaimingdan"));
		CansaimingdanView cansaimingdanView =  cansaimingdanService.selectView(ew);
		return R.ok("查询参赛名单成功").put("data", cansaimingdanView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CansaimingdanEntity cansaimingdan = cansaimingdanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(cansaimingdan,deSens);
        return R.ok().put("data", cansaimingdan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CansaimingdanEntity cansaimingdan = cansaimingdanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(cansaimingdan,deSens);
        return R.ok().put("data", cansaimingdan);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CansaimingdanEntity cansaimingdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cansaimingdan);
        cansaimingdanService.save(cansaimingdan);
        return R.ok().put("data",cansaimingdan.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CansaimingdanEntity cansaimingdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cansaimingdan);
        cansaimingdanService.save(cansaimingdan);
        return R.ok().put("data",cansaimingdan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CansaimingdanEntity cansaimingdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(cansaimingdan);
        //全部更新
        cansaimingdanService.updateById(cansaimingdan);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        cansaimingdanService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
