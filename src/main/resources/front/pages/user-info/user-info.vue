<template>
<view class="content">
	<view class="box" :style='{"minHeight":"100%","width":"100%","padding":"60rpx 60rpx 0","background":"#FEF9F3","height":"auto"}'>
		<view :style='{"width":"100%","padding":"0","position":"relative","background":"none","height":"auto"}'>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>用户账号</view>
				<input :style='{"border":"none","padding":"0px 40rpx 0 0px","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.yonghuzhanghao"  v-model="ruleForm.yonghuzhanghao" placeholder="用户账号"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>用户姓名</view>
				<input :style='{"border":"none","padding":"0px 40rpx 0 0px","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.yonghuxingming"  v-model="ruleForm.yonghuxingming" placeholder="用户姓名"></input>
			</view>
			<view v-if="tableName=='yonghu'" :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class=" select">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">性别</view>
				<picker :style='{"border":"none","padding":"0px 24rpx 0 0","margin":"0px","color":"#666","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.xingbie" @change="yonghuxingbieChange" :value="yonghuxingbieIndex" :range="yonghuxingbieOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#6971A3"}' class="uni-input picker-select-input">{{ruleForm.xingbie?ruleForm.xingbie:"请选择性别"}}</view>
				</picker>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>身份证</view>
				<input @input="idcardChange" :style='{"border":"none","padding":"0px 40rpx 0 0px","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.idcard" v-model="ruleForm.idcard" placeholder="身份证"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>年龄</view>
				<input :style='{"border":"none","padding":"0px 40rpx 0 0px","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.age||true" v-model="ruleForm.age" placeholder="年龄"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>手机号</view>
				<input :style='{"border":"none","padding":"0px 40rpx 0 0px","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.shoujihao"  v-model="ruleForm.shoujihao" placeholder="手机号"></input>
			</view>
			<view v-if="tableName=='yonghu'" :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class=" select">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">会员等级</view>
				<picker :style='{"border":"none","padding":"0px 24rpx 0 0","margin":"0px","color":"#666","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.huiyuandengji" @change="yonghuhuiyuandengjiChange" :value="yonghuhuiyuandengjiIndex" :range="yonghuhuiyuandengjiOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#6971A3"}' class="uni-input picker-select-input">{{ruleForm.huiyuandengji?ruleForm.huiyuandengji:"请选择会员等级"}}</view>
				</picker>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>积分余额</view>
				<input :style='{"border":"none","padding":"0px 40rpx 0 0px","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.jifenyue"  v-model="ruleForm.jifenyue" placeholder="积分余额"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" @tap="yonghutouxiangTap" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>头像</view>
				<image :style='{"width":"80rpx","margin":"0","borderRadius":"100%","display":"block","height":"80rpx"}' v-if="ruleForm.touxiang" style="margin: 0;" class="avator" :src="baseUrl+ruleForm.touxiang" mode=""></image>
				<image :style='{"width":"80rpx","margin":"0","borderRadius":"100%","display":"block","height":"80rpx"}' v-else class="avator" style="margin: 0;" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>教练工号</view>
				<input :style='{"border":"none","padding":"0px 40rpx 0 0px","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.jiaoliangonghao"  v-model="ruleForm.jiaoliangonghao" placeholder="教练工号"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>教练姓名</view>
				<input :style='{"border":"none","padding":"0px 40rpx 0 0px","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.jiaolianxingming"  v-model="ruleForm.jiaolianxingming" placeholder="教练姓名"></input>
			</view>
			<view v-if="tableName=='jiaolian'" :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' class=" select">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">性别</view>
				<picker :style='{"border":"none","padding":"0px 24rpx 0 0","margin":"0px","color":"#666","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.xingbie" @change="jiaolianxingbieChange" :value="jiaolianxingbieIndex" :range="jiaolianxingbieOptions">
					<view :style='{"width":"100%","lineHeight":"80rpx","fontSize":"28rpx","color":"#6971A3"}' class="uni-input picker-select-input">{{ruleForm.xingbie?ruleForm.xingbie:"请选择性别"}}</view>
				</picker>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>年龄</view>
				<input :style='{"border":"none","padding":"0px 40rpx 0 0px","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.nianling"  v-model="ruleForm.nianling" placeholder="年龄"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>身高/cm</view>
				<input :style='{"border":"none","padding":"0px 40rpx 0 0px","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.shengao"  v-model="ruleForm.shengao" placeholder="身高/cm"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>体重/kg</view>
				<input :style='{"border":"none","padding":"0px 40rpx 0 0px","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.tizhong"  v-model="ruleForm.tizhong" placeholder="体重/kg"></input>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" @tap="jiaoliantouxiangTap" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>头像</view>
				<image :style='{"width":"80rpx","margin":"0","borderRadius":"100%","display":"block","height":"80rpx"}' v-if="ruleForm.touxiang" style="margin: 0;" class="avator" :src="baseUrl+ruleForm.touxiang" mode=""></image>
				<image :style='{"width":"80rpx","margin":"0","borderRadius":"100%","display":"block","height":"80rpx"}' v-else class="avator" style="margin: 0;" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" @tap="jiaolianrongyuzhengshuTap" class="">
				<view class="title" :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}'>荣誉证书</view>
				<input :style='{"border":"none","padding":"0px 40rpx 0 0px","margin":"0px","color":"#6971A3","borderRadius":"60rpx","flex":"1","background":"#FFFFFF","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-if="ruleForm.rongyuzhengshu" v-model="ruleForm.rongyuzhengshu" placeholder="荣誉证书"></input>
				<image :style='{"width":"80rpx","margin":"0","borderRadius":"100%","display":"block","height":"80rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 60rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="title">教学案例</view>
				<xia-editor :disabled="ro.jiaoxueanli" ref="editor" :style='{"minHeight":"300rpx","border":"2rpx solid #efefef","boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","padding":"20rpx","borderRadius":"60rpx","background":"#FFFFFF","width":"100%","height":"auto"}' v-model="ruleForm.jiaoxueanli" placeholder="教学案例" @editorChange="jiaoxueanliChange"></xia-editor>
			</view>
			<view :style='{"padding":"0","flexDirection":"column","display":"flex","gap":"20rpx","width":"100%","justifyContent":"center","height":"auto"}' class="btn">
				<button @tap="update()" class="cu-btn lg" :style='{"border":"0","padding":"0px","boxShadow":" 0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 24rpx 0","color":"rgb(255, 255, 255)","borderRadius":"60rpx","background":"#007FCA","width":"100%","lineHeight":"88rpx","fontSize":"32rpx","height":"88rpx"}'>保存</button>
				<button @tap="logout()" class="cu-btn lg" :style='{"border":"0","padding":"0px","boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","margin":"0 0 24rpx 0","color":"#007FCA","borderRadius":"60rpx","background":"#E6F6FF","width":"100%","lineHeight":"88rpx","fontSize":"32rpx","height":"88rpx"}'>退出登录</button>
			</view>
		</view>
	</view>
