<template>
	<div class="home-content" :style="{'backgroundImage': indexBgUrl?`url(${$base.url + indexBgUrl})`:''}">
		<!-- title -->
		<div id="home-title" class="home-title animate__animated">
			<div class="titles" >
				<span>欢迎使用</span>
				{{this.$project.projectName}}
			</div>
		</div>
		<!-- statis -->
		<div class="statis-box">
			<div id="statis1" class="statis1 animate__animated" v-if="isAuth('yonghu','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-zhangjie8"></span>
				</div>
				<div class="right">
					<div class="num">{{yonghuCount}}</div>
					<div class="name">用户总数</div>
				</div>
			</div>
			<div id="statis2" class="statis2 animate__animated" v-if="isAuth('kechengxinxi','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-huifu18"></span>
				</div>
				<div class="right">
					<div class="num">{{kechengxinxiCount}}</div>
					<div class="name">课程信息总数</div>
				</div>
			</div>
			<div id="statis3" class="statis3 animate__animated" v-if="isAuth('kechengyuyue','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-xiaoliang17"></span>
				</div>
				<div class="right">
					<div class="num">{{kechengyuyueCount}}</div>
					<div class="name">课程预约总数</div>
				</div>
			</div>
			<div id="statis4" class="statis4 animate__animated" v-if="isAuth('saishibaoming','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-chujia3"></span>
				</div>
				<div class="right">
					<div class="num">{{saishibaomingCount}}</div>
					<div class="name">赛事报名总数</div>
				</div>
			</div>
			<div id="statis5" class="statis5 animate__animated" v-if="isAuth('zhuangbeidingdan','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-qita3"></span>
				</div>
				<div class="right">
					<div class="num">{{zhuangbeidingdanCount}}</div>
					<div class="name">装备订单总数</div>
				</div>
			</div>
			<div id="statis6" class="statis6 animate__animated" v-if="isAuth('zujiequxiao','首页总数')">
				<div class="left">
					<span class="icon iconfont icon-a-fenxiang2"></span>
				</div>
				<div class="right">
					<div class="num">{{zujiequxiaoCount}}</div>
					<div class="name">租借取消总数</div>
				</div>
			</div>
		</div>
		<!-- statis -->
	
		<!-- echarts -->
		<!-- 10 -->
		<div class="type10">
			<div class="echarts1 animate__animated" v-if="isAuth('yonghu','首页统计',2)">
				<el-select
					v-if="changeStatQuery(['users'])"
					v-model="yonghuchartQuery1.huiyuandengji" placeholder="会员等级" @change="yonghuChat1" clearable>
					<el-option v-for="item in yonghuChartOptions1" :label="item" :value="item"></el-option>
				</el-select>
				<div id="yonghuChart1" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts2 animate__animated" v-if="isAuth('kechengxinxi','首页统计',2)">
				<div id="kechengxinxiChart1" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts3 animate__animated" v-if="isAuth('kechengyuyue','首页统计',2)">
				<el-select
					v-if="changeStatQuery(['users'])"
					v-model="kechengyuyuechartQuery1.jiaolianxingming" placeholder="教练姓名" @change="kechengyuyueChat1" clearable>
					<el-option v-for="item in kechengyuyueChartOptions1" :label="item" :value="item"></el-option>
				</el-select>
				<div id="kechengyuyueChart1" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts4 animate__animated" v-if="isAuth('kechengyuyue','首页统计',2)">
				<el-select
					v-if="changeStatQuery(['users'])"
					v-model="kechengyuyuechartQuery2.jiaolianxingming" placeholder="教练姓名" @change="kechengyuyueChat2" clearable>
					<el-option v-for="item in kechengyuyueChartOptions2" :label="item" :value="item"></el-option>
				</el-select>
				<div id="kechengyuyueChart2" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts5 animate__animated" v-if="isAuth('kechengyuyue','首页统计',2)">
				<el-select
					v-if="changeStatQuery(['users'])"
					v-model="kechengyuyuechartQuery3.jiaolianxingming" placeholder="教练姓名" @change="kechengyuyueChat3" clearable>
					<el-option v-for="item in kechengyuyueChartOptions3" :label="item" :value="item"></el-option>
				</el-select>
				<div id="kechengyuyueChart3" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts6 animate__animated" v-if="isAuth('saishibaoming','首页统计',2)">
				<el-select
					v-if="changeStatQuery(['users'])"
					v-model="saishibaomingchartQuery1.saishimingcheng" placeholder="赛事名称" @change="saishibaomingChat1" clearable>
					<el-option v-for="item in saishibaomingChartOptions1" :label="item" :value="item"></el-option>
				</el-select>
				<div id="saishibaomingChart1" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts7 animate__animated" v-if="isAuth('saishibaoming','首页统计',2)">
				<el-select
					v-if="changeStatQuery(['users'])"
					v-model="saishibaomingchartQuery2.saishimingcheng" placeholder="赛事名称" @change="saishibaomingChat2" clearable>
					<el-option v-for="item in saishibaomingChartOptions2" :label="item" :value="item"></el-option>
				</el-select>
				<div id="saishibaomingChart2" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts8 animate__animated" v-if="isAuth('zhuangbeidingdan','首页统计',2)">
				<div id="zhuangbeidingdanChart1" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts9 animate__animated" v-if="isAuth('zhuangbeidingdan','首页统计',2)">
				<div id="zhuangbeidingdanChart2" style="width: 100%;height: 100%"></div>
			</div>
			<div class="echarts10 animate__animated" v-if="isAuth('zujiequxiao','首页统计',2)">
				<el-select
					v-if="changeStatQuery(['users'])"
					v-model="zujiequxiaochartQuery1.zhuangbeimingcheng" placeholder="装备名称" @change="zujiequxiaoChat1" clearable>
					<el-option v-for="item in zujiequxiaoChartOptions1" :label="item" :value="item"></el-option>
				</el-select>
				<div id="zujiequxiaoChart1" style="width: 100%;height: 100%"></div>
			</div>
		</div>
		<!-- echarts -->
	</div>
