package com.facetec.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.facetec.sdk.by;
import com.facetec.sdk.eh;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.tencent.could.huiyansdk.overseas.HuiYanResultSender;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ea {
    private static /* synthetic */ boolean l = true;
    private static int m = 10000;
    public final NfcAdapter a;
    private IsoDep c;
    public String d;
    public final WeakReference<Activity> e;
    private e f;
    private String g;
    private final boolean j;
    private Exception b = null;
    private eh h = null;
    private String i = "";

    public interface d {
        void b(eh ehVar, String str);

        void d(b bVar);
    }

    public static int e() {
        if (Build.VERSION.SDK_INT >= 31) {
            return 167772160;
        }
        return C.BUFFER_FLAG_FIRST_SAMPLE;
    }

    final native String nativeStartReading(String str, String str2, String str3, String str4, boolean z);

    final native String nativeStartReadingWithKey(String str, String str2, boolean z);

    final native void nativeUpdateErrorHistory(String str, String str2);

    public static ea b(Activity activity, boolean z, boolean z2) {
        NfcAdapter nfcAdapterC = c(activity);
        if (nfcAdapterC == null) {
            return null;
        }
        if (z2) {
            m = HuiYanResultSender.TIMEOUT_MS;
        }
        return new ea(nfcAdapterC, activity, z);
    }

    public static boolean e(Activity activity) {
        return ContextCompat.checkSelfPermission(activity, "android.permission.NFC") == 0 && c(activity) != null;
    }

    public static boolean b(Activity activity) {
        NfcAdapter nfcAdapterC;
        return ContextCompat.checkSelfPermission(activity, "android.permission.NFC") == 0 && (nfcAdapterC = c(activity)) != null && nfcAdapterC.isEnabled();
    }

    private static NfcAdapter c(Activity activity) {
        NfcManager nfcManager = (NfcManager) activity.getSystemService("nfc");
        if (nfcManager == null) {
            return null;
        }
        return nfcManager.getDefaultAdapter();
    }

    private ea(NfcAdapter nfcAdapter, Activity activity, boolean z) {
        this.a = nfcAdapter;
        this.e = new WeakReference<>(activity);
        this.j = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(d dVar, eh ehVar) {
        dVar.b(ehVar, this.i);
    }

    public final boolean a(Intent intent, final d dVar) {
        if (!"android.nfc.action.TECH_DISCOVERED".equals(intent.getAction())) {
            return false;
        }
        this.c = IsoDep.get((Tag) intent.getExtras().getParcelable("android.nfc.extra.TAG"));
        new Thread(new Runnable() { // from class: com.facetec.sdk.ea$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(dVar);
            }
        }).start();
        return true;
    }

    public final void c() {
        Activity activity = this.e.get();
        if (activity != null) {
            this.a.disableForegroundDispatch(activity);
        }
    }

    final byte[] sendCommand(byte[] bArr) throws IOException {
        this.b = null;
        try {
            if (!this.c.isConnected()) {
                this.c.connect();
            }
            return this.c.transceive(bArr);
        } catch (IOException e2) {
            if (m <= 10000) {
                m = 20000;
            }
            this.b = e2;
            throw e2;
        }
    }

    final void setNativeError(int i, String str) {
        this.i = str;
        switch (i) {
            case 1:
                this.h = eh.Unknown;
                return;
            case 2:
                this.h = eh.InvalidMrzKey;
                return;
            case 3:
                this.h = eh.ResponseError;
                return;
            case 4:
                this.h = eh.UnknownRetry;
                return;
            case 5:
                this.h = eh.IncompatibleDoc;
                return;
            case 6:
                this.h = eh.ConnectionError;
                return;
            default:
                if (!l) {
                    throw new AssertionError();
                }
                this.h = eh.Unknown;
                return;
        }
    }

    public static final class b {
        public final JSONObject c;

        public b(JSONObject jSONObject) {
            this.c = jSONObject;
        }
    }

    public static class e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int a;
        private static int c;
        public final String b;
        public final String d;
        public final String e;

        static {
            init$0();
            a = 0;
            c = 1;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void f(byte r5, short r6, byte r7, java.lang.Object[] r8) {
            /*
                byte[] r0 = com.facetec.sdk.ea.e.$$a
                int r5 = r5 * 2
                int r5 = 101 - r5
                int r7 = r7 * 17
                int r7 = 20 - r7
                int r6 = r6 * 17
                int r6 = 18 - r6
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L17
                r4 = r5
                r5 = r6
                r3 = r2
                goto L2b
            L17:
                r3 = r2
            L18:
                int r7 = r7 + 1
                byte r4 = (byte) r5
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L29
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L29:
                r4 = r0[r7]
            L2b:
                int r4 = -r4
                int r5 = r5 + r4
                int r5 = r5 + 3
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ea.e.f(byte, short, byte, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{57, -76, -24, 116, -9, 5, 66, -53, 8, 1, 1, -12, Ascii.DC2, 5, 56, -66, Ascii.DC2, -4, SignedBytes.MAX_POWER_OF_TWO, -49, -20};
            $$b = 232;
        }

        public static void a(long j, long j2) throws Throwable {
            int i = c;
            a = ((i ^ 99) + ((i & 99) << 1)) % 128;
            Object obj = by.e.class.getField(com.appsamurai.storyly.util.ui.blur.c.c).get(null);
            int i2 = a;
            int i3 = i2 & 23;
            int i4 = -(-((i2 ^ 23) | i3));
            int i5 = (((i3 | i4) << 1) - (i4 ^ i3)) % 128;
            c = i5;
            int i6 = ((i5 ^ 61) | (i5 & 61)) << 1;
            int i7 = -(((~i5) & 61) | (i5 & (-62)));
            a = ((i6 ^ i7) + ((i6 & i7) << 1)) % 128;
            try {
                Object[] objArr = {null, obj};
                byte[] bArr = $$a;
                byte b = bArr[9];
                Object[] objArr2 = new Object[1];
                f(b, (byte) (b - 1), b, objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                byte b2 = bArr[9];
                byte b3 = (byte) (b2 - 1);
                byte b4 = b2;
                Object[] objArr3 = new Object[1];
                f(b3, b4, (byte) (b4 - 1), objArr3);
                Method method = cls.getMethod((String) objArr3[0], Context.class, by.e.class);
                method.setAccessible(true);
                method.invoke(null, objArr);
                int i8 = c;
                int i9 = i8 & 65;
                a = (i9 + ((i8 ^ 65) | i9)) % 128;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(final d dVar) {
        final eh ehVar;
        String strNativeStartReading;
        Activity activity = this.e.get();
        if (activity != null) {
            this.b = null;
            this.h = null;
            this.i = "";
            this.c.setTimeout(m);
            try {
                String str = this.d;
                if (str != null && !str.isEmpty()) {
                    strNativeStartReading = nativeStartReadingWithKey(this.d, this.g, this.j);
                } else {
                    strNativeStartReading = nativeStartReading(this.f.d, this.f.e, this.f.b, this.g, this.j);
                }
            } catch (Throwable unused) {
                ehVar = eh.Unknown;
            }
            if (strNativeStartReading != null) {
                final b bVar = new b(new JSONObject(strNativeStartReading));
                activity.runOnUiThread(new Runnable() { // from class: com.facetec.sdk.ea$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.d(bVar);
                    }
                });
                return;
            }
            if (this.b != null) {
                ehVar = eh.ConnectionError;
            } else {
                ehVar = this.h;
                if (ehVar == null) {
                    ehVar = eh.Unknown;
                }
            }
            int i = eh.AnonymousClass3.d[ehVar.ordinal()];
            nativeUpdateErrorHistory(i != 2 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? "Unknown" : "IncompatibleDoc" : "UnknownRetry" : "ConnectionError" : "ResponseError" : "InvalidMrzKey", this.i);
            activity.runOnUiThread(new Runnable() { // from class: com.facetec.sdk.ea$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.c(dVar, ehVar);
                }
            });
        }
    }
}
