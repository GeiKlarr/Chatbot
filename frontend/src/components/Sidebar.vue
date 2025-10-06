<template>
  <div class="sidebar" :class="{ collapsed: isCollapsed }">
    <button class="hamburger" @click="toggleSidebar">☰</button>

    <ul v-if="!isCollapsed">
      <!-- <button @click="startConversation">➕ Start Conversation</button> -->

      <li @click="startConversation">Start Conversation</li>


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
import { post } from "../utils/http";

export default {
  data() {
    return {
      isCollapsed: false,
      role: null,
    };
  },
  created() {
    this.role = localStorage.getItem("role") || "USER";
  },
  methods: {
    toggleSidebar() {
      this.isCollapsed = !this.isCollapsed;
      this.$emit("sidebar-toggle", this.isCollapsed);
    },
    handleLogout() {
      logout();
      this.$router.push("/login");
    },
    async startConversation() {
      try {
        console.log("terer")
        const userId = this.$store.getters.getUserId;
        // Check if user id has any conversation

        // if none create first convo
        console.log(userId)
        // Create conversation


        // const res = await post(`/api/conversations/start/${userId}`);
        // const conversationId = res.data.id; // ✅ must use res.data
        // this.$router.push(`/chat/${conversationId}`);
      } catch (err) {
        console.error("Failed to start conversation", err);
      }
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
