import VueRouter from 'vue-router'

//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import studentList from '../pages/student/list'
import studentDetail from '../pages/student/detail'
import studentAdd from '../pages/student/add'
import universityInformationList from '../pages/universityInformation/list'
import universityInformationDetail from '../pages/universityInformation/detail'
import universityInformationAdd from '../pages/universityInformation/add'
import provinceList from '../pages/province/list'
import provinceDetail from '../pages/province/detail'
import provinceAdd from '../pages/province/add'
import professionalInformationList from '../pages/professionalInformation/list'
import professionalInformationDetail from '../pages/professionalInformation/detail'
import professionalInformationAdd from '../pages/professionalInformation/add'
import collegeApplicationList from '../pages/collegeApplication/list'
import collegeApplicationDetail from '../pages/collegeApplication/detail'
import collegeApplicationAdd from '../pages/collegeApplication/add'
import admissionResultsList from '../pages/myadmissionResults/list'
import admissionResultsDetail from '../pages/myadmissionResults/detail'
import admissionResultsAdd from '../pages/myadmissionResults/add'
import professionalRegistrationList from '../pages/professionalRegistration/list'
import professionalRegistrationDetail from '../pages/professionalRegistration/detail'
import professionalRegistrationAdd from '../pages/professionalRegistration/add'
import resultsInformationList from '../pages/resultsInformation/list'
import resultsInformationDetail from '../pages/resultsInformation/detail'
import resultsInformationAdd from '../pages/resultsInformation/add'
import aboutusList from '../pages/aboutus/list'
import aboutusDetail from '../pages/aboutus/detail'
import aboutusAdd from '../pages/aboutus/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'student',
					component: studentList
				},
				{
					path: 'studentDetail',
					component: studentDetail
				},
				{
					path: 'studentAdd',
					component: studentAdd
				},
				{
					path: 'universityInformation',
					component: universityInformationList
				},
				{
					path: 'universityInformationDetail',
					component: universityInformationDetail
				},
				{
					path: 'universityInformationAdd',
					component: universityInformationAdd
				},
				{
					path: 'province',
					component: provinceList
				},
				{
					path: 'provinceDetail',
					component: provinceDetail
				},
				{
					path: 'provinceAdd',
					component: provinceAdd
				},
				{
					path: 'professionalInformation',
					component: professionalInformationList
				},
				{
					path: 'professionalInformationDetail',
					component: professionalInformationDetail
				},
				{
					path: 'professionalInformationAdd',
					component: professionalInformationAdd
				},
				{
					path: 'collegeApplication',
					component: collegeApplicationList
				},
				{
					path: 'collegeApplicationDetail',
					component: collegeApplicationDetail
				},
				{
					path: 'collegeApplicationAdd',
					component: collegeApplicationAdd
				},
				{
					path: 'admissionResults',
					component: admissionResultsList
				},
				{
					path: 'admissionResultsDetail',
					component: admissionResultsDetail
				},
				{
					path: 'admissionResultsAdd',
					component: admissionResultsAdd
				},
				{
					path: 'professionalRegistration',
					component: professionalRegistrationList
				},
				{
					path: 'professionalRegistrationDetail',
					component: professionalRegistrationDetail
				},
				{
					path: 'professionalRegistrationAdd',
					component: professionalRegistrationAdd
				},
				{
					path: 'resultsInformation',
					component: resultsInformationList
				},
				{
					path: 'resultsInformationDetail',
					component: resultsInformationDetail
				},
				{
					path: 'resultsInformationAdd',
					component: resultsInformationAdd
				},
				{
					path: 'aboutus',
					component: aboutusList
				},
				{
					path: 'aboutusDetail',
					component: aboutusDetail
				},
				{
					path: 'aboutusAdd',
					component: aboutusAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
