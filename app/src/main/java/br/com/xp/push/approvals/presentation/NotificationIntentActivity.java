package br.com.xp.push.approvals.presentation;

import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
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
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import br.com.rico.mobile.R;
import br.com.xp.notificationdata.data.NotificationCache;
import br.com.xp.shared.extensions.StringExtensionsKt;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl;
import com.google.common.base.Ascii;
import com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKeyManager$$ExternalSyntheticLambda4;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import dagger.android.DaggerActivity;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsCallback;
import o.ICustomTabsService;
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003R\"\u0010\u000e\u001a\u00020\r8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xp/push/approvals/presentation/NotificationIntentActivity;", "Ldagger/android/DaggerActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "Lbr/com/xp/notificationdata/data/NotificationCache;", "notificationCache", "Lbr/com/xp/notificationdata/data/NotificationCache;", "getNotificationCache", "()Lbr/com/xp/notificationdata/data/NotificationCache;", "setNotificationCache", "(Lbr/com/xp/notificationdata/data/NotificationCache;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotificationIntentActivity extends DaggerActivity {
    private static int[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessageCompanion;

    @Inject
    public NotificationCache notificationCache;
    private static final byte[] $$c = {Ascii.SI, 92, -71, -85};
    private static final int $$d = 20;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {Ascii.US, Ascii.DC4, -29, 90, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 254;
    private static int ColorUtils = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    private static String $$e(short s, int i, int i2) {
        int i3 = (i2 * 8) + 103;
        int i4 = s * 2;
        int i5 = i + 4;
        byte[] bArr = $$c;
        byte[] bArr2 = new byte[i4 + 1];
        int i6 = -1;
        if (bArr == null) {
            i6 = -1;
            i3 = (-i5) + i3;
            i5 = i5;
        }
        while (true) {
            int i7 = i6 + 1;
            bArr2[i7] = (byte) i3;
            if (i7 == i4) {
                return new String(bArr2, 0);
            }
            int i8 = i5 + 1;
            i6 = i7;
            i3 = (-bArr[i8]) + i3;
            i5 = i8;
        }
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = i7 | i2;
        int i10 = (~(i7 | i8)) | (~i9) | (~(i8 | i2));
        int i11 = (~(i6 | i2)) | (~(i7 | i6));
        int i12 = i9 | i8;
        int i13 = i2 + i + i4 + (988256597 * i5) + ((-695401848) * i3);
        int i14 = i13 * i13;
        int i15 = (((-880163897) * i2) - 1270611968) + ((-1462879173) * i) + (i10 * 291357638) + (291357638 * i11) + ((-291357638) * i12) + ((-1171521536) * i4) + (479985664 * i5) + (1063256064 * i3) + (1273561088 * i14);
        int i16 = (i2 * (-1367684995)) + 376186498 + (i * (-1367684423)) + (i10 * (-286)) + (i11 * (-286)) + (i12 * 286) + (i4 * (-1367684709)) + (i5 * 1512018807) + (i3 * 1127043160) + (i14 * (-418185216));
        return i15 + ((i16 * i16) * 1903099904) != 1 ? FlutterError(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = br.com.xp.push.approvals.presentation.NotificationIntentActivity.$$a
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r6 = r6 + 10
            int r5 = r5 * 3
            int r5 = r5 + 67
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r5
            r5 = r6
            r3 = r2
            goto L27
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L25:
            r4 = r0[r7]
        L27:
            int r5 = r5 + r4
            int r7 = r7 + 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.approvals.presentation.NotificationIntentActivity.a(short, byte, short, java.lang.Object[]):void");
    }

    public final NotificationCache getNotificationCache() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        NotificationCache notificationCache = this.notificationCache;
        if (notificationCache != null) {
            int i5 = i3 + 97;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return notificationCache;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i7 = FlutterError + 45;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/push/approvals/presentation/NotificationIntentActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "Landroid/content/Intent;", "FlutterError", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public static Intent FlutterError(Context p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p1, "");
            Intent intentPutExtra = new Intent(p0, (Class<?>) NotificationIntentActivity.class).putExtra("customerId", p1);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = IsEnabledMessage + 85;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return intentPutExtra;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int[] iArr2;
        int i2 = 2;
        int i3 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = ColorUtilsCompanion;
        int i4 = 503835884;
        int i5 = 1;
        int i6 = 0;
        if (iArr3 != null) {
            int length = iArr3.length;
            int[] iArr4 = new int[length];
            int i7 = $11 + 93;
            $10 = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 0;
            while (i9 < length) {
                int i10 = $10 + 7;
                $11 = i10 % 128;
                int i11 = i10 % i2;
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i6] = Integer.valueOf(iArr3[i9]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(i4);
                    if (objColorUtils == null) {
                        byte b = (byte) i6;
                        byte b2 = (byte) (b - 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) Color.argb(i6, i6, i6, i6), (ViewConfiguration.getTouchSlop() >> 8) + 2885, 40 - TextUtils.lastIndexOf("", '0', i6), -441159384, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE});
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
        int[] iArr6 = ColorUtilsCompanion;
        if (iArr6 != null) {
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i12 = 0;
            while (i12 < length3) {
                Object[] objArr3 = new Object[i5];
                objArr3[0] = Integer.valueOf(iArr6[i12]);
                Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 - 1);
                    iArr2 = iArr6;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), TextUtils.indexOf("", "", 0, 0) + 2885, 41 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), -441159384, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Integer.TYPE});
                } else {
                    iArr2 = iArr6;
                }
                iArr7[i12] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                i12++;
                iArr6 = iArr2;
                i5 = 1;
            }
            int i13 = $11 + 93;
            $10 = i13 % 128;
            int i14 = i13 % 2;
            iArr6 = iArr7;
        }
        System.arraycopy(iArr6, 0, iArr5, 0, length2);
        iCustomTabsCallback.ColorUtilsCompanion = 0;
        int i15 = $10 + 41;
        $11 = i15 % 128;
        int i16 = i15 % 2;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            int i17 = $10 + 111;
            $11 = i17 % 128;
            int i18 = i17 % 2;
            cArr[0] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            int i19 = 0;
            for (int i20 = 16; i19 < i20; i20 = 16) {
                int i21 = $10 + 81;
                $11 = i21 % 128;
                if (i21 % 2 == 0) {
                    iCustomTabsCallback.FlutterError ^= iArr5[i19];
                    Object[] objArr4 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1963206936);
                    if (objColorUtils3 == null) {
                        byte b5 = (byte) 0;
                        byte b6 = (byte) (b5 - 1);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.myTid() >> 22), ExpandableListView.getPackedPositionChild(0L) + 3548, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 21, -1900563236, false, $$e(b5, b6, (byte) (-b6)), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                    iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                    iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
                    i19 += 90;
                } else {
                    iCustomTabsCallback.FlutterError ^= iArr5[i19];
                    Object[] objArr5 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(1963206936);
                    if (objColorUtils4 == null) {
                        byte b7 = (byte) 0;
                        byte b8 = (byte) (b7 - 1);
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Drawable.resolveOpacity(0, 0), 3547 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), ((Process.getThreadPriority(0) + 20) >> 6) + 21, -1900563236, false, $$e(b7, b8, (byte) (-b8)), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                    iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                    iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue2;
                    i19++;
                }
            }
            int i22 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i22;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr5[16];
            iCustomTabsCallback.FlutterError ^= iArr5[17];
            int i23 = iCustomTabsCallback.FlutterError;
            int i24 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            Object[] objArr6 = {iCustomTabsCallback, iCustomTabsCallback};
            Object objColorUtils5 = ICustomTabsService.ColorUtils(-1478229478);
            if (objColorUtils5 == null) {
                objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), 132 - KeyEvent.getDeadChar(0, 0), (ViewConfiguration.getTapTimeout() >> 16) + 24, 1549246430, false, "n", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils5).invoke(null, objArr6);
            int i25 = $10 + 67;
            $11 = i25 % 128;
            int i26 = i25 % 2;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) throws Throwable {
        Bundle bundle;
        Object[] objArr2;
        char c;
        Object[] objArr3;
        Bundle extras;
        String string;
        NotificationIntentActivity notificationIntentActivity = (NotificationIntentActivity) objArr[0];
        Bundle bundle2 = (Bundle) objArr[1];
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        String str = "";
        if (objColorUtils == null) {
            char c2 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 873;
            int iKeyCodeFromString = 35 - KeyEvent.keyCodeFromString("");
            byte[] bArr = $$a;
            Object[] objArr4 = new Object[1];
            a((byte) (-bArr[18]), (byte) (-bArr[23]), bArr[15], objArr4);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, bitsPerPixel, iKeyCodeFromString, 573025130, false, (String) objArr4[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr5 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, new int[]{1487251820, 1984588507, -951042004, 679648274, 37091477, 237251593, 562661488, 1756524289, 2010400130, -700284638, 511602767, -1350628338}, objArr5);
        Class<?> cls = Class.forName((String) objArr5[0]);
        Object[] objArr6 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_sym_shortcut_label).substring(0, 4).codePointAt(2) - 94, new int[]{2123104396, 1380050452, -850576457, 1857847191, 233280067, 1324478116, -2066943450, 492957342}, objArr6);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr6[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char trimmedLength = (char) TextUtils.getTrimmedLength("");
            int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 872;
            int iAxisFromString = 34 - MotionEvent.axisFromString("");
            byte b = $$a[15];
            byte b2 = b;
            bundle = bundle2;
            Object[] objArr7 = new Object[1];
            a(b, b2, (byte) (b2 | 8), objArr7);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, scrollBarFadeDuration, iAxisFromString, -1719256914, false, (String) objArr7[0], null);
        } else {
            bundle = bundle2;
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i2 = FlutterError + 15;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                int scrollBarSize = 872 - (ViewConfiguration.getScrollBarSize() >> 8);
                int defaultSize = View.getDefaultSize(0, 0) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr8 = new Object[1];
                a(bArr2[8], (byte) (-bArr2[18]), (byte) (-bArr2[34]), objArr8);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, scrollBarSize, defaultSize, 1224434860, false, (String) objArr8[0], null);
            }
            Object[] objArr9 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr9[2])[0];
            int i5 = ((int[]) objArr9[3])[0];
            String[] strArr = (String[]) objArr9[1];
            int i6 = ~((~Process.myTid()) | 58143510);
            int i7 = ((((34996496 | i6) * (-374)) + 1292329504) + ((i6 | 23147014) * 374)) - 1778480169;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr2[0])[0] = i9 ^ (i9 << 5);
            int i10 = FlutterError + 93;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            c = 3;
        } else {
            Object[] objArr10 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.biometric_prompt_message).substring(0, 4).length() + 12, new int[]{-1768448049, 857167546, 1107132242, 1098422147, 1469176025, -1784884152, -1347643213, 2140082770}, objArr10);
            Class<?> cls2 = Class.forName((String) objArr10[0]);
            Object[] objArr11 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_collapse_description).substring(4, 5).codePointAt(0) - 81, new int[]{2091557424, -1517157175, 228955374, 1897711056, 1416963384, -392475921, 1637053211, -1802429695}, objArr11);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr11[0], Object.class).invoke(null, notificationIntentActivity)).intValue();
            try {
                Object[] objArr12 = {347708536};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0)), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1187, 33 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr13 = {Integer.valueOf(iIntValue), 0, -1778480169, ((Constructor) objColorUtils4).newInstance(objArr12), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
                    int keyRepeatDelay = 872 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    int iIndexOf = 35 - TextUtils.indexOf("", "", 0);
                    byte[] bArr3 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr3[8], (byte) (-bArr3[18]), (byte) (-bArr3[34]), objArr14);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, keyRepeatDelay, iIndexOf, -905420359, false, (String) objArr14[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 1090 - Drawable.resolveOpacity(0, 0), TextUtils.getOffsetBefore("", 0) + 52), Boolean.TYPE});
                }
                objArr2 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr13);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char bitsPerPixel2 = (char) (ImageFormat.getBitsPerPixel(0) + 1);
                    int scrollBarFadeDuration2 = 872 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr15 = new Object[1];
                    a(bArr4[8], (byte) (-bArr4[18]), (byte) (-bArr4[34]), objArr15);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel2, scrollBarFadeDuration2, maximumFlingVelocity, 1224434860, false, (String) objArr15[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr2);
                try {
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.zxing_msg_camera_framework_bug).substring(18, 19).codePointAt(0) - 10, new int[]{1487251820, 1984588507, -951042004, 679648274, 37091477, 237251593, 562661488, 1756524289, 2010400130, -700284638, 511602767, -1350628338}, objArr16);
                    Class<?> cls3 = Class.forName((String) objArr16[0]);
                    Object[] objArr17 = new Object[1];
                    b((ViewConfiguration.getLongPressTimeout() >> 16) + 15, new int[]{2123104396, 1380050452, -850576457, 1857847191, 233280067, 1324478116, -2066943450, 492957342}, objArr17);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr17[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char maximumFlingVelocity2 = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        int iIndexOf2 = TextUtils.indexOf("", "", 0) + 872;
                        int keyRepeatDelay2 = 35 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                        byte b3 = $$a[15];
                        byte b4 = b3;
                        Object[] objArr18 = new Object[1];
                        a(b3, b4, (byte) (b4 | 8), objArr18);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(maximumFlingVelocity2, iIndexOf2, keyRepeatDelay2, -1719256914, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c3 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        int i12 = 871 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                        int absoluteGravity = 35 - Gravity.getAbsoluteGravity(0, 0);
                        byte[] bArr5 = $$a;
                        Object[] objArr19 = new Object[1];
                        a((byte) (-bArr5[18]), (byte) (-bArr5[23]), bArr5[15], objArr19);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c3, i12, absoluteGravity, 573025130, false, (String) objArr19[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    c = 3;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        int i13 = ((int[]) objArr2[c])[0];
        int i14 = ((int[]) objArr2[2])[0];
        if (i14 == i13) {
            int i15 = IsEnabledMessage + 87;
            FlutterError = i15 % 128;
            int i16 = i15 % 2;
            objArr3 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i17 = ((int[]) objArr2[0])[0];
            int i18 = ((int[]) objArr2[2])[0];
            int i19 = ((int[]) objArr2[3])[0];
            String[] strArr2 = (String[]) objArr2[1];
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i20 = 350416876 + (((~((-622831277) | iElapsedRealtime)) | 538879012 | (~(532759256 | iElapsedRealtime))) * (-754));
            int i21 = ~((-538879013) | iElapsedRealtime);
            int i22 = ~iElapsedRealtime;
            int i23 = i17 + i20 + ((i21 | (~(1071638268 | i22))) * (-754)) + ((i22 | (-622831277)) * 754);
            int i24 = (i23 << 13) ^ i23;
            int i25 = i24 ^ (i24 >>> 17);
            ((int[]) objArr3[0])[0] = i25 ^ (i25 << 5);
            int i26 = FlutterError + 97;
            IsEnabledMessage = i26 % 128;
            if (i26 % 2 == 0) {
                int i27 = 3 % 4;
            }
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr2[1];
            if (strArr3 != null) {
                int i28 = IsEnabledMessage + 43;
                FlutterError = i28 % 128;
                for (int i29 = i28 % 2 != 0 ? 1 : 0; i29 < strArr3.length; i29++) {
                    arrayList.add(strArr3[i29]);
                }
            }
            Toast.makeText((Context) null, i14 / (((i14 - 1) * i14) % 2), 0).show();
            objArr3 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i30 = ((int[]) objArr2[0])[0];
            int i31 = ((int[]) objArr2[2])[0];
            int i32 = ((int[]) objArr2[3])[0];
            String[] strArr4 = (String[]) objArr2[1];
            int iElapsedRealtime2 = (int) SystemClock.elapsedRealtime();
            int i33 = ~iElapsedRealtime2;
            int i34 = ~((-224219558) | i33);
            int i35 = ~((-931370976) | iElapsedRealtime2);
            int i36 = i30 + (-1884001784) + ((i34 | i35) * 1150) + (((~(931370975 | i33)) | i35) * (-575)) + (((~(iElapsedRealtime2 | (-224219558))) | (~(i33 | 224219557))) * 575);
            int i37 = (i36 << 13) ^ i36;
            int i38 = i37 ^ (i37 >>> 17);
            ((int[]) objArr3[0])[0] = i38 ^ (i38 << 5);
            int i39 = IsEnabledMessage + 23;
            FlutterError = i39 % 128;
            int i40 = i39 % 2;
        }
        super.onCreate(bundle);
        notificationIntentActivity.setContentView(br.com.xp.push.R.layout.ColorUtilsCompanion);
        Intent intent = notificationIntentActivity.getIntent();
        if (intent != null && (extras = intent.getExtras()) != null && (string = extras.getString("customerId")) != null) {
            str = string;
        }
        int i41 = ((int[]) objArr3[0])[0];
        int i42 = i41 * i41;
        int i43 = -(1830609428 * i41);
        int i44 = (i42 & i43) + (i42 | i43);
        int i45 = -(i41 * 1910908208);
        int i46 = ((i44 | i45) << 1) - (i45 ^ i44);
        int i47 = ((i46 | 1760768644) << 1) - (1760768644 ^ i46);
        int i48 = i47 >> 21;
        int i49 = (((i48 & (-4095)) + (i48 | (-4095))) / 2048) + 1;
        int i50 = (i47 & i49) + (i49 | i47);
        int i51 = i47 >> 17;
        int i52 = (((-65535) & i51) + (i51 | (-65535))) / 32768;
        int i53 = -(i50 ^ (((i52 | 1) << 1) - (i52 ^ 1)));
        int i54 = (i53 & 1) + (i53 | 1);
        int i55 = i54 >> 15;
        int i56 = ((((-262143) | i55) << 1) - (i55 ^ (-262143))) / 131072;
        int i57 = ((i56 | 1) << 1) - (i56 ^ 1);
        StringBuilder sb = new StringBuilder("28/31/5/10/7/Há uma nova aprovação pendente na conta XP ".substring(2054 / (((-(((i57 | 1) << 1) - (i57 ^ 1))) & i54) * 158)));
        sb.append(str);
        sb.append(". Deseja realizar o login neste usuário?");
        notificationIntentActivity.IsEnabledMessage(sb.toString());
        return null;
    }

    private static final void IsEnabledMessageCompanion(NotificationIntentActivity notificationIntentActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(notificationIntentActivity, "");
        notificationIntentActivity.ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 77;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final void FlutterError(NotificationIntentActivity notificationIntentActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(notificationIntentActivity, "");
        notificationIntentActivity.getNotificationCache().IsEnabledMessageCompanion();
        notificationIntentActivity.finish();
        int i4 = FlutterError + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Nova aprovação").setMessage(p0).setPositiveButton("Sim", new DialogInterface.OnClickListener() { // from class: br.com.xp.push.approvals.presentation.NotificationIntentActivity$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 93;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                NotificationIntentActivity.m350$r8$lambda$CJktd5DqXolS9g9FlRcb87ShKo(this.ColorUtils, dialogInterface, i2);
                int i6 = FlutterError + 23;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    throw null;
                }
            }
        }).setNegativeButton("Não", new DialogInterface.OnClickListener() { // from class: br.com.xp.push.approvals.presentation.NotificationIntentActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 91;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                NotificationIntentActivity.$r8$lambda$4UiJDdRmolwiqweLFnYxViD9uwE(this.IsEnabledMessageCompanion, dialogInterface, i2);
                int i6 = ColorUtilsCompanion + 87;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
        }).create();
        builder.show();
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        Intent intentFlutterError = DeeplinkExtensionsKt.FlutterError(StringExtensionsKt.IsEnabledMessage(FlutterDeeplinkHandlerImpl.SPLASH_DEEP_LINK), (Function1<? super Intent, Unit>) new Function1() { // from class: br.com.xp.push.approvals.presentation.NotificationIntentActivity$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$ffiWt_1zFHqKbETUxOmfxidNpoY = NotificationIntentActivity.$r8$lambda$ffiWt_1zFHqKbETUxOmfxidNpoY((Intent) obj);
                int i5 = ColorUtilsCompanion + 25;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unit$r8$lambda$ffiWt_1zFHqKbETUxOmfxidNpoY;
            }
        });
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentFlutterError, application);
        int i2 = FlutterError + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessageCompanion(Intent intent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(intent, "");
            intent.addFlags(268435456);
            intent.addFlags(32768);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(intent, "");
        intent.addFlags(268435456);
        intent.addFlags(32768);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessage + 59;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    @Override // dagger.android.DaggerActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c2 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            int i2 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 872;
            int offsetBefore = TextUtils.getOffsetBefore("", 0) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[18]), (byte) (-bArr[23]), bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, i2, offsetBefore, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(TextUtils.indexOf("", "", 0, 0) + 22, new int[]{1487251820, 1984588507, -951042004, 679648274, 37091477, 237251593, 562661488, 1756524289, 2010400130, -700284638, 511602767, -1350628338}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(14 - TextUtils.lastIndexOf("", '0'), new int[]{2123104396, 1380050452, -850576457, 1857847191, 233280067, 1324478116, -2066943450, 492957342}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c3 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            int iIndexOf = TextUtils.indexOf("", "", 0, 0) + 872;
            int iIndexOf2 = 34 - TextUtils.indexOf((CharSequence) "", '0', 0);
            byte b = $$a[15];
            byte b2 = b;
            Object[] objArr5 = new Object[1];
            a(b, b2, (byte) (b2 | 8), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c3, iIndexOf, iIndexOf2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cAlpha = (char) Color.alpha(0);
                int absoluteGravity = 872 - Gravity.getAbsoluteGravity(0, 0);
                int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[8], (byte) (-bArr2[18]), (byte) (-bArr2[34]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, absoluteGravity, packedPositionType, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i5 = (~((-795861436) | iFreeMemory)) | 90243465;
            int i6 = ~((~iFreeMemory) | 1065347067);
            int i7 = ((620346122 + ((i5 | i6) * (-470))) + (((~(iFreeMemory | (-705617971))) | i6) * 470)) - 1372773481;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2, new int[]{-1768448049, 857167546, 1107132242, 1098422147, 1469176025, -1784884152, -1347643213, 2140082770}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 16, new int[]{2091557424, -1517157175, 228955374, 1897711056, 1416963384, -392475921, 1637053211, -1802429695}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-873776541};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), View.MeasureSpec.makeMeasureSpec(0, 0) + 1188, View.MeasureSpec.getMode(0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1372773481, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                    int iAlpha = 872 - Color.alpha(0);
                    int i10 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 34;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[8], (byte) (-bArr3[18]), (byte) (-bArr3[34]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, iAlpha, i10, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), 1090 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 872;
                    int i11 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[8], (byte) (-bArr4[18]), (byte) (-bArr4[34]), objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, maximumFlingVelocity, i11, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((ViewConfiguration.getScrollBarSize() >> 8) + 22, new int[]{1487251820, 1984588507, -951042004, 679648274, 37091477, 237251593, 562661488, 1756524289, 2010400130, -700284638, 511602767, -1350628338}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(Color.argb(0, 0, 0, 0) + 15, new int[]{2123104396, 1380050452, -850576457, 1857847191, 233280067, 1324478116, -2066943450, 492957342}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                        int i12 = 873 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                        int scrollBarFadeDuration2 = 35 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        byte b3 = $$a[15];
                        byte b4 = b3;
                        Object[] objArr16 = new Object[1];
                        a(b3, b4, (byte) (b4 | 8), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, i12, scrollBarFadeDuration2, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char absoluteGravity2 = (char) Gravity.getAbsoluteGravity(0, 0);
                        int i13 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 871;
                        int iIndexOf3 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 36;
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr5[18]), (byte) (-bArr5[23]), bArr5[15], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity2, i13, iIndexOf3, 573025130, false, (String) objArr17[0], null);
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
        int i14 = ((int[]) objArr[c])[0];
        int i15 = ((int[]) objArr[2])[0];
        if (i15 != i14) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i16 = IsEnabledMessage + 63;
                FlutterError = i16 % 128;
                for (int i17 = i16 % 2 != 0 ? 1 : 0; i17 < strArr2.length; i17++) {
                    int i18 = IsEnabledMessage + 103;
                    FlutterError = i18 % 128;
                    int i19 = i18 % 2;
                    arrayList.add(strArr2[i17]);
                }
            }
            Toast.makeText((Context) null, i15 / (((i15 - 1) * i15) % 2), 0).show();
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i20 = ((int[]) objArr[0])[0];
            int i21 = ((int[]) objArr[2])[0];
            int i22 = ((int[]) objArr[3])[0];
            String[] strArr3 = (String[]) objArr[1];
            int i23 = ~((int) Runtime.getRuntime().totalMemory());
            int i24 = i20 + (-880931297) + (((~((-479988387) | i23)) | (-675602147)) * (-983)) + (((~(i23 | (-675602147))) | 541119552) * 983);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr18[0])[0] = i26 ^ (i26 << 5);
            return;
        }
        int i27 = FlutterError + 49;
        IsEnabledMessage = i27 % 128;
        int i28 = i27 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i29 = ((int[]) objArr[0])[0];
        int i30 = ((int[]) objArr[2])[0];
        int i31 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iMyPid = Process.myPid();
        int i32 = i29 + 251074996 + ((~((~iMyPid) | 1065253115)) * PaymentManager.ERROR_SPAY_RESET) + ((526547099 | iMyPid) * 116) + (((~(iMyPid | (-629043434))) | 90337417) * 116);
        int i33 = (i32 << 13) ^ i32;
        int i34 = i33 ^ (i33 >>> 17);
        ((int[]) objArr19[0])[0] = i34 ^ (i34 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        NotificationIntentActivity notificationIntentActivity = (NotificationIntentActivity) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = IsEnabledMessage + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 28 / 0;
        }
        return null;
    }

    static void IsEnabledMessageCompanion() {
        ColorUtilsCompanion = new int[]{-59066528, 982995503, -673013328, -1511512220, -1423303632, 1690020509, 917326677, 194382301, -1438745871, -2000944191, -1365550222, -1575786544, 590862439, -144591624, 844060976, 872385087, -1993538911, 1200466338};
    }

    @Override // dagger.android.DaggerActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = FlutterError + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 20 / 0;
        }
    }

    @Override // dagger.android.DaggerActivity, android.app.Activity
    public final void onResume() {
        int iColorUtils = AesGcmHkdfStreamingKeyManager$$ExternalSyntheticLambda4.ColorUtils();
        IsEnabledMessage(-1335955726, 1335955727, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) + 1784876900, (-562025690) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion, Kangaroo.FlutterError(), iColorUtils, new Object[]{this});
    }

    @Override // dagger.android.DaggerActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = FlutterError + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setNotificationCache(NotificationCache notificationCache) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(notificationCache, "");
        this.notificationCache = notificationCache;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // dagger.android.DaggerActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int iFlutterError = Kangaroo.FlutterError();
        IsEnabledMessage(1355135986, -1355135986, AesGcmHkdfStreamingKeyManager$$ExternalSyntheticLambda4.ColorUtils(), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1314375778, Kangaroo.FlutterError(), iFlutterError, new Object[]{this, p0});
    }

    static {
        IsEnabledMessageCompanion = 1;
        IsEnabledMessageCompanion();
        INSTANCE = new Companion(null);
        int i = ColorUtils + 121;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$ffiWt_1zFHqKbETUxOmfxidNpoY(Intent intent) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(intent);
        int i4 = FlutterError + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$CJktd5DqXol-S9g9FlRcb87ShKo */
    public static /* synthetic */ void m350$r8$lambda$CJktd5DqXolS9g9FlRcb87ShKo(NotificationIntentActivity notificationIntentActivity, DialogInterface dialogInterface, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion(notificationIntentActivity);
        int i5 = FlutterError + 5;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void $r8$lambda$4UiJDdRmolwiqweLFnYxViD9uwE(NotificationIntentActivity notificationIntentActivity, DialogInterface dialogInterface, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 111;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        FlutterError(notificationIntentActivity);
        if (i4 != 0) {
            int i5 = 61 / 0;
        }
        int i6 = FlutterError + 35;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 8 / 0;
        }
    }
}
