<template>
  <div class="sidebar" :class="{ collapsed: isCollapsed }">
    <!-- Hamburger always visible -->
    <button class="hamburger" @click="toggleSidebar">☰</button>

    <!-- Menu items (hidden when collapsed) -->
    <ul v-if="!isCollapsed">

      <router-link v-if="role === 'ADMIN'" to="/admin" class="menu-item">
        <li>Upload PDF</li>
      </router-link>

      <router-link to="/chat" class="menu-item">
        <li>Chats</li>
      </router-link>

      <router-link to="/settings" class="menu-item">
        <li>Settings</li>
      </router-link>



      <li @click="handleLogout" class="menu-item">Logout</li>
    </ul>
  </div>
</template>

<script>
import { logout } from "../utils/auth";

export default {
  data() {
    return {
      isCollapsed: false,
      role: null,
    };
  },
  created() {
    // Get user role from localStorage (or Vuex)
    this.role = localStorage.getItem("role") || "USER"; // default role
  },
  methods: {
    toggleSidebar() {
      console.log(this.role)
      this.isCollapsed = !this.isCollapsed;
      this.$emit("sidebar-toggle", this.isCollapsed);
    },
    handleLogout() {
      logout(); // clears storage
      this.$router.push("/login");
    },
  },
};
</script>

<style scoped>
.sidebar {
  position: fixed;
  top: 0;
  left: 0;
  height: 100%;
  width: 220px;
  background-color: #2c3e50;
  color: white;
  padding: 20px 10px;
  transition: width 0.3s ease-in-out;
  z-index: 1000;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  align-items: flex-start;
}

.sidebar.collapsed {
  width: 60px;
}

.hamburger {
  font-size: 22px;
  background: none;
  border: none;
  color: white;
  cursor: pointer;
  margin-bottom: 20px;
}

.sidebar ul {
  list-style: none;
  padding: 0;
  width: 100%;
}

.sidebar ul li {
  padding: 12px 8px;
  cursor: pointer;
  border-radius: 6px;
  transition: background 0.2s;
}

.sidebar ul li:hover {
  background: rgba(255, 255, 255, 0.1);
}

.menu-item {
  display: block;
  color: white;
  text-decoration: none;
}

.menu-item.router-link-active {
  background: #34495e;
  /* highlight active page */
}

.menu-item:hover {
  background: #3b556d;
}
</style>
