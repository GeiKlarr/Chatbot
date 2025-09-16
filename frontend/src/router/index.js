import { createRouter, createWebHistory } from "vue-router";
import LoginView from "../components/Login/LoginView.vue";
import ChatView from "../components/ChatView.vue";
import UserDetails from "../components/UserDetails/UserDetails.vue";
import UploadPDFView from "../components/Admin/UploadPDFView.vue";
const routes = [
  {
    path: "/login",
    name: "Login",
    component: LoginView,
  },
  {
    path: "/chat",
    name: "Chat",
    component: ChatView,
  },
  {
    path: "/settings",
    name: "UserDetails",
    component: UserDetails,
  },
    {
    path: "/admin",
    name: "Admin",
    component: UploadPDFView,
  },
  {
    path: "/",
    redirect: "/login",
  },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

export default router;
