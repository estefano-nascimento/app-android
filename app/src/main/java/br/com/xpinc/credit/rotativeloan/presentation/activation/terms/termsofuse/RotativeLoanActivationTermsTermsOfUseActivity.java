package br.com.xpinc.credit.rotativeloan.presentation.activation.terms.termsofuse;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import br.com.rico.mobile.R;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanActivationTermsTermsOfUseBinding;
import br.com.xpinc.widgets.tabbar.R;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003R\u0016\u0010\u000b\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/termsofuse/RotativeLoanActivationTermsTermsOfUseActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "FlutterError", "IsEnabledMessage", "ColorUtils", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanActivationTermsTermsOfUseBinding;", "Lbr/com/xpinc/credit/rotativeloan/databinding/ActivityRotativeLoanActivationTermsTermsOfUseBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationTermsTermsOfUseActivity extends AppCompatActivity {
    private static long ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char[] IsEnabledMessageCompanion;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private ActivityRotativeLoanActivationTermsTermsOfUseBinding ColorUtils;
    private static final byte[] $$c = {127, 5, Ascii.DC4, 70};
    private static final int $$d = 239;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.EM, 51, -21, -83, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 191;
    private static int WakelockPlusApiCompanion = 0;
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, int r7, int r8) {
        /*
            int r6 = r6 * 2
            int r0 = r6 + 1
            byte[] r1 = br.com.xpinc.credit.rotativeloan.presentation.activation.terms.termsofuse.RotativeLoanActivationTermsTermsOfUseActivity.$$c
            int r7 = r7 * 2
            int r7 = r7 + 4
            int r8 = r8 * 3
            int r8 = r8 + 98
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2a
        L17:
            r3 = r2
            r5 = r8
            r8 = r7
            r7 = r5
        L1b:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L28:
            r3 = r1[r8]
        L2a:
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r4
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.termsofuse.RotativeLoanActivationTermsTermsOfUseActivity.$$e(byte, int, int):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~((~i) | i3);
        int i8 = ~i5;
        int i9 = i7 | (~(i8 | i3));
        int i10 = ~i3;
        int i11 = ~(i10 | i8);
        int i12 = ~(i10 | i);
        int i13 = (~(i8 | i)) | i11 | i12;
        int i14 = (~(i5 | i10)) | i12;
        int i15 = i + i3 + i2 + (1039959776 * i6) + ((-2046201414) * i4);
        int i16 = i15 * i15;
        int i17 = ((357140864 * i) - 8388608) + ((-1785926397) * i3) + ((-2146011519) * i9) + (i13 * 2146011519) + (2146011519 * i14) + ((-1788870656) * i2) + ((-201326592) * i6) + ((-406847488) * i4) + (529399808 * i16);
        int i18 = ((i * 868240256) - 1765242424) + (i3 * 868238279) + (i9 * (-659)) + (i13 * 659) + (i14 * 659) + (i2 * 868239597) + (i6 * 817356128) + (i4 * 406493490) + (i16 * 645267456);
        return i17 + ((i18 * i18) * 681705472) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 + 4
            int r7 = r7 * 3
            int r7 = 73 - r7
            int r0 = 25 - r8
            byte[] r1 = br.com.xpinc.credit.rotativeloan.presentation.activation.terms.termsofuse.RotativeLoanActivationTermsTermsOfUseActivity.$$a
            byte[] r0 = new byte[r0]
            int r8 = 24 - r8
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r7
            r4 = r2
            r7 = r6
            goto L2e
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r6 = r6 + 1
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r1[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r6 = r6 + r3
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.termsofuse.RotativeLoanActivationTermsTermsOfUseActivity.a(byte, byte, short, java.lang.Object[]):void");
    }

    /* JADX INFO: renamed from: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.termsofuse.RotativeLoanActivationTermsTermsOfUseActivity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/activation/terms/termsofuse/RotativeLoanActivationTermsTermsOfUseActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "IsEnabledMessage", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static Intent IsEnabledMessage(Context p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intent = new Intent(p0, (Class<?>) RotativeLoanActivationTermsTermsOfUseActivity.class);
            intent.putExtra(PendingItemContent.TYPE_HTML, p1);
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 68 / 0;
            }
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(int i, int i2, char c, Object[] objArr) throws Throwable {
        int i3 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        int i4 = $11 + 51;
        $10 = i4 % 128;
        int i5 = i4 % 2;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i6 = artificialStackFrames.IsEnabledMessage;
            try {
                Object[] objArr2 = {Integer.valueOf(IsEnabledMessageCompanion[i2 + i6])};
                Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.myPid() >> 22) + 46918), KeyEvent.normalizeMetaState(0) + 1682, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 34, -686210087, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE});
                }
                try {
                    Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i6), Long.valueOf(ColorUtilsCompanion), Integer.valueOf(c)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollBarSize() >> 8), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 2638, (Process.myTid() >> 22) + 42, -1974939032, false, $$e(b3, b4, b4), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i6] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 5125, (ViewConfiguration.getJumpTapTimeout() >> 16) + 79, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils3).invoke(null, objArr4);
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
        char[] cArr = new char[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            Object[] objArr5 = {artificialStackFrames, artificialStackFrames};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(1612511129);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTapTimeout() >> 16), 5125 - TextUtils.indexOf("", "", 0, 0), 79 - TextUtils.indexOf("", ""), -1683002787, false, "d", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
            int i7 = $11 + 81;
            $10 = i7 % 128;
            int i8 = i7 % 2;
        }
        String str = new String(cArr);
        int i9 = $11 + 11;
        $10 = i9 % 128;
        if (i9 % 2 != 0) {
            throw null;
        }
        objArr[0] = str;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        Object[] objArr;
        ActivityRotativeLoanActivationTermsTermsOfUseBinding activityRotativeLoanActivationTermsTermsOfUseBinding;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
            int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
            int iGreen = 35 - Color.green(0);
            byte[] bArr = $$a;
            byte b = bArr[11];
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, scrollBarSize, iGreen, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.expand_button_title).substring(0, 1).codePointAt(0) - 65), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(15 - Color.blue(0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_screen_lock_label).substring(0, 2).length() + 20, (char) (ExpandableListView.getPackedPositionChild(0L) + 51206), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
            int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 872;
            int i2 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 34;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr2[12]), (byte) (-bArr2[18]), (byte) (-bArr2[23]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c, maximumFlingVelocity, i2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = IsEnabledMessage + 71;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                int mode = 872 - View.MeasureSpec.getMode(0);
                int threadPriority = 35 - ((Process.getThreadPriority(0) + 20) >> 6);
                byte b3 = (byte) ($$b & 96);
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(b3, bArr3[8], bArr3[24], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, mode, threadPriority, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i7 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenHeightDp;
            int i8 = (((-1961670700) + (((-102826375) | (~i7)) * (-490))) + (((~(i7 | (-112035839))) | 9209464) * 490)) - 1988069266;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.expand_button_title).substring(0, 1).codePointAt(0) - 49, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 2, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(10) + PaymentManager.ERROR_TRANSACTION_TIMED_OUT), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(16 - TextUtils.indexOf("", "", 0), (ViewConfiguration.getTouchSlop() >> 8) + 53, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) + 62987), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {2043720985};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), View.MeasureSpec.makeMeasureSpec(0, 0) + 1188, 33 - (ViewConfiguration.getEdgeSlop() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1747376940, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                    int i11 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 871;
                    int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 36;
                    byte b4 = (byte) ($$b & 96);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(b4, bArr4[8], bArr4[24], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, i11, bitsPerPixel, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 1090 - KeyEvent.normalizeMetaState(0), 52 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                    int i12 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 872;
                    int defaultSize = View.getDefaultSize(0, 0) + 35;
                    byte b5 = (byte) ($$b & 96);
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(b5, bArr5[8], bArr5[24], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, i12, defaultSize, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) - 76, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_hour_24h_suffix).substring(0, 7).length() - 7, (char) TextUtils.indexOf("", ""), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) - 31, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, (char) (Gravity.getAbsoluteGravity(0, 0) + 51205), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 872;
                        int iMyPid = (Process.myPid() >> 22) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a((byte) (-bArr6[12]), (byte) (-bArr6[18]), (byte) (-bArr6[23]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, absoluteGravity, iMyPid, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char gidForName = (char) (Process.getGidForName("") + 1);
                        int iRgb = (-16776344) - Color.rgb(0, 0, 0);
                        int gidForName2 = Process.getGidForName("") + 36;
                        byte[] bArr7 = $$a;
                        byte b6 = bArr7[11];
                        byte b7 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        a(b6, b7, b7, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(gidForName, iRgb, gidForName2, 573025130, false, (String) objArr17[0], null);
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
        if (((int[]) objArr[2])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i13 = ColorUtils + 41;
                IsEnabledMessage = i13 % 128;
                int i14 = i13 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw null;
        }
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i15 = ((int[]) objArr[0])[0];
        int i16 = ((int[]) objArr[2])[0];
        int i17 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        int i18 = i15 + 1961521468 + (((~(869842687 | iFreeMemory)) | 285747845) * (-756)) + (((~iFreeMemory) | 869842687) * 756);
        int i19 = (i18 << 13) ^ i18;
        int i20 = i19 ^ (i19 >>> 17);
        ((int[]) objArr18[0])[0] = i20 ^ (i20 << 5);
        int i21 = ColorUtils + 103;
        IsEnabledMessage = i21 % 128;
        if (i21 % 2 == 0) {
            super.onCreate(p0);
            this.ColorUtils = ActivityRotativeLoanActivationTermsTermsOfUseBinding.ColorUtils(getLayoutInflater());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        super.onCreate(p0);
        ActivityRotativeLoanActivationTermsTermsOfUseBinding activityRotativeLoanActivationTermsTermsOfUseBindingColorUtils = ActivityRotativeLoanActivationTermsTermsOfUseBinding.ColorUtils(getLayoutInflater());
        this.ColorUtils = activityRotativeLoanActivationTermsTermsOfUseBindingColorUtils;
        if (activityRotativeLoanActivationTermsTermsOfUseBindingColorUtils == null) {
            int i22 = ((int[]) objArr18[0])[0];
            int i23 = i22 * i22;
            int i24 = -(900593288 * i22);
            int i25 = (i23 & i24) + (i23 | i24);
            int i26 = -(i22 * 648824182);
            int i27 = (((i25 | i26) << 1) - (i26 ^ i25)) - (-858375169);
            int i28 = i27 >> 29;
            int i29 = ((i28 ^ (-15)) + ((i28 & (-15)) << 1)) / 8;
            int i30 = (i29 ^ 1) + ((i29 & 1) << 1);
            int i31 = (i27 ^ i30) + ((i30 & i27) << 1);
            int i32 = i27 >> 18;
            int i33 = (((i32 | (-32767)) << 1) - (i32 ^ (-32767))) / 16384;
            int i34 = (-(((i33 & 1) + (i33 | 1)) ^ i31)) + 6;
            int i35 = i34 >> 17;
            int i36 = (((-65535) ^ i35) + ((i35 & (-65535)) << 1)) / 32768;
            int i37 = (i36 & 1) + (i36 | 1);
            Intrinsics.throwUninitializedPropertyAccessException("27\\23\\22\\binding".substring(54324 / ((i34 & (-(((i37 | 1) << 1) - (i37 ^ 1)))) * 1006)));
            int i38 = ColorUtils + 71;
            IsEnabledMessage = i38 % 128;
            int i39 = i38 % 2;
            activityRotativeLoanActivationTermsTermsOfUseBinding = null;
        } else {
            activityRotativeLoanActivationTermsTermsOfUseBinding = activityRotativeLoanActivationTermsTermsOfUseBindingColorUtils;
        }
        setContentView(activityRotativeLoanActivationTermsTermsOfUseBinding.ColorUtils());
        FlutterError();
        IsEnabledMessage();
        ColorUtils();
    }

    private final void FlutterError() {
        int i = 2 % 2;
        ActivityRotativeLoanActivationTermsTermsOfUseBinding activityRotativeLoanActivationTermsTermsOfUseBinding = this.ColorUtils;
        if (activityRotativeLoanActivationTermsTermsOfUseBinding == null) {
            int i2 = ColorUtils + 63;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = IsEnabledMessage + 25;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            activityRotativeLoanActivationTermsTermsOfUseBinding = null;
        }
        SomaToolbar somaToolbar = activityRotativeLoanActivationTermsTermsOfUseBinding.ColorUtils;
        somaToolbar.setTitle("");
        setSupportActionBar(somaToolbar);
        SomaToolbar.setBackEnabled$default(somaToolbar, this, true, null, 4, null);
        somaToolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.termsofuse.RotativeLoanActivationTermsTermsOfUseActivity$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 83;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                RotativeLoanActivationTermsTermsOfUseActivity.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
                int i8 = FlutterError + 103;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 == 0) {
                    throw null;
                }
            }
        });
    }

    private static final void ColorUtilsCompanion(RotativeLoanActivationTermsTermsOfUseActivity rotativeLoanActivationTermsTermsOfUseActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsTermsOfUseActivity, "");
        rotativeLoanActivationTermsTermsOfUseActivity.onBackPressed();
        int i4 = ColorUtils + 47;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        String stringExtra = getIntent().getStringExtra(PendingItemContent.TYPE_HTML);
        if (stringExtra != null) {
            int i2 = ColorUtils + 95;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            ActivityRotativeLoanActivationTermsTermsOfUseBinding activityRotativeLoanActivationTermsTermsOfUseBinding = null;
            if (i2 % 2 == 0) {
                activityRotativeLoanActivationTermsTermsOfUseBinding.hashCode();
                throw null;
            }
            ActivityRotativeLoanActivationTermsTermsOfUseBinding activityRotativeLoanActivationTermsTermsOfUseBinding2 = this.ColorUtils;
            if (activityRotativeLoanActivationTermsTermsOfUseBinding2 == null) {
                int i4 = i3 + 37;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                activityRotativeLoanActivationTermsTermsOfUseBinding = activityRotativeLoanActivationTermsTermsOfUseBinding2;
            }
            activityRotativeLoanActivationTermsTermsOfUseBinding.IsEnabledMessageCompanion.loadDataWithBaseURL(null, stringExtra, "text/html", "utf-8", null);
            int i6 = ColorUtils + 7;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanActivationTermsTermsOfUseBinding activityRotativeLoanActivationTermsTermsOfUseBinding = this.ColorUtils;
        if (activityRotativeLoanActivationTermsTermsOfUseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityRotativeLoanActivationTermsTermsOfUseBinding = null;
        }
        activityRotativeLoanActivationTermsTermsOfUseBinding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.credit.rotativeloan.presentation.activation.terms.termsofuse.RotativeLoanActivationTermsTermsOfUseActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 51;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    RotativeLoanActivationTermsTermsOfUseActivity.IsEnabledMessage(267212410, R.string.IsEnabledMessage(), -267212409, new Object[]{this.ColorUtilsCompanion, view}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
                    throw null;
                }
                RotativeLoanActivationTermsTermsOfUseActivity.IsEnabledMessage(267212410, R.string.IsEnabledMessage(), -267212409, new Object[]{this.ColorUtilsCompanion, view}, R.string.IsEnabledMessage(), R.string.IsEnabledMessage(), R.string.IsEnabledMessage());
                int i6 = ColorUtils + 31;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
        });
        int i4 = ColorUtils + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtils(RotativeLoanActivationTermsTermsOfUseActivity rotativeLoanActivationTermsTermsOfUseActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsTermsOfUseActivity, "");
        rotativeLoanActivationTermsTermsOfUseActivity.onBackPressed();
        int i4 = IsEnabledMessage + 77;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i;
        char c;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 117;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c2 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            int iGreen = 872 - Color.green(0);
            int i5 = 35 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            byte[] bArr = $$a;
            byte b = bArr[11];
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, iGreen, i5, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(22 - (ViewConfiguration.getScrollDefaultDelay() >> 16), TextUtils.indexOf("", "", 0, 0), (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_time_picker_minute_selection).substring(0, 5).codePointAt(1) - 101), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_user_canceled).substring(11, 12).codePointAt(0) - 17, 21 - ExpandableListView.getPackedPositionChild(0L), (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 51170), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char packedPositionType = (char) ExpandableListView.getPackedPositionType(0L);
            int packedPositionType2 = 872 - ExpandableListView.getPackedPositionType(0L);
            int iResolveOpacity = 35 - Drawable.resolveOpacity(0, 0);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a((byte) (-bArr2[12]), (byte) (-bArr2[18]), (byte) (-bArr2[23]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionType, packedPositionType2, iResolveOpacity, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i6 = ColorUtils + 15;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c3 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                int i8 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 871;
                int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 36;
                byte b3 = (byte) ($$b & 96);
                byte[] bArr3 = $$a;
                byte b4 = bArr3[8];
                byte b5 = bArr3[24];
                Object[] objArr6 = new Object[1];
                a(b3, b4, b5, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c3, i8, packedPositionChild, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i9 = ((int[]) objArr7[2])[0];
            int i10 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i11 = ~iUptimeMillis;
            int i12 = (-309326716) + ((52093952 | i11) * (-192)) + (((~((-820315011) | i11)) | 283181570) * (-384)) + (((~(iUptimeMillis | 872408962)) | (~(i11 | (-537133441))) | (~((-283181571) | iUptimeMillis))) * 192) + 1941044383;
            int i13 = (i12 << 13) ^ i12;
            int i14 = i13 ^ (i13 >>> 17);
            ((int[]) objArr[0])[0] = i14 ^ (i14 << 5);
            c = 3;
            i = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) - 30, TextUtils.lastIndexOf("", '0', 0) + 38, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.copy_toast_msg).substring(0, 9).codePointAt(1) + SpaySdk.ERROR_DUPLICATED_SDK_API_CALLED), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_suggestions_available).substring(0, 3).length() + 13, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 35, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) + 62982), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {169401048};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1188, 33 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1941044383, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                    int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 872;
                    int i15 = 35 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                    byte b6 = (byte) ($$b & 96);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(b6, bArr4[8], bArr4[24], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, maxKeyCode, i15, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) TextUtils.getTrimmedLength(""), (KeyEvent.getMaxKeyCode() >> 16) + 1090, 52 - (ViewConfiguration.getPressedStateDuration() >> 16)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    int trimmedLength = 872 - TextUtils.getTrimmedLength("");
                    int offsetAfter = TextUtils.getOffsetAfter("", 0) + 35;
                    byte b7 = (byte) ($$b & 96);
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(b7, bArr5[8], bArr5[24], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), trimmedLength, offsetAfter, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(22 - KeyEvent.keyCodeFromString(""), Process.getGidForName("") + 1, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(15 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_set).substring(0, 1).length() + 21, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(8) + 51100), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                        int i16 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 871;
                        int i17 = 36 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a((byte) (-bArr6[12]), (byte) (-bArr6[18]), (byte) (-bArr6[23]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, i16, i17, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                        int trimmedLength2 = TextUtils.getTrimmedLength("") + 872;
                        int packedPositionChild2 = ExpandableListView.getPackedPositionChild(0L) + 36;
                        byte[] bArr7 = $$a;
                        byte b8 = bArr7[11];
                        byte b9 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        a(b8, b9, b9, objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, trimmedLength2, packedPositionChild2, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i18 = IsEnabledMessage + 25;
                    ColorUtils = i18 % 128;
                    i = 2;
                    int i19 = i18 % 2;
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
        int i20 = ((int[]) objArr[c])[0];
        int i21 = ((int[]) objArr[i])[0];
        if (i21 == i20) {
            int i22 = ColorUtils + 119;
            IsEnabledMessage = i22 % 128;
            int i23 = i22 % i;
            Object[] objArr18 = new Object[4];
            objArr18[0] = new int[1];
            objArr18[i] = new int[]{i};
            objArr18[3] = new int[]{i};
            int i24 = ((int[]) objArr[0])[0];
            int i25 = ((int[]) objArr[i])[0];
            int i26 = ((int[]) objArr[3])[0];
            objArr18[1] = (String[]) objArr[1];
            int i27 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1473701363;
            int i28 = (~((-1115992679) | i27)) | 33829382;
            int i29 = ~i27;
            int i30 = i24 + 1676476456 + ((i28 | (~(1121761150 | i29))) * 886) + (((~(i29 | 1115992678)) | 39597854) * (-1772)) + ((~(i29 | 39597854)) * 886);
            int i31 = (i30 << 13) ^ i30;
            int i32 = i31 ^ (i31 >>> 17);
            ((int[]) objArr18[0])[0] = i32 ^ (i32 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr[1];
        if (strArr2 != null) {
            int i33 = 0;
            while (i33 < strArr2.length) {
                int i34 = ColorUtils + 61;
                IsEnabledMessage = i34 % 128;
                if (i34 % 2 == 0) {
                    arrayList.add(strArr2[i33]);
                    i33 += 90;
                } else {
                    arrayList.add(strArr2[i33]);
                    i33++;
                }
            }
        }
        Toast.makeText((Context) null, i21 / (((i21 - 1) * i21) % 2), 0).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i35 = ((int[]) objArr[0])[0];
        int i36 = ((int[]) objArr[2])[0];
        int i37 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i38 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().mcc;
        int i39 = ~i38;
        int i40 = i35 + (-1391800754) + (((~(i39 | 1064023676)) | (-1065334653) | (~((-90255881) | i38))) * 717) + (((~(i38 | 1064023676)) | (~(i39 | (-90255881))) | (-1065334653)) * 717);
        int i41 = (i40 << 13) ^ i40;
        int i42 = i41 ^ (i41 >>> 17);
        ((int[]) objArr19[0])[0] = i42 ^ (i42 << 5);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        RotativeLoanActivationTermsTermsOfUseActivity rotativeLoanActivationTermsTermsOfUseActivity = (RotativeLoanActivationTermsTermsOfUseActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(rotativeLoanActivationTermsTermsOfUseActivity, view);
        int i4 = IsEnabledMessage + 55;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        RotativeLoanActivationTermsTermsOfUseActivity rotativeLoanActivationTermsTermsOfUseActivity = (RotativeLoanActivationTermsTermsOfUseActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(rotativeLoanActivationTermsTermsOfUseActivity);
                Callback.onClick_exit();
                return null;
            }
            ColorUtilsCompanion(rotativeLoanActivationTermsTermsOfUseActivity);
            Callback.onClick_exit();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static void ColorUtilsCompanion() {
        IsEnabledMessageCompanion = new char[]{13135, 10924, 146, 32408, 21745, 45787, 43202, 34420, 64545, 55825, 12344, 11865, 1095, 25505, 22962, 47007, 44419, 35777, 57818, 57285, 13629, 4889, 64334, 58027, 51346, 46751, 40168, 31442, 24775, 19981, 13358, 4614, 63615, 59003, 52306, 43962, 37286, 13124, 10915, 128, 32395, 21680, 45790, 43207, 34356, 64553, 55884, 12357, 11891, 1101, 25510, 22947, 46999, 50495, 56542, 63211, 35068, 41618, 17571, 24234, 28763, 2686, 11387, 50717, 55322, 61957, 38341, 45018, 16871};
        ColorUtilsCompanion = 5985095642361572034L;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onPause();
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = IsEnabledMessage + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void ColorUtilsCompanion(RotativeLoanActivationTermsTermsOfUseActivity rotativeLoanActivationTermsTermsOfUseActivity, View view) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        IsEnabledMessage(756723567, R.string.IsEnabledMessage(), -756723567, new Object[]{rotativeLoanActivationTermsTermsOfUseActivity, view}, R.string.IsEnabledMessage(), iIsEnabledMessage, R.string.IsEnabledMessage());
    }

    private static /* synthetic */ void ColorUtils(RotativeLoanActivationTermsTermsOfUseActivity rotativeLoanActivationTermsTermsOfUseActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtils(rotativeLoanActivationTermsTermsOfUseActivity);
                Callback.onClick_exit();
            } else {
                ColorUtils(rotativeLoanActivationTermsTermsOfUseActivity);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        ToggleMessageCompanion = 1;
        ColorUtilsCompanion();
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCompanion + 95;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(RotativeLoanActivationTermsTermsOfUseActivity rotativeLoanActivationTermsTermsOfUseActivity, View view) {
        int iIsEnabledMessage = R.string.IsEnabledMessage();
        IsEnabledMessage(267212410, R.string.IsEnabledMessage(), -267212409, new Object[]{rotativeLoanActivationTermsTermsOfUseActivity, view}, R.string.IsEnabledMessage(), iIsEnabledMessage, R.string.IsEnabledMessage());
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(RotativeLoanActivationTermsTermsOfUseActivity rotativeLoanActivationTermsTermsOfUseActivity, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int iIsEnabledMessage = R.string.IsEnabledMessage();
            IsEnabledMessage(756723567, R.string.IsEnabledMessage(), -756723567, new Object[]{rotativeLoanActivationTermsTermsOfUseActivity, view}, R.string.IsEnabledMessage(), iIsEnabledMessage, R.string.IsEnabledMessage());
        } else {
            int iIsEnabledMessage2 = R.string.IsEnabledMessage();
            IsEnabledMessage(756723567, R.string.IsEnabledMessage(), -756723567, new Object[]{rotativeLoanActivationTermsTermsOfUseActivity, view}, R.string.IsEnabledMessage(), iIsEnabledMessage2, R.string.IsEnabledMessage());
            int i3 = 84 / 0;
        }
    }
}
