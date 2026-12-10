package com.derry.zhufeiyu_notification;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    // 声明两个按钮变量，用于发送不同类型的通知
    private Button buttonchat;
    private Button buttonsub;
    // 定义通知的标题和内容
    private String msgTitle = "［中国教育部官网］扩容提质强服务 根植产业旺产业 ——广东省推进职业教育改革发展纪实";
    private String msgContent = "  方向盘握在自己手里，就好像人生握在我手里。我不要成为网红，我要成为‘中国红’。”前不久，古慧晶入选国家奖学金获奖学生优秀代表。她是深圳市第二职业技术学校汽车运用与维修专业学生。在常常是男生摘金夺银的汽修比赛中，古慧晶靠着浓厚兴趣、好学钻研，夺得广东省职业院校学生专业技能大赛中职组汽车机电维修赛项一等奖。她迅速火出圈，全网斩获流量上亿。\n" +
            "\n" +
            "古慧晶的走红，让更多人注意到，广东职业教育近10年来扩容提质强服务，不断为学生点亮了精彩人生，提供了丰富多元的选择。\n" +
            "\n" +
            "广东现有93所专科层次职业学校，在校生超125万人，分别比2011年增长19.2%、83.1%；本科层次职业学校从无到有，2所学校在校生1.9万人；10年来，广东职业教育向产业输送约769万名高素质人才……日前，在教育部召开的“教育这十年”“1+1”系列发布会上，作为分会场，广东省教育厅展示了全省职业教育近10年“扩容、提质、强服务”的“奋进之笔”。\n" +
            "\n" +
            "实现21个地市高职院校全覆盖\n";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initView(); // 初始化视图组件
        initData(); // 初始化通知相关数据
    }

    // 初始化数据，创建通知渠道和通知组
    private void initData() {
        NotificationManager notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        NotificationChannel notificationChannel;
        // 创建新消息通知组
        notificationManager.createNotificationChannelGroup(new NotificationChannelGroup("news", "新消息通知"));
        // 创建新消息通知1频道
        notificationChannel = new NotificationChannel("news1", "新消息通知1频道", NotificationManager.IMPORTANCE_HIGH);
        notificationChannel.setGroup("news");
        notificationManager.createNotificationChannel(notificationChannel);
        // 创建新消息通知2频道
        notificationChannel = new NotificationChannel("news2", "新消息通知2频道", NotificationManager.IMPORTANCE_HIGH);
        notificationChannel.setGroup("news");
        notificationManager.createNotificationChannel(notificationChannel);
        // 创建其他通知组
        notificationManager.createNotificationChannelGroup(new NotificationChannelGroup("others", "其他通知组"));
        // 创建其他通知1频道
        notificationChannel = new NotificationChannel("others1", "其他通知1频道", NotificationManager.IMPORTANCE_HIGH);
        notificationChannel.setGroup("others");
        notificationManager.createNotificationChannel(notificationChannel);
        // 创建其他通知2频道
        notificationChannel = new NotificationChannel("others2", "其他通知2频道", NotificationManager.IMPORTANCE_HIGH);
        notificationChannel.setGroup("others");
        notificationManager.createNotificationChannel(notificationChannel);
    }

    // 初始化视图组件，设置点击事件监听器
    private void initView() {
        buttonchat = findViewById(R.id.send_chat);
        buttonchat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendNewsMsg(); // 发送新消息通知
            }
        });
        buttonsub = findViewById(R.id.send_sub);
        buttonsub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendOthersMsg(); // 发送其他通知
            }
        });
    }

    // 发送新消息通知
    private void sendNewsMsg() {
        NotificationManager notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        Notification notification;
        NotificationCompat.Builder chat = new NotificationCompat.Builder(this, "news1");
        // 设置消息的内容
        chat.setContentTitle("新消息通知");
        chat.setContentText("新消息通知1频道的消息");
        chat.setWhen(System.currentTimeMillis());
        chat.setSmallIcon(R.drawable.ic_launcher_background);
        chat.setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.ic_launcher_background));
        chat.setAutoCancel(true);
        chat.setGroup("news");
        // 发送消息
        notification = chat.build();
        notificationManager.notify(1, notification);

        chat = new NotificationCompat.Builder(this, "news2");
        // 设置消息的内容
        chat.setContentTitle("新消息通知");
        chat.setContentText("新消息通知2频道的消息");
        chat.setWhen(System.currentTimeMillis());
        chat.setSmallIcon(R.drawable.ic_launcher_background);
        chat.setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.ic_launcher_background));
        chat.setAutoCancel(true);
        chat.setGroup("news");
        // 发送消息
        notification = chat.build();
        notificationManager.notify(2, notification);
    }

    // 发送其他通知
    private void sendOthersMsg() {
        NotificationManager notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        // TODO: 2022/6/22 设置通知的延迟Activity
        Intent intent = new Intent(this, NotificationActivity.class);
        intent.putExtra("Title", msgTitle);
        intent.putExtra("Content", msgContent);
        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_IMMUTABLE);
        // TODO: 2022/6/22 设置通知的内容
        Notification notification = new NotificationCompat.Builder(this, "others1")
                .setContentTitle("other1" + msgTitle)
                .setContentText(msgContent)
                .setWhen(System.currentTimeMillis())
                .setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.ic_launcher_background))
                .setSmallIcon(R.drawable.ic_launcher_background)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(msgContent))
                .setGroup("others")
                .build();
        // TODO: 2022/6/22 发送通知
        notificationManager.notify(3, notification);

        notification = new NotificationCompat.Builder(this, "others2")
                .setContentTitle("other2" + msgTitle)
                .setContentText(msgContent)
                .setWhen(System.currentTimeMillis())
                .setLargeIcon(BitmapFactory.decodeResource(getResources(), R.drawable.ic_launcher_background))
                .setSmallIcon(R.drawable.ic_launcher_background)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(msgContent))
                .setGroup("others")
                .build();
        // TODO: 2022/6/22 发送通知
        notificationManager.notify(4, notification);
    }
}
