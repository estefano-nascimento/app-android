package br.com.topaz.l0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.k0.f;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private Context a;
    private br.com.topaz.k0.d b;
    private OFDException c;
    private final Map<String, String> d;

    public f d(String str) {
        try {
            ApplicationInfo applicationInfo = this.a.getPackageManager().getApplicationInfo(str, 0);
            PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(applicationInfo.packageName, 0);
            f fVar = new f();
            fVar.d(applicationInfo.packageName);
            fVar.e(applicationInfo.sourceDir);
            fVar.a(new Date(packageInfo.firstInstallTime));
            fVar.b(new Date(packageInfo.lastUpdateTime));
            fVar.b(b(applicationInfo));
            if (this.a.getPackageManager().getApplicationLabel(applicationInfo) != null) {
                fVar.f(this.a.getPackageManager().getApplicationLabel(applicationInfo).toString());
            }
            fVar.a(a(applicationInfo));
            fVar.a(Boolean.valueOf((applicationInfo.flags & 1) != 0));
            fVar.a(this.b.a(fVar.g()));
            fVar.c(this.b.c(fVar.g()));
            fVar.g(this.b.d(fVar.g()));
            return fVar;
        } catch (Exception e) {
            this.c.b(e, "069");
            return null;
        }
    }

    public long c(String str) {
        try {
            return this.a.getPackageManager().getPackageInfo(str, 0).firstInstallTime;
        } catch (Exception unused) {
            return 0L;
        }
    }

    public List<f> b() {
        ArrayList arrayList = new ArrayList();
        for (ApplicationInfo applicationInfo : this.a.getPackageManager().getInstalledApplications(128)) {
            try {
                PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(applicationInfo.packageName, 0);
                f fVar = new f();
                fVar.d(applicationInfo.packageName);
                fVar.e(applicationInfo.sourceDir);
                fVar.a(new Date(packageInfo.firstInstallTime));
                fVar.b(new Date(packageInfo.lastUpdateTime));
                fVar.b(b(applicationInfo));
                fVar.a(a(applicationInfo));
                fVar.a(Boolean.valueOf((applicationInfo.flags & 1) != 0));
                arrayList.add(fVar);
            } catch (Exception e) {
                this.c.b(e, "068");
            }
        }
        return arrayList;
    }

    public String b(String str) {
        try {
            return this.a.getPackageManager().getApplicationLabel(this.a.getPackageManager().getApplicationInfo(str, 128)).toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public List<byte[]> a(ApplicationInfo applicationInfo) {
        ArrayList arrayList = new ArrayList();
        try {
            Signature[] signatureArr = this.a.getPackageManager().getPackageInfo(applicationInfo.packageName, 64).signatures;
            if (signatureArr != null && signatureArr.length != 0) {
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                return arrayList;
            }
            return null;
        } catch (Exception e) {
            this.c.b(e, "071");
            return null;
        }
    }

    public List<f> a() {
        ArrayList arrayList = new ArrayList();
        try {
            for (ApplicationInfo applicationInfo : this.a.getPackageManager().getInstalledApplications(128)) {
                f fVar = new f();
                fVar.d(applicationInfo.packageName);
                fVar.a(a(applicationInfo));
                arrayList.add(fVar);
            }
        } catch (Exception e) {
            this.c.b(e, "070");
        }
        return arrayList;
    }

    private String b(ApplicationInfo applicationInfo) {
        int i;
        String strA;
        try {
            i = Build.VERSION.SDK_INT;
            strA = a(i >= 30 ? this.a.getPackageManager().getInstallSourceInfo(applicationInfo.packageName).getInstallingPackageName() : this.a.getPackageManager().getInstallerPackageName(applicationInfo.packageName));
        } catch (Exception unused) {
        }
        if (strA != null) {
            return strA;
        }
        if (!applicationInfo.sourceDir.contains("base.") && (applicationInfo.flags & 1) != 0) {
            return "4";
        }
        if ((applicationInfo.flags & 128) != 0) {
            return "5";
        }
        if ((i >= 30 && (!applicationInfo.sourceDir.contains("/data/app") || !applicationInfo.sourceDir.contains("/~~"))) || (i < 30 && (applicationInfo.sourceDir.contains("oem/app/") || applicationInfo.sourceDir.contains("oem/priv-app") || applicationInfo.sourceDir.contains("vendor/app/") || applicationInfo.sourceDir.contains("vendor/priv-app/")))) {
            return "6";
        }
        int i2 = applicationInfo.flags;
        return ((i2 & 2) == 0 && (i2 & 256) == 0) ? "" : "7";
    }

    private String a(String str) {
        if (str != null) {
            return this.d.containsKey(str) ? this.d.get(str) : str;
        }
        return null;
    }

    public a(Context context, OFDException oFDException) {
        HashMap map = new HashMap();
        this.d = map;
        this.a = context;
        this.b = new br.com.topaz.k0.d(context);
        this.c = oFDException;
        v vVar = new v();
        map.put(vVar.a(210), "1");
        map.put(vVar.a(Primes.SMALL_FACTOR_LIMIT), "1");
        map.put(vVar.a(212), "2");
        map.put(vVar.a(213), "3");
    }
}
