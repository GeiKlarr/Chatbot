<template>
  <div class="d-flex vh-100">
    <!-- Sidebar -->
    <Sidebar @sidebar-toggle="handleSidebarToggle" />

    <!-- Main Content -->
    <div class="main-content" :class="{ expanded: isSidebarCollapsed }">
      <div class="upload-container">
        <h3>📄 Upload PDF</h3>

        <!-- Drag & Drop Area -->
        <div
          class="drop-zone"
          :class="{ 'drag-over': isDragOver }"
          @dragover.prevent="handleDragOver"
          @dragleave.prevent="handleDragLeave"
          @drop.prevent="handleDrop"
        >
          <p>Drag and drop your PDF here</p>
          <p>or</p>
          <button class="btn btn-primary" @click="selectFile">Select File</button>
          <input
            type="file"
            ref="fileInput"
            accept="application/pdf"
            style="display: none"
            @change="handleFileChange"
          />
        </div>

        <!-- Selected File Preview -->
        <div v-if="file" class="file-info mt-3">
          <strong>Selected File:</strong> {{ file.name }}
          <button class="btn btn-success btn-sm ms-2" @click="uploadFile">Upload</button>
        </div>

        <!-- Upload Status -->
        <div v-if="uploading" class="mt-2">
          Uploading... {{ progress }}%
        </div>
        <div v-if="message" class="mt-2 alert alert-info">{{ message }}</div>
      </div>
    </div>
  </div>
</template>

<script>
import Sidebar from "../Sidebar.vue";
import { post } from "../../utils/http";

export default {
  name: "UploadPDF",
  components: { Sidebar },
  data() {
    return {
      file: null,
      isDragOver: false,
      uploading: false,
      progress: 0,
      message: "",
      isSidebarCollapsed: false,
    };
  },
  methods: {
    handleSidebarToggle(collapsed) {
      this.isSidebarCollapsed = collapsed;
    },
    selectFile() {
      this.$refs.fileInput.click();
    },
    handleFileChange(event) {
      const selected = event.target.files[0];
      if (selected && selected.type === "application/pdf") {
        this.file = selected;
        this.message = "";
      } else {
        this.message = "Please select a PDF file.";
      }
    },
    handleDragOver() {
      this.isDragOver = true;
    },
    handleDragLeave() {
      this.isDragOver = false;
    },
    handleDrop(event) {
      this.isDragOver = false;
      const dropped = event.dataTransfer.files[0];
      if (dropped && dropped.type === "application/pdf") {
        this.file = dropped;
        this.message = "";
      } else {
        this.message = "Only PDF files are allowed.";
      }
    },
    async uploadFile() {
      if (!this.file) return;
      this.uploading = true;
      this.progress = 0;

      try {
        const formData = new FormData();
        formData.append("pdf", this.file);

        const res = await post("/pdf/upload", formData); // backend endpoint
        this.message = res.message || "File uploaded successfully!";
        this.file = null;
      } catch (err) {
        console.error(err);
        this.message = "Failed to upload file.";
      } finally {
        this.uploading = false;
      }
    },
  },
};
</script>

<style scoped>
.main-content {
  flex: 1;
  display: flex;             /* enable flex centering */
  align-items: center;       /* vertical centering */
  justify-content: center;   /* horizontal centering */
  padding: 100px;
  transition: margin-left 0.3s ease-in-out;
  overflow-y: auto;
}

.main-content.expanded {
  margin-left: 60px; /* sidebar collapsed */
}

.upload-container {
  width: 100%;
  max-width: 500px;
  text-align: center;
}

.drop-zone {
  border: 2px dashed #007bff;
  border-radius: 10px;
  padding: 40px;
  cursor: pointer;
  transition: background 0.2s;
}

.drop-zone.drag-over {
  background: #e0f0ff;
}

.drop-zone p {
  margin: 0;
  font-weight: 500;
}

.file-info {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
}
</style>
