<template>
  <div class="d-flex vh-100">
    <!-- Sidebar -->
    <Sidebar @sidebar-toggle="handleSidebarToggle" />
    
    <!-- Chat content -->
    <div class="main-content">
      <div class="chat-wrapper">
        <!-- Chat messages -->
        <div class="chat-container">
          <!-- Messages -->
          <div class="chat-messages" ref="chatBox" :class="{ expanded: isSidebarCollapsed }">
            <div v-for="(msg, index) in messages" :key="index" :class="['message', msg.role]">
              <div class="bubble">{{ msg.content }}</div>
            </div>

            <div v-if="loading" class="message bot">
              <div class="bubble typing-indicator">
                <span></span><span></span><span></span>
              </div>
            </div>
          </div>

          <!-- Input (always at bottom) -->
          <div class="chat-input" :class="{ expanded: isSidebarCollapsed }">
            <input v-model="userInput" type="text" placeholder="Message ChatGPT..." @keyup.enter="sendMessage" :disabled="loading" />
            <button @click="sendMessage" :disabled="loading">
              {{ loading ? "..." : "Send" }}
            </button>
          </div>
        </div>

      </div>
    </div>
  </div>
</template>

<script>
import Sidebar from "../components/Sidebar.vue";
import { post } from "../utils/http";

export default {
  name: "ChatView",
  components: { Sidebar },
  data() {
    return {
      showSidebar: true,
      messages: [{ role: "bot", content: "Hello! I’m your chatbot 🤖" }],
      userInput: "",
      loading: false,
      isSidebarCollapsed: false,
    };
  },
  methods: {
    handleSidebarToggle(collapsed) {
      this.isSidebarCollapsed = collapsed;
    },
    async sendMessage() {
      if (!this.userInput.trim() || this.loading) return;

      this.messages.push({ role: "user", content: this.userInput });
      const question = this.userInput;
      this.userInput = "";
      this.scrollToBottom();

      this.loading = true;
      try {
        // ✅ Use your wrapper function
        const res = await post("/api/chatai", { message: question });
        const reply = res?.reply || res?.data?.reply || "⚠️ No reply from server";
        this.messages.push({ role: "bot", content: reply });

        console.log(this.messages, "mess")
      } catch (err) {
        this.messages.push({
          role: "bot",
          content: "⚠️ Error connecting to server",
        });
      } finally {
        this.loading = false;
        this.scrollToBottom();
      }
    },

    scrollToBottom() {
      this.$nextTick(() => {
        const box = this.$refs.chatBox;
        if (box) box.scrollTop = box.scrollHeight;
      });
    },
  },
};
</script>

<style scoped>
.main-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  transition: margin-left 0.3s ease-in-out;
}

.chat-wrapper {
  display: flex;
  flex-direction: column;
  height: 100vh;
  /* Full page height */
  width: 100vw;
  background: #f9fafb;
  font-family: "Inter", sans-serif;
  margin: 0;
  padding: 0;
}

/* Messages list */
.chat-messages {
  flex: 1;
  overflow-y: auto;
  transition: all 0.3s ease;
  background: #ecf0f1;
  padding: 20px;
  margin-left: 220px;
  /* sidebar open */
}

.chat-messages.expanded {
  margin-left: 60px;
  /* sidebar collapsed */
}

.message {
  display: flex;
  margin: 0.75rem 0;
}

.message.user {
  justify-content: flex-end;
}

.message.bot {
  justify-content: flex-start;
}

.bubble {
  max-width: 75%;
  padding: 0.9rem 1.2rem;
  border-radius: 1rem;
  line-height: 1.5;
  font-size: 0.95rem;
  word-wrap: break-word;
  white-space: pre-wrap;
  overflow-wrap: anywhere;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);
}

.user .bubble {
  background: #007bff;
  color: #fff;
  border-bottom-right-radius: 0.4rem;
}

.bot .bubble {
  background: #f3f4f6;
  color: #111827;
  border-bottom-left-radius: 0.4rem;
}

/* Typing indicator */
.typing-indicator {
  display: flex;
  align-items: center;
  gap: 0.3rem;
}

.typing-indicator span {
  display: block;
  width: 6px;
  height: 6px;
  background: #555;
  border-radius: 50%;
  animation: bounce 1.2s infinite;
}

.typing-indicator span:nth-child(1) {
  animation-delay: 0s;
}

.typing-indicator span:nth-child(2) {
  animation-delay: 0.2s;
}

.typing-indicator span:nth-child(3) {
  animation-delay: 0.4s;
}

@keyframes bounce {

  0%,
  80%,
  100% {
    transform: scale(0.6);
    opacity: 0.4;
  }

  40% {
    transform: scale(1);
    opacity: 1;
  }
}

/* Input bar */

.chat-container {
  display: flex;
  flex-direction: column;
  height: 100vh;
  /* Full screen height */
}

/* Input bar */
.chat-input {
  display: flex;
  padding: 0.75rem;
  background: #f4f4f4;
  border-top: 1px solid #ddd;
  transition: margin-left 0.3s ease;
  margin-left: 220px;
  /* sidebar open */
}

.chat-input.expanded {
  margin-left: 60px;
  /* sidebar collapsed */
}

.chat-input input {
  flex: 1;
  padding: 0.5rem;
  border: 1px solid #ccc;
  border-radius: 6px;
}

.chat-input input:focus {
  outline: none;
  border-color: #007bff;
  background: #fff;
}

.chat-input input:disabled {
  background: #f3f4f6;
  cursor: not-allowed;
}

.chat-input button {
  margin-left: 0.5rem;
  padding: 0.5rem 1rem;
  border: none;
  background: #333;
  color: white;
  border-radius: 6px;
  cursor: pointer;
}

.chat-input button:disabled {
  background: #9ca3af;
  cursor: not-allowed;
}

.chat-input button:hover:not(:disabled) {
  background: #0056b3;
}
</style>
