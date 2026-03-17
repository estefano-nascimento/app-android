package com.tencent.turingcam;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.text.TextUtils;
import com.dynatrace.android.agent.Global;
import com.tencent.turingcam.vzMV2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class sUvea {
    public static final String b;
    public final Handler a;

    public class spXPg implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ Map b;

        public spXPg(Context context, Map map) {
            this.a = context;
            this.b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            sUvea.a(this.a, (Map<String, String>) this.b);
        }
    }

    static {
        StringBuilder sbA = yMdp8.a("turingfd_conf_");
        sbA.append(KKOXW.a);
        sbA.append(Global.UNDERSCORE);
        sbA.append("mfa_pri");
        b = sbA.toString();
    }

    public sUvea(Handler handler) {
        this.a = handler;
    }

    public static String b(Context context, String str) {
        SharedPreferences sharedPreferences;
        try {
            sharedPreferences = context.getSharedPreferences(b, 0);
        } catch (Throwable unused) {
            sharedPreferences = null;
        }
        if (sharedPreferences == null) {
            return "";
        }
        String string = sharedPreferences.getString(str, "");
        if (TextUtils.isEmpty(string)) {
            return string;
        }
        try {
            int i = L32b7.a;
            int length = string.length() / 2;
            byte[] bArr = new byte[length];
            char[] charArray = string.toUpperCase().toCharArray();
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = i2 * 2;
                bArr[i2] = (byte) (((byte) "0123456789ABCDEF".indexOf(charArray[i3 + 1])) | (((byte) "0123456789ABCDEF".indexOf(charArray[i3])) << 4));
            }
            return L32b7.a(WevD9.a(bArr, WevD9.a()), "UTF-8");
        } catch (Throwable unused2) {
            return "";
        }
    }

    public void a(Context context, long j) {
        if (j >= Long.MAX_VALUE) {
            j = Long.MAX_VALUE;
        }
        StringBuilder sb = new StringBuilder("");
        sb.append(j);
        a(context, "401", sb.toString(), true);
    }

    public void c(Context context, long j) {
        StringBuilder sb = new StringBuilder("");
        sb.append(j);
        a(context, "503", sb.toString(), true);
    }

    public vzMV2 a(Context context) {
        long jLongValue;
        try {
            String strB = b(context, "101");
            if (TextUtils.isEmpty(strB)) {
                return vzMV2.a(1);
            }
            try {
                jLongValue = Long.valueOf(b(context, "102")).longValue();
            } catch (Throwable unused) {
                jLongValue = 0;
            }
            String strB2 = b(context, "104");
            String strB3 = b(context, "105");
            String strB4 = b(context, "106");
            String strB5 = b(context, "110");
            vzMV2.spXPg spxpg = new vzMV2.spXPg(0);
            spxpg.b = jLongValue;
            spxpg.a = strB;
            spxpg.c = strB2;
            spxpg.d = strB3;
            spxpg.e = strB4;
            spxpg.f = strB5;
            return new vzMV2(spxpg);
        } catch (Throwable unused2) {
            return vzMV2.a(1);
        }
    }

    public void b(Context context, long j) {
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("");
        sb.append(j);
        map.put("902", sb.toString());
        a(context, map);
    }

    public UMDtK<Long> a(Context context, int i) {
        UMDtK<Long> uMDtK = new UMDtK<>(i);
        for (String str : b(context, "402").split(Global.UNDERSCORE)) {
            try {
                uMDtK.a(Long.valueOf(Long.valueOf(str).longValue()));
            } catch (NumberFormatException unused) {
            }
        }
        return uMDtK;
    }

    public static void a(Context context, Map<String, String> map) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        try {
            sharedPreferences = context.getSharedPreferences(b, 0);
        } catch (Throwable unused) {
            sharedPreferences = null;
        }
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        for (String str : map.keySet()) {
            try {
                editorEdit.putString(str, L32b7.a(WevD9.b(map.get(str).getBytes(), WevD9.a())));
            } catch (Throwable unused2) {
            }
        }
        try {
            editorEdit.commit();
        } catch (Throwable unused3) {
        }
    }

    public final void a(Context context, String str, String str2, boolean z) {
        HashMap map = new HashMap();
        map.put(str, str2);
        a(context, map, z);
    }

    public final void a(Context context, String str, String str2) {
        HashMap map = new HashMap();
        map.put(str, str2);
        a(context, (Map<String, String>) map, false);
    }

    public final void a(Context context, Map<String, String> map, boolean z) {
        if (z) {
            a(context, map);
        } else {
            this.a.post(new spXPg(context, map));
        }
    }

    public final long a(Context context, String str) {
        try {
            return Long.valueOf(b(context, str)).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
