package com.dynatrace.android.agent.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import com.dynatrace.android.agent.Global;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class Utility {
    public static final int GLOBAL_CHAR_LIMIT = 250;
    private static final String LOGTAG = Global.LOG_PREFIX + "Utility";
    private static AtomicInteger eventSeqNumber = new AtomicInteger(1);
    private static AtomicLong nextTagId = new AtomicLong(0);

    public static long getNextTagId() {
        return nextTagId.incrementAndGet();
    }

    public static int getEventSeqNum() {
        return eventSeqNumber.getAndIncrement();
    }

    public static void resetEventSeqNum() {
        eventSeqNumber.set(1);
    }

    public static int getAppTargetSdk(Context context) {
        ApplicationInfo applicationInfo;
        if (context == null) {
            return 0;
        }
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(0L));
            } else {
                applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
            }
        } catch (Exception unused) {
            applicationInfo = null;
        }
        if (applicationInfo != null) {
            return applicationInfo.targetSdkVersion;
        }
        return 0;
    }

    public static String getCPUInfo() throws Throwable {
        InputStream inputStream;
        InputStream inputStream2;
        int i;
        Process processStart;
        String[] strArrSplit;
        String str = "";
        Process process = null;
        inputStream = null;
        InputStream inputStream3 = null;
        Process process2 = null;
        try {
            try {
                i = 0;
                processStart = new ProcessBuilder("/system/bin/cat", "/proc/cpuinfo").start();
            } catch (IOException unused) {
                inputStream2 = null;
            } catch (Throwable th) {
                th = th;
                inputStream = null;
            }
            try {
                inputStream3 = processStart.getInputStream();
                byte[] bArr = new byte[1024];
                String str2 = "";
                while (inputStream3.read(bArr) != -1) {
                    str2 = str2 + new String(bArr).trim();
                }
                strArrSplit = str2.split(Global.NEWLINE);
            } catch (IOException unused2) {
                InputStream inputStream4 = inputStream3;
                process2 = processStart;
                inputStream2 = inputStream4;
                if (process2 != null) {
                    process2.destroy();
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                return str;
            } catch (Throwable th2) {
                th = th2;
                InputStream inputStream5 = inputStream3;
                process = processStart;
                inputStream = inputStream5;
                if (process != null) {
                    process.destroy();
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (IOException unused4) {
        }
        if (strArrSplit != null && strArrSplit.length >= 1) {
            int length = strArrSplit.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                String cpuInfo = parseCpuInfo(strArrSplit[i]);
                if (cpuInfo != null) {
                    str = cpuInfo;
                    break;
                }
                i++;
            }
            if (processStart != null) {
                processStart.destroy();
            }
            if (inputStream3 != null) {
                inputStream3.close();
            }
            return str;
        }
        if (processStart != null) {
            processStart.destroy();
        }
        if (inputStream3 != null) {
            try {
                inputStream3.close();
            } catch (IOException unused5) {
            }
        }
        return "";
    }

    private static String parseCpuInfo(String str) {
        String[] strArrSplit;
        String str2;
        String str3;
        String strTrim;
        if (str == null || (strArrSplit = str.split(Global.COLON)) == null || strArrSplit.length <= 1 || (str2 = strArrSplit[0]) == null) {
            return null;
        }
        if (str2.startsWith("Processor")) {
            String str4 = strArrSplit[1];
            if (str4 == null) {
                return null;
            }
            strTrim = str4.replaceAll(" Processor ", " ").trim();
        } else {
            if (!strArrSplit[0].startsWith("vendor_id") || (str3 = strArrSplit[1]) == null) {
                return null;
            }
            strTrim = str3.trim();
        }
        return strTrim;
    }

    public static boolean isValidEventName(String str, int i) {
        int length;
        return str != null && (length = str.trim().length()) >= 1 && length <= i;
    }

    public static String truncateString(String str, int i) {
        if (str == null) {
            return null;
        }
        return str.length() > i ? str.substring(0, i) : str;
    }

    public static String truncateWebRequest(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(Global.QUESTION);
        if (iIndexOf < 0 || 250 < iIndexOf) {
            iIndexOf = 250;
        }
        return str.length() > iIndexOf ? str.substring(0, iIndexOf) : str;
    }

    public static int parseInt(String str, String str2, int i, int i2, int i3, boolean z) {
        if (str2 != null && !str2.isEmpty()) {
            try {
                int i4 = Integer.parseInt(str2);
                if (i4 < i) {
                    if (Global.DEBUG) {
                        zlogD(LOGTAG, String.format("%s value of %s is not within the range of %s and %s", str, str2, Integer.valueOf(i), Integer.valueOf(i2)));
                    }
                    return z ? i3 : i;
                }
                if (i4 <= i2) {
                    return i4;
                }
                if (Global.DEBUG) {
                    zlogD(LOGTAG, String.format("%s value of %s is not within the range of %s and %s", str, str2, Integer.valueOf(i), Integer.valueOf(i2)));
                }
                return z ? i3 : i2;
            } catch (NumberFormatException e) {
                if (Global.DEBUG) {
                    zlogE(LOGTAG, str, e);
                }
            }
        }
        return i3;
    }

    public static int parseInt(String str, String str2, int i, int i2, int i3) {
        return parseInt(str, str2, i, i2, i3, false);
    }

    public static int parseInt(Map<String, String> map, String str, int i, int i2, int i3, boolean z) {
        return parseInt(str, map.get(str), i, i2, i3, z);
    }

    public static int parseInt(Map<String, String> map, String str, int i, int i2, int i3) {
        return parseInt(str, map.get(str), i, i2, i3);
    }

    public static Long parseLong(String str, String str2, long j, long j2) {
        if (str2 == null) {
            return null;
        }
        try {
            Long lValueOf = Long.valueOf(str2.trim());
            if (lValueOf.longValue() >= j && lValueOf.longValue() <= j2) {
                return lValueOf;
            }
            if (!Global.DEBUG) {
                return null;
            }
            zlogD(LOGTAG, String.format("%s value of %s is not within the range of %s and %s", str, str2, Long.valueOf(j), Long.valueOf(j2)));
            return null;
        } catch (NumberFormatException e) {
            if (Global.DEBUG) {
                zlogE(LOGTAG, str, e);
            }
            return null;
        }
    }

    public static Float parseFloat(String str, String str2, float f, float f2) {
        Float fValueOf;
        if (str2 == null) {
            return null;
        }
        try {
            fValueOf = Float.valueOf(Float.valueOf(str2.trim()).floatValue());
        } catch (NumberFormatException e) {
            if (Global.DEBUG) {
                zlogE(LOGTAG, str, e);
            }
            fValueOf = null;
        }
        if (fValueOf == null || (fValueOf.floatValue() >= f && fValueOf.floatValue() <= f2)) {
            return fValueOf;
        }
        if (!Global.DEBUG) {
            return null;
        }
        zlogD(LOGTAG, String.format("%s value of %s is not within the range of %s and %s", str, str2, Float.valueOf(f), Float.valueOf(f2)));
        return null;
    }

    public static byte[] readStream(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static boolean isIsolatedProcess() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Process.isIsolated();
        }
        try {
            return ((Boolean) Process.class.getDeclaredMethod("isIsolated", new Class[0]).invoke(null, new Object[0])).booleanValue();
        } catch (Exception e) {
            if (!Global.DEBUG) {
                return true;
            }
            zlogD(LOGTAG, "Error occurred determining process isolation state", e);
            return true;
        }
    }

    public static String urlEncode(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            if (Global.DEBUG) {
                zlogE(LOGTAG, e.toString());
            }
            return str.replaceAll("&", "%26").replaceAll("=", "%3D");
        }
    }

    public static Map<String, String> parseKeyValueString(String str) {
        HashMap map = new HashMap();
        for (String str2 : str.split("&")) {
            String[] strArrSplit = str2.split("=");
            if (strArrSplit.length != 2) {
                return null;
            }
            map.put(strArrSplit[0], strArrSplit[1]);
        }
        return map;
    }

    public static void zlogD(String str, String str2) {
        String str3 = getThreadId() + str2;
        int length = (str3.length() - 1) / 4000;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            Log.d(str, str3.substring(i * 4000, i2 * 4000));
            i = i2;
        }
        Log.d(str, str3.substring(i * 4000));
    }

    public static void zlogD(String str, String str2, Throwable th) {
        Log.d(str, getThreadId() + str2, th);
    }

    public static void zlogE(String str, String str2) {
        Log.e(str, getThreadId() + str2);
    }

    public static void zlogE(String str, String str2, Throwable th) {
        Log.e(str, getThreadId() + str2, th);
    }

    public static void zlogW(String str, String str2) {
        Log.w(str, getThreadId() + str2);
    }

    public static void zlogI(String str, String str2) {
        Log.i(str, getThreadId() + str2);
    }

    private static String getThreadId() {
        return String.format("#%d.", Long.valueOf(Thread.currentThread().getId()));
    }
}
