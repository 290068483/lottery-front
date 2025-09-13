<template>
  <view class="dlt_win_rule_table_container">
    <view>
      <!-- 筛选弹框 -->
      <fjj-condition ref='condition' @touchmove.stop :color="conditionColor" :list="screenList"
                     :defaultValue="defaultValue" @result="resultConditon"/>
      <!-- 大乐透中奖规则搜索 -->
      <uni-section title=" ">
        <uni-search-bar :focus="false" v-model="searchValue" @blur="searchBlur"
                        placeholder="搜索大乐透中奖规则" @clear="searchClear" cancelButton="none">
        </uni-search-bar>
      </uni-section>
    </view>
    <view class="filter-bar">
      <view class="filter-item">
        <button size="mini" type="default" style="color:#ffba00;background-color:#fff8e6;
					border-color:#000000" @click="delCheckbox"
                v-if="checkPermi(['DltWinRule:DltWinRule:remove'])">删除
        </button>
      </view>
      <view class="filter-item" @click="open">
        <button size="mini" type="default"
                style="color:#ffffff;background-color:#007aff;border-color:#000000">筛选
        </button>
      </view>
      <view class="filter-item">
        <button size="mini" type="default"
                style="color:#ff0000;background-color:#ffeded;border-color:#000000"
                @click="addButton" v-if="checkPermi(['DltWinRule:DltWinRule:add'])">新增
        </button>
      </view>
    </view>
    <view class="data-list">
      <!-- 大乐透中奖规则列表 -->
      <uni-table ref="table" :loading="loading" border stripe type="selection" emptyText="暂无更多数据"
                 @selection-change="selectionChange">
        <uni-tr>
                  <uni-th width="80" align="center">中奖等级</uni-th>
                  <uni-th width="80" align="center">红球最小命中数</uni-th>
                  <uni-th width="80" align="center">红球最大命中数</uni-th>
                  <uni-th width="80" align="center">蓝球最小命中数</uni-th>
                  <uni-th width="80" align="center">蓝球最大命中数</uni-th>
                  <uni-th width="80" align="center">是否固定奖金</uni-th>
                  <uni-th width="80" align="center">固定奖金金额</uni-th>
                  <uni-th width="80" align="center">规则创建时间</uni-th>
                  <uni-th width="80" align="center">规则更新时间</uni-th>
          <uni-th width="100" align="center">操作</uni-th>
        </uni-tr>
        <uni-tr v-for="(item, index) in DltWinRuleList" :key="item.id">
                  <uni-td>
                        <view align="center">{{ item.level }}</view>
                  </uni-td>
                  <uni-td>
                        <view align="center">{{ item.redHitMin }}</view>
                  </uni-td>
                  <uni-td>
                        <view align="center">{{ item.redHitMax }}</view>
                  </uni-td>
                  <uni-td>
                        <view align="center">{{ item.blueHitMin }}</view>
                  </uni-td>
                  <uni-td>
                        <view align="center">{{ item.blueHitMax }}</view>
                  </uni-td>
                  <uni-td>
                        <view align="center">{{ item.isFixed }}</view>
                  </uni-td>
                  <uni-td>
                        <view align="center">{{ item.fixedAmount }}</view>
                  </uni-td>
                  <uni-td>
                        <view align="center">{{ item.createTime }}</view>
                  </uni-td>
                  <uni-td>
                        <view align="center">{{ item.updateTime }}</view>
                  </uni-td>
          <uni-td>
            <view class="uni-group">
              <uni-icons type="compose" color="blue" size="24" @click="editButton(item)"
                         v-if="checkPermi(['DltWinRule:DltWinRule:edit'])"/>
              <uni-icons type="trash-filled" color="blue" size="24" @click="deleteButton(item)"
                         v-if="checkPermi(['DltWinRule:DltWinRule:remove'])"/>
            </view>
          </uni-td>
        </uni-tr>
      </uni-table>
    </view>
    <view>
      <uni-section title=" " padding>
        <uni-pagination :total="total" :pageSize="queryParams.pageSize" :current="queryParams.pageNum"
                        @change="pageChange"/>
      </uni-section>
    </view>
  </view>
