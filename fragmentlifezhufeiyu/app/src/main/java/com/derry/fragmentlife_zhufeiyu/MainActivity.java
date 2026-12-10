import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    // 定义一个标签变量，用于日志记录时标识消息来源
    private String TAG="Main-";
    /**
     * 当活动被创建时调用
     * 在设置内容视图后，记录日志信息，表示活动已被创建
     * @param savedInstanceState 如果活动之前被销毁过，这个参数中将包含上一次活动实例的状态信息，否则为null
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate:姓名+学号！");
    }
    /**
     * 当活动开始时调用
     * 记录日志信息，表示活动已开始
     */
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart:姓名+学号！");
    }
    /**
     * 当活动重新获得用户焦点时调用
     * 记录日志信息，表示活动已恢复运行
     */
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume:姓名+学号！");
    }
    /**
     * 当活动失去用户焦点时调用
     * 记录日志信息，表示活动已被暂停
     */
    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause:姓名+学号！ ");
    }
    /**
     * 当活动被另一个活动完全覆盖时调用
     * 记录日志信息，表示活动已停止
     */
    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop:姓名+学号！ ");
    }
    /**
     * 当活动不再需要存在时调用
     * 记录日志信息，表示活动已被销毁
     */
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy:姓名+学号！ ");
    }
    /**
     * 当活动从停止状态再次变为启动状态时调用
     * 记录日志信息，表示活动已重新启动
     */
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart:姓名+学号！ ");
    }
}
