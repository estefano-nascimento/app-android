package br.com.xpinc.mobile.commons.inappreview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.google.common.base.Ascii;
import com.google.crypto.tink.util.SecretBytes;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.android.support.DaggerAppCompatActivity;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsCallback;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003R\"\u0010\u000e\u001a\u00020\r8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/commons/inappreview/InAppReviewActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "onNewIntent", "(Landroid/content/Intent;)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InAppReviewActivity extends DaggerAppCompatActivity {

    @Inject
    public IReporter reporter;
    private static final byte[] $$c = {91, -34, Ascii.VT, 84};
    private static final int $$d = ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {98, -15, 80, 50, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 162;
    private static int FlutterError = 0;
    private static int ColorUtilsCompanion = 1;
    private static int[] IsEnabledMessageCompanion = {2006384658, 1863326491, -797712385, -1723591260, -2093404054, -73639223, 1910665221, 1983058408, 1722101666, -1522756262, -1368955800, 1508329957, 724334650, 1633216800, 522285529, 1577856887, -698178352, 205287487};

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r7, byte r8, short r9) {
        /*
            byte[] r0 = br.com.xpinc.mobile.commons.inappreview.InAppReviewActivity.$$c
            int r9 = r9 * 3
            int r9 = r9 + 1
            int r7 = r7 * 4
            int r7 = 4 - r7
            int r8 = r8 * 8
            int r8 = 111 - r8
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L17
            r8 = r7
            r3 = r9
            r4 = r2
            goto L2a
        L17:
            r3 = r2
            r6 = r8
            r8 = r7
            r7 = r6
        L1b:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r9) goto L28
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L28:
            r3 = r0[r8]
        L2a:
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.inappreview.InAppReviewActivity.$$e(byte, byte, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 3
            int r5 = r5 + 67
            int r6 = 25 - r6
            int r7 = r7 * 3
            int r7 = 37 - r7
            byte[] r0 = br.com.xpinc.mobile.commons.inappreview.InAppReviewActivity.$$a
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r6
            r3 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L24:
            r4 = r0[r7]
        L26:
            int r7 = r7 + 1
            int r5 = r5 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.inappreview.InAppReviewActivity.a(byte, byte, short, java.lang.Object[]):void");
    }

    @Inject
    public InAppReviewActivity() {
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        IReporter iReporter = this.reporter;
        if (iReporter != null) {
            int i2 = ColorUtilsCompanion + 75;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 95 / 0;
            }
            return iReporter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = FlutterError + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int[] iArr2;
        int i2 = 2;
        int i3 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = IsEnabledMessageCompanion;
        int i4 = 503835884;
        int i5 = 1;
        int i6 = 0;
        if (iArr3 != null) {
            int i7 = $10 + 97;
            $11 = i7 % 128;
            int i8 = i7 % 2;
            int length = iArr3.length;
            int[] iArr4 = new int[length];
            int i9 = 0;
            while (i9 < length) {
                int i10 = $11 + 27;
                $10 = i10 % 128;
                int i11 = i10 % i2;
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i6] = Integer.valueOf(iArr3[i9]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(i4);
                    if (objColorUtils == null) {
                        byte b = (byte) i6;
                        byte b2 = (byte) (b + 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - ImageFormat.getBitsPerPixel(i6)), ((Process.getThreadPriority(i6) + 20) >> 6) + 2885, TextUtils.getOffsetBefore("", i6) + 41, -441159384, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{Integer.TYPE});
                    }
                    iArr4[i9] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    i9++;
                    i2 = 2;
                    i4 = 503835884;
                    i6 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr3 = iArr4;
        }
        int length2 = iArr3.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = IsEnabledMessageCompanion;
        float f = 0.0f;
        if (iArr6 != null) {
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i12 = 0;
            while (i12 < length3) {
                try {
                    Object[] objArr3 = new Object[i5];
                    objArr3[0] = Integer.valueOf(iArr6[i12]);
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                    if (objColorUtils2 == null) {
                        char trimmedLength = (char) TextUtils.getTrimmedLength("");
                        int keyRepeatDelay = 2885 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        int i13 = 42 - (AudioTrack.getMaxVolume() > f ? 1 : (AudioTrack.getMaxVolume() == f ? 0 : -1));
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 + 1);
                        iArr2 = iArr6;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, keyRepeatDelay, i13, -441159384, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Integer.TYPE});
                    } else {
                        iArr2 = iArr6;
                    }
                    iArr7[i12] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                    i12++;
                    iArr6 = iArr2;
                    f = 0.0f;
                    i5 = 1;
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            iArr6 = iArr7;
        }
        char c = 0;
        System.arraycopy(iArr6, 0, iArr5, 0, length2);
        iCustomTabsCallback.ColorUtilsCompanion = 0;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            cArr[c] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            int i14 = 0;
            for (int i15 = 16; i14 < i15; i15 = 16) {
                iCustomTabsCallback.FlutterError ^= iArr5[i14];
                Object[] objArr4 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1963206936);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), ExpandableListView.getPackedPositionChild(0L) + 3548, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 21, -1900563236, false, $$e(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
                i14++;
                int i16 = $10 + 85;
                $11 = i16 % 128;
                int i17 = i16 % 2;
            }
            int i18 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i18;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr5[16];
            iCustomTabsCallback.FlutterError ^= iArr5[17];
            int i19 = iCustomTabsCallback.FlutterError;
            int i20 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            Object[] objArr5 = {iCustomTabsCallback, iCustomTabsCallback};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(-1478229478);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", "", 0, 0), View.MeasureSpec.getMode(0) + 132, TextUtils.getCapsMode("", 0, 0) + 24, 1549246430, false, "n", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
            c = 0;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            int iNormalizeMetaState = 872 - KeyEvent.normalizeMetaState(0);
            int iArgb = Color.argb(0, 0, 0, 0) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[18]), bArr[15], (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), iNormalizeMetaState, iArgb, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((ViewConfiguration.getFadingEdgeLength() >> 16) + 22, new int[]{-807692602, -2138678171, -487588750, 1978436581, -1328545112, 385794787, -868107839, 463892435, 337332134, -1830542232, 254610450, -1436049670}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(15 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), new int[]{-101871628, -1053101484, 1320640142, -479498292, 1815074230, -1220943224, 1545057471, -20963181}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
            int capsMode = TextUtils.getCapsMode("", 0, 0) + 872;
            int i4 = 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            Object[] objArr5 = new Object[1];
            a(r3[15], (byte) (-$$a[1]), r3[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(maximumFlingVelocity, capsMode, i4, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = ColorUtilsCompanion + 65;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 872;
                int mirror = 'S' - AndroidCharacter.getMirror('0');
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[8], bArr2[24], bArr2[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, absoluteGravity, mirror, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i9 = ~((int) SystemClock.uptimeMillis());
            int i10 = (((-1180270236) + (((-337405475) | i9) * 184)) + (((~(i9 | 677544401)) | (-874309219)) * 184)) - 2109060768;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(16 - ExpandableListView.getPackedPositionType(0L), new int[]{839181084, -344533947, -391384834, -1589295271, -81461667, 1035544015, 1624398204, 1083727672}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_invalid_year_range).substring(11, 12).codePointAt(0) - 16, new int[]{89246284, -897087073, -971381338, 1486670465, -1137294458, -1042083652, 1992722874, 785862229}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-335462740};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), 1187 - ((byte) KeyEvent.getModifierMetaStateMask()), 33 - TextUtils.indexOf("", "", 0, 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -2109060768, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                    int iNormalizeMetaState2 = 872 - KeyEvent.normalizeMetaState(0);
                    int iCombineMeasuredStates = 35 - View.combineMeasuredStates(0, 0);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[8], bArr3[24], bArr3[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iNormalizeMetaState2, iCombineMeasuredStates, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 1091 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c2 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                    int i13 = 872 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int i14 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[8], bArr4[24], bArr4[15], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c2, i13, i14, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_selected).substring(3, 9).length() + 16, new int[]{-807692602, -2138678171, -487588750, 1978436581, -1328545112, 385794787, -868107839, 463892435, 337332134, -1830542232, 254610450, -1436049670}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, new int[]{-101871628, -1053101484, 1320640142, -479498292, 1815074230, -1220943224, 1545057471, -20963181}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                        int i15 = 873 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        int mode = 35 - View.MeasureSpec.getMode(0);
                        Object[] objArr16 = new Object[1];
                        a(r12[15], (byte) (-$$a[1]), r12[22], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, i15, mode, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int minimumFlingVelocity2 = 872 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int maximumDrawingCacheSize = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr5[18]), bArr5[15], (byte) (-bArr5[34]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, minimumFlingVelocity2, maximumDrawingCacheSize, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        int i16 = ((int[]) objArr[c])[0];
        int i17 = ((int[]) objArr[2])[0];
        if (i17 == i16) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i18 = ((int[]) objArr[0])[0];
            int i19 = ((int[]) objArr[2])[0];
            int i20 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i21 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().densityDpi;
            int i22 = ~((-636472208) | i21);
            int i23 = ~i21;
            int i24 = i18 + (-130682540) + ((i22 | (~(519118325 | i23))) * (-1808)) + (((~((-81856902) | i21)) | (~(i23 | 1073733631))) * 904) + (((~(i21 | (-519118326))) | 554615306 | (~(636472207 | i23))) * 904);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr18[0])[0] = i26 ^ (i26 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                int i27 = FlutterError + 25;
                ColorUtilsCompanion = i27 % 128;
                int i28 = i27 % 2;
                int i29 = 0;
                while (i29 < strArr3.length) {
                    arrayList.add(strArr3[i29]);
                    i29++;
                    int i30 = ColorUtilsCompanion + 31;
                    FlutterError = i30 % 128;
                    int i31 = i30 % 2;
                }
            }
            int[] iArr = new int[i17];
            int i32 = i17 - 1;
            iArr[i32] = 1;
            Toast.makeText((Context) null, iArr[((i17 * i32) % 2) - 1], 1).show();
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i33 = ((int[]) objArr[0])[0];
            int i34 = ((int[]) objArr[2])[0];
            int i35 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int i36 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigation;
            int i37 = ~i36;
            int i38 = i33 + (-2124507300) + (((~(339001727 | i37)) | 816588805) * (-328)) + ((i36 | 816588805) * 164) + (((~(i36 | (-339001728))) | 270794757 | (~(i37 | 884795775))) * 164);
            int i39 = (i38 << 13) ^ i38;
            int i40 = i39 ^ (i39 >>> 17);
            ((int[]) objArr19[0])[0] = i40 ^ (i40 << 5);
        }
        FlutterError();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onNewIntent(p0);
            FlutterError();
            int i3 = 55 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onNewIntent(p0);
            FlutterError();
        }
        int i4 = FlutterError + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        final InAppReviewManager inAppReviewManager = new InAppReviewManager(this);
        inAppReviewManager.IsEnabledMessageCompanion(new ResultCallback() { // from class: br.com.xpinc.mobile.commons.inappreview.InAppReviewActivity$launchReview$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // br.com.xpinc.mobile.commons.inappreview.ResultCallback
            public final void ColorUtils(boolean p0) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 97;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                Object obj = null;
                if (i3 % 2 != 0) {
                    throw null;
                }
                if (!p0) {
                    int i5 = i4 + 7;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        this.FlutterError.finish();
                        return;
                    } else {
                        this.FlutterError.finish();
                        obj.hashCode();
                        throw null;
                    }
                }
                InAppReviewManager inAppReviewManager2 = inAppReviewManager;
                final InAppReviewActivity inAppReviewActivity = this.FlutterError;
                InAppReviewManager.IsEnabledMessage(new Object[]{inAppReviewManager2, new ResultCallback() { // from class: br.com.xpinc.mobile.commons.inappreview.InAppReviewActivity$launchReview$1$onResult$1
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // br.com.xpinc.mobile.commons.inappreview.ResultCallback
                    public final void ColorUtils(boolean p02) {
                        int i6 = 2 % 2;
                        int i7 = IsEnabledMessage + 113;
                        ColorUtils = i7 % 128;
                        int i8 = i7 % 2;
                        inAppReviewActivity.finish();
                        int i9 = ColorUtils + 75;
                        IsEnabledMessage = i9 % 128;
                        int i10 = i9 % 2;
                    }

                    @Override // br.com.xpinc.mobile.commons.inappreview.ResultCallback
                    public final void ColorUtils(String p02, String p1) {
                        int i6 = 2 % 2;
                        Intrinsics.checkNotNullParameter(p02, "");
                        Intrinsics.checkNotNullParameter(p1, "");
                        IReporter reporter = inAppReviewActivity.getReporter();
                        StringBuilder sb = new StringBuilder();
                        sb.append(p02);
                        sb.append(" | ");
                        sb.append(p1);
                        reporter.FlutterError(new Exception(sb.toString()));
                        inAppReviewActivity.finish();
                        int i7 = IsEnabledMessage + 41;
                        ColorUtils = i7 % 128;
                        int i8 = i7 % 2;
                    }
                }}, SecretBytes.ColorUtils(), -732084215, 732084216, SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils());
                int i6 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 38 / 0;
                }
            }

            @Override // br.com.xpinc.mobile.commons.inappreview.ResultCallback
            public final void ColorUtils(String p0, String p1) {
                int i2 = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                IReporter reporter = this.FlutterError.getReporter();
                StringBuilder sb = new StringBuilder();
                sb.append(p0);
                sb.append(" | ");
                sb.append(p1);
                reporter.FlutterError(new Exception(sb.toString()));
                int i3 = IsEnabledMessageCompanion + 21;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = FlutterError + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i4 = 0;
        if (objColorUtils == null) {
            char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
            int iResolveSize = View.resolveSize(0, 0) + 872;
            int packedPositionType = 35 - ExpandableListView.getPackedPositionType(0L);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[18]), bArr[15], (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(jumpTapTimeout, iResolveSize, packedPositionType, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, new int[]{-807692602, -2138678171, -487588750, 1978436581, -1328545112, 385794787, -868107839, 463892435, 337332134, -1830542232, 254610450, -1436049670}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_title_text).substring(5, 7).codePointAt(0) - 17, new int[]{-101871628, -1053101484, 1320640142, -479498292, 1815074230, -1220943224, 1545057471, -20963181}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1);
            int absoluteGravity = 872 - Gravity.getAbsoluteGravity(0, 0);
            int keyRepeatDelay = 35 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
            Object[] objArr5 = new Object[1];
            a(r16[15], (byte) (-$$a[1]), r16[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, absoluteGravity, keyRepeatDelay, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char packedPositionType2 = (char) ExpandableListView.getPackedPositionType(0L);
                int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 873;
                int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0', 0, 0);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[8], bArr2[24], bArr2[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType2, bitsPerPixel, iLastIndexOf, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i7 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().keyboardHidden;
            int i8 = ~i7;
            int i9 = (-335888108) + ((i7 | 797792488) * 140) + (((~(797792488 | i8)) | 273842196) * (-280)) + (((~(i7 | (-273842197))) | (~(357798044 | i8)) | 713836640) * 140) + 1907812674;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(16 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), new int[]{839181084, -344533947, -391384834, -1589295271, -81461667, 1035544015, 1624398204, 1083727672}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.status_bar_notification_info_overflow).substring(0, 4).codePointAt(1) - 41, new int[]{89246284, -897087073, -971381338, 1486670465, -1137294458, -1042083652, 1992722874, 785862229}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-119063814};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollBarSize() >> 8), 1188 - Color.alpha(0), View.combineMeasuredStates(0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1907812674, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0));
                    int iArgb = 872 - Color.argb(0, 0, 0, 0);
                    int i12 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[8], bArr3[24], bArr3[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iArgb, i12, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), 1090 - (Process.myPid() >> 22), (ViewConfiguration.getPressedStateDuration() >> 16) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                    int iGreen = Color.green(0) + 872;
                    int i13 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 34;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[8], bArr4[24], bArr4[15], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c, iGreen, i13, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_screening_text).substring(9, 10).codePointAt(0) - 10, new int[]{-807692602, -2138678171, -487588750, 1978436581, -1328545112, 385794787, -868107839, 463892435, 337332134, -1830542232, 254610450, -1436049670}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_selected).substring(3, 9).codePointAt(1) - 100, new int[]{-101871628, -1053101484, 1320640142, -479498292, 1815074230, -1220943224, 1545057471, -20963181}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cLastIndexOf2 = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0));
                        int i14 = 872 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                        int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 35;
                        Object[] objArr17 = new Object[1];
                        a(r12[15], (byte) (-$$a[1]), r12[22], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf2, i14, touchSlop, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                        int iIndexOf = 872 - TextUtils.indexOf("", "", 0, 0);
                        int i15 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr5[18]), bArr5[15], (byte) (-bArr5[34]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(windowTouchSlop, iIndexOf, i15, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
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
        if (((int[]) objArr[2])[0] == ((int[]) objArr[3])[0]) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i19 = ~iIdentityHashCode;
            int i20 = i16 + (-772642228) + (((~((-639089970) | i19)) | (~((-516500564) | iIdentityHashCode))) * (-370)) + (((~(iIdentityHashCode | (-639089970))) | (~(i19 | (-516500564))) | (-1054850420)) * (-370)) + 547368536;
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr19[0])[0] = i22 ^ (i22 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            while (i4 < strArr3.length) {
                int i23 = FlutterError + 37;
                ColorUtilsCompanion = i23 % 128;
                if (i23 % 2 == 0) {
                    arrayList.add(strArr3[i4]);
                    i4 += 120;
                } else {
                    arrayList.add(strArr3[i4]);
                    i4++;
                }
            }
            throw null;
        }
        throw null;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ColorUtilsCompanion + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onStart();
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 69;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        int i4 = FlutterError + 17;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
