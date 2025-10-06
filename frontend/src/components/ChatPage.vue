<template>
  <div class="chat-container">
    <div class="messages">
      <div
        v-for="msg in messages"
        :key="msg.id"
        :class="['message', msg.sender.toLowerCase()]"
      >
        <strong>{{ msg.sender }}:</strong> {{ msg.content }}
      </div>
    </div>

    <div class="input-area">
      <input
        v-model="userMessage"
        @keyup.enter="sendMessage"
        placeholder="Type your message..."
      />
      <button @click="sendMessage">Send</button>
    </div>
  </div>
</template>

<script>
import { get, post } from "../utils/http";

export default {
  data() {
    return {
      conversationId: null,
      messages: [],
      userMessage: "",
    };
  },
  async created() {
    this.conversationId = this.$route.params.id;
    await this.fetchMessages();
  },
  methods: {
    async fetchMessages() {
      try {
        const res = await get(`/api/chats/${this.conversationId}/messages`);
        this.messages = res;
      } catch (err) {
        console.error("Error fetching messages", err);
      }
    },
    async sendMessage() {
      if (!this.userMessage.trim()) return;

      try {
        const res = await post(
          `/api/chats/${this.conversationId}/send`,
          { message: this.userMessage }
        );

        // push both messages without reloading
        this.messages.push({
          sender: "USER",
          content: res.userMessage,
          createdAt: res.createdAt,
        });
        this.messages.push({
          sender: "AI",
          content: res.aiResponse,
          createdAt: res.createdAt,
        });

        this.userMessage = "";
      } catch (err) {
        console.error("Error sending message", err);
      }
    },
  },
};
</script>

<style scoped>
.chat-container {
  display: flex;
  flex-direction: column;
  height: 100vh;
  padding: 10px;
}

.messages {
  flex: 1;
  overflow-y: auto;
  margin-bottom: 10px;
}

.message {
  margin: 5px 0;
  padding: 8px;
  border-radius: 6px;
}

.message.user {
  background: #3498db;
  color: white;
  align-self: flex-end;
}

.message.ai {
  background: #ecf0f1;
  color: black;
  align-self: flex-start;
}

.input-area {
  display: flex;
  gap: 10px;
}

input {
  flex: 1;
  padding: 8px;
}
</style>
