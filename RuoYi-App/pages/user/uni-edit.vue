<template>
  <view class="user_edit_container">
    <view class="example">
      <uni-forms ref="form" :model="form" labelWidth="80px">
            <uni-forms-item label="用户名" name="username" required >
              <uni-easyinput v-model="form.username" placeholder="请输入用户名" />
            </uni-forms-item>
            <uni-forms-item label="手机号" name="phone" required >
              <uni-easyinput v-model="form.phone" placeholder="请输入手机号" />
            </uni-forms-item>
            <uni-forms-item label="密码" name="password" required >
              <uni-easyinput v-model="form.password" placeholder="请输入密码" />
            </uni-forms-item>
            <uni-forms-item label="账户余额" name="balance" required >
              <uni-easyinput v-model="form.balance" placeholder="请输入账户余额" />
            </uni-forms-item>
            <uni-forms-item label="累计投注金额" name="totalBetAmount" required >
              <uni-easyinput v-model="form.totalBetAmount" placeholder="请输入累计投注金额" />
            </uni-forms-item>
            <uni-forms-item label="累计中奖金额" name="totalWinAmount" required >
              <uni-easyinput v-model="form.totalWinAmount" placeholder="请输入累计中奖金额" />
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
import { updateUser,getUser,listUser } from "@/api/user/user";
    import {getSelectDict} from "@/utils/dict";
export default {
  components: {
  },
  data() {
    return {
          //字典类型筛选options
    form: {},
    rules: {
                  username: {
              rules: [{ required: true, errorMessage: "用户名不能为空" }]
            },
                                phone: {
              rules: [{ required: true, errorMessage: "手机号不能为空" }]
            },
                                password: {
              rules: [{ required: true, errorMessage: "密码不能为空" }]
            },
                                balance: {
              rules: [{ required: true, errorMessage: "账户余额不能为空" }]
            },
                                totalBetAmount: {
              rules: [{ required: true, errorMessage: "累计投注金额不能为空" }]
            },
                                totalWinAmount: {
              rules: [{ required: true, errorMessage: "累计中奖金额不能为空" }]
            },
                                status: {
              rules: [{ required: true, errorMessage: "状态不能为空" }]
            },
                                createTime: {
              rules: [{ required: true, errorMessage: "创建时间不能为空" }]
            },
                                updateTime: {
              rules: [{ required: true, errorMessage: "更新时间不能为空" }]
            },
                    }
    }
  },
onLoad(option) {
      //字典类型查询
  //user详细
  this.getUserInfo(option.id);
},
  onReady() {
    this.$refs.form.setRules(this.rules)
  },
  methods: {
    /* 获取user详情*/
    getUserInfo(id) {
      getUser(id).then(response => {
        this.form = response.data;
      })
    },
/* 提交*/
submit() {
  this.$refs.form.validate().then(res => {
    updateUser(this.form).then(response => {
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

  .user_edit_container {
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