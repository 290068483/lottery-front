<template>
	<view class="dlt_win_rule_container">
		<view >
		<!-- 筛选弹框 -->
		<fjj-condition ref='condition' @touchmove.stop :color="conditionColor" :list="screenList" :defaultValue="defaultValue" @result="resultConditon" />
		<!-- 大乐透中奖规则搜索 -->
		<uni-section title=" ">
			<uni-search-bar :focus="false" v-model="searchValue" @blur="searchBlur"
			placeholder="搜索大乐透中奖规则" @clear="searchClear" cancelButton="none">
			</uni-search-bar>
		</uni-section>
		</view>
		<view class="filter-bar" >
			<view class="filter-item" >
				<checkbox :checked="selectAllChecked" color="#0055ff" iconColor="#0055ff"
				 style="transform:scale(0.6)" @click="selectAll"/>
				 <button size="mini" type="default"
				 	style="color:#ff0000;background-color:#ffeded;border-color:#000000"
					@click="deleteBut" v-if="checkPermi(['DltWinRule:DltWinRule:remove'])" >删除</button>
			</view>
			<view class="filter-item" @click="open">
				<button size="mini" type="default"
					style="color:#ffffff;background-color:#007aff;border-color:#000000">筛选</button>
			</view>
			<view class="filter-item" >
			  <button size="mini" type="default"
				style="color:#ffba00;background-color:#fff8e6;border-color:#000000" @click="editButton" v-if="checkPermi(['DltWinRule:DltWinRule:edit'])" >编辑</button>
			</view>
		</view>
		<view class="data-list" >
			<!-- 大乐透中奖规则列表 -->
			<uni-section title=" "  >
				<checkbox-group @change="checkboxChange">
					  <uni-list v-for="(item, index) in DltWinRuleList" :key="item.id">
							<uni-row>
								<uni-col :span="3" style="padding: 20px 10px;">
									<checkbox :ref="item.id" :value="JSON.stringify(item.id)" :checked="item.checked" color="#0055ff" iconColor="#0055ff" style="transform:scale(0.6)"/>
								</uni-col>
									<uni-col :span="21">
										<uni-list-item :title="item.DltWinRuleName" :note="item.createTime" showArrow
											:thumb="item.image" thumb-size="lg" clickable @click="detailEdit(item)" >
										</uni-list-item>
								</uni-col>
							</uni-row>
					  </uni-list>
			  </checkbox-group >
			</uni-section>
		</view>
		<view >
			<uni-section title=" " padding>
				<uni-pagination :total="total" :pageSize="queryParams.pageSize" :current="queryParams.pageNum" @change="pageChange"/>
			</uni-section>
		</view>
		<view >
		<uni-fab :horizontal="horizontal" :vertical="vertical"
		 :popMenu="popMenu" @fabClick="addButton" v-if="checkPermi(['DltWinRule:DltWinRule:add'])" ></uni-fab>
		</view>
	</view>
</template>
 
<script>
	import fjjCondition from '@/components/fjj-condition/fjj-condition.vue';
	import { listDltWinRule, delDltWinRule} from "@/api/DltWinRule/DltWinRule";
	import {showConfirm} from '@/utils/common';
