<template>
  <div class="d-flex align-items-center justify-content-center vh-100 bg-light">
    <div class="card shadow p-4" style="width: 100%; max-width: 400px;">
      <h3 class="text-center mb-3">Login</h3>

      <form @submit.prevent="handleLogin">
        <!-- Username -->
        <div class="mb-3">
          <label class="form-label">Username</label>
          <input v-model="username" type="text" class="form-control" placeholder="Enter username" required />
        </div>

        <!-- Password -->
        <div class="mb-3">
          <label class="form-label">Password</label>
          <input v-model="password" type="password" class="form-control" placeholder="Enter password" required />
        </div>

        <!-- Button -->
        <button type="submit" class="btn btn-primary w-100" :disabled="loading">
          {{ loading ? "Logging in..." : "Login" }}
        </button>
      </form>
      <p class="mt-3 text-center">
        Didn't have an account yet?
        <router-link to="/signup">Signup</router-link>
      </p>

      <!-- Error -->
      <div v-if="error" class="alert alert-danger mt-3">
        {{ error }}
      </div>
    </div>
  </div>
</template>

<script>
import { post } from "../../utils/http";


export default {
  name: "LoginView",
  data() {
    return {
      username: "",
      password: "",
      loading: false,
      error: "",
    };
  },
  methods: {
    async handleLogin() {
      this.loading = true;
      this.error = "";

      try {
        const res = await post("/auth/login", {
          username: this.username,
          password: this.password,
        });

        if (res.data.token) {
          // ✅ Save JWT
          localStorage.setItem("token", res.data.token);
          localStorage.setItem("username", res.data.username);
          localStorage.setItem("role", res.data.role);

          console.log(res.data)
          this.$store.dispatch("login", {
            id: res.data.id,
            username: res.data.username,
            email: res.data.email,
            token: res.data.token,
            role: res.data.role
          });

          if (res.data.role === 'ADMIN') {
            this.$router.push("/admin");
          } else {
            this.$router.push("/chat");
          }
        } else {
          this.error = res.error || "Invalid login response";
        }
      } catch (err) {
        this.error = "Invalid username or password";
      } finally {
        this.loading = false;
      }
    },
  },
};
</script>
