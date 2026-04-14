import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import payList from '../pages/pay'

import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import jiaolianList from '../pages/jiaolian/list'
import jiaolianDetail from '../pages/jiaolian/detail'
import jiaolianAdd from '../pages/jiaolian/add'
import kechengleixingList from '../pages/kechengleixing/list'
import kechengleixingDetail from '../pages/kechengleixing/detail'
import kechengleixingAdd from '../pages/kechengleixing/add'
import zhuangbeileixingList from '../pages/zhuangbeileixing/list'
import zhuangbeileixingDetail from '../pages/zhuangbeileixing/detail'
import zhuangbeileixingAdd from '../pages/zhuangbeileixing/add'
import changdifenleiList from '../pages/changdifenlei/list'
import changdifenleiDetail from '../pages/changdifenlei/detail'
import changdifenleiAdd from '../pages/changdifenlei/add'
import changdixinxiList from '../pages/changdixinxi/list'
import changdixinxiDetail from '../pages/changdixinxi/detail'
import changdixinxiAdd from '../pages/changdixinxi/add'
import zhuangbeixinxiList from '../pages/zhuangbeixinxi/list'
import zhuangbeixinxiDetail from '../pages/zhuangbeixinxi/detail'
import zhuangbeixinxiAdd from '../pages/zhuangbeixinxi/add'
import kechengxinxiList from '../pages/kechengxinxi/list'
import kechengxinxiDetail from '../pages/kechengxinxi/detail'
import kechengxinxiAdd from '../pages/kechengxinxi/add'
import huiyuandengjitixiList from '../pages/huiyuandengjitixi/list'
import huiyuandengjitixiDetail from '../pages/huiyuandengjitixi/detail'
import huiyuandengjitixiAdd from '../pages/huiyuandengjitixi/add'
import saishixinxiList from '../pages/saishixinxi/list'
import saishixinxiDetail from '../pages/saishixinxi/detail'
import saishixinxiAdd from '../pages/saishixinxi/add'
import changdiyuyueList from '../pages/changdiyuyue/list'
import changdiyuyueDetail from '../pages/changdiyuyue/detail'
import changdiyuyueAdd from '../pages/changdiyuyue/add'
import changdiquxiaoList from '../pages/changdiquxiao/list'
import changdiquxiaoDetail from '../pages/changdiquxiao/detail'
import changdiquxiaoAdd from '../pages/changdiquxiao/add'
import kechengyuyueList from '../pages/kechengyuyue/list'
import kechengyuyueDetail from '../pages/kechengyuyue/detail'
import kechengyuyueAdd from '../pages/kechengyuyue/add'
import kechengquxiaoList from '../pages/kechengquxiao/list'
import kechengquxiaoDetail from '../pages/kechengquxiao/detail'
import kechengquxiaoAdd from '../pages/kechengquxiao/add'
import changdituikuanList from '../pages/changdituikuan/list'
import changdituikuanDetail from '../pages/changdituikuan/detail'
import changdituikuanAdd from '../pages/changdituikuan/add'
import kechengtuikuanList from '../pages/kechengtuikuan/list'
import kechengtuikuanDetail from '../pages/kechengtuikuan/detail'
import kechengtuikuanAdd from '../pages/kechengtuikuan/add'
import saishibaomingList from '../pages/saishibaoming/list'
import saishibaomingDetail from '../pages/saishibaoming/detail'
import saishibaomingAdd from '../pages/saishibaoming/add'
import saishiquxiaoList from '../pages/saishiquxiao/list'
import saishiquxiaoDetail from '../pages/saishiquxiao/detail'
import saishiquxiaoAdd from '../pages/saishiquxiao/add'
import zhuangbeidingdanList from '../pages/zhuangbeidingdan/list'
import zhuangbeidingdanDetail from '../pages/zhuangbeidingdan/detail'
import zhuangbeidingdanAdd from '../pages/zhuangbeidingdan/add'
import zujiedingdanList from '../pages/zujiedingdan/list'
import zujiedingdanDetail from '../pages/zujiedingdan/detail'
import zujiedingdanAdd from '../pages/zujiedingdan/add'
import zhuangbeiquxiaoList from '../pages/zhuangbeiquxiao/list'
import zhuangbeiquxiaoDetail from '../pages/zhuangbeiquxiao/detail'
import zhuangbeiquxiaoAdd from '../pages/zhuangbeiquxiao/add'
import zhuangbeituikuanList from '../pages/zhuangbeituikuan/list'
import zhuangbeituikuanDetail from '../pages/zhuangbeituikuan/detail'
import zhuangbeituikuanAdd from '../pages/zhuangbeituikuan/add'
import zujiequxiaoList from '../pages/zujiequxiao/list'
import zujiequxiaoDetail from '../pages/zujiequxiao/detail'
import zujiequxiaoAdd from '../pages/zujiequxiao/add'
import zujietuikuanList from '../pages/zujietuikuan/list'
import zujietuikuanDetail from '../pages/zujietuikuan/detail'
import zujietuikuanAdd from '../pages/zujietuikuan/add'
import cansaimingdanList from '../pages/cansaimingdan/list'
import cansaimingdanDetail from '../pages/cansaimingdan/detail'
import cansaimingdanAdd from '../pages/cansaimingdan/add'
import saishihuojiangList from '../pages/saishihuojiang/list'
import saishihuojiangDetail from '../pages/saishihuojiang/detail'
import saishihuojiangAdd from '../pages/saishihuojiang/add'
import paibanxinxiList from '../pages/paibanxinxi/list'
import paibanxinxiDetail from '../pages/paibanxinxi/detail'
import paibanxinxiAdd from '../pages/paibanxinxi/add'
import diaobanshenqingList from '../pages/diaobanshenqing/list'
import diaobanshenqingDetail from '../pages/diaobanshenqing/detail'
import diaobanshenqingAdd from '../pages/diaobanshenqing/add'
import shenqinghuiyuanshengjiList from '../pages/shenqinghuiyuanshengji/list'
import shenqinghuiyuanshengjiDetail from '../pages/shenqinghuiyuanshengji/detail'
import shenqinghuiyuanshengjiAdd from '../pages/shenqinghuiyuanshengji/add'
import zujieguihaiList from '../pages/zujieguihai/list'
import zujieguihaiDetail from '../pages/zujieguihai/detail'
import zujieguihaiAdd from '../pages/zujieguihai/add'
import discusschangdixinxiList from '../pages/discusschangdixinxi/list'
import discusschangdixinxiDetail from '../pages/discusschangdixinxi/detail'
import discusschangdixinxiAdd from '../pages/discusschangdixinxi/add'
import discusszhuangbeixinxiList from '../pages/discusszhuangbeixinxi/list'
import discusszhuangbeixinxiDetail from '../pages/discusszhuangbeixinxi/detail'
import discusszhuangbeixinxiAdd from '../pages/discusszhuangbeixinxi/add'
import discusskechengxinxiList from '../pages/discusskechengxinxi/list'
import discusskechengxinxiDetail from '../pages/discusskechengxinxi/detail'
import discusskechengxinxiAdd from '../pages/discusskechengxinxi/add'
import discusssaishixinxiList from '../pages/discusssaishixinxi/list'
import discusssaishixinxiDetail from '../pages/discusssaishixinxi/detail'
import discusssaishixinxiAdd from '../pages/discusssaishixinxi/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'jiaolian',
					component: jiaolianList
				},
				{
					path: 'jiaolianDetail',
					component: jiaolianDetail
				},
				{
					path: 'jiaolianAdd',
					component: jiaolianAdd
				},
				{
					path: 'kechengleixing',
					component: kechengleixingList
				},
				{
					path: 'kechengleixingDetail',
					component: kechengleixingDetail
				},
				{
					path: 'kechengleixingAdd',
					component: kechengleixingAdd
				},
				{
					path: 'zhuangbeileixing',
					component: zhuangbeileixingList
				},
				{
					path: 'zhuangbeileixingDetail',
					component: zhuangbeileixingDetail
				},
				{
					path: 'zhuangbeileixingAdd',
					component: zhuangbeileixingAdd
				},
				{
					path: 'changdifenlei',
					component: changdifenleiList
				},
				{
					path: 'changdifenleiDetail',
					component: changdifenleiDetail
				},
				{
					path: 'changdifenleiAdd',
					component: changdifenleiAdd
				},
				{
					path: 'changdixinxi',
					component: changdixinxiList
				},
				{
					path: 'changdixinxiDetail',
					component: changdixinxiDetail
				},
				{
					path: 'changdixinxiAdd',
					component: changdixinxiAdd
				},
				{
					path: 'zhuangbeixinxi',
					component: zhuangbeixinxiList
				},
				{
					path: 'zhuangbeixinxiDetail',
					component: zhuangbeixinxiDetail
				},
				{
					path: 'zhuangbeixinxiAdd',
					component: zhuangbeixinxiAdd
				},
				{
					path: 'kechengxinxi',
					component: kechengxinxiList
				},
				{
					path: 'kechengxinxiDetail',
					component: kechengxinxiDetail
				},
				{
					path: 'kechengxinxiAdd',
					component: kechengxinxiAdd
				},
				{
					path: 'huiyuandengjitixi',
					component: huiyuandengjitixiList
				},
				{
					path: 'huiyuandengjitixiDetail',
					component: huiyuandengjitixiDetail
				},
				{
					path: 'huiyuandengjitixiAdd',
					component: huiyuandengjitixiAdd
				},
				{
					path: 'saishixinxi',
					component: saishixinxiList
				},
				{
					path: 'saishixinxiDetail',
					component: saishixinxiDetail
				},
				{
					path: 'saishixinxiAdd',
					component: saishixinxiAdd
				},
				{
					path: 'changdiyuyue',
					component: changdiyuyueList
				},
				{
					path: 'changdiyuyueDetail',
					component: changdiyuyueDetail
				},
				{
					path: 'changdiyuyueAdd',
					component: changdiyuyueAdd
				},
				{
					path: 'changdiquxiao',
					component: changdiquxiaoList
				},
				{
					path: 'changdiquxiaoDetail',
					component: changdiquxiaoDetail
				},
				{
					path: 'changdiquxiaoAdd',
					component: changdiquxiaoAdd
				},
				{
					path: 'kechengyuyue',
					component: kechengyuyueList
				},
				{
					path: 'kechengyuyueDetail',
					component: kechengyuyueDetail
				},
				{
					path: 'kechengyuyueAdd',
					component: kechengyuyueAdd
				},
				{
					path: 'kechengquxiao',
					component: kechengquxiaoList
				},
				{
					path: 'kechengquxiaoDetail',
					component: kechengquxiaoDetail
				},
				{
					path: 'kechengquxiaoAdd',
					component: kechengquxiaoAdd
				},
				{
					path: 'changdituikuan',
					component: changdituikuanList
				},
				{
					path: 'changdituikuanDetail',
					component: changdituikuanDetail
				},
				{
					path: 'changdituikuanAdd',
					component: changdituikuanAdd
				},
				{
					path: 'kechengtuikuan',
					component: kechengtuikuanList
				},
				{
					path: 'kechengtuikuanDetail',
					component: kechengtuikuanDetail
				},
				{
					path: 'kechengtuikuanAdd',
					component: kechengtuikuanAdd
				},
				{
					path: 'saishibaoming',
					component: saishibaomingList
				},
				{
					path: 'saishibaomingDetail',
					component: saishibaomingDetail
				},
				{
					path: 'saishibaomingAdd',
					component: saishibaomingAdd
				},
				{
					path: 'saishiquxiao',
					component: saishiquxiaoList
				},
				{
					path: 'saishiquxiaoDetail',
					component: saishiquxiaoDetail
				},
				{
					path: 'saishiquxiaoAdd',
					component: saishiquxiaoAdd
				},
				{
					path: 'zhuangbeidingdan',
					component: zhuangbeidingdanList
				},
				{
					path: 'zhuangbeidingdanDetail',
					component: zhuangbeidingdanDetail
				},
				{
					path: 'zhuangbeidingdanAdd',
					component: zhuangbeidingdanAdd
				},
				{
					path: 'zujiedingdan',
					component: zujiedingdanList
				},
				{
					path: 'zujiedingdanDetail',
					component: zujiedingdanDetail
				},
				{
					path: 'zujiedingdanAdd',
					component: zujiedingdanAdd
				},
				{
					path: 'zhuangbeiquxiao',
					component: zhuangbeiquxiaoList
				},
				{
					path: 'zhuangbeiquxiaoDetail',
					component: zhuangbeiquxiaoDetail
				},
				{
					path: 'zhuangbeiquxiaoAdd',
					component: zhuangbeiquxiaoAdd
				},
				{
					path: 'zhuangbeituikuan',
					component: zhuangbeituikuanList
				},
				{
					path: 'zhuangbeituikuanDetail',
					component: zhuangbeituikuanDetail
				},
				{
					path: 'zhuangbeituikuanAdd',
					component: zhuangbeituikuanAdd
				},
				{
					path: 'zujiequxiao',
					component: zujiequxiaoList
				},
				{
					path: 'zujiequxiaoDetail',
					component: zujiequxiaoDetail
				},
				{
					path: 'zujiequxiaoAdd',
					component: zujiequxiaoAdd
				},
				{
					path: 'zujietuikuan',
					component: zujietuikuanList
				},
				{
					path: 'zujietuikuanDetail',
					component: zujietuikuanDetail
				},
				{
					path: 'zujietuikuanAdd',
					component: zujietuikuanAdd
				},
				{
					path: 'cansaimingdan',
					component: cansaimingdanList
				},
				{
					path: 'cansaimingdanDetail',
					component: cansaimingdanDetail
				},
				{
					path: 'cansaimingdanAdd',
					component: cansaimingdanAdd
				},
				{
					path: 'saishihuojiang',
					component: saishihuojiangList
				},
				{
					path: 'saishihuojiangDetail',
					component: saishihuojiangDetail
				},
				{
					path: 'saishihuojiangAdd',
					component: saishihuojiangAdd
				},
				{
					path: 'paibanxinxi',
					component: paibanxinxiList
				},
				{
					path: 'paibanxinxiDetail',
					component: paibanxinxiDetail
				},
				{
					path: 'paibanxinxiAdd',
					component: paibanxinxiAdd
				},
				{
					path: 'diaobanshenqing',
					component: diaobanshenqingList
				},
				{
					path: 'diaobanshenqingDetail',
					component: diaobanshenqingDetail
				},
				{
					path: 'diaobanshenqingAdd',
					component: diaobanshenqingAdd
				},
				{
					path: 'shenqinghuiyuanshengji',
					component: shenqinghuiyuanshengjiList
				},
				{
					path: 'shenqinghuiyuanshengjiDetail',
					component: shenqinghuiyuanshengjiDetail
				},
				{
					path: 'shenqinghuiyuanshengjiAdd',
					component: shenqinghuiyuanshengjiAdd
				},
				{
					path: 'zujieguihai',
					component: zujieguihaiList
				},
				{
					path: 'zujieguihaiDetail',
					component: zujieguihaiDetail
				},
				{
					path: 'zujieguihaiAdd',
					component: zujieguihaiAdd
				},
				{
					path: 'discusschangdixinxi',
					component: discusschangdixinxiList
				},
				{
					path: 'discusschangdixinxiDetail',
					component: discusschangdixinxiDetail
				},
				{
					path: 'discusschangdixinxiAdd',
					component: discusschangdixinxiAdd
				},
				{
					path: 'discusszhuangbeixinxi',
					component: discusszhuangbeixinxiList
				},
				{
					path: 'discusszhuangbeixinxiDetail',
					component: discusszhuangbeixinxiDetail
				},
				{
					path: 'discusszhuangbeixinxiAdd',
					component: discusszhuangbeixinxiAdd
				},
				{
					path: 'discusskechengxinxi',
					component: discusskechengxinxiList
				},
				{
					path: 'discusskechengxinxiDetail',
					component: discusskechengxinxiDetail
				},
				{
					path: 'discusskechengxinxiAdd',
					component: discusskechengxinxiAdd
				},
				{
					path: 'discusssaishixinxi',
					component: discusssaishixinxiList
				},
				{
					path: 'discusssaishixinxiDetail',
					component: discusssaishixinxiDetail
				},
				{
					path: 'discusssaishixinxiAdd',
					component: discusssaishixinxiAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
