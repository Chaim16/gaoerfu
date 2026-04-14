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
import com.yb.entity.ChangdiquxiaoEntity;
import com.yb.entity.view.ChangdiquxiaoView;

import com.yb.service.ChangdiquxiaoService;
import com.yb.utils.PageUtils;
import com.yb.utils.R;
import com.yb.utils.MPUtil;
import com.yb.utils.MapUtils;
import com.yb.utils.CommonUtil;
import java.io.IOException;

/**
 * 场地取消
 * 后端接口
 * @author 
 * @email 
 * @date 2026-04-06 18:15:40
 */
@RestController
@RequestMapping("/changdiquxiao")
public class ChangdiquxiaoController {
    @Autowired
    private ChangdiquxiaoService changdiquxiaoService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChangdiquxiaoEntity changdiquxiao,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			changdiquxiao.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        QueryWrapper<ChangdiquxiaoEntity> ew = new QueryWrapper<ChangdiquxiaoEntity>();


        //查询结果
		PageUtils page = changdiquxiaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changdiquxiao), params), params));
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
    public R list(@RequestParam Map<String, Object> params,ChangdiquxiaoEntity changdiquxiao,
                @RequestParam(required = false) Double changdijiagestart,
                @RequestParam(required = false) Double changdijiageend,
                @RequestParam(required = false) Double jifenyuestart,
                @RequestParam(required = false) Double jifenyueend,
                @RequestParam(required = false) Double yuyueshizhangstart,
                @RequestParam(required = false) Double yuyueshizhangend,
                @RequestParam(required = false) Double zongfeiyongstart,
                @RequestParam(required = false) Double zongfeiyongend,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date quxiaoshijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd HH:mm:ss") Date quxiaoshijianend,
		HttpServletRequest request){
        //设置查询条件
        QueryWrapper<ChangdiquxiaoEntity> ew = new QueryWrapper<ChangdiquxiaoEntity>();
        if(changdijiagestart!=null) ew.ge("changdijiage", changdijiagestart);
        if(changdijiageend!=null) ew.le("changdijiage", changdijiageend);
        if(jifenyuestart!=null) ew.ge("jifenyue", jifenyuestart);
        if(jifenyueend!=null) ew.le("jifenyue", jifenyueend);
        if(yuyueshizhangstart!=null) ew.ge("yuyueshizhang", yuyueshizhangstart);
        if(yuyueshizhangend!=null) ew.le("yuyueshizhang", yuyueshizhangend);
        if(zongfeiyongstart!=null) ew.ge("zongfeiyong", zongfeiyongstart);
        if(zongfeiyongend!=null) ew.le("zongfeiyong", zongfeiyongend);
        if(quxiaoshijianstart!=null) ew.ge("quxiaoshijian", quxiaoshijianstart);
        if(quxiaoshijianend!=null) ew.le("quxiaoshijian", quxiaoshijianend);

        //查询结果
		PageUtils page = changdiquxiaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, changdiquxiao), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChangdiquxiaoEntity changdiquxiao){
       	QueryWrapper<ChangdiquxiaoEntity> ew = new QueryWrapper<ChangdiquxiaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( changdiquxiao, "changdiquxiao"));
        return R.ok().put("data", changdiquxiaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChangdiquxiaoEntity changdiquxiao){
        QueryWrapper< ChangdiquxiaoEntity> ew = new QueryWrapper< ChangdiquxiaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( changdiquxiao, "changdiquxiao"));
		ChangdiquxiaoView changdiquxiaoView =  changdiquxiaoService.selectView(ew);
		return R.ok("查询场地取消成功").put("data", changdiquxiaoView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChangdiquxiaoEntity changdiquxiao = changdiquxiaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changdiquxiao,deSens);
        return R.ok().put("data", changdiquxiao);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChangdiquxiaoEntity changdiquxiao = changdiquxiaoService.getById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(changdiquxiao,deSens);
        return R.ok().put("data", changdiquxiao);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ChangdiquxiaoEntity changdiquxiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changdiquxiao);
        changdiquxiaoService.save(changdiquxiao);
        return R.ok().put("data",changdiquxiao.getId());
    }

    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ChangdiquxiaoEntity changdiquxiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changdiquxiao);
        changdiquxiaoService.save(changdiquxiao);
        return R.ok().put("data",changdiquxiao.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ChangdiquxiaoEntity changdiquxiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(changdiquxiao);
        //全部更新
        changdiquxiaoService.updateById(changdiquxiao);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<ChangdiquxiaoEntity> list = new ArrayList<ChangdiquxiaoEntity>();
        for(Long id : ids) {
            ChangdiquxiaoEntity changdiquxiao = changdiquxiaoService.getById(id);
            changdiquxiao.setSfsh(sfsh);
            changdiquxiao.setShhf(shhf);
            list.add(changdiquxiao);
        }
        changdiquxiaoService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        changdiquxiaoService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }





    // hasAlipay:否




}
