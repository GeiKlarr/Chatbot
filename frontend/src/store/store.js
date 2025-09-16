import { createStore } from "vuex";

export const store = createStore({
  state() {
    return {
      user: {
        id: null,
        username: null,
        email: null,
        token: null,
        role: null
      },
    };
  },

  mutations: {
    setUser(state, payload) {
      state.user.id = payload.id;
      state.user.username = payload.username;
      state.user.email = payload.email;
      state.user.token = payload.token;
      state.user.role = payload.role;
    },
    clearUser(state) {
      state.user.id = null;
      state.user.username = null;
      state.user.email = null;
      state.user.token = null;
      state.user.role = null;
    },
  },

  getters: {
    isLoggedIn: (state) => !!state.user.token,
    getUserId: (state) => state.user.id,
    getUsername: (state) => state.user.username,
    getRole: (state) => state.user.role,
  },

  actions: {
    login({ commit }, userData) {
      commit("setUser", userData);
    },
    logout({ commit }) {
      commit("clearUser");
    },
  },
});
