package br.com.topaz.k0;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private Context a;

    enum a {
        BIND_ACCESSIBILITY_SERVICE("android.permission.BIND_ACCESSIBILITY_SERVICE", 1),
        REQUEST_INSTALL_PACKAGES("android.permission.REQUEST_INSTALL_PACKAGES", 2),
        REQUEST_DELETE_PACKAGES("android.permission.REQUEST_DELETE_PACKAGES", 4),
        WAKE_LOCK("android.permission.WAKE_LOCK", 8),
        ACCESS_MOCK_LOCATION("android.permission.ACCESS_MOCK_LOCATION", 16),
        BIND_JOB_SERVICE("android.permission.BIND_JOB_SERVICE", 32),
        BIND_NOTIFICATION_LISTENER_SERVICE("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE", 64),
        BIND_DEVICE_ADMIN("android.permission.BIND_DEVICE_ADMIN", 128),
        DELETE_PACKAGES("android.permission.DELETE_PACKAGES", 256),
        SYSTEM_ALERT_WINDOW("android.permission.SYSTEM_ALERT_WINDOW", 1024);

        private final String a;
        private final int b;

        public final int b() {
            return this.b;
        }

        public final String a() {
            return this.a;
        }

        public static int a(String str) {
            for (a aVar : values()) {
                if (aVar.a().equals(str)) {
                    return aVar.b();
                }
            }
            return 0;
        }

        a(String str, int i) {
            this.a = str;
            this.b = i;
        }
    }

    public String d(String str) {
        return a(str, "android.permission.WAKE_LOCK");
    }

    public String c(String str) {
        return a(str, "android.permission.SYSTEM_ALERT_WINDOW");
    }

    public int b(String str) {
        try {
            String[] strArr = this.a.getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
            if (strArr == null) {
                return 0;
            }
            int iA = 0;
            for (String str2 : strArr) {
                iA += a.a(str2);
            }
            return iA;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    public String a(String str) {
        String string = Settings.Secure.getString(this.a.getContentResolver(), "enabled_accessibility_services");
        if (TextUtils.isEmpty(string)) {
            return AdkSettings.PLATFORM_TYPE_MOBILE;
        }
        for (String str2 : string.split(Global.COLON)) {
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str2);
            if (componentNameUnflattenFromString != null && TextUtils.equals(str, componentNameUnflattenFromString.getPackageName())) {
                return "2";
            }
        }
        return AdkSettings.PLATFORM_TYPE_MOBILE;
    }

    private PackageInfo e(String str) {
        try {
            return this.a.getPackageManager().getPackageInfo(str, 4096);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private String a(String str, String str2) {
        PackageInfo packageInfoE = e(str);
        if (packageInfoE == null || packageInfoE.requestedPermissions == null) {
            return AdkSettings.PLATFORM_TYPE_MOBILE;
        }
        int i = 0;
        while (true) {
            String[] strArr = packageInfoE.requestedPermissions;
            if (i >= strArr.length) {
                return AdkSettings.PLATFORM_TYPE_MOBILE;
            }
            if (strArr[i].equalsIgnoreCase(str2)) {
                return (packageInfoE.requestedPermissionsFlags[i] & 2) != 0 ? "2" : "1";
            }
            i++;
        }
    }

    public d(Context context) {
        this.a = context;
    }
}
