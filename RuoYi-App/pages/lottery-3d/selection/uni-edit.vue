<template>
  <view class="lottery_3d_selection_edit_container">
    <view class="example">
      <uni-forms ref="form" :model="form" labelWidth="80px">
            <uni-forms-item label="用户ID" name="userId" required >
              <uni-easyinput v-model="form.userId" placeholder="请输入用户ID" />
            </uni-forms-item>
            <uni-forms-item label="期数ID" name="periodId" required >
              <uni-easyinput v-model="form.periodId" placeholder="请输入期数ID" />
            </uni-forms-item>
            <uni-forms-item label="百位号码" name="hundredDigit" required >
              <uni-easyinput v-model="form.hundredDigit" placeholder="请输入百位号码" />
            </uni-forms-item>
            <uni-forms-item label="十位号码" name="tenDigit" required >
              <uni-easyinput v-model="form.tenDigit" placeholder="请输入十位号码" />
            </uni-forms-item>
            <uni-forms-item label="个位号码" name="unitDigit" required >
              <uni-easyinput v-model="form.unitDigit" placeholder="请输入个位号码" />
            </uni-forms-item>
            <uni-forms-item label="投注倍数" name="multiple" required >
              <uni-easyinput v-model="form.multiple" placeholder="请输入投注倍数" />
            </uni-forms-item>
            <uni-forms-item label="单注金额" name="singleAmount" required >
              <uni-easyinput v-model="form.singleAmount" placeholder="请输入单注金额" />
            </uni-forms-item>
            <uni-forms-item label="单条选号总金额" name="totalAmount" required >
              <uni-easyinput v-model="form.totalAmount" placeholder="请输入单条选号总金额" />
            </uni-forms-item>
            <uni-forms-item label="用户ID" name="userId"  >
              <uni-easyinput v-model="form.userId" placeholder="请输入用户ID" />
            </uni-forms-item>
            <uni-forms-item label="期数记录ID" name="periodId"  >
              <uni-easyinput v-model="form.periodId" placeholder="请输入期数记录ID" />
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
import { updateSelection,getSelection,listSelection } from "@/api/selection/selection";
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
                                periodId: {
              rules: [{ required: true, errorMessage: "期数ID不能为空" }]
            },
                                hundredDigit: {
              rules: [{ required: true, errorMessage: "百位号码不能为空" }]
            },
                                tenDigit: {
              rules: [{ required: true, errorMessage: "十位号码不能为空" }]
            },
                                unitDigit: {
              rules: [{ required: true, errorMessage: "个位号码不能为空" }]
            },
                                betType: {
              rules: [{ required: true, errorMessage: "投注类型不能为空" }]
            },
                                multiple: {
              rules: [{ required: true, errorMessage: "投注倍数不能为空" }]
            },
                                singleAmount: {
              rules: [{ required: true, errorMessage: "单注金额不能为空" }]
            },
                                totalAmount: {
              rules: [{ required: true, errorMessage: "单条选号总金额不能为空" }]
            },
                                createTime: {
              rules: [{ required: true, errorMessage: "选号创建时间不能为空" }]
            },
                    }
    }
  },
onLoad(option) {
      //字典类型查询
  //selection详细
  this.getSelectionInfo(option.id);
},
  onReady() {
    this.$refs.form.setRules(this.rules)
  },
  methods: {
    /* 获取selection详情*/
    getSelectionInfo(id) {
      getSelection(id).then(response => {
        this.form = response.data;
      })
    },
/* 提交*/
submit() {
  this.$refs.form.validate().then(res => {
    updateSelection(this.form).then(response => {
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

  .lottery_3d_selection_edit_container {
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