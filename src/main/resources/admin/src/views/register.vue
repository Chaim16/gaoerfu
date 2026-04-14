<template>
	<div>
		<div class="register-container" :style="{'backgroundImage': indexBgUrl?`url(${$base.url + indexBgUrl})`:''}">
			<el-form v-if="pageFlag=='register'" ref="ruleForm" class="rgs-form animate__animated animate__" :model="ruleForm" :rules="rules">
				<div class="rgs-form2">
					<div class="title">基于SpringBoot的高尔夫球场管理系统的设计与实现</div>
					<el-form-item class="list-item" v-if="tableName=='yonghu'">
						<div class="lable" :class="changeRules('yonghuzhanghao')?'required':''">用户账号：</div>
						<el-input  v-model="ruleForm.yonghuzhanghao" :readonly="ro.yonghuzhanghao" autocomplete="off" placeholder="用户账号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'">
						<div class="lable" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input  v-model="ruleForm.mima" :readonly="ro.mima" autocomplete="off" placeholder="密码"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'">
						<div class="lable" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input  v-model="ruleForm.mima2" autocomplete="off" placeholder="确认密码" type="password" :readonly="ro.mima" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'">
						<div class="lable" :class="changeRules('yonghuxingming')?'required':''">用户姓名：</div>
						<el-input  v-model="ruleForm.yonghuxingming" :readonly="ro.yonghuxingming" autocomplete="off" placeholder="用户姓名"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'">
						<div class="lable" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select filterable v-model="ruleForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
							<el-option
								v-for="(item,index) in yonghuxingbieOptions"
								v-bind:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'">
						<div class="lable" :class="changeRules('idcard')?'required':''">身份证：</div>
						<el-input @input="idcardChange" v-model="ruleForm.idcard" :readonly="ro.idcard" autocomplete="off" placeholder="身份证" type="text" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'">
						<div class="lable" :class="changeRules('age')?'required':''">年龄：</div>
						<el-input v-model="ruleForm.age" :readonly="ro.age||true" autocomplete="off" placeholder="年龄" type="text" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'">
						<div class="lable" :class="changeRules('shoujihao')?'required':''">手机号：</div>
						<el-input  v-model="ruleForm.shoujihao" :readonly="ro.shoujihao" autocomplete="off" placeholder="手机号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'">
						<div class="lable" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
							@change="yonghutouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'">
						<div class="lable" :class="changeRules('jiaoliangonghao')?'required':''">教练工号：</div>
						<el-input  v-model="ruleForm.jiaoliangonghao" :readonly="ro.jiaoliangonghao" autocomplete="off" placeholder="教练工号"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'">
						<div class="lable" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input  v-model="ruleForm.mima" :readonly="ro.mima" autocomplete="off" placeholder="密码"  type="password"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'">
						<div class="lable" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input  v-model="ruleForm.mima2" autocomplete="off" placeholder="确认密码" type="password" :readonly="ro.mima" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'">
						<div class="lable" :class="changeRules('jiaolianxingming')?'required':''">教练姓名：</div>
						<el-input  v-model="ruleForm.jiaolianxingming" :readonly="ro.jiaolianxingming" autocomplete="off" placeholder="教练姓名"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'">
						<div class="lable" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select filterable v-model="ruleForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
							<el-option
								v-for="(item,index) in jiaolianxingbieOptions"
								v-bind:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'">
						<div class="lable" :class="changeRules('nianling')?'required':''">年龄：</div>
						<el-input  v-model.number="ruleForm.nianling" :readonly="ro.nianling" autocomplete="off" placeholder="年龄"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'">
						<div class="lable" :class="changeRules('shengao')?'required':''">身高/cm：</div>
						<el-input  v-model="ruleForm.shengao" :readonly="ro.shengao" autocomplete="off" placeholder="身高/cm"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'">
						<div class="lable" :class="changeRules('tizhong')?'required':''">体重/kg：</div>
						<el-input  v-model="ruleForm.tizhong" :readonly="ro.tizhong" autocomplete="off" placeholder="体重/kg"  type="text"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'">
						<div class="lable" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="3"
							:multiple="true"
							:fileUrls="ruleForm.touxiang?ruleForm.touxiang:''"
							@change="jiaoliantouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'">
						<div class="lable" :class="changeRules('rongyuzhengshu')?'required':''">荣誉证书：</div>
						<file-upload
							tip="点击上传荣誉证书"
							action="file/upload"
							:limit="3"
							:type="3"
							:multiple="true"
							:fileUrls="ruleForm.rongyuzhengshu?ruleForm.rongyuzhengshu:''"
							@change="jiaolianrongyuzhengshuUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'">
						<div class="lable" :class="changeRules('jiaoxueanli')?'required':''">教学案例：</div>
						<editor
							:disabled="ro.jiaoxueanli"
							myQuillEditor="jiaoxueanli"
							v-model="ruleForm.jiaoxueanli" 
							class="editor" 
							action="file/upload">
						</editor>
					</el-form-item>
					<div class="register-btn">
						<div class="register-btn1">
							<button type="button" class="r-btn" @click="login()">注册</button>
						</div>
						<div class="register-btn2">
							<div class="r-login" @click="close()">已有账号，直接登录</div>
						</div>
					</div>
				</div>
			</el-form>
		</div>
	</div>
