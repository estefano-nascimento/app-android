package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facetec.sdk.fm;
import com.facetec.sdk.mu;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public final class nn implements mu {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static long b;
    private static int c;
    private static char e;
    private static int f;
    private static int g;
    private ms d;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r6, byte r7, short r8) {
        /*
            int r8 = 116 - r8
            int r7 = r7 * 2
            int r6 = r6 * 4
            int r6 = r6 + 4
            byte[] r0 = com.facetec.sdk.nn.$$a
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r8
            r3 = r2
            r8 = r6
            goto L28
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L21:
            int r3 = r3 + 1
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r5
        L28:
            int r6 = r6 + r4
            int r8 = r8 + 1
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nn.$$c(int, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        f = 1;
        a = 9010024738234916139L;
        c = 603544875;
        e = (char) 33778;
        b = -8630839581137157007L;
    }

    static void init$0() {
        $$a = new byte[]{120, Ascii.ETB, -59, 3};
        $$b = 92;
    }

    public nn(ms msVar) {
        this.d = msVar;
    }

    @Override // com.facetec.sdk.mu
    public final mw e(mu.e eVar) throws IOException {
        int i = f + 21;
        g = i % 128;
        if (i % 2 == 0) {
            oc ocVar = (oc) eVar;
            mx mxVarA = ocVar.a();
            nu nuVarD = ocVar.d();
            boolean z = true;
            if (!mxVarA.a().equals("GET")) {
                int i2 = g + 51;
                f = i2 % 128;
                if (i2 % 2 == 0) {
                }
                return ocVar.c(mxVarA, nuVarD, nuVarD.a(this.d, eVar, z), nuVarD.a());
            }
            f = (g + 59) % 128;
            z = false;
            return ocVar.c(mxVarA, nuVarD, nuVarD.a(this.d, eVar, z), nuVarD.a());
        }
        oc ocVar2 = (oc) eVar;
        mx mxVarA2 = ocVar2.a();
        ocVar2.d();
        mxVarA2.a().equals("GET");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void i(java.lang.String r21, int r22, java.lang.Object[] r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nn.i(java.lang.String, int, java.lang.Object[]):void");
    }

    private static void h(String str, char c2, String str2, String str3, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        char c3;
        int i2 = $10 + 5;
        $11 = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        char[] charArray2 = str3 != null ? str3.toCharArray() : str3;
        if (str2 != null) {
            $10 = ($11 + 83) % 128;
            charArray = str2.toCharArray();
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        hs hsVar = new hs();
        int length = charArray2.length;
        char[] cArr2 = new char[length];
        int length2 = charArray3.length;
        char[] cArr3 = new char[length2];
        int i3 = 0;
        System.arraycopy(charArray2, 0, cArr2, 0, length);
        System.arraycopy(charArray3, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c2);
        cArr3[2] = (char) (cArr3[2] + ((char) i));
        int length3 = cArr.length;
        char[] cArr4 = new char[length3];
        hsVar.d = 0;
        $11 = ($10 + 29) % 128;
        while (hsVar.d < length3) {
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i3] = hsVar;
                Object objD = al.d(-1265265027);
                if (objD == null) {
                    char cMyPid = (char) (Process.myPid() >> 22);
                    int iResolveSize = View.resolveSize(i3, i3);
                    int iRgb = Color.rgb(i3, i3, i3);
                    byte b2 = (byte) i3;
                    byte b3 = b2;
                    String str$$c = $$c(b2, b3, (byte) (b3 + 5));
                    Class[] clsArr = new Class[1];
                    clsArr[i3] = Object.class;
                    objD = al.c(cMyPid, 988 - iResolveSize, (-16777192) - iRgb, 326823045, false, str$$c, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                Object[] objArr3 = new Object[1];
                objArr3[i3] = hsVar;
                Object objD2 = al.d(1957241543);
                if (objD2 == null) {
                    byte b4 = (byte) i3;
                    byte b5 = b4;
                    objD2 = al.c((char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1505, (ViewConfiguration.getScrollBarSize() >> 8) + 24, -750364609, false, $$c(b4, b5, (byte) (b5 | 8)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                Object[] objArr4 = {hsVar, Integer.valueOf(cArr2[hsVar.d % 4] * 32718), Integer.valueOf(cArr3[iIntValue])};
                Object objD3 = al.d(-1182647832);
                if (objD3 == null) {
                    byte b6 = (byte) 0;
                    byte b7 = b6;
                    objD3 = al.c((char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 26699), 639 - Color.alpha(0), 24 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 510477072, false, $$c(b6, b7, (byte) (b7 + 2)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objD3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr2[iIntValue2] * 32718), Integer.valueOf(cArr3[iIntValue])};
                Object objD4 = al.d(1279455729);
                if (objD4 == null) {
                    byte b8 = (byte) 0;
                    byte b9 = b8;
                    c3 = 2;
                    objD4 = al.c((char) (408 - TextUtils.indexOf((CharSequence) "", '0', 0)), TextUtils.getTrimmedLength("") + 2198, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 24, -340948215, false, $$c(b8, b9, b9), new Class[]{Integer.TYPE, Integer.TYPE});
                } else {
                    c3 = 2;
                }
                cArr3[iIntValue2] = ((Character) ((Method) objD4).invoke(null, objArr5)).charValue();
                cArr2[iIntValue2] = hsVar.b;
                cArr4[hsVar.d] = (char) (((((long) (cArr2[iIntValue2] ^ cArr[hsVar.d])) ^ (a ^ 9010024738234916139L)) ^ ((long) ((int) (((long) c) ^ 9010024738234916139L)))) ^ ((long) ((char) (((long) e) ^ 9010024738234916139L))));
                hsVar.d++;
                i3 = 0;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr4);
    }

    public static Object[] c(Context context, int i, int i2) {
        int i3;
        int i4 = 1;
        if (context == null) {
            Object[] objArr = {null, new int[]{i}, new int[]{i}, new int[1]};
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i5 = (((~((~elapsedCpuTime) | 791142111)) * PaymentManager.ERROR_SPAY_RESET) - 351057913) + ((50400260 | elapsedCpuTime) * 116) + (((~(elapsedCpuTime | (-774298336))) | 33556484) * 116);
            int i6 = (i2 & i5) + (i2 | i5);
            int i7 = i6 << 13;
            int i8 = (~(i6 & i7)) & (i6 | i7);
            int i9 = i8 ^ (i8 >>> 17);
            int i10 = i9 << 5;
            ((int[]) objArr[3])[0] = (i9 & (~i10)) | ((~i9) & i10);
            return objArr;
        }
        try {
            Object[] objArr2 = new Object[1];
            h("\u0000\u0000\u0000\u0000", (char) (ViewConfiguration.getTouchSlop() >> 8), "澅䅜絯㱔\uef56灏놯\uf6c8瘮\uffc9婯䀞솉皉뼟\ue274閆ﾰ䳇盄\ue999൴푢䕖뜛伯ዺ哥ﱩ惱䧥撬긥ᄼ밹妐\ue2e1琗", "綶丟㥯瘒", TextUtils.indexOf("", "", 0), objArr2);
            Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
            int i11 = -TextUtils.indexOf("", "");
            int iB = fm.AnonymousClass3.b();
            int i12 = (i11 * (-743)) - 9367001;
            int i13 = (i11 ^ 12607) | (i11 & 12607);
            int i14 = (~((i11 ^ iB) | (i11 & iB))) | (~i13);
            int i15 = ~((iB ^ 12607) | (iB & 12607));
            int i16 = -(-(((i15 ^ i14) | (i15 & i14)) * (-744)));
            int i17 = ~i11;
            char c2 = (char) ((((i12 | i16) << 1) - (i16 ^ i12)) + (((~iB) | (~((i17 ^ (-12608)) | (i17 & (-12608))))) * 744) + (((i13 ^ iB) | (i13 & iB)) * 744));
            int size = View.MeasureSpec.getSize(0);
            int i18 = size * 624;
            int i19 = ((1387326696 | i18) << 1) - (i18 ^ 1387326696);
            int i20 = (672024363 ^ size) | (672024363 & size);
            int i21 = -(-((~((i20 ^ i) | (i20 & i))) * 623));
            int i22 = (i19 ^ i21) + ((i19 & i21) << 1);
            int i23 = ~i;
            int i24 = -(-(((~((~size) | (-672024364))) | i23) * (-623)));
            int i25 = (~i20) | (~(672024363 | i));
            int i26 = ~(size | i);
            Object[] objArr4 = new Object[1];
            h("\u0000\u0000\u0000\u0000", c2, "ᡕ咭䑆夘묺ꉭ켃\uf4ea￦ᘎ펇䠵ᣝꩿ鰵\uf46a槌\udcfeⲠ\ued0e䃳嶙\ud903\u0018悁સ\uec5d掩⻮䷢諒", "퓤\uf1b8㿗輱", (i22 ^ i24) + ((i24 & i22) << 1) + (((i26 ^ i25) | (i26 & i25)) * 623), objArr4);
            try {
                Object[] objArr5 = {(String) objArr4[0]};
                Object[] objArr6 = new Object[1];
                h("\u0000\u0000\u0000\u0000", (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), "澅䅜絯㱔\uef56灏놯\uf6c8瘮\uffc9婯䀞솉皉뼟\ue274閆ﾰ䳇盄\ue999൴푢䕖뜛伯ዺ哥ﱩ惱䧥撬긥ᄼ밹妐\ue2e1琗", "綶丟㥯瘒", TextUtils.indexOf("", "", 0), objArr6);
                objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(String.class).newInstance(objArr5);
                int iResolveSize = View.resolveSize(0, 0);
                int iB2 = fm.AnonymousClass3.b();
                int i27 = iResolveSize * (-183);
                int i28 = (10017750 ^ i27) + ((i27 & 10017750) << 1);
                int i29 = ~iResolveSize;
                int i30 = -(-(((i29 & 54150) | (i29 ^ 54150)) * (-368)));
                int i31 = (iResolveSize ^ (-54151)) | (iResolveSize & (-54151));
                int i32 = ~iB2;
                int i33 = (i28 ^ i30) + ((i30 & i28) << 1) + (((i31 ^ i32) | (i31 & i32)) * 184);
                int i34 = ~((i29 & (-54151)) | (i29 ^ (-54151)));
                int i35 = ~((i32 ^ iResolveSize) | (i32 & iResolveSize));
                int i36 = (i34 ^ i35) | (i35 & i34);
                int i37 = ~((iResolveSize ^ 54150) | (iResolveSize & 54150));
                int i38 = ((i36 ^ i37) | (i37 & i36)) * 184;
                int offsetAfter = TextUtils.getOffsetAfter("", 0);
                int i39 = ~offsetAfter;
                int i40 = (offsetAfter * (-751)) + 484050545 + (((~((i39 ^ 177933470) | (i39 & 177933470))) | (~((i39 ^ i) | (i39 & i)))) * 1504);
                int i41 = (i39 & (-177933471)) | ((-177933471) ^ i39);
                int i42 = -(-((~(i41 | i)) * (-1504)));
                int i43 = ~i41;
                int i44 = ~((offsetAfter ^ 177933470) | (offsetAfter & 177933470));
                Object[] objArr7 = new Object[1];
                h("\u0000\u0000\u0000\u0000", (char) ((i33 & i38) + (i38 | i33)), "ˀ빗ṙ䡞칄稻\ud8c8碐ⴎ\u086c\ue921밖韠拎蟉〩鹋㶊棒罁ꎇ㹅ﻭ廙ఖꈟ\u2efa\u0d51㔻뎿ᵠ", "慥擳蛵쯓", (((i40 ^ i42) + ((i42 & i40) << 1)) - (~(((i44 ^ i43) | (i44 & i43)) * 752))) - 1, objArr7);
                try {
                    Object[] objArr8 = {(String) objArr7[0]};
                    Object[] objArr9 = new Object[1];
                    h("\u0000\u0000\u0000\u0000", (char) TextUtils.getCapsMode("", 0, 0), "澅䅜絯㱔\uef56灏놯\uf6c8瘮\uffc9婯䀞솉皉뼟\ue274閆ﾰ䳇盄\ue999൴푢䕖뜛伯ዺ哥ﱩ惱䧥撬긥ᄼ밹妐\ue2e1琗", "綶丟㥯瘒", ViewConfiguration.getMinimumFlingVelocity() >> 16, objArr9);
                    objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(String.class).newInstance(objArr8);
                    try {
                        int i45 = -(ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int i46 = i45 * 628;
                        int i47 = (i46 ^ 628) + ((i46 & 628) << 1);
                        int i48 = i ^ 1;
                        int i49 = (i & 1) | i48;
                        int i50 = ~i45;
                        int i51 = ((i49 ^ i50) | (i49 & i50)) * (-627);
                        int i52 = (i47 ^ i51) + ((i47 & i51) << 1);
                        int i53 = ~((i ^ (-2)) | (i & (-2)));
                        int i54 = ((i53 ^ i45) | (i53 & i45)) * (-627);
                        int i55 = (i52 & i54) + (i54 | i52);
                        int i56 = ~((i23 ^ 1) | (i23 & 1));
                        int i57 = ~(i45 | i);
                        int i58 = ((i57 ^ i56) | (i57 & i56)) * 627;
                        Object[] objArr10 = new Object[1];
                        i("\uf03f뵬\uf05e簑湬\uec2e\ude22\uf41c鵩硚\ue87a\udac2\uf8c4璨\ue4bc훌ﲾ烵\ue112쵚\ue14c潀ﵔ쥴\ue526殛了", (i55 ^ i58) + ((i58 & i55) << 1), objArr10);
                        Class<?> cls = Class.forName((String) objArr10[0]);
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0, 0);
                        int iB3 = fm.AnonymousClass3.b();
                        int i59 = (iLastIndexOf * 371) + 17472616;
                        int i60 = ~iB3;
                        int i61 = ~((i60 & (-47097)) | (i60 ^ (-47097)));
                        int i62 = ~iLastIndexOf;
                        int i63 = ~((i62 ^ iB3) | (i62 & iB3));
                        int i64 = ((i61 ^ i63) | (i61 & i63)) * (-370);
                        int i65 = (i59 & i64) + (i64 | i59);
                        int i66 = ~((i62 ^ i60) | (i62 & i60));
                        int i67 = ~((iB3 & (-47097)) | (iB3 ^ (-47097)));
                        int i68 = (i66 ^ i67) | (i66 & i67);
                        int i69 = ~((47096 & iLastIndexOf) | (iLastIndexOf ^ 47096));
                        int i70 = -(-(((i68 ^ i69) | (i68 & i69)) * (-370)));
                        int i71 = ((i65 | i70) << 1) - (i70 ^ i65);
                        int i72 = -(-(i69 * 370));
                        Object[] objArr11 = new Object[1];
                        h("\u0000\u0000\u0000\u0000", (char) (((i71 | i72) << 1) - (i72 ^ i71)), "꠲뙈䛾忘\uee38馿涐㗺\udbb4ꮼ碗腆୫뙷琇☑땺", "륫\udb49\uf7e5龷", (-438613575) - (~(-(SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)))), objArr11);
                        Object objInvoke = cls.getMethod((String) objArr11[0], null).invoke(context, null);
                        try {
                            int i73 = -(ViewConfiguration.getTouchSlop() >> 8);
                            int i74 = i73 * 860;
                            int i75 = ((i74 | (-858)) << 1) - (i74 ^ (-858));
                            int i76 = -(-(((i73 ^ i) | (i73 & i)) * (-859)));
                            int i77 = (i75 ^ i76) + ((i76 & i75) << 1);
                            int i78 = ~((i23 ^ i73) | (i23 & i73));
                            int i79 = ~i73;
                            int i80 = ~((i79 ^ (-2)) | (i79 & (-2)) | i);
                            int i81 = -(-(((i78 ^ i80) | (i78 & i80)) * 859));
                            int i82 = (i77 & i81) + (i81 | i77);
                            int i83 = -(-(((~((i73 ^ (-2)) | (i73 & (-2)))) | (~((i23 ^ (-2)) | (i23 & (-2))))) * 859));
                            Object[] objArr12 = new Object[1];
                            i("\uf03f뵬\uf05e簑湬\uec2e\ude22\uf41c鵩硚\ue87a\udac2\uf8c4璨\ue4bc훌ﲾ烵\ue112쵚\ue14c潀ﵔ쥴\ue526殛了", ((i82 | i83) << 1) - (i83 ^ i82), objArr12);
                            Class<?> cls2 = Class.forName((String) objArr12[0]);
                            int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0);
                            int i84 = ~iResolveSizeAndState;
                            int i85 = (iResolveSizeAndState * (-381)) + 3607680 + (i84 * (-191));
                            int i86 = ~((i ^ 18790) | (i & 18790));
                            int i87 = -(-(((iResolveSizeAndState ^ i86) | (i86 & iResolveSizeAndState)) * 191));
                            int i88 = ~((i84 ^ 18790) | (i84 & 18790));
                            int i89 = ~((i23 ^ 18790) | (i23 & 18790));
                            Object[] objArr13 = new Object[1];
                            h("\u0000\u0000\u0000\u0000", (char) ((((i85 | i87) << 1) - (i85 ^ i87)) + (((i88 & i89) | (i88 ^ i89)) * 191)), "ᛂ庙잩曛㔇卶䕉⡘⹉ሷ哜\ueb56낌\ue40e", "\ufaed磊昧杉", KeyEvent.getDeadChar(0, 0), objArr13);
                            try {
                                Object[] objArr14 = {cls2.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                Object[] objArr15 = new Object[1];
                                i("꜃\uef51Ꝣ⸬ᮝ駟ィꌠ珨⩧鶋㑃꿸⚕配㡍ꮂ⋈铣⏛뙃㵿裥⟑눞㦽豔⬼뺬㗯耾⺈륹〗므ዀ蔑", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), objArr15);
                                Class<?> cls3 = Class.forName((String) objArr15[0]);
                                int gidForName = Process.getGidForName("");
                                Object[] objArr16 = new Object[1];
                                h("\u0000\u0000\u0000\u0000", (char) ((36085 & gidForName) + (gidForName | 36085)), "튟\uf02e嵷둍\ua62f姷곷긱啱絺\ude69滝叺䬐", "\ue0a8蚄\uf415抌", TextUtils.indexOf("", "", 0, 0), objArr16);
                                Object objInvoke2 = cls3.getMethod((String) objArr16[0], String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                int i90 = -(ViewConfiguration.getJumpTapTimeout() >> 16);
                                int i91 = i90 * 615;
                                int i92 = ~i90;
                                int i93 = ~((i92 ^ 9702) | (i92 & 9702));
                                int i94 = (i93 & i) | (i ^ i93);
                                int i95 = ~((i90 & (-9703)) | (i90 ^ (-9703)));
                                int i96 = ~((i92 ^ i23) | (i92 & i23));
                                int i97 = (i93 ^ i96) | (i96 & i93);
                                int i98 = ~((i23 ^ 9702) | (i23 & 9702));
                                int i99 = (i92 ^ (-9703)) | (i92 & (-9703));
                                int i100 = ~((i99 ^ i23) | (i99 & i23));
                                int i101 = i90 | i23;
                                int i102 = ~((i101 ^ 9702) | (i101 & 9702));
                                char c3 = (char) (((-5947326) ^ i91) + ((i91 & (-5947326)) << 1) + (((i94 & i95) | (i94 ^ i95)) * 614) + (((i97 & i98) | (i97 ^ i98)) * (-1228)) + (((i102 ^ i100) | (i102 & i100)) * 614));
                                Object[] objArr17 = new Object[1];
                                h("\u0000\u0000\u0000\u0000", c3, "칶\uf7dc쐙ḵ\u2e68㼘େ\ua4c7悻웶\u0eff\uf3d3刧왰麘椐ኟ蕒⏸緼䡽⧡찐ঙ⏬湒볢퍶\ueb80꯬", "礦î\ue689꼥", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr17);
                                Class<?> cls4 = Class.forName((String) objArr17[0]);
                                int i103 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                                Object[] objArr18 = new Object[1];
                                i("邂荒郱䈨\uf1a6珧ꔞ钯\ue649䙹瞡ꆾ顿䪊", ((i103 | 1) << 1) - (i103 ^ 1), objArr18);
                                Object[] objArr19 = (Object[]) cls4.getField((String) objArr18[0]).get(objInvoke2);
                                int length = objArr19.length;
                                int i104 = 0;
                                while (i104 < length) {
                                    Object obj = objArr19[i104];
                                    int i105 = -View.resolveSizeAndState(0, 0, 0);
                                    Object[] objArr20 = new Object[i4];
                                    i("뻑攳뺉ꐎ賏ໜ쭯몤衦", (i105 & 1) + (i105 | i4), objArr20);
                                    try {
                                        Object[] objArr21 = new Object[i4];
                                        objArr21[0] = (String) objArr20[0];
                                        char cIndexOf = (char) TextUtils.indexOf("", "", 0);
                                        int i106 = -Process.getGidForName("");
                                        Object[] objArr22 = new Object[i4];
                                        h("\u0000\u0000\u0000\u0000", cIndexOf, "읖傔嫫ፎ瀀꜇굽㎙腤ꯙ㳼樦ṡ댄༤甿䤺ڨ则䝥컃픠懲䭺俁뫑톭⻍뽞̑\uedd0䡀쑔ᮻ\ue32c㨸\uf1d7", "醫鿄奍\ue5bb", (i106 & 1302316176) + (i106 | 1302316176), objArr22);
                                        Class<?> cls5 = Class.forName((String) objArr22[0]);
                                        char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                                        int i107 = -TextUtils.indexOf((CharSequence) "", '0');
                                        int i108 = ~((~i107) | (-1845396247));
                                        int i109 = (i107 ^ 1845396246) | (i107 & 1845396246);
                                        int i110 = ~((i109 ^ i) | (i109 & i));
                                        int i111 = (i107 * 477) + 389888941 + (((i108 ^ i110) | (i110 & i108)) * (-476));
                                        int i112 = -(-((~(i109 | i)) * 952));
                                        int i113 = (i111 & i112) + (i111 | i112);
                                        int i114 = (i23 ^ 1845396246) | (i23 & 1845396246);
                                        int i115 = (~((i114 ^ i107) | (i114 & i107))) * 476;
                                        Object[] objArr23 = new Object[1];
                                        h("\u0000\u0000\u0000\u0000", fadingEdgeLength, "킒싊㳑鶩桫\ue547倏쯝햇ᡡꑣ", "\ueaf6ż澒찮", (i113 & i115) + (i115 | i113), objArr23);
                                        Object objInvoke3 = cls5.getMethod((String) objArr23[0], String.class).invoke(null, objArr21);
                                        try {
                                            int i116 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                                            int iB4 = fm.AnonymousClass3.b();
                                            int i117 = i116 * (-495);
                                            int i118 = (((-6838425) | i117) << 1) - (i117 ^ (-6838425));
                                            int i119 = ~i116;
                                            Object[] objArr24 = objArr19;
                                            int i120 = ~((i119 ^ (-13816)) | (i119 & (-13816)));
                                            int i121 = ~((i119 ^ iB4) | (i119 & iB4));
                                            int i122 = ((i120 ^ i121) | (i121 & i120)) * 992;
                                            int i123 = i120 | (~(i119 | iB4));
                                            int i124 = ~iB4;
                                            int i125 = (i116 & i124) | (i116 ^ i124);
                                            int i126 = ~((i125 ^ 13815) | (i125 & 13815));
                                            int i127 = (i118 & i122) + (i118 | i122) + (((i123 ^ i126) | (i123 & i126)) * (-496));
                                            int i128 = (iB4 | 13815) * 496;
                                            Object[] objArr25 = new Object[1];
                                            h("\u0000\u0000\u0000\u0000", (char) ((i127 ^ i128) + ((i128 & i127) << 1)), "끅ک馘캸沮⬃ຈ浉\udb00䠷柽鋗愑\uf05e忐ኟ䪾\u0b58俐삜홱晶䜲즜誘த㱮嫩", "鶔మ\uf880昵", Drawable.resolveOpacity(0, 0), objArr25);
                                            Class<?> cls6 = Class.forName((String) objArr25[0]);
                                            Object[] objArr26 = new Object[1];
                                            h("\u0000\u0000\u0000\u0000", (char) Gravity.getAbsoluteGravity(0, 0), "⻒虝Ṻ쿕ꧧ狖鋙野沽≔ꕜ", "ᱺ⑲冹쩈", (-1188793829) - (~TextUtils.getOffsetAfter("", 0)), objArr26);
                                            try {
                                                Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls6.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                char cMyPid = (char) (Process.myPid() >> 22);
                                                int i129 = -(-(ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                                                Object[] objArr28 = new Object[1];
                                                h("\u0000\u0000\u0000\u0000", cMyPid, "읖傔嫫ፎ瀀꜇굽㎙腤ꯙ㳼樦ṡ댄༤甿䤺ڨ则䝥컃픠懲䭺俁뫑톭⻍뽞̑\uedd0䡀쑔ᮻ\ue32c㨸\uf1d7", "醫鿄奍\ue5bb", (i129 ^ 1302316176) + ((i129 & 1302316176) << 1), objArr28);
                                                Class<?> cls7 = Class.forName((String) objArr28[0]);
                                                int i130 = -TextUtils.indexOf("", "", 0, 0);
                                                Object[] objArr29 = new Object[1];
                                                i("갴ꭑ걓樧改\ue771☤ꠊ數湯\ue33f⊘ꓯ抟\ueff5⻝ꂹ曀\uea5a㔆뵥祦\uf60a", (i130 & 1) + (i130 | 1), objArr29);
                                                Object objInvoke4 = cls7.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                int length2 = objArr3.length;
                                                int i131 = 0;
                                                while (i131 < 2) {
                                                    Object obj2 = objArr3[i131];
                                                    try {
                                                        int i132 = -(ViewConfiguration.getScrollBarFadeDuration() >> 16);
                                                        int iB5 = fm.AnonymousClass3.b();
                                                        int i133 = i132 * 881;
                                                        int i134 = ~i132;
                                                        int i135 = (~(i134 | iB5)) | (~(i134 | (-2)));
                                                        int i136 = ~(iB5 | (-2));
                                                        int i137 = length;
                                                        int i138 = ((((i133 | 881) << 1) - (i133 ^ 881)) - (~(-(-(((i135 ^ i136) | (i135 & i136)) * (-880)))))) - 1;
                                                        int i139 = ~iB5;
                                                        int i140 = ~((i139 & i134) | (i134 ^ i139));
                                                        int i141 = ~((i132 & iB5) | (i132 ^ iB5));
                                                        int i142 = -(-(((i140 ^ 1) | (i140 & 1) | i141) * (-880)));
                                                        Object[] objArr30 = new Object[1];
                                                        i("ᩬ菟ᨆ䊭录\udd05\uf81fḎ뭇䛳\ud942ﲡኁ䨆햂\uf0e2ᛱ丆퀼\ueb3fମ凨찭\uef76༥啠죎\ue3b1ρ奶쓏\ue62fО岑，\uda6b㡸惉", (((i138 | i142) << 1) - (i138 ^ i142)) + (i141 * 880), objArr30);
                                                        Class<?> cls8 = Class.forName((String) objArr30[0]);
                                                        Object[] objArr31 = new Object[1];
                                                        i("⛵髹⚒宏\u1afe颬භ⋌仝忄鳦ऽ⸎匦逘Թ⨡圾閤Ẳ㞬䣔觋\u1add㏹䰗贰", -MotionEvent.axisFromString(""), objArr31);
                                                        if (obj2.equals(cls8.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                            Object[] objArr32 = {null, new int[]{i}, new int[]{i48}, new int[]{(~(i & i)) & i}};
                                                            int i143 = (((578929298 | i) * 988) - 45532177) + (((~(598330010 | i23)) | 206967873) * (-1976)) + (((~((-226368586) | i)) | 578929298 | (~(226368585 | i23))) * 988);
                                                            int i144 = (i143 ^ 16) + ((i143 & 16) << 1);
                                                            int i145 = ~((i144 ^ i) | (i144 & i));
                                                            int i146 = ((((i144 * (-55)) - (~(-(-(i2 * (-55)))))) - 1) - (~(-(-(((i2 ^ i145) | (i2 & i145)) * 56))))) - 1;
                                                            int i147 = (~((i144 ^ i2) | (i144 & i2))) * (-56);
                                                            int i148 = (i146 & i147) + (i147 | i146) + (((~(i23 | i2)) | i144) * 56);
                                                            int i149 = i148 << 13;
                                                            int i150 = ((~i149) & i148) | ((~i148) & i149);
                                                            int i151 = i150 >>> 17;
                                                            int i152 = (i150 & (~i151)) | ((~i150) & i151);
                                                            int i153 = i152 << 5;
                                                            int i154 = i152 | i153;
                                                            return objArr32;
                                                        }
                                                        int i155 = i131 + 69;
                                                        i131 = (i155 & (-68)) + (i155 | (-68));
                                                        length = i137;
                                                    } catch (Throwable th) {
                                                        Throwable cause = th.getCause();
                                                        if (cause != null) {
                                                            throw cause;
                                                        }
                                                        throw th;
                                                    }
                                                }
                                                i104++;
                                                objArr19 = objArr24;
                                                i4 = 1;
                                            } catch (Throwable th2) {
                                                Throwable cause2 = th2.getCause();
                                                if (cause2 != null) {
                                                    throw cause2;
                                                }
                                                throw th2;
                                            }
                                        } catch (Throwable th3) {
                                            Throwable cause3 = th3.getCause();
                                            if (cause3 != null) {
                                                throw cause3;
                                            }
                                            throw th3;
                                        }
                                    } catch (Throwable th4) {
                                        Throwable cause4 = th4.getCause();
                                        if (cause4 != null) {
                                            throw cause4;
                                        }
                                        throw th4;
                                    }
                                }
                                i3 = i4;
                            } catch (Throwable th5) {
                                Throwable cause5 = th5.getCause();
                                if (cause5 != null) {
                                    throw cause5;
                                }
                                throw th5;
                            }
                        } catch (Throwable th6) {
                            Throwable cause6 = th6.getCause();
                            if (cause6 != null) {
                                throw cause6;
                            }
                            throw th6;
                        }
                    } catch (Throwable th7) {
                        Throwable cause7 = th7.getCause();
                        if (cause7 != null) {
                            throw cause7;
                        }
                        throw th7;
                    }
                } catch (Throwable th8) {
                    Throwable cause8 = th8.getCause();
                    if (cause8 != null) {
                        throw cause8;
                    }
                    throw th8;
                }
            } catch (Throwable th9) {
                Throwable cause9 = th9.getCause();
                if (cause9 != null) {
                    throw cause9;
                }
                throw th9;
            }
        } catch (Throwable unused) {
            i3 = 1;
        }
        int[] iArr = new int[i3];
        int[] iArr2 = new int[i3];
        iArr[0] = i;
        iArr2[0] = i;
        Object[] objArr33 = new Object[4];
        objArr33[0] = null;
        objArr33[i3] = iArr;
        objArr33[2] = iArr2;
        objArr33[3] = new int[i3];
        int iNextInt = new Random().nextInt(1836951956);
        int i156 = (((~((-267066204) | iNextInt)) | 785895635) * 262) + 544025807 + (((~((~iNextInt) | (-267066204))) | 785895635) * 262);
        int i157 = (i2 ^ i156) + ((i2 & i156) << 1);
        int i158 = i157 << 13;
        int i159 = (i157 & (~i158)) | ((~i157) & i158);
        int i160 = i159 >>> 17;
        int i161 = (~(i159 & i160)) & (i159 | i160);
        int i162 = i161 << 5;
        ((int[]) objArr33[3])[0] = (~(i161 & i162)) & (i161 | i162);
        return objArr33;
    }
}
