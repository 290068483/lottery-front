<template>
  <view class="lottery_3d_order_edit_container">
    <view class="example">
      <uni-forms ref="form" :model="form" labelWidth="80px">
            <uni-forms-item label="用户ID" name="userId" required >
              <uni-easyinput v-model="form.userId" placeholder="请输入用户ID" />
            </uni-forms-item>
            <uni-forms-item label="投注站ID" name="stationId" required >
              <uni-easyinput v-model="form.stationId" placeholder="请输入投注站ID" />
            </uni-forms-item>
            <uni-forms-item label="期数ID" name="periodId" required >
              <uni-easyinput v-model="form.periodId" placeholder="请输入期数ID" />
            </uni-forms-item>
            <uni-forms-item label="总注数" name="totalBetCount" required >
              <uni-easyinput v-model="form.totalBetCount" placeholder="请输入总注数" />
            </uni-forms-item>
            <uni-forms-item label="总倍数" name="totalMultiple" required >
              <uni-easyinput v-model="form.totalMultiple" placeholder="请输入总倍数" />
            </uni-forms-item>
            <uni-forms-item label="订单总金额" name="totalAmount" required >
              <uni-easyinput v-model="form.totalAmount" placeholder="请输入订单总金额" />
            </uni-forms-item>
            <uni-forms-item label="中奖总金额" name="winAmount" required >
              <uni-easyinput v-model="form.winAmount" placeholder="请输入中奖总金额" />
            </uni-forms-item>
            <uni-forms-item label="支付时间" name="payTime"  >
              <uni-datetime-picker type="datetime" v-model="form.payTime" return-type="string" />
            </uni-forms-item>
                          <uni-forms-item label="出票时间" name="ticketTime"  >
              <uni-datetime-picker type="datetime" v-model="form.ticketTime" return-type="string" />
            </uni-forms-item>
                          <uni-forms-item label="开奖结果同步时间" name="drawTime"  >
              <uni-datetime-picker type="datetime" v-model="form.drawTime" return-type="string" />
            </uni-forms-item>
                          <uni-forms-item label="用户ID" name="userId"  >
              <uni-easyinput v-model="form.userId" placeholder="请输入用户ID" />
            </uni-forms-item>
      </uni-forms>
      <view class="button-group">
        <button type="default" style="padding:0 3em;font-size:14px"  class="button" @click="cancel">取消</button>
        <button type="primary" style="padding:0 3em;font-size:14px"  class="button" @click="submit">提交</button>
      </view>
    </view>
  </view>
</template>


<script>
import { updateOrder,getOrder,listOrder } from "@/api/order/order";
    import {getSelectDict} from "@/utils/dict";
export default {
  components: {
  },
  data() {
    return {
          //字典类型筛选options
    form: {},
    rules: {
                  userId: {
              rules: [{ required: true, errorMessage: "用户ID不能为空" }]
            },
                                stationId: {
              rules: [{ required: true, errorMessage: "投注站ID不能为空" }]
            },
                                periodId: {
              rules: [{ required: true, errorMessage: "期数ID不能为空" }]
            },
                                totalBetCount: {
              rules: [{ required: true, errorMessage: "总注数不能为空" }]
            },
                                totalMultiple: {
              rules: [{ required: true, errorMessage: "总倍数不能为空" }]
            },
                                totalAmount: {
              rules: [{ required: true, errorMessage: "订单总金额不能为空" }]
            },
                                status: {
              rules: [{ required: true, errorMessage: "订单状态不能为空" }]
            },
                                winAmount: {
              rules: [{ required: true, errorMessage: "中奖总金额不能为空" }]
            },
                                createTime: {
              rules: [{ required: true, errorMessage: "订单创建时间不能为空" }]
            },
                                updateTime: {
              rules: [{ required: true, errorMessage: "订单更新时间不能为空" }]
            },
                    }
    }
  },
onLoad(option) {
      //字典类型查询
  //order详细
  this.getOrderInfo(option.id);
},
  onReady() {
    this.$refs.form.setRules(this.rules)
  },
  methods: {
    /* 获取order详情*/
    getOrderInfo(id) {
      getOrder(id).then(response => {
        this.form = response.data;
      })
    },
/* 提交*/
submit() {
  this.$refs.form.validate().then(res => {
    updateOrder(this.form).then(response => {
      this.$modal.msgSuccess("编辑成功")
      setTimeout(() => {
        // 返回到上一级父页面
        this.$tab.navigateBack();
      },500)
    })
  })
},
/* 取消*/
cancel(){
  this.$tab.navigateBack();
}
}
}
</script>

<style lang="scss">
  page {
    background-color: #ffffff;
  }

  .lottery_3d_order_edit_container {
    .example {
      padding: 15px;
      background-color: #fff;
    }

    .button-group {
      margin-top: 15px;
      display: flex;
      justify-content: space-around;
    }
  }
</style>