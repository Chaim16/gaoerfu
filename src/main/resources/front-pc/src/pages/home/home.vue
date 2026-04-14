<template>
	<div class="home-preview">




		<!-- 特价商品 -->
		<div id="animate_listchangdixinxi" class="lists animate__animated">
			<div class="list_title_box">
				<span class="list_title">场地信息展示</span>
				<span class="list_subhead">{{'changdixinxi'.toUpperCase()}} SHOW</span>
			</div>
			<div v-if="changdixinxiList.length" class="list list12 index-pv1 list12changdixinxi">
				<div class="tab_view">
					<template v-for="item,index in listList12changdixinxi">
						<div v-if="index < 6" @click="listIndexClick12(index + 1, 'changdixinxi')" class="tab" :class="index + 1 == listIndex12changdixinxi ? 'active' : ''">
							<img v-if="item.image" :src="baseUrl + (item.image?item.image.split(',')[0]:'')">
							<div class="text">{{item[listColumn12changdixinxi]}}</div>
						</div>
					</template>
					<div class="more_btn" @click="moreBtn('changdixinxi')">
						<div class="text">更多</div>
						<span class="icon iconfont icon-jiantou25"></span>
					</div>
				</div>
				<div class="list-body">
					<div class="item list-item animation-box" v-for="item,index in changdixinxiList" :key="index" @click="toDetail('changdixinxiDetail', item)">
						<img :name="item.id" v-if="preHttp(item.changditupian)" :src="item.changditupian.split(',')[0]" alt="" />
						<img :name="item.id" v-else :src="baseUrl + (item.changditupian?item.changditupian.split(',')[0]:'')" alt="" />
						<div class="name">{{item.changdimingcheng}}</div>
						<div class="name">{{item.changdifenlei}}</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('changdixinxi')">
				<span class="text">查看更多></span>
				<i class="icon iconfont icon-jiantou25"></i>
			</div>
	

		</div>
		<!-- 特价商品 -->
		<!-- 特价商品 -->
		<div id="animate_listzhuangbeixinxi" class="lists animate__animated">
			<div class="list_title_box">
				<span class="list_title">装备信息展示</span>
				<span class="list_subhead">{{'zhuangbeixinxi'.toUpperCase()}} SHOW</span>
			</div>
			<div v-if="zhuangbeixinxiList.length" class="list list12 index-pv1 list12zhuangbeixinxi">
				<div class="tab_view">
					<template v-for="item,index in listList12zhuangbeixinxi">
						<div v-if="index < 6" @click="listIndexClick12(index + 1, 'zhuangbeixinxi')" class="tab" :class="index + 1 == listIndex12zhuangbeixinxi ? 'active' : ''">
							<img v-if="item.image" :src="baseUrl + (item.image?item.image.split(',')[0]:'')">
							<div class="text">{{item[listColumn12zhuangbeixinxi]}}</div>
						</div>
					</template>
					<div class="more_btn" @click="moreBtn('zhuangbeixinxi')">
						<div class="text">更多</div>
						<span class="icon iconfont icon-jiantou25"></span>
					</div>
				</div>
				<div class="list-body">
					<div class="item list-item animation-box" v-for="item,index in zhuangbeixinxiList" :key="index" @click="toDetail('zhuangbeixinxiDetail', item)">
						<img :name="item.id" v-if="preHttp(item.zhuangbeitupian)" :src="item.zhuangbeitupian.split(',')[0]" alt="" />
						<img :name="item.id" v-else :src="baseUrl + (item.zhuangbeitupian?item.zhuangbeitupian.split(',')[0]:'')" alt="" />
						<div class="name">{{item.zhuangbeimingcheng}}</div>
						<div class="name">{{item.zhuangbeileixing}}</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('zhuangbeixinxi')">
				<span class="text">查看更多></span>
				<i class="icon iconfont icon-jiantou25"></i>
			</div>
	

		</div>
		<!-- 特价商品 -->
		<!-- 特价商品 -->
		<div id="animate_listkechengxinxi" class="lists animate__animated">
			<div class="list_title_box">
				<span class="list_title">课程信息展示</span>
				<span class="list_subhead">{{'kechengxinxi'.toUpperCase()}} SHOW</span>
			</div>
			<div v-if="kechengxinxiList.length" class="list list12 index-pv1 list12kechengxinxi">
				<div class="tab_view">
					<template v-for="item,index in listList12kechengxinxi">
						<div v-if="index < 6" @click="listIndexClick12(index + 1, 'kechengxinxi')" class="tab" :class="index + 1 == listIndex12kechengxinxi ? 'active' : ''">
							<img v-if="item.image" :src="baseUrl + (item.image?item.image.split(',')[0]:'')">
							<div class="text">{{item[listColumn12kechengxinxi]}}</div>
						</div>
					</template>
					<div class="more_btn" @click="moreBtn('kechengxinxi')">
						<div class="text">更多</div>
						<span class="icon iconfont icon-jiantou25"></span>
					</div>
				</div>
				<div class="list-body">
					<div class="item list-item animation-box" v-for="item,index in kechengxinxiList" :key="index" @click="toDetail('kechengxinxiDetail', item)">
						<img :name="item.id" v-if="preHttp(item.fengmian)" :src="item.fengmian.split(',')[0]" alt="" />
						<img :name="item.id" v-else :src="baseUrl + (item.fengmian?item.fengmian.split(',')[0]:'')" alt="" />
						<div class="name">{{item.kechengmingcheng}}</div>
						<div class="name">{{item.kechengleixing}}</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('kechengxinxi')">
				<span class="text">查看更多></span>
				<i class="icon iconfont icon-jiantou25"></i>
			</div>
	

		</div>
		<!-- 特价商品 -->
		<!-- 特价商品 -->
		<div id="animate_listhuiyuandengjitixi" class="lists animate__animated">
			<div class="list_title_box">
				<span class="list_title">会员等级体系展示</span>
				<span class="list_subhead">{{'huiyuandengjitixi'.toUpperCase()}} SHOW</span>
			</div>
			<div v-if="huiyuandengjitixiList.length" class="list list12 index-pv1 list12huiyuandengjitixi">
				<div class="list-body">
					<div class="item list-item animation-box" v-for="item,index in huiyuandengjitixiList" :key="index" @click="toDetail('huiyuandengjitixiDetail', item)">
						<img :name="item.id" v-if="preHttp(item.fengmian)" :src="item.fengmian.split(',')[0]" alt="" />
						<img :name="item.id" v-else :src="baseUrl + (item.fengmian?item.fengmian.split(',')[0]:'')" alt="" />
						<div class="name">{{item.huiyuandengji}}</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('huiyuandengjitixi')">
				<span class="text">查看更多></span>
				<i class="icon iconfont icon-jiantou25"></i>
			</div>
	

		</div>
		<!-- 特价商品 -->
		<!-- 特价商品 -->
		<div id="animate_listsaishixinxi" class="lists animate__animated">
			<div class="list_title_box">
				<span class="list_title">赛事信息展示</span>
				<span class="list_subhead">{{'saishixinxi'.toUpperCase()}} SHOW</span>
			</div>
			<div v-if="saishixinxiList.length" class="list list12 index-pv1 list12saishixinxi">
				<div class="list-body">
					<div class="item list-item animation-box" v-for="item,index in saishixinxiList" :key="index" @click="toDetail('saishixinxiDetail', item)">
						<img :name="item.id" v-if="preHttp(item.saishifengmian)" :src="item.saishifengmian.split(',')[0]" alt="" />
						<img :name="item.id" v-else :src="baseUrl + (item.saishifengmian?item.saishifengmian.split(',')[0]:'')" alt="" />
						<div class="name">{{item.saishimingcheng}}</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('saishixinxi')">
				<span class="text">查看更多></span>
				<i class="icon iconfont icon-jiantou25"></i>
			</div>
	

		</div>
		<!-- 特价商品 -->
		<!-- 特价商品 -->
		<div id="animate_listsaishihuojiang" class="lists animate__animated">
			<div class="list_title_box">
				<span class="list_title">赛事获奖展示</span>
				<span class="list_subhead">{{'saishihuojiang'.toUpperCase()}} SHOW</span>
			</div>
			<div v-if="saishihuojiangList.length" class="list list12 index-pv1 list12saishihuojiang">
				<div class="list-body">
					<div class="item list-item animation-box" v-for="item,index in saishihuojiangList" :key="index" @click="toDetail('saishihuojiangDetail', item)">
						<img :name="item.id" v-if="preHttp(item.saishifengmian)" :src="item.saishifengmian.split(',')[0]" alt="" />
						<img :name="item.id" v-else :src="baseUrl + (item.saishifengmian?item.saishifengmian.split(',')[0]:'')" alt="" />
						<div class="name">{{item.saishimingcheng}}</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('saishihuojiang')">
				<span class="text">查看更多></span>
				<i class="icon iconfont icon-jiantou25"></i>
			</div>
	

		</div>
		<!-- 特价商品 -->
	</div>
