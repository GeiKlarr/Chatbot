<template>
  <div class="d-flex vh-100">
    <!-- Sidebar -->
    <Sidebar @sidebar-toggle="handleSidebarToggle" />

    <!-- Main Content -->
    <div class="main-content">
      <div class="user-details-wrapper" :class="{ expanded: isSidebarCollapsed }">
        <h2 class="title">👤 User Details</h2>

        <div v-if="details" class="details-card">
          <table class="details-table">
            <tbody>
              <tr>
                <th>First Name</th>
                <td>{{ details.firstName }}</td>
              </tr>
              <tr>
                <th>Middle Name</th>
                <td>{{ details.middleName }}</td>
              </tr>
              <tr>
                <th>Last Name</th>
                <td>{{ details.lastName }}</td>
              </tr>
              <tr>
                <th>Email</th>
                <td>{{ details.email }}</td>
              </tr>
              <tr>
                <th>Student/Teacher ID</th>
                <td>{{ details.studentId || details.teacherId }}</td>
              </tr>
              <tr>
                <th>Year Level</th>
                <td>{{ details.yearLevel }}</td>
              </tr>
              <tr>
                <th>Course</th>
                <td>{{ details.course }}</td>
              </tr>
              <tr>
                <th>Section</th>
                <td>{{ details.section }}</td>
              </tr>
              <tr>
                <th>Age</th>
                <td>{{ details.age }}</td>
              </tr>
              <tr>
                <th>Created</th>
                <td>{{ details.createdAt }}</td>
              </tr>
            </tbody>
          </table>

          <!-- Action Buttons -->
          <div class="actions">
            <div>
              <button @click="showModal = true" class="btn btn-primary">Edit</button>

              <Modal :visible="showModal" title="Edit User Details" @close="showModal = false" @confirm="handleSave">
                <form class="form-grid">
                  <!-- First row -->
                  <div class="form-group">
                    <label>First Name:</label>
                    <input v-model="details.firstName" class="form-control" />
                  </div>

                  <div class="form-group">
                    <label>Middle Name:</label>
                    <input v-model="details.middleName" class="form-control" />
                  </div>

                  <div class="form-group">
                    <label>Last Name:</label>
                    <input v-model="details.lastName" class="form-control" />
                  </div>

                  <div class="form-group">
                    <label>Student/Teacher ID:</label>
                    <div class="id-fields">
                      <input v-model="details.studentId" placeholder="Student ID" class="form-control" />
                      <input v-model="details.teacherId" placeholder="Teacher ID" class="form-control" />
                    </div>
                  </div>

                  <div class="form-group">
                    <label>Year Level:</label>
                    <input v-model="details.yearLevel" class="form-control" />
                  </div>

                  <div class="form-group">
                    <label>Course:</label>
                    <input v-model="details.course" class="form-control" />
                  </div>

                  <div class="form-group">
                    <label>Section:</label>
                    <input v-model="details.section" class="form-control" />
                  </div>

                  <div class="form-group">
                    <label>Age:</label>
                    <input v-model="details.age" type="number" class="form-control" />
                  </div>

                </form>
              </Modal>


            </div>
          </div>
        </div>

        <div v-else>
          <p>⏳ Loading user details...</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { get, put } from "../../utils/http";
import Sidebar from "../Sidebar.vue";
import Modal from "../Modal.vue";

export default {
  name: "UserDetails",
  components: { Sidebar, Modal },
  data() {
    return {
      details: null,
      isSidebarCollapsed: false, // ✅ sidebar state
      showModal: false,
    };
  },
  methods: {
    handleSidebarToggle(collapsed) {
      this.isSidebarCollapsed = collapsed;
    },
    async handleSave() {
      console.log("Saving details:", this.details);
      try {
        const response = await put("/user/details/edit", this.details);
        console.log(response)
        if (response.data.status === "OK") {
          alert("✅ User updated successfully!");
          this.showModal = false;
        } else {
          alert("❌ Update failed: " + response.data.message);
        }
      } catch (err) {

      }
  
      this.showModal = false;
    }
  },
  async created() {
    try {
      const userId = this.$store.getters.getUserId;
      if (!userId) {
        console.warn("⚠️ No user ID in store. Please log in first.");
        return;
      }
      const response = await get(`/user/details/${userId}`);
      this.details = response;
    } catch (error) {
      console.error("❌ Failed to load user details:", error);
    }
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

/* Adjust user details container like chat messages */
.user-details-wrapper {
  flex: 1;
  overflow-y: auto;
  transition: all 0.3s ease;
  background: #f9fafb;
  padding: 30px;
  margin-left: 220px;
  /* sidebar open */
}

.user-details-wrapper.expanded {
  margin-left: 60px;
  /* sidebar collapsed */
}

/* Card & Table styling */
.details-card {
  background: #fff;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
  max-width: 700px;
  margin: auto;
}

.details-table {
  width: 100%;
  border-collapse: collapse;
}

.details-table th {
  text-align: left;
  padding: 10px;
  width: 40%;
  background: #f8f9fa;
  font-weight: bold;
}

.details-table td {
  padding: 10px;
  border-bottom: 1px solid #eee;
}

.actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
  gap: 10px;
}

.btn {
  padding: 8px 16px;
  border-radius: 8px;
  border: none;
  cursor: pointer;
  font-weight: bold;
}

.edit-btn {
  background-color: #007bff;
  color: white;
}

.delete-btn {
  background-color: #dc3545;
  color: white;
}
</style>
