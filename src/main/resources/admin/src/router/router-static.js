	import Vue from 'vue';
//配置路由
	import VueRouter from 'vue-router'
	Vue.use(VueRouter);
//1.创建组件
	import Index from '@/views/index'
	import Home from '@/views/home'
	import Login from '@/views/login'
	import NotFound from '@/views/404'
	import UpdatePassword from '@/views/update-password'
	import pay from '@/views/pay'
	import register from '@/views/register'
	import center from '@/views/center'
	import yonghu from '@/views/modules/yonghu/list'
	import jiaolian from '@/views/modules/jiaolian/list'
	import kechengleixing from '@/views/modules/kechengleixing/list'
	import zhuangbeileixing from '@/views/modules/zhuangbeileixing/list'
	import changdifenlei from '@/views/modules/changdifenlei/list'
	import changdixinxi from '@/views/modules/changdixinxi/list'
	import zhuangbeixinxi from '@/views/modules/zhuangbeixinxi/list'
	import kechengxinxi from '@/views/modules/kechengxinxi/list'
	import huiyuandengjitixi from '@/views/modules/huiyuandengjitixi/list'
	import saishixinxi from '@/views/modules/saishixinxi/list'
	import changdiyuyue from '@/views/modules/changdiyuyue/list'
	import changdiquxiao from '@/views/modules/changdiquxiao/list'
	import kechengyuyue from '@/views/modules/kechengyuyue/list'
	import kechengquxiao from '@/views/modules/kechengquxiao/list'
	import changdituikuan from '@/views/modules/changdituikuan/list'
	import kechengtuikuan from '@/views/modules/kechengtuikuan/list'
	import saishibaoming from '@/views/modules/saishibaoming/list'
	import saishiquxiao from '@/views/modules/saishiquxiao/list'
	import zhuangbeidingdan from '@/views/modules/zhuangbeidingdan/list'
	import zujiedingdan from '@/views/modules/zujiedingdan/list'
	import zhuangbeiquxiao from '@/views/modules/zhuangbeiquxiao/list'
	import zhuangbeituikuan from '@/views/modules/zhuangbeituikuan/list'
	import zujiequxiao from '@/views/modules/zujiequxiao/list'
	import zujietuikuan from '@/views/modules/zujietuikuan/list'
	import cansaimingdan from '@/views/modules/cansaimingdan/list'
	import saishihuojiang from '@/views/modules/saishihuojiang/list'
	import paibanxinxi from '@/views/modules/paibanxinxi/list'
	import diaobanshenqing from '@/views/modules/diaobanshenqing/list'
	import shenqinghuiyuanshengji from '@/views/modules/shenqinghuiyuanshengji/list'
	import zujieguihai from '@/views/modules/zujieguihai/list'
	import users from '@/views/modules/users/list'
	import discusschangdixinxi from '@/views/modules/discusschangdixinxi/list'
	import discusszhuangbeixinxi from '@/views/modules/discusszhuangbeixinxi/list'
	import discusskechengxinxi from '@/views/modules/discusskechengxinxi/list'
	import discusssaishixinxi from '@/views/modules/discusssaishixinxi/list'
import config from '@/views/modules/config/list'

//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/jiaolian',
		name: '教练',
		component: jiaolian
	}
	,{
		path: '/kechengleixing',
		name: '课程类型',
		component: kechengleixing
	}
	,{
		path: '/zhuangbeileixing',
		name: '装备类型',
		component: zhuangbeileixing
	}
	,{
		path: '/changdifenlei',
		name: '场地分类',
		component: changdifenlei
	}
	,{
		path: '/changdixinxi',
		name: '场地信息',
		component: changdixinxi
	}
	,{
		path: '/zhuangbeixinxi',
		name: '装备信息',
		component: zhuangbeixinxi
	}
	,{
		path: '/kechengxinxi',
		name: '课程信息',
		component: kechengxinxi
	}
	,{
		path: '/huiyuandengjitixi',
		name: '会员等级体系',
		component: huiyuandengjitixi
	}
	,{
		path: '/saishixinxi',
		name: '赛事信息',
		component: saishixinxi
	}
	,{
		path: '/changdiyuyue',
		name: '场地预约',
		component: changdiyuyue
	}
	,{
		path: '/changdiquxiao',
		name: '场地取消',
		component: changdiquxiao
	}
	,{
		path: '/kechengyuyue',
		name: '课程预约',
		component: kechengyuyue
	}
	,{
		path: '/kechengquxiao',
		name: '课程取消',
		component: kechengquxiao
	}
	,{
		path: '/changdituikuan',
		name: '场地退款',
		component: changdituikuan
	}
	,{
		path: '/kechengtuikuan',
		name: '课程退款',
		component: kechengtuikuan
	}
	,{
		path: '/saishibaoming',
		name: '赛事报名',
		component: saishibaoming
	}
	,{
		path: '/saishiquxiao',
		name: '赛事取消',
		component: saishiquxiao
	}
	,{
		path: '/zhuangbeidingdan',
		name: '装备订单',
		component: zhuangbeidingdan
	}
	,{
		path: '/zujiedingdan',
		name: '租借订单',
		component: zujiedingdan
	}
	,{
		path: '/zhuangbeiquxiao',
		name: '装备取消',
		component: zhuangbeiquxiao
	}
	,{
		path: '/zhuangbeituikuan',
		name: '装备退款',
		component: zhuangbeituikuan
	}
	,{
		path: '/zujiequxiao',
		name: '租借取消',
		component: zujiequxiao
	}
	,{
		path: '/zujietuikuan',
		name: '租借退款',
		component: zujietuikuan
	}
	,{
		path: '/cansaimingdan',
		name: '参赛名单',
		component: cansaimingdan
	}
	,{
		path: '/saishihuojiang',
		name: '赛事获奖',
		component: saishihuojiang
	}
	,{
		path: '/paibanxinxi',
		name: '排班信息',
		component: paibanxinxi
	}
	,{
		path: '/diaobanshenqing',
		name: '调班申请',
		component: diaobanshenqing
	}
	,{
		path: '/shenqinghuiyuanshengji',
		name: '申请会员升级',
		component: shenqinghuiyuanshengji
	}
	,{
		path: '/zujieguihai',
		name: '租借归还',
		component: zujieguihai
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
	}
	,{
		path: '/discusschangdixinxi',
		name: '场地信息评论',
		component: discusschangdixinxi
	}
	,{
		path: '/discusszhuangbeixinxi',
		name: '装备信息评论',
		component: discusszhuangbeixinxi
	}
	,{
		path: '/discusskechengxinxi',
		name: '课程信息评论',
		component: discusskechengxinxi
	}
	,{
		path: '/discusssaishixinxi',
		name: '赛事信息评论',
		component: discusssaishixinxi
	}
	,{
		path: '/config/:type',
		name: '配置管理',
		component: config
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
