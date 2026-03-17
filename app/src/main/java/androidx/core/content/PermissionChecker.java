package androidx.core.content;

import android.content.Context;
import android.os.Process;
import androidx.core.app.AppOpsManagerCompat;
import androidx.core.util.ObjectsCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public final class PermissionChecker {

    @Retention(RetentionPolicy.SOURCE)
    public @interface PermissionResult {
    }

    private PermissionChecker() {
    }

    public static int IsEnabledMessage(Context context, String str) {
        int iIsEnabledMessageCompanion;
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, iMyPid, iMyUid) == -1) {
            return -1;
        }
        String strFlutterError = AppOpsManagerCompat.FlutterError(str);
        if (strFlutterError == null) {
            return 0;
        }
        if (packageName == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            packageName = packagesForUid[0];
        }
        int iMyUid2 = Process.myUid();
        String packageName2 = context.getPackageName();
        if (iMyUid2 == iMyUid && ObjectsCompat.IsEnabledMessageCompanion(packageName2, packageName)) {
            iIsEnabledMessageCompanion = AppOpsManagerCompat.ColorUtils(context, iMyUid, strFlutterError, packageName);
        } else {
            iIsEnabledMessageCompanion = AppOpsManagerCompat.IsEnabledMessageCompanion(context, strFlutterError, packageName);
        }
        return iIsEnabledMessageCompanion == 0 ? 0 : -2;
    }
}