</template>
<script>
import 'animate.css'
//10
import router from '@/router/router-static'
import * as echarts from 'echarts'
export default {
	data() {
		return {
			yonghuCount: 0,
			yonghuchartQuery1: {},
			yonghuChartOptions1: [],
			kechengxinxiCount: 0,
			kechengyuyueCount: 0,
			kechengyuyuechartQuery1: {},
			kechengyuyueChartOptions1: [],
			kechengyuyuechartQuery2: {},
			kechengyuyueChartOptions2: [],
			kechengyuyuechartQuery3: {},
			kechengyuyueChartOptions3: [],
			saishibaomingCount: 0,
			saishibaomingchartQuery1: {},
			saishibaomingChartOptions1: [],
			saishibaomingchartQuery2: {},
			saishibaomingChartOptions2: [],
			zhuangbeidingdanCount: 0,
			zujiequxiaoCount: 0,
			zujiequxiaochartQuery1: {},
			zujiequxiaoChartOptions1: [],
			line: {"backgroundColor":"transparent","yAxis":{"axisLabel":{"borderType":"solid","rotate":0,"padding":0,"shadowOffsetX":0,"margin":15,"backgroundColor":"transparent","borderColor":"#000","shadowOffsetY":0,"color":"#333","shadowBlur":0,"show":true,"inside":false,"ellipsis":"...","overflow":"none","borderRadius":0,"borderWidth":0,"width":"","fontSize":12,"lineHeight":24,"shadowColor":"transparent","fontWeight":"normal","height":""},"axisTick":{"show":true,"length":5,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"inside":false},"splitLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#666","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"minInterval":1,"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"splitArea":{"show":false,"areaStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"rgba(25,25,25,0.3)","opacity":1,"shadowBlur":10,"shadowColor":"rgba(0,0,0,.5)"}}},"xAxis":{"axisLabel":{"borderType":"solid","rotate":30,"padding":0,"shadowOffsetX":0,"margin":10,"backgroundColor":"transparent","borderColor":"#000","shadowOffsetY":0,"color":"#333","shadowBlur":0,"show":true,"inside":false,"ellipsis":"...","overflow":"truncate","borderRadius":0,"borderWidth":0,"width":120,"interval":0,"fontSize":12,"lineHeight":24,"shadowColor":"transparent","fontWeight":"normal","height":""},"axisTick":{"show":true,"length":5,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"inside":false},"splitLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":false},"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"splitArea":{"show":false,"areaStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"rgba(25,25,25,.3)","opacity":1,"shadowBlur":10,"shadowColor":"rgba(0,0,0,.5)"}}},"color":["#6C63FF","#FF6584","#fac858","#ee6666","#73c0de","#3ba272","#1f614f","#9a60b4","#ea7ccc"],"legend":{"shadowOffsetX":0,"borderColor":"#666","shadowOffsetY":0,"shadowBlur":0,"itemHeight":4,"show":true,"icon":"roundRect","type":"scroll","top":"auto","lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"borderWidth":0,"itemWidth":4,"shadowColor":"rgba(0,0,0,.3)","height":"auto","padding":0,"itemGap":10,"backgroundColor":"transparent","orient":"vertical","bottom":"auto","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"right":"auto","borderRadius":0,"left":"right","width":"80%","textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":24,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0}},"series":{"showSymbol":true,"symbol":"emptyCircle","symbolSize":4},"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"title":{"borderType":"solid","padding":0,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"shadowBlur":0,"bottom":"auto","show":true,"right":"auto","top":"auto","borderRadius":0,"left":"left","borderWidth":0,"textStyle":{"textBorderWidth":0,"color":"#333","textShadowColor":"transparent","fontSize":14,"lineHeight":24,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":600,"textBorderColor":"#666","textShadowBlur":0},"shadowColor":"transparent"}},
			bar: {"backgroundColor":"transparent","yAxis":{"axisLabel":{"borderType":"solid","rotate":0,"padding":0,"shadowOffsetX":0,"margin":12,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"color":"#333","shadowBlur":0,"show":true,"inside":false,"ellipsis":"...","overflow":"none","borderRadius":0,"borderWidth":0,"width":"","fontSize":12,"lineHeight":24,"shadowColor":"transparent","fontWeight":"normal","height":""},"axisTick":{"show":true,"length":5,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"inside":false},"splitLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#666","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"minInterval":1,"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"splitArea":{"show":false,"areaStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"rgba(25,25,25,0.3)","opacity":1,"shadowBlur":10,"shadowColor":"rgba(0,0,0,.5)"}}},"xAxis":{"axisLabel":{"borderType":"solid","rotate":30,"padding":0,"shadowOffsetX":0,"margin":10,"backgroundColor":"transparent","borderColor":"#000","shadowOffsetY":0,"color":"#333","shadowBlur":0,"show":true,"inside":false,"ellipsis":"...","overflow":"truncate","borderRadius":0,"borderWidth":0,"width":120,"interval":0,"fontSize":12,"lineHeight":24,"shadowColor":"transparent","fontWeight":"normal","height":""},"axisTick":{"show":true,"length":5,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"inside":false},"splitLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":false},"minInterval":1,"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"cap":"butt","color":"#333","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"rgba(0,0,0,.5)"},"show":true},"splitArea":{"show":false,"areaStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"rgba(25,25,25,.3)","opacity":1,"shadowBlur":10,"shadowColor":"rgba(0,0,0,.5)"}}},"color":["#6C63FF","#FF6584","#fac858","#ee6666","#73c0de","#3ba272","#1f614f","#9a60b4","#ea7ccc"],"legend":{"shadowOffsetX":0,"borderColor":"#666","shadowOffsetY":0,"shadowBlur":0,"itemHeight":4,"show":true,"icon":"roundRect","type":"scroll","top":"auto","lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"borderWidth":0,"itemWidth":4,"shadowColor":"rgba(0,0,0,.3)","height":"auto","padding":0,"itemGap":10,"backgroundColor":"transparent","orient":"vertical","bottom":"auto","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"right":"auto","borderRadius":0,"left":"right","width":"80%","textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":12,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0}},"grid":{"x":"25%","y":"15%","y2":"15%","x2":"5%"},"series":{"barWidth":"auto","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"#666","shadowOffsetY":0,"color":"","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"#000"},"colorBy":"data","barCategoryGap":"20%"},"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"title":{"borderType":"solid","padding":0,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"shadowBlur":0,"bottom":"auto","show":true,"right":"auto","top":"auto","borderRadius":0,"left":"left","borderWidth":0,"textStyle":{"textBorderWidth":0,"color":"#333","textShadowColor":"transparent","fontSize":14,"lineHeight":24,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":600,"textBorderColor":"#666","textShadowBlur":0},"shadowColor":"transparent"},"base":{"animate":false,"interval":2000}},
			pie: {"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"backgroundColor":"transparent","color":["#6C63FF","#FF6584","#fac858","#ee6666","#73c0de","#3ba272","#1f614f","#9a60b4","#ea7ccc"],"title":{"borderType":"solid","padding":[5,0,0,0],"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#666","shadowOffsetY":0,"shadowBlur":0,"bottom":"auto","show":true,"right":"auto","top":"auto","borderRadius":0,"left":"left","borderWidth":0,"textStyle":{"textBorderWidth":0,"color":"#333","textShadowColor":"transparent","fontSize":14,"lineHeight":14,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":600,"textBorderColor":"#666","textShadowBlur":0},"shadowColor":"transparent"},"legend":{"shadowOffsetX":0,"borderColor":"#666","shadowOffsetY":0,"shadowBlur":0,"itemHeight":4,"show":true,"icon":"roundRect","type":"scroll","top":"auto","lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"borderWidth":0,"itemWidth":4,"shadowColor":"rgba(0,0,0,.3)","height":"auto","padding":[5,0,0,0],"itemGap":10,"backgroundColor":"transparent","orient":"horizontal","bottom":"auto","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"right":0,"borderRadius":0,"left":"right","width":"80%","textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":12,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0}},"series":{"itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"#666","shadowOffsetY":0,"color":"","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"#000"},"label":{"borderType":"solid","rotate":0,"padding":0,"textBorderWidth":0,"backgroundColor":"transparent","borderColor":"#666","color":"inherit","show":true,"textShadowColor":"transparent","distanceToLabelLine":5,"ellipsis":"...","overflow":"none","borderRadius":0,"borderWidth":0,"fontSize":12,"lineHeight":18,"textShadowOffsetX":0,"position":"outside","textShadowOffsetY":0,"textBorderType":"solid","textBorderColor":"#666","textShadowBlur":0},"labelLine":{"show":true,"length":10,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"#666","shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"#000"},"length2":14,"smooth":false}}},
			funnel: {"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"backgroundColor":"transparent","color":["#6C63FF","#FF6584","#fac858","#ee6666","#73c0de","#3ba272","#1f614f","#9a60b4","#ea7ccc"],"title":{"borderType":"solid","padding":2,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#ccc","shadowOffsetY":0,"shadowBlur":0,"bottom":"auto","show":true,"right":"auto","top":"auto","borderRadius":0,"left":"center","borderWidth":0,"textStyle":{"textBorderWidth":0,"color":"#666","textShadowColor":"transparent","fontSize":14,"lineHeight":12,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"#ccc","textShadowBlur":0},"shadowColor":"transparent"},"legend":{"padding":5,"itemGap":10,"shadowOffsetX":0,"backgroundColor":"transparent","borderColor":"#ccc","shadowOffsetY":0,"orient":"vertical","shadowBlur":0,"bottom":"auto","itemHeight":2,"show":true,"icon":"roundRect","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"top":"auto","borderRadius":0,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"left":"left","borderWidth":0,"width":"auto","itemWidth":2,"textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":20,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0},"shadowColor":"rgba(0,0,0,.3)","height":"auto"},"series":{"itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"#000","shadowOffsetY":0,"color":"","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"#000"},"label":{"borderType":"solid","rotate":0,"padding":0,"textBorderWidth":0,"backgroundColor":"transparent","borderColor":"#fff","color":"","show":true,"textShadowColor":"transparent","distanceToLabelLine":5,"ellipsis":"...","overflow":"none","borderRadius":0,"borderWidth":0,"fontSize":12,"lineHeight":18,"textShadowOffsetX":0,"position":"outside","textShadowOffsetY":0,"textBorderType":"solid","textBorderColor":"#fff","textShadowBlur":0},"labelLine":{"show":true,"length":10,"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"shadowBlur":0,"width":1,"type":"solid","opacity":1,"shadowColor":"#000"},"length2":14,"smooth":false}}},
			boardBase: {"funnelNum":8,"lineNum":8,"radarNum":8,"gaugeNum":8,"barNum":8,"pieNum":8},
			gauge: {"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"backgroundColor":"transparent","color":["#fc8452","#91cc75","#fac858","#ee6666","#73c0de","#3ba272","#1f614f","#9a60b4","#ea7ccc"],"title":{"top":"top","left":"left","textStyle":{"fontSize":14,"lineHeight":24,"color":"#333","fontWeight":600}},"series":{"pointer":{"offsetCenter":[0,"10%"],"icon":"path://M2.9,0.7L2.9,0.7c1.4,0,2.6,1.2,2.6,2.6v115c0,1.4-1.2,2.6-2.6,2.6l0,0c-1.4,0-2.6-1.2-2.6-2.6V3.3C0.3,1.9,1.4,0.7,2.9,0.7z","width":8,"length":"80%"},"axisLine":{"lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"opacity":0.5,"shadowBlur":1,"shadowColor":"#000"},"roundCap":true},"anchor":{"show":true,"itemStyle":{"color":"inherit"},"size":18,"showAbove":true},"emphasis":{"disabled":false},"progress":{"show":true,"roundCap":true,"overlap":true},"splitNumber":25,"detail":{"formatter":"{value}","backgroundColor":"inherit","color":"#fff","borderRadius":3,"width":20,"fontSize":12,"height":10},"title":{"fontSize":14},"animation":true}},
			radar: {"backgroundColor":"transparent","radar":{"shape":"circle","radius":"55%"},"color":["#5470c6","#91cc75","#fac858","#ee6666","#73c0de","#3ba272","#fc8452","#9a60b4","#ea7ccc"],"legend":{"shadowOffsetX":0,"borderColor":"#ccc","shadowOffsetY":0,"shadowBlur":0,"itemHeight":4,"show":true,"icon":"roundRect","type":"scroll","top":"auto","lineStyle":{"shadowOffsetX":0,"shadowOffsetY":0,"color":"inherit","shadowBlur":0,"width":"auto","type":"inherit","opacity":1,"shadowColor":"transparent"},"borderWidth":0,"itemWidth":4,"shadowColor":"rgba(0,0,0,.3)","height":"auto","padding":5,"itemGap":10,"backgroundColor":"transparent","orient":"horizontal","bottom":"auto","itemStyle":{"borderType":"solid","shadowOffsetX":0,"borderColor":"inherit","shadowOffsetY":0,"color":"inherit","shadowBlur":0,"borderWidth":0,"opacity":1,"shadowColor":"transparent"},"right":"auto","borderRadius":0,"left":"right","width":"auto","textStyle":{"textBorderWidth":0,"color":"inherit","textShadowColor":"transparent","ellipsis":"...","overflow":"none","fontSize":12,"lineHeight":24,"textShadowOffsetX":0,"textShadowOffsetY":0,"textBorderType":"solid","fontWeight":500,"textBorderColor":"transparent","textShadowBlur":0}},"series":{},"tooltip":{"backgroundColor":"#123","textStyle":{"color":"#fff"}},"title":{"top":"bottom","left":"left"}},
			indexBgUrl: '',
			indexLogoUrl: '',
		};
	},
	mounted(){
		this.init();
		this.getyonghuCount();
		if(this.isAuth('yonghu','首页统计',2)){
			this.getyonghuhuiyuandengjiOptions1()
			this.yonghuChat1();
		}
		this.getkechengxinxiCount();
		if(this.isAuth('kechengxinxi','首页统计',2)){
			this.kechengxinxiChat1();
		}
		this.getkechengyuyueCount();
		if(this.isAuth('kechengyuyue','首页统计',2)){
			this.getkechengyuyuejiaolianxingmingOptions1()
			this.kechengyuyueChat1();
		}
		if(this.isAuth('kechengyuyue','首页统计',2)){
			this.getkechengyuyuejiaolianxingmingOptions2()
			this.kechengyuyueChat2();
		}
		if(this.isAuth('kechengyuyue','首页统计',2)){
			this.getkechengyuyuejiaolianxingmingOptions3()
			this.kechengyuyueChat3();
		}
		this.getsaishibaomingCount();
		if(this.isAuth('saishibaoming','首页统计',2)){
			this.getsaishibaomingsaishimingchengOptions1()
			this.saishibaomingChat1();
		}
		if(this.isAuth('saishibaoming','首页统计',2)){
			this.getsaishibaomingsaishimingchengOptions2()
			this.saishibaomingChat2();
		}
		this.getzhuangbeidingdanCount();
		if(this.isAuth('zhuangbeidingdan','首页统计',2)){
			this.zhuangbeidingdanChat1();
		}
		if(this.isAuth('zhuangbeidingdan','首页统计',2)){
			this.zhuangbeidingdanChat2();
		}
		this.getzujiequxiaoCount();
		if(this.isAuth('zujiequxiao','首页统计',2)){
			this.getzujiequxiaozhuangbeimingchengOptions1()
			this.zujiequxiaoChat1();
		}
		window.addEventListener('scroll', this.handleScroll)
		setTimeout(()=>{
			this.handleScroll()
		},100)
	},
	created() {
		this.$http.get('config/info?name=bIndexBackgroundImg',).then(rs=>{this.indexBgUrl = rs.data.data?rs.data.data.value:''})
		this.$http.get('config/info?name=bHomeLogo',).then(rs=>{this.indexLogoUrl = rs.data.data?rs.data.data.value:''})
	},
	computed: {
		sessionForm() {
			return JSON.parse(this.$storage.getObj('userForm'))
		},
		avatar(){
			return this.$storage.get('headportrait')?this.$storage.get('headportrait'):''
		},
	},
	methods:{
		handleScroll() {
			let arr = [
				{id:'home-title',css:'animate__'},
				{id:'statis1',css:'animate__'},
				{id:'statis2',css:'animate__'},
				{id:'statis3',css:'animate__'},
				{id:'statis4',css:'animate__'},
				{id:'statis5',css:'animate__'},
				{id:'statis6',css:'animate__'},
				{id:'yonghuChart1',css:'animate__'},
				{id:'kechengxinxiChart1',css:'animate__'},
				{id:'kechengyuyueChart1',css:'animate__'},
				{id:'kechengyuyueChart2',css:'animate__'},
				{id:'kechengyuyueChart3',css:'animate__'},
				{id:'saishibaomingChart1',css:'animate__'},
				{id:'saishibaomingChart2',css:'animate__'},
				{id:'zhuangbeidingdanChart1',css:'animate__'},
				{id:'zhuangbeidingdanChart2',css:'animate__'},
				{id:'zujiequxiaoChart1',css:'animate__'},
			]
			
			for (let i in arr) {
				let doc = document.getElementById(arr[i].id)
				if (doc) {
					let top = doc.offsetTop
					let win_top = window.innerHeight + window.pageYOffset
					// console.log(top,win_top)
					if (win_top > top && doc.classList.value.indexOf(arr[i].css) < 0) {
						// console.log(doc)
						doc.classList.add(arr[i].css)
					}
				}
			}
		},
		// 统计图动画
		myChartInterval(type, xAxisData, seriesData, myChart) {
			this.$nextTick(() => {
				setInterval(() => {
					let xAxis = xAxisData.shift()
					xAxisData.push(xAxis)
					let series = seriesData.shift()
					seriesData.push(series)
				
					if (type == 1) {
						myChart.setOption({
							xAxis: [{
								data: xAxisData
							}],
							series: [{
								data: seriesData
							}]
						});
					}
					if (type == 2) {
						myChart.setOption({
							yAxis: [{
								data: xAxisData
							}],
							series: [{
								data: seriesData
							}]
						});
					}
				}, $template2.back.board.bar.base.interval);
			})
		},
		changeStatQuery(arr) {
			if(arr.length==1) {
				if(arr[0] == 'users'&&this.$storage.get("sessionTable")=='users') {
					return true
				}
			}
			let role = this.$storage.get('role')
			for(let x in arr) {
				if(arr[x] == role) {
					return true
				}
			}
			return false
		},
		init(){
			if(this.$storage.get('Token')){
				this.$http({
					url: `${this.$storage.get('sessionTable')}/session`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code != 0) {
						router.push({ name: 'login' })
					}
				});
			}else{
				router.push({ name: 'login' })
			}
		},
		getyonghuCount() {
			this.$http({
				url: `yonghu/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.yonghuCount = data.data
				}
			})
		},
		getyonghuhuiyuandengjiOptions1() {
			this.$http.get('option/yonghu/huiyuandengji',
			).then(rs=>{
				this.yonghuChartOptions1 = rs.data.data
			})
		},
		yonghuChat1(e=null) {
			if(this.changeStatQuery(['users'])) {
				document.getElementById('yonghuChart1').setAttribute('style','width: 100%;height: calc(100% - 50px)')
			}
			this.$nextTick(()=>{
				var yonghuChart1 = echarts.init(document.getElementById("yonghuChart1"),'macarons');
				let params = {
				}
				if(this.yonghuchartQuery1.huiyuandengji) {
					params.conditionColumn = 'huiyuandengji'
					params.conditionValue = this.yonghuchartQuery1.huiyuandengji
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'sfsh'
					params.conditionValue += ';' + '是'
				}else {
					params.conditionColumn = 'sfsh'
					params.conditionValue = '是'
				}
				this.$http({
					url: "yonghu/group/huiyuandengji",
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.pieNum){
								break;
							}
							xAxis.push(res[i].huiyuandengji);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].huiyuandengji
							})
						}
						var option = {};
						let titleObj = this.pie.title
						titleObj.text = '会员占比'
						
						const legendObj = this.pie.legend
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c} ({d}%)'}
						tooltipObj = Object.assign(tooltipObj , this.pie.tooltip?this.pie.tooltip:{})
						
						let seriesObj = {
							type: 'pie',
							radius: '55%',
							center: ['50%', '60%'],
							data: pArray,
							emphasis: {
								itemStyle: {
									shadowBlur: 10,
									shadowOffsetX: 0,
									shadowColor: 'rgba(0, 0, 0, 0.5)'
								}
							}
						}
						seriesObj = Object.assign(seriesObj , this.pie.series)
						const gridObj = this.pie.grid
						option = {
							backgroundColor: this.pie.backgroundColor,
							color: this.pie.color,
							title: titleObj,
							legend: legendObj,
							grid: gridObj,
							tooltip: tooltipObj,
							series: [seriesObj]
						};
						// 使用刚指定的配置项和数据显示图表。
						yonghuChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							yonghuChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},


		getkechengxinxiCount() {
			this.$http({
				url: `kechengxinxi/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.kechengxinxiCount = data.data
				}
			})
		},
		kechengxinxiChat1(e=null) {
			this.$nextTick(()=>{
				var kechengxinxiChart1 = echarts.init(document.getElementById("kechengxinxiChart1"),'macarons');
				let params = {
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'sfsh'
					params.conditionValue += ';' + '是'
				}else {
					params.conditionColumn = 'sfsh'
					params.conditionValue = '是'
				}
				this.$http({
					url: `kechengxinxi/value/jiaolianxingming/totalscore`,
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.lineNum){
								break;
							}
							xAxis.push(res[i].jiaolianxingming);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].jiaolianxingming
							})
						}
						var option = {};
						let titleObj = this.line.title
						titleObj.text = '教练评分'
						
						const legendObj = this.line.legend
						let tooltipObj = { trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.line.tooltip?this.line.tooltip:{})
						let xAxisObj = this.line.xAxis
						xAxisObj.type = 'category'
						xAxisObj.data = xAxis
						
						let yAxisObj = this.line.yAxis
						yAxisObj.type = 'value'
						const gridObj = this.line.grid
						
						let seriesObj = {
							data: yAxis,
							type: 'line',
						}
						seriesObj = Object.assign(seriesObj , this.line.series)
						option = {
							backgroundColor: this.line.backgroundColor,
							color: this.line.color,
							title: titleObj,
							legend: legendObj,
							grid: gridObj,
							tooltip: tooltipObj,
							xAxis: xAxisObj,
							yAxis: yAxisObj,
							series: [seriesObj]
						};
						// 使用刚指定的配置项和数据显示图表。
						kechengxinxiChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							kechengxinxiChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},


		getkechengyuyueCount() {
			this.$http({
				url: `kechengyuyue/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.kechengyuyueCount = data.data
				}
			})
		},
		getkechengyuyuejiaolianxingmingOptions1() {
			this.$http.get('option/kechengyuyue/jiaolianxingming',
			).then(rs=>{
				this.kechengyuyueChartOptions1 = rs.data.data
			})
		},
		kechengyuyueChat1(e=null) {
			if(this.changeStatQuery(['users'])) {
				document.getElementById('kechengyuyueChart1').setAttribute('style','width: 100%;height: calc(100% - 50px)')
			}
			this.$nextTick(()=>{
				var kechengyuyueChart1 = echarts.init(document.getElementById("kechengyuyueChart1"),'macarons');
				let params = {
				}
				if(this.kechengyuyuechartQuery1.jiaolianxingming) {
					params.conditionColumn = 'jiaolianxingming'
					params.conditionValue = this.kechengyuyuechartQuery1.jiaolianxingming
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'sfsh'
					params.conditionValue += ';' + '是'
				}else {
					params.conditionColumn = 'sfsh'
					params.conditionValue = '是'
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'ispay'
					params.conditionValue += ';' + '已支付'
				}else {
					params.conditionColumn = 'ispay'
					params.conditionValue = '已支付'
				}
				this.$http({
					url: "kechengyuyue/group/timeperiod",
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.barNum){
								break;
							}
							xAxis.push(res[i].timeperiod);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].timeperiod
							})
						}
						var option = {};
						let titleObj = this.bar.title
						titleObj.text = '教练空闲时段'
						
						const legendObj = this.bar.legend
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.bar.tooltip?this.bar.tooltip:{})
				
						let xAxisObj = this.bar.xAxis
						xAxisObj.type = 'category'
						xAxisObj.data = xAxis
						
						let yAxisObj = this.bar.yAxis
						yAxisObj.type = 'value'
						let seriesObj = {
							data: yAxis,
							type: 'bar',
						}
						seriesObj = Object.assign(seriesObj , this.bar.series)
						const gridObj = this.bar.grid
						
						option = {
							backgroundColor: this.bar.backgroundColor,
							color: this.bar.color,
							title: titleObj,
							legend: legendObj,
							grid: gridObj,
							tooltip: tooltipObj,
							xAxis: xAxisObj,
							yAxis: yAxisObj,
							series: [seriesObj]
						};
						// 使用刚指定的配置项和数据显示图表。
						kechengyuyueChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							kechengyuyueChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},

		getkechengyuyuejiaolianxingmingOptions2() {
			this.$http.get('option/kechengyuyue/jiaolianxingming',
			).then(rs=>{
				this.kechengyuyueChartOptions2 = rs.data.data
			})
		},
		kechengyuyueChat2(e=null) {
			if(this.changeStatQuery(['users'])) {
				document.getElementById('kechengyuyueChart2').setAttribute('style','width: 100%;height: calc(100% - 50px)')
			}
			this.$nextTick(()=>{

				var kechengyuyueChart2 = echarts.init(document.getElementById("kechengyuyueChart2"),'macarons');
				let params = {
				}
				if(this.kechengyuyuechartQuery2.jiaolianxingming) {
					params.conditionColumn = 'jiaolianxingming'
					params.conditionValue = this.kechengyuyuechartQuery2.jiaolianxingming
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'sfsh'
					params.conditionValue += ';' + '是'
				}else {
					params.conditionColumn = 'sfsh'
					params.conditionValue = '是'
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'ispay'
					params.conditionValue += ';' + '已支付'
				}else {
					params.conditionColumn = 'ispay'
					params.conditionValue = '已支付'
				}
				this.$http({
					url: `kechengyuyue/value/kechengmingcheng/zongfeiyong`,
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.lineNum){
								break;
							}
							xAxis.push(res[i].kechengmingcheng);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].kechengmingcheng
							})
						}
						var option = {};
						let titleObj = this.line.title
						titleObj.text = '教练课程收益'
						
						const legendObj = this.line.legend
						let tooltipObj = { trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.line.tooltip?this.line.tooltip:{})
						
						let xAxisObj = this.line.xAxis
						xAxisObj.type = 'category'
						xAxisObj.data = xAxis
						
						let yAxisObj = this.line.yAxis
						yAxisObj.type = 'value'
						
						let seriesObj = {
							data: yAxis,
							type: 'line',
							smooth: true
						}
						seriesObj = Object.assign(seriesObj , this.line.series)
						const gridObj = this.line.grid
						
						option = {
							backgroundColor: this.line.backgroundColor,
							color: this.line.color,
							title: titleObj,
							legend: legendObj,
							tooltip: tooltipObj,
							xAxis: xAxisObj,
							yAxis: yAxisObj,
							series: [seriesObj],
							grid: gridObj,
						};
						// 使用刚指定的配置项和数据显示图表。
						kechengyuyueChart2.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							kechengyuyueChart2.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},

		getkechengyuyuejiaolianxingmingOptions3() {
			this.$http.get('option/kechengyuyue/jiaolianxingming',
			).then(rs=>{
				this.kechengyuyueChartOptions3 = rs.data.data
			})
		},
		kechengyuyueChat3(e=null) {
			if(this.changeStatQuery(['users'])) {
				document.getElementById('kechengyuyueChart3').setAttribute('style','width: 100%;height: calc(100% - 50px)')
			}
			this.$nextTick(()=>{

				var kechengyuyueChart3 = echarts.init(document.getElementById("kechengyuyueChart3"),'macarons');
				let params = {
				}
				if(this.kechengyuyuechartQuery3.jiaolianxingming) {
					params.conditionColumn = 'jiaolianxingming'
					params.conditionValue = this.kechengyuyuechartQuery3.jiaolianxingming
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'sfsh'
					params.conditionValue += ';' + '是'
				}else {
					params.conditionColumn = 'sfsh'
					params.conditionValue = '是'
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'ispay'
					params.conditionValue += ';' + '已支付'
				}else {
					params.conditionColumn = 'ispay'
					params.conditionValue = '已支付'
				}
				this.$http({
					url: "kechengyuyue/group/jiaolianxingming",
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.barNum){
								break;
							}
							xAxis.push(res[i].jiaolianxingming);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].jiaolianxingming
							})
						}
						var option = {};
						let titleObj = this.bar.title
						titleObj.text = '教练订单量'
						
						const legendObj = this.bar.legend
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.bar.tooltip?this.bar.tooltip:{})
				
						let xAxisObj = this.bar.xAxis
						xAxisObj.type = 'value'
						
						let yAxisObj = this.bar.yAxis
						yAxisObj.type = 'category'
						yAxisObj.data = xAxis
				
						let seriesObj = {
							data: yAxis,
							type: 'bar',
						}
						seriesObj = Object.assign(seriesObj , this.bar.series)
						const gridObj = this.bar.grid
						option = {
							backgroundColor: this.bar.backgroundColor,
							color: this.bar.color,
							title: titleObj,
							legend: legendObj,
							tooltip: tooltipObj,
							xAxis: xAxisObj,
							yAxis: yAxisObj,
							series: [seriesObj],
							grid: gridObj
						};
						// 使用刚指定的配置项和数据显示图表。
						kechengyuyueChart3.setOption(option);
						//根据窗口的大小变动图表
						window.onresize = function() {
							kechengyuyueChart3.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},
		getsaishibaomingCount() {
			this.$http({
				url: `saishibaoming/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.saishibaomingCount = data.data
				}
			})
		},
		getsaishibaomingsaishimingchengOptions1() {
			this.$http.get('option/saishibaoming/saishimingcheng',
			).then(rs=>{
				this.saishibaomingChartOptions1 = rs.data.data
			})
		},
		saishibaomingChat1(e=null) {
			if(this.changeStatQuery(['users'])) {
				document.getElementById('saishibaomingChart1').setAttribute('style','width: 100%;height: calc(100% - 50px)')
			}
			this.$nextTick(()=>{
				var saishibaomingChart1 = echarts.init(document.getElementById("saishibaomingChart1"),'macarons');
				let params = {
				}
				if(this.saishibaomingchartQuery1.saishimingcheng) {
					params.conditionColumn = 'saishimingcheng'
					params.conditionValue = this.saishibaomingchartQuery1.saishimingcheng
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'sfsh'
					params.conditionValue += ';' + '是'
				}else {
					params.conditionColumn = 'sfsh'
					params.conditionValue = '是'
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'ispay'
					params.conditionValue += ';' + '已支付'
				}else {
					params.conditionColumn = 'ispay'
					params.conditionValue = '已支付'
				}
				this.$http({
					url: `saishibaoming/value/saishimingcheng/baomingrenshu`,
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.funnelNum){
								break;
							}
							xAxis.push(res[i].saishimingcheng);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].saishimingcheng
							})
						}
						var option = {};
						let titleObj = this.funnel.title
						titleObj.text = '赛事报名人数'
						
						let legendObj = {
							data: xAxis,
						}
						legendObj = Object.assign(legendObj , this.funnel.legend)
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.funnel.tooltip?this.funnel.tooltip:{})
						let seriesObj = {
							name: '赛事报名人数',
							data: pArray,
							type: 'funnel',
							left: '10%',
							top: 60,
							bottom: 60,
							width: '80%',
							minSize: '0%',
							maxSize: '100%',
						}
						seriesObj = Object.assign(seriesObj , this.funnel.series)
						const gridObj = this.funnel.grid
						option = {
							backgroundColor: this.funnel.backgroundColor,
							color: this.funnel.color,
							title: titleObj,
							legend: legendObj,
							tooltip: tooltipObj,
							series: seriesObj,
							grid: gridObj
						}
						// 使用刚指定的配置项和数据显示图表。
						saishibaomingChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							saishibaomingChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},

		getsaishibaomingsaishimingchengOptions2() {
			this.$http.get('option/saishibaoming/saishimingcheng',
			).then(rs=>{
				this.saishibaomingChartOptions2 = rs.data.data
			})
		},
		saishibaomingChat2(e=null) {
			if(this.changeStatQuery(['users'])) {
				document.getElementById('saishibaomingChart2').setAttribute('style','width: 100%;height: calc(100% - 50px)')
			}
			this.$nextTick(()=>{

				var saishibaomingChart2 = echarts.init(document.getElementById("saishibaomingChart2"),'macarons');
				let params = {
				}
				if(this.saishibaomingchartQuery2.saishimingcheng) {
					params.conditionColumn = 'saishimingcheng'
					params.conditionValue = this.saishibaomingchartQuery2.saishimingcheng
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'sfsh'
					params.conditionValue += ';' + '是'
				}else {
					params.conditionColumn = 'sfsh'
					params.conditionValue = '是'
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'ispay'
					params.conditionValue += ';' + '已支付'
				}else {
					params.conditionColumn = 'ispay'
					params.conditionValue = '已支付'
				}
				this.$http({
					url: `saishibaoming/value/saishimingcheng/zongfeiyong`,
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.lineNum){
								break;
							}
							xAxis.push(res[i].saishimingcheng);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].saishimingcheng
							})
						}
						var option = {};
						let titleObj = this.line.title
						titleObj.text = '赛事收益'
						
						const legendObj = this.line.legend
						let tooltipObj = { trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.line.tooltip?this.line.tooltip:{})
						
						let xAxisObj = this.line.xAxis
						xAxisObj.type = 'category'
						xAxisObj.data = xAxis
						
						let yAxisObj = this.line.yAxis
						yAxisObj.type = 'value'
						
						let seriesObj = {
							data: yAxis,
							type: 'line',
							smooth: true
						}
						seriesObj = Object.assign(seriesObj , this.line.series)
						const gridObj = this.line.grid
						
						option = {
							backgroundColor: this.line.backgroundColor,
							color: this.line.color,
							title: titleObj,
							legend: legendObj,
							tooltip: tooltipObj,
							xAxis: xAxisObj,
							yAxis: yAxisObj,
							series: [seriesObj],
							grid: gridObj,
						};
						// 使用刚指定的配置项和数据显示图表。
						saishibaomingChart2.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							saishibaomingChart2.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},

		getzhuangbeidingdanCount() {
			this.$http({
				url: `zhuangbeidingdan/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.zhuangbeidingdanCount = data.data
				}
			})
		},
		zhuangbeidingdanChat1(e=null) {
			this.$nextTick(()=>{
				var zhuangbeidingdanChart1 = echarts.init(document.getElementById("zhuangbeidingdanChart1"),'macarons');
				let params = {
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'ispay'
					params.conditionValue += ';' + '已支付'
				}else {
					params.conditionColumn = 'ispay'
					params.conditionValue = '已支付'
				}
				this.$http({
					url: `zhuangbeidingdan/value/zhuangbeimingcheng/jifenyue`,
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						if(this.boardBase&&this.boardBase.gaugeNum>6){
							this.boardBase.gaugeNum = 6
						}
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.gaugeNum){
								break;
							}
							xAxis.push(res[i].zhuangbeimingcheng);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].zhuangbeimingcheng
							})
						}
						var option = {};
						let titleObj = this.gauge.title
						titleObj.text = '装备销量'
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.gauge.tooltip?this.gauge.tooltip:{})
						
						for(let x=0;x<pArray.length;x++){
							pArray[x] = Object.assign(pArray[x], {
								title: {
									offsetCenter: [String((-200 + (x) * 80) + '%'), '80%']
								},
								detail: {
									offsetCenter: [String((-200 + (x) * 80) + '%'), '105%']
								}
							})
						}
						let seriesObj = {
							data: pArray,
							type: 'gauge',
						}
						seriesObj = Object.assign(seriesObj, this.gauge.series)
						const gridObj = this.gauge.grid
						option = {
							backgroundColor: this.gauge.backgroundColor,
							color: this.gauge.color,
							title: titleObj,
							tooltip: tooltipObj,
							series: [seriesObj],
							grid: gridObj
						}
						// 使用刚指定的配置项和数据显示图表。
						zhuangbeidingdanChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							zhuangbeidingdanChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},

		zhuangbeidingdanChat2(e=null) {
			this.$nextTick(()=>{

				var zhuangbeidingdanChart2 = echarts.init(document.getElementById("zhuangbeidingdanChart2"),'macarons');
				let params = {
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'ispay'
					params.conditionValue += ';' + '已支付'
				}else {
					params.conditionColumn = 'ispay'
					params.conditionValue = '已支付'
				}
				this.$http({
					url: `zhuangbeidingdan/value/zhuangbeimingcheng/zongfeiyong`,
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.lineNum){
								break;
							}
							xAxis.push(res[i].zhuangbeimingcheng);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].zhuangbeimingcheng
							})
						}
						var option = {};
						let titleObj = this.line.title
						titleObj.text = '装备销额'
						
						const legendObj = this.line.legend
						let tooltipObj = { trigger: 'item',formatter: '{b} : {c}'}
						tooltipObj = Object.assign(tooltipObj , this.line.tooltip?this.line.tooltip:{})
						
						let xAxisObj = this.line.xAxis
						xAxisObj.type = 'category'
						xAxisObj.data = xAxis
						
						let yAxisObj = this.line.yAxis
						yAxisObj.type = 'value'
						
						let seriesObj = {
							data: yAxis,
							type: 'line',
						}
						seriesObj = Object.assign(seriesObj , this.line.series)
						const gridObj = this.line.grid
						
						option = {
							backgroundColor: this.line.backgroundColor,
							color: this.line.color,
							title: titleObj,
							legend: legendObj,
							tooltip: tooltipObj,
							xAxis: xAxisObj,
							yAxis: yAxisObj,
							series: [seriesObj],
							grid: gridObj,
						};
						// 使用刚指定的配置项和数据显示图表。
						zhuangbeidingdanChart2.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							zhuangbeidingdanChart2.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},

		getzujiequxiaoCount() {
			this.$http({
				url: `zujiequxiao/count`,
				method: "get"
			}).then(({
				data
			}) => {
				if (data && data.code == 0) {
					this.zujiequxiaoCount = data.data
				}
			})
		},
		getzujiequxiaozhuangbeimingchengOptions1() {
			this.$http.get('option/zujiequxiao/zhuangbeimingcheng',
			).then(rs=>{
				this.zujiequxiaoChartOptions1 = rs.data.data
			})
		},
		zujiequxiaoChat1(e=null) {
			if(this.changeStatQuery(['users'])) {
				document.getElementById('zujiequxiaoChart1').setAttribute('style','width: 100%;height: calc(100% - 50px)')
			}
			this.$nextTick(()=>{
				var zujiequxiaoChart1 = echarts.init(document.getElementById("zujiequxiaoChart1"),'macarons');
				let params = {
				}
				if(this.zujiequxiaochartQuery1.zhuangbeimingcheng) {
					params.conditionColumn = 'zhuangbeimingcheng'
					params.conditionValue = this.zujiequxiaochartQuery1.zhuangbeimingcheng
				}
				if(params.conditionColumn) {
					params.conditionColumn += ';' + 'sfsh'
					params.conditionValue += ';' + '是'
				}else {
					params.conditionColumn = 'sfsh'
					params.conditionValue = '是'
				}
				this.$http({
					url: `zujiequxiao/value/zhuangbeimingcheng/kucunshuliang`,
					method: "get",
					params
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data||[];
						// 统计图设置对了吗
						let xAxis = [];
						let yAxis = [];
						let pArray = []
						for(let i=0;i<res.length;i++){
							if(this.boardBase&&i==this.boardBase.pieNum){
								break;
							}
							xAxis.push(res[i].zhuangbeimingcheng);
							yAxis.push(parseFloat((res[i].total)));
							pArray.push({
								value: parseFloat((res[i].total)),
								name: res[i].zhuangbeimingcheng
							})
						}
						var option = {};
						let titleObj = this.pie.title
						titleObj.text = '装备租借数量'
						
						const legendObj = this.pie.legend
						let tooltipObj = {trigger: 'item',formatter: '{b} : {c} ({d}%)'}
						tooltipObj = Object.assign(tooltipObj , this.pie.tooltip?this.pie.tooltip:{})
						
						let seriesObj = {
							type: 'pie',
							radius: '55%',
							center: ['50%', '60%'],
							data: pArray,
							emphasis: {
								itemStyle: {
									shadowBlur: 10,
									shadowOffsetX: 0,
									shadowColor: 'rgba(0, 0, 0, 0.5)'
								}
							}
						}
						seriesObj = Object.assign(seriesObj , this.pie.series)
						const gridObj = this.pie.grid
						option = {
							backgroundColor: this.pie.backgroundColor,
							color: this.pie.color,
							title: titleObj,
							legend: legendObj,
							grid: gridObj,
							tooltip: tooltipObj,
							series: [seriesObj]
						};
						// 使用刚指定的配置项和数据显示图表。
						zujiequxiaoChart1.setOption(option);
				
						//根据窗口的大小变动图表
						window.onresize = function() {
							zujiequxiaoChart1.resize();
						};
					}else{
						this.$message({
							message: data.msg,
							type: "warning",
							duration: 1500,
						})
					}
				});
			})
		},


	}
};
</script>
<style lang="scss" scoped>
	.home-content {
		padding: 0 0 30px;
		background: url(http://codegen.caihongy.cn/20260124/7f0839b0814a41df8b351d0a809fdc6f.png) no-repeat center top / cover;
		display: flex;
		width: 100%;
		min-height: 100vh;
		flex-wrap: wrap;
		.home-title {
			border-radius: 4px;
			padding: 10px 0 0;
			box-shadow: 0 0px 0px #ddd;
			margin: 20px 0 0;
			background: none;
			display: flex;
			width: 100%;
			justify-content: center;
			align-items: center;
			transition: 0.3s;
			.titles {
				padding: 0;
				color: #333;
				font-weight: 500;
				font-size: 30px;
				line-height: 50px;
				span {
				}
			}
		}
		.home-title:hover {
			transform: translate3d(0, 0px, 0);
		}
		.statis-box {
			margin: 20px 0;
			display: flex;
			width: 100%;
			justify-content: center;
			align-items: center;
			flex-wrap: wrap;
			.statis1 {
				border: 1px solid #eee;
				border-radius: 10px;
				box-shadow: none;
				padding: 10px;
				margin: 10px;
				flex-direction: column;
				background: #fff;
				display: flex;
				width: auto;
				align-items: center;
				transition: 0.3s;
				.left {
					background: none;
					display: flex;
					width: 50px;
					justify-content: center;
					align-items: center;
					height: 50px;
					order: 2;
					.iconfont {
						border-radius: 100%;
						padding: 0;
						color: #017cfe;
						background: none;
						width: 50px;
						font-size: 42px;
						line-height: 50px;
						text-align: center;
						height: 50px;
					}
				}
				.right {
					flex-direction: column;
					flex: 1;
					display: flex;
					width: 160px;
					justify-content: center;
					align-items: center;
					order: 2;
					.num {
						margin: 5px 0;
						color: #333;
						font-weight: 600;
						font-size: 30px;
						line-height: 24px;
						height: 24px;
						order: 2;
					}
					.name {
						margin: 5px 0;
						color: #666;
						font-size: 14px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis1:hover {
				transform: translate3d(0, -5px, 0);
				z-index: 1;
			}
			.statis2 {
				border: 1px solid #eee;
				border-radius: 10px;
				box-shadow: none;
				padding: 10px;
				margin: 10px;
				flex-direction: column;
				background: #fff;
				display: flex;
				width: auto;
				align-items: center;
				transition: 0.3s;
				.left {
					background: none;
					display: flex;
					width: 50px;
					justify-content: center;
					align-items: center;
					height: 50px;
					order: 2;
					.iconfont {
						border-radius: 100%;
						padding: 0;
						color: #01c0fe;
						background: none;
						width: 50px;
						font-size: 42px;
						line-height: 50px;
						text-align: center;
						height: 50px;
					}
				}
				.right {
					flex-direction: column;
					flex: 1;
					display: flex;
					width: 160px;
					justify-content: center;
					align-items: center;
					order: 2;
					.num {
						margin: 5px 0;
						color: #333;
						font-weight: 600;
						font-size: 30px;
						line-height: 24px;
						height: 24px;
						order: 2;
					}
					.name {
						margin: 5px 0;
						color: #666;
						font-size: 14px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis2:hover {
				transform: translate3d(0, -5px, 0);
				z-index: 1;
			}
			.statis3 {
				border: 1px solid #eee;
				border-radius: 10px;
				box-shadow: none;
				padding: 10px;
				margin: 10px;
				flex-direction: column;
				background: #fff;
				display: flex;
				width: auto;
				align-items: center;
				transition: 0.3s;
				.left {
					background: none;
					display: flex;
					width: 50px;
					justify-content: center;
					align-items: center;
					height: 50px;
					order: 2;
					.iconfont {
						border-radius: 100%;
						padding: 0;
						color: #28d7cd;
						background: none;
						width: 50px;
						font-size: 42px;
						line-height: 50px;
						text-align: center;
						height: 50px;
					}
				}
				.right {
					flex-direction: column;
					flex: 1;
					display: flex;
					width: 160px;
					justify-content: center;
					align-items: center;
					order: 2;
					.num {
						margin: 5px 0;
						color: #333;
						font-weight: 600;
						font-size: 30px;
						line-height: 24px;
						height: 24px;
						order: 2;
					}
					.name {
						margin: 5px 0;
						color: #666;
						font-size: 14px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis3:hover {
				transform: translate3d(0, -5px, 0);
				z-index: 1;
			}
			.statis4 {
				border: 1px solid #eee;
				border-radius: 10px;
				box-shadow: none;
				padding: 10px;
				margin: 10px;
				flex-direction: column;
				background: #fff;
				display: flex;
				width: auto;
				align-items: center;
				transition: 0.3s;
				.left {
					background: none;
					display: flex;
					width: 50px;
					justify-content: center;
					align-items: center;
					height: 50px;
					order: 2;
					.iconfont {
						border-radius: 100%;
						padding: 0;
						color: #38cb86;
						background: none;
						width: 50px;
						font-size: 42px;
						line-height: 50px;
						text-align: center;
						height: 50px;
					}
				}
				.right {
					flex-direction: column;
					flex: 1;
					display: flex;
					width: 160px;
					justify-content: center;
					align-items: center;
					order: 2;
					.num {
						margin: 5px 0;
						color: #333;
						font-weight: 600;
						font-size: 30px;
						line-height: 24px;
						height: 24px;
						order: 2;
					}
					.name {
						margin: 5px 0;
						color: #666;
						font-size: 14px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis4:hover {
				transform: translate3d(0, -5px, 0);
				z-index: 1;
			}
			.statis5 {
				border: 1px solid #eee;
				border-radius: 10px;
				box-shadow: none;
				padding: 10px;
				margin: 10px;
				flex-direction: column;
				background: #fff;
				display: flex;
				width: auto;
				align-items: center;
				transition: 0.3s;
				.left {
					background: none;
					display: flex;
					width: 50px;
					justify-content: center;
					align-items: center;
					height: 50px;
					order: 2;
					.iconfont {
						border-radius: 100%;
						padding: 0;
						color: #51bc38;
						background: none;
						width: 50px;
						font-size: 42px;
						line-height: 50px;
						text-align: center;
						height: 50px;
					}
				}
				.right {
					flex-direction: column;
					flex: 1;
					display: flex;
					width: 160px;
					justify-content: center;
					align-items: center;
					order: 2;
					.num {
						margin: 5px 0;
						color: #333;
						font-weight: 600;
						font-size: 30px;
						line-height: 24px;
						height: 24px;
						order: 2;
					}
					.name {
						margin: 5px 0;
						color: #666;
						font-size: 14px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis5:hover {
				transform: translate3d(0, -5px, 0);
				z-index: 1;
			}
			.statis6 {
				border: 1px solid #eee;
				border-radius: 10px;
				box-shadow: none;
				padding: 10px;
				margin: 10px;
				flex-direction: column;
				background: #fff;
				display: flex;
				width: auto;
				align-items: center;
				transition: 0.3s;
				.left {
					background: none;
					display: flex;
					width: 50px;
					justify-content: center;
					align-items: center;
					height: 50px;
					order: 2;
					.iconfont {
						border-radius: 100%;
						padding: 0;
						color: #9dbb36;
						background: none;
						width: 50px;
						font-size: 42px;
						line-height: 50px;
						text-align: center;
						height: 50px;
					}
				}
				.right {
					flex-direction: column;
					flex: 1;
					display: flex;
					width: 160px;
					justify-content: center;
					align-items: center;
					order: 2;
					.num {
						margin: 5px 0;
						color: #333;
						font-weight: 600;
						font-size: 30px;
						line-height: 24px;
						height: 24px;
						order: 2;
					}
					.name {
						margin: 5px 0;
						color: #666;
						font-size: 14px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis6:hover {
				transform: translate3d(0, -5px, 0);
				z-index: 1;
			}
			.statis7 {
				border: 1px solid #eee;
				border-radius: 10px;
				box-shadow: none;
				padding: 10px;
				margin: 10px;
				flex-direction: column;
				background: #fff;
				display: flex;
				width: auto;
				align-items: center;
				transition: 0.3s;
				.left {
					background: none;
					display: flex;
					width: 50px;
					justify-content: center;
					align-items: center;
					height: 50px;
					order: 2;
					.iconfont {
						border-radius: 100%;
						padding: 0;
						color: #bba036;
						background: none;
						width: 50px;
						font-size: 42px;
						line-height: 50px;
						text-align: center;
						height: 50px;
					}
				}
				.right {
					flex-direction: column;
					flex: 1;
					display: flex;
					width: 160px;
					justify-content: center;
					align-items: center;
					order: 2;
					.num {
						margin: 5px 0;
						color: #333;
						font-weight: 600;
						font-size: 30px;
						line-height: 24px;
						height: 24px;
						order: 2;
					}
					.name {
						margin: 5px 0;
						color: #666;
						font-size: 14px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis7:hover {
				transform: translate3d(0, -5px, 0);
				z-index: 1;
			}
			.statis8 {
				border: 1px solid #eee;
				border-radius: 10px;
				box-shadow: none;
				padding: 10px;
				margin: 10px;
				flex-direction: column;
				background: #fff;
				display: flex;
				width: auto;
				align-items: center;
				transition: 0.3s;
				.left {
					background: none;
					display: flex;
					width: 50px;
					justify-content: center;
					align-items: center;
					height: 50px;
					order: 2;
					.iconfont {
						border-radius: 100%;
						padding: 0;
						color: #82a036;
						background: none;
						width: 50px;
						font-size: 42px;
						line-height: 50px;
						text-align: center;
						height: 50px;
					}
				}
				.right {
					flex-direction: column;
					flex: 1;
					display: flex;
					width: 160px;
					justify-content: center;
					align-items: center;
					order: 2;
					.num {
						margin: 5px 0;
						color: #333;
						font-weight: 600;
						font-size: 30px;
						line-height: 24px;
						height: 24px;
						order: 2;
					}
					.name {
						margin: 5px 0;
						color: #666;
						font-size: 14px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis8:hover {
				transform: translate3d(0, -5px, 0);
				z-index: 1;
			}
			.statis9 {
				border: 1px solid #eee;
				border-radius: 10px;
				box-shadow: none;
				padding: 10px;
				margin: 10px;
				flex-direction: column;
				background: #fff;
				display: flex;
				width: auto;
				align-items: center;
				transition: 0.3s;
				.left {
					background: none;
					display: flex;
					width: 50px;
					justify-content: center;
					align-items: center;
					height: 50px;
					order: 2;
					.iconfont {
						border-radius: 100%;
						padding: 0;
						color: #017cfe;
						background: none;
						width: 50px;
						font-size: 42px;
						line-height: 50px;
						text-align: center;
						height: 50px;
					}
				}
				.right {
					flex-direction: column;
					flex: 1;
					display: flex;
					width: 160px;
					justify-content: center;
					align-items: center;
					order: 2;
					.num {
						margin: 5px 0;
						color: #333;
						font-weight: 600;
						font-size: 30px;
						line-height: 24px;
						height: 24px;
						order: 2;
					}
					.name {
						margin: 5px 0;
						color: #666;
						font-size: 14px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis9:hover {
				transform: translate3d(0, -5px, 0);
				z-index: 1;
			}
			.statis10 {
				border: 1px solid #eee;
				border-radius: 10px;
				box-shadow: none;
				padding: 10px;
				margin: 10px;
				flex-direction: column;
				background: #fff;
				display: flex;
				width: auto;
				align-items: center;
				transition: 0.3s;
				.left {
					background: none;
					display: flex;
					width: 50px;
					justify-content: center;
					align-items: center;
					height: 50px;
					order: 2;
					.iconfont {
						border-radius: 100%;
						padding: 0;
						color: #01c0fe;
						background: none;
						width: 50px;
						font-size: 42px;
						line-height: 50px;
						text-align: center;
						height: 50px;
					}
				}
				.right {
					flex-direction: column;
					flex: 1;
					display: flex;
					width: 160px;
					justify-content: center;
					align-items: center;
					order: 2;
					.num {
						margin: 5px 0;
						color: #333;
						font-weight: 600;
						font-size: 30px;
						line-height: 24px;
						height: 24px;
						order: 2;
					}
					.name {
						margin: 5px 0;
						color: #666;
						font-size: 14px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis10:hover {
				transform: translate3d(0, -5px, 0);
				z-index: 1;
			}
		}
		// echarts10
		.type10 {
			padding: 0;
			align-content: flex-start;
			background: none;
			display: flex;
			width: 100%;
			justify-content: space-between;
			flex-wrap: wrap;
			height: auto;
			.echarts1 {
				border: 1px solid #eeeeee;
				border-radius: 10px;
				padding: 20px;
				box-shadow: none;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts1:hover {
				box-shadow: 0 0px 0px #ddd;
				transform: translate3d(0, 0px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts2 {
				border: 1px solid #eeeeee;
				border-radius: 10px;
				padding: 20px;
				box-shadow: none;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts2:hover {
				box-shadow: 0 0px 0px #ddd;
				transform: translate3d(0, 0px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts3 {
				border: 1px solid #eeeeee;
				border-radius: 10px;
				padding: 20px;
				box-shadow: none;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts3:hover {
				box-shadow: 0 0px 0px #ddd;
				transform: translate3d(0, 0px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts4 {
				border: 1px solid #eeeeee;
				border-radius: 10px;
				padding: 20px;
				box-shadow: none;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts4:hover {
				box-shadow: 0 0px 0px #ddd;
				transform: translate3d(0, 0px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts5 {
				border: 1px solid #eeeeee;
				border-radius: 10px;
				padding: 20px;
				box-shadow: none;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts5:hover {
				box-shadow: 0 0px 0px #ddd;
				transform: translate3d(0, 0px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts6 {
				border: 1px solid #eeeeee;
				border-radius: 10px;
				padding: 20px;
				box-shadow: none;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts6:hover {
				box-shadow: 0 0px 0px #ddd;
				transform: translate3d(0, 0px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts7 {
				border: 1px solid #eeeeee;
				border-radius: 10px;
				padding: 20px;
				box-shadow: none;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts7:hover {
				box-shadow: 0 0px 0px #ddd;
				transform: translate3d(0, 0px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts8 {
				border: 1px solid #eeeeee;
				border-radius: 10px;
				padding: 20px;
				box-shadow: none;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts8:hover {
				box-shadow: 0 0px 0px #ddd;
				transform: translate3d(0, 0px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts9 {
				border: 1px solid #eeeeee;
				border-radius: 10px;
				padding: 20px;
				box-shadow: none;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts9:hover {
				box-shadow: 0 0px 0px #ddd;
				transform: translate3d(0, 0px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
			.echarts10 {
				border: 1px solid #eeeeee;
				border-radius: 10px;
				padding: 20px;
				box-shadow: none;
				margin: 10px;
				background: rgba(255,255,255,1);
				width: calc(50% - 20px);
				transition: 0.3s;
				height: 400px;
			}
			.echarts10:hover {
				box-shadow: 0 0px 0px #ddd;
				transform: translate3d(0, 0px, 0);
				z-index: 1;
				background: rgba(255,255,255,1);
			}
		}
	}
	
	.echarts-flag-2 {
		display: flex;
		flex-wrap: wrap;
		justify-content: space-between;
		padding: 10px 20px;
		background: rebeccapurple;
	
		&>div {
			width: 32%;
			height: 300px;
			margin: 10px 0;
			background: rgba(255,255,255,.1);
			border-radius: 8px;
			padding: 10px 20px;
		}
	}
	.animate__animated {
		animation-fill-mode: none;
	}
</style>