</template>

<script>
	import 'animate.css'
export default {
	data() {
		return {
			ruleForm: {
			},
			forgetForm: {},
            pageFlag : '',
			tableName:"",
			rules: {},
			ro: {},
            yonghuxingbieOptions: [],
            yonghuhuiyuandengjiOptions: [],
            jiaolianxingbieOptions: [],
			indexBgUrl: '',
		};
	},
	mounted(){
		this.pageFlag = this.$route.query.pageFlag
		if(this.$route.query.pageFlag=='register'){
			
			let table = this.$storage.get("loginTable");
			this.tableName = table;
			if(this.tableName=='yonghu'){
				this.ruleForm = {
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
					sfsh: '',
					shhf: '',
				}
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
				this.ruleForm = {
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
					sfsh: '',
					shhf: '',
				}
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
			if ('yonghu' == this.tableName) {
				this.rules.yonghuzhanghao = [{ required: true, message: '请输入用户账号', trigger: 'blur' }]
			}
			if ('yonghu' == this.tableName) {
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('yonghu' == this.tableName) {
				this.rules.yonghuxingming = [{ required: true, message: '请输入用户姓名', trigger: 'blur' }]
			}
			if ('jiaolian' == this.tableName) {
				this.rules.jiaoliangonghao = [{ required: true, message: '请输入教练工号', trigger: 'blur' }]
			}
			if ('jiaolian' == this.tableName) {
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('jiaolian' == this.tableName) {
				this.rules.jiaolianxingming = [{ required: true, message: '请输入教练姓名', trigger: 'blur' }]
			}
			this.yonghuxingbieOptions = "男,女".split(',')
			this.yonghuhuiyuandengjiOptions = "青铜会员,白银会员,黄金会员,钻石会员,星耀会员".split(',')
			this.jiaolianxingbieOptions = "男,女".split(',')
		}
	},
	created() {
		this.$http.get('config/info?name=bRegisterBackgroundImg',).then(rs=>{this.indexBgUrl = rs.data.data?rs.data.data.value:''})
	},
	destroyed() {
		  	},
	methods: {
		changeRules(name){
			if(this.rules[name]){
				return true
			}
			return false
		},
		// 获取uuid
		getUUID () {
			return new Date().getTime();
		},
		close(){
			this.$router.push({ path: "/login" });
		},
        yonghutouxiangUploadChange(fileUrls) {
            this.ruleForm.touxiang = fileUrls;
        },
        jiaoliantouxiangUploadChange(fileUrls) {
            this.ruleForm.touxiang = fileUrls;
        },
        jiaolianrongyuzhengshuUploadChange(fileUrls) {
            this.ruleForm.rongyuzhengshu = fileUrls;
        },

        // 多级联动参数


		// 注册
		login() {
			var url=this.tableName+"/register";
			  if(this.tableName=='yonghu'){
				  this.ruleForm.sfsh = '待审核'
			  }
			if((!this.ruleForm.yonghuzhanghao) && `yonghu` == this.tableName){
				this.$message.error(`用户账号不能为空`);
				return
			}
			if((!this.ruleForm.mima) && `yonghu` == this.tableName){
				this.$message.error(`密码不能为空`);
				return
			}
			if((this.ruleForm.mima!=this.ruleForm.mima2) && `yonghu` == this.tableName){
				this.$message.error(`两次密码输入不一致`);
				return
			}
			if((!this.ruleForm.yonghuxingming) && `yonghu` == this.tableName){
				this.$message.error(`用户姓名不能为空`);
				return
			}
			if(`yonghu` == this.tableName && this.ruleForm.idcard &&(!this.$validate.checkIdCard(this.ruleForm.idcard))){
				this.$message.error(`身份证应输入身份证格式`);
				return
			}
			if(`yonghu` == this.tableName && this.ruleForm.age &&(!this.$validate.isIntNumer(this.ruleForm.age))){
				this.$message.error(`年龄应输入整数`);
				return
			}
            if(this.ruleForm.touxiang!=null) {
                this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
            }
			  if(this.tableName=='jiaolian'){
				  this.ruleForm.sfsh = '待审核'
			  }
			if((!this.ruleForm.jiaoliangonghao) && `jiaolian` == this.tableName){
				this.$message.error(`教练工号不能为空`);
				return
			}
			if((!this.ruleForm.mima) && `jiaolian` == this.tableName){
				this.$message.error(`密码不能为空`);
				return
			}
			if((this.ruleForm.mima!=this.ruleForm.mima2) && `jiaolian` == this.tableName){
				this.$message.error(`两次密码输入不一致`);
				return
			}
			if((!this.ruleForm.jiaolianxingming) && `jiaolian` == this.tableName){
				this.$message.error(`教练姓名不能为空`);
				return
			}
			if(`jiaolian` == this.tableName && this.ruleForm.nianling &&(!this.$validate.isIntNumer(this.ruleForm.nianling))){
				this.$message.error(`年龄应输入整数`);
				return
			}
            if(this.ruleForm.touxiang!=null) {
                this.ruleForm.touxiang = this.ruleForm.touxiang.replace(new RegExp(this.$base.url,"g"),"");
            }
            if(this.ruleForm.rongyuzhengshu!=null) {
                this.ruleForm.rongyuzhengshu = this.ruleForm.rongyuzhengshu.replace(new RegExp(this.$base.url,"g"),"");
            }
			this.$http({
				url: url,
				method: "post",
				data:this.ruleForm
			}).then(({ data }) => {
				if (data && data.code === 0) {
					this.$message({
						message: "注册成功",
						type: "success",
						duration: 1500,
						onClose: () => {
							this.$router.replace({ path: "/login" });
						}
					});
				} else {
					this.$message.error(data.msg);
				}
			});
		},
		idcardChange(e) {
			if(this.$validate.checkIdCard(e)) {
				this.ruleForm.age = this.getAge(e)
			}else {
				this.ruleForm.age = ''
			}
		},
	}
};
</script>

<style lang="scss" scoped>
.register-container {
	position: relative;
	background: url(http://codegen.caihongy.cn/20260124/ae5e9c9ced4449f1a151ccbcbb3aa048.jpg);
	background-repeat: no-repeat;
	background-size: cover !important;
	background: url(http://codegen.caihongy.cn/20260124/ae5e9c9ced4449f1a151ccbcbb3aa048.jpg);
	display: flex;
	width: 100%;
	min-height: 100vh;
	justify-content: center;
	align-items: center;
	background-position: top center;
	.rgs-form {
		.rgs-form2 {
		width: 100%;
		}
		border-radius: 16px;
		padding: 30px 0 20px 0;
		box-shadow: none;
		margin: 20px auto;
		z-index: 1;
		align-content: center;
		background: #fff;
		display: flex;
		width: 600px;
		align-items: center;
		flex-wrap: wrap;
		height: auto;
		.title {
			margin: 0 0 20px 0;
			text-shadow: none;
			color: #1678ff;
			font-weight: 600;
			width: auto;
			font-size: 18px;
			line-height: 1;
			text-align: center;
			order: -2;
		}
		.list-item {
			border: 1px solid #ddd;
			border-radius: 8px;
			padding: 0 0 0 130px;
			margin: 0 auto 15px;
			width: 80%;
			position: relative;
			height: auto;
			/deep/ .el-form-item__content {
				display: block;
			}
			.lable {
				padding: 0 10px 0 0;
				color: #333;
				left: -130px;
				width: 130px;
				font-size: 14px;
				line-height: 44px;
				position: absolute !important;
				text-align: right;
			}
			.el-input {
				width: 100%;
			}
			.el-input /deep/ .el-input__inner {
				border: 0px solid #ddd;
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-input /deep/ .el-input__inner:focus {
				border: none;
				border-radius: 0px;
				padding: 0 10px;
				box-shadow: none;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-input-number {
				width: 100%;
			}
			.el-input-number /deep/ .el-input__inner {
				text-align: center;
				border: 0px solid #ddd;
				border-radius: 0px;
				padding: 0 10px;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-input-number /deep/ .el-input__inner:focus {
				border: none;
				border-radius: 0px;
				padding: 0 10px;
				box-shadow: none;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-input-number /deep/ .el-input-number__decrease {
				display: none;
			}
			.el-input-number /deep/ .el-input-number__increase {
				display: none;
			}
			.el-select {
				width: 100%;
			}
			.el-select /deep/ .el-input__inner {
				border: 0px solid #ddd;
				border-radius: 0px;
				padding: 0 10px;
				color: #666;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-select /deep/ .el-input__inner:focus {
				border: none;
				border-radius: 0px;
				padding: 0 10px;
				box-shadow: none;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-date-editor {
				width: 100%;
			}
			.el-date-editor /deep/ .el-input__inner {
				border: 0px solid #ddd;
				border-radius: 0px;
				padding: 0 10px 0 30px;
				color: #666;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-date-editor /deep/ .el-input__inner:focus {
				border: none;
				border-radius: 0px;
				padding: 0 10px 0 30px;
				box-shadow: none;
				color: #333;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			.el-date-editor.el-input {
				width: 100%;
			}
			/deep/ .el-upload--picture-card {
				background: transparent;
				border: 0;
				border-radius: 0;
				width: auto;
				height: auto;
				line-height: initial;
				vertical-align: middle;
			}
			/deep/ .upload .upload-img {
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 8px;
				margin: 5px 0 0 0;
				color: #999;
				width: 60px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload-list .el-upload-list__item {
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 8px;
				margin: 5px 0 0 0;
				color: #999;
				width: 60px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload .el-icon-plus {
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 8px;
				margin: 5px 0 0 0;
				color: #999;
				width: 60px;
				font-size: 24px;
				line-height: 60px;
				text-align: center;
				height: 60px;
			}
			/deep/ .el-upload__tip {
				margin: 0;
				color: #838fa1;
				line-height: 24px;
			}
			/deep/ .el-input__inner::placeholder {
				color: #999;
				font-size: 14px;
			}
			.required {
				position: relative;
			}
			.required::after{
				color: red;
				left: 120px;
				position: absolute;
				content: "*";
			}
			.editor {
				border-radius: 10px;
				margin: 10px;
				width: auto;
				height: auto;
			}
			.editor>.avatar-uploader {
				line-height: 0;
				height: 0;
			}
		}
		.list-item.email {
			input {
				border: 0px solid #ddd;
				border-radius: 0px 0 0 0px;
				padding: 0 10px;
				box-shadow: none;
				margin: 0;
				outline: none;
				color: #606266;
				background: none;
				flex: 1;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			input:focus {
				border: none;
				border-radius: 0px 0 0 0px;
				padding: 0 10px;
				box-shadow: none;
				color: #333;
				flex: 1;
				background: none;
				width: 100%;
				font-size: 14px;
				height: 44px;
			}
			input::placeholder {
				color: #999;
				font-size: 14px;
			}
			button {
				border: 0;
				cursor: pointer;
				border-radius: 0 6px 6px 0;
				padding: 0;
				box-shadow: none;
				margin: 0;
				outline: none;
				color: #fff;
				background: #1678ff;
				width: 110px;
				font-size: 15px;
				height: 44px;
			}
			button:hover {
				opacity: 0.8;
			}
		}
		.register-btn {
			margin: 0 auto;
			width: 80%;
		}
		.register-btn1 {
			width: 100%;
		}
		.register-btn2 {
			margin: 10px 0;
			width: 100%;
			text-align: center;
		}
		.r-btn {
			border: 0;
			cursor: pointer;
			padding: 0 10px;
			margin: 20px auto 5px;
			color: #fff;
			display: block;
			font-size: 16px;
			border-radius: 8px;
			box-shadow: none;
			outline: none;
			background: #1678ff;
			width: 100%;
			height: 50px;
		}
		.r-btn:hover {
			opacity: 0.8;
		}
		.r-login {
			cursor: pointer;
			padding: 0 10%;
			color: rgba(159, 159, 159, 1);
			display: inline-block;
			text-decoration: underline;
			font-size: 14px;
			line-height: 1;
		}
		.r-login:hover {
			opacity: 0.5;
		}
	}
}
	
	::-webkit-scrollbar {
	  display: none;
	}
</style>
