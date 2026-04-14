<template>
<view class="content">
	<view class="register-box" :style="{'backgroundImage': indexBgUrl?`url(${$base.url + indexBgUrl})`:''}">
		<view :style='{"padding":"0","flexWrap":"wrap","background":"none","display":"flex","width":"100%","position":"relative","height":"auto"}'>
			<image :style='{"width":"160rpx","margin":"0 auto 24rpx auto","borderRadius":"8rpx","display":"none","height":"160rpx"}' :src="indexLogoUrl?($base.url + indexLogoUrl):'http://codegen.caihongy.cn/20241223/d9d27c65673a41a0a80f6e74709c1c30.png'" mode="aspectFill"></image>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">用户账号：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.yonghuzhanghao" v-model="ruleForm.yonghuzhanghao"  type="text"  class="uni-input" name="" placeholder="用户账号" />
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">密码：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.mima" v-model="ruleForm.mima" type="password"  class="uni-input" name="" placeholder="密码" />
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">确认密码：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-model="ruleForm.mima2" type="password" class="uni-input" name="" placeholder="确认密码" />
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">用户姓名：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.yonghuxingming" v-model="ruleForm.yonghuxingming"  type="text"  class="uni-input" name="" placeholder="用户姓名" />
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">性别：</view>
				<picker :style='{"padding":"0 0 8rpx 0","margin":"0","background":"none","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" :disabled="ro.xingbie" @change="yonghuxingbieChange" :value="yonghuxingbieIndex" :range="yonghuxingbieOptions">
					<view>
						<view :style='{"border":"none","padding":"0px 20rpx","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","background":"none","width":"100%","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' class="uni-input">{{ruleForm.xingbie?ruleForm.xingbie:"请选择性别"}}</view>
					</view>
				</picker>
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">身份证：</view>
				<input @input="idcardChange" :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.idcard" v-model="ruleForm.idcard" placeholder="身份证"></input>
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">年龄：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.age||true" v-model="ruleForm.age" placeholder="年龄"></input>
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">手机号：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.shoujihao" v-model="ruleForm.shoujihao"  type="text"  class="uni-input" name="" placeholder="手机号" />
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='yonghu'" @tap="yonghutouxiangTap" class="">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">头像：</view>
				<image :style='{"width":"72rpx","margin":"8rpx 0","borderRadius":"100%","display":"block","height":"72rpx"}' v-if="ruleForm.touxiang" class="avator" :src="baseUrl+ruleForm.touxiang" mode=""></image>
				<image :style='{"width":"72rpx","margin":"8rpx 0","borderRadius":"100%","display":"block","height":"72rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">教练工号：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.jiaoliangonghao" v-model="ruleForm.jiaoliangonghao"  type="text"  class="uni-input" name="" placeholder="教练工号" />
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">密码：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.mima" v-model="ruleForm.mima" type="password"  class="uni-input" name="" placeholder="密码" />
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">确认密码：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-model="ruleForm.mima2" type="password" class="uni-input" name="" placeholder="确认密码" />
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">教练姓名：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.jiaolianxingming" v-model="ruleForm.jiaolianxingming"  type="text"  class="uni-input" name="" placeholder="教练姓名" />
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">性别：</view>
				<picker :style='{"padding":"0 0 8rpx 0","margin":"0","background":"none","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" :disabled="ro.xingbie" @change="jiaolianxingbieChange" :value="jiaolianxingbieIndex" :range="jiaolianxingbieOptions">
					<view>
						<view :style='{"border":"none","padding":"0px 20rpx","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","background":"none","width":"100%","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' class="uni-input">{{ruleForm.xingbie?ruleForm.xingbie:"请选择性别"}}</view>
					</view>
				</picker>
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">年龄：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.nianling" v-model="ruleForm.nianling"  type="text"  class="uni-input" name="" placeholder="年龄" />
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">身高/cm：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.shengao" v-model="ruleForm.shengao"  type="text"  class="uni-input" name="" placeholder="身高/cm" />
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="uni-form-item uni-column">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">体重/kg：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' :disabled="ro.tizhong" v-model="ruleForm.tizhong"  type="text"  class="uni-input" name="" placeholder="体重/kg" />
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" @tap="jiaoliantouxiangTap" class="">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">头像：</view>
				<image :style='{"width":"72rpx","margin":"8rpx 0","borderRadius":"100%","display":"block","height":"72rpx"}' v-if="ruleForm.touxiang" class="avator" :src="baseUrl+ruleForm.touxiang" mode=""></image>
				<image :style='{"width":"72rpx","margin":"8rpx 0","borderRadius":"100%","display":"block","height":"72rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" @tap="jiaolianrongyuzhengshuTap" class="">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">荣誉证书：</view>
				<input :style='{"border":"none","padding":"0","boxShadow":"none","margin":"0px","color":"#666","borderRadius":"0","flex":"1","background":"none","fontSize":"28rpx","lineHeight":"80rpx","height":"80rpx"}' v-if="ruleForm.rongyuzhengshu"  v-model="baseUrl+ruleForm.rongyuzhengshu" placeholder="荣誉证书"></input>
				<image :style='{"width":"72rpx","margin":"8rpx 0","borderRadius":"100%","display":"block","height":"72rpx"}' v-else class="avator" src="../../static/gen/upload.png" mode=""></image>
			</view>
			<view :style='{"border":"2rpx solid #007FCA50","margin":"0 0 40rpx 0","borderColor":"#6971A3","borderRadius":"60rpx","background":"#fff","display":"flex","width":"100%","position":"relative","height":"auto"}' v-if="tableName=='jiaolian'" class="">
				<view :style='{"padding":"0 20rpx","whiteSpace":"nowrap","color":"#000000","textAlign":"left","background":"none","flex":"none","width":"auto","lineHeight":"80rpx","fontSize":"28rpx","fontWeight":"400","height":"80rpx"}' class="label">教学案例：</view>
				<xia-editor ref="editor" :style='{"minHeight":"300rpx","border":"2rpx solid #efefef","boxShadow":"0px 8rpx 8rpx 0px #9AAAC9","padding":"20rpx","borderRadius":"60rpx","background":"#FFFFFF","width":"100%","height":"auto"}' v-model="ruleForm.jiaoxueanli" placeholder="教学案例" @editorChange="jiaoxueanliChange"></xia-editor>
			</view>
			<button :style='{"border":"0","padding":"0px","margin":"0 0 24rpx 0","color":"#fff","borderRadius":"60rpx","background":"#007FCA","width":"100%","lineHeight":"88rpx","fontSize":"32rpx","height":"88rpx","order":"2"}' class="btn-submit" @tap="register" type="primary">注册</button>
			
			<view class="idea1" :style='{"width":"100%","background":"red","display":"none","height":"80rpx"}'>idea1</view>
			<view class="idea2" :style='{"width":"100%","background":"red","display":"none","height":"80rpx"}'>idea2</view>
			<view class="idea3" :style='{"width":"100%","background":"red","display":"none","height":"80rpx"}'>idea3</view>
		</view>
	</view>
