package br.com.topaz.q;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import br.com.topaz.heartbeat.utils.OFDException;
import com.dynatrace.android.agent.Global;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private final String a = "enabled_notification_listeners";
    private final String b = "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE";
    private Context c;
    private OFDException d;
    private PackageInfo e;

    public boolean j() {
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.c.getSystemService("activity")).getRunningAppProcesses();
            String packageName = this.c.getPackageName();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(packageName)) {
                    return true;
                }
            }
            return false;
        } catch (NullPointerException unused) {
            return false;
        }
    }

    public boolean i() {
        String packageName = this.c.getPackageName();
        String string = Settings.Secure.getString(this.c.getContentResolver(), "enabled_notification_listeners");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(Global.COLON)) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                if (componentNameUnflattenFromString != null && TextUtils.equals(packageName, componentNameUnflattenFromString.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int h() {
        return Process.myPid();
    }

    public HashMap<String, String> g() {
        String[] strArr;
        int length;
        int i;
        String str;
        HashMap<String, String> map = new HashMap<>();
        try {
            strArr = this.c.getPackageManager().getPackageInfo(this.c.getPackageName(), 4096).requestedPermissions;
            length = strArr.length;
            i = 0;
        } catch (PackageManager.NameNotFoundException e) {
            this.d.b(e, "014");
        }
        while (true) {
            str = "PERMISSION_DENIED";
            if (i >= length) {
                break;
            }
            String str2 = strArr[i];
            if (this.c.checkSelfPermission(str2) == 0) {
                str = "PERMISSION_GRANTED";
            }
            map.put(str2, str);
            i++;
            return map;
        }
        map.put("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE", i() ? "PERMISSION_GRANTED" : "PERMISSION_DENIED");
        return map;
    }

    public String f() {
        return this.c.getPackageName();
    }

    public long d() {
        try {
            return e().lastUpdateTime;
        } catch (Exception e) {
            this.d.b(e, "133");
            return 0L;
        }
    }

    public long c() {
        try {
            return e().firstInstallTime;
        } catch (Exception e) {
            this.d.b(e, "132");
            return 0L;
        }
    }

    public String b() {
        try {
            return e().versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public boolean a() {
        try {
            return (this.c.getApplicationInfo().flags & 2) != 0;
        } catch (Exception e) {
            this.d.b(e, "131");
            return false;
        }
    }

    private PackageInfo e() {
        if (this.e == null) {
            this.e = this.c.getPackageManager().getPackageInfo(this.c.getPackageName(), 0);
        }
        return this.e;
    }

    public a(Context context, OFDException oFDException) {
        this.c = context;
        this.d = oFDException;
    }
}
