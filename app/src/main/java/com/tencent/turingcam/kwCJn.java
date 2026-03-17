package com.tencent.turingcam;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes10.dex */
public class kwCJn {
    public static String a(Context context, String str) {
        ZipFile zipFile;
        PackageManager packageManager;
        PackageInfo packageArchiveInfo;
        InputStream inputStream = null;
        try {
            packageManager = context.getApplicationContext().getPackageManager();
        } catch (Throwable unused) {
        }
        String nodeValue = (packageManager == null || (packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 0)) == null) ? null : packageArchiveInfo.packageName;
        if (nodeValue != null) {
            return nodeValue;
        }
        try {
            try {
                zipFile = new ZipFile(str);
                try {
                    inputStream = zipFile.getInputStream(zipFile.getEntry("AndroidManifest.xml"));
                    nodeValue = new wheT7().a(inputStream).getChildNodes().item(0).getAttributes().getNamedItem("package").getNodeValue();
                    fenkF.a(inputStream);
                    AtomicReference<String> atomicReference = YVsFX.a;
                    if (Integer.parseInt(Build.VERSION.SDK) >= 19) {
                        fenkF.a(zipFile);
                    } else {
                        zipFile.close();
                    }
                } catch (Throwable unused2) {
                    fenkF.a(inputStream);
                    AtomicReference<String> atomicReference2 = YVsFX.a;
                    if (Integer.parseInt(Build.VERSION.SDK) >= 19) {
                        fenkF.a(zipFile);
                    } else {
                        zipFile.close();
                    }
                }
            } catch (Throwable unused3) {
                zipFile = null;
            }
        } catch (Throwable unused4) {
        }
        return nodeValue;
    }
}
