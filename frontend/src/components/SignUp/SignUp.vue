<template>
  <div class="d-flex vh-100 justify-content-center align-items-center">
    <div class="signup-card p-4 shadow rounded">
      <h3 class="mb-3 text-center">🔑 Sign Up</h3>

      <form @submit.prevent="handleSignup">
        <!-- Username -->
        <div class="mb-3">
          <label class="form-label">Username</label>
          <input
            type="text"
            v-model="form.username"
            class="form-control"
            placeholder="Enter your username"
            required
          />
        </div>

        <!-- Email -->
        <div class="mb-3">
          <label class="form-label">Email</label>
          <input
            type="email"
            v-model="form.email"
            class="form-control"
            placeholder="Enter your email"
            required
          />
        </div>

        <!-- Password -->
        <div class="mb-3">
          <label class="form-label">Password</label>
          <input
            type="password"
            v-model="form.password"
            class="form-control"
            placeholder="Enter your password"
            required
          />
          <small  v-if="form.password && !isPasswordValid" class="text-danger small">
            Must contain at least 8 characters, 1 uppercase, 1 number, and 1 symbol.
          </small>
          <div v-if="form.password && !isPasswordValid" class="text-danger small">
            ❌ Weak password
          </div>
          <div v-else-if="form.password" class="text-success small">
            ✅ Strong password
          </div>
        </div>

        <!-- Confirm Password -->
        <div class="mb-3">
          <label class="form-label">Confirm Password</label>
          <input
            type="password"
            v-model="form.confirmPassword"
            class="form-control"
            placeholder="Re-enter your password"
            required
          />
          <div
            v-if="form.confirmPassword && !passwordsMatch"
            class="text-danger small"
          >
            ❌ Passwords do not match
          </div>
          <div
            v-else-if="form.confirmPassword && passwordsMatch"
            class="text-success small"
          >
            ✅ Passwords match
          </div>
        </div>

        <button
          type="submit"
          class="btn btn-primary w-100"
          :disabled="loading || !canSubmit"
        >
          {{ loading ? "Signing up..." : "Sign Up" }}
        </button>
      </form>

      <!-- Status message -->
      <div
        v-if="message"
        class="alert mt-3"
        :class="{ 'alert-success': success, 'alert-danger': !success }"
      >
        {{ message }}
      </div>

      <p class="mt-3 text-center">
        Already have an account?
        <router-link to="/login">Login</router-link>
      </p>
    </div>
  </div>
</template>

<script>
import { post } from "../../utils/http";

export default {
  name: "Signup",
  data() {
    return {
      form: {
        username: "",
        email: "",
        password: "",
        confirmPassword: "",
      },
      message: "",
      success: false,
      loading: false,
    };
  },
  computed: {
    isPasswordValid() {
      const regex =
        /^(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>\/?]).{8,}$/;
      return regex.test(this.form.password);
    },
    passwordsMatch() {
      return this.form.password === this.form.confirmPassword;
    },
    canSubmit() {
      return this.isPasswordValid && this.passwordsMatch && this.form.username && this.form.email;
    },
  },
  methods: {
    async handleSignup() {
      this.loading = true;
      this.message = "";

      try {
        const payload = {
          username: this.form.username,
          email: this.form.email,
          password: this.form.password,
        };

        const res = await post("/auth/signup", payload);

        this.success = true;
        this.message = "✅ Account created successfully! Redirecting...";

        // Store token and user info
        localStorage.setItem("token", res.data.token);
        localStorage.setItem("username", res.data.username);
        localStorage.setItem("role", res.data.role);

        // Redirect after signup
        setTimeout(() => this.$router.push("/login"), 1000);
      } catch (err) {
        this.success = false;
        this.message =
          err.response?.data || "❌ Something went wrong. Please try again.";
      } finally {
        this.loading = false;
      }
    },
  },
};
</script>

<style scoped>
.signup-card {
  width: 400px;
  background: white;
}
</style>
