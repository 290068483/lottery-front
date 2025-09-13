<template>
  <view class="lottery_3d_win_rule_edit_container">
    <view class="example">
      <uni-forms ref="form" :model="form" labelWidth="80px">
            <uni-forms-item label="命中条件描述" name="hitCondition" required >
              <uni-easyinput v-model="form.hitCondition" placeholder="请输入命中条件描述" />
            </uni-forms-item>
            <uni-forms-item label="百位是否需要命中" name="hundredHit" required >
              <uni-easyinput v-model="form.hundredHit" placeholder="请输入百位是否需要命中" />
            </uni-forms-item>
            <uni-forms-item label="十位是否需要命中" name="tenHit" required >
              <uni-easyinput v-model="form.tenHit" placeholder="请输入十位是否需要命中" />
            </uni-forms-item>
            <uni-forms-item label="个位是否需要命中" name="unitHit" required >
              <uni-easyinput v-model="form.unitHit" placeholder="请输入个位是否需要命中" />
            </uni-forms-item>
            <uni-forms-item label="是否组选" name="isGroup" required >
              <uni-easyinput v-model="form.isGroup" placeholder="请输入是否组选" />
            </uni-forms-item>
            <uni-forms-item label="单注固定奖金金额" name="fixedAmount" required >
              <uni-easyinput v-model="form.fixedAmount" placeholder="请输入单注固定奖金金额" />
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
import { updateLottery3dWinRule,getLottery3dWinRule,listLottery3dWinRule } from "@/api/Lottery3dWinRule/Lottery3dWinRule";
    import {getSelectDict} from "@/utils/dict";
export default {
  components: {
  },
  data() {
    return {
          //字典类型筛选options
    form: {},
    rules: {
                  betType: {
              rules: [{ required: true, errorMessage: "投注类型不能为空" }]
            },
                                hitCondition: {
              rules: [{ required: true, errorMessage: "命中条件描述不能为空" }]
            },
                                hundredHit: {
              rules: [{ required: true, errorMessage: "百位是否需要命中不能为空" }]
            },
                                tenHit: {
              rules: [{ required: true, errorMessage: "十位是否需要命中不能为空" }]
            },
                                unitHit: {
              rules: [{ required: true, errorMessage: "个位是否需要命中不能为空" }]
            },
                                isGroup: {
              rules: [{ required: true, errorMessage: "是否组选不能为空" }]
            },
                                fixedAmount: {
              rules: [{ required: true, errorMessage: "单注固定奖金金额不能为空" }]
            },
                                createTime: {
              rules: [{ required: true, errorMessage: "规则创建时间不能为空" }]
            },
                                updateTime: {
              rules: [{ required: true, errorMessage: "规则更新时间不能为空" }]
            },
                    }
    }
  },
onLoad(option) {
      //字典类型查询
  //福彩3D中奖规则详细
  this.getLottery3dWinRuleInfo(option.id);
},
  onReady() {
    this.$refs.form.setRules(this.rules)
  },
  methods: {
    /* 获取福彩3D中奖规则详情*/
    getLottery3dWinRuleInfo(id) {
      getLottery3dWinRule(id).then(response => {
        this.form = response.data;
      })
    },
/* 提交*/
submit() {
  this.$refs.form.validate().then(res => {
    updateLottery3dWinRule(this.form).then(response => {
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

  .lottery_3d_win_rule_edit_container {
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