(function () {
  if (!sessionStorage.getItem("token")) {
    location.href = "/index.html";
    return;
  }

  const ROLE_LABEL = {
    SUPER_ADMIN: "超级管理员",
    COMMUNITY_ADMIN: "社区管理员",
    GRID_WORKER: "网格员",
  };

  function esc(s) {
    return String(s == null ? "" : s)
      .replace(/&/g, "&amp;")
      .replace(/</g, "&lt;")
      .replace(/>/g, "&gt;")
      .replace(/"/g, "&quot;")
      .replace(/'/g, "&#39;");
  }

  document.getElementById("who").textContent =
    (sessionStorage.getItem("realName") || "") +
    " · " +
    (ROLE_LABEL[role()] || role());

  document.getElementById("logout").onclick = function () {
    sessionStorage.clear();
    location.href = "/index.html";
  };

  const tabs = [
    { id: "stat", label: "数据统计" },
    { id: "res", label: "居民档案" },
    { id: "house", label: "房屋信息" },
    { id: "ann", label: "通知公告" },
    { id: "conv", label: "便民服务" },
    { id: "act", label: "社区活动" },
    { id: "epi", label: "疫情防控" },
  ];
  if (isSuperAdmin()) {
    tabs.push({ id: "user", label: "系统用户" });
  }

  let active = "stat";
  const loaded = {};

  const nav = document.getElementById("nav");
  const main = document.getElementById("main");

  tabs.forEach(function (t) {
    const b = document.createElement("button");
    b.textContent = t.label;
    b.dataset.tab = t.id;
    if (t.id === active) {
      b.classList.add("active");
    }
    b.onclick = function () {
      switchTab(t.id);
    };
    nav.appendChild(b);
  });

  function switchTab(id) {
    active = id;
    nav.querySelectorAll("button").forEach(function (b) {
      b.classList.toggle("active", b.dataset.tab === id);
    });
    main.querySelectorAll(".panel").forEach(function (p) {
      p.classList.toggle("active", p.id === "panel-" + id);
    });
    if (!loaded[id]) {
      loaded[id] = true;
      loaders[id]();
    }
  }

  function modal(html) {
    document.getElementById("modalInner").innerHTML = html;
    document.getElementById("modal").classList.add("show");
  }
  function closeModal() {
    document.getElementById("modal").classList.remove("show");
  }
  document.getElementById("modal").onclick = function (e) {
    if (e.target.id === "modal") {
      closeModal();
    }
  };

  tabs.forEach(function (t) {
    const div = document.createElement("div");
    div.className = "panel" + (t.id === active ? " active" : "");
    div.id = "panel-" + t.id;
    main.appendChild(div);
  });

  let resPage = 0;

  const loaders = {
    res: async function () {
      const el = document.getElementById("panel-res");
      el.innerHTML =
        '<div class="card"><h2>居民查询</h2>' +
        '<form class="filters" name="resFilter" id="resFilter">' +
        '<label>姓名 <input name="name" /></label>' +
        '<label>身份证 <input name="idCard" /></label>' +
        '<label>手机 <input name="phone" /></label>' +
        '<label>性别 <select name="gender"><option value="">全部</option><option>男</option><option>女</option></select></label>' +
        '<label>楼栋 <input name="building" /></label>' +
        '<label>单元 <input name="unit" /></label>' +
        '<label>房号 <input name="roomNo" /></label>' +
        '<label>房屋ID <input name="houseId" type="number" /></label>' +
        '<label>特殊人群关键词 <input name="specialTagKeyword" placeholder="老人/低保等" /></label>' +
        '<button type="button" class="btn" id="resSearch">查询</button>' +
        '<button type="button" class="btn secondary" id="resExport">导出 CSV</button>' +
        '<button type="button" class="btn secondary" id="resAdd">新增居民</button>' +
        "</form></div>" +
        '<div class="card"><h2>查询结果</h2><div id="resTable"></div>' +
        '<p class="muted" id="resPageInfo"></p>' +
        '<button type="button" class="btn secondary" id="resPrev">上一页</button> ' +
        '<button type="button" class="btn secondary" id="resNext">下一页</button></div>';

      async function fillTable() {
        const qs = new URLSearchParams();
        qs.set("page", resPage);
        qs.set("size", 10);
        const f = document.getElementById("resFilter");
        ["name", "idCard", "phone", "gender", "building", "unit", "roomNo", "specialTagKeyword"].forEach(function (k) {
          const v = f[k].value.trim();
          if (v) {
            qs.set(k, v);
          }
        });
        if (f.houseId.value) {
          qs.set("houseId", f.houseId.value);
        }
        const data = await apiFetch("/api/residents?" + qs.toString());
        let rows = "";
        data.content.forEach(function (r) {
          rows +=
            "<tr><td>" +
            r.id +
            "</td><td>" +
            esc(r.name) +
            "</td><td>" +
            esc(r.gender) +
            "</td><td>" +
            esc(r.phone) +
            "</td><td>" +
            esc(r.specialTags) +
            "</td><td>" +
            (r.houseId || "") +
            '</td><td><button type="button" class="btn secondary btn-sm" data-edit="' +
            r.id +
            '">编辑</button> ';
          if (canManageResidentsDelete()) {
            rows += '<button type="button" class="btn danger btn-sm" data-del="' + r.id + '">删除</button> ';
          }
          rows +=
            '<button type="button" class="btn secondary btn-sm" data-fam="' +
            r.id +
            '">家庭成员</button></td></tr>';
        });
        document.getElementById("resTable").innerHTML =
          "<table><thead><tr><th>ID</th><th>姓名</th><th>性别</th><th>手机</th><th>特殊标记</th><th>房屋ID</th><th>操作</th></tr></thead><tbody>" +
          (rows || "<tr><td colspan=7 class=muted>无数据</td></tr>") +
          "</tbody></table>";
        document.getElementById("resPageInfo").textContent =
          "第 " + (data.page + 1) + " / " + Math.max(1, data.totalPages) + " 页，共 " + data.totalElements + " 条";
        el.querySelectorAll("[data-edit]").forEach(function (btn) {
          btn.onclick = function () {
            openResidentModal(+btn.dataset.edit);
          };
        });
        el.querySelectorAll("[data-del]").forEach(function (btn) {
          btn.onclick = async function () {
            if (!confirm("确定删除？")) {
              return;
            }
            await apiFetch("/api/residents/" + btn.dataset.del, { method: "DELETE" });
            fillTable();
          };
        });
        el.querySelectorAll("[data-fam]").forEach(function (btn) {
          btn.onclick = function () {
            openFamilyModal(+btn.dataset.fam);
          };
        });
      }

      document.getElementById("resSearch").onclick = function () {
        resPage = 0;
        fillTable();
      };
      document.getElementById("resPrev").onclick = function () {
        if (resPage > 0) {
          resPage--;
          fillTable();
        }
      };
      document.getElementById("resNext").onclick = function () {
        resPage++;
        fillTable();
      };
      document.getElementById("resExport").onclick = async function () {
        const f = document.getElementById("resFilter");
        const qs = new URLSearchParams();
        ["name", "idCard", "phone", "gender", "building", "unit", "roomNo", "specialTagKeyword"].forEach(function (k) {
          const v = f[k].value.trim();
          if (v) {
            qs.set(k, v);
          }
        });
        if (f.houseId.value) {
          qs.set("houseId", f.houseId.value);
        }
        await apiDownloadBlob("/api/residents/export?" + qs.toString(), "residents.csv");
      };
      document.getElementById("resAdd").onclick = function () {
        openResidentModal(null);
      };

      async function openResidentModal(id) {
        const houses = await apiFetch("/api/houses");
        let opts = '<option value="">无</option>';
        houses.forEach(function (h) {
          opts +=
            '<option value="' +
            h.id +
            '">' +
            esc(h.building + "-" + (h.unit || "") + "-" + h.roomNo) +
            "</option>";
        });
        let r = {};
        if (id) {
          r = await apiFetch("/api/residents/" + id);
        }
        modal(
          "<h3>" +
            (id ? "编辑居民" : "新增居民") +
            '</h3><form id="rf">' +
            '<div class="form-grid">' +
            '<label class=full>姓名* <input name=name required value="' +
            esc(r.name) +
            '" /></label>' +
            '<label>性别 <input name=gender value="' +
            esc(r.gender) +
            '" placeholder=男/女 /></label>' +
            '<label>手机 <input name=phone value="' +
            esc(r.phone) +
            '" /></label>' +
            '<label class=full>身份证 <input name=idCard value="' +
            esc(r.idCard) +
            '" /></label>' +
            '<label>出生日期 <input name=birthDate type=date value="' +
            (r.birthDate || "") +
            '" /></label>' +
            '<label>民族 <input name=nation value="' +
            esc(r.nation) +
            '" /></label>' +
            '<label>学历 <input name=education value="' +
            esc(r.education) +
            '" /></label>' +
            '<label>职业 <input name=occupation value="' +
            esc(r.occupation) +
            '" /></label>' +
            '<label class=full>关联房屋 <select name=houseId>' +
            opts +
            "</select></label>" +
            '<label class=full>地址补充 <input name=addressDetail value="' +
            esc(r.addressDetail) +
            '" /></label>' +
            '<label class=full>特殊人群标记（逗号分隔） <input name=specialTags value="' +
            esc(r.specialTags) +
            '" placeholder="老人,低保" /></label>' +
            '<label class=full>备注 <textarea name=remark>' +
            esc(r.remark) +
            "</textarea></label>" +
            "</div>" +
            '<p><button type="submit" class="btn">保存</button> <button type="button" class="btn secondary" onclick="document.getElementById(\'modal\').classList.remove(\'show\')">取消</button></p></form>'
        );
        const form = document.getElementById("rf");
        if (r.houseId) {
          form.houseId.value = String(r.houseId);
        }
        form.onsubmit = async function (ev) {
          ev.preventDefault();
          const fd = new FormData(form);
          const body = {
            name: fd.get("name"),
            gender: fd.get("gender") || null,
            phone: fd.get("phone") || null,
            idCard: fd.get("idCard") || null,
            birthDate: fd.get("birthDate") || null,
            nation: fd.get("nation") || null,
            education: fd.get("education") || null,
            occupation: fd.get("occupation") || null,
            houseId: fd.get("houseId") ? +fd.get("houseId") : null,
            addressDetail: fd.get("addressDetail") || null,
            specialTags: fd.get("specialTags") || null,
            remark: fd.get("remark") || null,
          };
          if (id) {
            await apiFetch("/api/residents/" + id, { method: "PUT", body: JSON.stringify(body) });
          } else {
            await apiFetch("/api/residents", { method: "POST", body: JSON.stringify(body) });
          }
          closeModal();
          fillTable();
        };
      }

      async function openFamilyModal(residentId) {
        const list = await apiFetch("/api/residents/" + residentId + "/family");
        let rows = "";
        list.forEach(function (m) {
          rows +=
            "<tr><td>" +
            esc(m.name) +
            "</td><td>" +
            esc(m.relation) +
            "</td><td>" +
            esc(m.phone) +
            "</td><td>";
          if (canManageFamilyDelete()) {
            rows += '<button type="button" class="btn danger btn-sm" data-fdel="' + m.id + '">删</button>';
          }
          rows += "</td></tr>";
        });
        modal(
          "<h3>家庭成员</h3><p class=muted>户主居民 ID: " +
            residentId +
            '</p><table><thead><tr><th>姓名</th><th>关系</th><th>手机</th><th></th></tr></thead><tbody>' +
            (rows || "<tr><td colspan=4 class=muted>暂无</td></tr>") +
            '</tbody></table><p><button type="button" class="btn" id="addFm">添加成员</button> <button type="button" class="btn secondary" onclick="document.getElementById(\'modal\').classList.remove(\'show\')">关闭</button></p>'
        );
        document.getElementById("addFm").onclick = async function () {
          const name = prompt("姓名");
          if (!name) {
            return;
          }
          const relation = prompt("与户主关系", "配偶");
          await apiFetch("/api/residents/" + residentId + "/family", {
            method: "POST",
            body: JSON.stringify({ name: name, relation: relation || "", phone: prompt("手机") || null }),
          });
          openFamilyModal(residentId);
        };
        document.querySelectorAll("[data-fdel]").forEach(function (b) {
          b.onclick = async function () {
            if (!confirm("删除该成员？")) {
              return;
            }
            await apiFetch("/api/family-members/" + b.dataset.fdel, { method: "DELETE" });
            openFamilyModal(residentId);
          };
        });
      }

      fillTable();
    },

    house: async function () {
      const el = document.getElementById("panel-house");
      const data = await apiFetch("/api/houses");
      let rows = "";
      data.forEach(function (h) {
        rows +=
          "<tr><td>" +
          h.id +
          "</td><td>" +
          esc(h.building) +
          "</td><td>" +
          esc(h.unit) +
          "</td><td>" +
          esc(h.roomNo) +
          "</td><td>" +
          (h.areaSqm != null ? h.areaSqm : "") +
          "</td><td>" +
          esc(h.propertyType) +
          "</td><td>";
        if (canManageHouseWrite()) {
          rows +=
            '<button type="button" class="btn secondary btn-sm" data-hedit="' +
            h.id +
            '">改</button> <button type="button" class="btn danger btn-sm" data-hdel="' +
            h.id +
            '">删</button>';
        }
        rows += "</td></tr>";
      });
      el.innerHTML =
        '<div class="card"><h2>房屋列表</h2>' +
        (canManageHouseWrite() ? '<p><button type="button" class="btn" id="hAdd">新增房屋</button></p>' : "") +
        "<table><thead><tr><th>ID</th><th>楼栋</th><th>单元</th><th>房号</th><th>面积㎡</th><th>性质</th><th></th></tr></thead><tbody>" +
        (rows || "<tr><td colspan=7 class=muted>暂无</td></tr>") +
        "</tbody></table></div>";

      async function editHouse(h) {
        modal(
          "<h3>" +
            (h ? "编辑房屋" : "新增房屋") +
            '</h3><form id="hf"><div class="form-grid">' +
            '<label>楼栋* <input name=building required value="' +
            esc(h && h.building) +
            '" /></label>' +
            '<label>单元 <input name=unit value="' +
            esc(h && h.unit) +
            '" /></label>' +
            '<label>房号* <input name=roomNo required value="' +
            esc(h && h.roomNo) +
            '" /></label>' +
            '<label>面积 <input name=areaSqm type=number step=0.01 value="' +
            (h && h.areaSqm != null ? h.areaSqm : "") +
            '" /></label>' +
            '<label class=full>房屋性质 <input name=propertyType placeholder=自住/出租 value="' +
            esc(h && h.propertyType) +
            '" /></label></div>' +
            '<p><button type="submit" class="btn">保存</button> <button type="button" class="btn secondary" onclick="document.getElementById(\'modal\').classList.remove(\'show\')">取消</button></p></form>'
        );
        document.getElementById("hf").onsubmit = async function (ev) {
          ev.preventDefault();
          const fd = new FormData(ev.target);
          const body = {
            building: fd.get("building"),
            unit: fd.get("unit") || null,
            roomNo: fd.get("roomNo"),
            areaSqm: fd.get("areaSqm") ? +fd.get("areaSqm") : null,
            propertyType: fd.get("propertyType") || null,
          };
          if (h) {
            await apiFetch("/api/houses/" + h.id, { method: "PUT", body: JSON.stringify(body) });
          } else {
            await apiFetch("/api/houses", { method: "POST", body: JSON.stringify(body) });
          }
          closeModal();
          loaders.house();
        };
      }

      if (canManageHouseWrite()) {
        document.getElementById("hAdd").onclick = function () {
          editHouse(null);
        };
        el.querySelectorAll("[data-hedit]").forEach(function (b) {
          b.onclick = async function () {
            const one = await apiFetch("/api/houses/" + b.dataset.hedit);
            editHouse(one);
          };
        });
        el.querySelectorAll("[data-hdel]").forEach(function (b) {
          b.onclick = async function () {
            if (!confirm("删除？")) {
              return;
            }
            await apiFetch("/api/houses/" + b.dataset.hdel, { method: "DELETE" });
            loaders.house();
          };
        });
      }
    },

    ann: async function () {
      const el = document.getElementById("panel-ann");
      const data = await apiFetch("/api/announcements");
      let rows = "";
      data.forEach(function (a) {
        rows +=
          "<tr><td>" +
          (a.top ? '<span class="tag">置顶</span> ' : "") +
          '<a href="#" class="ann-title" data-aid="' + a.id + '">' + esc(a.title) + "</a>" +
          "</td><td class=muted>" +
          (a.publishedAt || "") +
          "</td><td>";
        if (canManageAnnouncementsWrite()) {
          rows +=
            '<button type="button" class="btn secondary btn-sm" data-aedit="' +
            a.id +
            '">编辑</button> <button type="button" class="btn danger btn-sm" data-adel="' +
            a.id +
            '">删</button>';
        }
        rows += "</td></tr>";
      });
      el.innerHTML =
        '<div class="card"><h2>通知公告</h2>' +
        (canManageAnnouncementsWrite() ? '<p><button type="button" class="btn" id="aAdd">发布公告</button></p>' : "") +
        "<table><thead><tr><th>标题</th><th>时间</th><th></th></tr></thead><tbody>" +
        (rows || "<tr><td colspan=3 class=muted>暂无</td></tr>") +
        "</tbody></table></div>";

      el.querySelectorAll(".ann-title").forEach(function(link) {
        link.onclick = async function(e) {
          e.preventDefault();
          const id = this.dataset.aid;
          const ann = data.find(a => a.id == id);
          if (ann) {
            modal(
              "<h3>" + esc(ann.title) + "</h3>" +
              '<div class="ann-content">' + esc(ann.content).replace(/\n/g, "<br>") + "</div>" +
              '<p class="muted" style="margin-top:16px;font-size:0.85rem;">发布时间：' + (ann.publishedAt || "") + "</p>" +
              '<p><button type="button" class="btn secondary" onclick="document.getElementById(\'modal\').classList.remove(\'show\')">关闭</button></p>'
            );
          }
        };
      });

      function openAnnModal(a) {
        modal(
          "<h3>" +
            (a ? "编辑公告" : "发布公告") +
            '</h3><form id="af">' +
            '<label class=full>标题* <input name=title required value="' +
            esc(a && a.title) +
            '" /></label>' +
            '<label class=full>内容* <textarea name=content required>' +
            esc(a && a.content) +
            "</textarea></label>" +
            '<label><input type="checkbox" name="top" ' +
            (a && a.top ? "checked" : "") +
            " /> 置顶</label>" +
            '<p><button type="submit" class="btn">保存</button> <button type="button" class="btn secondary" onclick="document.getElementById(\'modal\').classList.remove(\'show\')">取消</button></p></form>'
        );
        document.getElementById("af").onsubmit = async function (ev) {
          ev.preventDefault();
          const fd = new FormData(ev.target);
          const body = {
            title: fd.get("title"),
            content: fd.get("content"),
            top: fd.get("top") === "on",
          };
          if (a) {
            await apiFetch("/api/announcements/" + a.id, { method: "PUT", body: JSON.stringify(body) });
          } else {
            await apiFetch("/api/announcements", { method: "POST", body: JSON.stringify(body) });
          }
          closeModal();
          loaders.ann();
        };
      }

      if (canManageAnnouncementsWrite()) {
        document.getElementById("aAdd").onclick = function () {
          openAnnModal(null);
        };
        el.querySelectorAll("[data-aedit]").forEach(function (b) {
          b.onclick = async function () {
            const one = await apiFetch("/api/announcements/" + b.dataset.aedit);
            openAnnModal(one);
          };
        });
        el.querySelectorAll("[data-adel]").forEach(function (b) {
          b.onclick = async function () {
            if (!confirm("删除？")) {
              return;
            }
            await apiFetch("/api/announcements/" + b.dataset.adel, { method: "DELETE" });
            loaders.ann();
          };
        });
      }
    },

    conv: async function () {
      const el = document.getElementById("panel-conv");
      const data = await apiFetch("/api/convenience");
      const statusLabels = { PENDING: "待处理", PROCESSING: "处理中", DONE: "已完成", CANCELLED: "已取消" };
      let rows = "";
      data.forEach(function (c) {
        rows +=
          "<tr><td>" +
          esc(c.applicantName) +
          "</td><td>" +
          esc(c.serviceType) +
          "</td><td>" +
          (statusLabels[c.status] || c.status) +
          "</td><td>" +
          (c.createdAt || "") +
          "</td><td>";
        if (canManageConvenienceAdmin()) {
          rows +=
            '<select data-cst="' +
            c.id +
            '"><option value="PENDING">待处理</option><option value="PROCESSING">处理中</option><option value="DONE">已完成</option><option value="CANCELLED">已取消</option></select> <button type="button" class="btn secondary btn-sm" data-csave="' +
            c.id +
            '">更新状态</button> <button type="button" class="btn danger btn-sm" data-cdel="' +
            c.id +
            '">删</button>';
        }
        rows += "</td></tr>";
      });
      el.innerHTML =
        '<div class="card"><h2>便民服务登记</h2><p><button type="button" class="btn" id="cAdd">我要登记</button></p>' +
        "<table><thead><tr><th>申请人</th><th>类型</th><th>状态</th><th>时间</th><th></th></tr></thead><tbody>" +
        (rows || "<tr><td colspan=5 class=muted>暂无</td></tr>") +
        "</tbody></table></div>";

      document.getElementById("cAdd").onclick = function () {
        modal(
          '<h3>便民服务登记</h3><form id="cf">' +
            '<label class=full>申请人* <input name=applicantName required /></label>' +
            '<label class=full>联系电话 <input name=phone /></label>' +
            '<label class=full>服务类型 <input name=serviceType placeholder=维修/咨询等 /></label>' +
            '<label class=full>需求说明 <textarea name=description></textarea></label>' +
            '<p><button type="submit" class="btn">提交</button> <button type="button" class="btn secondary" onclick="document.getElementById(\'modal\').classList.remove(\'show\')">取消</button></p></form>'
        );
        document.getElementById("cf").onsubmit = async function (ev) {
          ev.preventDefault();
          const fd = new FormData(ev.target);
          await apiFetch("/api/convenience", {
            method: "POST",
            body: JSON.stringify({
              applicantName: fd.get("applicantName"),
              phone: fd.get("phone") || null,
              serviceType: fd.get("serviceType") || null,
              description: fd.get("description") || null,
            }),
          });
          closeModal();
          loaders.conv();
        };
      };

      el.querySelectorAll("[data-csave]").forEach(function (b) {
        b.onclick = async function () {
          const sel = el.querySelector('select[data-cst="' + b.dataset.csave + '"]');
          await apiFetch("/api/convenience/" + b.dataset.csave + "/status", {
            method: "PUT",
            body: JSON.stringify({ status: sel.value }),
          });
          loaders.conv();
        };
      });
      el.querySelectorAll("[data-cdel]").forEach(function (b) {
        b.onclick = async function () {
          if (!confirm("删除？")) {
            return;
          }
          await apiFetch("/api/convenience/" + b.dataset.cdel, { method: "DELETE" });
          loaders.conv();
        };
      });
    },

    act: async function () {
      const el = document.getElementById("panel-act");
      const data = await apiFetch("/api/activities");
      let rows = "";
      for (const a of data) {
        const enrolled = await apiFetch("/api/activities/" + a.id).then(r => r.enrolled).catch(() => 0);
        const quotaDisplay = a.quota === 0 ? "不限" : enrolled + "/" + a.quota;
        rows +=
          "<tr><td>" +
          esc(a.title) +
          "</td><td>" +
          (a.startTime || "") +
          "</td><td>" +
          quotaDisplay +
          "</td><td>";
        rows +=
          '<button type="button" class="btn secondary btn-sm" data-enr="' +
          a.id +
          '">报名</button> ';
        if (canManageActivityWrite()) {
          rows +=
            '<button type="button" class="btn danger btn-sm" data-adel="' +
            a.id +
            '">删</button>';
        }
        rows += "</td></tr>";
      }
      el.innerHTML =
        '<div class="card"><h2>社区活动</h2>' +
        (canManageActivityWrite() ? '<p><button type="button" class="btn" id="actAdd">新建活动</button></p>' : "") +
        "<table><thead><tr><th>标题</th><th>开始时间</th><th>已报名/名额</th><th></th></tr></thead><tbody>" +
        (rows || "<tr><td colspan=4 class=muted>暂无</td></tr>") +
        "</tbody></table></div>";

      if (canManageActivityWrite()) {
        document.getElementById("actAdd").onclick = function () {
          modal(
            '<h3>新建活动</h3><form id="acf">' +
              '<label class=full>标题* <input name=title required /></label>' +
              '<label class=full>地点 <input name=location /></label>' +
              '<label class=full>说明 <textarea name=description></textarea></label>' +
              '<label>开始* <input name=start type=datetime-local required /></label>' +
              '<label>结束 <input name=end type=datetime-local /></label>' +
              '<label>名额 <input name=quota type=number value=0 min=0 /></label>' +
              '<p><button type="submit" class="btn">保存</button> <button type="button" class="btn secondary" onclick="document.getElementById(\'modal\').classList.remove(\'show\')">取消</button></p></form>'
          );
          document.getElementById("acf").onsubmit = async function (ev) {
            ev.preventDefault();
            const fd = new FormData(ev.target);
            const body = {
              title: fd.get("title"),
              location: fd.get("location") || null,
              description: fd.get("description") || null,
              startTime: new Date(fd.get("start")).toISOString(),
              endTime: fd.get("end") ? new Date(fd.get("end")).toISOString() : null,
              quota: fd.get("quota") ? +fd.get("quota") : 0,
            };
            await apiFetch("/api/activities", { method: "POST", body: JSON.stringify(body) });
            closeModal();
            loaders.act();
          };
        };
        el.querySelectorAll("[data-adel]").forEach(function (b) {
          b.onclick = async function () {
            if (!confirm("删除活动？")) {
              return;
            }
            await apiFetch("/api/activities/" + b.dataset.adel, { method: "DELETE" });
            loaders.act();
          };
        });
      }

      el.querySelectorAll("[data-enr]").forEach(function (b) {
        b.onclick = async function () {
          const rid = prompt("报名居民 ID");
          if (!rid) {
            return;
          }
          try {
            await apiFetch("/api/activities/" + b.dataset.enr + "/enroll", {
              method: "POST",
              body: JSON.stringify({ residentId: +rid }),
            });
            alert("报名成功");
            loaders.act();
          } catch (e) {
            alert("报名失败: " + e.message);
          }
        };
      });
    },

    epi: async function () {
      const el = document.getElementById("panel-epi");
      const data = await apiFetch("/api/epidemic");
      let rows = "";
      data.forEach(function (r) {
        rows +=
          "<tr><td>" +
          esc(r.personName) +
          "</td><td>" +
          esc(r.healthCode) +
          "</td><td>" +
          (r.temperature != null ? r.temperature : "") +
          "</td><td>" +
          (r.registerTime || "") +
          "</td><td>";
        if (canManageEpidemicDelete()) {
          rows += '<button type="button" class="btn danger btn-sm" data-edel="' + r.id + '">删</button>';
        }
        rows += "</td></tr>";
      });
      el.innerHTML =
        '<div class="card"><h2>疫情防控登记</h2><p><button type="button" class="btn" id="eAdd">新增登记</button></p>' +
        "<table><thead><tr><th>姓名</th><th>健康码</th><th>体温</th><th>登记时间</th><th></th></tr></thead><tbody>" +
        (rows || "<tr><td colspan=5 class=muted>暂无</td></tr>") +
        "</tbody></table></div>";

      document.getElementById("eAdd").onclick = function () {
        modal(
          '<h3>防疫登记</h3><form id="ef" class="modal-form">' +
            '<label class="full">姓名* <input name="personName" required /></label>' +
            '<label>手机 <input name="phone" /></label>' +
            '<label>体温 <input name="temperature" type="number" step="0.1" /></label>' +
            '<label>健康码 <input name="healthCode" placeholder="绿/黄/红" /></label>' +
            '<label class="full">身份证 <input name="idCard" /></label>' +
            '<label class="full">旅居史 <textarea name="travelHistory" rows="2"></textarea></label>' +
            '<label class="full">症状 <input name="symptom" /></label>' +
            '<div class="full"><button type="submit" class="btn">提交</button> <button type="button" class="btn secondary" onclick="document.getElementById(\'modal\').classList.remove(\'show\')">取消</button></div>' +
          '</form>'
        );
        document.getElementById("ef").onsubmit = async function (ev) {
          ev.preventDefault();
          const fd = new FormData(ev.target);
          await apiFetch("/api/epidemic", {
            method: "POST",
            body: JSON.stringify({
              personName: fd.get("personName"),
              idCard: fd.get("idCard") || null,
              phone: fd.get("phone") || null,
              temperature: fd.get("temperature") ? +fd.get("temperature") : null,
              healthCode: fd.get("healthCode") || null,
              travelHistory: fd.get("travelHistory") || null,
              symptom: fd.get("symptom") || null,
            }),
          });
          closeModal();
          loaders.epi();
        };
      };

      el.querySelectorAll("[data-edel]").forEach(function (b) {
        b.onclick = async function () {
          if (!confirm("删除？")) {
            return;
          }
          await apiFetch("/api/epidemic/" + b.dataset.edel, { method: "DELETE" });
          loaders.epi();
        };
      });
    },

    stat: async function () {
      const el = document.getElementById("panel-stat");
      const s = await apiFetch("/api/statistics/overview");
      let g = "";
      if (s.residentsByGender) {
        Object.keys(s.residentsByGender).forEach(function (k) {
          g += "<div class=stat-box><div class=num>" + s.residentsByGender[k] + "</div><div class=lbl>性别 " + esc(k) + "</div></div>";
        });
      }
      el.innerHTML =
        '<div class="card"><h2>数据总览</h2><div class="stat-grid">' +
        '<div class="stat-box"><div class="num">' +
        s.residentTotal +
        '</div><div class="lbl">居民总数</div></div>' +
        '<div class="stat-box"><div class="num">' +
        s.houseTotal +
        '</div><div class="lbl">房屋档案</div></div>' +
        '<div class="stat-box"><div class="num">' +
        s.residentsWithSpecialTags +
        '</div><div class="lbl">有特殊人群标记</div></div>' +
        '<div class="stat-box"><div class="num">' +
        s.announcementTotal +
        '</div><div class="lbl">公告条数</div></div>' +
        '<div class="stat-box"><div class="num">' +
        s.conveniencePending +
        '</div><div class="lbl">待办便民单</div></div>' +
        '<div class="stat-box"><div class="num">' +
        s.activityUpcoming +
        '</div><div class="lbl">未开始活动数</div></div>' +
        '<div class="stat-box"><div class="num">' +
        s.epidemicLast7Days +
        '</div><div class="lbl">近7日防疫登记</div></div>' +
        g +
        "</div></div>" +
        '<div class="card"><h2>统计分析图表</h2>' +
        '<div class="chart-container">' +
        '<div class="chart-box"><h3>居民性别分布</h3><canvas id="genderChart"></canvas></div>' +
        '<div class="chart-box"><h3>健康码分布</h3><canvas id="healthCodeChart"></canvas></div>' +
        '<div class="chart-box"><h3>便民服务状态</h3><canvas id="convenienceChart"></canvas></div>' +
        '<div class="chart-box"><h3>房屋类型分布</h3><canvas id="houseTypeChart"></canvas></div>' +
        "</div></div>";

      // 性别分布柱状图
      const genderCtx = document.getElementById("genderChart");
      if (genderCtx && s.residentsByGender) {
        const genderLabels = Object.keys(s.residentsByGender);
        const genderData = Object.values(s.residentsByGender);
        const genderColors = genderLabels.map(g => g === "男" ? { bg: "rgba(99, 102, 241, 0.7)", border: "rgba(79, 70, 229, 0.9)" } : { bg: "rgba(244, 114, 162, 0.7)", border: "rgba(219, 69, 120, 0.9)" });
        new Chart(genderCtx, {
          type: "bar",
          data: {
            labels: genderLabels,
            datasets: [{
              label: "人数",
              data: genderData,
              backgroundColor: genderColors.map(c => c.bg),
              borderColor: genderColors.map(c => c.border),
              borderWidth: 1
            }]
          },
          options: {
            responsive: true,
            maintainAspectRatio: true,
            plugins: { 
              legend: { display: false }
            },
            scales: {
              y: { beginAtZero: true, grid: { color: "#e2e8f0" } },
              x: { grid: { display: false } }
            }
          }
        });
      }

      // 健康码分布饼图
      const healthCodeCtx = document.getElementById("healthCodeChart");
      if (healthCodeCtx) {
        const healthCodeData = {};
        if (s.healthCodeDistribution) {
          Object.assign(healthCodeData, s.healthCodeDistribution);
        }
        const hcl = Object.keys(healthCodeData);
        const hcv = Object.values(healthCodeData);
        if (hcl.length > 0) {
          const healthCodeColors = hcl.map(code => {
            if (code === "绿码") return { bg: "rgba(34, 197, 94, 0.75)", border: "rgba(22, 163, 74, 0.9)" };
            if (code === "黄码") return { bg: "rgba(234, 179, 8, 0.75)", border: "rgba(202, 138, 4, 0.9)" };
            if (code === "红码") return { bg: "rgba(239, 68, 68, 0.75)", border: "rgba(220, 38, 38, 0.9)" };
            return { bg: "rgba(148, 163, 184, 0.75)", border: "rgba(100, 116, 139, 0.9)" };
          });
          new Chart(healthCodeCtx, {
            type: "pie",
            data: {
              labels: hcl,
              datasets: [{
                data: hcv,
                backgroundColor: healthCodeColors.map(c => c.bg),
                borderColor: healthCodeColors.map(c => c.border),
                borderWidth: 2
              }]
            },
            options: { 
              responsive: true,
              plugins: {
                legend: {
                  position: 'bottom',
                  labels: {
                    padding: 12,
                    font: { size: 11 }
                  }
                }
              }
            }
          });
        } else {
          healthCodeCtx.parentElement.innerHTML += '<p class="muted" style="text-align:center;padding:20px;">暂无数据</p>';
          healthCodeCtx.remove();
        }
      }

      // 便民服务状态饼图
      const convCtx = document.getElementById("convenienceChart");
      if (convCtx && s.convenienceStatusDistribution) {
        const csd = s.convenienceStatusDistribution;
        const csl = Object.keys(csd);
        const csv = Object.values(csd);
        if (csl.length > 0) {
          const colorMap = {
            "PENDING": { bg: "rgba(249, 115, 22, 0.75)", border: "rgba(234, 88, 12, 0.9)" },
            "PROCESSING": { bg: "rgba(99, 102, 241, 0.75)", border: "rgba(79, 70, 229, 0.9)" },
            "DONE": { bg: "rgba(34, 197, 94, 0.75)", border: "rgba(22, 163, 74, 0.9)" },
            "CANCELLED": { bg: "rgba(148, 163, 184, 0.75)", border: "rgba(100, 116, 139, 0.9)" }
          };
          const statusLabels = { PENDING: "待处理", PROCESSING: "处理中", DONE: "已完成", CANCELLED: "已取消" };
          const labels = csl.map(l => statusLabels[l] || l);
          const colors = csl.map(l => colorMap[l] || { bg: "rgba(148, 163, 184, 0.75)", border: "rgba(100, 116, 139, 0.9)" });
          new Chart(convCtx, {
            type: "doughnut",
            data: {
              labels: labels,
              datasets: [{
                data: csv,
                backgroundColor: colors.map(c => c.bg),
                borderColor: colors.map(c => c.border),
                borderWidth: 2
              }]
            },
            options: { 
              responsive: true,
              plugins: {
                legend: {
                  position: 'bottom',
                  labels: {
                    padding: 12,
                    font: { size: 11 }
                  }
                }
              }
            }
          });
        } else {
          convCtx.parentElement.innerHTML += '<p class="muted" style="text-align:center;padding:20px;">暂无数据</p>';
          convCtx.remove();
        }
      }

      // 房屋类型柱状图
      const houseCtx = document.getElementById("houseTypeChart");
      if (houseCtx) {
        const houseData = {};
        if (s.houseTypeDistribution) {
          Object.assign(houseData, s.houseTypeDistribution);
        }
        const htl = Object.keys(houseData);
        const htv = Object.values(houseData);
        if (htl.length > 0) {
          new Chart(houseCtx, {
            type: "bar",
            data: {
              labels: htl,
              datasets: [{
                label: "房屋数量",
                data: htv,
                backgroundColor: ["rgba(139, 92, 246, 0.7)", "rgba(6, 182, 212, 0.7)", "rgba(249, 115, 22, 0.7)"],
                borderColor: ["rgba(124, 58, 237, 0.9)", "rgba(8, 145, 178, 0.9)", "rgba(234, 88, 12, 0.9)"],
                borderWidth: 1
              }]
            },
            options: {
              responsive: true,
              maintainAspectRatio: true,
              plugins: { legend: { display: false } },
              scales: {
                y: { beginAtZero: true, grid: { color: "#e2e8f0" } },
                x: { grid: { display: false } }
              }
            }
          });
        } else {
          houseCtx.parentElement.innerHTML += '<p class="muted" style="text-align:center;padding:20px;">暂无数据</p>';
          houseCtx.remove();
        }
      }
    },

    user: async function () {
      const el = document.getElementById("panel-user");
      const data = await apiFetch("/api/admin/users");
      let rows = "";
      data.forEach(function (u) {
        const isSuperAdmin = u.role === "SUPER_ADMIN";
        const actionBtn = isSuperAdmin
          ? '<button type="button" class="btn secondary btn-sm" disabled>禁止操作</button>'
          : (u.enabled
            ? '<button type="button" class="btn danger btn-sm" data-udis="' + u.id + '">禁用</button>'
            : '<button type="button" class="btn btn-sm" data-uenb="' + u.id + '">启用</button>');
        rows +=
          "<tr><td>" +
          esc(u.username) +
          "</td><td>" +
          esc(u.realName) +
          "</td><td>" +
          esc(u.role) +
          "</td><td>" +
          (u.enabled ? "正常" : "禁用") +
          "</td><td>" + actionBtn + "</td></tr>";
      });
      el.innerHTML =
        '<div class="card"><h2>系统用户（仅超级管理员）</h2>' +
        '<p><button type="button" class="btn" id="uAdd">新建用户</button></p>' +
        "<table><thead><tr><th>用户名</th><th>姓名</th><th>角色</th><th>状态</th><th>操作</th></tr></thead><tbody>" +
        (rows || "") +
        "</tbody></table></div>";

      document.getElementById("uAdd").onclick = function () {
        modal(
          '<h3>新建用户</h3><form id="uf">' +
            '<label class=full>用户名* <input name=username required /></label>' +
            '<label class=full>密码* <input name=password type=password required /></label>' +
            '<label class=full>姓名 <input name=realName /></label>' +
            '<label class=full>角色 <select name=role><option>COMMUNITY_ADMIN</option><option>GRID_WORKER</option></select></label>' +
            '<p><button type="submit" class="btn">创建</button> <button type="button" class="btn secondary" onclick="document.getElementById(\'modal\').classList.remove(\'show\')">取消</button></p></form>'
        );
        document.getElementById("uf").onsubmit = async function (ev) {
          ev.preventDefault();
          const fd = new FormData(ev.target);
          await apiFetch("/api/admin/users", {
            method: "POST",
            body: JSON.stringify({
              username: fd.get("username"),
              password: fd.get("password"),
              realName: fd.get("realName") || null,
              role: fd.get("role"),
            }),
          });
          closeModal();
          loaders.user();
        };
      };

      el.querySelectorAll("[data-udis]").forEach(function (b) {
        b.onclick = async function () {
          if (b.disabled) {
            return;
          }
          if (!confirm("禁用该用户？")) {
            return;
          }
          await apiFetch("/api/admin/users/" + b.dataset.udis + "/disable", { method: "POST" });
          loaders.user();
        };
      });

      el.querySelectorAll("[data-uenb]").forEach(function (b) {
        b.onclick = async function () {
          if (!confirm("启用该用户？")) {
            return;
          }
          await apiFetch("/api/admin/users/" + b.dataset.uenb + "/enable", { method: "POST" });
          loaders.user();
        };
      });
    },
  };

  loaders[active]();

  window.rerenderCharts = function() {
    loaders[active]();
  };
})();
