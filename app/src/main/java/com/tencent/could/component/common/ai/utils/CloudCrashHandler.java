package com.tencent.could.component.common.ai.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.text.TextUtils;
import com.dynatrace.android.agent.Global;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.maps.android.BuildConfig;
import com.tencent.could.component.common.ai.callback.CrashListener;
import com.tencent.could.component.common.ai.eventreport.api.EventReporter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class CloudCrashHandler implements Thread.UncaughtExceptionHandler {
    public static String TAG;
    public static CloudCrashHandler crashHandler;
    public static Date curDate;
    public static SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
    public static String str;
    public WeakReference<Context> contextWeakReference;
    public List<CrashListener> crashListeners;
    public Thread.UncaughtExceptionHandler defaultHandler;
    public Map<String, String> infos = new HashMap();
    public String crashInfoTag = AppMeasurement.CRASH_ORIGIN;
    public boolean isFilter = false;
    public String filterString = "";
    public boolean isReleaseType = false;
    public volatile boolean isWriterCrash = false;

    static {
        Date date = new Date(System.currentTimeMillis());
        curDate = date;
        str = formatter.format(date);
        TAG = "CloudCrashHandler";
    }

    private void collectDeviceInfo(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 1);
            if (packageInfo != null) {
                String str2 = packageInfo.versionName == null ? BuildConfig.TRAVIS : packageInfo.versionName;
                StringBuilder sb = new StringBuilder();
                sb.append(packageInfo.versionCode);
                String string = sb.toString();
                this.infos.put("versionName", str2);
                this.infos.put("versionCode", string);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    private boolean handleException(Throwable th) {
        Context context;
        if (th == null || (context = getContext()) == null || this.isWriterCrash) {
            return false;
        }
        this.isWriterCrash = true;
        collectDeviceInfo(context);
        saveCrashInfo2File(context, th);
        return false;
    }

    private String saveCrashInfo2File(Context context, Throwable th) {
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry<String, String> entry : this.infos.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            StringBuilder sb = new StringBuilder();
            sb.append(key);
            sb.append("=");
            sb.append(value);
            sb.append(Global.NEWLINE);
            stringBuffer.append(sb.toString());
        }
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
                cause.printStackTrace(printWriter);
            }
            printWriter.close();
            String string = stringWriter.toString();
            stringWriter.close();
            String string2 = "";
            if (TextUtils.isEmpty(string)) {
                return "";
            }
            if (this.isFilter && !string.contains(this.filterString)) {
                return "";
            }
            sendCrashCallBack(string);
            stringBuffer.append(string);
            String string3 = stringBuffer.toString();
            EventReporter.getInstance().doReportErrorInfo("Crash", string3, "");
            if (this.isReleaseType) {
                return "";
            }
            File externalCacheDir = context.getExternalCacheDir();
            if (externalCacheDir != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(externalCacheDir);
                sb2.append(File.separator);
                sb2.append(this.crashInfoTag);
                sb2.append(File.separator);
                string2 = sb2.toString();
            }
            if (TextUtils.isEmpty(string2)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(context.getCacheDir().getAbsolutePath());
                sb3.append(File.separator);
                sb3.append(this.crashInfoTag);
                sb3.append(File.separator);
                string2 = sb3.toString();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb4 = new StringBuilder();
            sb4.append("crash-");
            sb4.append(str);
            sb4.append(Global.HYPHEN);
            sb4.append(jCurrentTimeMillis);
            sb4.append(".log");
            String string4 = sb4.toString();
            File file = new File(string2);
            if (!file.exists()) {
                file.mkdirs();
            }
            StringBuilder sb5 = new StringBuilder();
            sb5.append(string2);
            sb5.append(string4);
            FileOutputStream fileOutputStream = new FileOutputStream(sb5.toString());
            fileOutputStream.write(string3.getBytes());
            fileOutputStream.close();
            return string4;
        } catch (Exception unused) {
            return null;
        }
    }

    public void init(Context context, String str2, boolean z, String str3, boolean z2) {
        this.contextWeakReference = new WeakReference<>(context);
        this.crashInfoTag = str2;
        this.isReleaseType = z2;
        this.isFilter = z;
        this.filterString = str3;
        this.isWriterCrash = false;
        this.defaultHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        handleException(th);
        Thread.UncaughtExceptionHandler uncaughtDefaultHandler = getUncaughtDefaultHandler();
        if (uncaughtDefaultHandler != null) {
            uncaughtDefaultHandler.uncaughtException(thread, th);
            return;
        }
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException unused) {
        }
        Process.killProcess(Process.myPid());
        System.exit(1);
    }

    public static CloudCrashHandler instance() {
        if (crashHandler == null) {
            crashHandler = new CloudCrashHandler();
        }
        return crashHandler;
    }

    public void addCrashListener(CrashListener crashListener) {
        if (this.crashListeners == null) {
            this.crashListeners = new ArrayList();
        }
        this.crashListeners.add(crashListener);
    }

    private Context getContext() {
        WeakReference<Context> weakReference = this.contextWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    private void sendCrashCallBack(String str2) {
        List<CrashListener> list = this.crashListeners;
        if (list == null) {
            return;
        }
        Iterator<CrashListener> it = list.iterator();
        while (it.hasNext()) {
            it.next().onCrash(str2);
        }
    }

    private Thread.UncaughtExceptionHandler getUncaughtDefaultHandler() {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.defaultHandler;
        if (uncaughtExceptionHandler == null) {
            return null;
        }
        return uncaughtExceptionHandler;
    }
}