</template>

<script>
import 'animate.css'
import Swiper from "swiper";

	export default {
		//数据集合
		data() {
			return {
				baseUrl: '',
				newsList: [],

				changdixinxiList: [],
				zhuangbeixinxiList: [],
				kechengxinxiList: [],
				huiyuandengjitixiList: [],
				saishixinxiList: [],
				saishihuojiangList: [],



				listIndex12changdixinxi: 0,
				listList12changdixinxi: [],
				listColumn12changdixinxi: '',
				listIndex12zhuangbeixinxi: 0,
				listList12zhuangbeixinxi: [],
				listColumn12zhuangbeixinxi: '',
				listIndex12kechengxinxi: 0,
				listList12kechengxinxi: [],
				listColumn12kechengxinxi: '',

			}
		},
		created() {
			this.baseUrl = this.$config.baseUrl;
			this.getList();
			this.changdixinxiListCate()
			this.zhuangbeixinxiListCate()
			this.kechengxinxiListCate()
		},
		mounted() {
			window.addEventListener('scroll', this.handleScroll)
			setTimeout(()=>{
				this.handleScroll()
			},100)
			
			this.swiperChanges()
		},
		beforeDestroy() {
			window.removeEventListener('scroll', this.handleScroll)
		},
		computed: {
			username() {
				return localStorage.getItem('username')
			}
		},
		//方法集合
		methods: {
			swiperChanges() {
				setTimeout(()=>{
				},750)
			},

			changdixinxiListCate(){
				this.$http.get('changdifenlei/list',{
					params: {
						limit: Number(6)
					}
				}).then(res => {
					if (res.data.code == 0) {
						this.listList12changdixinxi = res.data.data.list
					}
				});
				this.listColumn12changdixinxi = 'changdifenlei'
			},
			zhuangbeixinxiListCate(){
				this.$http.get('zhuangbeileixing/list',{
					params: {
						limit: Number(6)
					}
				}).then(res => {
					if (res.data.code == 0) {
						this.listList12zhuangbeixinxi = res.data.data.list
					}
				});
				this.listColumn12zhuangbeixinxi = 'zhuangbeileixing'
			},
			kechengxinxiListCate(){
				this.$http.get('kechengleixing/list',{
					params: {
						limit: Number(6)
					}
				}).then(res => {
					if (res.data.code == 0) {
						this.listList12kechengxinxi = res.data.data.list
					}
				});
				this.listColumn12kechengxinxi = 'kechengleixing'
			},
			listIndexClick12(index, name) {
				this['listIndex12' + name] = index
				this.getList()
				
				document.querySelectorAll('.lists .list12' + name + ' .list .item').forEach(el => {
				  el.classList.remove("active")
				})
				setTimeout(() => {
				  document.querySelectorAll('.lists .list12' + name + ' .list .item').forEach(el => {
					el.classList.add("active")
				  })
				}, 1);
			},

			handleScroll() {
				let arr = [
					{id:'about',css:'animate__'},
					{id:'system',css:'animate__'},
					{id:'animate_listchangdixinxi',css:'animate__'},
					{id:'animate_listzhuangbeixinxi',css:'animate__'},
					{id:'animate_listkechengxinxi',css:'animate__'},
					{id:'animate_listhuiyuandengjitixi',css:'animate__'},
					{id:'animate_listsaishixinxi',css:'animate__'},
					{id:'animate_listsaishihuojiang',css:'animate__'},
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
			preHttp(str) {
				return str && str.substr(0,4)=='http';
			},
			preHttp2(str) {
				return str && str.split(',w').length>1;
			},
			getList() {
				let autoSortUrl = "";
				let data = {}
			
				data = {
					page: 1,
					limit: 4,
				}
				if(this.listIndex12changdixinxi != 0){
					data.changdifenlei = this.listList12changdixinxi[this.listIndex12changdixinxi - 1].changdifenlei
				}

				this.$http.get('changdixinxi/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.changdixinxiList = res.data.data.list;
					}
				});
				data = {
					page: 1,
					limit: 4,
				}
				if(this.listIndex12zhuangbeixinxi != 0){
					data.zhuangbeileixing = this.listList12zhuangbeixinxi[this.listIndex12zhuangbeixinxi - 1].zhuangbeileixing
				}

				this.$http.get('zhuangbeixinxi/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.zhuangbeixinxiList = res.data.data.list;
					}
				});
				data = {
					page: 1,
					limit: 4,
				}
				data['sfsh']= '是'
				if(this.listIndex12kechengxinxi != 0){
					data.kechengleixing = this.listList12kechengxinxi[this.listIndex12kechengxinxi - 1].kechengleixing
				}

				this.$http.get('kechengxinxi/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.kechengxinxiList = res.data.data.list;
					}
				});
				data = {
					page: 1,
					limit: 4,
				}

				this.$http.get('huiyuandengjitixi/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.huiyuandengjitixiList = res.data.data.list;
					}
				});
				data = {
					page: 1,
					limit: 4,
				}

				this.$http.get('saishixinxi/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.saishixinxiList = res.data.data.list;
					}
				});
				data = {
					page: 1,
					limit: 4,
				}

				this.$http.get('saishihuojiang/list', {params: data}).then(res => {
					if (res.data.code == 0) {
						this.saishihuojiangList = res.data.data.list;
					}
				});
			},
			toDetail(path, item) {
				this.$router.push({path: '/index/' + path, query: {id: item.id, storeupType: 1}});
			},
			moreBtn(path) {
				this.$router.push({path: '/index/' + path});
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.home-preview {
		margin: 0 auto;
		overflow: hidden;
		display: flex;
		width: 100%;
		justify-content: space-between;
		flex-wrap: wrap;
		.lists {
			padding: 40px 10% 60px;
			margin: 0 auto;
			background: none;
			width: 100%;
			position: relative;
			order: 5;
			.list_title_box {
				margin: 20px auto 0;
				display: flex;
				width: 100%;
				flex-wrap: wrap;
				.list_title {
					padding: 0;
					color: #163585;
					background: none;
					font-weight: 600;
					display: block;
					width: 100%;
					font-size: 30px;
					line-height: 1.5;
					text-align: center;
				}
				.list_subhead {
					margin: 0;
					color: #2b2b2b;
					font-weight: 500;
					display: none;
					width: 100%;
					font-size: 16px;
					line-height: 2;
					text-align: center;
				}
			}
			.index-pv1 .animation-box {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				z-index: initial;
			}
			
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, -5px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			
			.index-pv1 .animation-box img {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
			}
			
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list12 {
				align-content: flex-start;
				background: none;
				display: flex;
				width: 100%;
				justify-content: space-between;
				height: auto;
				.tab_view {
					border: 1px solid #eee;
					padding: 130px 0 0;
					margin: 10px 35px 20px 0;
					flex-direction: column;
					background: url(http://codegen.caihongy.cn/20250906/93261a8cfd7540c78e60e4a46f93d1e8.png) no-repeat center top,#193b38;
					display: none;
					width: 260px;
					justify-content: center;
					height: auto;
					.tab {
						cursor: pointer;
						border: 0;
						padding: 0 20px;
						margin: 0;
						color: #fff;
						font-weight: 600;
						display: flex;
						font-size: 16px;
						border-color: #1f4542;
						line-height: 60px;
						border-radius: 0;
						background: none;
						width: 100%;
						border-width: 0 0 1px;
						align-items: center;
						border-style: solid;
						img {
							border-radius: 100%;
							margin: 0 8px 0 0;
							object-fit: cover;
							display: block;
							width: 34px;
							height: 34px;
						}
						.text {
							color: inherit;
							font-size: 16px;
						}
					}
					.tab:hover {
						color: #6aac5a;
					}
					.tab.active {
						color: #6aac5a;
					}
					.more_btn {
						cursor: pointer;
						padding: 5px 10px;
						margin: 0 10px;
						color: #666;
						background: #fff;
						display: none;
						line-height: 44px;
						align-items: center;
						.text {
							color: inherit;
							font-size: 14px;
						}
						.icon {
							margin: 0 0 0 2px;
							color: inherit;
							font-size: 14px;
						}
					}
					.more_btn:hover {
						color: red;
					}
					.tab.active {
						animation-name: mymove;
					
						&:nth-of-type(1) {
							animation-duration: 1s;
						}
						&:nth-of-type(2) {
							animation-duration: 1.2s;
						}
						&:nth-of-type(3) {
							animation-duration: 1.4s;
						}
						&:nth-of-type(4) {
							animation-duration: 1.6s;
						}
						&:nth-of-type(5) {
							animation-duration: 1.8s;
						}
						&:nth-of-type(6) {
							animation-duration: 2s;
						}
					}
					
					@keyframes mymove {
						from {top: 320px;}
						to {top: 0;}
					}
				}
				.list-body {
					margin: 35px 0 0 -20px;
					overflow: hidden;
					background: none;
					display: flex;
					width: calc(100% + 40px);
					flex-wrap: wrap;
					height: auto;
					.list-item {
						cursor: pointer;
						padding: 0 300px 0 0;
						margin: 0 20px 40px;
						display: flex;
						border-color: #ddd;
						min-height: 280px;
						flex-wrap: wrap;
						border-radius: 0;
						flex-direction: column;
						background: #fff;
						width: calc(50% - 40px);
						justify-content: center;
						border-width: 1px;
						position: relative;
						border-style: solid;
						height: auto;
						img {
							border: 0px dashed #707070;
							padding: 10px;
							margin: 0;
							top: 0;
							object-fit: cover;
							display: block;
							width: 280px;
							position: absolute;
							right: 5px;
							height: 280px;
						}
						.name {
							padding: 0px;
							overflow: hidden;
							color: #163582;
							white-space: nowrap;
							font-weight: 500;
							width: 100%;
							font-size: 18px;
							line-height: 30px;
							text-overflow: ellipsis;
							text-align: center;
						}
						.price {
							padding: 0;
							color: #f00;
							width: 100%;
							font-size: 22px;
							line-height: 1.5;
							text-align: center;
						}
					}
					.list-item.active {
						animation-name: mymove;
					
						&:nth-of-type(1) {
							animation-duration: 1s;
						}
						&:nth-of-type(2) {
							animation-duration: 1.2s;
						}
						&:nth-of-type(3) {
							animation-duration: 1.4s;
						}
						&:nth-of-type(4) {
							animation-duration: 1.6s;
						}
						&:nth-of-type(5) {
							animation-duration: 1.8s;
						}
						&:nth-of-type(6) {
							animation-duration: 2s;
						}
					}
					
					@keyframes mymove {
						from {top: 320px;}
						to {top: 0;}
					}
				}
			}
			.moreBtn {
				border: 1px solid #707070;
				cursor: pointer;
				border-radius: 0px;
				margin: 0px auto 0;
				background: #FFFFFF;
				display: block;
				width: 120px;
				line-height: 40px;
				justify-content: center;
				text-align: center;
				.text {
					margin: 0 5px 0 0;
					color: #707070;
					font-size: 16px;
					order: 2;
				}
				.icon {
					color: #999;
					background: none;
					display: none;
					width: 23px;
					font-size: 16px;
					height: 7px;
				}
			}
		}
	}
</style>
