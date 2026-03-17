package androidx.work.impl;

import android.content.Context;
import androidx.work.Logger;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class WorkDatabasePathHelper {
    private static final String IsEnabledMessage = Logger.ColorUtilsCompanion("WrkDbPathHelper");
    private static final String[] FlutterError = {"-journal", "-shm", "-wal"};

    private WorkDatabasePathHelper() {
    }

    public static void ColorUtils(Context context) {
        if (context.getDatabasePath("androidx.work.workdb").exists()) {
            Logger.FlutterError();
            HashMap map = new HashMap();
            File databasePath = context.getDatabasePath("androidx.work.workdb");
            File file = new File(context.getNoBackupFilesDir(), "androidx.work.workdb");
            map.put(databasePath, file);
            for (String str : FlutterError) {
                StringBuilder sb = new StringBuilder();
                sb.append(databasePath.getPath());
                sb.append(str);
                File file2 = new File(sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(file.getPath());
                sb2.append(str);
                map.put(file2, new File(sb2.toString()));
            }
            for (File file3 : map.keySet()) {
                File file4 = (File) map.get(file3);
                if (file3.exists() && file4 != null) {
                    if (file4.exists()) {
                        Logger.FlutterError();
                    }
                    file3.renameTo(file4);
                    Logger.FlutterError();
                }
            }
        }
    }

    public static String IsEnabledMessage() {
        return "androidx.work.workdb";
    }
}
