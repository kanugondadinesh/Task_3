const API_URL = "http://localhost:8080/api/accounts";

window.onload = function () {
  loadAccounts();
};

function renderTable(accounts) {
  const tbody = document.getElementById("accountTableBody");
  tbody.innerHTML = "";
  accounts.forEach((a) => {
    const row = document.createElement("tr");
    row.innerHTML = `
      <td>${a.accountId}</td>
      <td>${a.accountHolderName}</td>
      <td>${a.accountNumber}</td>
      <td>${a.accountType}</td>
      <td>${a.branchName}</td>
      <td>${a.balance}</td>
      <td>${a.openingDate || "-"}</td>
      <td>
        <button class="edit" onclick="editAccount(${a.accountId})">Edit</button>
        <button class="danger" onclick="deleteAccount(${a.accountId})">Delete</button>
      </td>
    `;
    tbody.appendChild(row);
  });
}

async function loadAccounts() {
  const res = await fetch(API_URL);
  const data = await res.json();
  renderTable(data);
}

async function getById() {
  const id = document.getElementById("searchId").value;
  if (!id) return;
  const res = await fetch(`${API_URL}/${id}`);
  const data = await res.json();
  renderTable([data]);
}

document.getElementById("accountForm").addEventListener("submit", async function (e) {
  e.preventDefault();
  const id = document.getElementById("accountId").value;
  const account = {
    accountHolderName: document.getElementById("accountHolderName").value,
    accountNumber: document.getElementById("accountNumber").value,
    accountType: document.getElementById("accountType").value,
    branchName: document.getElementById("branchName").value,
    balance: parseFloat(document.getElementById("balance").value),
    openingDate: document.getElementById("openingDate").value || null
  };

  if (id) {
    await fetch(`${API_URL}/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(account)
    });
  } else {
    await fetch(API_URL, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(account)
    });
  }

  resetForm();
  loadAccounts();
});

async function editAccount(id) {
  const res = await fetch(`${API_URL}/${id}`);
  const a = await res.json();
  document.getElementById("accountId").value = a.accountId;
  document.getElementById("accountHolderName").value = a.accountHolderName;
  document.getElementById("accountNumber").value = a.accountNumber;
  document.getElementById("accountType").value = a.accountType;
  document.getElementById("branchName").value = a.branchName;
  document.getElementById("balance").value = a.balance;
  document.getElementById("openingDate").value = a.openingDate || "";
  document.getElementById("formTitle").innerText = "Update Bank Account";
  document.getElementById("submitBtn").innerText = "Update";
}

async function deleteAccount(id) {
  await fetch(`${API_URL}/${id}`, { method: "DELETE" });
  loadAccounts();
}

function resetForm() {
  document.getElementById("accountForm").reset();
  document.getElementById("accountId").value = "";
  document.getElementById("formTitle").innerText = "Create Bank Account";
  document.getElementById("submitBtn").innerText = "Save";
}