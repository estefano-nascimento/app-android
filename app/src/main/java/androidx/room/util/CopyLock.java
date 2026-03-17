package androidx.room.util;

import java.io.File;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class CopyLock {
    private static final Map<String, Lock> ColorUtilsCompanion = new HashMap();
    public final boolean ColorUtils;
    public final File FlutterError;
    public FileChannel IsEnabledMessage;
    public final Lock IsEnabledMessageCompanion;

    public CopyLock(String str, File file, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".lck");
        File file2 = new File(file, sb.toString());
        this.FlutterError = file2;
        this.IsEnabledMessageCompanion = IsEnabledMessageCompanion(file2.getAbsolutePath());
        this.ColorUtils = z;
    }

    private static Lock IsEnabledMessageCompanion(String str) {
        Lock reentrantLock;
        Map<String, Lock> map = ColorUtilsCompanion;
        synchronized (map) {
            reentrantLock = map.get(str);
            if (reentrantLock == null) {
                reentrantLock = new ReentrantLock();
                map.put(str, reentrantLock);
            }
        }
        return reentrantLock;
    }
}
