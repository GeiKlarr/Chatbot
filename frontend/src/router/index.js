import { createRouter, createWebHistory } from "vue-router";
import LoginView from "../components/Login/LoginView.vue";
import ChatView from "../components/ChatView.vue";
import UserDetails from "../components/UserDetails/UserDetails.vue";
import UploadPDFView from "../components/Admin/UploadPDFView.vue";
import SignUp from "../components/SignUp/SignUp.vue";
import ChatPage from "../components/ChatPage.vue";

const routes = [
  {
    path: "/login",
    name: "Login",
    component: LoginView,
    meta: { requiresAuth: false },
  },
  {
    path: "/signup",
    name: "SignUp",
    component: SignUp,
    meta: { requiresAuth: false },
  },
  {
    path: "/chat",
    name: "Chat",
    component: ChatView,
    meta: { requiresAuth: true },
  },
  {
    path: "/settings",
    name: "UserDetails",
    component: UserDetails,
    meta: { requiresAuth: true },
  },
  {
    path: "/admin",
    name: "Admin",
    component: UploadPDFView,
    meta: { requiresAuth: true },
  },
  { path: "/chat/:id", component: ChatPage },
  {
    path: "/",
    redirect: "/login",
  },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

// ✅ Navigation Guard
router.beforeEach((to, from, next) => {
  const isAuthenticated = !!localStorage.getItem("token");

  if (to.meta.requiresAuth && !isAuthenticated) {
    // If not logged in and trying to access protected page
    next("/login");
  } else if ((to.path === "/login" || to.path === "/signup") && isAuthenticated) {
    // If logged in but trying to go to login/signup
    next("/chat"); // redirect to dashboard/chat
  } else {
    next(); // Allow navigation
  }
});

export default router;
