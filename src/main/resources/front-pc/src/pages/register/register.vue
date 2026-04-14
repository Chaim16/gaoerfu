<template>
	<div>

		<div class="container" :style="{'backgroundImage': indexBgUrl?`url(${$config.baseUrl + indexBgUrl})`:''}">
			<el-form class='rgs-form animate__animated animate__' v-if="pageFlag=='register'" ref="registerForm" :model="registerForm" :rules="rules">
				<div class="rgs-form2">
					<div class="title">基于SpringBoot的高尔夫球场管理系统的设计与实现注册</p></div>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="yonghuzhanghao">
						<div class="label" :class="changeRules('yonghuzhanghao')?'required':''">用户账号：</div>
						<el-input v-model="registerForm.yonghuzhanghao" :readonly="ro.yonghuzhanghao" placeholder="请输入用户账号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="yonghuxingming">
						<div class="label" :class="changeRules('yonghuxingming')?'required':''">用户姓名：</div>
						<el-input v-model="registerForm.yonghuxingming" :readonly="ro.yonghuxingming" placeholder="请输入用户姓名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="xingbie">
						<div class="label" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select filterable v-model="registerForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
							<el-option
								v-for="(item,index) in yonghuxingbieOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item v-if="tableName=='yonghu'" class="el-email list-item">
						<div class="label required">身份证：</div>
						<el-input @input="idcardChange" v-model="registerForm.idcard" placeholder="身份证" :readonly="ro.idcard"></el-input>
					</el-form-item>
					<el-form-item v-if="tableName=='yonghu'" class="el-email list-item">
						<div class="label required">年龄：</div>
						<el-input v-model="registerForm.age" placeholder="年龄" :readonly="ro.age ||true"></el-input>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="shoujihao">
						<div class="label" :class="changeRules('shoujihao')?'required':''">手机号：</div>
						<el-input v-model="registerForm.shoujihao" :readonly="ro.shoujihao" placeholder="请输入手机号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yonghu'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="yonghutouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'" prop="jiaoliangonghao">
						<div class="label" :class="changeRules('jiaoliangonghao')?'required':''">教练工号：</div>
						<el-input v-model="registerForm.jiaoliangonghao" :readonly="ro.jiaoliangonghao" placeholder="请输入教练工号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码"  />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'" prop="jiaolianxingming">
						<div class="label" :class="changeRules('jiaolianxingming')?'required':''">教练姓名：</div>
						<el-input v-model="registerForm.jiaolianxingming" :readonly="ro.jiaolianxingming" placeholder="请输入教练姓名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'" prop="xingbie">
						<div class="label" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select filterable v-model="registerForm.xingbie" placeholder="请选择性别" :disabled="ro.xingbie">
							<el-option
								v-for="(item,index) in jiaolianxingbieOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'" prop="nianling">
						<div class="label" :class="changeRules('nianling')?'required':''">年龄：</div>
						<el-input v-model.number="registerForm.nianling" :readonly="ro.nianling" placeholder="请输入年龄" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'" prop="shengao">
						<div class="label" :class="changeRules('shengao')?'required':''">身高/cm：</div>
						<el-input v-model="registerForm.shengao" :readonly="ro.shengao" placeholder="请输入身高/cm" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'" prop="tizhong">
						<div class="label" :class="changeRules('tizhong')?'required':''">体重/kg：</div>
						<el-input v-model="registerForm.tizhong" :readonly="ro.tizhong" placeholder="请输入体重/kg" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="jiaoliantouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'" prop="rongyuzhengshu">
						<div class="label" :class="changeRules('rongyuzhengshu')?'required':''">荣誉证书：</div>
						<file-upload
							tip="点击上传荣誉证书"
							action="file/upload"
							:limit="1"
							:type="3"
							:multiple="true"
							:fileUrls="registerForm.rongyuzhengshu?registerForm.rongyuzhengshu:''"
							@change="jiaolianrongyuzhengshuUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jiaolian'" prop="jiaoxueanli">
						<div class="label" :class="changeRules('jiaoxueanli')?'required':''">教学案例：</div>
						<editor
							:disabled="ro.jiaoxueanli"
							myQuillEditor="jiaoxueanli"
							v-model="registerForm.jiaoxueanli" 
							class="editor" 
							action="file/upload">
						</editor>
					</el-form-item>
					<div class="register-btn">
						<div class="register-btn1">
							<el-button class="register_btn" type="primary" @click="submitForm('registerForm')">注册</el-button>
						</div>
						<div class="register-btn2">
							<router-link class="has_btn" to="/login">已有账号，直接登录</router-link>
						</div>
					</div>
				</div>
				<div class="idea1"></div>
				<div class="idea2"></div>
			</el-form>
		</div>
	</div>
