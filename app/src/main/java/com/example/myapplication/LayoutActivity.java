package com.example.myapplication;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LayoutActivity extends AppCompatActivity implements View.OnClickListener {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout);

        Button btn_alert = findViewById(R.id.btn_alert);
        Button btn_alert_single = findViewById(R.id.btn_alert_single);
        Button btn_alert_customer = findViewById(R.id.btn_alert_customer);
        btn_alert.setOnClickListener(this);
        btn_alert_single.setOnClickListener(this);
        btn_alert_customer.setOnClickListener(this);

        //获取ListView
        ListView lv_demo = findViewById(R.id.lv_demo);
        //定义数据源
        //String[] names = {"haha","张三","李四"};
        List<Map<String,String>> names = new ArrayList<>();
        Map<String,String> map = new HashMap<String,String>();
        map.put("name","haha");
        map.put("phone","11111111111");
        names.add(map);
        map = new HashMap<String,String>();
        map.put("name","张三");
        map.put("phone","22222222222");
        names.add(map);
        map = new HashMap<String,String>();
        map.put("name","李四");
        map.put("phone","33333333333");
        names.add(map);
//        //单元格布局，可以自定义，也可以用Android自带的
//        SimpleAdapter simpleAdapter = new SimpleAdapter(LayoutActivity.this,names,android.R.layout.simple_list_item_1,new String[]{"name"},new int[]{android.R.id.text1});
        //ArrayAdapter adapter = new ArrayAdapter<String>(LayoutActivity.this, android.R.layout.simple_list_item_1,android.R.id.text1,names);
        //创建自定义的Adapter对象
        PhoneAdapter adapter = new PhoneAdapter(LayoutActivity.this,names);
        //将适配器指定给ListView
        lv_demo.setAdapter(adapter);
    }

    @Override
    public void onClick(View v) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        switch(v.getId()){
            case R.id.btn_alert:
                builder.setTitle("对话框").setIcon(R.mipmap.ic_launcher).setMessage("今晚出去吗？")
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                Toast.makeText(LayoutActivity.this,"好的当然可以",Toast.LENGTH_SHORT).show();
                            }
                        })
                        .setNegativeButton("不好", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                Toast.makeText(LayoutActivity.this,"Sorry没办法有事",Toast.LENGTH_SHORT).show();
                            }
                        });
                break;
            case R.id.btn_alert_single:
                builder.setTitle("单选对话框").setIcon(R.mipmap.ic_launcher).setSingleChoiceItems(new String[]{"小号","默认","中号"}, 0, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(LayoutActivity.this,"选中的" + which, Toast.LENGTH_SHORT).show();
                    }
                });
                break;
            case R.id.btn_alert_customer:
                builder.setTitle("自定义对话框").setIcon(R.mipmap.ic_launcher).setView(R.layout.activity_btn);
                break;

        }
        AlertDialog ad = builder.create();
        ad.show();//显示对话框
    }

    public void login(View v){
        Log.i("LayoutActivity","按钮被点击");
    }
}
