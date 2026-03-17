package br.com.topaz.q;

import android.content.Context;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.ProxyInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.provider.Telephony;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import androidx.core.content.PermissionChecker;
import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.samsung.android.sdk.samsungpay.v2.SpayValidity;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private final Context a;
    private final g0 b;
    private final MidCrypt c;
    private final OFDException d;

    public boolean z() {
        try {
            NetworkInfo networkInfoB = b();
            if (networkInfoB != null) {
                return networkInfoB.isConnected();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public long y() {
        try {
            String strV = v();
            if (G() && strV != null) {
                return new StatFs(strV).getTotalBytes();
            }
            return 0L;
        } catch (Exception e) {
            this.d.b(e, "128");
            return 0L;
        }
    }

    public long x() {
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getDownloadCacheDirectory().getPath());
            return new StatFs(Environment.getDataDirectory().getAbsolutePath()).getTotalBytes() + statFs.getTotalBytes() + statFs2.getTotalBytes();
        } catch (Exception e) {
            this.d.b(e, "126");
            return 0L;
        }
    }

    public String w() {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                int iA = a("androidx.core.app.ActivityCompat");
                if (iA == -999) {
                    iA = a("android.support.v4.app.ActivityCompat");
                }
                if (iA == 0) {
                    TelephonyManager telephonyManager = (TelephonyManager) this.a.getSystemService("phone");
                    return telephonyManager.getSimSerialNumber() == null ? "" : telephonyManager.getSimSerialNumber();
                }
            }
        } catch (Exception e) {
            this.d.b(e, "135");
        }
        return "";
    }

    public br.com.topaz.m0.a u() {
        ProxyInfo proxyInfoT;
        try {
            if (!z() || (proxyInfoT = t()) == null) {
                return null;
            }
            br.com.topaz.m0.a aVar = new br.com.topaz.m0.a();
            aVar.a(proxyInfoT.getHost());
            aVar.b(String.valueOf(proxyInfoT.getPort()));
            aVar.a(a(proxyInfoT));
            aVar.c(b(proxyInfoT));
            return aVar;
        } catch (Exception unused) {
            return null;
        }
    }

    protected ProxyInfo t() {
        LinkProperties linkProperties;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.a.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) == null) {
                return null;
            }
            return linkProperties.getHttpProxy();
        } catch (Exception unused) {
            return null;
        }
    }

    public String s() {
        NetworkInfo networkInfoB;
        try {
            networkInfoB = b();
        } catch (Exception unused) {
            return "";
        }
        if (networkInfoB != null && networkInfoB.isConnected()) {
            if (networkInfoB.getType() == 1) {
                return "WIFI";
            }
            if (networkInfoB.getType() == 0) {
                int subtype = networkInfoB.getSubtype();
                switch (subtype) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return "2G";
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return "3G";
                    case 13:
                    case 18:
                    case 19:
                        return "4G";
                    case 20:
                        return "5G";
                    default:
                        StringBuilder sb = new StringBuilder("");
                        sb.append(subtype);
                        return sb.toString();
                }
                return "";
            }
            return "";
        }
        return "NOT_CONNECTED";
    }

    public String r() {
        return Build.MODEL;
    }

    public String q() {
        return Build.MANUFACTURER;
    }

    public String p() {
        try {
            return ((WifiManager) this.a.getSystemService("wifi")).getConnectionInfo().getMacAddress();
        } catch (Exception e) {
            this.d.b(e, "136");
            return "";
        }
    }

    public String o() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.a.getSystemService("phone");
            if (Build.VERSION.SDK_INT < 29) {
                this.a.checkSelfPermission("android.permission.READ_PHONE_STATE");
                return telephonyManager.getSubscriberId();
            }
        } catch (Exception e) {
            this.d.b(e, "130");
        }
        return "";
    }

    public String n() {
        try {
            String str = Build.HOST;
            return str != null ? str : "";
        } catch (Exception e) {
            this.d.b(e, "134");
            return "";
        }
    }

    public long m() {
        try {
            String strV = v();
            if (G() && strV != null) {
                return new StatFs(strV).getFreeBytes();
            }
            return 0L;
        } catch (Exception e) {
            this.d.b(e, "129");
            return 0L;
        }
    }

    public long l() {
        try {
            return new StatFs(Environment.getExternalStorageDirectory().getPath()).getFreeBytes();
        } catch (Exception e) {
            this.d.b(e, "127");
            return 0L;
        }
    }

    public String k() {
        return Telephony.Sms.getDefaultSmsPackage(this.a);
    }

    public String j() {
        return Build.VERSION.RELEASE;
    }

    public String i() {
        try {
            return String.valueOf(Build.VERSION.SDK_INT);
        } catch (Exception e) {
            this.d.b(e, "121");
            return "";
        }
    }

    public String h() {
        try {
            return Settings.Secure.getString(this.a.getContentResolver(), "android_id");
        } catch (Exception e) {
            this.d.b(e, "124");
            return "";
        }
    }

    public String g() {
        try {
            return Build.FINGERPRINT;
        } catch (Exception e) {
            this.d.b(e, "125");
            return "";
        }
    }

    public Set<String> f() {
        try {
            if (Build.VERSION.SDK_INT >= 34 && a()) {
                SubscriptionManager subscriptionManager = (SubscriptionManager) this.a.getSystemService("telephony_subscription_service");
                List<SubscriptionInfo> allSubscriptionInfoList = subscriptionManager.getAllSubscriptionInfoList();
                HashSet hashSet = new HashSet();
                for (SubscriptionInfo subscriptionInfo : allSubscriptionInfoList) {
                    String phoneNumber = subscriptionManager.getPhoneNumber(subscriptionInfo.getSubscriptionId());
                    if (!phoneNumber.isEmpty()) {
                        hashSet.add(phoneNumber);
                    }
                    String number = subscriptionInfo.getNumber();
                    if (!number.isEmpty()) {
                        hashSet.add(number);
                    }
                }
                return hashSet;
            }
        } catch (Exception e) {
            this.d.b(e, "306");
        }
        return Collections.emptySet();
    }

    public Set<String> e() {
        SubscriptionManager subscriptionManager;
        List<SubscriptionInfo> activeSubscriptionInfoList;
        try {
            if (a() && (activeSubscriptionInfoList = (subscriptionManager = (SubscriptionManager) this.a.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoList()) != null) {
                HashSet hashSet = new HashSet();
                Iterator<SubscriptionInfo> it = activeSubscriptionInfoList.iterator();
                while (it.hasNext()) {
                    hashSet.addAll(a(it.next(), subscriptionManager));
                }
                return hashSet;
            }
        } catch (Exception e) {
            this.d.b(e, "305");
        }
        return Collections.emptySet();
    }

    public Set<String> d() {
        String strC;
        Set<String> setE = e();
        if (setE.isEmpty() && (strC = c()) != null) {
            setE.add(strC);
        }
        return setE;
    }

    public String c() {
        String line1Number;
        try {
            if (!a() || (line1Number = ((TelephonyManager) this.a.getSystemService("phone")).getLine1Number()) == null) {
                return null;
            }
            if (line1Number.isEmpty()) {
                return null;
            }
            return line1Number;
        } catch (Exception e) {
            this.d.b(e, "304");
            return null;
        }
    }

    boolean a() {
        return Build.VERSION.SDK_INT < 26 ? PermissionChecker.IsEnabledMessage(this.a, "android.permission.READ_PHONE_STATE") == 0 : PermissionChecker.IsEnabledMessage(this.a, "android.permission.READ_PHONE_STATE") == 0 && PermissionChecker.IsEnabledMessage(this.a, "android.permission.READ_PHONE_NUMBERS") == 0;
    }

    public boolean I() {
        return Build.FINGERPRINT.toLowerCase().contains("generic");
    }

    public boolean H() {
        return Settings.Global.getInt(this.a.getContentResolver(), "adb_enabled", 0) > 0;
    }

    public boolean F() {
        try {
            Iterator<String> it = this.b.l().U().iterator();
            while (it.hasNext()) {
                if (this.c.e(it.next())) {
                    return true;
                }
            }
            return false;
        } catch (IOException | JSONException e) {
            this.d.b(e, "008");
            return false;
        }
    }

    public boolean E() {
        try {
            AudioManager audioManager = (AudioManager) this.a.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            if (audioManager != null) {
                if (audioManager.getMode() != 2) {
                    if (audioManager.getMode() != 3) {
                        return false;
                    }
                }
                return true;
            }
        } catch (Exception e) {
            this.d.b(e, "241");
        }
        return false;
    }

    public boolean D() {
        TelephonyManager telephonyManager;
        try {
            if (PermissionChecker.IsEnabledMessage(this.a, "android.permission.READ_PHONE_STATE") != 0 || (telephonyManager = (TelephonyManager) this.a.getSystemService("phone")) == null) {
                return false;
            }
            return telephonyManager.getCallState() == 2;
        } catch (Exception e) {
            this.d.b(e, "235");
        }
        return false;
    }

    public Integer C() {
        return (D() || E()) ? 1 : null;
    }

    public boolean B() {
        return this.c.a() || br.com.topaz.j.d.a(this.b).a() > 0;
    }

    public boolean A() {
        return Settings.Global.getInt(this.a.getContentResolver(), "development_settings_enabled", 0) > 0;
    }

    private String v() {
        File file;
        File[] externalCacheDirs = this.a.getExternalCacheDirs();
        if (externalCacheDirs.length <= 1 || (file = externalCacheDirs[1]) == null) {
            return null;
        }
        return file.getPath();
    }

    private String b(ProxyInfo proxyInfo) {
        if (proxyInfo == null) {
            return null;
        }
        String scheme = proxyInfo.getPacFileUrl().getScheme();
        String encodedSchemeSpecificPart = proxyInfo.getPacFileUrl().getEncodedSchemeSpecificPart();
        if (scheme == null || scheme.isEmpty() || encodedSchemeSpecificPart == null || encodedSchemeSpecificPart.isEmpty()) {
            return null;
        }
        return String.format("%s:%s", scheme, encodedSchemeSpecificPart);
    }

    private NetworkInfo b() {
        try {
            return ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception unused) {
            return null;
        }
    }

    private Set<String> a(SubscriptionInfo subscriptionInfo, SubscriptionManager subscriptionManager) {
        HashSet hashSet = new HashSet();
        if (Build.VERSION.SDK_INT >= 33) {
            String phoneNumber = subscriptionManager.getPhoneNumber(subscriptionInfo.getSubscriptionId());
            if (!phoneNumber.isEmpty()) {
                hashSet.add(phoneNumber);
            }
        }
        String number = subscriptionInfo.getNumber();
        if (number != null && !number.isEmpty()) {
            hashSet.add(number);
        }
        return hashSet;
    }

    private List<String> a(ProxyInfo proxyInfo) {
        ArrayList arrayList = new ArrayList();
        if (proxyInfo != null) {
            for (String str : proxyInfo.getExclusionList()) {
                if (str != null && !str.isEmpty()) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private int a(String str) {
        try {
            return Integer.parseInt(Class.forName(str).getMethod("checkSelfPermission", Context.class, String.class).invoke(null, this.a, "android.permission.READ_PHONE_STATE").toString());
        } catch (Exception unused) {
            return SpayValidity.ERROR_NONE_INTERNAL;
        }
    }

    private boolean G() {
        if (Build.VERSION.SDK_INT <= 32 ? PermissionChecker.IsEnabledMessage(this.a, "android.permission.READ_EXTERNAL_STORAGE") == 0 : PermissionChecker.IsEnabledMessage(this.a, "android.permission.READ_MEDIA_IMAGES") == 0) {
            if (Environment.getExternalStorageState().equals("mounted")) {
                return true;
            }
        }
        return false;
    }

    public e(Context context, g0 g0Var, MidCrypt midCrypt, OFDException oFDException) {
        this.a = context;
        this.b = g0Var;
        this.c = midCrypt;
        this.d = oFDException;
    }
}
