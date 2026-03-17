package com.tencent.could.huiyansdk.utils;

import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.tencent.could.component.common.ai.eventreport.entry.NetWorkParam;
import com.tencent.could.component.common.ai.net.IJsonDataListener;
import com.tencent.could.component.common.ai.net.TXCHttp;
import com.tencent.could.component.common.ai.net.TxNetWorkHelper;
import com.tencent.could.component.common.ai.utils.TwoTuple;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.entity.HostEntity;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.overseas.HuiYanOsApiImp;
import java.lang.reflect.Method;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.text.Typography;
import o.ICustomTabsService;
import o._BOUNDARY;
import o._CREATION;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private static int ColorUtils;
    private static int ColorUtilsCompanion;
    private static char[] IsEnabledMessage;
    public static final String[] a;
    public static final String[] b;
    private static final byte[] $$a = {91, -10, 103, -36};
    private static final int $$b = 19;
    private static int $10 = 0;
    private static int $11 = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static int FlutterError = 0;

    public static final class a implements IJsonDataListener {
        public final /* synthetic */ IJsonDataListener a;

        public a(IJsonDataListener iJsonDataListener) {
            this.a = iJsonDataListener;
        }

        @Override // com.tencent.could.component.common.ai.net.IJsonDataListener
        public final void onFailed(String str) {
            this.a.onFailed(str);
        }

        @Override // com.tencent.could.component.common.ai.net.IJsonDataListener
        public final void onSuccess(String str) {
            try {
                this.a.onSuccess(c.a(str));
            } catch (Exception e) {
                com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
                StringBuilder sb = new StringBuilder("decrypt error: ");
                sb.append(e.getLocalizedMessage());
                eVar.a(2, "HYOCommonUtils", sb.toString());
                IJsonDataListener iJsonDataListener = this.a;
                StringBuilder sb2 = new StringBuilder("decrypt error: ");
                sb2.append(e.getLocalizedMessage());
                iJsonDataListener.onFailed(sb2.toString());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r6, short r7, short r8) {
        /*
            int r8 = r8 * 2
            int r8 = 3 - r8
            int r6 = 106 - r6
            int r7 = r7 * 4
            int r0 = r7 + 1
            byte[] r1 = com.tencent.could.huiyansdk.utils.c.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2c
        L15:
            r3 = r2
        L16:
            int r8 = r8 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r6 = -r6
            int r6 = r6 + r8
            r8 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.utils.c.$$c(short, short, short):java.lang.String");
    }

    static {
        ColorUtilsCompanion = 1;
        IsEnabledMessage();
        Object[] objArr = new Object[1];
        d(false, new int[]{0, 64, 0, 0}, new byte[]{1, 0, 0, 1, 0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 1, 0, 1, 1, 1, 1, 1, 1, 0, 1, 0, 0, 1, 0, 0, 1, 0, 1, 0, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 1, 1, 1, 0, 1, 0, 1, 1, 1}, objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        d(false, new int[]{64, 64, 0, 7}, new byte[]{1, 0, 1, 0, 0, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 1, 1, 0, 1, 0, 1, 1, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0, 0, 0, 1, 0, 1, 0, 0, 0, 1, 0, 0}, objArr2);
        String strIntern2 = ((String) objArr2[0]).intern();
        Object[] objArr3 = new Object[1];
        d(true, new int[]{128, 64, 13, 0}, new byte[]{1, 0, 0, 0, 0, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 1, 1, 0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 1, 1, 1, 1, 0, 1, 0, 0, 1, 1, 0}, objArr3);
        String strIntern3 = ((String) objArr3[0]).intern();
        Object[] objArr4 = new Object[1];
        e(new char[]{23, 65510, 28, 65517, 65510, 28, 65516, 25, 25, 65512, 65515, 26, 65517, 65513, 23, 65519, 23, 25, 23, 27, 65515, 28, 26, 65519, 24, 65518, 25, 28, 65510, 26, 26, 65519, 25, 65512, 65518, 24, 65516, 26, 65516, 27, 65516, 65510, 65515, 65514, 24, 65514, 65519, 65511, 65512, 26, 28, 65517, 65512, 26, 65516, 25, 65514, 24, 24, 65517, 28, 65515, 65515, 65511}, false, 44 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0') + 65, 262 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr4);
        String strIntern4 = ((String) objArr4[0]).intern();
        Object[] objArr5 = new Object[1];
        e(new char[]{'!', 65517, 28, 65524, ' ', 65518, 65518, '!', 65522, 65518, 65519, 65515, 30, 65515, 65515, 65524, 65516, 65523, ' ', ' ', 31, 65517, 65521, 65519, 65520, ' ', 65520, 65520, 65516, 65517, 65518, 65524, 65519, 65523, 65521, 30, 65516, ' ', '!', '!', 65524, ' ', 65523, ' ', 65521, 65524, '!', 65518, 65521, 65519, 28, 65517, 65524, 28, 29, 65515, 65520, 31, 31, 65521, 65524, 65523, ' ', 65517}, true, TextUtils.getOffsetAfter("", 0) + 13, 64 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 256 - TextUtils.indexOf("", "", 0), objArr5);
        String strIntern5 = ((String) objArr5[0]).intern();
        Object[] objArr6 = new Object[1];
        e(new char[]{65514, 27, 24, 65519, 65512, 27, 24, 65512, 27, 65518, 65513, 65519, 27, 27, 25, 28, 65512, 65511, 65516, 27, 25, 65511, 65519, 65515, 65516, 28, 65510, 24, 24, 27, 65517, 65511, 65515, 65518, 24, 24, 65516, 65513, 65519, 65519, 23, 26, 27, 65517, 65510, 65515, 28, 65514, 65516, 24, 65512, 26, 25, 65511, 27, 23, 24, 65514, 27, 65512, 28, 23, 65515, 65513}, true, (ViewConfiguration.getWindowTouchSlop() >> 8) + 21, 64 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 261 - View.MeasureSpec.getMode(0), objArr6);
        String strIntern6 = ((String) objArr6[0]).intern();
        Object[] objArr7 = new Object[1];
        e(new char[]{28, 65517, 65513, 65513, 27, 65516, 31, 65515, 65516, 65513, 65519, 26, 31, 30, 65518, 65521, 31, 29, 27, 65522, 65514, 28, 65517, 26, 26, 31, 65519, 29, 65520, 26, 29, 65518, 27, 65518, 65514, 65521, 29, 65517, 65513, 27, 65517, 65515, 30, 65520, 65515, 31, 27, 65515, 65515, 65522, 65514, 31, 65520, 31, 26, 65517, 65514, 26, 65522, 65515, 30, 65514, 65520, 65514}, true, 27 - MotionEvent.axisFromString(""), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 64, 257 - TextUtils.indexOf((CharSequence) "", '0', 0), objArr7);
        String strIntern7 = ((String) objArr7[0]).intern();
        Object[] objArr8 = new Object[1];
        e(new char[]{65519, 65525, 31, 65524, 65522, 65521, 65521, Typography.dollar, 65520, Typography.dollar, ' ', '!', 65524, 65525, 65523, 65525, 65521, Typography.dollar, 65525, 65521, 65523, '\"', 65524, 65524, 65525, 65521, ' ', 65526, '#', Typography.dollar, 65526, 65526, 65523, '\"', '\"', '#', '!', 65518, '!', 65520, '#', 65522, 65526, 65522, 65527, '!', 65524, 65523, 65524, Typography.dollar, 65526, 65520, '!', 65523, 65519, 65521, 65525, 65523, 65520, 65519, 65523, 65523, 65524, 65518}, true, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 43, 64 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 253 - KeyEvent.getDeadChar(0, 0), objArr8);
        String strIntern8 = ((String) objArr8[0]).intern();
        Object[] objArr9 = new Object[1];
        d(true, new int[]{192, 64, 0, 14}, new byte[]{1, 1, 0, 1, 0, 1, 0, 1, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 1, 0, 1, 1, 0, 0, 1, 1, 1, 0, 0, 0, 1, 0, 1, 1, 0, 0, 1, 0, 0, 1, 0, 1, 1, 0, 1, 1}, objArr9);
        String strIntern9 = ((String) objArr9[0]).intern();
        Object[] objArr10 = new Object[1];
        e(new char[]{65512, 65518, 65520, 25, 28, 65514, 25, 65514, 65512, 65520, 24, 27, 29, 24, 27, 26, 25, 26, 65519, 26, 65519, 65511, 65520, 26, 65519, 26, 65517, 26, 65511, 24, 65511, 26, 65519, 25, 65512, 65519, 27, 65516, 65516, 65519, 65520, 65519, 26, 65517, 65517, 65511, 28, 65518, 65512, 24, 65513, 29, 25, 65519, 24, 65512, 65512, 65519, 29, 65515, 65514, 29, 28, 65515}, true, 45 - (ViewConfiguration.getFadingEdgeLength() >> 16), 63 - ExpandableListView.getPackedPositionChild(0L), 260 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr10);
        a = new String[]{strIntern, strIntern2, strIntern3, strIntern4, strIntern5, strIntern6, strIntern7, strIntern8, strIntern9, ((String) objArr10[0]).intern()};
        b = new String[]{"d8f4c7157f26aa4a52dbfe157e500e3b", "d2c5f524d350ad86b1e2f5e7c37dca66", "e45805b6a2bb9bf4790e307d3f874877", "aa4eb8fa561f75b62ff401804b9b6602", "ad6976bbcb2dbab1adc6f67e3b6208f2", "80deb2e275676d12fe164f1e4d00162a", "4f64447e457fcdd64c1f61ae3e6cd4cf", "f0c743177a7662028c090247abd03f14", "85dc1af6db373fcfb39f0bbf810f563e", "305af612dcadffe807ff6022b94fd8a8"};
        int i = FlutterError + 59;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[LOOP:0: B:14:0x0033->B:15:0x0035, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] c(java.lang.String r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.tencent.could.huiyansdk.utils.c.WakelockPlusApiCompanion
            int r1 = r1 + 57
            int r2 = r1 % 128
            com.tencent.could.huiyansdk.utils.c.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L18
            boolean r1 = android.text.TextUtils.isEmpty(r9)
            if (r1 == 0) goto L16
            goto L1e
        L16:
            r1 = 1
            goto L22
        L18:
            boolean r1 = android.text.TextUtils.isEmpty(r9)
            if (r1 == 0) goto L21
        L1e:
            byte[] r9 = new byte[r2]
            return r9
        L21:
            r1 = r2
        L22:
            int r3 = r9.length()
            int r4 = r3 / 2
            byte[] r4 = new byte[r4]
            int r5 = com.tencent.could.huiyansdk.utils.c.IsEnabledMessageCompanion
            int r5 = r5 + 63
            int r6 = r5 % 128
            com.tencent.could.huiyansdk.utils.c.WakelockPlusApiCompanion = r6
            int r5 = r5 % r0
        L33:
            if (r1 >= r3) goto L54
            int r5 = r1 / 2
            char r6 = r9.charAt(r1)
            r7 = 16
            int r6 = java.lang.Character.digit(r6, r7)
            int r6 = r6 << 4
            int r8 = r1 + 1
            char r8 = r9.charAt(r8)
            int r7 = java.lang.Character.digit(r8, r7)
            int r6 = r6 + r7
            byte r6 = (byte) r6
            r4[r5] = r6
            int r1 = r1 + 2
            goto L33
        L54:
            int r9 = com.tencent.could.huiyansdk.utils.c.WakelockPlusApiCompanion
            int r9 = r9 + 5
            int r1 = r9 % 128
            com.tencent.could.huiyansdk.utils.c.IsEnabledMessageCompanion = r1
            int r9 = r9 % r0
            if (r9 == 0) goto L62
            r9 = 22
            int r9 = r9 / r2
        L62:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.utils.c.c(java.lang.String):byte[]");
    }

    public static String b(String str) throws BadPaddingException, JSONException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        int i = 2 % 2;
        int iNextInt = new Random().nextInt(10);
        byte[] bArrC = c(a[iNextInt]);
        byte[] bArrC2 = c(b[iNextInt]);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArrC, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrC2);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, secretKeySpec, ivParameterSpec);
        byte[] bArrDoFinal = cipher.doFinal(str.getBytes());
        byte[] bArr = new byte[bArrDoFinal.length + 2];
        bArr[0] = 1;
        bArr[1] = (byte) iNextInt;
        System.arraycopy(bArrDoFinal, 0, bArr, 2, bArrDoFinal.length);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("encryptedReq", Base64.encodeToString(bArr, 2));
        String string = jSONObject.toString();
        int i2 = IsEnabledMessageCompanion + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public static TwoTuple<String, String> a(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (!z) {
            z = true;
        }
        HostEntity hostEntityA = a();
        if (hostEntityA == null) {
            return null;
        }
        String mainHost = hostEntityA.getMainHost();
        String secondHost = hostEntityA.getSecondHost();
        String backupIp = hostEntityA.getBackupIp();
        if (z) {
            StringBuilder sb = new StringBuilder("https://");
            sb.append(mainHost);
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder("https://");
            sb2.append(secondHost);
            return new TwoTuple<>(string, sb2.toString());
        }
        String hostNameCurrentIp = TxNetWorkHelper.getInstance().getHostNameCurrentIp(HuiYanBaseApi.a.a.a(), mainHost);
        if (!TextUtils.isEmpty(hostNameCurrentIp)) {
            StringBuilder sb3 = new StringBuilder("https://");
            sb3.append(hostNameCurrentIp);
            String string2 = sb3.toString();
            StringBuilder sb4 = new StringBuilder("https://");
            sb4.append(mainHost);
            return new TwoTuple<>(string2, sb4.toString());
        }
        String backUpHost = HuiYanOsApiImp.getInstance().getOsConfig().getBackUpHost();
        if (!TextUtils.isEmpty(backUpHost)) {
            secondHost = backUpHost;
        }
        String hostNameCurrentIp2 = TxNetWorkHelper.getInstance().getHostNameCurrentIp(HuiYanBaseApi.a.a.a(), secondHost);
        if (!TextUtils.isEmpty(hostNameCurrentIp2)) {
            StringBuilder sb5 = new StringBuilder("https://");
            sb5.append(hostNameCurrentIp2);
            String string3 = sb5.toString();
            StringBuilder sb6 = new StringBuilder("https://");
            sb6.append(secondHost);
            TwoTuple<String, String> twoTuple = new TwoTuple<>(string3, sb6.toString());
            int i3 = WakelockPlusApiCompanion + 69;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return twoTuple;
        }
        StringBuilder sb7 = new StringBuilder("https://");
        sb7.append(backupIp);
        String string4 = sb7.toString();
        StringBuilder sb8 = new StringBuilder("https://");
        sb8.append(mainHost);
        TwoTuple<String, String> twoTuple2 = new TwoTuple<>(string4, sb8.toString());
        int i5 = IsEnabledMessageCompanion + 1;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return twoTuple2;
        }
        obj.hashCode();
        throw null;
    }

    public static HostEntity a() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        String currentToken = HuiYanOsApiImp.getInstance().getCurrentToken();
        if (!TextUtils.isEmpty(currentToken)) {
            try {
                return d.a.get(currentToken.substring(15, 17));
            } catch (IndexOutOfBoundsException e) {
                com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
                StringBuilder sb = new StringBuilder("substring error : ");
                sb.append(e.getLocalizedMessage());
                eVar.a(2, "HYOCommonUtils", sb.toString());
                return null;
            }
        }
        int i4 = IsEnabledMessageCompanion + 27;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public static String a(String str) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        int i = 2 % 2;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.getInt("code") == 0) {
            byte[] bArrDecode = Base64.decode(jSONObject.getJSONObject("data").get("encryptedRsp").toString(), 2);
            byte b2 = bArrDecode[1];
            byte[] bArrC = c(a[b2]);
            byte[] bArrC2 = c(b[b2]);
            int length = bArrDecode.length - 2;
            byte[] bArr = new byte[length];
            System.arraycopy(bArrDecode, 2, bArr, 0, length);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrC, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrC2);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            jSONObject.put("data", new JSONObject(new String(cipher.doFinal(bArr))));
            String string = jSONObject.toString();
            int i2 = IsEnabledMessageCompanion + 43;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }
        int i3 = IsEnabledMessageCompanion + 65;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static void a(NetWorkParam netWorkParam, IJsonDataListener iJsonDataListener) {
        int i = 2 % 2;
        try {
            netWorkParam.requestData = b(netWorkParam.requestData);
            TXCHttp.sendRequest(netWorkParam, new a(iJsonDataListener));
            int i2 = WakelockPlusApiCompanion + 69;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Exception e) {
            com.tencent.could.huiyansdk.manager.e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("encrypt error: ");
            sb.append(e.getLocalizedMessage());
            eVar.a(2, "HYOCommonUtils", sb.toString());
            StringBuilder sb2 = new StringBuilder("encrypt error: ");
            sb2.append(e.getLocalizedMessage());
            iJsonDataListener.onFailed(sb2.toString());
        }
    }

    private static void e(char[] cArr, boolean z, int i, int i2, int i3, Object[] objArr) throws Throwable {
        int i4;
        long j;
        int i5 = 2 % 2;
        _BOUNDARY _boundary = new _BOUNDARY();
        char[] cArr2 = new char[i2];
        _boundary.FlutterError = 0;
        while (true) {
            i4 = 1215721483;
            j = 0;
            if (_boundary.FlutterError >= i2) {
                break;
            }
            _boundary.IsEnabledMessageCompanion = cArr[_boundary.FlutterError];
            cArr2[_boundary.FlutterError] = (char) (i3 + _boundary.IsEnabledMessageCompanion);
            int i6 = _boundary.FlutterError;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr2[i6]), Integer.valueOf(ColorUtils)};
                Object objColorUtils = ICustomTabsService.ColorUtils(-328836394);
                if (objColorUtils == null) {
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.getSize(0), TextUtils.indexOf("", "", 0, 0) + 2516, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 39, 399886098, false, "z", new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr2[i6] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {_boundary, _boundary};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1215721483);
                if (objColorUtils2 == null) {
                    byte b2 = (byte) 0;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTapTimeout() >> 16), 2348 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 42, -1278874161, false, $$c((byte) (-$$a[3]), b2, b2), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils2).invoke(null, objArr3);
                int i7 = $11 + 51;
                $10 = i7 % 128;
                int i8 = i7 % 2;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        if (i > 0) {
            int i9 = $10 + 113;
            $11 = i9 % 128;
            int i10 = i9 % 2;
            _boundary.ColorUtils = i;
            char[] cArr3 = new char[i2];
            System.arraycopy(cArr2, 0, cArr3, 0, i2);
            System.arraycopy(cArr3, 0, cArr2, i2 - _boundary.ColorUtils, _boundary.ColorUtils);
            System.arraycopy(cArr3, _boundary.ColorUtils, cArr2, 0, i2 - _boundary.ColorUtils);
        }
        if (!(!z)) {
            char[] cArr4 = new char[i2];
            _boundary.FlutterError = 0;
            while (_boundary.FlutterError < i2) {
                cArr4[_boundary.FlutterError] = cArr2[(i2 - _boundary.FlutterError) - 1];
                try {
                    Object[] objArr4 = {_boundary, _boundary};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(i4);
                    if (objColorUtils3 == null) {
                        byte b3 = (byte) 0;
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (Process.getElapsedCpuTime() > j ? 1 : (Process.getElapsedCpuTime() == j ? 0 : -1)) + 2347, TextUtils.indexOf((CharSequence) "", '0', 0) + 43, -1278874161, false, $$c((byte) (-$$a[3]), b3, b3), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils3).invoke(null, objArr4);
                    i4 = 1215721483;
                    j = 0;
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    private static void d(boolean z, int[] iArr, byte[] bArr, Object[] objArr) throws Throwable {
        int i;
        char[] cArr;
        char[] cArr2;
        char c;
        int i2 = 2 % 2;
        _CREATION _creation = new _CREATION();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        char[] cArr3 = IsEnabledMessage;
        if (cArr3 != null) {
            int length = cArr3.length;
            char[] cArr4 = new char[length];
            int i8 = 0;
            while (i8 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i3] = Integer.valueOf(cArr3[i8]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        char cMakeMeasureSpec = (char) (View.MeasureSpec.makeMeasureSpec(i3, i3) + 65428);
                        int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 3080;
                        int absoluteGravity = Gravity.getAbsoluteGravity(i3, i3) + 40;
                        byte b2 = (byte) ($$b & 14);
                        byte b3 = (byte) (b2 - 2);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, doubleTapTimeout, absoluteGravity, -452356506, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE});
                    }
                    cArr4[i8] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i8++;
                    i3 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr4;
        }
        char[] cArr5 = new char[i5];
        System.arraycopy(cArr3, i4, cArr5, 0, i5);
        if (bArr != null) {
            int i9 = $10 + 113;
            $11 = i9 % 128;
            if (i9 % 2 == 0) {
                cArr2 = new char[i5];
                _creation.FlutterError = 0;
                c = 1;
            } else {
                cArr2 = new char[i5];
                _creation.FlutterError = 0;
                c = 0;
            }
            while (_creation.FlutterError < i5) {
                int i10 = $10 + 111;
                $11 = i10 % 128;
                int i11 = i10 % 2;
                if (bArr[_creation.FlutterError] == 1) {
                    int i12 = $10 + 1;
                    $11 = i12 % 128;
                    if (i12 % 2 == 0) {
                        int i13 = _creation.FlutterError;
                        Object[] objArr3 = {Integer.valueOf(cArr5[_creation.FlutterError]), Integer.valueOf(c)};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(-1316338894);
                        if (objColorUtils2 == null) {
                            char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                            int longPressTimeout = 981 - (ViewConfiguration.getLongPressTimeout() >> 16);
                            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 48;
                            byte b4 = (byte) ($$b & 5);
                            byte b5 = (byte) (b4 - 1);
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, longPressTimeout, packedPositionGroup, 1245306614, false, $$c(b4, b5, b5), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        Object obj = null;
                        cArr2[i13] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                        obj.hashCode();
                        throw null;
                    }
                    int i14 = _creation.FlutterError;
                    Object[] objArr4 = {Integer.valueOf(cArr5[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(-1316338894);
                    if (objColorUtils3 == null) {
                        char absoluteGravity2 = (char) Gravity.getAbsoluteGravity(0, 0);
                        int iMakeMeasureSpec = 981 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        int iResolveSize = View.resolveSize(0, 0) + 48;
                        byte b6 = (byte) ($$b & 5);
                        byte b7 = (byte) (b6 - 1);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity2, iMakeMeasureSpec, iResolveSize, 1245306614, false, $$c(b6, b7, b7), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr2[i14] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                } else {
                    int i15 = _creation.FlutterError;
                    Object[] objArr5 = {Integer.valueOf(cArr5[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(1757979146);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getFadingEdgeLength() >> 16) + 220, 26 - TextUtils.indexOf((CharSequence) "", '0'), -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr2[i15] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                }
                c = cArr2[_creation.FlutterError];
                Object[] objArr6 = {_creation, _creation};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils5 == null) {
                    byte b8 = (byte) 0;
                    byte b9 = b8;
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (65429 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), TextUtils.lastIndexOf("", '0', 0) + 3081, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 40, 1584975169, false, $$c(b8, b9, b9), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils5).invoke(null, objArr6);
            }
            cArr5 = cArr2;
        }
        if (i7 > 0) {
            char[] cArr6 = new char[i5];
            System.arraycopy(cArr5, 0, cArr6, 0, i5);
            int i16 = i5 - i7;
            System.arraycopy(cArr6, 0, cArr5, i16, i7);
            System.arraycopy(cArr6, i7, cArr5, 0, i16);
        }
        if (z) {
            int i17 = $10 + 85;
            $11 = i17 % 128;
            if (i17 % 2 == 0) {
                cArr = new char[i5];
                i = 0;
            } else {
                i = 0;
                cArr = new char[i5];
            }
            while (true) {
                _creation.FlutterError = i;
                if (_creation.FlutterError >= i5) {
                    break;
                }
                int i18 = $10 + 85;
                $11 = i18 % 128;
                if (i18 % 2 == 0) {
                    cArr[_creation.FlutterError] = cArr5[(i5 - _creation.FlutterError) >> 1];
                    i = _creation.FlutterError / 0;
                } else {
                    cArr[_creation.FlutterError] = cArr5[(i5 - _creation.FlutterError) - 1];
                    i = _creation.FlutterError + 1;
                }
            }
            cArr5 = cArr;
        }
        if (i6 > 0) {
            int i19 = 0;
            while (true) {
                _creation.FlutterError = i19;
                if (_creation.FlutterError >= i5) {
                    break;
                }
                cArr5[_creation.FlutterError] = (char) (cArr5[_creation.FlutterError] - iArr[2]);
                i19 = _creation.FlutterError + 1;
            }
        }
        objArr[0] = new String(cArr5);
    }

    static void IsEnabledMessage() {
        IsEnabledMessage = new char[]{7750, 7787, 7702, 7697, 7785, 7701, 7743, 7703, 7788, 7697, 7699, 7781, 7698, 7742, 7703, 7697, 7699, 7699, 7702, 7790, 7784, 7697, 7742, 7702, 7702, 7702, 7790, 7788, 7701, 7697, 7781, 7781, 7697, 7701, 7700, 7703, 7703, 7742, 7737, 7737, 7697, 7787, 7698, 7702, 7791, 7703, 7703, 7700, 7743, 7737, 7696, 7702, 7703, 7697, 7739, 7742, 7742, 7696, 7702, 7703, 7784, 7696, 7702, 7700, 7789, 7740, 7743, 7702, 7702, 7696, 7699, 7696, 7786, 7785, 7791, 7702, 7697, 7790, 7790, 7790, 7789, 7791, 7785, 7697, 7736, 7696, 7696, 7736, 7697, 7784, 7790, 7789, 7700, 7742, 7737, 7696, 7787, 7699, 7698, 7781, 7781, 7781, 7786, 7787, 7787, 7696, 7696, 7697, 7703, 7784, 7696, 7737, 7696, 7784, 7703, 7697, 7787, 7787, 7786, 7699, 7698, 7785, 7703, 7742, 7737, 7736, 7737, 7743, 7804, 7708, 7685, 7690, 7776, 7776, 7708, 7710, 7711, 7711, 7684, 7725, 7730, 7684, 7684, 7685, 7684, 7725, 7690, 7778, 7778, 7779, 7709, 7708, 7710, 7710, 7690, 7730, 7730, 7684, 7710, 7686, 7687, 7778, 7691, 7691, 7709, 7710, 7705, 7686, 7687, 7709, 7711, 7704, 7687, 7730, 7725, 7687, 7684, 7730, 7684, 7686, 7684, 7708, 7709, 7708, 7710, 7711, 7711, 7684, 7724, 7687, 7708, 7690, 7751, 7784, 7699, 7737, 7696, 7696, 7737, 7703, 7790, 7702, 7703, 7697, 7696, 7785, 7784, 7697, 7742, 7703, 7700, 7702, 7790, 7784, 7787, 7784, 7786, 7780, 7787, 7785, 7790, 7790, 7787, 7786, 7699, 7697, 7791, 7702, 7742, 7700, 7785, 7784, 7790, 7787, 7697, 7697, 7781, 7698, 7699, 7787, 7696, 7698, 7696, 7697, 7696, 7696, 7786, 7786, 7785, 7785, 7787, 7786, 7699, 7737, 7737, 7742};
        ColorUtils = -1358414345;
    }
}