</template>

<script>
  import fjjCondition from '@/components/fjj-condition/fjj-condition.vue';
  import {listDltWinRule, delDltWinRule} from "@/api/DltWinRule/DltWinRule";
  import {showConfirm} from '@/utils/common';
  import {checkPermi} from "@/utils/permission";// 权限工具类
      import {getDict,getSelectDict} from "@/utils/dict";
  export default {
    components: {
      fjjCondition
    },
    data() {
      return {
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
        loading: false,
        selectedIndexs: [],
              DltWinRuleList: [],
        total: 0,  //总条数
        // current: 1,//初始化当前页为第一页
        //添加按钮
        horizontal: 'right',
        vertical: 'bottom',
        popMenu: false
      }
    },
    onShow(options) {//监听页面显示，页面每次出现在屏幕上都触发，包括从下级页面点返回露出当前页面
      this.getList();
    },
    onLoad() {
      //设置筛选条件
      setTimeout(() => {
        this.setScreenData();
      }, 500)
      this.selectedIndexs = [];
    },
    mounted() {
    },
    methods: {
      checkPermi,
      //打开筛选面板
      open() {
        this.$refs.condition.openPopup()
      },
      //确认筛选条件并开始搜索
      resultConditon(obj) {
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
      //刷新
      refresh() {
        this.queryParams = {
          pageNum: 1, //当前页，
          pageSize: 5, //每页数量
                level:undefined, 
                redHitMin:undefined, 
                redHitMax:undefined, 
                blueHitMin:undefined, 
                blueHitMax:undefined, 
                isFixed:undefined, 
                fixedAmount:undefined, 
                createTime:undefined, 
                updateTime:undefined
        }
        this.getList();
      },
      /** 查询大乐透中奖规则列表 */
      getList() {
        this.loading = true;
        listDltWinRule(this.queryParams).then(response => {
              this.DltWinRuleList = response.rows;
              this.total = response.total;
              this.loading = false;
            }
        );
      },
      //分页变化事件
      pageChange(res) {
        //清空复选框
        this.$refs.table.clearSelection()
        this.selectedIndexs.length = 0
        this.queryParams.pageNum = res.current
        this.getList();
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
      //编辑
      editButton(item) {
        this.$tab.navigateTo('/pages/DltWinRule/DltWinRule/uni-edit?id=' + item.id);
      },
      //删除
      deleteButton(item) {
        showConfirm('是否确认删除大乐透中奖规则编号为"' + item.id +'"的数据项？').then(res => {
          if (res.confirm) {
            delDltWinRule(item.id
          ).then(response => {
              this.$modal.msgSuccess("删除成功");
              //清空复选框
              this.$refs.table.clearSelection()
              this.selectedIndexs.length = 0
              //重新从第一页开始加载
              this.queryParams.pageNum = 1;//查询页面也为第一页
              this.getList();
            })
          }
        })
      },
      //新增
      addButton() {
        this.$tab.navigateTo('/pages/DltWinRule/DltWinRule/uni-add');
      },
      // 多选
      selectionChange(e) {
        this.selectedIndexs = e.detail.index
      },
      // 多选处理
      selectedItems() {
        return this.selectedIndexs.map(i => this.DltWinRuleList[i].id)
      },
      //批量删除
      delCheckbox() {
        if (this.selectedItems() && this.selectedItems().length > 0) {
          showConfirm('是否确认删除大乐透中奖规则编号为"' + this.selectedItems().join(",") + '"的数据项？').then(res => {
            if (res.confirm) {
              delDltWinRule(this.selectedItems().join(",")).then(response => {
                this.$modal.msgSuccess("删除成功");
                //清空复选框
                this.$refs.table.clearSelection()
                this.selectedIndexs.length = 0
                //重新从第一页开始加载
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
  page {
    height: 100%;
  }
  .dlt_win_rule_table_container{
    .container {
      height: 100%;
      display: flex;
      flex-direction: column;
    }

    /* 筛选栏样式开始 */
    .filter-bar {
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
    .data-list {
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
