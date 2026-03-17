package com.tencent.could.component.common.ai.log;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.dynatrace.android.agent.Global;
import com.google.maps.android.BuildConfig;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes10.dex */
public class c extends Handler {
    public SimpleDateFormat a;
    public Date b;
    public AiLogConfig c;
    public f d;
    public WeakReference<Context> e;

    public c(Looper looper, AiLogConfig aiLogConfig, Context context) {
        super(looper);
        this.c = aiLogConfig;
        this.e = new WeakReference<>(context);
    }

    public final void a(String str) {
        File file;
        File file2;
        WeakReference<Context> weakReference = this.e;
        Context context = weakReference == null ? null : weakReference.get();
        if (context == null) {
            return;
        }
        if (this.d == null) {
            this.d = new f(context);
        }
        f fVar = this.d;
        if (fVar == null) {
            return;
        }
        if (fVar.b == null || (file2 = fVar.a) == null || !file2.exists()) {
            f fVar2 = this.d;
            boolean zIsUseExternalFile = this.c.isUseExternalFile();
            String dirLog = this.c.getDirLog();
            String logName = this.c.getLogName();
            boolean zIsUseOriginFileName = this.c.isUseOriginFileName();
            WeakReference<Context> weakReference2 = fVar2.c;
            if (weakReference2 == null) {
                return;
            }
            if (zIsUseExternalFile && !com.tencent.could.component.common.ai.utils.a.a(weakReference2.get())) {
                return;
            }
            if (!zIsUseOriginFileName) {
                StringBuilder sb = new StringBuilder();
                sb.append(logName);
                sb.append(Global.HYPHEN);
                sb.append(new SimpleDateFormat("yyyy-MM-dd").format(new Date(System.currentTimeMillis())));
                sb.append(".ailog");
                logName = sb.toString();
            }
            File file3 = new File(dirLog, logName);
            fVar2.a = file3;
            if (!file3.exists()) {
                try {
                    File file4 = new File(dirLog);
                    if (!file4.exists()) {
                        file4.mkdirs();
                    }
                    fVar2.a.createNewFile();
                } catch (Exception e) {
                    e.getMessage();
                    fVar2.a();
                    return;
                }
            }
            try {
                fVar2.b = new BufferedWriter(new FileWriter(fVar2.a, true));
            } catch (Exception e2) {
                e2.getMessage();
                fVar2.a();
                return;
            }
        }
        f fVar3 = this.d;
        if (fVar3 == null || fVar3.b == null || (file = fVar3.a) == null || !file.exists()) {
            return;
        }
        f fVar4 = this.d;
        if (fVar4.b != null) {
            try {
                fVar4.b.write(str);
                fVar4.b.newLine();
                fVar4.b.flush();
            } catch (Exception e3) {
                e3.getMessage();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x003a  */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleMessage(android.os.Message r4) throws java.lang.Throwable {
        /*
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            int r0 = r4.what
            r1 = 1
            if (r0 != r1) goto L40
            java.lang.Object r4 = r4.obj
            boolean r0 = r4 instanceof com.tencent.could.component.common.ai.log.d
            if (r0 == 0) goto L40
            r0 = 0
            com.tencent.could.component.common.ai.log.d r4 = (com.tencent.could.component.common.ai.log.d) r4     // Catch: java.lang.Throwable -> L22 java.lang.Exception -> L24
            java.lang.String r0 = r3.a(r4)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            r3.a(r0)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L1d
            if (r4 == 0) goto L40
            goto L2b
        L1b:
            r0 = move-exception
            goto L35
        L1d:
            r0 = move-exception
            r2 = r0
            r0 = r4
            r4 = r2
            goto L25
        L22:
            r4 = move-exception
            goto L38
        L24:
            r4 = move-exception
        L25:
            r4.getMessage()     // Catch: java.lang.Throwable -> L31
            if (r0 == 0) goto L40
            r4 = r0
        L2b:
            com.tencent.could.component.common.ai.log.e r0 = com.tencent.could.component.common.ai.log.e.a.a
            r0.a(r4)
            return
        L31:
            r4 = move-exception
            r2 = r0
            r0 = r4
            r4 = r2
        L35:
            r2 = r0
            r0 = r4
            r4 = r2
        L38:
            if (r0 == 0) goto L3f
            com.tencent.could.component.common.ai.log.e r1 = com.tencent.could.component.common.ai.log.e.a.a
            r1.a(r0)
        L3f:
            throw r4
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.component.common.ai.log.c.handleMessage(android.os.Message):void");
    }

    public final String a(d dVar) {
        if (this.c.isRecordLogContentOnly()) {
            return dVar.d;
        }
        long j = dVar.b;
        if (this.a == null) {
            this.a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        }
        if (this.b == null) {
            this.b = new Date();
        }
        this.b.setTime(j);
        StringBuilder sb = new StringBuilder(this.a.format(this.b));
        sb.append(" ");
        sb.append(dVar.e);
        sb.append("/");
        sb.append(dVar.f);
        int i = dVar.a;
        StringBuilder sb2 = new StringBuilder(" ");
        switch (i) {
            case 2:
                sb2.append("VERBOSE");
                break;
            case 3:
                sb2.append("DEBUG");
                break;
            case 4:
                sb2.append("INFO");
                break;
            case 5:
                sb2.append("WARN");
                break;
            case 6:
                sb2.append("ERROR");
                break;
            case 7:
                sb2.append("ASSERT");
                break;
            default:
                sb2.append(BuildConfig.TRAVIS);
                break;
        }
        sb.append(sb2.toString());
        sb.append("/");
        sb.append(dVar.c);
        sb.append(": ");
        sb.append(dVar.d);
        return sb.toString();
    }
}
