let studentId = document.getElementById('studentId');
let studentName = document.getElementById('studentName');
let studentAge = document.getElementById('studentAge');
let studentBranch = document.getElementById('studentBranch');
let studentMarks = document.getElementById('studentMarks');
let studentTableBody = document.getElementById('studentTableBody');
let addStudentForm = document.getElementById('addStudentForm');
let totalStudents = document.getElementById('totalStudents');
let searchStudentForm = document.getElementById('searchStudentForm');
let searchStudentId = document.getElementById('searchStudentId');
let searchResult = document.getElementById('searchResult');

let updateStudentSection = document.getElementById('updateStudentSection');
let updateStudentForm = document.getElementById('updateStudentForm');

let updateStudentId = document.getElementById('updateStudentId');
let updateStudentName = document.getElementById('updateStudentName');
let updateStudentAge = document.getElementById('updateStudentAge');
let updateStudentBranch = document.getElementById('updateStudentBranch');
let updateStudentMarks = document.getElementById('updateStudentMarks');

totalStudents.textContent = studentTableBody.rows.length;

addStudentForm.addEventListener('submit', function (event) {
    event.preventDefault();
    console.log("form submitted")
    let Id = studentId.value;
    let Name = studentName.value;
    let Age = studentAge.value;
    let Branch = studentBranch.value;
    let Marks = studentMarks.value;

    let rows = studentTableBody.querySelectorAll('tr');
    for (let row of rows) {
        let existingId = row.cells[0].textContent;

        if (existingId === Id) {
            alert("Student ID already exists!");
            return;
        }
    }

    let row = document.createElement("tr");
    row.innerHTML = `
    <td>${Id}</td>
    <td>${Name}</td>
    <td>${Age}</td>
    <td>${Branch}</td>
    <td>${Marks}</td>
    <td><button type="button" class="delete-btn">Delete</button></td>
    `;
    studentTableBody.appendChild(row);
    totalStudents.textContent = studentTableBody.rows.length;
    addStudentForm.reset();
});

searchStudentForm.addEventListener('submit', function (event) {
    event.preventDefault();
    console.log("search form submitted");
    let searchId = searchStudentId.value;
    let rows = studentTableBody.querySelectorAll('tr');
    let found = false;
    for (let row of rows) {
        let Id = row.cells[0].textContent;

        if (Id === searchId) {
            searchResult.textContent = `
                ID: ${row.cells[0].textContent},
                NAME: ${row.cells[1].textContent},
                AGE: ${row.cells[2].textContent},
                BRANCH: ${row.cells[3].textContent},
                MARKS: ${row.cells[4].textContent}
            `;
            updateStudentId.value = row.cells[0].textContent;
            updateStudentName.value = row.cells[1].textContent;
            updateStudentAge.value = row.cells[2].textContent;
            updateStudentBranch.value = row.cells[3].textContent;
            updateStudentMarks.value = row.cells[4].textContent;
            updateStudentSection.hidden = false;
            found = true;
            console.log(found);
            break;
        }
    }
    if (!found) {
        searchResult.textContent = "Student not found";
    }
    searchStudentForm.reset();
});

studentTableBody.addEventListener('click', function (event) {
    let deleteButton = event.target.closest('.delete-btn');
    if (!deleteButton) {
        return;
    }
    let row = deleteButton.closest('tr');
    row.remove();
    totalStudents.textContent = studentTableBody.rows.length;
});

updateStudentForm.addEventListener('submit', function (event) {
    event.preventDefault();
    let rows = studentTableBody.querySelectorAll('tr');
    for (let row of rows) {
        if (row.cells[0].textContent === updateStudentId.value) {
            row.cells[1].textContent = updateStudentName.value;
            row.cells[2].textContent = updateStudentAge.value;
            row.cells[3].textContent = updateStudentBranch.value;
            row.cells[4].textContent = updateStudentMarks.value;
            alert("Student Row Updated Successfully");
            updateStudentForm.reset();
            updateStudentSection.hidden = true;
            break;
        }
    }
});