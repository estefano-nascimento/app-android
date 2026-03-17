package com.facetec.sdk;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.android.play.core.integrity.model.IntegrityErrorCode;
import com.google.android.play.core.integrity.model.StandardIntegrityErrorCode;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class JNI {
    private static final Map<Object, String> a;
    private static int b;
    private static final byte[] c = null;
    private static final int d = 0;
    private static int e;

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.RUNTIME)
    @interface e {
        long b();
    }

    private static native void fnm(Class<cq> cls, Class<ea> cls2);

    private static native void rnm(long j, String str, String str2);

    JNI() {
    }

    static {
        a();
        b = 0;
        e = 1;
        HashMap map = new HashMap();
        a = map;
        map.put(Boolean.TYPE, "Z");
        map.put(Byte.TYPE, "B");
        map.put(Character.TYPE, CoreConstants.Wrapper.Type.CORDOVA);
        map.put(Double.TYPE, "D");
        map.put(Float.TYPE, CoreConstants.Wrapper.Type.FLUTTER);
        map.put(Integer.TYPE, "I");
        map.put(Long.TYPE, "J");
        map.put(Short.TYPE, "S");
        map.put(Void.TYPE, "V");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void f(int r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 + 44
            byte[] r0 = com.facetec.sdk.JNI.c
            int r8 = 1068 - r8
            int r1 = 275 - r6
            byte[] r1 = new byte[r1]
            int r6 = 274 - r6
            r2 = 0
            if (r0 != 0) goto L13
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2a
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L23:
            int r8 = r8 + 1
            r3 = r0[r8]
            r5 = r3
            r3 = r8
            r8 = r5
        L2a:
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.JNI.f(int, byte, int, java.lang.Object[]):void");
    }

    static void a() {
        byte[] bArr = new byte[1075];
        System.arraycopy("\u000e\u0006%¶\u0004û\u0005û\u0006ú\u0007ù\u0001\u0005ú\u0001\u0006ù\u000bõ\fô\u0001\u0007ø\ró\u0001\b÷\u0001\tö\u0005\u0000û\u0005\u0001ú\u0005\u0002ù\u0005\u0003ø\u0001\nõ\u0005\u0006õ\u0001\u000bô\u0001\fó\u0001\u0004ÿü\u0001\u0004\u0000û\ró\u0005\bó\u0006þü\fô\u0001\b÷\u0001\u0004\u0001ú\u0006ÿû\u0005\u0002ù\u0005\u0003ø\u0001\u0004\u0002ù\u0006\u0000ú\u0005\u0003ø\u0001\u0004\u0003ø\u0001\u0004\u0004÷\u0001\u0004\u0005ö\u0001\u0004\u0000û\u0006\u0002ø\u0007ù\u0001\u0005ú\u0005\bó\u0006þü\fô\u0001\u0006ù\u0001\u0004\u0006õ\u0006\u0004ö\u0001\u0004\u0007ô\u0006\u0005õ\u0001\u0004\u0007ô\u0001\u0004\bó\u0006\u0006ô\u0001\u0005þü\u0006\u0007ó\u0001\u0005þ÷\u0015ëÍ>õ\rùÇ%!þ÷\u0005ùýüý\u000b÷\u0015ëÍ>õ\rùÇ\u001b%\u0006ñ\u0002þ\rë\u000b\tðê\u0017\u0005\u0006â\u000b\u000b\tð\u0004û\u0007þû\u0007ÿú\u0001\u0005ú\u0001\u0006ù\u0006\u0000ú\u0006\u0000ú\u0005\u0003ø\fô\u0001\u0007ø\ró\u0001\b÷\u0001\tö\u0007\u0000ù\u0007\u0001ø\u0007\u0002÷\u0001\nõ\u0006\u0000ú\u0005\u0003ø\u0001\u000bô\u0001\fó\u0001\u0004ÿü\u0001\u0004ÿü\u0001\u0004\u0000û\u0007\u0003ö\u0007\u0002÷\u0001\u0004\u0001ú\u0006\u0000ú\u0005\u0003ø\u0001\u0004\u0002ù\u0001\u0004\u0003ø\u0001\u0004\u0004÷\u0001\u0004\u0004\u0004û\u0006ú\u0001\u0005ú\u0007\u0005ô\u0005û\u0006ú\u0001\u0006ù\u0007ù\u0001\u0007ø\u0001\b÷\u0006\u0000ú\u0007\u0006ó\u0001\tö\ró\u0001\nõ\u0001\u000bô\büü\u0007\u0002÷\u0001\fó\u0006\u0000ú\u0005\u0003ø\u0001\u0004ÿü\u0001\u0004\u0000û\u0001\u0004\u0001ú\u0001\u0004\u0001ú\u0001\u0004\u0002ù\býû\bþú\u0005\u0003ø\u0001\u0004\u0003ø\u0006\u0000ú\u0005\u0003ø\u0001\u0004\u0004÷\u0001\u0004\u0005ö\u0001\u0004\u0006õ\u0001\u0004\u0006÷\u0015ëÍ>õ\rùÇDó\u0001\u0006ùþ\u0011º\u001f\u0018\u000fô\u0007õþ\u000fÚ\u0013\fø\u0004û\u0001\u0005ú\u0001\u0006ù\bÿù\u0001\u0007ø\b\u0000ø\b\u0001÷\b\u0002ö\u0001\b÷\b\u0003õ\b\u0005ó\u0001\tö\u0001\nõ\u0001\u000bô\tûü\tüû\týú\u0001\fó\u0001\u0004ÿü\fô\tþù\u0001\b÷\tÿø\u0001\u0004\u0000û\u0007þû\u0001\u0004\u0001ú\u0001\fó\u0001\u0004ÿü\t\u0000÷\u0001\u0004\u0002ù\u0001\u0004\u0003ø\u0006\u0000ú\u0007\u0006ó\u0001\u0004\u0004÷\ró\u0001\u0004\u0005ö\u0001\u0004\u0006õ\t\u0001ö\t\u0002õ\t\u0003ô\u0005\u0003ø\u0001\u0004\u0007ô\u0006\u0000ú\u0005\u0003ø\u0001\u0004\bó\u0001\u0005þü\u0001\u0005ÿû\t\u0004ó\núü\nûû\u0001\fó\u0001\u0004ÿü\fô\nüú\u0001\b÷\u0001\u0005\u0000ú\nýù\t\u0002õ\t\u0003ô\u0005\u0003ø\u0001\u0005\u0001ù\u0005\u0006õ\u0001\u0005\u0002ø\u0001\u0005\u0003÷\u0001\u0005\u0004ö\u0001\u0005\u0004ö\u0001\u0005\u0005õ\nþø\u0001\u0005\u0006ô\nÿ÷\u0001\u0005\u0006ô\u0001\u0005\u0007ó\n\u0000ö\u0001\u0006ýü\n\u0001õ\u0001\u0006ý÷\u0015ëÍ>õ\rùÇ%!þ÷\u0005ùÛ3ô\u0003ø\u0001\rþ\u000fÜ\u0011\u0011ï\fø\u000fñ\râ%÷õ\u000e\u000f\u0000õ\töþ\u000fÞ\u0013\u000f\u0001ýüæ%÷õ\u0004û\u0007þû\u0001\u0005ú\u0001\u0006ù\u0001\u0007ø\u0001\b÷\u0007þû\u0001\tö\n\u0002ô\u0001\nõ\u0001\u000bô\u0007þû\u0001\fó\u0001\u0004ÿü\u0001\u0004\u0000û\u0001\u0004\u0001ú\u0007þû\u0001\u0004\u0002ù\u0001\u0004\u0003ø\u0001\u0004\u0004÷\u0001\u0004\u0005ö\u0001\u0004\u0006õ\u0007þû\u0001\u0004\u0007ô\u0001\u0004\bó\u0001\u0005þü\u0001\u0005ÿû\u0001\u000bô\u0007þû\u0001\u0005\u0000ú\n\u0003ó\u0001\u0005\u0001ù\u0001\u0004ÿü\u000bùü\u0001\u0005\u0002ø\u0001\u0004\u0000û\u0001\u0005\u0003÷\u0006\u0000ú\u0006\u0000ú\u000búû\u0001\u0005\u0004ö\ró\u0001\u0005\u0003÷\ró\u0001\u0005\u0003÷\u0001\u0005\u0005õ\u000bûú\bþú\u0005\u0003ø\u0001\u0005\u0006ô\u0005\u0006õ\u0001\u0005\u0007ó\u0001\u0006ýü\u0001\u0006þû\u0001\u0006ÿú\ró\u0005\bó\u0006þü\fô\u0001\u0005\u0003÷\u0001\u0005\u0005õ\u000büù\bþú\u0005\u0003ø\u0001\u0005\u0006ô\u0005\u0006õ\u0001\u0006\u0000ù\u0001\u0006\u0001ø\u0001\u0006\u0002÷\u0001\u0006\u0002÷\u0001\u0006\u0003ö\u000býø\u0001\u0006\u0004õ\u000bþ÷\u0001\u0006\u0004õ\u0001\u0006\u0005ô\u000bÿö\u0001\u0006\u0006ó\u000b\u0000õ\u0001\u0006\u0006÷\u0015ëÍGÿõ\u0003Â\u001f\u0014\u000fþ\u000f÷\u0015ëÍ>õ\rùÇ!\u0013\bûþ\u0011ó\u000büõ\u0002\u0002".getBytes("ISO-8859-1"), 0, bArr, 0, 1075);
        c = bArr;
        d = 91;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x043b A[Catch: all -> 0x0530, TryCatch #8 {all -> 0x0530, blocks: (B:110:0x0418, B:121:0x0435, B:123:0x043b, B:124:0x043c, B:127:0x0444, B:130:0x0462, B:131:0x0473, B:132:0x048b, B:137:0x04b7, B:138:0x04c8, B:139:0x04c9, B:144:0x04f3, B:149:0x0517), top: B:189:0x0418 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x043c A[Catch: all -> 0x0530, TryCatch #8 {all -> 0x0530, blocks: (B:110:0x0418, B:121:0x0435, B:123:0x043b, B:124:0x043c, B:127:0x0444, B:130:0x0462, B:131:0x0473, B:132:0x048b, B:137:0x04b7, B:138:0x04c8, B:139:0x04c9, B:144:0x04f3, B:149:0x0517), top: B:189:0x0418 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x055c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03b9 A[Catch: all -> 0x043d, TryCatch #14 {all -> 0x043d, blocks: (B:82:0x039d, B:90:0x03b3, B:92:0x03b9, B:93:0x03ba, B:96:0x03c2), top: B:199:0x039d }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03ba A[Catch: all -> 0x043d, TryCatch #14 {all -> 0x043d, blocks: (B:82:0x039d, B:90:0x03b3, B:92:0x03b9, B:93:0x03ba, B:96:0x03c2), top: B:199:0x039d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.String b(java.lang.Class<?> r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.JNI.b(java.lang.Class):java.lang.String");
    }

    static String b(Method method) throws Throwable {
        int i;
        int i2;
        Object string;
        Object objInvoke;
        dz dzVar = new dz(method);
        short s = (short) (d & 61);
        byte[] bArr = c;
        byte b2 = bArr[12];
        Object[] objArr = new Object[1];
        f(s, b2, (short) (b2 | 606), objArr);
        char c2 = 0;
        String str = (String) objArr[0];
        byte b3 = bArr[34];
        Object[] objArr2 = new Object[1];
        f((short) 274, b3, (short) (b3 | 898), objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            short s2 = (short) 259;
            char c3 = 175;
            short s3 = (short) 898;
            Object[] objArr4 = new Object[1];
            f(s2, bArr[175], s3, objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            Object[] objArr5 = new Object[1];
            f((short) 270, bArr[1044], (short) 883, objArr5);
            String str2 = (String) objArr5[0];
            Object[] objArr6 = new Object[1];
            f(s2, bArr[175], s3, objArr6);
            Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
            int[] iArr = new int[objArr7.length];
            int i3 = 0;
            while (i3 < objArr7.length) {
                Object[] objArr8 = new Object[1];
                objArr8[c2] = objArr7[i3];
                short s4 = (short) 258;
                byte[] bArr2 = c;
                short s5 = (short) 879;
                Object[] objArr9 = new Object[1];
                f(s4, bArr2[c3], s5, objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[c2]);
                byte b4 = (byte) (-bArr2[3]);
                Object[] objArr10 = new Object[1];
                f((short) 268, b4, (short) (b4 | Ascii.NAK), objArr10);
                String str3 = (String) objArr10[0];
                Object[] objArr11 = new Object[1];
                f(s2, bArr2[175], s3, objArr11);
                Object objInvoke2 = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                Object[] objArr12 = new Object[1];
                f(s4, bArr2[175], s5, objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                Object[] objArr13 = new Object[1];
                f((short) 267, (byte) (bArr2[175] - 1), (short) 857, objArr13);
                iArr[i3] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke2, null)).intValue();
                i3++;
                c2 = 0;
                c3 = 175;
            }
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                switch (dzVar.c(iArr[i4])) {
                    case -30:
                        i4 = 71;
                        break;
                    case -29:
                        dzVar.c(25);
                        int i6 = dzVar.a;
                        i4 = (i6 != 0 && i6 == 1) ? 22 : 36;
                        break;
                    case -28:
                        i4 = 66;
                        break;
                    case -27:
                        dzVar.c(25);
                        int i7 = dzVar.a;
                        i4 = (i7 != 19 && i7 == 45) ? 14 : 47;
                        break;
                    case -26:
                        i4 = 34;
                        break;
                    case -25:
                        i4 = 65;
                        break;
                    case -24:
                        dzVar.c(16);
                        i4 = dzVar.a != 0 ? i5 : 64;
                        break;
                    case -23:
                        dzVar.c = 1;
                        dzVar.c(4);
                        dzVar.c(15);
                        b = dzVar.a;
                        break;
                    case SpaySdk.ERROR_SERVER_NO_RESPONSE /* -22 */:
                        i = e;
                        dzVar.c = i;
                        i2 = 10;
                        dzVar.c(i2);
                        break;
                    case SpaySdk.ERROR_NO_NETWORK /* -21 */:
                        i4 = 67;
                        break;
                    case -20:
                        i4 = 69;
                        break;
                    case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                        dzVar.c(23);
                        if (dzVar.a == 0) {
                            i4 = 46;
                        }
                        break;
                    case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                        dzVar.c = 1;
                        dzVar.c(4);
                        dzVar.c(15);
                        e = dzVar.a;
                        break;
                    case -17:
                        i = b;
                        dzVar.c = i;
                        i2 = 10;
                        dzVar.c(i2);
                        break;
                    case -16:
                        dzVar.c(18);
                        return (String) dzVar.j;
                    case -15:
                        i4 = 1;
                        break;
                    case -14:
                        i4 = 55;
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        dzVar.c = 1;
                        dzVar.c(4);
                        dzVar.c(6);
                        string = dzVar.j.toString();
                        dzVar.f = string;
                        i2 = 37;
                        dzVar.c(i2);
                        break;
                    case -12:
                        dzVar.c = 1;
                        dzVar.c(4);
                        dzVar.c(6);
                        Object obj = dzVar.j;
                        Object[] objArr14 = new Object[1];
                        f((short) (d | 160), c[175], (short) 636, objArr14);
                        Class<?> cls4 = Class.forName((String) objArr14[0]);
                        byte b5 = (byte) 59;
                        Object[] objArr15 = new Object[1];
                        f((short) 262, b5, (short) (b5 | 256), objArr15);
                        string = cls4.getMethod((String) objArr15[0], null).invoke(obj, null);
                        dzVar.f = string;
                        i2 = 37;
                        dzVar.c(i2);
                        break;
                    case -11:
                        dzVar.c = 2;
                        dzVar.c(4);
                        dzVar.c(6);
                        Object obj2 = dzVar.j;
                        dzVar.c(15);
                        Object[] objArr16 = {Character.valueOf((char) dzVar.a)};
                        Object[] objArr17 = new Object[1];
                        f((short) 252, c[175], (short) 358, objArr17);
                        Class<?> cls5 = Class.forName((String) objArr17[0]);
                        Object[] objArr18 = new Object[1];
                        f((short) 269, (byte) 53, (short) 320, objArr18);
                        objInvoke = cls5.getMethod((String) objArr18[0], Character.TYPE).invoke(obj2, objArr16);
                        dzVar.f = objInvoke;
                        dzVar.c(37);
                        break;
                    case -10:
                        dzVar.c = 2;
                        dzVar.c(4);
                        dzVar.c(6);
                        Object obj3 = dzVar.j;
                        dzVar.c(6);
                        Object[] objArr19 = {dzVar.j};
                        byte[] bArr3 = c;
                        Object[] objArr20 = new Object[1];
                        f((short) 252, bArr3[175], (short) 358, objArr20);
                        Class<?> cls6 = Class.forName((String) objArr20[0]);
                        Object[] objArr21 = new Object[1];
                        f((short) 269, (byte) 53, (short) 320, objArr21);
                        String str4 = (String) objArr21[0];
                        Object[] objArr22 = new Object[1];
                        f(s2, bArr3[175], s3, objArr22);
                        objInvoke = cls6.getMethod(str4, Class.forName((String) objArr22[0])).invoke(obj3, objArr19);
                        dzVar.f = objInvoke;
                        dzVar.c(37);
                        break;
                    case -9:
                        dzVar.c = 1;
                        dzVar.c(4);
                        dzVar.c(6);
                        objInvoke = b((Class<?>) dzVar.j);
                        dzVar.f = objInvoke;
                        dzVar.c(37);
                        break;
                    case -8:
                        i4 = 72;
                        break;
                    case -7:
                        i4 = 74;
                        break;
                    case -6:
                        dzVar.c(48);
                        if (dzVar.a == 0) {
                            i4 = 13;
                        }
                        break;
                    case -5:
                        i4 = 9;
                        break;
                    case -4:
                        dzVar.c = 1;
                        dzVar.c(4);
                        dzVar.c(6);
                        Object obj4 = dzVar.j;
                        Object[] objArr23 = new Object[1];
                        f((short) (d | 160), c[175], (short) 636, objArr23);
                        Class<?> cls7 = Class.forName((String) objArr23[0]);
                        Object[] objArr24 = new Object[1];
                        f((short) 258, (byte) 59, (short) 336, objArr24);
                        objInvoke = cls7.getMethod((String) objArr24[0], null).invoke(obj4, null);
                        dzVar.f = objInvoke;
                        dzVar.c(37);
                        break;
                    case -3:
                        dzVar.c = 1;
                        dzVar.c(4);
                        dzVar.c(6);
                        Object[] objArr25 = {dzVar.j};
                        byte[] bArr4 = c;
                        Object[] objArr26 = new Object[1];
                        f((short) 252, bArr4[175], (short) 358, objArr26);
                        Class<?> cls8 = Class.forName((String) objArr26[0]);
                        Object[] objArr27 = new Object[1];
                        f(s2, bArr4[175], s3, objArr27);
                        objInvoke = cls8.getDeclaredConstructor(Class.forName((String) objArr27[0])).newInstance(objArr25);
                        dzVar.f = objInvoke;
                        dzVar.c(37);
                        break;
                    case -2:
                        objInvoke = "(";
                        dzVar.f = objInvoke;
                        dzVar.c(37);
                        break;
                    case -1:
                        i4 = 31;
                        break;
                    default:
                        break;
                }
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    static void a(long j, Method method) throws Throwable {
        int i;
        dz dzVar = new dz(j, method);
        byte[] bArr = c;
        byte b2 = bArr[12];
        Object[] objArr = new Object[1];
        f((short) 163, b2, (short) (b2 | 746), objArr);
        char c2 = 0;
        String str = (String) objArr[0];
        byte b3 = bArr[34];
        Object[] objArr2 = new Object[1];
        f((short) 274, b3, (short) (b3 | 898), objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            short s = (short) 259;
            char c3 = 175;
            short s2 = (short) 898;
            Object[] objArr4 = new Object[1];
            f(s, bArr[175], s2, objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            Object[] objArr5 = new Object[1];
            f((short) 270, bArr[1044], (short) 883, objArr5);
            String str2 = (String) objArr5[0];
            Object[] objArr6 = new Object[1];
            f(s, bArr[175], s2, objArr6);
            Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
            int[] iArr = new int[objArr7.length];
            int i2 = 0;
            while (i2 < objArr7.length) {
                Object[] objArr8 = new Object[1];
                objArr8[c2] = objArr7[i2];
                short s3 = (short) 258;
                byte[] bArr2 = c;
                byte b4 = bArr2[c3];
                short s4 = (short) 879;
                Object[] objArr9 = new Object[1];
                f(s3, b4, s4, objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[c2]);
                byte b5 = (byte) (-bArr2[3]);
                Object[] objArr10 = new Object[1];
                f((short) 268, b5, (short) (b5 | Ascii.NAK), objArr10);
                String str3 = (String) objArr10[0];
                Object[] objArr11 = new Object[1];
                f(s, bArr2[175], s2, objArr11);
                Object objInvoke = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                Object[] objArr12 = new Object[1];
                f(s3, bArr2[175], s4, objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                Object[] objArr13 = new Object[1];
                f((short) 267, (byte) (bArr2[175] - 1), (short) 857, objArr13);
                iArr[i2] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                i2++;
                c2 = 0;
                c3 = 175;
            }
            int i3 = 0;
            while (true) {
                switch (dzVar.c(iArr[i3])) {
                    case -17:
                        i3 = 13;
                        break;
                    case -16:
                        i3 = 35;
                        break;
                    case -15:
                        dzVar.c(16);
                        i3 = dzVar.a != 0 ? i3 + 1 : 34;
                        break;
                    case -14:
                        dzVar.c = 1;
                        dzVar.c(4);
                        dzVar.c(15);
                        b = dzVar.a;
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        i = e;
                        dzVar.c = i;
                        dzVar.c(10);
                        break;
                    case -12:
                        i3 = 1;
                        break;
                    case -11:
                        i3 = 24;
                        break;
                    case -10:
                        dzVar.c(23);
                        if (dzVar.a == 0) {
                            i3 = 23;
                        }
                        break;
                    case -9:
                        dzVar.c = 1;
                        dzVar.c(4);
                        dzVar.c(15);
                        e = dzVar.a;
                        break;
                    case -8:
                        i = b;
                        dzVar.c = i;
                        dzVar.c(10);
                        break;
                    case -7:
                        return;
                    case -6:
                        i3 = 15;
                        break;
                    case -5:
                        i3 = 25;
                        break;
                    case -4:
                        dzVar.c = 3;
                        dzVar.c(4);
                        dzVar.c(5);
                        long j2 = dzVar.b;
                        dzVar.c(6);
                        String str4 = (String) dzVar.j;
                        dzVar.c(6);
                        e(j2, str4, (String) dzVar.j);
                        break;
                    case -3:
                        dzVar.c = 1;
                        dzVar.c(4);
                        dzVar.c(6);
                        Object obj = dzVar.j;
                        Object[] objArr14 = new Object[1];
                        f((short) (d | 160), c[175], (short) 636, objArr14);
                        Class<?> cls4 = Class.forName((String) objArr14[0]);
                        Object[] objArr15 = new Object[1];
                        f((short) 268, (byte) 59, (short) 613, objArr15);
                        dzVar.f = cls4.getMethod((String) objArr15[0], null).invoke(obj, null);
                        dzVar.c(37);
                        break;
                    case -2:
                        dzVar.c = 1;
                        dzVar.c(4);
                        dzVar.c(6);
                        dzVar.f = b((Method) dzVar.j);
                        dzVar.c(37);
                        break;
                    case -1:
                        i3 = 10;
                        break;
                    default:
                        break;
                }
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x012d. Please report as an issue. */
    static void b(Class<cq> cls, Class<ea> cls2) throws Throwable {
        int i;
        dz dzVar = new dz(cls, cls2);
        byte[] bArr = c;
        Object[] objArr = new Object[1];
        f((short) 171, bArr[12], (short) 850, objArr);
        int i2 = 0;
        String str = (String) objArr[0];
        byte b2 = bArr[34];
        Object[] objArr2 = new Object[1];
        f((short) 274, b2, (short) (b2 | 898), objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            short s = (short) 259;
            char c2 = 175;
            short s2 = (short) 898;
            Object[] objArr4 = new Object[1];
            f(s, bArr[175], s2, objArr4);
            Class<?> cls3 = Class.forName((String) objArr4[0]);
            Object[] objArr5 = new Object[1];
            f((short) 270, bArr[1044], (short) 883, objArr5);
            String str2 = (String) objArr5[0];
            Object[] objArr6 = new Object[1];
            f(s, bArr[175], s2, objArr6);
            Object[] objArr7 = (Object[]) cls3.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
            int[] iArr = new int[objArr7.length];
            int i3 = 0;
            while (i3 < objArr7.length) {
                Object[] objArr8 = new Object[1];
                objArr8[i2] = objArr7[i3];
                short s3 = (short) 258;
                byte[] bArr2 = c;
                short s4 = (short) 879;
                Object[] objArr9 = new Object[1];
                f(s3, bArr2[c2], s4, objArr9);
                Class<?> cls4 = Class.forName((String) objArr9[i2]);
                byte b3 = (byte) (-bArr2[3]);
                Object[] objArr10 = new Object[1];
                f((short) 268, b3, (short) (b3 | Ascii.NAK), objArr10);
                String str3 = (String) objArr10[0];
                Object[] objArr11 = new Object[1];
                f(s, bArr2[175], s2, objArr11);
                Object objInvoke = cls4.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                Object[] objArr12 = new Object[1];
                f(s3, bArr2[175], s4, objArr12);
                Class<?> cls5 = Class.forName((String) objArr12[0]);
                Object[] objArr13 = new Object[1];
                f((short) 267, (byte) (bArr2[175] - 1), (short) 857, objArr13);
                iArr[i3] = ((Integer) cls5.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                i3++;
                i2 = 0;
                c2 = 175;
            }
            while (true) {
                switch (dzVar.c(iArr[i2])) {
                    case -15:
                        i2 = 1;
                        break;
                    case -14:
                        i2 = 32;
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        dzVar.c(23);
                        i2 = dzVar.a != 0 ? i2 + 1 : 31;
                        break;
                    case -12:
                        dzVar.c = 1;
                        dzVar.c(4);
                        dzVar.c(15);
                        e = dzVar.a;
                        break;
                    case -11:
                        i = b;
                        dzVar.c = i;
                        dzVar.c(10);
                        break;
                    case -10:
                        i2 = 10;
                        break;
                    case -9:
                        i2 = 22;
                        break;
                    case -8:
                        dzVar.c(16);
                        if (dzVar.a == 0) {
                            i2 = 21;
                        }
                        break;
                    case -7:
                        dzVar.c = 1;
                        dzVar.c(4);
                        dzVar.c(15);
                        b = dzVar.a;
                        break;
                    case -6:
                        i = e;
                        dzVar.c = i;
                        dzVar.c(10);
                        break;
                    case -5:
                        break;
                    case -4:
                        i2 = 23;
                        break;
                    case -3:
                        i2 = 12;
                        break;
                    case -2:
                        dzVar.c = 2;
                        dzVar.c(4);
                        dzVar.c(6);
                        Class cls6 = (Class) dzVar.j;
                        dzVar.c(6);
                        fnm(cls6, (Class) dzVar.j);
                        break;
                    case -1:
                        i2 = 5;
                        break;
                    default:
                        break;
                }
                return;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x015f, code lost:
    
        r1.c = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x018e, code lost:
    
        r1.c(10);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void e(long r16, java.lang.String r18, java.lang.String r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.JNI.e(long, java.lang.String, java.lang.String):void");
    }
}
