function showEditLeaveForm() {
  document.getElementById("editLeaveForm").style.display = "block";
  document.getElementById("leaveList:editLeaveButton").style.display = "none";
}

function hideEditLeaveForm() {
  document.getElementById("editLeaveForm").style.display = "none";
  document.getElementById("leaveList:editLeaveButton").style.display =
    "inline-block";
}

function resetForm() {
        document.getElementById('edit-employee-content').reset();
    }