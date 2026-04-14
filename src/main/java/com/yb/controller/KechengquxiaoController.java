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
import com.yb.entity.KechengquxiaoEntity;
import com.yb.entity.view.KechengquxiaoView;

import com.yb.service.KechengquxiaoService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 课程取消
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:41
 */
@RestController
@RequestMapping("/kechengquxiao")
public class KechengquxiaoController {
    @Autowired
    private KechengquxiaoService kechengquxiaoService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,KechengquxiaoEntity kechengquxiao,
                @RequestParam(required = false) Double shengyumingestart,
                @RequestParam(required = false) Double shengyumingeend,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jiaolian")) {
			kechengquxiao.setJiaoliangonghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			kechengquxiao.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<KechengquxiaoEntity> ew = new QueryWrapper<KechengquxiaoEntity>();
        if(shengyumingestart!=null) ew.ge("shengyuminge", shengyumingestart);
        if(shengyumingeend!=null) ew.le("shengyuminge", shengyumingeend);


        //查询结果
		PageUtils page = kechengquxiaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kechengquxiao), params), params));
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
    public R list(@RequestParam Map<String, Object> params,KechengquxiaoEntity kechengquxiao,
                @RequestParam(required = false) Double kechengjiagestart,
                @RequestParam(required = false) Double kechengjiageend,
                @RequestParam(required = false) Double jifenyuestart,
                @RequestParam(required = false) Double jifenyueend,
                @RequestParam(required = false) Double shengyumingestart,
                @RequestParam(required = false) Double shengyumingeend,
                @RequestParam(required = false) Double zongfeiyongstart,
                @RequestParam(required = false) Double zongfeiyongend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date quxiaoshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date quxiaoshijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<KechengquxiaoEntity> ew = new QueryWrapper<KechengquxiaoEntity>();
        if(kechengjiagestart!=null) ew.ge("kechengjiage", kechengjiagestart);
        if(kechengjiageend!=null) ew.le("kechengjiage", kechengjiageend);
        if(jifenyuestart!=null) ew.ge("jifenyue", jifenyuestart);
        if(jifenyueend!=null) ew.le("jifenyue", jifenyueend);
        if(shengyumingestart!=null) ew.ge("shengyuminge", shengyumingestart);
        if(shengyumingeend!=null) ew.le("shengyuminge", shengyumingeend);
        if(zongfeiyongstart!=null) ew.ge("zongfeiyong", zongfeiyongstart);
        if(zongfeiyongend!=null) ew.le("zongfeiyong", zongfeiyongend);
        if(quxiaoshijianstart!=null) ew.ge("quxiaoshijian", quxiaoshijianstart);
        if(quxiaoshijianend!=null) ew.le("quxiaoshijian", quxiaoshijianend);

        //查询结果
		PageUtils page = kechengquxiaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, kechengquxiao), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( KechengquxiaoEntity kechengquxiao){
       	QueryWrapper<KechengquxiaoEntity> ew = new QueryWrapper<KechengquxiaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( kechengquxiao, "kechengquxiao"));
        return R.ok().put("data", kechengquxiaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(KechengquxiaoEntity kechengquxiao){
        QueryWrapper< KechengquxiaoEntity> ew = new QueryWrapper< KechengquxiaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( kechengquxiao, "kechengquxiao"));
		KechengquxiaoView kechengquxiaoView =  kechengquxiaoService.selectView(ew);
		return R.ok("查询课程取消成功").put("data", kechengquxiaoView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        KechengquxiaoEntity kechengquxiao = kechengquxiaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kechengquxiao,deSens);
        return R.ok().put("data", kechengquxiao);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        KechengquxiaoEntity kechengquxiao = kechengquxiaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(kechengquxiao,deSens);
        return R.ok().put("data", kechengquxiao);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody KechengquxiaoEntity kechengquxiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kechengquxiao);
        kechengquxiaoService.save(kechengquxiao);
        return R.ok().put("data",kechengquxiao.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody KechengquxiaoEntity kechengquxiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kechengquxiao);
        kechengquxiaoService.save(kechengquxiao);
        return R.ok().put("data",kechengquxiao.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody KechengquxiaoEntity kechengquxiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(kechengquxiao);
        //全部更新
        kechengquxiaoService.updateById(kechengquxiao);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<KechengquxiaoEntity> list = new ArrayList<KechengquxiaoEntity>();
        for(Long id : ids) {
            KechengquxiaoEntity kechengquxiao = kechengquxiaoService.getById(id);
            kechengquxiao.setSfsh(sfsh);
            kechengquxiao.setShhf(shhf);
            list.add(kechengquxiao);
        }
        kechengquxiaoService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        kechengquxiaoService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
