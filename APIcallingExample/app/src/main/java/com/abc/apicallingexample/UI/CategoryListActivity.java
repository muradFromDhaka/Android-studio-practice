package com.abc.apicallingexample.UI;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.abc.apicallingexample.R;
import com.abc.apicallingexample.Service.CategoryService;
import com.abc.apicallingexample.adapters.CategoryAdapter;
import com.abc.apicallingexample.entity.Category;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CategoryListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    CategoryService service;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_category_list);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        service = new CategoryService(this);

        FloatingActionButton fab = findViewById(R.id.fabAdd);

        fab.setOnClickListener(v ->{
            startActivity(new Intent(this, CreateCategoryActivity.class));
        });
    }


    @Override
    protected void onResume() {
        super.onResume();
        loadCategories();
    }

    private  void loadCategories(){
        service.getAll().enqueue(new Callback<List<Category>>() {
            @Override
            public void onResponse(Call<List<Category>> call, Response<List<Category>> response) {

                recyclerView.setAdapter(
                        new CategoryAdapter(response.body(),service)
                );
            }

            @Override
            public void onFailure(Call<List<Category>> call, Throwable t) {
                System.out.println("-----------------------------------" + t.getMessage() );
                Toast.makeText(CategoryListActivity.this, t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}