package br.com.xp.carteira.wallet;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.rico.mobile.R;
import br.com.xp.base.BaseActivity;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/carteira/wallet/WalletActivity;", "Lbr/com/xp/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WalletActivity extends BaseActivity {
    private static int ColorUtils;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static long FlutterError;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;
    private static final byte[] $$c = {86, Base64.padSymbol, -46, -36};
    private static final int $$d = 180;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {109, -106, -80, -79, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 239;
    private static int IsEnabledMessageCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r7, byte r8, int r9) {
        /*
            int r8 = r8 * 4
            int r8 = 4 - r8
            int r9 = r9 * 4
            int r9 = 113 - r9
            byte[] r0 = br.com.xp.carteira.wallet.WalletActivity.$$c
            int r7 = r7 * 4
            int r7 = 1 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r7
            r9 = r8
            r4 = r2
            goto L2a
        L17:
            r3 = r2
            r6 = r9
            r9 = r8
            r8 = r6
        L1b:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L28
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L28:
            r3 = r0[r9]
        L2a:
            int r3 = -r3
            int r8 = r8 + r3
            int r9 = r9 + 1
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.wallet.WalletActivity.$$e(byte, byte, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xp.carteira.wallet.WalletActivity.$$a
            int r1 = 25 - r6
            int r8 = r8 + 4
            int r7 = r7 * 3
            int r7 = 73 - r7
            byte[] r1 = new byte[r1]
            int r6 = 24 - r6
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L2b
        L14:
            r3 = r2
        L15:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            r3 = r0[r8]
            r5 = r3
            r3 = r8
            r8 = r5
        L2b:
            int r8 = -r8
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.wallet.WalletActivity.a(short, byte, byte, java.lang.Object[]):void");
    }

    /* JADX INFO: renamed from: br.com.xp.carteira.wallet.WalletActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/carteira/wallet/WalletActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r2 = r2 + 117;
        br.com.xp.carteira.wallet.WalletActivity.IsEnabledMessageCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager getFlutterCrossingManager() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.carteira.wallet.WalletActivity.IsEnabledMessageCompanion
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xp.carteira.wallet.WalletActivity.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager r1 = r4.flutterCrossingManager
            r3 = 46
            int r3 = r3 / 0
            if (r1 == 0) goto L23
            goto L1b
        L17:
            br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager r1 = r4.flutterCrossingManager
            if (r1 == 0) goto L23
        L1b:
            int r2 = r2 + 117
            int r3 = r2 % 128
            br.com.xp.carteira.wallet.WalletActivity.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            return r1
        L23:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.wallet.WalletActivity.getFlutterCrossingManager():br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(int r22, char[] r23, java.lang.Object[] r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.carteira.wallet.WalletActivity.b(int, char[], java.lang.Object[]):void");
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        char c;
        Object[] objArr;
        char c2;
        int i = 2 % 2;
        super.onCreate(p0);
        FlutterCrossingManager flutterCrossingManager = getFlutterCrossingManager();
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
            int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 872;
            int packedPositionChild = 34 - ExpandableListView.getPackedPositionChild(0L);
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, b, r3[8], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode, touchSlop, packedPositionChild, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(0) + 13613, new char[]{44678, 39686, 50589, 3640, 30900, 42309, 61401, 55328, 752, 19603, 47455, 58257, 11306, 5847, 17217, 36323, 63098, 8411, 27269, 22293, 33192, 51767}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.minutes_text).substring(0, 5).codePointAt(4) + 14225, new char[]{44674, 38542, 56972, 1688, 20096, 46747, 65181, 9878, 28330, 22187, 40633, 50852, 3762, 30411, 48836}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char maxKeyCode2 = (char) (KeyEvent.getMaxKeyCode() >> 16);
            int iArgb = Color.argb(0, 0, 0, 0) + 872;
            int trimmedLength = TextUtils.getTrimmedLength("") + 35;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr[23], bArr[18], bArr[12], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode2, iArgb, trimmedLength, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c3 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 873;
                int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[7], bArr2[11], (byte) (48 & $$b), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c3, iIndexOf, threadPriority, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i7 = Settings.System.getInt(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getContentResolver(), "screen_brightness", -1);
            int i8 = ~i7;
            int i9 = (-992744330) + (((~((-961550858) | i8)) | (~(1003544443 | i7))) * (-831)) + ((~((-809504769) | i7)) * (-1662)) + (((~(i7 | 961550857)) | (~(i8 | (-194039676))) | (~(194039675 | i7))) * 831) + 847421317;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            c2 = 3;
            c = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.template_percent).substring(0, 4).length() + 38589, new char[]{44685, 14407, 33555, 27333, 62925, 24398, 9728, 45518, 6280, 57856, 19774, 54485, 49048, 2398, 36876, 31685}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.biometric_or_screen_lock_prompt_message).substring(0, 4).length() + 38553, new char[]{44686, 14366, 33720, 27998, 62695, 24479, 10557, 45269, 6727, 58627, 19638, 54832, 41464, 2929, 37397, 32177}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-637610058};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ExpandableListView.getPackedPositionType(0L), 1188 - TextUtils.getCapsMode("", 0, 0), 34 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 847421317, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cArgb = (char) Color.argb(0, 0, 0, 0);
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 872;
                    int size = 35 - View.MeasureSpec.getSize(0);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[7], bArr3[11], (byte) ($$b & 48), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, iMakeMeasureSpec, size, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), Gravity.getAbsoluteGravity(0, 0) + 1090, 52 - (ViewConfiguration.getFadingEdgeLength() >> 16)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    int modifierMetaStateMask = 871 - ((byte) KeyEvent.getModifierMetaStateMask());
                    int i12 = 36 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[7], bArr4[11], (byte) ($$b & 48), objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, modifierMetaStateMask, i12, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(Color.green(0) + 13711, new char[]{44678, 39686, 50589, 3640, 30900, 42309, 61401, 55328, 752, 19603, 47455, 58257, 11306, 5847, 17217, 36323, 63098, 8411, 27269, 22293, 33192, 51767}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(Color.rgb(0, 0, 0) + 16791557, new char[]{44674, 38542, 56972, 1688, 20096, 46747, 65181, 9878, 28330, 22187, 40633, 50852, 3762, 30411, 48836}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c4 = (char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                        int i13 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 871;
                        int trimmedLength2 = TextUtils.getTrimmedLength("") + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr5[23], bArr5[18], bArr5[12], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c4, i13, trimmedLength2, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                        int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 872;
                        int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0');
                        byte b2 = $$a[15];
                        Object[] objArr18 = new Object[1];
                        a(b2, b2, r5[8], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, iKeyCodeFromString, iLastIndexOf, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i14 = IsEnabledMessageCompanion + 57;
                    IsEnabledMessage = i14 % 128;
                    c = 2;
                    int i15 = i14 % 2;
                    objArr = objArr13;
                    c2 = 3;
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
        int i16 = ((int[]) objArr[c2])[0];
        int i17 = ((int[]) objArr[c])[0];
        if (i17 != i16) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                while (i2 < strArr2.length) {
                    int i18 = IsEnabledMessage + 117;
                    IsEnabledMessageCompanion = i18 % 128;
                    if (i18 % 2 != 0) {
                        arrayList.add(strArr2[i2]);
                        i2 += 92;
                    } else {
                        arrayList.add(strArr2[i2]);
                        i2++;
                    }
                }
            }
            throw new RuntimeException(String.valueOf(i17));
        }
        Object[] objArr19 = new Object[4];
        objArr19[0] = new int[1];
        objArr19[c] = new int[]{i};
        objArr19[3] = new int[]{i};
        int i19 = ((int[]) objArr[0])[0];
        int i20 = ((int[]) objArr[c])[0];
        int i21 = ((int[]) objArr[3])[0];
        objArr19[1] = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i22 = ~iIdentityHashCode;
        int i23 = i19 + (-1981364770) + (((~(218975759 | i22)) | 852660592) * PaymentManager.ERROR_NOT_READY_PAYMENT) + (((~(i22 | 936614773)) | (~((-936614774) | iIdentityHashCode)) | 135021578) * 54) + ((iIdentityHashCode | 135021578) * 54);
        int i24 = (i23 << 13) ^ i23;
        int i25 = i24 ^ (i24 >>> 17);
        Object obj = objArr19[0];
        ((int[]) obj)[0] = i25 ^ (i25 << 5);
        int i26 = ((int[]) obj)[0];
        int i27 = i26 * i26;
        int i28 = -(16705545 * i26);
        int i29 = ((i27 | i28) << 1) - (i27 ^ i28);
        int i30 = -(i26 * 1737410091);
        int i31 = ((i29 | i30) << 1) - (i30 ^ i29);
        int i32 = (i31 & (-420172124)) + ((-420172124) | i31);
        int i33 = i32 >> 20;
        int i34 = ((i33 & (-8191)) + (i33 | (-8191))) / 4096;
        int i35 = ((i34 | 1) << 1) - (i34 ^ 1);
        int i36 = (i32 & i35) + (i35 | i32);
        int i37 = i32 >> 29;
        int i38 = ((i37 ^ (-15)) + ((i37 & (-15)) << 1)) / 8;
        int i39 = -((((i38 | 1) << 1) - (i38 ^ 1)) ^ i36);
        int i40 = ((i39 | 9) << 1) - (i39 ^ 9);
        int i41 = ((i40 >> 21) - 4095) / 2048;
        int i42 = ((i41 | 1) << 1) - (i41 ^ 1);
        FlutterCrossingManager.DefaultImpls.crossToFlutter$default(flutterCrossingManager, this, "/card/wallet/select_wallet_card", false, 61740 / (((-(((i42 | 1) << 1) - (i42 ^ 1))) & i40) * 1715), null);
        finish();
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
            int size = View.MeasureSpec.getSize(0) + 872;
            int offsetAfter = 35 - TextUtils.getOffsetAfter("", 0);
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, b, r1[8], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, size, offsetAfter, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_invalid_not_allowed).substring(0, 3).length() + 13708, new char[]{44678, 39686, 50589, 3640, 30900, 42309, 61401, 55328, 752, 19603, 47455, 58257, 11306, 5847, 17217, 36323, 63098, 8411, 27269, 22293, 33192, 51767}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(12) + 14232, new char[]{44674, 38542, 56972, 1688, 20096, 46747, 65181, 9878, 28330, 22187, 40633, 50852, 3762, 30411, 48836}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "");
            int maxKeyCode = 872 - (KeyEvent.getMaxKeyCode() >> 16);
            int i4 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 34;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr[23], bArr[18], bArr[12], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, maxKeyCode, i4, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                int i5 = 872 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                int maxKeyCode2 = 35 - (KeyEvent.getMaxKeyCode() >> 16);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[7], bArr2[11], (byte) ($$b & 48), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c, i5, maxKeyCode2, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_suggestions_available).substring(0, 3).codePointAt(0) - 19230766;
            int i8 = (((((~((-847515937) | iCodePointAt)) | 140181592) * 501) + 240368044) + ((~((~iCodePointAt) | (-847515937))) * 501)) - 187112024;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
            int i11 = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
        } else {
            Object[] objArr8 = new Object[1];
            b((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 38592, new char[]{44685, 14407, 33555, 27333, 62925, 24398, 9728, 45518, 6280, 57856, 19774, 54485, 49048, 2398, 36876, 31685}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 38539, new char[]{44686, 14366, 33720, 27998, 62695, 24479, 10557, 45269, 6727, 58627, 19638, 54832, 41464, 2929, 37397, 32177}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1588416324};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), KeyEvent.getDeadChar(0, 0) + 1188, 33 - ((Process.getThreadPriority(0) + 20) >> 6), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -187112024, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char trimmedLength = (char) TextUtils.getTrimmedLength("");
                    int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 872;
                    int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[7], bArr3[11], (byte) ($$b & 48), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, doubleTapTimeout, iIndexOf, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((Process.getThreadPriority(0) + 20) >> 6), 1090 - TextUtils.getCapsMode("", 0, 0), View.combineMeasuredStates(0, 0) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
                    int iIndexOf2 = 872 - TextUtils.indexOf("", "");
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[7], bArr4[11], (byte) ($$b & 48), objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, iIndexOf2, iMakeMeasureSpec, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.generic_error_no_keyguard).substring(4, 6).codePointAt(0) + 13679, new char[]{44678, 39686, 50589, 3640, 30900, 42309, 61401, 55328, 752, 19603, 47455, 58257, 11306, 5847, 17217, 36323, 63098, 8411, 27269, 22293, 33192, 51767}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fallback_menu_item_share_link).substring(7, 8).codePointAt(0) + 14236, new char[]{44674, 38542, 56972, 1688, 20096, 46747, 65181, 9878, 28330, 22187, 40633, 50852, 3762, 30411, 48836}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char trimmedLength2 = (char) TextUtils.getTrimmedLength("");
                        int iGreen = Color.green(0) + 872;
                        int i13 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34;
                        byte[] bArr5 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr5[23], bArr5[18], bArr5[12], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength2, iGreen, i13, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                        int iMyTid = (Process.myTid() >> 22) + 872;
                        int iResolveSizeAndState = 35 - View.resolveSizeAndState(0, 0, 0);
                        byte b2 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b2, b2, r8[8], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, iMyTid, iResolveSizeAndState, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        int i14 = ((int[]) objArr[3])[0];
        int i15 = ((int[]) objArr[2])[0];
        if (i15 == i14) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i19 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().uiMode;
            int i20 = (~((-311723693) | i19)) | 302252680;
            int i21 = ~i19;
            int i22 = i16 + 529727836 + ((i20 | (~(853337852 | i21))) * 886) + (((~(i21 | 311723692)) | 843866840) * (-1772)) + ((~(i21 | 843866840)) * 886);
            int i23 = (i22 << 13) ^ i22;
            int i24 = i23 ^ (i23 >>> 17);
            ((int[]) objArr18[0])[0] = i24 ^ (i24 << 5);
            int i25 = IsEnabledMessageCompanion + 35;
            IsEnabledMessage = i25 % 128;
            if (i25 % 2 == 0) {
                int i26 = 76 / 0;
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            for (String str : strArr3) {
                int i27 = IsEnabledMessageCompanion + 61;
                IsEnabledMessage = i27 % 128;
                int i28 = i27 % 2;
                arrayList.add(str);
            }
        }
        int[] iArr = new int[i15];
        int i29 = i15 - 1;
        iArr[i29] = 1;
        Toast.makeText((Context) null, iArr[((i15 * i29) % 2) - 1], 1).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i30 = ((int[]) objArr[0])[0];
        int i31 = ((int[]) objArr[2])[0];
        int i32 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i33 = 575459500 + (((~((-651461725) | iIdentityHashCode)) | 550535252 | (~(504128808 | iIdentityHashCode))) * (-754));
        int i34 = ~((-550535253) | iIdentityHashCode);
        int i35 = ~iIdentityHashCode;
        int i36 = i30 + i33 + ((i34 | (~(1054664060 | i35))) * (-754)) + ((i35 | (-651461725)) * 754);
        int i37 = (i36 << 13) ^ i36;
        int i38 = i37 ^ (i37 >>> 17);
        ((int[]) objArr19[0])[0] = i38 ^ (i38 << 5);
        int i39 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i39 % 128;
        int i40 = i39 % 2;
    }

    static void ColorUtils() {
        FlutterError = 6064571820306577631L;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        if (i3 != 0) {
            int i4 = 91 / 0;
        }
    }

    static {
        ColorUtils = 0;
        ColorUtils();
        INSTANCE = new Companion(null);
        int i = ColorUtilsCompanion + 1;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
