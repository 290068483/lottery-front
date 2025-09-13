<template>
  <view class="lottery_station_edit_container">
    <view class="example">
      <uni-forms ref="form" :model="form" labelWidth="80px">
            <uni-forms-item label="站点名称" name="name" required >
              <uni-easyinput v-model="form.name" placeholder="请输入站点名称" />
            </uni-forms-item>
            <uni-forms-item label="详细地址" name="address" required >
              <uni-easyinput v-model="form.address" placeholder="请输入详细地址" />
            </uni-forms-item>
            <uni-forms-item label="站点评分" name="score"  >
              <uni-easyinput v-model="form.score" placeholder="请输入站点评分" />
            </uni-forms-item>
            <uni-forms-item label="经度" name="longitude"  >
              <uni-easyinput v-model="form.longitude" placeholder="请输入经度" />
            </uni-forms-item>
            <uni-forms-item label="纬度" name="latitude"  >
              <uni-easyinput v-model="form.latitude" placeholder="请输入纬度" />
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
import { updateStation,getStation,listStation } from "@/api/station/station";
    import {getSelectDict} from "@/utils/dict";
export default {
  components: {
  },
  data() {
    return {
          //字典类型筛选options
    form: {},
    rules: {
                  name: {
              rules: [{ required: true, errorMessage: "站点名称不能为空" }]
            },
                                address: {
              rules: [{ required: true, errorMessage: "详细地址不能为空" }]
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
  //彩票投注站信息详细
  this.getStationInfo(option.id);
},
  onReady() {
    this.$refs.form.setRules(this.rules)
  },
  methods: {
    /* 获取彩票投注站信息详情*/
    getStationInfo(id) {
      getStation(id).then(response => {
        this.form = response.data;
      })
    },
/* 提交*/
submit() {
  this.$refs.form.validate().then(res => {
    updateStation(this.form).then(response => {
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

  .lottery_station_edit_container {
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