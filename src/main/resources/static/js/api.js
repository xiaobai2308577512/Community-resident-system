/**
 * 统一请求封装：附带 JWT，解析 { code, message, data }
 */
async function apiFetch(path, options = {}) {
  const headers = { ...(options.headers || {}) };
  if (options.body && typeof options.body === "string" && !headers["Content-Type"]) {
    headers["Content-Type"] = "application/json";
  }
  const token = sessionStorage.getItem("token");
  if (token) {
    headers["Authorization"] = "Bearer " + token;
  }
  const res = await fetch(path, { ...options, headers });
  const ct = res.headers.get("content-type") || "";
  if (ct.includes("application/json")) {
    const json = await res.json();
    if (res.status === 401 || json.code === 401) {
      sessionStorage.clear();
      location.href = "/index.html";
      throw new Error("未登录");
    }
    if (json.code !== 0) {
      throw new Error(json.message || "请求失败");
    }
    return json.data;
  }
  if (!res.ok) {
    throw new Error("HTTP " + res.status);
  }
  return res;
}

function role() {
  return sessionStorage.getItem("role") || "";
}

function isSuperAdmin() {
  return role() === "SUPER_ADMIN";
}

function isCommunityAdmin() {
  return role() === "COMMUNITY_ADMIN" || isSuperAdmin();
}

function canManageResidentsDelete() {
  return isCommunityAdmin();
}

function canManageHouseWrite() {
  return isCommunityAdmin();
}

function canManageAnnouncementsWrite() {
  return isCommunityAdmin();
}

function canManageConvenienceAdmin() {
  return isCommunityAdmin();
}

function canManageActivityWrite() {
  return isCommunityAdmin();
}

function canManageEpidemicDelete() {
  return isCommunityAdmin();
}

function canManageFamilyDelete() {
  return isCommunityAdmin();
}

/** CSV 导出（非 JSON 响应） */
async function apiDownloadBlob(path, filename) {
  const headers = {};
  const token = sessionStorage.getItem("token");
  if (token) {
    headers["Authorization"] = "Bearer " + token;
  }
  const res = await fetch(path, { headers });
  if (res.status === 401) {
    sessionStorage.clear();
    location.href = "/index.html";
    return;
  }
  if (!res.ok) {
    throw new Error("导出失败");
  }
  const blob = await res.blob();
  const a = document.createElement("a");
  a.href = URL.createObjectURL(blob);
  a.download = filename;
  a.click();
  URL.revokeObjectURL(a.href);
}
