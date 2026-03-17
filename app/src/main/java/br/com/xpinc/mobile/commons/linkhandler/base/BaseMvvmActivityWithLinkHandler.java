package br.com.xpinc.mobile.commons.linkhandler.base;

import android.content.Context;
import android.content.Intent;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandler;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/commons/linkhandler/base/BaseMvvmActivityWithLinkHandler;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "onNewIntent", "(Landroid/content/Intent;)V", "Lbr/com/xpinc/mobile/commons/linkhandler/domain/LinkHandler;", "linkHandler", "Lbr/com/xpinc/mobile/commons/linkhandler/domain/LinkHandler;", "getLinkHandler", "()Lbr/com/xpinc/mobile/commons/linkhandler/domain/LinkHandler;", "setLinkHandler", "(Lbr/com/xpinc/mobile/commons/linkhandler/domain/LinkHandler;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseMvvmActivityWithLinkHandler extends BaseMvvmActivity {

    @Inject
    public LinkHandler linkHandler;
    private static final byte[] $$j = {43, -54, 33, -4};
    private static final int $$k = 107;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {107, 66, -42, 41, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$e = 132;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int[] IsEnabledMessageCompanion = {-1986762452, 1790584666, -1667624020, -1424012298, 781554215, -1853278442, 9736489, 1501598166, -305329175, -736700059, 866407627, 715842918, 636957428, 355933769, 1466463571, -1486808846, -707587016, 858596201};

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$l(short r6, byte r7, byte r8) {
        /*
            int r8 = r8 * 2
            int r0 = 1 - r8
            int r6 = r6 * 8
            int r6 = r6 + 103
            int r7 = r7 + 4
            byte[] r1 = br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler.$$j
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L17
            r3 = r7
            r6 = r8
            r4 = r2
            goto L2c
        L17:
            r3 = r2
        L18:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L27:
            r3 = r1[r7]
            r5 = r3
            r3 = r7
            r7 = r5
        L2c:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler.$$l(short, byte, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(short r5, int r6, int r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = 36 - r7
            int r0 = 25 - r5
            int r6 = r6 * 3
            int r6 = 73 - r6
            byte[] r1 = br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler.$$d
            byte[] r0 = new byte[r0]
            int r5 = 24 - r5
            r2 = 0
            if (r1 != 0) goto L16
            r4 = r5
            r3 = r2
            goto L2a
        L16:
            r3 = r2
        L17:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L26:
            int r3 = r3 + 1
            r4 = r1[r7]
        L2a:
            int r4 = -r4
            int r6 = r6 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler.c(short, int, int, java.lang.Object[]):void");
    }

    public final LinkHandler getLinkHandler() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        LinkHandler linkHandler = this.linkHandler;
        Object obj = null;
        if (linkHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 95;
        int i6 = i5 % 128;
        ColorUtilsCompanion = i6;
        if (i5 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i7 = i6 + 79;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            return linkHandler;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        getLinkHandler().FlutterError(this);
        int i4 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onNewIntent(p0);
        getLinkHandler().FlutterError(this);
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
    }

    private static void d(int i, int[] iArr, Object[] objArr) throws Throwable {
        int length;
        int[] iArr2;
        int[] iArr3;
        int i2 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr4 = IsEnabledMessageCompanion;
        int i3 = 503835884;
        int i4 = 1;
        int i5 = 0;
        if (iArr4 != null) {
            int i6 = $10 + 53;
            $11 = i6 % 128;
            int i7 = i6 % 2;
            int length2 = iArr4.length;
            int[] iArr5 = new int[length2];
            int i8 = 0;
            while (i8 < length2) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i5] = Integer.valueOf(iArr4[i8]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(i3);
                    if (objColorUtils == null) {
                        byte b = (byte) i5;
                        byte b2 = (byte) (b - 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) Gravity.getAbsoluteGravity(i5, i5), (ViewConfiguration.getEdgeSlop() >> 16) + 2885, TextUtils.getOffsetBefore("", i5) + 41, -441159384, false, $$l(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE});
                    }
                    iArr5[i8] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    i8++;
                    int i9 = $10 + 27;
                    $11 = i9 % 128;
                    int i10 = i9 % 2;
                    i3 = 503835884;
                    i5 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr4 = iArr5;
        }
        int length3 = iArr4.length;
        int[] iArr6 = new int[length3];
        int[] iArr7 = IsEnabledMessageCompanion;
        char c = '0';
        if (iArr7 != null) {
            int i11 = $11 + 27;
            $10 = i11 % 128;
            if (i11 % 2 != 0) {
                length = iArr7.length;
                iArr2 = new int[length];
            } else {
                length = iArr7.length;
                iArr2 = new int[length];
            }
            int i12 = 0;
            while (i12 < length) {
                Object[] objArr3 = new Object[i4];
                objArr3[0] = Integer.valueOf(iArr7[i12]);
                Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 - 1);
                    iArr3 = iArr7;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSize(0, 0), TextUtils.lastIndexOf("", c, 0, 0) + 2886, View.combineMeasuredStates(0, 0) + 41, -441159384, false, $$l(b3, b4, (byte) (b4 + 1)), new Class[]{Integer.TYPE});
                } else {
                    iArr3 = iArr7;
                }
                iArr2[i12] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                i12++;
                iArr7 = iArr3;
                c = '0';
                i4 = 1;
            }
            iArr7 = iArr2;
        }
        char c2 = 0;
        System.arraycopy(iArr7, 0, iArr6, 0, length3);
        iCustomTabsCallback.ColorUtilsCompanion = 0;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            cArr[c2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr6);
            int i13 = 0;
            for (int i14 = 16; i13 < i14; i14 = 16) {
                int i15 = $10 + 95;
                $11 = i15 % 128;
                if (i15 % 2 == 0) {
                    iCustomTabsCallback.FlutterError ^= iArr6[i13];
                    Object[] objArr4 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1963206936);
                    if (objColorUtils3 == null) {
                        char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        int i16 = 3548 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                        int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 21;
                        byte b5 = (byte) ($$k & 5);
                        byte b6 = (byte) (-b5);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, i16, packedPositionType, -1900563236, false, $$l(b5, b6, (byte) (b6 + 1)), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                    }
                    int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                    iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                    iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
                    i13 += 88;
                } else {
                    iCustomTabsCallback.FlutterError ^= iArr6[i13];
                    Object[] objArr5 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(1963206936);
                    if (objColorUtils4 == null) {
                        char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                        int trimmedLength = TextUtils.getTrimmedLength("") + 3547;
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0, 0) + 22;
                        byte b7 = (byte) ($$k & 5);
                        byte b8 = (byte) (-b7);
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, trimmedLength, iLastIndexOf, -1900563236, false, $$l(b7, b8, (byte) (b8 + 1)), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                    }
                    int iIntValue2 = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                    iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                    iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue2;
                    i13++;
                }
            }
            int i17 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i17;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr6[16];
            iCustomTabsCallback.FlutterError ^= iArr6[17];
            int i18 = iCustomTabsCallback.FlutterError;
            int i19 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr6);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            Object[] objArr6 = {iCustomTabsCallback, iCustomTabsCallback};
            Object objColorUtils5 = ICustomTabsService.ColorUtils(-1478229478);
            if (objColorUtils5 == null) {
                objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.makeMeasureSpec(0, 0), View.getDefaultSize(0, 0) + 132, 24 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1549246430, false, "n", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils5).invoke(null, objArr6);
            int i20 = $10 + 89;
            $11 = i20 % 128;
            int i21 = i20 % 2;
            c2 = 0;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i4 = 0;
        if (objColorUtils == null) {
            char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
            int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 872;
            int iIndexOf = 35 - TextUtils.indexOf("", "", 0, 0);
            byte b = $$d[15];
            Object[] objArr2 = new Object[1];
            c(b, b, r2[34], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, pressedStateDuration, iIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.zxing_msg_default_status).substring(1, 2).length() + 21, new int[]{-1673625853, 1354528363, 785744744, -1334815107, -847960274, -674089903, -1842736222, -1897087339, 375119837, -1774962890, 1778234496, -524572055}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.close_drawer).substring(15, 16).codePointAt(0) - 95, new int[]{-139748051, 2121599514, -930350652, -885353815, 2145143581, 739319090, 2136170764, 978840190}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
            int i5 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
            int keyRepeatDelay2 = 35 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
            byte[] bArr = $$d;
            Object[] objArr5 = new Object[1];
            c(bArr[23], bArr[18], bArr[29], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i5, keyRepeatDelay2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                int defaultSize = 872 - View.getDefaultSize(0, 0);
                int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 35;
                byte[] bArr2 = $$d;
                Object[] objArr6 = new Object[1];
                c(bArr2[7], bArr2[11], bArr2[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, defaultSize, tapTimeout, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i8 = 1584232308 + (((~((~iIdentityHashCode) | (-676880417))) | (~(1054861566 | iIdentityHashCode))) * (-302)) + ((~((-676880417) | iIdentityHashCode)) * SpaySdk.ERROR_SPAY_FMM_LOCK) + (((~(iIdentityHashCode | 377981150)) | 277252184) * 302) + 869852283;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_fingerprint_label).substring(0, 2).codePointAt(1) - 99, new int[]{1180444874, 1019904019, -1886116495, -483785540, -1282357513, -953294189, 1219758953, 2009182112}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            d((ViewConfiguration.getLongPressTimeout() >> 16) + 16, new int[]{-145399694, -1673951997, 1254606107, 951993612, 300701861, 1351760453, 1825021466, 1498438261}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1214948439};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 1188 - (ViewConfiguration.getJumpTapTimeout() >> 16), 32 - TextUtils.lastIndexOf("", '0'), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 869852283, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c = (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
                    int deadChar2 = KeyEvent.getDeadChar(0, 0) + 872;
                    int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 35;
                    byte[] bArr3 = $$d;
                    Object[] objArr12 = new Object[1];
                    c(bArr3[7], bArr3[11], bArr3[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c, deadChar2, absoluteGravity, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - ImageFormat.getBitsPerPixel(0)), 1091 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c2 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    int keyRepeatDelay3 = 872 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    int iResolveSizeAndState = 35 - View.resolveSizeAndState(0, 0, 0);
                    byte[] bArr4 = $$d;
                    Object[] objArr13 = new Object[1];
                    c(bArr4[7], bArr4[11], bArr4[15], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c2, keyRepeatDelay3, iResolveSizeAndState, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.expand_button_title).substring(0, 1).codePointAt(0) - 43, new int[]{-1673625853, 1354528363, 785744744, -1334815107, -847960274, -674089903, -1842736222, -1897087339, 375119837, -1774962890, 1778234496, -524572055}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    d(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_time_picker_minute_selection).substring(0, 5).length() + 10, new int[]{-139748051, 2121599514, -930350652, -885353815, 2145143581, 739319090, 2136170764, 978840190}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                        int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 872;
                        int iIndexOf2 = 35 - TextUtils.indexOf("", "", 0);
                        byte[] bArr5 = $$d;
                        Object[] objArr16 = new Object[1];
                        c(bArr5[23], bArr5[18], bArr5[29], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(mirror, iKeyCodeFromString, iIndexOf2, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char offsetAfter = (char) TextUtils.getOffsetAfter("", 0);
                        int i11 = 873 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 35;
                        byte b2 = $$d[15];
                        Object[] objArr17 = new Object[1];
                        c(b2, b2, r2[34], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(offsetAfter, i11, iMakeMeasureSpec, 573025130, false, (String) objArr17[0], null);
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
        int i12 = ((int[]) objArr[3])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 == i12) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i14 = ((int[]) objArr[0])[0];
            int i15 = ((int[]) objArr[2])[0];
            int i16 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i17 = i14 + 238149607 + (((~(iIdentityHashCode2 | 935181424)) | 220409108) * 191) + (((~((~iIdentityHashCode2) | 935181424)) | 134349060) * 191);
            int i18 = (i17 << 13) ^ i17;
            int i19 = i18 ^ (i18 >>> 17);
            ((int[]) objArr18[0])[0] = i19 ^ (i19 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i20 = IsEnabledMessage + 81;
            ColorUtilsCompanion = i20 % 128;
            while (true) {
                int i21 = i20 % 2;
                if (i4 >= strArr3.length) {
                    break;
                }
                int i22 = IsEnabledMessage + 25;
                ColorUtilsCompanion = i22 % 128;
                int i23 = i22 % 2;
                arrayList.add(strArr3[i4]);
                i4++;
                i20 = IsEnabledMessage + 77;
                ColorUtilsCompanion = i20 % 128;
            }
        }
        throw new RuntimeException(String.valueOf(i13));
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
        }
    }

    public final void setLinkHandler(LinkHandler linkHandler) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(linkHandler, "");
        this.linkHandler = linkHandler;
        int i4 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
    }
}
