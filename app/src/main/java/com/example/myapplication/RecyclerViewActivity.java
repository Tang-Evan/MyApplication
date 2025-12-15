package com.example.myapplication;

import android.media.Image;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class RecyclerViewActivity extends AppCompatActivity {
    private RecyclerView mRecyclerView;
    private HomeAdapter mAdapter;
    private String[] names = {"黑猫","电影名","花束","总体"};
    private int[] icons = {R.mipmap.p1,R.mipmap.p2,R.mipmap.p3,R.mipmap.p4};
    private String[] introduces = {"电影里男女主角在神社遇到的被遗弃的黑猫咪","花束般的恋爱","忘记电影哪个部分有了","ps抠图整合出来的图"};


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler);
        mRecyclerView = findViewById(R.id.rec);
        //设置布局方式
        mRecyclerView.setLayoutManager(new LinearLayoutManager(RecyclerViewActivity.this));
        mAdapter = new HomeAdapter();
        mRecyclerView.setAdapter(mAdapter);

    }

    class HomeAdapter extends RecyclerView.Adapter<HomeAdapter.MyViewHolder>{

        @NonNull
        @Override
        public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            MyViewHolder holder = new MyViewHolder(LayoutInflater.from(RecyclerViewActivity.this).inflate(R.layout.item_recycler_view,parent,false));
            return holder;
        }

        @Override
        //绑定数据到单元格布局的控件上
        public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
            holder.tv_name.setText(names[position]);
            holder.tv_introduce.setText(introduces[position]);
            holder.iv_icon.setImageResource(icons[position]);
        }

        @Override
        public int getItemCount() {
            return names.length;
        }

        class MyViewHolder extends RecyclerView.ViewHolder{
            TextView tv_name;
            TextView tv_introduce;
            ImageView iv_icon;

            public MyViewHolder(@NonNull View itemView) {
                super(itemView);
                tv_name = itemView.findViewById(R.id.tv_name);
                tv_introduce = itemView.findViewById(R.id.tv_introduce);
                iv_icon = itemView.findViewById(R.id.iv_icon);
            }
        }
    }
}
