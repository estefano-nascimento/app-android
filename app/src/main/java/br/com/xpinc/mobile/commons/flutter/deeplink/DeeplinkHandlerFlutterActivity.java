package br.com.xpinc.mobile.commons.flutter.deeplink;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.rico.mobile.R;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import dagger.android.support.DaggerAppCompatActivity;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/deeplink/DeeplinkHandlerFlutterActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplinkHandler;", "flutterDeeplinkHandler", "Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplinkHandler;", "getFlutterDeeplinkHandler", "()Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplinkHandler;", "setFlutterDeeplinkHandler", "(Lbr/com/xpinc/mobile/commons/flutter/deeplink/FlutterDeeplinkHandler;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DeeplinkHandlerFlutterActivity extends DaggerAppCompatActivity {

    @Inject
    public FlutterDeeplinkHandler flutterDeeplinkHandler;
    private static final byte[] $$c = {51, 59, 75, -124};
    private static final int $$f = 58;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {121, 103, 41, 88, Ascii.SI, 1, -60, 66, -1, -3, Ascii.DC2, 0, 7, -1, -6, 17, -67, 54, Ascii.DC2, 3, -10, 5, Ascii.FF, 9, -12, 16, ByteSourceJsonBootstrapper.UTF8_BOM_3, Base64.padSymbol, Ascii.SI, 3, -1, -63, Ascii.GS, 47, 3, -1, -42, 44, 0, -1, Ascii.FF, 9, -46, 33, Ascii.SO, 3, -37, 36, 1, Ascii.SI, 6, -14, Ascii.SYN, -2, 6, 41, Ascii.FF, 2, 3, -12, 16, -42, 48, 3, 0, 6};
    private static final int $$e = 123;
    private static final byte[] $$a = {88, -38, Base64.padSymbol, 112, -43, 45, -42, Ascii.FF, -2, -11, 6, 0, Ascii.SYN, -25, -15, -1, 17, -7, 1, 33, -45, 1, -4, Ascii.SO, -14, 4, -7, 0, -45, 2, -4, -4, Ascii.FS, -32, 10, -4, -8, -39, -10, 0, -1, Ascii.SO, -14, 44, -46, -1, 2, -4, -43, 45, -42, Ascii.FF, -2, -11, 6, 0, Ascii.SYN, -25, -15, -1, 17, -7, 1, -45, 2, -4, -4, Ascii.FS, -32, 10, -4, -8, 47, -45, 1, -4, Ascii.SO, -14, 4, -7, 0};
    private static final int $$b = 223;
    private static int ColorUtils = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static char IsEnabledMessage = 49441;
    private static char IsEnabledMessageCompanion = 23659;
    private static char FlutterError = 61522;
    private static char ColorUtilsCompanion = 57938;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(short r6, byte r7, byte r8) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 1
            int r8 = r8 * 2
            int r8 = r8 + 107
            int r6 = r6 * 4
            int r6 = 4 - r6
            byte[] r0 = br.com.xpinc.mobile.commons.flutter.deeplink.DeeplinkHandlerFlutterActivity.$$c
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r6
            r4 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r3 = r0[r6]
        L26:
            int r6 = r6 + 1
            int r8 = r8 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.deeplink.DeeplinkHandlerFlutterActivity.$$g(short, byte, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r5, short r6, int r7, java.lang.Object[] r8) {
        /*
            int r0 = 25 - r5
            byte[] r1 = br.com.xpinc.mobile.commons.flutter.deeplink.DeeplinkHandlerFlutterActivity.$$a
            int r7 = r7 * 3
            int r7 = 73 - r7
            int r6 = r6 + 4
            byte[] r0 = new byte[r0]
            int r5 = 24 - r5
            r2 = 0
            if (r1 != 0) goto L14
            r3 = r5
            r4 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L24:
            r3 = r1[r6]
        L26:
            int r3 = -r3
            int r7 = r7 + r3
            int r7 = r7 + (-1)
            int r6 = r6 + 1
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.deeplink.DeeplinkHandlerFlutterActivity.a(int, short, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(int r7, int r8, short r9, java.lang.Object[] r10) {
        /*
            int r9 = r9 * 29
            int r9 = r9 + 70
            int r8 = r8 * 51
            int r8 = r8 + 4
            int r7 = r7 * 40
            int r7 = 52 - r7
            byte[] r0 = br.com.xpinc.mobile.commons.flutter.deeplink.DeeplinkHandlerFlutterActivity.$$d
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r9
            r4 = r2
            r9 = r8
            goto L2c
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r7) goto L27
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L27:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r6
        L2c:
            int r8 = r8 + r3
            int r9 = r9 + 1
            int r8 = r8 + (-3)
            r3 = r4
            r6 = r9
            r9 = r8
            r8 = r6
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.deeplink.DeeplinkHandlerFlutterActivity.c(int, int, short, java.lang.Object[]):void");
    }

    public final FlutterDeeplinkHandler getFlutterDeeplinkHandler() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 63;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        FlutterDeeplinkHandler flutterDeeplinkHandler = this.flutterDeeplinkHandler;
        if (flutterDeeplinkHandler != null) {
            return flutterDeeplinkHandler;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = ColorUtils + 51;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        int i3 = $11 + 29;
        $10 = i3 % 128;
        int i4 = i3 % 2;
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            cArr3[0] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
            cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
            int i5 = 58224;
            for (int i6 = 0; i6 < 16; i6++) {
                int i7 = $11 + 101;
                $10 = i7 % 128;
                int i8 = i7 % 2;
                char c = cArr3[1];
                char c2 = cArr3[0];
                try {
                    Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf((c2 + i5) ^ ((c2 << 4) + ((char) (((long) FlutterError) ^ 4302155562274205189L)))), Integer.valueOf(c2 >>> 5), Integer.valueOf(ColorUtilsCompanion)};
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), Color.red(0) + 907, 38 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 418503545, false, $$g(b, b2, b2), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr3[0]), Integer.valueOf((cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) IsEnabledMessage) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(IsEnabledMessageCompanion)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ('0' - AndroidCharacter.getMirror('0')), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 907, 37 - Color.blue(0), 418503545, false, $$g(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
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
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSizeAndState(0, 0, 0), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 46, 27 - View.resolveSizeAndState(0, 0, 0), -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
        }
        String str = new String(cArr2, 0, i);
        int i9 = $11 + 99;
        $10 = i9 % 128;
        if (i9 % 2 == 0) {
            objArr[0] = str;
        } else {
            int i10 = 38 / 0;
            objArr[0] = str;
        }
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) throws Throwable {
        Object[] objArr;
        char c;
        Object[] objArr2;
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char offsetAfter = (char) TextUtils.getOffsetAfter("", 0);
            int i4 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 871;
            int packedPositionGroup = 35 - ExpandableListView.getPackedPositionGroup(0L);
            byte b = $$a[11];
            byte b2 = b;
            Object[] objArr3 = new Object[1];
            a(b, b2, b2, objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(offsetAfter, i4, packedPositionGroup, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(22 - (ViewConfiguration.getScrollBarSize() >> 8), new char[]{8912, 58908, 52637, 13768, 62124, 7643, 39545, 34263, 14249, 28988, 38829, 61732, 58207, 42940, 58917, 11792, 38359, 41743, 61414, 57841, 49639, 50843}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 3, new char[]{15587, 19527, 44998, 20520, 49434, 13953, 36826, 2756, 63404, 49216, 40856, 43533, 60432, 40776, 30554, 63885}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c2 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            int i5 = 873 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
            int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 35;
            Object[] objArr6 = new Object[1];
            a((byte) (-$$a[14]), (byte) ($$b & 56), r19[29], objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, i5, keyRepeatDelay, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i6 = WakelockPlusApiCompanion + 89;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                int i8 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 872;
                int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(0L) + 35;
                byte b3 = (byte) ($$b & 45);
                byte[] bArr = $$a;
                Object[] objArr7 = new Object[1];
                a(b3, bArr[19], bArr[18], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, i8, packedPositionGroup2, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i9 = ((int[]) objArr8[2])[0];
            int i10 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i11 = ((((-300655956) + (((~((-217004929) | iIdentityHashCode)) | (-1073725317)) * AppToAppConstants.ERROR_INVALID_CARD)) + ((~((~iIdentityHashCode) | (-135139713))) * AppToAppConstants.ERROR_INVALID_CARD)) + (((~(iIdentityHashCode | (-938585605))) | (-217004929)) * 502)) - 360031181;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
            c = 3;
        } else {
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(9) - 83, new char[]{40019, 30602, 42339, 61301, 22523, 31501, 8912, 58908, 916, 7449, 62770, 58502, 5581, 55979, 52352, 29249}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(Color.alpha(0) + 16, new char[]{41860, 19044, 22133, 37211, 50891, 20153, 25945, 11147, 41284, 12796, 63839, 60894, 56818, 49707, 55839, 42470}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr11 = {-1843060166};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetBefore("", 0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1187, ExpandableListView.getPackedPositionType(0L) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -360031181, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cIndexOf = (char) TextUtils.indexOf("", "");
                    int touchSlop = 872 - (ViewConfiguration.getTouchSlop() >> 8);
                    int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0', 0, 0);
                    byte b4 = (byte) ($$b & 45);
                    byte[] bArr2 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(b4, bArr2[19], bArr2[18], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, touchSlop, iLastIndexOf, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TextUtils.lastIndexOf("", '0') + 1), TextUtils.lastIndexOf("", '0', 0) + 1091, 51 - ((byte) KeyEvent.getModifierMetaStateMask())), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cMyTid = (char) (Process.myTid() >> 22);
                    int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 872;
                    int i14 = 36 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                    byte b5 = (byte) ($$b & 45);
                    byte[] bArr3 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(b5, bArr3[19], bArr3[18], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, edgeSlop, i14, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr15 = new Object[1];
                    b((CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 22, new char[]{8912, 58908, 52637, 13768, 62124, 7643, 39545, 34263, 14249, 28988, 38829, 61732, 58207, 42940, 58917, 11792, 38359, 41743, 61414, 57841, 49639, 50843}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, new char[]{15587, 19527, 44998, 20520, 49434, 13953, 36826, 2756, 63404, 49216, 40856, 43533, 60432, 40776, 30554, 63885}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cMyTid2 = (char) (Process.myTid() >> 22);
                        int i15 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 871;
                        int i16 = 36 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        Object[] objArr17 = new Object[1];
                        a((byte) (-$$a[14]), (byte) ($$b & 56), r14[29], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cMyTid2, i15, i16, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                        int i17 = 872 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int iAxisFromString = MotionEvent.axisFromString("") + 36;
                        byte b6 = $$a[11];
                        byte b7 = b6;
                        Object[] objArr18 = new Object[1];
                        a(b6, b7, b7, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, i17, iAxisFromString, 573025130, false, (String) objArr18[0], null);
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
        int i18 = ((int[]) objArr[c])[0];
        int i19 = ((int[]) objArr[2])[0];
        if (i19 == i18) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i20 = ((int[]) objArr[0])[0];
            int i21 = ((int[]) objArr[2])[0];
            int i22 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_alt_shortcut_label).substring(0, 4).codePointAt(0) + 1182389792;
            int i23 = ~iCodePointAt;
            int i24 = i20 + 400344076 + (((~((-379130776) | i23)) | (-776459758) | (~(379130775 | iCodePointAt))) * (-564)) + ((~(iCodePointAt | (-675726441))) * 1128) + (((~((-776459758) | i23)) | (-1054857216)) * 564);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr19[0])[0] = i26 ^ (i26 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                int i27 = ColorUtils + 9;
                WakelockPlusApiCompanion = i27 % 128;
                int i28 = i27 % 2;
                int i29 = 0;
                while (i29 < strArr3.length) {
                    arrayList.add(strArr3[i29]);
                    i29++;
                    int i30 = ColorUtils + 115;
                    WakelockPlusApiCompanion = i30 % 128;
                    int i31 = i30 % 2;
                }
            }
            Toast.makeText((Context) null, i19 / (((i19 - 1) * i19) % 2), 0).show();
            Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i32 = ((int[]) objArr[0])[0];
            int i33 = ((int[]) objArr[2])[0];
            int i34 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i35 = (~((-987240950) | iIdentityHashCode2)) | 168298885;
            int i36 = i32 + (-786662972) + (i35 * 992) + ((i35 | (~((~iIdentityHashCode2) | 987291647))) * (-496)) + ((iIdentityHashCode2 | 168349583) * 496);
            int i37 = (i36 << 13) ^ i36;
            int i38 = i37 ^ (i37 >>> 17);
            ((int[]) objArr20[0])[0] = i38 ^ (i38 << 5);
        }
        Object objColorUtils9 = ICustomTabsService.ColorUtils(-679443867);
        if (objColorUtils9 == null) {
            char scrollBarFadeDuration = (char) (54901 - (ViewConfiguration.getScrollBarFadeDuration() >> 16));
            int edgeSlop2 = (ViewConfiguration.getEdgeSlop() >> 16) + 603;
            int iIndexOf = 35 - TextUtils.indexOf((CharSequence) "", '0');
            byte b8 = (byte) ($$b & 41);
            byte[] bArr4 = $$a;
            Object[] objArr21 = new Object[1];
            a(b8, bArr4[43], bArr4[11], objArr21);
            objColorUtils9 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, edgeSlop2, iIndexOf, 741547937, false, (String) objArr21[0], null);
        }
        long j2 = ((Field) objColorUtils9).getLong(null);
        Object[] objArr22 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, new char[]{8912, 58908, 52637, 13768, 62124, 7643, 39545, 34263, 14249, 28988, 38829, 61732, 58207, 42940, 58917, 11792, 38359, 41743, 61414, 57841, 49639, 50843}, objArr22);
        Class<?> cls4 = Class.forName((String) objArr22[0]);
        Object[] objArr23 = new Object[1];
        b((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 15, new char[]{15587, 19527, 44998, 20520, 49434, 13953, 36826, 2756, 63404, 49216, 40856, 43533, 60432, 40776, 30554, 63885}, objArr23);
        long jLongValue3 = ((Long) cls4.getDeclaredMethod((String) objArr23[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils10 = ICustomTabsService.ColorUtils(321074083);
        if (objColorUtils10 == null) {
            char maximumFlingVelocity = (char) (54901 - (ViewConfiguration.getMaximumFlingVelocity() >> 16));
            int i39 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 602;
            int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 36;
            Object[] objArr24 = new Object[1];
            a((byte) (-$$a[14]), (byte) ($$b & 56), r2[29], objArr24);
            objColorUtils10 = ICustomTabsService.IsEnabledMessageCompanion(maximumFlingVelocity, i39, fadingEdgeLength, -393171353, false, (String) objArr24[0], null);
        }
        if (j2 == ((jLongValue3 - ((((Field) objColorUtils10).getLong(null) << 53) >>> 53)) >> 11)) {
            int i40 = ColorUtils + 99;
            WakelockPlusApiCompanion = i40 % 128;
            int i41 = i40 % 2;
            Object objColorUtils11 = ICustomTabsService.ColorUtils(1597055959);
            if (objColorUtils11 == null) {
                char threadPriority = (char) (((Process.getThreadPriority(0) + 20) >> 6) + 54901);
                int trimmedLength = TextUtils.getTrimmedLength("") + 603;
                int i42 = 37 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                byte[] bArr5 = $$a;
                Object[] objArr25 = new Object[1];
                a(bArr5[10], (byte) 59, bArr5[29], objArr25);
                objColorUtils11 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, trimmedLength, i42, -1534935533, false, (String) objArr25[0], null);
            }
            Object[] objArr26 = (Object[]) ((Field) objColorUtils11).get(null);
            int i43 = ((int[]) objArr26[0])[0];
            int i44 = ((int[]) objArr26[2])[0];
            String[] strArr5 = (String[]) objArr26[3];
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i45 = ~iIdentityHashCode3;
            int i46 = (((220216993 + (((~((-606871494) | i45)) | 606339652) * 98)) + ((((~(i45 | (-408640924))) | (-606871494)) | (~(408640923 | iIdentityHashCode3))) * (-49))) + (((~(iIdentityHashCode3 | (-606871494))) | (-1014980576)) * 49)) - 97230961;
            int i47 = (i46 << 13) ^ i46;
            int i48 = i47 ^ (i47 >>> 17);
            ((int[]) objArr2[1])[0] = i48 ^ (i48 << 5);
            objArr2 = new Object[]{new int[]{i43}, new int[1], new int[]{i44}, strArr5};
        } else {
            Context baseContext = getBaseContext();
            if (baseContext == null) {
                int i49 = WakelockPlusApiCompanion + 59;
                ColorUtils = i49 % 128;
                int i50 = i49 % 2;
                Object[] objArr27 = new Object[1];
                b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_dialog_icon_description).substring(4, 5).length() + 25, new char[]{8912, 58908, 52637, 13768, 62124, 7643, 39545, 34263, 44998, 20520, 55758, 28718, 16552, 41144, 50891, 20153, 59951, 5160, 25945, 11147, 1997, 11873, 45743, 1399, 15599, 15964}, objArr27);
                Class<?> cls5 = Class.forName((String) objArr27[0]);
                Object[] objArr28 = new Object[1];
                b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 17, new char[]{55682, 45397, 42804, 27919, 22133, 37211, 20675, 7891, 60941, 39222, 43989, 6657, 8237, 21202, 50891, 20153, 31972, 18927}, objArr28);
                baseContext = (Context) cls5.getMethod((String) objArr28[0], new Class[0]).invoke(null, null);
            }
            if (baseContext != null) {
                baseContext = ((baseContext instanceof ContextWrapper) && ((ContextWrapper) baseContext).getBaseContext() == null) ? null : baseContext.getApplicationContext();
            }
            Object[] objArr29 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_invalid_not_allowed).substring(0, 3).codePointAt(1) - 81, new char[]{40019, 30602, 42339, 61301, 22523, 31501, 8912, 58908, 916, 7449, 62770, 58502, 5581, 55979, 52352, 29249}, objArr29);
            Class<?> cls6 = Class.forName((String) objArr29[0]);
            Object[] objArr30 = new Object[1];
            b(16 - TextUtils.indexOf("", ""), new char[]{41860, 19044, 22133, 37211, 50891, 20153, 25945, 11147, 41284, 12796, 63839, 60894, 56818, 49707, 55839, 42470}, objArr30);
            int iIntValue2 = ((Integer) cls6.getMethod((String) objArr30[0], Object.class).invoke(null, this)).intValue();
            Object[] objArr31 = new Object[1];
            b(64 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), new char[]{55310, 45711, 19290, 61861, 58662, 63651, 61965, 52055, 6827, 28913, 29789, 49192, 8585, 34565, 18569, 63302, 15811, 58501, 50928, 47127, 63464, 51082, 62958, 2560, 15599, 15964, 27612, 28726, 7951, 56859, 9162, 53135, 32157, 48524, 48727, 8303, 53355, 11438, 4207, 55589, 30759, 21212, 57638, 13539, 63636, 17073, 44858, 62902, 51205, 62324, 55740, 39777, 29641, 13790, 51205, 62324, 5134, 18876, 15811, 58501, 29265, 43634, 30554, 19934}, objArr31);
            String str = (String) objArr31[0];
            Object[] objArr32 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) + 18, new char[]{21271, 22828, 29499, 44281, 49054, 37492, 8446, 20398, 64025, 17443, 34461, 54754, 38664, 23385, 46960, 34559, 25723, 46221, 10907, 26946, 34461, 54754, 17855, 61044, 42526, 32427, 62958, 2560, 13086, 33279, 50861, 51380, 24252, 13332, 65110, 3028, 60550, 24940, 32144, 51356, 19290, 61861, 55239, 22015, 44494, 1075, 45145, 20308, 21191, 43292, 62500, 1487, 44494, 1075, 12277, 36364, 62794, 31694, 44402, 15694, 13723, 12868, 9890, 47629}, objArr32);
            String str2 = (String) objArr32[0];
            Object[] objArr33 = new Object[1];
            b(63 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), new char[]{17338, 61753, 55239, 22015, 29278, 45494, 38230, 25588, 18569, 63302, 41673, 47127, 46902, 48222, 36375, 41494, 55839, 42470, 8585, 34565, 41030, 8934, 8991, 14629, 48727, 8303, 8299, 43808, 32219, 37243, 14243, 43758, 6028, 15562, 10977, 57495, 44402, 15694, 32157, 48524, 11427, 25071, 63464, 51082, 22201, 6867, 51898, 37245, 45642, 36927, 24709, 17557, 43263, 60265, 11717, 37858, 58077, 59202, 17220, 15205, 20904, 34334, 37742, 1070}, objArr33);
            String[] strArr6 = {str, str2, (String) objArr33[0]};
            int i51 = WakelockPlusApiCompanion + 37;
            ColorUtils = i51 % 128;
            if (i51 % 2 != 0) {
                int i52 = 4 % 3;
            }
            try {
                Object[] objArr34 = {baseContext, strArr6, Integer.valueOf(iIntValue2), 17, -97230961};
                byte[] bArr6 = $$d;
                byte b9 = bArr6[11];
                Object[] objArr35 = new Object[1];
                c(b9, b9, bArr6[5], objArr35);
                Class<?> cls7 = Class.forName((String) objArr35[0]);
                byte b10 = bArr6[5];
                Object[] objArr36 = new Object[1];
                c(b10, b10, bArr6[11], objArr36);
                objArr2 = (Object[]) cls7.getMethod((String) objArr36[0], Context.class, String[].class, Integer.TYPE, Integer.TYPE, Integer.TYPE).invoke(null, objArr34);
                int i53 = ((int[]) objArr2[2])[0];
                int i54 = ((int[]) objArr2[0])[0];
                if (baseContext != null) {
                    Object objColorUtils12 = ICustomTabsService.ColorUtils(1597055959);
                    if (objColorUtils12 == null) {
                        char cCombineMeasuredStates = (char) (View.combineMeasuredStates(0, 0) + 54901);
                        int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 603;
                        int i55 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 35;
                        byte[] bArr7 = $$a;
                        Object[] objArr37 = new Object[1];
                        a(bArr7[10], (byte) 59, bArr7[29], objArr37);
                        objColorUtils12 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, maximumDrawingCacheSize, i55, -1534935533, false, (String) objArr37[0], null);
                    }
                    ((Field) objColorUtils12).set(null, objArr2);
                    try {
                        Object[] objArr38 = new Object[1];
                        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.not_set).substring(0, 1).length() + 21, new char[]{8912, 58908, 52637, 13768, 62124, 7643, 39545, 34263, 14249, 28988, 38829, 61732, 58207, 42940, 58917, 11792, 38359, 41743, 61414, 57841, 49639, 50843}, objArr38);
                        Class<?> cls8 = Class.forName((String) objArr38[0]);
                        Object[] objArr39 = new Object[1];
                        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_biometric_or_screen_lock_label).substring(0, 2).codePointAt(0) - 70, new char[]{15587, 19527, 44998, 20520, 49434, 13953, 36826, 2756, 63404, 49216, 40856, 43533, 60432, 40776, 30554, 63885}, objArr39);
                        long jLongValue4 = ((Long) cls8.getDeclaredMethod((String) objArr39[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf3 = Long.valueOf(jLongValue4);
                        Object objColorUtils13 = ICustomTabsService.ColorUtils(321074083);
                        if (objColorUtils13 == null) {
                            char c3 = (char) (54901 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)));
                            int iArgb = 603 - Color.argb(0, 0, 0, 0);
                            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 37;
                            Object[] objArr40 = new Object[1];
                            a((byte) (-$$a[14]), (byte) ($$b & 56), r10[29], objArr40);
                            objColorUtils13 = ICustomTabsService.IsEnabledMessageCompanion(c3, iArgb, packedPositionChild, -393171353, false, (String) objArr40[0], null);
                        }
                        ((Field) objColorUtils13).set(null, lValueOf3);
                        Long lValueOf4 = Long.valueOf(jLongValue4 >> 11);
                        Object objColorUtils14 = ICustomTabsService.ColorUtils(-679443867);
                        if (objColorUtils14 == null) {
                            char fadingEdgeLength2 = (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 54901);
                            int i56 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 602;
                            int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 36;
                            byte b11 = (byte) ($$b & 41);
                            byte[] bArr8 = $$a;
                            Object[] objArr41 = new Object[1];
                            a(b11, bArr8[43], bArr8[11], objArr41);
                            objColorUtils14 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength2, i56, jumpTapTimeout, 741547937, false, (String) objArr41[0], null);
                        }
                        ((Field) objColorUtils14).set(null, lValueOf4);
                    } catch (Exception unused2) {
                        throw new RuntimeException();
                    }
                }
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        int i57 = ((int[]) objArr2[2])[0];
        int i58 = ((int[]) objArr2[0])[0];
        if (i58 != i57) {
            ArrayList arrayList2 = new ArrayList();
            String[] strArr7 = (String[]) objArr2[3];
            if (strArr7 != null) {
                for (String str3 : strArr7) {
                    int i59 = ColorUtils + 17;
                    WakelockPlusApiCompanion = i59 % 128;
                    int i60 = i59 % 2;
                    arrayList2.add(str3);
                }
            }
            throw new RuntimeException(String.valueOf(i58));
        }
        int i61 = ((int[]) objArr2[1])[0];
        int i62 = ((int[]) objArr2[0])[0];
        int i63 = ((int[]) objArr2[2])[0];
        String[] strArr8 = (String[]) objArr2[3];
        int[] iArr = {i63};
        int i64 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().densityDpi;
        int i65 = ~i64;
        int i66 = i61 + 247052172 + ((i64 | 861865549) * 140) + (((~(861865549 | i65)) | 136343826) * (-280)) + (((~(i64 | (-136343827))) | (~(153646867 | i65)) | 844562508) * 140);
        int i67 = (i66 << 13) ^ i66;
        int i68 = i67 ^ (i67 >>> 17);
        ((int[]) objArr[1])[0] = i68 ^ (i68 << 5);
        Object[] objArr42 = {new int[]{i62}, new int[1], iArr, strArr8};
        int i69 = WakelockPlusApiCompanion + 51;
        ColorUtils = i69 % 128;
        int i70 = i69 % 2;
        super.onCreate(savedInstanceState);
        getFlutterDeeplinkHandler().navigate(this);
        finish();
        int i71 = ColorUtils + 119;
        WakelockPlusApiCompanion = i71 % 128;
        if (i71 % 2 == 0) {
            throw null;
        }
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cMyTid = (char) (Process.myTid() >> 22);
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 873;
            int i4 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34;
            byte b = $$a[11];
            byte b2 = b;
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, iIndexOf, i4, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, new char[]{8912, 58908, 52637, 13768, 62124, 7643, 39545, 34263, 14249, 28988, 38829, 61732, 58207, 42940, 58917, 11792, 38359, 41743, 61414, 57841, 49639, 50843}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 14, new char[]{15587, 19527, 44998, 20520, 49434, 13953, 36826, 2756, 63404, 49216, 40856, 43533, 60432, 40776, 30554, 63885}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
            int edgeSlop = 872 - (ViewConfiguration.getEdgeSlop() >> 16);
            int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35;
            Object[] objArr5 = new Object[1];
            a((byte) (-$$a[14]), (byte) ($$b & 56), r18[29], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(mirror, edgeSlop, minimumFlingVelocity, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = ColorUtils + 81;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                int i7 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
                int mode = 35 - View.MeasureSpec.getMode(0);
                byte b3 = (byte) ($$b & 45);
                byte[] bArr = $$a;
                Object[] objArr6 = new Object[1];
                a(b3, bArr[19], bArr[18], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, i7, mode, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i8 = ((int[]) objArr7[2])[0];
            int i9 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i10 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenLayout;
            int i11 = ~i10;
            int i12 = (~((-442312444) | i11)) | 167838345;
            int i13 = ~(i10 | 987752187);
            int i14 = ((((i12 | i13) * (-252)) + 501180512) + ((i13 | (~(i11 | (-274474099)))) * 252)) - 184624715;
            int i15 = (i14 << 13) ^ i14;
            int i16 = i15 ^ (i15 >>> 17);
            ((int[]) objArr[0])[0] = i16 ^ (i16 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_quiz_after_sngl_true).substring(0, 11).codePointAt(1) - 33, new char[]{40019, 30602, 42339, 61301, 22523, 31501, 8912, 58908, 916, 7449, 62770, 58502, 5581, 55979, 52352, 29249}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((ViewConfiguration.getEdgeSlop() >> 16) + 16, new char[]{41860, 19044, 22133, 37211, 50891, 20153, 25945, 11147, 41284, 12796, 63839, 60894, 56818, 49707, 55839, 42470}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1990658029};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1188, 33 - TextUtils.indexOf("", "", 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -184624715, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cIndexOf = (char) TextUtils.indexOf("", "", 0);
                    int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 872;
                    int i17 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 34;
                    byte b4 = (byte) ($$b & 45);
                    byte[] bArr2 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(b4, bArr2[19], bArr2[18], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iNormalizeMetaState, i17, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 1089 - TextUtils.lastIndexOf("", '0', 0), TextUtils.lastIndexOf("", '0', 0) + 53), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    int iResolveSizeAndState = 872 - View.resolveSizeAndState(0, 0, 0);
                    int maximumFlingVelocity = 35 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    byte b5 = (byte) ($$b & 45);
                    byte[] bArr3 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(b5, bArr3[19], bArr3[18], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), iResolveSizeAndState, maximumFlingVelocity, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_action_bar_up_description).substring(0, 3).codePointAt(1) - 75, new char[]{8912, 58908, 52637, 13768, 62124, 7643, 39545, 34263, 14249, 28988, 38829, 61732, 58207, 42940, 58917, 11792, 38359, 41743, 61414, 57841, 49639, 50843}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.search_menu_title).substring(1, 2).length() + 14, new char[]{15587, 19527, 44998, 20520, 49434, 13953, 36826, 2756, 63404, 49216, 40856, 43533, 60432, 40776, 30554, 63885}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        int iIndexOf2 = TextUtils.indexOf("", "", 0) + 872;
                        int capsMode = 35 - TextUtils.getCapsMode("", 0, 0);
                        Object[] objArr17 = new Object[1];
                        a((byte) (-$$a[14]), (byte) ($$b & 56), r6[29], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, iIndexOf2, capsMode, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 872;
                        int i18 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
                        byte b6 = $$a[11];
                        byte b7 = b6;
                        Object[] objArr18 = new Object[1];
                        a(b6, b7, b7, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), packedPositionType, i18, 573025130, false, (String) objArr18[0], null);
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
        int i19 = ((int[]) objArr[3])[0];
        int i20 = ((int[]) objArr[2])[0];
        if (i20 == i19) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i21 = ((int[]) objArr[0])[0];
            int i22 = ((int[]) objArr[2])[0];
            int i23 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i24 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenHeightDp;
            int i25 = ~i24;
            int i26 = i21 + 1825840982 + (((~((-801620300) | i25)) | (-353970234)) * (-865)) + ((~(i24 | 801620299)) * 865) + (((~((-353970234) | i25)) | (~(i25 | 801620299))) * 865);
            int i27 = (i26 << 13) ^ i26;
            int i28 = i27 ^ (i27 >>> 17);
            ((int[]) objArr19[0])[0] = i28 ^ (i28 << 5);
            int i29 = ColorUtils + 17;
            WakelockPlusApiCompanion = i29 % 128;
            int i30 = i29 % 2;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i31 = 0;
            while (i31 < strArr3.length) {
                int i32 = WakelockPlusApiCompanion + 5;
                ColorUtils = i32 % 128;
                int i33 = i32 % 2;
                arrayList.add(strArr3[i31]);
                i31++;
                int i34 = ColorUtils + 15;
                WakelockPlusApiCompanion = i34 % 128;
                int i35 = i34 % 2;
            }
        }
        Toast.makeText((Context) null, i20 / (((i20 - 1) * i20) % 2), 0).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i36 = ((int[]) objArr[0])[0];
        int i37 = ((int[]) objArr[2])[0];
        int i38 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i39 = ~iIdentityHashCode;
        int i40 = i36 + 1130304758 + (((~(120231491 | i39)) | 949240064) * PaymentManager.ERROR_NOT_READY_PAYMENT) + (((~(i39 | 1035359041)) | (~((-1035359042) | iIdentityHashCode)) | 34112514) * 54) + ((iIdentityHashCode | 34112514) * 54);
        int i41 = (i40 << 13) ^ i40;
        int i42 = i41 ^ (i41 >>> 17);
        ((int[]) objArr20[0])[0] = i42 ^ (i42 << 5);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = WakelockPlusApiCompanion + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onResume();
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtils + 59;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
    }

    public final void setFlutterDeeplinkHandler(FlutterDeeplinkHandler flutterDeeplinkHandler) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterDeeplinkHandler, "");
        this.flutterDeeplinkHandler = flutterDeeplinkHandler;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
