package com.tencent.youtu.sdkkitframework.common;

import android.os.Environment;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.Date;

/* JADX INFO: loaded from: classes10.dex */
public class LogWriter {
    public static final String LOGFILE_TAG_NAME = "logfile";
    public static final String LOG_CONFIGFILE_NAME = "log.properties";
    public static LogWriter logWriter;
    public final String a;
    public PrintWriter b;
    public String c;
    public String d;

    public LogWriter() throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory());
        sb.append(File.separator);
        sb.append("NativeLog");
        sb.append(File.separator);
        sb.append("default.log");
        this.a = sb.toString();
        a();
    }

    public static void main(String[] strArr) {
        try {
            LogWriter logWriter2 = getLogWriter("./workspace/temp/logger.log", "./workspace");
            logWriter2.log("First log!");
            logWriter2.log("第二个日志信息");
            logWriter2.log("Third log");
            logWriter2.log("第四个日志信息");
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < 1000000; i++) {
                stringBuffer.append("tableaA|device_number|13701010").append(i).append(";\n");
            }
            String string = stringBuffer.toString();
            long jCurrentTimeMillis = System.currentTimeMillis();
            logWriter2.log(string);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            PrintStream printStream = System.out;
            StringBuilder sb = new StringBuilder();
            sb.append("总消耗时间：");
            sb.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            printStream.println(sb.toString());
            logWriter2.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() throws java.lang.Exception {
        /*
            r5 = this;
            java.lang.String r0 = "无法打开属性配置文件: log.properties"
            java.lang.String r1 = "init()"
            java.lang.String r2 = "LogWriter"
            com.tencent.youtu.sdkkitframework.common.YtLogger.d(r2, r1)
            java.io.File r1 = new java.io.File
            java.lang.String r3 = r5.d
            r1.<init>(r3)
            boolean r3 = r1.exists()
            if (r3 != 0) goto L19
            r1.mkdir()
        L19:
            java.lang.String r1 = r5.c
            if (r1 != 0) goto L4f
            java.util.Properties r1 = new java.util.Properties     // Catch: java.io.IOException -> L41
            r1.<init>()     // Catch: java.io.IOException -> L41
            java.lang.Class r3 = r5.getClass()     // Catch: java.io.IOException -> L41
            java.lang.String r4 = "log.properties"
            java.io.InputStream r3 = r3.getResourceAsStream(r4)     // Catch: java.io.IOException -> L41
            if (r3 == 0) goto L3b
            r1.load(r3)     // Catch: java.io.IOException -> L41
            r3.close()     // Catch: java.io.IOException -> L41
            java.lang.String r3 = "logfile"
            java.lang.String r0 = r1.getProperty(r3)     // Catch: java.io.IOException -> L41
            goto L47
        L3b:
            java.io.PrintStream r1 = java.lang.System.err     // Catch: java.io.IOException -> L41
            r1.println(r0)     // Catch: java.io.IOException -> L41
            goto L46
        L41:
            java.io.PrintStream r1 = java.lang.System.err
            r1.println(r0)
        L46:
            r0 = 0
        L47:
            r5.c = r0
            if (r0 != 0) goto L4f
            java.lang.String r0 = r5.a
            r5.c = r0
        L4f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "logFileName: "
            r0.<init>(r1)
            java.lang.String r1 = r5.c
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.youtu.sdkkitframework.common.YtLogger.d(r2, r0)
            java.io.File r0 = new java.io.File
            java.lang.String r1 = r5.c
            r0.<init>(r1)
            java.io.PrintWriter r1 = new java.io.PrintWriter     // Catch: java.io.IOException -> L8f
            java.io.FileWriter r2 = new java.io.FileWriter     // Catch: java.io.IOException -> L8f
            r3 = 0
            r2.<init>(r0, r3)     // Catch: java.io.IOException -> L8f
            r3 = 1
            r1.<init>(r2, r3)     // Catch: java.io.IOException -> L8f
            r5.b = r1     // Catch: java.io.IOException -> L8f
            java.io.PrintStream r1 = java.lang.System.out     // Catch: java.io.IOException -> L8f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L8f
            java.lang.String r3 = "日志文件的位置："
            r2.<init>(r3)     // Catch: java.io.IOException -> L8f
            java.lang.String r3 = r0.getAbsolutePath()     // Catch: java.io.IOException -> L8f
            r2.append(r3)     // Catch: java.io.IOException -> L8f
            java.lang.String r2 = r2.toString()     // Catch: java.io.IOException -> L8f
            r1.println(r2)     // Catch: java.io.IOException -> L8f
            return
        L8f:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "无法打开日志文件:"
            r2.<init>(r3)
            java.lang.String r0 = r0.getAbsolutePath()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.Exception r2 = new java.lang.Exception
            r2.<init>(r0, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.common.LogWriter.a():void");
    }

    public void log(String str) {
        synchronized (this) {
            PrintWriter printWriter = this.b;
            StringBuilder sb = new StringBuilder();
            sb.append(new Date());
            sb.append(": ");
            sb.append(str);
            printWriter.println(sb.toString());
        }
    }

    public static LogWriter getLogWriter() {
        LogWriter logWriter2;
        synchronized (LogWriter.class) {
            if (logWriter == null) {
                logWriter = new LogWriter();
            }
            logWriter2 = logWriter;
        }
        return logWriter2;
    }

    public void log(Exception exc) {
        synchronized (this) {
            PrintWriter printWriter = this.b;
            StringBuilder sb = new StringBuilder();
            sb.append(new Date());
            sb.append(": ");
            printWriter.println(sb.toString());
            exc.printStackTrace(this.b);
        }
    }

    public void close() throws IOException {
        logWriter = null;
        PrintWriter printWriter = this.b;
        if (printWriter != null) {
            printWriter.close();
        }
    }

    public static LogWriter getLogWriter(String str, String str2) {
        LogWriter logWriter2;
        synchronized (LogWriter.class) {
            if (logWriter == null) {
                logWriter = new LogWriter(str, str2);
            }
            logWriter2 = logWriter;
        }
        return logWriter2;
    }

    public LogWriter(String str, String str2) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory());
        sb.append(File.separator);
        sb.append("NativeLog");
        sb.append(File.separator);
        sb.append("default.log");
        this.a = sb.toString();
        this.d = str2;
        this.c = str;
        a();
    }
}
