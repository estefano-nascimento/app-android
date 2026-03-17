package com.qualtrics.digital;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.tagmanager.ModuleDescriptor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.gson.Gson;
import com.qualtrics.digital.ui.EdgeToEdge;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes10.dex */
public class QualtricsEmbeddedFeedbackActivity extends AppCompatActivity {
    C0381j a;
    D b = D.a();
    private EmbeddedFeedbackCreative c;
    private static final byte[] $$c = {65, -97, -66, -108};
    private static final int $$d = 131;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {69, -35, SignedBytes.MAX_POWER_OF_TWO, 1, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = ModuleDescriptor.MODULE_VERSION;
    private static int ColorUtils = 0;
    private static int WakelockPlusApi = 1;
    private static char FlutterError = 30762;
    private static char IsEnabledMessageCompanion = 38707;
    private static char ColorUtilsCompanion = 8847;
    private static char IsEnabledMessage = 41188;

    public final class IntentKeys {
        public IntentKeys() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r7, byte r8, int r9) {
        /*
            int r8 = r8 * 3
            int r8 = 1 - r8
            byte[] r0 = com.qualtrics.digital.QualtricsEmbeddedFeedbackActivity.$$c
            int r9 = r9 * 4
            int r9 = r9 + 107
            int r7 = r7 + 4
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r9 = r7
            r3 = r8
            r4 = r2
            goto L2b
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            int r7 = r7 + 1
            r1[r3] = r5
            if (r4 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r6
        L2b:
            int r7 = r7 + r3
            r3 = r4
            r6 = r9
            r9 = r7
            r7 = r6
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsEmbeddedFeedbackActivity.$$e(int, byte, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void d(int r7, int r8, short r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 * 3
            int r8 = 36 - r8
            int r7 = r7 * 3
            int r7 = r7 + 67
            int r9 = 25 - r9
            byte[] r0 = com.qualtrics.digital.QualtricsEmbeddedFeedbackActivity.$$a
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L2b
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            int r8 = r8 + 1
            if (r4 != r9) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L26:
            r3 = r0[r8]
            r6 = r3
            r3 = r8
            r8 = r6
        L2b:
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.QualtricsEmbeddedFeedbackActivity.d(int, int, short, java.lang.Object[]):void");
    }

    private void a() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        EmbeddedFeedbackCreativeOptions embeddedFeedbackCreativeOptions = this.c.CreativeDefinition.Options;
        embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.ThumbUpBorderColor = embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.BorderColor;
        embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.ThumbDownBorderColor = embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.BorderColor;
        embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.ThumbUpFillColor = embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.FillColor;
        embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.ThumbDownFillColor = embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.FillColor;
        embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.EmojiBorderColor = embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.BorderColor;
        embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.EmojiFillColor = embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.FillColor;
        embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.EmojiTintColor = embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.BorderColor;
        int i4 = ColorUtils + 31;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void e(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            int i3 = $11 + 99;
            $10 = i3 % 128;
            int i4 = i3 % 2;
            cArr3[0] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
            cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
            int i5 = 58224;
            for (int i6 = 0; i6 < 16; i6++) {
                int i7 = $10 + 83;
                $11 = i7 % 128;
                int i8 = i7 % 2;
                char c = cArr3[1];
                char c2 = cArr3[0];
                try {
                    Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf((c2 + i5) ^ ((c2 << 4) + ((char) (((long) ColorUtilsCompanion) ^ 4302155562274205189L)))), Integer.valueOf(c2 >>> 5), Integer.valueOf(IsEnabledMessage)};
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        byte b = (byte) (-1);
                        byte b2 = (byte) (b + 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) Drawable.resolveOpacity(0, 0), View.MeasureSpec.getSize(0) + 907, 37 - View.resolveSize(0, 0), 418503545, false, $$e(b, b2, b2), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr3[0]), Integer.valueOf((cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) FlutterError) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(IsEnabledMessageCompanion)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) (-1);
                        byte b4 = (byte) (b3 + 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTapTimeout() >> 16), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 907, 37 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 418503545, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr3[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i5 -= 40503;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr3[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr3[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.blue(0), TextUtils.getOffsetBefore("", 0) + 47, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 27, -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            int i9 = $10 + 33;
            $11 = i9 % 128;
            int i10 = i9 % 2;
        }
        String str = new String(cArr2, 0, i);
        int i11 = $11 + 53;
        $10 = i11 % 128;
        int i12 = i11 % 2;
        objArr[0] = str;
    }

    public void setOrientation() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0 ? Build.VERSION.SDK_INT > 26 : Build.VERSION.SDK_INT > 40) {
            setRequestedOrientation(1);
            return;
        }
        setRequestedOrientation(-1);
        int i3 = WakelockPlusApi + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    private void a(ThemingUtils themingUtils) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        EmbeddedFeedbackCreativeOptions embeddedFeedbackCreativeOptions = this.c.CreativeDefinition.Options;
        embeddedFeedbackCreativeOptions.Questions.get(0).Appearance.RadioButtonUnselectedCircleColor = themingUtils.getHexColor(-12303292);
        Iterator<EmbeddedFeedbackCreativeQuestion> it = embeddedFeedbackCreativeOptions.Questions.iterator();
        int i4 = WakelockPlusApi + 33;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        while (it.hasNext()) {
            EmbeddedFeedbackQuestionAppearance embeddedFeedbackQuestionAppearance = it.next().Appearance;
            embeddedFeedbackQuestionAppearance.NoButtonBorderColor = embeddedFeedbackQuestionAppearance.ButtonBorderColor;
            embeddedFeedbackQuestionAppearance.NoButtonFillColor = embeddedFeedbackQuestionAppearance.ButtonFillColor;
            embeddedFeedbackQuestionAppearance.NoButtonTextColor = embeddedFeedbackQuestionAppearance.ButtonTextColor;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        setOrientation();
        super.onCreate(bundle);
        try {
            Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
            int i2 = 0;
            if (objColorUtils == null) {
                char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                int iIndexOf = 871 - TextUtils.indexOf((CharSequence) "", '0');
                int defaultSize = 35 - View.getDefaultSize(0, 0);
                byte[] bArr = $$a;
                Object[] objArr2 = new Object[1];
                d((byte) (-bArr[18]), (byte) (-bArr[34]), bArr[15], objArr2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, iIndexOf, defaultSize, 573025130, false, (String) objArr2[0], null);
            }
            long j = ((Field) objColorUtils).getLong(null);
            Object[] objArr3 = new Object[1];
            e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) - 24, new char[]{60335, 4006, 48059, 64074, 45191, 7137, 'g', 26760, 47714, 34103, 6492, 5672, 11215, 53257, 26915, 7473, 12134, 19312, 8448, 59127, 62395, 48771}, objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            Object[] objArr4 = new Object[1];
            e(15 - KeyEvent.getDeadChar(0, 0), new char[]{2207, 8946, 30703, 40496, 47700, 32998, 12582, 39297, 8508, 25010, 17624, 39608, 6380, 13680, 57451, 40723}, objArr4);
            long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
            Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
            if (objColorUtils2 == null) {
                char c2 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                int i3 = 873 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                int i4 = 36 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                Object[] objArr5 = new Object[1];
                d(r21[15], r21[22], (byte) (-$$a[23]), objArr5);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, i3, i4, -1719256914, false, (String) objArr5[0], null);
            }
            if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                int i5 = WakelockPlusApi + 43;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils3 == null) {
                    char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                    int i7 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 871;
                    int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 35;
                    byte[] bArr2 = $$a;
                    byte b = bArr2[3];
                    byte b2 = bArr2[15];
                    byte b3 = bArr2[24];
                    Object[] objArr6 = new Object[1];
                    d(b, b2, b3, objArr6);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, i7, fadingEdgeLength, 1224434860, false, (String) objArr6[0], null);
                }
                Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
                objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i8 = ((int[]) objArr7[2])[0];
                int i9 = ((int[]) objArr7[3])[0];
                String[] strArr = (String[]) objArr7[1];
                int i10 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().uiMode;
                int i11 = ((683304348 + (((~(1021239171 | i10)) | 134351361) * (-756))) + (((~i10) | 1021239171) * 756)) - 851921379;
                int i12 = (i11 << 13) ^ i11;
                int i13 = i12 ^ (i12 >>> 17);
                ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
                c = 3;
            } else {
                Object[] objArr8 = new Object[1];
                e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.indeterminate).substring(0, 3).codePointAt(2) - 98, new char[]{54214, 42677, 62383, 16131, 23138, 56321, 60335, 4006, 59089, 33665, 17149, 15315, 62883, 41964, 10132, 6438}, objArr8);
                Class<?> cls2 = Class.forName((String) objArr8[0]);
                Object[] objArr9 = new Object[1];
                e(17 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), new char[]{17284, 15897, 51652, 26781, 4926, 37200, 53164, 59140, 60883, 49880, 23844, 7857, 31067, 46962, 31303, 57135}, objArr9);
                int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
                try {
                    Object[] objArr10 = {502004398};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.keyCodeFromString(""), TextUtils.lastIndexOf("", '0', 0) + 1189, 33 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                    }
                    try {
                        Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -851921379, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                        Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                        if (objColorUtils5 == null) {
                            char c3 = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                            int iRed = Color.red(0) + 872;
                            int iMakeMeasureSpec = 35 - View.MeasureSpec.makeMeasureSpec(0, 0);
                            byte[] bArr3 = $$a;
                            Object[] objArr12 = new Object[1];
                            d(bArr3[3], bArr3[15], bArr3[24], objArr12);
                            objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c3, iRed, iMakeMeasureSpec, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), (Process.myPid() >> 22) + 1090, View.MeasureSpec.getMode(0) + 52), Boolean.TYPE});
                        }
                        Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                        Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                        if (objColorUtils6 == null) {
                            char c4 = (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
                            int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 873;
                            int i14 = 36 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                            byte[] bArr4 = $$a;
                            Object[] objArr14 = new Object[1];
                            d(bArr4[3], bArr4[15], bArr4[24], objArr14);
                            objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c4, iLastIndexOf, i14, 1224434860, false, (String) objArr14[0], null);
                        }
                        ((Field) objColorUtils6).set(null, objArr13);
                        try {
                            Object[] objArr15 = new Object[1];
                            e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_selected).substring(3, 9).codePointAt(4) - 79, new char[]{60335, 4006, 48059, 64074, 45191, 7137, 'g', 26760, 47714, 34103, 6492, 5672, 11215, 53257, 26915, 7473, 12134, 19312, 8448, 59127, 62395, 48771}, objArr15);
                            Class<?> cls3 = Class.forName((String) objArr15[0]);
                            Object[] objArr16 = new Object[1];
                            e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, new char[]{2207, 8946, 30703, 40496, 47700, 32998, 12582, 39297, 8508, 25010, 17624, 39608, 6380, 13680, 57451, 40723}, objArr16);
                            long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                            Long lValueOf = Long.valueOf(jLongValue2);
                            Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                            if (objColorUtils7 == null) {
                                char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                                int i15 = 872 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                                int doubleTapTimeout = 35 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                                Object[] objArr17 = new Object[1];
                                d(r14[15], r14[22], (byte) (-$$a[23]), objArr17);
                                objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, i15, doubleTapTimeout, -1719256914, false, (String) objArr17[0], null);
                            }
                            ((Field) objColorUtils7).set(null, lValueOf);
                            Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                            Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                            if (objColorUtils8 == null) {
                                char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                                int maximumDrawingCacheSize = 872 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                                int iIndexOf2 = 34 - TextUtils.indexOf((CharSequence) "", '0');
                                byte[] bArr5 = $$a;
                                Object[] objArr18 = new Object[1];
                                d((byte) (-bArr5[18]), (byte) (-bArr5[34]), bArr5[15], objArr18);
                                objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, maximumDrawingCacheSize, iIndexOf2, 573025130, false, (String) objArr18[0], null);
                            }
                            ((Field) objColorUtils8).set(null, lValueOf2);
                            objArr = objArr13;
                            c = 3;
                        } catch (Exception unused) {
                            throw new RuntimeException();
                        }
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            int i16 = ((int[]) objArr[c])[0];
            int i17 = ((int[]) objArr[2])[0];
            if (i17 != i16) {
                ArrayList arrayList = new ArrayList();
                String[] strArr2 = (String[]) objArr[1];
                if (strArr2 != null) {
                    while (i2 < strArr2.length) {
                        arrayList.add(strArr2[i2]);
                        i2++;
                        int i18 = ColorUtils + 91;
                        WakelockPlusApi = i18 % 128;
                        int i19 = i18 % 2;
                    }
                }
                throw new RuntimeException(String.valueOf(i17));
            }
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i20 = ((int[]) objArr[0])[0];
            int i21 = ((int[]) objArr[2])[0];
            int i22 = ((int[]) objArr[3])[0];
            String[] strArr3 = (String[]) objArr[1];
            int i23 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().densityDpi;
            int i24 = i20 + (((~((-1127418778) | i23)) | 1117705842) * 398) + 1570851854 + (((~((~i23) | (-1127418778))) | 1117705842) * 398);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr19[0])[0] = i26 ^ (i26 << 5);
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.IsEnabledMessageCompanion(ContextCompat.getDrawable(this, R.drawable.bottom_border));
                supportActionBar.IsEnabledMessageCompanion(0.0f);
                supportActionBar.IsEnabledMessageCompanion();
            } else {
                B.a("Support action bar is null");
            }
            getWindow().setSoftInputMode(16);
            EdgeToEdge.enableWhenSupportedFor(this);
            Intent intent = getIntent();
            int i27 = ((int[]) objArr19[0])[0];
            int i28 = i27 * i27;
            int i29 = -(2012064500 * i27);
            int i30 = ((((i28 | i29) << 1) - (i28 ^ i29)) - (~(-(i27 * 1178199220)))) - 1;
            int i31 = (i30 & (-1653389424)) + ((-1653389424) | i30);
            int i32 = i31 >> 17;
            int i33 = (((i32 | (-65535)) << 1) - (i32 ^ (-65535))) / 32768;
            int i34 = (i33 ^ 1) + ((i33 & 1) << 1);
            int i35 = -((((i32 - 65535) / 32768) + 1) ^ ((i31 ^ i34) + ((i31 & i34) << 1)));
            int i36 = ((i35 | 2) << 1) - (i35 ^ 2);
            int i37 = i36 >> 17;
            int i38 = (((i37 | (-65535)) << 1) - (i37 ^ (-65535))) / 32768;
            int i39 = (i38 ^ 1) + ((i38 & 1) << 1);
            String stringExtra = intent.getStringExtra("25\\8\\11\\1\\4\\SURVEY_ID".substring(16392 / (((-((i39 ^ 1) + ((i39 & 1) << 1))) & i36) * 683)));
            String stringExtra2 = intent.getStringExtra("ACTION_SET_ID");
            String stringExtra3 = intent.getStringExtra("INTERCEPT_ID");
            String stringExtra4 = intent.getStringExtra("CREATIVE_ID");
            String stringExtra5 = intent.getStringExtra("BASE_URL");
            Map map = (Map) intent.getSerializableExtra("EMBEDDED_DATA");
            this.c = (EmbeddedFeedbackCreative) new Gson().fromJson(intent.getStringExtra("CREATIVE"), EmbeddedFeedbackCreative.class);
            F f = new F(getApplicationContext());
            E e = new E(f);
            a();
            a(f);
            if (e.a(this.c.CreativeDefinition.Options)) {
                EmbeddedFeedbackCreativeDefinition embeddedFeedbackCreativeDefinition = this.c.CreativeDefinition;
                embeddedFeedbackCreativeDefinition.Options = e.a(embeddedFeedbackCreativeDefinition.Options, Qualtrics.instance().b);
            }
            C0381j c0381j = new C0381j(this, this.c.CreativeDefinition.Options, Qualtrics.instance().properties, D.a(), stringExtra3, stringExtra2, stringExtra4, new C0382k(stringExtra3, stringExtra5, stringExtra, map, this.c.CreativeDefinition.Options.SurveyVersionId, SDKUtils.b(), D.a(), Properties.instance(getApplicationContext())), Qualtrics.instance().b.getEmbeddedAppFeedbackTheme());
            this.a = c0381j;
            c0381j.f();
            int i40 = WakelockPlusApi + 53;
            ColorUtils = i40 % 128;
            int i41 = i40 % 2;
        } catch (Exception e2) {
            this.b.a("Unable to start MEF Activity", true, (Throwable) e2);
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
            int iRed = Color.red(0) + 872;
            int iRed2 = 35 - Color.red(0);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            d((byte) (-bArr[18]), (byte) (-bArr[34]), bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, iRed, iRed2, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_dialog_touch_sensor).substring(0, 2).codePointAt(0) - 62, new char[]{60335, 4006, 48059, 64074, 45191, 7137, 'g', 26760, 47714, 34103, 6492, 5672, 11215, 53257, 26915, 7473, 12134, 19312, 8448, 59127, 62395, 48771}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        e((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 15, new char[]{2207, 8946, 30703, 40496, 47700, 32998, 12582, 39297, 8508, 25010, 17624, 39608, 6380, 13680, 57451, 40723}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
            int iAlpha = Color.alpha(0) + 872;
            int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 35;
            Object[] objArr5 = new Object[1];
            d(r16[15], r16[22], (byte) (-$$a[23]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iAlpha, maxKeyCode, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i2 = ColorUtils + 109;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                int iResolveOpacity = 872 - Drawable.resolveOpacity(0, 0);
                int iAxisFromString = 34 - MotionEvent.axisFromString("");
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                d(bArr2[3], bArr2[15], bArr2[24], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, iResolveOpacity, iAxisFromString, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iMyUid = Process.myUid();
            int i6 = ~iMyUid;
            int i7 = ((((-44889801) + (((~((-532302098) | i6)) | (~((-623288436) | iMyUid))) * 217)) + (((~(iMyUid | (-532302098))) | 86114321) * 217)) + (((~((-623288436) | i6)) | 532302097) * 217)) - 1864259629;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_action_mode_done).substring(1, 3).length() + 14, new char[]{54214, 42677, 62383, 16131, 23138, 56321, 60335, 4006, 59089, 33665, 17149, 15315, 62883, 41964, 10132, 6438}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            e(MotionEvent.axisFromString("") + 17, new char[]{17284, 15897, 51652, 26781, 4926, 37200, 53164, 59140, 60883, 49880, 23844, 7857, 31067, 46962, 31303, 57135}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1592176744};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.green(0), 1188 - View.MeasureSpec.makeMeasureSpec(0, 0), Color.rgb(0, 0, 0) + 16777249, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1864259629, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cAlpha = (char) Color.alpha(0);
                    int iBlue = Color.blue(0) + 872;
                    int bitsPerPixel = 34 - ImageFormat.getBitsPerPixel(0);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    d(bArr3[3], bArr3[15], bArr3[24], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, iBlue, bitsPerPixel, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.indexOf("", "", 0, 0), 1089 - TextUtils.indexOf((CharSequence) "", '0', 0), TextUtils.lastIndexOf("", '0', 0, 0) + 53), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                    int size = 872 - View.MeasureSpec.getSize(0);
                    int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    d(bArr4[3], bArr4[15], bArr4[24], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, size, iCombineMeasuredStates, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    e(TextUtils.lastIndexOf("", '0', 0, 0) + 23, new char[]{60335, 4006, 48059, 64074, 45191, 7137, 'g', 26760, 47714, 34103, 6492, 5672, 11215, 53257, 26915, 7473, 12134, 19312, 8448, 59127, 62395, 48771}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    e(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) - 93, new char[]{2207, 8946, 30703, 40496, 47700, 32998, 12582, 39297, 8508, 25010, 17624, 39608, 6380, 13680, 57451, 40723}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
                        int iResolveSize = 872 - View.resolveSize(0, 0);
                        int i10 = 36 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                        Object[] objArr17 = new Object[1];
                        d(r7[15], r7[22], (byte) (-$$a[23]), objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, iResolveSize, i10, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        int iIndexOf = TextUtils.indexOf("", "", 0) + 872;
                        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        d((byte) (-bArr5[18]), (byte) (-bArr5[34]), bArr5[15], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, iIndexOf, packedPositionGroup, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                    c = 3;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        if (((int[]) objArr[2])[0] != ((int[]) objArr[c])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i11 = ColorUtils + 119;
                WakelockPlusApi = i11 % 128;
                int i12 = i11 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw null;
        }
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i13 = ((int[]) objArr[0])[0];
        int i14 = ((int[]) objArr[2])[0];
        int i15 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iMyTid = Process.myTid();
        int i16 = i13 + (-265095740) + (((~((-62951298) | iMyTid)) | 16779777) * 1504) + ((~(iMyTid | (-46171521))) * (-1504)) + 1953705440;
        int i17 = (i16 << 13) ^ i16;
        int i18 = i17 ^ (i17 >>> 17);
        ((int[]) objArr19[0])[0] = i18 ^ (i18 << 5);
        int i19 = ColorUtils + 59;
        WakelockPlusApi = i19 % 128;
        int i20 = i19 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ColorUtils + 103;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onStart();
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 117;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
