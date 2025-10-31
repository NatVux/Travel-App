package com.exambpe.travelapp.activities;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.exambpe.travelapp.R;
import com.exambpe.travelapp.adapters.CategoryAdapter;
import com.exambpe.travelapp.adapters.PopularAdapter;
import com.exambpe.travelapp.databinding.ActivityIntroBinding;
import com.exambpe.travelapp.databinding.ActivityMainBinding;
import com.exambpe.travelapp.domain.CategoryModel;
import com.exambpe.travelapp.domain.ItemModel;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private FirebaseDatabase database;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        database = FirebaseDatabase.getInstance();
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        initCategory();
        initPopular();
    }

    private void initPopular() {
        DatabaseReference myref = database.getReference("Popular");
        binding.progressBarPopular.setVisibility(View.VISIBLE);
        ArrayList<ItemModel> list = new ArrayList<>();
        myref.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    for (DataSnapshot issua : snapshot.getChildren()){
                        list.add(issua.getValue(ItemModel.class));
                    }
                }
                if(!list.isEmpty()){
                    binding.recyclerViewPopular.setLayoutManager(
                            new LinearLayoutManager(MainActivity.this,LinearLayoutManager.VERTICAL,false)
                    );
                    RecyclerView.Adapter adapter = new PopularAdapter(list);
                    binding.recyclerViewPopular.setAdapter(adapter);
                    binding.progressBarPopular.setVisibility(View.GONE);
                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }


    private void initCategory(){
        DatabaseReference myref = database.getReference("Category");
        binding.progressBarCategory.setVisibility(View.VISIBLE);

        ArrayList<CategoryModel> list = new ArrayList<>();
        myref.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    for(DataSnapshot issue : snapshot.getChildren()){
                        list.add(issue.getValue(CategoryModel.class));
                    }

                }
                if(!list.isEmpty()){
                    binding.recyclerViewCategory.setLayoutManager(
                            new GridLayoutManager(MainActivity.this,4)
                    );
                    RecyclerView.Adapter adapter = new CategoryAdapter(list);
                    binding.recyclerViewCategory.setAdapter(adapter);
                }
                binding.progressBarCategory.setVisibility(View.GONE);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}