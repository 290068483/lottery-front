<template>
  <view class="lottery_3d_win_rule_table_container">
    <view>
      <!-- 筛选弹框 -->
      <fjj-condition ref='condition' @touchmove.stop :color="conditionColor" :list="screenList"
                     :defaultValue="defaultValue" @result="resultConditon"/>
      <!-- 福彩3D中奖规则搜索 -->
      <uni-section title=" ">
        <uni-search-bar :focus="false" v-model="searchValue" @blur="searchBlur"
                        placeholder="搜索福彩3D中奖规则" @clear="searchClear" cancelButton="none">
        </uni-search-bar>
      </uni-section>
    </view>
    <view class="filter-bar">
      <view class="filter-item">
        <button size="mini" type="default" style="color:#ffba00;background-color:#fff8e6;
					border-color:#000000" @click="delCheckbox"
                v-if="checkPermi(['Lottery3dWinRule:Lottery3dWinRule:remove'])">删除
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
                @click="addButton" v-if="checkPermi(['Lottery3dWinRule:Lottery3dWinRule:add'])">新增
        </button>
      </view>
    </view>
    <view class="data-list">
      <!-- 福彩3D中奖规则列表 -->
      <uni-table ref="table" :loading="loading" border stripe type="selection" emptyText="暂无更多数据"
                 @selection-change="selectionChange">
        <uni-tr>
                  <uni-th width="80" align="center">投注类型</uni-th>
                  <uni-th width="80" align="center">命中条件描述</uni-th>
                  <uni-th width="80" align="center">百位是否需要命中</uni-th>
                  <uni-th width="80" align="center">十位是否需要命中</uni-th>
                  <uni-th width="80" align="center">个位是否需要命中</uni-th>
                  <uni-th width="80" align="center">是否组选</uni-th>
                  <uni-th width="80" align="center">单注固定奖金金额</uni-th>
                  <uni-th width="80" align="center">规则创建时间</uni-th>
                  <uni-th width="80" align="center">规则更新时间</uni-th>
          <uni-th width="100" align="center">操作</uni-th>
        </uni-tr>
        <uni-tr v-for="(item, index) in Lottery3dWinRuleList" :key="item.id">
                  <uni-td>
                        <view align="center">{{ item.betType }}</view>
                  </uni-td>
                  <uni-td>
                        <view align="center">{{ item.hitCondition }}</view>
                  </uni-td>
                  <uni-td>
                        <view align="center">{{ item.hundredHit }}</view>
                  </uni-td>
                  <uni-td>
                        <view align="center">{{ item.tenHit }}</view>
                  </uni-td>
                  <uni-td>
                        <view align="center">{{ item.unitHit }}</view>
                  </uni-td>
                  <uni-td>
                        <view align="center">{{ item.isGroup }}</view>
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
                         v-if="checkPermi(['Lottery3dWinRule:Lottery3dWinRule:edit'])"/>
              <uni-icons type="trash-filled" color="blue" size="24" @click="deleteButton(item)"
                         v-if="checkPermi(['Lottery3dWinRule:Lottery3dWinRule:remove'])"/>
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
  import {listLottery3dWinRule, delLottery3dWinRule} from "@/api/Lottery3dWinRule/Lottery3dWinRule";
  import {showConfirm} from '@/utils/common';
  import {checkPermi} from "@/utils/permission";// 权限工具类
      import {getDict,getSelectDict} from "@/utils/dict";
  export default {
    components: {
      fjjCondition
    },
    data() {
      return {
        //福彩3D中奖规则搜索
        searchValue: '',
        //筛选弹框
        conditionColor: '#4D7BFE',
        screenList: [],
        defaultValue: {},
        // 查询参数
        queryParams: {
          pageNum: 1, //当前页，
          pageSize: 5, //每页数量
                        betType: undefined,
                        hitCondition: undefined,
                        hundredHit: undefined,
                        tenHit: undefined,
                        unitHit: undefined,
                        isGroup: undefined,
                        fixedAmount: undefined,
                        createTime: undefined,
                        updateTime: undefined
        },
        //列表数据
        loading: false,
        selectedIndexs: [],
              Lottery3dWinRuleList: [],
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
      //搜索框失去焦点，搜索福彩3D中奖规则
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
                betType:undefined, 
                hitCondition:undefined, 
                hundredHit:undefined, 
                tenHit:undefined, 
                unitHit:undefined, 
                isGroup:undefined, 
                fixedAmount:undefined, 
                createTime:undefined, 
                updateTime:undefined
        }
        this.getList();
      },
      /** 查询福彩3D中奖规则列表 */
      getList() {
        this.loading = true;
        listLottery3dWinRule(this.queryParams).then(response => {
              this.Lottery3dWinRuleList = response.rows;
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
                      'title': '命中条件描述',
                      'type': 'input',
                      'key': 'hitCondition'
                    },
                    {
                      'title': '百位是否需要命中',
                      'type': 'input',
                      'key': 'hundredHit'
                    },
                    {
                      'title': '十位是否需要命中',
                      'type': 'input',
                      'key': 'tenHit'
                    },
                    {
                      'title': '个位是否需要命中',
                      'type': 'input',
                      'key': 'unitHit'
                    },
                    {
                      'title': '是否组选',
                      'type': 'input',
                      'key': 'isGroup'
                    },
                    {
                      'title': '单注固定奖金金额',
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
        this.$tab.navigateTo('/pages/Lottery3dWinRule/Lottery3dWinRule/uni-edit?id=' + item.id);
      },
      //删除
      deleteButton(item) {
        showConfirm('是否确认删除福彩3D中奖规则编号为"' + item.id +'"的数据项？').then(res => {
          if (res.confirm) {
            delLottery3dWinRule(item.id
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
        this.$tab.navigateTo('/pages/Lottery3dWinRule/Lottery3dWinRule/uni-add');
      },
      // 多选
      selectionChange(e) {
        this.selectedIndexs = e.detail.index
      },
      // 多选处理
      selectedItems() {
        return this.selectedIndexs.map(i => this.Lottery3dWinRuleList[i].id)
      },
      //批量删除
      delCheckbox() {
        if (this.selectedItems() && this.selectedItems().length > 0) {
          showConfirm('是否确认删除福彩3D中奖规则编号为"' + this.selectedItems().join(",") + '"的数据项？').then(res => {
            if (res.confirm) {
              delLottery3dWinRule(this.selectedItems().join(",")).then(response => {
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
  .lottery_3d_win_rule_table_container{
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