</view>
</template>

<script>

	import xiaEditor from '@/components/xia-editor/xia-editor';
	import multipleSelect from "@/components/momo-multipleSelect/momo-multipleSelect";
	export default {
		data() {
			return {
				ruleForm: {
				},
				tableName:"",
				ro: {},
				yonghuxingbieOptions: [],
				yonghuxingbieIndex: 0,
				yonghuhuiyuandengjiOptions: [],
				yonghuhuiyuandengjiIndex: 0,
				jiaolianxingbieOptions: [],
				jiaolianxingbieIndex: 0,
			}
		},
		components: {
			multipleSelect,
			xiaEditor
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			}
		},
		async onLoad() {
			let table = uni.getStorageSync("nowTable");
			let that = this
			let res = {}
			this.tableName = table;
			this.getSession()
			if(this.tableName=='yonghu'){
				// 自定义下拉框值
				this.yonghuxingbieOptions = "男,女".split(',');
				this.yonghuxingbieOptions.forEach((item, index) => {
					if(item==this.ruleForm.xingbie) {
						this.yonghuxingbieIndex = index;
					}
				});
				// 自定义下拉框值
				this.yonghuhuiyuandengjiOptions = "青铜会员,白银会员,黄金会员,钻石会员,星耀会员".split(',');
				this.yonghuhuiyuandengjiOptions.forEach((item, index) => {
					if(item==this.ruleForm.huiyuandengji) {
						this.yonghuhuiyuandengjiIndex = index;
					}
				});
				this.ro = {
					yonghuzhanghao: true,
					mima: false,
					yonghuxingming: false,
					xingbie: false,
					idcard: false,
					age: false,
					shoujihao: false,
					huiyuandengji: true,
					jifenyue: true,
					touxiang: false,
					sfsh: false,
					shhf: false,
				}
			}
			if(this.tableName=='jiaolian'){
				// 自定义下拉框值
				this.jiaolianxingbieOptions = "男,女".split(',');
				this.jiaolianxingbieOptions.forEach((item, index) => {
					if(item==this.ruleForm.xingbie) {
						this.jiaolianxingbieIndex = index;
					}
				});
				this.ro = {
					jiaoliangonghao: true,
					mima: false,
					jiaolianxingming: false,
					xingbie: false,
					nianling: false,
					shengao: false,
					tizhong: false,
					touxiang: false,
					rongyuzhengshu: false,
					jiaoxueanli: false,
					sfsh: false,
					shhf: false,
				}
			}
			this.styleChange()
			this.$forceUpdate()
		},
		methods: {
			async getSession(){
				let res = await this.$api.session(this.tableName)
				this.ruleForm = res.data;
				uni.setStorageSync('userSession',JSON.stringify(res.data))
			},
			// 下拉变化
			yonghuxingbieChange(e) {
				this.yonghuxingbieIndex = e.target.value
				this.ruleForm.xingbie = this.yonghuxingbieOptions[this.yonghuxingbieIndex]
			},
			// 下拉变化
			yonghuhuiyuandengjiChange(e) {
				this.yonghuhuiyuandengjiIndex = e.target.value
				this.ruleForm.huiyuandengji = this.yonghuhuiyuandengjiOptions[this.yonghuhuiyuandengjiIndex]
			},
			yonghutouxiangTap() {
				if(this.ro.touxiang){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.touxiang = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			// 下拉变化
			jiaolianxingbieChange(e) {
				this.jiaolianxingbieIndex = e.target.value
				this.ruleForm.xingbie = this.jiaolianxingbieOptions[this.jiaolianxingbieIndex]
			},
			jiaoliantouxiangTap() {
				if(this.ro.touxiang){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.touxiang = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			jiaolianrongyuzhengshuTap() {
				if(this.ro.rongyuzhengshu){
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.rongyuzhengshu = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			jiaoxueanliChange(e) {
				this.ruleForm.jiaoxueanli = e
			},

			toggleTab(str,str1) {
				if(this.ro[str1]){
					return false
				}
				this.$refs[str + str1].show();
			},

			styleChange() {
				this.$nextTick(()=>{
					// document.querySelectorAll('. .uni-input-input').forEach(el=>{
					//   el.style.backgroundColor = this.userInfoForm.list.input.backgroundColor
					// })
				})
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			idcardChange(e) {
				var idcard = e.detail.value
				if(this.$validate.checkIdCard(idcard)) {
					this.ruleForm.age = this.$utils.getAge(idcard)
				}else {
					this.ruleForm.age = ''
				}
				this.$forceUpdate()
			},
			logout() {
				uni.clearStorageSync()
				this.$utils.jump('../login/login');
			},
			// 注册
			async update() {
				if(`yonghu` == this.tableName&&(!this.ruleForm.yonghuzhanghao)){
					this.$utils.msg(`用户账号不能为空`);
					return
				}
				if(`yonghu` == this.tableName&&(!this.ruleForm.mima)){
					this.$utils.msg(`密码不能为空`);
					return
				}
				if(`yonghu` == this.tableName&&(!this.ruleForm.yonghuxingming)){
					this.$utils.msg(`用户姓名不能为空`);
					return
				}
				if(`yonghu` == this.tableName && this.ruleForm.idcard&&(!this.$validate.checkIdCard(this.ruleForm.idcard))){
					this.$utils.msg(`身份证应输入身份证格式`);
					return
				}
				if(`yonghu` == this.tableName && this.ruleForm.age&&(!this.$validate.isIntNumer(this.ruleForm.age))){
					this.$utils.msg(`年龄应输入整数`);
					return
				}
				if(`yonghu` == this.tableName && this.ruleForm.jifenyue&&(!this.$validate.isNumber(this.ruleForm.jifenyue))){
					this.$utils.msg(`积分余额应输入数字`);
					return
				}
				if(`jiaolian` == this.tableName&&(!this.ruleForm.jiaoliangonghao)){
					this.$utils.msg(`教练工号不能为空`);
					return
				}
				if(`jiaolian` == this.tableName&&(!this.ruleForm.mima)){
					this.$utils.msg(`密码不能为空`);
					return
				}
				if(`jiaolian` == this.tableName&&(!this.ruleForm.jiaolianxingming)){
					this.$utils.msg(`教练姓名不能为空`);
					return
				}
				if(`jiaolian` == this.tableName && this.ruleForm.nianling&&(!this.$validate.isIntNumer(this.ruleForm.nianling))){
					this.$utils.msg(`年龄应输入整数`);
					return
				}
				let table = uni.getStorageSync("nowTable");
				await this.$api.update(table, this.ruleForm);
				this.$utils.msgBack('修改成功');;
				this.getSession()
			},
		}
	}
</script>

<style lang="scss" scoped>
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
</style>
