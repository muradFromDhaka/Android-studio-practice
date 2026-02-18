package com.abc.myemployeeapp.layout;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.abc.myemployeeapp.R;
import com.abc.myemployeeapp.db.EmployeeDao;
import com.abc.myemployeeapp.entity.Employee;

public class EmployeeFormActivity extends AppCompatActivity {

    EditText etName, etEmail, etPhone, etAge, etSalary, etDepartment, etSkills;
    CheckBox cbActive;
    TextView tvJoiningDate;
    Button btnSave;

    EmployeeDao employeeDao;
    long employeeId = -1; // add / update বোঝার জন্য

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_employee_form);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🔹 View binding
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etAge = findViewById(R.id.etAge);
        etSalary = findViewById(R.id.etSalary);
        etDepartment = findViewById(R.id.etDepartment);
        etSkills = findViewById(R.id.etSkills);
        cbActive = findViewById(R.id.cbActive);
        tvJoiningDate = findViewById(R.id.tvJoiningDate);
        btnSave = findViewById(R.id.btnSave);

        employeeDao = new EmployeeDao(this);

        // 🔹 Update mode check
        if (getIntent().hasExtra("id")) {
            employeeId = getIntent().getLongExtra("id", -1);
            loadEmployee(employeeId);
            btnSave.setText("Update Employee");
        }

        btnSave.setOnClickListener(v -> saveEmployee());
    }

    // 🔹 Load employee for update
    private void loadEmployee(long id) {
        Employee e = employeeDao.getEmployeeById(id);
        if (e == null) return;

        etName.setText(e.getName());
        etEmail.setText(e.getEmail());
        etPhone.setText(e.getPhone());
        etAge.setText(String.valueOf(e.getAge()));
        etSalary.setText(String.valueOf(e.getSalary()));
        etDepartment.setText(e.getDepartment());
        etSkills.setText(e.getSkills());
        cbActive.setChecked(e.getActive() == 1);

        tvJoiningDate.setText("Joining Date: " + e.getJoiningDate());
    }

    // 🔹 Save or update employee
    private void saveEmployee() {

        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String department = etDepartment.getText().toString().trim();
        String skills = etSkills.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Name and Email are required", Toast.LENGTH_SHORT).show();
            return;
        }

        int age = etAge.getText().toString().isEmpty() ? 0 :
                Integer.parseInt(etAge.getText().toString());

        double salary = etSalary.getText().toString().isEmpty() ? 0 :
                Double.parseDouble(etSalary.getText().toString());

        int active = cbActive.isChecked() ? 1 : 0;
        long joiningDate = System.currentTimeMillis();

        Employee e = new Employee(
                name,
                email,
                phone,
                age,
                salary,
                active,
                joiningDate,
                department,
                skills,
                null // profileImagePath (future use)
        );

        if (employeeId == -1) {
            // ➕ Insert
            employeeDao.insertEmployee(e);
            Toast.makeText(this, "Employee Saved", Toast.LENGTH_SHORT).show();
        } else {
            // ✏️ Update
            e.setId(employeeId);
            employeeDao.updateEmployee(e);
            Toast.makeText(this, "Employee Updated", Toast.LENGTH_SHORT).show();
        }
        Intent intent = new Intent(this, EmployeeListActivity.class);
        startActivity(intent);

        finish(); // back to list
    }
}
