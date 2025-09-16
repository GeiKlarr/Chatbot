<template>
  <div v-if="visible" class="modal-overlay" @click.self="close">
    <div class="modal-content animate-fadeIn">
      <!-- Header -->
      <div class="modal-header">
        <h3 class="modal-title">{{ title }}</h3>
        <button class="close-btn" @click="close">&times;</button>
      </div>

      <!-- Body -->
      <div class="modal-body">
        <slot />
      </div>

      <!-- Footer -->
      <div class="modal-footer">
        <button
          v-if="showCancel"
          class="btn btn-cancel"
          @click="close"
        >
          Cancel
        </button>
        <button
          v-if="showConfirm"
          class="btn btn-confirm"
          @click="$emit('confirm')"
        >
          Confirm
        </button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: "Modal",
  props: {
    visible: { type: Boolean, required: true },
    title: { type: String, default: "Modal" },
    showCancel: { type: Boolean, default: true },
    showConfirm: { type: Boolean, default: true },
  },
  methods: {
    close() {
      this.$emit("close");
    },
  },
};
</script>

<style scoped>
/* === Overlay === */
.modal-overlay {
  position: fixed;
  inset: 0;
  background: rgba(0,0,0,0.6);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 2000;
  backdrop-filter: blur(3px); /* subtle glass effect */
}

/* === Modal Content === */
.modal-content {
  background: #fff;
  padding: 24px;
  border-radius: 12px;
  max-width: 600px;
  width: 90%;
  box-shadow: 0 8px 30px rgba(0,0,0,0.2);
  animation: slideUp 0.3s ease-out;
}

/* Animation */
@keyframes slideUp {
  from {
    transform: translateY(30px);
    opacity: 0;
  }
  to {
    transform: translateY(0);
    opacity: 1;
  }
}

/* === Header === */
.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-bottom: 1px solid #eee;
  padding-bottom: 10px;
}
.modal-title {
  margin: 0;
  font-size: 1.25rem;
  font-weight: 600;
}
.close-btn {
  background: none;
  border: none;
  font-size: 1.5rem;
  font-weight: bold;
  cursor: pointer;
  color: #555;
  transition: color 0.2s ease;
}
.close-btn:hover {
  color: #000;
}

/* === Body === */
.modal-body {
  margin-top: 15px;
  margin-bottom: 20px;
  font-size: 0.95rem;
  color: #333;
  line-height: 1.5;
}

/* === Footer === */
.modal-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
.btn {
  padding: 8px 18px;
  border-radius: 6px;
  cursor: pointer;
  font-weight: 500;
  border: none;
  transition: background 0.2s ease, transform 0.1s ease;
}
.btn:active {
  transform: scale(0.97);
}
.btn-cancel {
  background: #f1f1f1;
  color: #333;
}
.btn-cancel:hover {
  background: #e2e2e2;
}
.btn-confirm {
  background: #007bff;
  color: white;
}
.btn-confirm:hover {
  background: #0069d9;
}
</style>
