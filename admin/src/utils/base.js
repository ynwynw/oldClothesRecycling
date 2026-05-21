const base = {
  get() {
    return {
      url: 'http://localhost:8088/oldClothesRecycling/',
      name: 'oldClothesRecycling',
      // 退出到首页链接
      indexUrl: 'http://localhost:8088/oldClothesRecycling/front/h5/index.html',
    }
  },
  getProjectName() {
    return {
      projectName: '基于微信小程序的旧物回收系统',
    }
  },
}
export default base
