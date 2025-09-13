<template>
  <view class="ssq_period_edit_container">
    <view class="example">
      <uni-forms ref="form" :model="form" labelWidth="80px">
            <uni-forms-item label="期数编码" name="periodCode" required >
              <uni-easyinput v-model="form.periodCode" placeholder="请输入期数编码" />
            </uni-forms-item>
            <uni-forms-item label="销售开始时间" name="startSellTime" required >
              <uni-datetime-picker type="datetime" v-model="form.startSellTime" return-type="string" />
            </uni-forms-item>
                          <uni-forms-item label="销售截止时间" name="endSellTime" required >
              <uni-datetime-picker type="datetime" v-model="form.endSellTime" return-type="string" />
            </uni-forms-item>
                          <uni-forms-item label="开奖时间" name="drawTime" required >
              <uni-datetime-picker type="datetime" v-model="form.drawTime" return-type="string" />
            </uni-forms-item>
                          <uni-forms-item label="开奖红球号码" name="redBalls"  >
              <uni-easyinput v-model="form.redBalls" placeholder="请输入开奖红球号码" />
            </uni-forms-item>
            <uni-forms-item label="开奖蓝球号码" name="blueBall"  >
              <uni-easyinput v-model="form.blueBall" placeholder="请输入开奖蓝球号码" />
            </uni-forms-item>
            <uni-forms-item label="当期奖池金额" name="prizePool" required >
              <uni-easyinput v-model="form.prizePool" placeholder="请输入当期奖池金额" />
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
import { updateSsqPeriod,getSsqPeriod,listSsqPeriod } from "@/api/SsqPeriod/SsqPeriod";
    import {getSelectDict} from "@/utils/dict";
export default {
  components: {
  },
  data() {
    return {
          //字典类型筛选options
    form: {},
    rules: {
                  periodCode: {
              rules: [{ required: true, errorMessage: "期数编码不能为空" }]
            },
                                startSellTime: {
              rules: [{ required: true, errorMessage: "销售开始时间不能为空" }]
            },
                                endSellTime: {
              rules: [{ required: true, errorMessage: "销售截止时间不能为空" }]
            },
                                drawTime: {
              rules: [{ required: true, errorMessage: "开奖时间不能为空" }]
            },
                                prizePool: {
              rules: [{ required: true, errorMessage: "当期奖池金额不能为空" }]
            },
                                status: {
              rules: [{ required: true, errorMessage: "状态不能为空" }]
            },
                                createTime: {
              rules: [{ required: true, errorMessage: "记录创建时间不能为空" }]
            },
                                updateTime: {
              rules: [{ required: true, errorMessage: "记录更新时间不能为空" }]
            },
                    }
    }
  },
onLoad(option) {
      //字典类型查询
  //SsqPeriod详细
  this.getSsqPeriodInfo(option.id);
},
  onReady() {
    this.$refs.form.setRules(this.rules)
  },
  methods: {
    /* 获取SsqPeriod详情*/
    getSsqPeriodInfo(id) {
      getSsqPeriod(id).then(response => {
        this.form = response.data;
      })
    },
/* 提交*/
submit() {
  this.$refs.form.validate().then(res => {
    updateSsqPeriod(this.form).then(response => {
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

  .ssq_period_edit_container {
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