package com.google.android.gms.common.util;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import com.google.android.gms.common.internal.Preconditions;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class ProcessUtils {

    @Nullable
    private static String zza;
    private static int zzb;

    public static String getMyProcessName() throws Throwable {
        String str;
        String string;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads;
        if (zza == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                zza = Application.getProcessName();
            } else {
                int iMyPid = zzb;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    zzb = iMyPid;
                }
                String str2 = null;
                String strTrim = null;
                BufferedReader bufferedReader = null;
                BufferedReader bufferedReader2 = null;
                if (iMyPid > 0) {
                    try {
                        StringBuilder sb = new StringBuilder("/proc/");
                        sb.append(iMyPid);
                        sb.append("/cmdline");
                        string = sb.toString();
                        threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    } catch (IOException unused) {
                        str = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        BufferedReader bufferedReader3 = new BufferedReader(new FileReader(string));
                        try {
                            String line = bufferedReader3.readLine();
                            Preconditions.checkNotNull(line);
                            strTrim = line.trim();
                        } catch (IOException unused2) {
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader2 = bufferedReader3;
                            IOUtils.closeQuietly(bufferedReader2);
                            throw th;
                        }
                        str = strTrim;
                        bufferedReader = bufferedReader3;
                        IOUtils.closeQuietly(bufferedReader);
                        str2 = str;
                    } finally {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    }
                }
                zza = str2;
            }
        }
        return zza;
    }

    private ProcessUtils() {
    }
}
