package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.dynatrace.android.agent.Global;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
public final class AFb1iSDK {
    private static String AFInAppEventParameterName;

    private static String AFInAppEventType(File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        byte[] bArr;
        byte[] bArr2;
        IOException e;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
            }
        } catch (IOException e2) {
            e = e2;
            bArr = null;
        }
        try {
            try {
                bArr2 = new byte[(int) randomAccessFile.length()];
                try {
                    randomAccessFile.readFully(bArr2);
                    randomAccessFile.close();
                    try {
                        randomAccessFile.close();
                    } catch (IOException e3) {
                        AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e3);
                    }
                } catch (IOException e4) {
                    e = e4;
                    bArr = bArr2;
                    e = e;
                    randomAccessFile2 = randomAccessFile;
                    AFLogger.afErrorLog("Exception while reading InstallationFile: ", e);
                    if (randomAccessFile2 != null) {
                        try {
                            randomAccessFile2.close();
                        } catch (IOException e5) {
                            AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e5);
                        }
                    }
                    bArr2 = bArr;
                }
            } catch (IOException e6) {
                e = e6;
                bArr2 = null;
            }
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            return new String(bArr2, Charset.defaultCharset());
        } catch (Throwable th2) {
            th = th2;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException e7) {
                    AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e7);
                }
            }
            throw th;
        }
    }

    public static String AFKeystoreWrapper(AFd1nSDK aFd1nSDK, AFd1xSDK aFd1xSDK) {
        synchronized (AFb1iSDK.class) {
            if (aFd1nSDK.AFKeystoreWrapper == null) {
                return AFInAppEventParameterName;
            }
            if (AFInAppEventParameterName == null) {
                String strAFInAppEventType = aFd1xSDK.AFInAppEventType("AF_INSTALLATION", (String) null);
                if (strAFInAppEventType != null) {
                    AFInAppEventParameterName = strAFInAppEventType;
                } else {
                    try {
                        File file = new File(aFd1nSDK.AFKeystoreWrapper.getFilesDir(), "AF_INSTALLATION");
                        if (file.exists()) {
                            AFInAppEventParameterName = AFInAppEventType(file);
                            file.delete();
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            StringBuilder sb = new StringBuilder();
                            sb.append(jCurrentTimeMillis);
                            sb.append(Global.HYPHEN);
                            sb.append(Math.abs(new SecureRandom().nextLong()));
                            AFInAppEventParameterName = sb.toString();
                        }
                        aFd1xSDK.valueOf("AF_INSTALLATION", AFInAppEventParameterName);
                    } catch (Exception e) {
                        AFLogger.afErrorLog("Error getting AF unique ID", e);
                    }
                }
                if (AFInAppEventParameterName != null) {
                    AppsFlyerProperties.getInstance().set("uid", AFInAppEventParameterName);
                }
            }
            return AFInAppEventParameterName;
        }
    }
}