</div>
</template>

<script>
	import 'animate.css';

export default {
    //数据集合
    data() {
		return {
            pageFlag : '',
			tableName: '',
			registerForm: {},
			forgetForm: {},
			rules: {},
			ro: {},
			requiredRules: {},
            yonghuxingbieOptions: [],
            yonghuhuiyuandengjiOptions: [],
            jiaolianxingbieOptions: [],
			indexBgUrl: '',
		}
    },
	mounted() {
		if(this.$route.query.pageFlag=='register'){
			this.tableName = this.$route.query.role;
			if(this.tableName=='yonghu'){
				this.registerForm = {
					yonghuzhanghao: '',
					mima: '',
					mima2: '',
					yonghuxingming: '',
					xingbie: '',
					idcard: '',
					age: '',
					shoujihao: '',
					huiyuandengji: '普通用户' ,
					jifenyue: Number('0') ,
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
				this.registerForm = {
					jiaoliangonghao: '',
					mima: '',
					mima2: '',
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
				this.rules.yonghuzhanghao = [{ required: true, message: '请输入用户账号', trigger: 'blur' }];
				this.requiredRules.yonghuzhanghao = [{ required: true, message: '请输入用户账号', trigger: 'blur' }]
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
				this.rules.yonghuxingming = [{ required: true, message: '请输入用户姓名', trigger: 'blur' }];
				this.requiredRules.yonghuxingming = [{ required: true, message: '请输入用户姓名', trigger: 'blur' }]
				this.yonghuxingbieOptions = "男,女".split(',');
				this.rules.idcard = [{ required: true, validator: this.$validate.isIdCard, trigger: 'blur' }];
				this.rules.age = [{ required: true, validator: this.$validate.isIntNumer, trigger: 'blur' }];
				this.yonghuhuiyuandengjiOptions = "青铜会员,白银会员,黄金会员,钻石会员,星耀会员".split(',');
			}
			if ('jiaolian' == this.tableName) {
				this.rules.jiaoliangonghao = [{ required: true, message: '请输入教练工号', trigger: 'blur' }];
				this.requiredRules.jiaoliangonghao = [{ required: true, message: '请输入教练工号', trigger: 'blur' }]
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
				this.rules.jiaolianxingming = [{ required: true, message: '请输入教练姓名', trigger: 'blur' }];
				this.requiredRules.jiaolianxingming = [{ required: true, message: '请输入教练姓名', trigger: 'blur' }]
				this.jiaolianxingbieOptions = "男,女".split(',');
				this.rules.nianling = [{ required: true, validator: this.$validate.isIntNumer, trigger: 'blur' }];
			}
		}
	},
    created() {
		this.$http.get('config/info?name=fRegisterBackgroudImg',).then(rs=>{this.indexBgUrl = rs.data.data?rs.data.data.value:''})
		this.pageFlag = this.$route.query.pageFlag;
    },
    //方法集合
    methods: {
		changeRules(name){
			if(this.requiredRules[name]){
				return true
			}
			return false
		},
		// 获取uuid
		getUUID () {
			return new Date().getTime();
		},
        // 下二随
		yonghutouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		jiaoliantouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		jiaolianrongyuzhengshuUploadChange(fileUrls) {
			this.registerForm.rongyuzhengshu = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},

		// 多级联动参数


		submitForm(formName) {
			this.$refs[formName].validate((valid) => {
				if (valid) {
					var url=this.tableName+"/register";
					if(this.tableName=='yonghu'){
						this.registerForm.sfsh = '待审核'
					}
					if(`yonghu` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					if(this.tableName=='jiaolian'){
						this.registerForm.sfsh = '待审核'
					}
					if(`jiaolian` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					this.$http.post(url, this.registerForm).then(res => {
						if (res.data.code === 0) {
							this.$message({
								message: '注册成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.$router.push('/login');
								}
							});
						} else {
							this.$message.error(res.data.msg);
						}
					});
				} else {
					return false;
				}
			});
		},
		resetForm(formName) {
			this.$refs[formName].resetFields();
		},
		idcardChange(e) {
			if(this.$validate.isIdCard2(e)) {
				this.registerForm.age = this.getAge(e)
			}else {
				this.registerForm.age = ''
			}
		},
    }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.container {
		background-repeat: no-repeat;
		background-size: 100% 100% !important;
		background: url(http://codegen.caihongy.cn/20251203/8d243ac4210442e096c8dcb2d6188b39.png);
		display: flex;
		width: 100%;
		min-height: 100vh;
		justify-content: center;
		align-items: center;
		background-position: center center;
		position: relative;
		background: url(http://codegen.caihongy.cn/20251203/8d243ac4210442e096c8dcb2d6188b39.png);
		.rgs-form {
			border-radius: 10px;
			padding: 0px 40px 10vh 40px;
			margin: 0 auto ;
			z-index: 10;
			background: none;
			width: 680px;
			height: auto;
			.rgs-form2 {
				width: 100%;
				.title {
					padding: 0;
					margin: 0 0 10px 0;
					color: #000000;
					white-space: nowrap;
					font-weight: 600;
					font-size: 20px;
					border-color: #04a44b50;
					line-height: 56px;
					text-shadow: none;
					background: none;
					width: 100%;
					border-width: 0px 0 0px;
					border-style: solid;
					text-align: center;
					height: 60px;
				}
				.subtitle {
					margin: 0 0 10px 0;
					text-shadow: 4px 4px 2px rgba(64, 158, 255, .5);
					color: rgba(64, 158, 255, 1);
					width: 100%;
					font-size: 20px;
					line-height: 44px;
					text-align: center;
				}
				.list-item {
					padding: 0;
					margin: 15px auto 0;
					width: 100%;
					border-color: #ddd;
					border-width: 0 0 0px;
					position: relative;
					border-style: solid;
					height: auto;
					/deep/.el-form-item__content {
						border: 0px solid #000;
						padding: 0 0 0 120px;
						display: block;
						width: 100%;
						.label {
							padding: 0 5px 0 0;
							z-index: 9;
							color: #333;
							left: 0;
							width: 120px;
							font-size: 16px;
							line-height: 40px;
							position: absolute !important;
							text-align: right;
						}
						
						.required {
							position: relative;
						}
						.required::after{
							color: red;
							left: 110px;
							position: absolute;
							content: "*";
						}
						.el-input {
							border: 1px solid #000000;
							flex: 1;
							background: #FFFFFF;
							width: 100%;
						}
						.el-input .el-input__inner {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 14px;
							height: 40px;
						}
						.el-input .el-input__inner:focus {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 14px;
							height: 40px;
						}
						.el-input-number {
							border: 1px solid #000000;
							flex: 1;
							background: #FFFFFF;
							width: 100%;
						}
						.el-input-number .el-input__inner {
							text-align: left;
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 14px;
							height: 40px;
						}
						.el-input-number .el-input-number__decrease {
							display: none;
						}
						.el-input-number .el-input-number__increase {
							display: none;
						}
						.el-select {
							border: 1px solid #000000;
							flex: 1;
							background: #FFFFFF;
							width: 100%;
						}
						.el-select .el-input__inner {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-select .el-input__inner:focus {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-date-editor {
							border: 1px solid #000000;
							flex: 1;
							background: #FFFFFF;
							width: 100%;
						}
						.el-date-editor .el-input__inner {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px 0 30px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-date-editor .el-input__inner:focus {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px 0 30px;
							box-shadow: none;
							outline: none;
							color: #666;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-upload--picture-card {
							background: transparent;
							border: 0;
							border-radius: 0;
							width: auto;
							height: auto;
							line-height: initial;
							vertical-align: middle;
						}
						.upload .upload-img {
							cursor: pointer;
							border: 1px solid #000000;
							color: #000000;
							object-fit: cover;
							display: flex;
							font-size: 22px;
							border-radius: 0px;
							background: rgba(255,255,255,.2);
							width: 204px;
							justify-content: center;
							align-items: center;
							text-align: center;
							height: 54px;
						}
						.el-upload-list .el-upload-list__item {
							cursor: pointer;
							border: 1px solid #000000;
							color: #000000;
							object-fit: cover;
							display: flex;
							font-size: 22px;
							border-radius: 0px;
							background: rgba(255,255,255,.2);
							width: 204px;
							justify-content: center;
							align-items: center;
							text-align: center;
							height: 54px;
							font-size: 14px;
							line-height: 1.8;
						}
						.el-upload .el-icon-plus {
							cursor: pointer;
							border: 1px solid #000000;
							color: #000000;
							object-fit: cover;
							display: flex;
							font-size: 22px;
							border-radius: 0px;
							background: rgba(255,255,255,.2);
							width: 204px;
							justify-content: center;
							align-items: center;
							text-align: center;
							height: 54px;
						}
						.el-upload__tip {
							color: #999;
							font-size: 16px;
						}
						.emailInput {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							margin: 0;
							outline: none;
							color: #666;
							background: none;
							flex: 1;
							width: 100%;
							font-size: 14px;
							height: 40px;
						}
						.emailInput:focus {
							border: 0;
							border-radius: 0 20px 20px 0;
							padding: 0 10px;
							box-shadow: none;
							outline: none;
							color: #666;
							flex: 1;
							background: none;
							width: 100%;
							font-size: 16px;
							height: 40px;
						}
						.el-btn {
							border: 1px solid #333;
							cursor: pointer;
							border-radius: 0px;
							padding: 0;
							margin: 0 0 0 0px;
							outline: none;
							color: #333;
							white-space: nowrap;
							background: #f6f6f6;
							width: 126px;
							font-size: 15px;
							height: 44px;
						}
						.el-btn:hover {
							opacity: 0.8;
						}
						
						.el-input__inner::placeholder {
							color: #999;
							font-size: 16px;
						}
						input::placeholder {
							color: #999;
							font-size: 16px;
						}
						.editor {
							margin: 0 0 15px;
							background: #fff;
							width: 100%;
							height: auto;
						}
						.editor .ql-toolbar {
							background: none;
						}
						.editor .ql-container {
							background: none;
						}
						.editor .ql-container .ql-blank::before {
							color: #999;
						}
					}
				}
				.register-btn {
					padding: 0;
					margin: 20px 0 0;
					width: 100%;
					text-align: center;
				}
				.register-btn1 {
					display: inline-block;
					width: 100%;
					text-align: center;
				}
				.register-btn2 {
					display: inline-block;
					width: auto;
					text-align: center;
				}
				.register_btn {
					cursor: pointer;
					padding: 0 20px;
					margin: 0 0 20px 5%;
					color: #fff;
					display: inline-block;
					text-decoration: none;
					font-size: 20px;
					border-color: #ff6f3c50;
					line-height: 50px;
					border-radius: 27px;
					background: #FCB700;
					width: 50%;
					border-width: 0 0 0px;
					border-style: solid;
					min-width: 120px;
					height: 50px;
				}
				.register_btn:hover {
					opacity: 0.8;
				}
				.has_btn {
					cursor: pointer;
					padding: 0;
					color: #000;
					text-decoration: none;
					display: inline-block;
					font-size: 16px;
				}
				.has_btn:hover {
					opacity: 0.8;
				}
			}
			.idea1 {
				background: red;
				display: none;
				width: 100%;
				height: 40px;
			}
			.idea2 {
				background: blue;
				display: none;
				width: 100%;
				height: 40px;
			}
		}
	}
	
	::-webkit-scrollbar {
		display: none;
	}
</style>