import {getSelectDict} from "@/utils/dict";
	import {checkPermi}  from "@/utils/permission";// 权限工具类
	export default {
		components: {
			fjjCondition
		},
		data() {
        return {
            /* 列表复选框 */
            selectAllChecked: false,
            checkBoxs: [],
            //大乐透中奖规则搜索
            searchValue: '',
            //筛选弹框
            conditionColor: '#4D7BFE',
            screenList: [],
            defaultValue: {},
            // 查询参数
            queryParams: {
                pageNum: 1, //当前页，
                pageSize: 5, //每页数量
                        level: undefined,
                        redHitMin: undefined,
                        redHitMax: undefined,
                        blueHitMin: undefined,
                        blueHitMax: undefined,
                        isFixed: undefined,
                        fixedAmount: undefined,
                        createTime: undefined,
                        updateTime: undefined
            },
            //列表数据
            DltWinRuleList:[],
            total: 0,  //总条数
			// current: 1,//初始化当前页为第一页
            //添加按钮
            horizontal: 'right',
            vertical: 'bottom',
            popMenu:false
        }
		},
		onShow(options) {//监听页面显示，页面每次出现在屏幕上都触发，包括从下级页面点返回露出当前页面
			this.getList();
		},
		onLoad () {
		//设置筛选条件
		setTimeout(() => {
			this.setScreenData();
		},500)
		},
		mounted() {
		},
		methods: {
			checkPermi,
			//打开筛选面板
			open(){
				this.$refs.condition.openPopup()
			},
			//确认筛选条件并开始搜索
			resultConditon(obj) {
				console.log(obj)
				for (var key in obj.str_result) {
					this.queryParams[key] = obj.str_result[key];
				}
				console.log(this.queryParams)
				this.getList();
			},
			//搜索框失去焦点，搜索大乐透中奖规则
			searchBlur(res) {
				this.queryParams.id = res.value;
				this.getList();
			},
			//搜索框点击清除(X按钮)
			searchClear(res) {
				this.queryParams.id = "";
				this.getList();
			},
			/** 查询大乐透中奖规则列表 */
			getList() {
				listDltWinRule(this.queryParams).then(response => {
				  this.DltWinRuleList = response.rows;
					for(var DltWinRule of this.DltWinRuleList){
						this.$set(DltWinRule, "checked", false);
					}
				  this.total = response.total;
				}
			  );
			},
			//详情编辑
			detailEdit(res) {
				// var arr = ['DltWinRule:DltWinRule:edit'];
				if(this.$auth.hasPermi('DltWinRule:DltWinRule:edit')){
					this.$tab.navigateTo('/pages/DltWinRule/DltWinRule/uni-edit?id='+res.id);
				}
			},
			//分页变化事件
			pageChange(res) {
				// this.current = res.current;
				this.queryParams.pageNum = res.current
				this.getList();
			},
			//添加按钮
			addButton() {
				this.$tab.navigateTo('/pages/DltWinRule/DltWinRule/uni-add');
			},
			//编辑按钮
			editButton(res){
				if(this.checkBoxs.length==1){
					this.$tab.navigateTo('/pages/DltWinRule/DltWinRule/uni-edit?id='+this.checkBoxs[0]);
				}else{
					this.$modal.msgError("请选择一个大乐透中奖规则");
				}
			},
			//设置筛选数据
			setScreenData() {
				this.screenList = [
								{
									'title': '中奖等级',
									'type': 'input',
									'key': 'level'
								},
								{
									'title': '红球最小命中数',
									'type': 'input',
									'key': 'redHitMin'
								},
								{
									'title': '红球最大命中数',
									'type': 'input',
									'key': 'redHitMax'
								},
								{
									'title': '蓝球最小命中数',
									'type': 'input',
									'key': 'blueHitMin'
								},
								{
									'title': '蓝球最大命中数',
									'type': 'input',
									'key': 'blueHitMax'
								},
								{
									'title': '是否固定奖金',
									'type': 'input',
									'key': 'isFixed'
								},
								{
									'title': '固定奖金金额',
									'type': 'input',
									'key': 'fixedAmount'
								},
								{
									'title': '规则创建时间',
									'type': 'datetime',
									'key': 'createTime'
								},
								{
									'title': '规则更新时间',
									'type': 'datetime',
									'key': 'updateTime'
								},
				];
			},
			//复选框change事件
			checkboxChange: function (e) {
				var items = this.DltWinRuleList,
					values = e.detail.value;
				for (var item of items) {
					if(values.includes(JSON.stringify(item.id))){
						this.$set(item,'checked',true)
					}else{
						this.$set(item,'checked',false)
					}
				}
				this.checkBoxs=values
			},
			//全选反选
			selectAll(){
				var items = this.DltWinRuleList;
				var allChecked = this.selectAllChecked;//点击时，全选按钮是否选中
				this.checkBoxs = [];//将选中值清空
				if(!allChecked){//点击时，全选按钮状态未选中，将组下所有选中
				    var checkBoxs = this.checkBoxs;
					items.forEach(function(item) {
						item['checked']=true;
						checkBoxs.push(JSON.stringify(item.id));
					});
					this.checkBoxs = checkBoxs;
				}else{//点击时，全选按钮状态已选中，将组下所有
					items.forEach(function(item) {
						item['checked']=false;
					});
				}
				this.selectAllChecked = !allChecked;
			},
			//删除按钮
			deleteBut(){
				if(this.checkBoxs.length>0){
					showConfirm('是否确认删除大乐透中奖规则编号为"'+this.checkBoxs.join(',')+'"的数据项？').then(res => {
						if (res.confirm) {
							delDltWinRule(this.checkBoxs.join(',')).then(response => {
							 this.$modal.msgSuccess("删除成功")
							 this.checkBoxs=[];
							 //重新从第一页开始加载
							 // this.current = 1;//分页组件赋值为第一页
							 this.queryParams.pageNum = 1;//查询页面也为第一页
							 this.getList();
						   })
					   }
					})
				}
			}
		}
	}
</script>
 
<style lang="scss">
	page{
		height: 100%;
	}
	.dlt_win_rule_container{
		height: 100%;
		display: flex; 
		flex-direction: column;

		/* 筛选栏样式开始 */
		.filter-bar{
			/* height: 100rpx; */
			display: flex;
			justify-content: space-between;
			align-items: center;
			height: 50px;
			background-color: #fff;
			border-bottom: 1px solid #eee;
			padding: 0 10px;
			/* position: sticky; */
		}
		.filter-item {
			display: flex;
			align-items: center;
			font-size: 16px;
			color: #333;
			position: relative;
			cursor: pointer;
		}

		.filter-item.active {
			color: #5500ff;
		}

		.filter-item .iconfont {
			font-size: 12px;
			margin-left: 5px;
		}
		/* 筛选栏样式结束 */

		/* 数据列表样式 */
		.data-list{
			overflow-y: auto;
			flex: 1;
			width: 100%;
		}
		/* 小图样式 */
		.icon-triangle {
			width: 16rpx;
			height: 16rpx;
			margin-left: 10rpx;
		}
	}
</style>
