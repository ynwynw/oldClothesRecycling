import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
    import news from '@/views/modules/news/list'
    import huishouzixun from '@/views/modules/huishouzixun/list'
    import quxiaohuishou from '@/views/modules/quxiaohuishou/list'
    import xiaoxitongzhi from '@/views/modules/xiaoxitongzhi/list'
    import jifenlipin from '@/views/modules/jifenlipin/list'
    import huishoudizhi from '@/views/modules/huishoudizhi/list'
    import storeup from '@/views/modules/storeup/list'
    import huishouyuan from '@/views/modules/huishouyuan/list'
    import lipinleixing from '@/views/modules/lipinleixing/list'
    import jiuwuhuishou from '@/views/modules/jiuwuhuishou/list'
    import huishouyuyue from '@/views/modules/huishouyuyue/list'
    import yonghu from '@/views/modules/yonghu/list'
    import chat from '@/views/modules/chat/list'
    import lipinduihuan from '@/views/modules/lipinduihuan/list'
    import huishoujilu from '@/views/modules/huishoujilu/list'
    import jiuwuleixing from '@/views/modules/jiuwuleixing/list'
    import messages from '@/views/modules/messages/list'
    import config from '@/views/modules/config/list'
    import newstype from '@/views/modules/newstype/list'


//2.配置路由   注意：名字
export const routes = [{
    path: '/',
    name: '系统首页',
    component: Index,
    children: [{
      // 这里不设置值，是把main作为默认页面
      path: '/',
      name: '系统首页',
      component: Home,
      meta: {icon:'', title:'center', affix: true}
    }, {
      path: '/updatePassword',
      name: '修改密码',
      component: UpdatePassword,
      meta: {icon:'', title:'updatePassword'}
    }, {
      path: '/pay',
      name: '支付',
      component: pay,
      meta: {icon:'', title:'pay'}
    }, {
      path: '/center',
      name: '个人信息',
      component: center,
      meta: {icon:'', title:'center'}
    }
      ,{
	path: '/news',
        name: '公告信息',
        component: news
      }
      ,{
	path: '/huishouzixun',
        name: '回收咨询',
        component: huishouzixun
      }
      ,{
	path: '/quxiaohuishou',
        name: '取消回收',
        component: quxiaohuishou
      }
      ,{
	path: '/xiaoxitongzhi',
        name: '消息通知',
        component: xiaoxitongzhi
      }
      ,{
	path: '/jifenlipin',
        name: '积分礼品',
        component: jifenlipin
      }
      ,{
	path: '/huishoudizhi',
        name: '回收地址',
        component: huishoudizhi
      }
      ,{
	path: '/storeup',
        name: '我的收藏',
        component: storeup
      }
      ,{
	path: '/huishouyuan',
        name: '回收员',
        component: huishouyuan
      }
      ,{
	path: '/lipinleixing',
        name: '礼品类型',
        component: lipinleixing
      }
      ,{
	path: '/jiuwuhuishou',
        name: '旧物回收',
        component: jiuwuhuishou
      }
      ,{
	path: '/huishouyuyue',
        name: '回收预约',
        component: huishouyuyue
      }
      ,{
	path: '/yonghu',
        name: '用户',
        component: yonghu
      }
      ,{
	path: '/chat',
        name: '在线客服',
        component: chat
      }
      ,{
	path: '/lipinduihuan',
        name: '礼品兑换',
        component: lipinduihuan
      }
      ,{
	path: '/huishoujilu',
        name: '回收记录',
        component: huishoujilu
      }
      ,{
	path: '/jiuwuleixing',
        name: '旧物类型',
        component: jiuwuleixing
      }
      ,{
	path: '/messages',
        name: '留言板管理',
        component: messages
      }
      ,{
	path: '/config',
        name: '轮播图管理',
        component: config
      }
      ,{
	path: '/newstype',
        name: '公告信息分类',
        component: newstype
      }
    ]
  },
  {
    path: '/login',
    name: 'login',
    component: Login,
    meta: {icon:'', title:'login'}
  },
  {
    path: '/register',
    name: 'register',
    component: register,
    meta: {icon:'', title:'register'}
  },
  {
    path: '*',
    component: NotFound
  }
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
  mode: 'hash',
  /*hash模式改为history*/
  routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
   return originalPush.call(this, location).catch(err => err)
}
export default router;
