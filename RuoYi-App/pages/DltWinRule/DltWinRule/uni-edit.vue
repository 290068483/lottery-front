<template>
  <view class="dlt_win_rule_edit_container">
    <view class="example">
      <uni-forms ref="form" :model="form" labelWidth="80px">
            <uni-forms-item label="中奖等级" name="level" required >
              <uni-easyinput v-model="form.level" placeholder="请输入中奖等级" />
            </uni-forms-item>
            <uni-forms-item label="红球最小命中数" name="redHitMin" required >
              <uni-easyinput v-model="form.redHitMin" placeholder="请输入红球最小命中数" />
            </uni-forms-item>
            <uni-forms-item label="红球最大命中数" name="redHitMax" required >
              <uni-easyinput v-model="form.redHitMax" placeholder="请输入红球最大命中数" />
            </uni-forms-item>
            <uni-forms-item label="蓝球最小命中数" name="blueHitMin" required >
              <uni-easyinput v-model="form.blueHitMin" placeholder="请输入蓝球最小命中数" />
            </uni-forms-item>
            <uni-forms-item label="蓝球最大命中数" name="blueHitMax" required >
              <uni-easyinput v-model="form.blueHitMax" placeholder="请输入蓝球最大命中数" />
            </uni-forms-item>
            <uni-forms-item label="是否固定奖金" name="isFixed" required >
              <uni-easyinput v-model="form.isFixed" placeholder="请输入是否固定奖金" />
            </uni-forms-item>
            <uni-forms-item label="固定奖金金额" name="fixedAmount"  >
              <uni-easyinput v-model="form.fixedAmount" placeholder="请输入固定奖金金额" />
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
import { updateDltWinRule,getDltWinRule,listDltWinRule } from "@/api/DltWinRule/DltWinRule";
    import {getSelectDict} from "@/utils/dict";
export default {
  components: {
  },
  data() {
    return {
          //字典类型筛选options
    form: {},
    rules: {
                  level: {
              rules: [{ required: true, errorMessage: "中奖等级不能为空" }]
            },
                                redHitMin: {
              rules: [{ required: true, errorMessage: "红球最小命中数不能为空" }]
            },
                                redHitMax: {
              rules: [{ required: true, errorMessage: "红球最大命中数不能为空" }]
            },
                                blueHitMin: {
              rules: [{ required: true, errorMessage: "蓝球最小命中数不能为空" }]
            },
                                blueHitMax: {
              rules: [{ required: true, errorMessage: "蓝球最大命中数不能为空" }]
            },
                                isFixed: {
              rules: [{ required: true, errorMessage: "是否固定奖金不能为空" }]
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
  //大乐透中奖规则详细
  this.getDltWinRuleInfo(option.id);
},
  onReady() {
    this.$refs.form.setRules(this.rules)
  },
  methods: {
    /* 获取大乐透中奖规则详情*/
    getDltWinRuleInfo(id) {
      getDltWinRule(id).then(response => {
        this.form = response.data;
      })
    },
/* 提交*/
submit() {
  this.$refs.form.validate().then(res => {
    updateDltWinRule(this.form).then(response => {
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

  .dlt_win_rule_edit_container {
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