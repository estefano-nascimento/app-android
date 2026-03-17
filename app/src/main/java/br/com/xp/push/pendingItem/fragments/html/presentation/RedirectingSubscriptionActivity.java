package br.com.xp.push.pendingItem.fragments.html.presentation;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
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
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import dagger.android.support.DaggerAppCompatActivity;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/html/presentation/RedirectingSubscriptionActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "navDirecionNavigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavDirecionNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavDirecionNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RedirectingSubscriptionActivity extends DaggerAppCompatActivity {

    @Inject
    public Navigator navDirecionNavigator;
    private static final byte[] $$c = {56, -5, -109, 120};
    private static final int $$d = 100;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {121, 103, 41, 88, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 226;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static long ColorUtils = 4626249980785337113L;
    private static int IsEnabledMessage = -724475260;
    private static char IsEnabledMessageCompanion = 8985;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, short r7, int r8) {
        /*
            byte[] r0 = br.com.xp.push.pendingItem.fragments.html.presentation.RedirectingSubscriptionActivity.$$c
            int r7 = r7 * 2
            int r1 = r7 + 1
            int r6 = r6 + 65
            int r8 = r8 * 2
            int r8 = 3 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2b
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            int r8 = r8 + 1
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r8]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r5
        L2b:
            int r6 = -r6
            int r6 = r6 + r8
            r8 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.html.presentation.RedirectingSubscriptionActivity.$$e(int, short, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xp.push.pendingItem.fragments.html.presentation.RedirectingSubscriptionActivity.$$a
            int r7 = r7 + 4
            int r6 = r6 * 3
            int r6 = 73 - r6
            int r8 = r8 + 10
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r8
            r5 = r2
            goto L26
        L12:
            r3 = r2
        L13:
            byte r4 = (byte) r6
            int r5 = r3 + 1
            r1[r3] = r4
            int r7 = r7 + 1
            if (r5 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            r3 = r0[r7]
        L26:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r5
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.pendingItem.fragments.html.presentation.RedirectingSubscriptionActivity.a(int, int, short, java.lang.Object[]):void");
    }

    public final Navigator getNavDirecionNavigator() {
        int i = 2 % 2;
        Navigator navigator = this.navDirecionNavigator;
        Object obj = null;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = FlutterError;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 67;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return navigator;
        }
        obj.hashCode();
        throw null;
    }

    private static void b(char c, char[] cArr, int i, char[] cArr2, char[] cArr3, Object[] objArr) throws Throwable {
        int i2;
        int i3 = 2;
        int i4 = 2 % 2;
        ICustomTabsCallbackDefault iCustomTabsCallbackDefault = new ICustomTabsCallbackDefault();
        int length = cArr2.length;
        char[] cArr4 = new char[length];
        int length2 = cArr.length;
        char[] cArr5 = new char[length2];
        int i5 = 0;
        System.arraycopy(cArr2, 0, cArr4, 0, length);
        System.arraycopy(cArr, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c);
        cArr5[2] = (char) (cArr5[2] + ((char) i));
        int length3 = cArr3.length;
        char[] cArr6 = new char[length3];
        iCustomTabsCallbackDefault.FlutterError = 0;
        int i6 = $11 + 61;
        $10 = i6 % 128;
        int i7 = i6 % 2;
        while (iCustomTabsCallbackDefault.FlutterError < length3) {
            int i8 = $11 + 45;
            $10 = i8 % 128;
            int i9 = i8 % i3;
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i5] = iCustomTabsCallbackDefault;
                Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                if (objColorUtils == null) {
                    char c2 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(i5) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(i5) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                    int i10 = (ExpandableListView.getPackedPositionForGroup(i5) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i5) == 0L ? 0 : -1)) + 807;
                    int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0', i5);
                    byte b = (byte) i3;
                    byte b2 = (byte) (b - 2);
                    String str$$e = $$e(b, b2, b2);
                    Class[] clsArr = new Class[1];
                    clsArr[i5] = Object.class;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, i10, iIndexOf, -1047576528, false, str$$e, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                Object[] objArr3 = new Object[1];
                objArr3[i5] = iCustomTabsCallbackDefault;
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                if (objColorUtils2 == null) {
                    char cAxisFromString = (char) (46052 - MotionEvent.axisFromString(""));
                    int windowTouchSlop = 3120 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    int iResolveSize = View.resolveSize(i5, i5) + 63;
                    byte b3 = (byte) i5;
                    byte b4 = b3;
                    String str$$e2 = $$e(b3, b4, b4);
                    Class[] clsArr2 = new Class[1];
                    clsArr2[i5] = Object.class;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, windowTouchSlop, iResolveSize, -1368802314, false, str$$e2, clsArr2);
                }
                int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                int i11 = cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[2] = Integer.valueOf(cArr5[iIntValue]);
                objArr4[1] = Integer.valueOf(i11);
                objArr4[i5] = iCustomTabsCallbackDefault;
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 3;
                    byte b6 = (byte) (b5 - 3);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 27399), 1248 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 6 - (KeyEvent.getMaxKeyCode() >> 16), 2069268111, false, $$e(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                if (objColorUtils4 == null) {
                    char cBlue = (char) (Color.blue(0) + 64823);
                    int iIndexOf2 = 1221 - TextUtils.indexOf("", "", 0);
                    int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 26;
                    byte b7 = (byte) 1;
                    byte b8 = (byte) (b7 - 1);
                    String str$$e3 = $$e(b7, b8, b8);
                    i2 = 2;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(cBlue, iIndexOf2, absoluteGravity, -1308901185, false, str$$e3, new Class[]{Integer.TYPE, Integer.TYPE});
                } else {
                    i2 = 2;
                }
                cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr4[iIntValue2] ^ cArr3[iCustomTabsCallbackDefault.FlutterError])) ^ (ColorUtils ^ 4626249980785337113L)) ^ ((long) ((int) (((long) IsEnabledMessage) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) IsEnabledMessageCompanion) ^ 4626249980785337113L))));
                iCustomTabsCallbackDefault.FlutterError++;
                i3 = i2;
                i5 = 0;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr6);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "", 0);
            int iMyTid = (Process.myTid() >> 22) + 872;
            int i4 = 36 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], bArr[8], bArr[23], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iMyTid, i4, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), new char[]{0, 0, 0, 0}, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1, new char[]{55711, 26286, 40634, 62732}, new char[]{10859, 56942, 64118, 42132, 46001, 12440, 12739, 17459, 50667, 33864, 27116, 27862, 35611, 45669, 60265, 4682, 16131, 11433, 2922, 2296, 16079, 5036}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_invalid_not_allowed).substring(0, 3).codePointAt(0) + 36353), new char[]{0, 0, 0, 0}, KeyEvent.getDeadChar(0, 0) - 192928721, new char[]{12209, 32804, 17908, 8590}, new char[]{37529, 2112, 35810, 41315, 8906, 5483, 63696, 30864, 54374, 41489, 54206, 12207, 52176, 49599, 24276}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
            int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0);
            int iLastIndexOf2 = TextUtils.lastIndexOf("", '0') + 36;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[18], bArr2[12], bArr2[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c, iLastIndexOf, iLastIndexOf2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = ColorUtilsCompanion + 29;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                int i7 = 873 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                int i8 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 34;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[11], (byte) ($$b & 56), bArr3[18], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, i7, i8, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i9 = ((int[]) objArr7[2])[0];
            int i10 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i11 = 644964268 + (((-537004449) | (~iIdentityHashCode)) * (-490)) + (((~(iIdentityHashCode | (-538872737))) | 1868288) * 490) + 1331742631;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fallback_menu_item_share_link).substring(7, 8).length() + 14429), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18, new char[]{44869, 14422, 24215, 51000}, new char[]{2525, 16181, 49344, 26127, 27376, 60396, 17460, 8972, 61135, 46808, 61765, 58341, 39909, 62876, 59853, 61224}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 61581), new char[]{0, 0, 0, 0}, Process.getGidForName("") + 1, new char[]{47564, 51680, 45071, 11504}, new char[]{35715, 19585, 55390, 65388, 64711, 61097, 60220, 63951, 46937, 38877, 31478, 59634, 13753, 19477, 31253, 23175}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1305899405};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTouchSlop() >> 8), 1188 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 32, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1419214855, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c2 = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int iNormalizeMetaState = 872 - KeyEvent.normalizeMetaState(0);
                    int iResolveSize = View.resolveSize(0, 0) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[11], (byte) ($$b & 56), bArr4[18], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c2, iNormalizeMetaState, iResolveSize, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ImageFormat.getBitsPerPixel(0) + 1), 1090 - (Process.myPid() >> 22), AndroidCharacter.getMirror('0') + 4), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                    int i14 = 873 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                    int i15 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[11], (byte) ($$b & 56), bArr5[18], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, i14, i15, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(1) + PaymentManager.ERROR_INTERNAL_ADDRESS_UPDATED), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.screen_lock_prompt_message).substring(22, 24).length() - 2, new char[]{55711, 26286, 40634, 62732}, new char[]{10859, 56942, 64118, 42132, 46001, 12440, 12739, 17459, 50667, 33864, 27116, 27862, 35611, 45669, 60265, 4682, 16131, 11433, 2922, 2296, 16079, 5036}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_error_user_canceled).substring(11, 12).length() + 36420), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 192928756, new char[]{12209, 32804, 17908, 8590}, new char[]{37529, 2112, 35810, 41315, 8906, 5483, 63696, 30864, 54374, 41489, 54206, 12207, 52176, 49599, 24276}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c3 = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                        int maximumFlingVelocity = 872 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        int i16 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34;
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr6[18], bArr6[12], bArr6[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c3, maximumFlingVelocity, i16, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        int mirror = 920 - AndroidCharacter.getMirror('0');
                        int keyRepeatDelay2 = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 35;
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr7[15], bArr7[8], bArr7[23], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, mirror, keyRepeatDelay2, 573025130, false, (String) objArr18[0], null);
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
        int i17 = ((int[]) objArr[3])[0];
        int i18 = ((int[]) objArr[2])[0];
        if (i18 != i17) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i19 = ColorUtilsCompanion + 19;
                FlutterError = i19 % 128;
                for (int i20 = i19 % 2 != 0 ? 0 : 1; i20 < strArr2.length; i20++) {
                    int i21 = FlutterError + 91;
                    ColorUtilsCompanion = i21 % 128;
                    int i22 = i21 % 2;
                    arrayList.add(strArr2[i20]);
                }
            }
            throw new RuntimeException(String.valueOf(i18));
        }
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i23 = ((int[]) objArr[0])[0];
        int i24 = ((int[]) objArr[2])[0];
        int i25 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i26 = (int) Runtime.getRuntime().totalMemory();
        int i27 = i23 + (((~((-540675) | i26)) | 873899264) * 501) + 1147845786 + ((~((~i26) | (-540675))) * 501);
        int i28 = (i27 << 13) ^ i27;
        int i29 = i28 ^ (i28 >>> 17);
        ((int[]) objArr19[0])[0] = i29 ^ (i29 << 5);
        String action = getIntent().getAction();
        int i30 = ((int[]) objArr19[0])[0];
        int i31 = i30 * i30;
        int i32 = -(226375315 * i30);
        int i33 = (((i31 & i32) + (i31 | i32)) - (~(-(i30 * 387629873)))) - 1;
        int i34 = (i33 & 723236740) + (723236740 | i33);
        int i35 = i34 >> 20;
        int i36 = (i34 - (~((((i35 ^ (-8191)) + ((i35 & (-8191)) << 1)) / 4096) + 1))) - 1;
        int i37 = i34 >> 16;
        int i38 = ((((-131071) | i37) << 1) - (i37 ^ (-131071))) / C.DEFAULT_BUFFER_SEGMENT_SIZE;
        int i39 = -(i36 ^ ((i38 ^ 1) + ((i38 & 1) << 1)));
        int i40 = ((i39 ^ 4) + ((i39 & 4) << 1)) >> 26;
        int i41 = (((i40 | (-127)) << 1) - (i40 ^ (-127))) / 64;
        if (!(!Intrinsics.areEqual(action, "10\\19\\19\\7\\android.intent.action.VIEW".substring(72864 / (((-(((i41 & 1) + (i41 | 1)) + 1)) & r2) * 1656))))) {
            getIntent().getData();
        }
        finish();
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char cBlue = (char) Color.blue(0);
            int iResolveSize = 872 - View.resolveSize(0, 0);
            int i3 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 34;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], bArr[8], bArr[23], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cBlue, iResolveSize, i3, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_failed).substring(8, 9).codePointAt(0) - 32, new char[]{55711, 26286, 40634, 62732}, new char[]{10859, 56942, 64118, 42132, 46001, 12440, 12739, 17459, 50667, 33864, 27116, 27862, 35611, 45669, 60265, 4682, 16131, 11433, 2922, 2296, 16079, 5036}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 36386), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_shift_shortcut_label).substring(0, 6).length() - 192928727, new char[]{12209, 32804, 17908, 8590}, new char[]{37529, 2112, 35810, 41315, 8906, 5483, 63696, 30864, 54374, 41489, 54206, 12207, 52176, 49599, 24276}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
            int i4 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 871;
            int iMakeMeasureSpec = 35 - View.MeasureSpec.makeMeasureSpec(0, 0);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[18], bArr2[12], bArr2[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, i4, iMakeMeasureSpec, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = ColorUtilsCompanion + 79;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cResolveSize = (char) View.resolveSize(0, 0);
                int modifierMetaStateMask = 871 - ((byte) KeyEvent.getModifierMetaStateMask());
                int deadChar = 35 - KeyEvent.getDeadChar(0, 0);
                byte[] bArr3 = $$a;
                byte b = bArr3[11];
                byte b2 = (byte) ($$b & 56);
                byte b3 = bArr3[18];
                Object[] objArr6 = new Object[1];
                a(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, modifierMetaStateMask, deadChar, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_hour_suffix).substring(0, 4).codePointAt(3) - 715435226;
            int i9 = (-1717340310) + (((~((~iCodePointAt) | 236017745)) | (-1054857588)) * 529) + (((~(iCodePointAt | 236017745)) | (-919572788)) * 529) + 640668559;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_title).substring(0, 5).codePointAt(4) + 14331), new char[]{0, 0, 0, 0}, ((byte) KeyEvent.getModifierMetaStateMask()) + 1, new char[]{44869, 14422, 24215, 51000}, new char[]{2525, 16181, 49344, 26127, 27376, 60396, 17460, 8972, 61135, 46808, 61765, 58341, 39909, 62876, 59853, 61224}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((char) (KeyEvent.keyCodeFromString("") + 61616), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18, new char[]{47564, 51680, 45071, 11504}, new char[]{35715, 19585, 55390, 65388, 64711, 61097, 60220, 63951, 46937, 38877, 31478, 59634, 13753, 19477, 31253, 23175}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1367619327};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.getMode(0), 1187 - ImageFormat.getBitsPerPixel(0), 33 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 640668559, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    int iRed = Color.red(0) + 872;
                    int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[11], (byte) ($$b & 56), bArr4[18], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, iRed, iIndexOf, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), ExpandableListView.getPackedPositionType(0L) + 1090, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    int touchSlop = 872 - (ViewConfiguration.getTouchSlop() >> 8);
                    int i12 = 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[11], (byte) ($$b & 56), bArr5[18], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(maximumFlingVelocity, touchSlop, i12, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_suffix).substring(0, 10).codePointAt(6) + SpaySdk.ERROR_DUPLICATED_SDK_API_CALLED, new char[]{55711, 26286, 40634, 62732}, new char[]{10859, 56942, 64118, 42132, 46001, 12440, 12739, 17459, 50667, 33864, 27116, 27862, 35611, 45669, 60265, 4682, 16131, 11433, 2922, 2296, 16079, 5036}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 36421), new char[]{0, 0, 0, 0}, (-192928721) - (ViewConfiguration.getMaximumFlingVelocity() >> 16), new char[]{12209, 32804, 17908, 8590}, new char[]{37529, 2112, 35810, 41315, 8906, 5483, 63696, 30864, 54374, 41489, 54206, 12207, 52176, 49599, 24276}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int maximumDrawingCacheSize = 872 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        int scrollDefaultDelay2 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[18], bArr6[12], bArr6[15], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, maximumDrawingCacheSize, scrollDefaultDelay2, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                        int i13 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 871;
                        int keyRepeatDelay = 35 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[15], bArr7[8], bArr7[23], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, i13, keyRepeatDelay, 573025130, false, (String) objArr17[0], null);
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
        if (((int[]) objArr[2])[0] != ((int[]) objArr[c])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            while (i2 < strArr2.length) {
                arrayList.add(strArr2[i2]);
                i2++;
                int i14 = FlutterError + 15;
                ColorUtilsCompanion = i14 % 128;
                int i15 = i14 % 2;
            }
            throw null;
        }
        int i16 = FlutterError + 65;
        ColorUtilsCompanion = i16 % 128;
        int i17 = i16 % 2;
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i18 = ((int[]) objArr[0])[0];
        int i19 = ((int[]) objArr[2])[0];
        int i20 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i21 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().smallestScreenWidthDp;
        int i22 = (-347243244) + ((~(i21 | 186576381)) * 216);
        int i23 = ~i21;
        int i24 = i18 + i22 + (((-817959427) | i23) * (-216)) + (((~(i23 | 186576381)) | 969014151) * 216);
        int i25 = (i24 << 13) ^ i24;
        int i26 = i25 ^ (i25 >>> 17);
        ((int[]) objArr18[0])[0] = i26 ^ (i26 << 5);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ColorUtilsCompanion + 45;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = FlutterError + 43;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNavDirecionNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navDirecionNavigator = navigator;
        if (i3 == 0) {
            throw null;
        }
    }
}