</view>
</template>

<script>
	import multipleSelect from "@/components/momo-multipleSelect/momo-multipleSelect";
	export default {
		data() {
			return {
				yonghuxingbieOptions: [],
				yonghuxingbieIndex: 0,
				yonghuhuiyuandengjiOptions: [],
				yonghuhuiyuandengjiIndex: 0,
				jiaolianxingbieOptions: [],
				jiaolianxingbieIndex: 0,
				ruleForm: {
				yonghuzhanghao: '',
				mima: '',
				yonghuxingming: '',
				xingbie: '',
				idcard: '',
				age: '',
				shoujihao: '',
				huiyuandengji: '普通用户',
				jifenyue: '0',
				touxiang: '',
				shhf: '',
				jiaoliangonghao: '',
				mima: '',
				jiaolianxingming: '',
				xingbie: '',
				nianling: '',
				shengao: '',
				tizhong: '',
				touxiang: '',
				rongyuzhengshu: '',
				jiaoxueanli: '',
				shhf: '',
				},
				ro: {},
				tableName:"",
				indexBgUrl: '',
				indexLogoUrl: '',
			}
		},
		components: {
			multipleSelect
		},
		computed: {
			baseUrl() {
				return this.$base.url;
			},
		},
		async onLoad() {
			let res = [];
			let table = uni.getStorageSync("loginTable");
			this.tableName = table;

			if(this.tableName=='yonghu'){
				// 自定义下拉框值
				this.yonghuxingbieOptions = "男,女".split(',');
				this.ruleForm.xingbie=this.yonghuxingbieOptions[0]
				// 自定义下拉框值
				this.yonghuhuiyuandengjiOptions = "青铜会员,白银会员,黄金会员,钻石会员,星耀会员".split(',');
				this.ruleForm.huiyuandengji=this.yonghuhuiyuandengjiOptions[0]
                this.ruleForm.huiyuandengji='普通用户'
                this.ruleForm.jifenyue='0'
				this.ro = {
					yonghuzhanghao: false,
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
				this.ruleForm.xingbie=this.jiaolianxingbieOptions[0]
				this.ro = {
					jiaoliangonghao: false,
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
		},
		methods: {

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
				if(this.ro.touxiang) {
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
				if(this.ro.touxiang) {
					return false
				}
				let _this = this;
				this.$api.upload(function(res) {
					_this.ruleForm.touxiang = 'upload/' + res.file;
					_this.$forceUpdate();
				});
			},
			jiaolianrongyuzhengshuTap() {
				if(this.ro.rongyuzhengshu) {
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

			async styleChange() {
				let rs = await this.$api.getPublic('config/info?name=appRegisterBackgroudImg')
				this.indexBgUrl = rs.data?rs.data.value:''
				rs = await this.$api.getPublic('config/info?name=appRegLogo')
				this.indexLogoUrl = rs.data?rs.data.value:''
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
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 注册
			async register() {
				
				if((!this.ruleForm.yonghuzhanghao) && `yonghu` == this.tableName){
					this.$utils.msg(`用户账号不能为空`);
					return
				}
				if((!this.ruleForm.mima) && `yonghu` == this.tableName){
					this.$utils.msg(`密码不能为空`);
					return
				}
				if(`yonghu` == this.tableName && (this.ruleForm.mima!=this.ruleForm.mima2)){
					this.$utils.msg(`两次密码输入不一致`);
					return
				}
				if((!this.ruleForm.yonghuxingming) && `yonghu` == this.tableName){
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
				if((!this.ruleForm.jiaoliangonghao) && `jiaolian` == this.tableName){
					this.$utils.msg(`教练工号不能为空`);
					return
				}
				if((!this.ruleForm.mima) && `jiaolian` == this.tableName){
					this.$utils.msg(`密码不能为空`);
					return
				}
				if(`jiaolian` == this.tableName && (this.ruleForm.mima!=this.ruleForm.mima2)){
					this.$utils.msg(`两次密码输入不一致`);
					return
				}
				if((!this.ruleForm.jiaolianxingming) && `jiaolian` == this.tableName){
					this.$utils.msg(`教练姓名不能为空`);
					return
				}
				if(`jiaolian` == this.tableName && this.ruleForm.nianling&&(!this.$validate.isIntNumer(this.ruleForm.nianling))){
					this.$utils.msg(`年龄应输入整数`);
					return
				}
				await this.$api.register(`${this.tableName}`, this.ruleForm);
				this.$utils.msgBack('注册成功');;
			}
		}
	}
</script>

<style lang="scss" scoped>
	.content {
		min-height: calc(100vh - 44px);
		box-sizing: border-box;
	}
	.register-box{
		padding: 100rpx 40rpx 0;
		background: url(http://codegen.caihongy.cn/20250812/c1942cb12df649489ce0214c60e018b1.jpg) no-repeat center top / 100% 100%;
		width: 100%;
		min-height: 100%;
		height: auto;
	}
</style>
