package com.tencent.youtu.sdkkitframework.common;

import android.text.TextUtils;
import android.util.Log;
import com.dynatrace.android.agent.Global;
import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes10.dex */
public final class YtLogger {
    public static final int DEBUG_LEVEL = 4;
    public static final int ERROR_LEVEL = 0;
    public static final int INFO_LEVEL = 2;
    public static final int ONLINE_LEVEL = -1000;
    public static final int VERB_LEVEL = 5;
    public static final int WARN_LEVEL = 1;
    public static String localLogPath;
    public static DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss.SSS");
    public static IYtLoggerListener loggerListener = null;
    public static boolean needLogFile = false;
    public static String keywords = null;
    public static File localFile = null;
    public static int currentLogLevel = 0;
    public static String lastLogMessage = "";
    public static ExecutorService mExecutorService = Executors.newSingleThreadExecutor();

    public interface IYtLoggerListener {
        void log(String str, String str2);
    }

    public static File getLogFile(String str) {
        File file = new File(str);
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(dateFormat.format(new Date()));
        sb.append(".log");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(file.getPath());
        sb2.append(File.separator);
        sb2.append(string);
        File file2 = new File(sb2.toString());
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return file2;
    }

    public static void setLogLevel(int i) {
        currentLogLevel = i != -1000 ? Math.min(i, Math.max(i, 0)) : -1000;
    }

    public static void setNeedLogFile(boolean z, String str, String str2) {
        if (TextUtils.isEmpty(localLogPath)) {
            needLogFile = false;
            w("YTLog", "file saved must put path", null);
            return;
        }
        needLogFile = z;
        if (z) {
            keywords = str2;
            localLogPath = str;
            localFile = getLogFile(str);
        }
    }

    public static void showLog(int i, String str, String str2, Throwable th) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str2);
        if (th != null) {
            stringBuffer.append(Log.getStackTraceString(th));
        }
        String string = stringBuffer.toString();
        IYtLoggerListener iYtLoggerListener = loggerListener;
        if (iYtLoggerListener != null) {
            iYtLoggerListener.log(str, string);
        }
        String str3 = localLogPath;
        if (str3 == null || "".equals(str3) || !needLogFile) {
            return;
        }
        buildMessageForLocalLogFile(i, str, string);
    }

    public static void writeFile(final File file, final String str) {
        if (TextUtils.isEmpty(keywords) || !str.contains(keywords)) {
            return;
        }
        mExecutorService.submit(new Runnable() { // from class: com.tencent.youtu.sdkkitframework.common.YtLogger.1
            /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() throws java.lang.Throwable {
                /*
                    r7 = this;
                    r0 = 0
                    java.io.PrintWriter r1 = new java.io.PrintWriter     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    java.io.BufferedWriter r2 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    java.io.FileWriter r3 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    java.io.File r4 = r1     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    r5 = 1
                    r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    r2.<init>(r3)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    r1.<init>(r2)     // Catch: java.lang.Throwable -> L26 java.lang.Exception -> L28
                    java.lang.String r0 = r2     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
                    r1.println(r0)     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
                    r1.flush()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L21
                    r1.close()
                    return
                L1f:
                    r0 = move-exception
                    goto L36
                L21:
                    r0 = move-exception
                    r6 = r1
                    r1 = r0
                    r0 = r6
                    goto L29
                L26:
                    r1 = move-exception
                    goto L39
                L28:
                    r1 = move-exception
                L29:
                    r1.printStackTrace()     // Catch: java.lang.Throwable -> L32
                    if (r0 == 0) goto L31
                    r0.close()
                L31:
                    return
                L32:
                    r1 = move-exception
                    r6 = r1
                    r1 = r0
                    r0 = r6
                L36:
                    r6 = r1
                    r1 = r0
                    r0 = r6
                L39:
                    if (r0 == 0) goto L3e
                    r0.close()
                L3e:
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.common.YtLogger.AnonymousClass1.run():void");
            }
        });
    }

    public static void d(String str, Object obj) {
        if (currentLogLevel >= 4) {
            StringBuilder sb = new StringBuilder("[YTLog]-[DEBUG]-");
            sb.append(obj);
            showLog(4, str, sb.toString());
        }
    }

    public static void e(String str, String str2, Throwable th) {
        int i = currentLogLevel;
        if (i >= 0 || i == -1000) {
            StringBuilder sb = new StringBuilder("[YTLog]-[ERROR]-");
            sb.append(str2);
            showLog(0, str, sb.toString(), th);
        }
    }

    public static void i(String str, String str2) {
        if (currentLogLevel >= 2) {
            StringBuilder sb = new StringBuilder("[YTLog]-[INFO]-");
            sb.append(str2);
            showLog(2, str, sb.toString());
        }
    }

    public static void o(String str, Object obj) {
        int i = currentLogLevel;
        if (i == -1000 || i == 4) {
            StringBuilder sb = new StringBuilder("[YTLog]-[ONLINE]-");
            sb.append(System.currentTimeMillis());
            sb.append(Global.HYPHEN);
            sb.append(obj);
            showLog(-1000, str, sb.toString());
        }
    }

    public static void save2File(String str) {
        File file = localFile;
        if (file != null) {
            writeFile(file, str);
        }
    }

    public static void v(String str, Object obj) {
        if (currentLogLevel >= 5) {
            StringBuilder sb = new StringBuilder("[YTLog]-[VERB]-");
            sb.append(obj);
            showLog(5, str, sb.toString());
        }
    }

    public static void w(String str, String str2, Throwable th) {
        int i = currentLogLevel;
        if (i > 0 || i == -1000) {
            StringBuilder sb = new StringBuilder("[YTLog]-[WARN]-");
            sb.append(str2);
            showLog(1, str, sb.toString(), th);
        }
    }

    public static void buildMessageForLocalLogFile(int i, String str, String str2) {
        int i2;
        if (i == 0 || i == 1 || (i2 = currentLogLevel) == 4 || ((i2 == 2 && i != 4) || (i2 == -1000 && i == -1000))) {
            StringBuffer stringBuffer = new StringBuffer();
            if (i == -1000) {
                stringBuffer.append("[ONLINE]");
            } else if (i == 0) {
                stringBuffer.append("[ERROR]");
            } else if (i == 1) {
                stringBuffer.append("[WARN]");
            } else if (i == 2) {
                stringBuffer.append("[INFO]");
            } else if (i == 4) {
                stringBuffer.append("[DEBUG]");
            } else if (i == 5) {
                stringBuffer.append("[VERB]");
            }
            stringBuffer.append(dateFormat.format(new Date()));
            stringBuffer.append("        ");
            stringBuffer.append(str);
            stringBuffer.append("    ");
            stringBuffer.append(str2);
            save2File(stringBuffer.toString());
        }
    }

    public static void setNeedLogFile(boolean z, String str) {
        setNeedLogFile(z, str, null);
    }

    public static void showLog(int i, String str, String str2) {
        IYtLoggerListener iYtLoggerListener = loggerListener;
        if (iYtLoggerListener != null) {
            iYtLoggerListener.log(str, str2);
        }
        String str3 = localLogPath;
        if (str3 != null && !"".equals(str3) && needLogFile) {
            buildMessageForLocalLogFile(i, str, str2);
        }
        if (lastLogMessage.equals(str2)) {
            return;
        }
        lastLogMessage = str2;
    }

    public static void setLoggerListener(IYtLoggerListener iYtLoggerListener) {
        loggerListener = iYtLoggerListener;
    }
}
