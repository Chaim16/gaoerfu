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
import com.yb.entity.KechengtuikuanEntity;
import com.yb.entity.view.KechengtuikuanView;

import com.yb.service.KechengtuikuanService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 课程退款
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:41
 */
@RestController
@RequestMapping("/kechengtuikuan")
public class KechengtuikuanController {
    @Autowired
    private KechengtuikuanService kechengtuikuanService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,KechengtuikuanEntity kechengtuikuan,
                @RequestParam(required = false) Double shengyumingestart,
                @RequestParam(required = false) Double shengyumingeend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jiaolian")) {
			kechengtuikuan.setJiaoliangonghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			kechengtuikuan.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<KechengtuikuanEntity> ew = new QueryWrapper<KechengtuikuanEntity>();
        if(shengyumingestart!=null) ew.ge("shengyuminge", shengyumingestart);
        if(shengyumingeend!=null) ew.le("shengyuminge", shengyumingeend);


        //查询结果
		PageUtils page = kechengtuikuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kechengtuikuan), params), params));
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
    public R list(@RequestParam Map<String, Object> params,KechengtuikuanEntity kechengtuikuan,
                @RequestParam(required = false) Double kechengjiagestart,
                @RequestParam(required = false) Double kechengjiageend,
                @RequestParam(required = false) Double jifenyuestart,
                @RequestParam(required = false) Double jifenyueend,
                @RequestParam(required = false) Double shengyumingestart,
                @RequestParam(required = false) Double shengyumingeend,
                @RequestParam(required = false) Double zongfeiyongstart,
                @RequestParam(required = false) Double zongfeiyongend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tuikuanshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date tuikuanshijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<KechengtuikuanEntity> ew = new QueryWrapper<KechengtuikuanEntity>();
        if(kechengjiagestart!=null) ew.ge("kechengjiage", kechengjiagestart);
        if(kechengjiageend!=null) ew.le("kechengjiage", kechengjiageend);
        if(jifenyuestart!=null) ew.ge("jifenyue", jifenyuestart);
        if(jifenyueend!=null) ew.le("jifenyue", jifenyueend);
        if(shengyumingestart!=null) ew.ge("shengyuminge", shengyumingestart);
        if(shengyumingeend!=null) ew.le("shengyuminge", shengyumingeend);
        if(zongfeiyongstart!=null) ew.ge("zongfeiyong", zongfeiyongstart);
        if(zongfeiyongend!=null) ew.le("zongfeiyong", zongfeiyongend);
        if(tuikuanshijianstart!=null) ew.ge("tuikuanshijian", tuikuanshijianstart);
        if(tuikuanshijianend!=null) ew.le("tuikuanshijian", tuikuanshijianend);

        //查询结果
		PageUtils page = kechengtuikuanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kechengtuikuan), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( KechengtuikuanEntity kechengtuikuan){
       	QueryWrapper<KechengtuikuanEntity> ew = new QueryWrapper<KechengtuikuanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( kechengtuikuan, "kechengtuikuan"));
        return R.ok().put("data", kechengtuikuanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KechengtuikuanEntity kechengtuikuan){
        QueryWrapper< KechengtuikuanEntity> ew = new QueryWrapper< KechengtuikuanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( kechengtuikuan, "kechengtuikuan"));
		KechengtuikuanView kechengtuikuanView =  kechengtuikuanService.selectView(ew);
		return R.ok("查询课程退款成功").put("data", kechengtuikuanView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KechengtuikuanEntity kechengtuikuan = kechengtuikuanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kechengtuikuan,deSens);
        return R.ok().put("data", kechengtuikuan);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        KechengtuikuanEntity kechengtuikuan = kechengtuikuanService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kechengtuikuan,deSens);
        return R.ok().put("data", kechengtuikuan);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody KechengtuikuanEntity kechengtuikuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kechengtuikuan);
        kechengtuikuanService.save(kechengtuikuan);
        return R.ok().put("data",kechengtuikuan.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody KechengtuikuanEntity kechengtuikuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kechengtuikuan);
        kechengtuikuanService.save(kechengtuikuan);
        return R.ok().put("data",kechengtuikuan.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody KechengtuikuanEntity kechengtuikuan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kechengtuikuan);
        //全部更新
        kechengtuikuanService.updateById(kechengtuikuan);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<KechengtuikuanEntity> list = new ArrayList<KechengtuikuanEntity>();
        for(Long id : ids) {
            KechengtuikuanEntity kechengtuikuan = kechengtuikuanService.getById(id);
            kechengtuikuan.setSfsh(sfsh);
            kechengtuikuan.setShhf(shhf);
            list.add(kechengtuikuan);
        }
        kechengtuikuanService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        kechengtuikuanService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
