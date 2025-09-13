<template>
  <view class="electronic_agreement_add_container">
    <view class="example">
      <uni-forms ref="form" :model="form" labelWidth="80px">
    <uni-forms-item label="协议标题" name="title" required >
      <uni-easyinput v-model="form.title" placeholder="请输入协议标题" />
    </uni-forms-item>
  <uni-forms-item label="协议内容" name="content" required >
    <piaoyiEditor :values="form.content" @changes="contentEditorContens" :maxlength="3000" :readOnly="false"/>
  </uni-forms-item>
    <uni-forms-item label="协议版本" name="version"  >
      <uni-easyinput v-model="form.version" placeholder="请输入协议版本" />
    </uni-forms-item>
      </uni-forms>
      <view class="button-group">
        <button type="default" style="padding:0 3em;font-size:14px"  class="button" @click="reset">重置</button>
        <button type="primary" style="padding:0 3em;font-size:14px"  class="button" @click="submit">提交</button>
      </view>
    </view>
  </view>
</template>


<script>
    import { addAgreement,getAgreement,listAgreement } from "@/api/agreement/agreement";
    import piaoyiEditor from '@/components/piaoyi-editor/components/piaoyi-editor/piaoyi-editor.vue';
    import {getSelectDict} from "@/utils/dict";
export default {
components: {
      piaoyiEditor,
},
data() {
  return {
    //字典类型筛选options
    form: {},
    rules: {
            title: {
                rules: [{ required: true, errorMessage: "协议标题不能为空" }]
            },
            content: {
                rules: [{ required: true, errorMessage: "协议内容不能为空" }]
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
},
onReady() {
  this.$refs.form.setRules(this.rules)
},
methods: {
      //文本编辑器
      contentEditorContens(e) {
        this.form.content = e.html
      },
  /* 提交*/
  submit() {
    console.log(this.form)
    this.$refs.form.validate().then(res => {
      addAgreement(this.form).then(response => {
        this.$modal.msgSuccess("新增成功")
        setTimeout(() => {
          // 返回到上一级父页面
          this.$tab.navigateBack();
        },500)
      })
    })
  },
  /* 表单重置*/
  reset(){
    this.form = {
       id: undefined,
       title: undefined,
       content: undefined,
       version: undefined,
       status: undefined,
       createTime: undefined,
       updateTime: undefined
    };
  }
}
}
</script>

<style lang="scss">
  page {
    background-color: #ffffff;
  }

  .electronic_agreement_add_container {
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