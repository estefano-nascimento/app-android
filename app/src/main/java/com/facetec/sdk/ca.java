package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.Method;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class ca {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static /* synthetic */ boolean a;
    private static long b;
    private static char c;
    private static int d;
    private static int e;
    private static int f;
    private static int g;
    private static int h;

    enum c {
        NOT_PRESENT,
        INVALID,
        VALIDATED
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r7, byte r8, short r9) {
        /*
            int r9 = r9 * 3
            int r9 = 3 - r9
            int r8 = r8 * 4
            int r8 = r8 + 1
            byte[] r0 = com.facetec.sdk.ca.$$a
            int r7 = r7 + 108
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r7 = r9
            r4 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            int r9 = r9 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r9]
            r6 = r9
            r9 = r7
            r7 = r6
        L2a:
            int r3 = -r3
            int r9 = r9 + r3
            r3 = r4
            r6 = r9
            r9 = r7
            r7 = r6
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ca.$$c(short, byte, short):java.lang.String");
    }

    static void a() {
        b = 9010024738234916139L;
        e = 603544875;
        c = (char) 19920;
    }

    static void init$0() {
        $$a = new byte[]{104, 50, -78, -77};
        $$b = 168;
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        f = 1;
        d = 0;
        h = 1;
        a();
        SystemClock.elapsedRealtimeNanos();
        Process.getGidForName("");
        TextUtils.indexOf("", "", 0, 0);
        Color.rgb(0, 0, 0);
        int i = g;
        f = (i + 13) % 128;
        f = (i + 89) % 128;
        a = true;
    }

    ca() {
    }

    static c a(Context context, String str, String str2) {
        Properties properties = new Properties();
        try {
            properties.load(new StringReader(str));
            String property = properties.getProperty("expiryDate", "");
            String strReplaceAll = properties.getProperty(RemoteConfigConstants.RequestFieldKey.APP_ID, "").replaceAll("\"", "");
            String property2 = properties.getProperty(Constants.KEY, "");
            if (property.isEmpty() || strReplaceAll.isEmpty() || property2.isEmpty()) {
                return c.INVALID;
            }
            String property3 = properties.getProperty("features", "");
            if (!d(context, strReplaceAll)) {
                h = (d + 63) % 128;
                return c.INVALID;
            }
            try {
                Date date = new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(property);
                int i = d + 111;
                h = i % 128;
                if (i % 2 == 0) {
                    strReplaceAll.equals("*");
                    throw null;
                }
                long j = strReplaceAll.equals("*") ^ true ? 14L : 7L;
                if (!a && date == null) {
                    throw new AssertionError();
                }
                if (new Date().after(new Date(date.getTime() + TimeUnit.DAYS.toMillis(j)))) {
                    return c.INVALID;
                }
                byte[] bArrE = e(property2);
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrE, 1, bArrE.length);
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str2);
                    sb.append(strReplaceAll);
                    sb.append(property);
                    sb.append(property3);
                    String string = sb.toString();
                    Object[] objArr = new Object[1];
                    i(186834030 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), "浾⋜뜋뺑", (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), "ꂡ넝䅼懮跎銃侴갋ʅ繁埍ꀄ\ue0f7퀃彨ꇿ莰鯊薶듀稗", "\u0000\u0000\u0000\u0000", objArr);
                    boolean zA = a(bn.d(((String) objArr[0]).intern().getBytes(), string), bArrCopyOfRange);
                    if (zA) {
                        d = (h + 55) % 128;
                        if (!property3.isEmpty() && !(!Arrays.asList(property3.split(",")).contains("rlo"))) {
                            d = (h + 121) % 128;
                            cg.a = true;
                            d = (h + 83) % 128;
                        }
                    }
                    return zA ? c.VALIDATED : c.INVALID;
                } catch (Exception unused) {
                    return c.INVALID;
                }
            } catch (ParseException unused2) {
                return c.INVALID;
            }
        } catch (IOException unused3) {
            return c.NOT_PRESENT;
        }
    }

    private static boolean a(byte[] bArr, byte[] bArr2) throws Throwable {
        Object[] objArr = new Object[1];
        i(1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), "惟啞\ued77䞁", (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "푸녉픻య㕾뤆埳ڻ啌\ud834ʵ诡⽩뒟쮵봥萌빵⽈보ᛝﻦᜂ煡⩉ᦾᱠ뚧慎㫯\uf648⯥똡쌐讝꾄╭쉡缂\uf1e4荚\uefa2䅭㻥ㄑ杩ᝆ豨\uf8a0ᤗ篭댞ﱔꘉ춖攚陏빌\u0ef9䪧篎甚绷处፸젺\ue30aᢅ퐂力읒晞穬บ\uea99⭋숧䚎\ued1f털纝\uf377ꪴⓘ옂⫲炒쪢廮䊑怍麪臂젲⌖벱欄\udb35뇩痭\uf5cc혭䋻朐\udfb8逊텮驶챕翶綎믜⢁쌆誃콚縺섾ౢ籣옞༵䜥臍̡\uec16", "\u0000\u0000\u0000\u0000", objArr);
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode(((String) objArr[0]).intern(), 0)));
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initVerify(publicKeyGeneratePublic);
        signature.update(bArr);
        boolean zVerify = signature.verify(bArr2);
        h = (d + 5) % 128;
        return zVerify;
    }

    private static void i(int i, String str, char c2, String str2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        Object obj = null;
        if (str2 != null) {
            int i2 = $10 + 31;
            $11 = i2 % 128;
            if (i2 % 2 == 0) {
                str2.toCharArray();
                obj.hashCode();
                throw null;
            }
            charArray = str2.toCharArray();
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        if (str != null) {
            $10 = ($11 + 41) % 128;
            charArray2 = str.toCharArray();
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        hs hsVar = new hs();
        int length = cArr2.length;
        char[] cArr3 = new char[length];
        int length2 = charArray3.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(cArr2, 0, cArr3, 0, length);
        System.arraycopy(charArray3, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = cArr.length;
        char[] cArr5 = new char[length3];
        hsVar.d = 0;
        $11 = ($10 + 103) % 128;
        while (hsVar.d < length3) {
            try {
                Object[] objArr2 = {hsVar};
                Object objD = al.d(-1265265027);
                if (objD == null) {
                    byte b2 = (byte) 3;
                    byte b3 = (byte) (b2 - 3);
                    objD = al.c((char) Drawable.resolveOpacity(0, 0), TextUtils.lastIndexOf("", '0', 0, 0) + 989, ExpandableListView.getPackedPositionChild(0L) + 25, 326823045, false, $$c(b2, b3, b3), new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objD).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = {hsVar};
                Object objD2 = al.d(1957241543);
                if (objD2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objD2 = al.c((char) (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1505, 24 - (ViewConfiguration.getJumpTapTimeout() >> 16), -750364609, false, $$c(b4, b5, b5), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                Object[] objArr4 = {hsVar, Integer.valueOf(cArr3[hsVar.d % 4] * 32718), Integer.valueOf(cArr4[iIntValue])};
                Object objD3 = al.d(-1182647832);
                if (objD3 == null) {
                    byte b6 = (byte) 0;
                    objD3 = al.c((char) (Color.green(0) + 26699), 639 - (ViewConfiguration.getDoubleTapTimeout() >> 16), ExpandableListView.getPackedPositionType(0L) + 23, 510477072, false, $$c((byte) 6, b6, b6), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objD3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr3[iIntValue2] * 32718), Integer.valueOf(cArr4[iIntValue])};
                Object objD4 = al.d(1279455729);
                if (objD4 == null) {
                    byte b7 = (byte) 0;
                    objD4 = al.c((char) (409 - TextUtils.getOffsetBefore("", 0)), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 2198, 24 - ExpandableListView.getPackedPositionGroup(0L), -340948215, false, $$c((byte) ($$b & 30), b7, b7), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objD4).invoke(null, objArr5)).charValue();
                cArr3[iIntValue2] = hsVar.b;
                cArr5[hsVar.d] = (char) (((((long) (cArr3[iIntValue2] ^ cArr[hsVar.d])) ^ (b ^ 9010024738234916139L)) ^ ((long) ((int) (((long) e) ^ 9010024738234916139L)))) ^ ((long) ((char) (((long) c) ^ 9010024738234916139L))));
                hsVar.d++;
                obj = null;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        String str4 = new String(cArr5);
        int i3 = $11 + 9;
        $10 = i3 % 128;
        if (i3 % 2 == 0) {
            objArr[0] = str4;
        } else {
            int i4 = 1 / 0;
            objArr[0] = str4;
        }
    }

    private static byte[] e(String str) {
        int length;
        byte[] bArr;
        int i;
        int i2 = h + 125;
        d = i2 % 128;
        if (i2 % 2 != 0) {
            length = str.length();
            bArr = new byte[length % 5];
            i = 1;
        } else {
            length = str.length();
            bArr = new byte[length / 2];
            i = 0;
        }
        while (i < length) {
            h = (d + 51) % 128;
            bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
            i += 2;
        }
        return bArr;
    }

    private static boolean d(Context context, String str) {
        boolean zEquals;
        d = (h + 109) % 128;
        String[] strArrSplit = str.split(",");
        int length = strArrSplit.length;
        for (int i = 0; i < length; i++) {
            int i2 = d + 43;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                String str2 = strArrSplit[i];
                if (str2.endsWith("*")) {
                    zEquals = context.getPackageName().startsWith(str2.substring(0, str2.length() - 1));
                } else {
                    zEquals = str2.equals(context.getPackageName());
                }
                if (zEquals) {
                    return true;
                }
            } else {
                strArrSplit[i].endsWith("*");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        return false;
    }
}
