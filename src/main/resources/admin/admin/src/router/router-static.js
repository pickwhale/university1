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
    import aboutus from '@/views/modules/aboutus/list'
    import student from '@/views/modules/student/list'
    import professionalInformation from '@/views/modules/professionalInformation/list'
    import province from '@/views/modules/province/list'
    import storeup from '@/views/modules/storeup/list'
    import universityInformation from '@/views/modules/universityInformation/list'
    import admissionResults from '@/views/modules/admissionResults/list'
    import systemintro from '@/views/modules/systemintro/list'
    import collegeApplication from '@/views/modules/collegeApplication/list'
    import resultsInformation from '@/views/modules/resultsInformation/list'
    import chat from '@/views/modules/chat/list'
    import config from '@/views/modules/config/list'
    import professionalRegistration from '@/views/modules/professionalRegistration/list'


//2.配置路由   注意：名字
const routes = [{
    path: '/index',
    name: '系统首页',
    component: Index,
    children: [{
      // 这里不设置值，是把main作为默认页面
      path: '/',
      name: '系统首页',
      component: Home,
      meta: {icon:'', title:'center'}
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
	path: '/aboutus',
        name: '关于我们',
        component: aboutus
      }
      ,{
	path: '/student',
        name: '学生',
        component: student
      }
      ,{
	path: '/professionalInformation',
        name: '专业信息',
        component: professionalInformation
      }
      ,{
	path: '/province',
        name: '所在省份',
        component: province
      }
      ,{
	path: '/storeup',
        name: '我的收藏管理',
        component: storeup
      }
      ,{
	path: '/universityInformation',
        name: '院校信息',
        component: universityInformation
      }
      ,{
	path: '/admissionResults',
        name: '录取结果',
        component: admissionResults
      }
      ,{
	path: '/systemintro',
        name: '系统简介',
        component: systemintro
      }
      ,{
	path: '/collegeApplication',
        name: '院校报名',
        component: collegeApplication
      }
      ,{
	path: '/resultsInformation',
        name: '成绩信息',
        component: resultsInformation
      }
      ,{
	path: '/chat',
        name: '在线留言',
        component: chat
      }
      ,{
	path: '/config',
        name: '轮播图管理',
        component: config
      }
      ,{
	path: '/professionalRegistration',
        name: '专业报名',
        component: professionalRegistration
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
    path: '/',
    name: '系统首页',
    redirect: '/index'
  }, /*默认跳转路由*/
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
