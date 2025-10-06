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
        <div v-if="message" class="mt-2 alert alert-info">{{ message }}</div>
      </div>

      <!-- PDF Contents Table -->
      <div class="mt-5">
        <h4 class="mb-3">📑 Uploaded Documents</h4>
        <div class="table-responsive shadow-sm rounded">
          <table class="table table-striped table-hover align-middle">
            <thead class="table-dark">
              <tr>
                <th>#</th>
                <th>Title</th>
                <th>Created By</th>
                <th>Created At</th>
                <th>Preview</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="(pdf, index) in pdfList" :key="pdf.id">
                <td>{{ index + 1 }}</td>
                <td>{{ pdf.title }}</td>
                <td>{{ pdf.createdBy }}</td>
                <td>{{ formatDate(pdf.createdAt) }}</td>
                <td>
                  <button class="btn btn-sm btn-outline-info" @click="previewContent(pdf)">
                    View
                  </button>
                </td>
              </tr>
              <tr v-if="pdfList.length === 0">
                <td colspan="5" class="text-center text-muted">No PDFs uploaded yet</td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>

      <!-- Modal for Preview -->
      <div
        class="modal fade"
        id="previewModal"
        tabindex="-1"
        aria-hidden="true"
        ref="previewModal"
      >
        <div class="modal-dialog modal-lg modal-dialog-centered">
          <div class="modal-content">
            <div class="modal-header">
              <h5 class="modal-title">{{ selectedPdf?.title }}</h5>
              <button
                type="button"
                class="btn-close"
                data-bs-dismiss="modal"
                aria-label="Close"
              ></button>
            </div>
            <div class="modal-body" style="white-space: pre-line; max-height: 400px; overflow-y: auto;">
              {{ selectedPdf?.content }}
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import Sidebar from "../Sidebar.vue";
import { post, get } from "../../utils/http";
import { Modal } from "bootstrap";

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
      pdfList: [],
      selectedPdf: null,
      previewModalInstance: null,
    };
  },
  mounted() {
    this.fetchPdfList();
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
        formData.append("file", this.file);
        formData.append("createdBy", localStorage.getItem("username") || "system");

        const res = await post("/api/pdf/upload", formData, {
          headers: {
            "Content-Type": "multipart/form-data",
            Authorization: `Bearer ${localStorage.getItem("token")}`,
          },
          onUploadProgress: (progressEvent) => {
            this.progress = Math.round(
              (progressEvent.loaded * 100) / progressEvent.total
            );
          },
        });

        this.message = res.data.message || "✅ File uploaded successfully!";
        this.file = null;

        this.fetchPdfList(); // refresh table
      } catch (err) {
        console.error(err);
        this.message = "❌ Failed to upload file.";
      } finally {
        this.uploading = false;
      }
    },
    async fetchPdfList() {
      try {
        const res = await get("/api/pdf/all", {
          headers: { Authorization: `Bearer ${localStorage.getItem("token")}` },
        });
        this.pdfList = res || [];
      } catch (err) {
        console.error("Error fetching PDFs:", err);
      }
    },
    previewContent(pdf) {
      this.selectedPdf = pdf;
      if (!this.previewModalInstance) {
        this.previewModalInstance = new Modal(this.$refs.previewModal);
      }
      this.previewModalInstance.show();
    },
    formatDate(dateStr) {
      if (!dateStr) return "";
      const d = new Date(dateStr);
      return d.toLocaleString();
    },
  },
};
</script>

<style scoped>
.main-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 40px;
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
