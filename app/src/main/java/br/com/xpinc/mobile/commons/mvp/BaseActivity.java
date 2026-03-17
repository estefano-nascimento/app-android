package br.com.xpinc.mobile.commons.mvp;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.widget.ExpandableListView;
import android.widget.Toast;
import android.widget.ViewFlipper;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import br.com.oiti.certiface.FaceCaptchaPresenter$generateChallenge$2;
import br.com.xpinc.mobile.commons.adobe.IAdobe;
import br.com.xpinc.mobile.commons.security.screencaching.domain.SecurityScreenCachingConfig;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.qualtrics.digital.u;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import dagger.android.support.DaggerAppCompatActivity;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import o.ICustomTabsService;
import o.ToggleMessage;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Usar arquitetura MVVM")
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00013B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\fR\"\u0010!\u001a\u00020 8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0018\u0010\u0012\u001a\u0004\u0018\u00010.8\u0004@\u0004X\u0085\f¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u00100R\u0014\u0010\u001f\u001a\u0002018\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\b\u0012\u00102"}, d2 = {"Lbr/com/xpinc/mobile/commons/mvp/BaseActivity;", "Lbr/com/xpinc/mobile/commons/mvp/BaseMvpView;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "onNewIntent", "(Landroid/content/Intent;)V", "Landroidx/appcompat/widget/Toolbar;", "setSupportActionBar", "(Landroidx/appcompat/widget/Toolbar;)V", "", "p1", "IsEnabledMessageCompanion", "(Landroidx/appcompat/widget/Toolbar;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "ColorUtils", "IsEnabledMessage", "ColorUtilsCompanion", "onWindowFocusChanged", "(Z)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "securityScreenCachingConfig", "Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "getSecurityScreenCachingConfig", "()Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;", "setSecurityScreenCachingConfig", "(Lbr/com/xpinc/mobile/commons/security/screencaching/domain/SecurityScreenCachingConfig;)V", "Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", MessagingConstants.ContentCard.UIKeys.ADOBE, "Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", "getAdobe", "()Lbr/com/xpinc/mobile/commons/adobe/IAdobe;", "setAdobe", "(Lbr/com/xpinc/mobile/commons/adobe/IAdobe;)V", "Lbr/com/xpinc/mobile/commons/mvp/XPProgressDialogFragment;", "Lbr/com/xpinc/mobile/commons/mvp/XPProgressDialogFragment;", "Ljava/lang/String;", "Lio/reactivex/disposables/CompositeDisposable;", "Lio/reactivex/disposables/CompositeDisposable;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseActivity extends DaggerAppCompatActivity implements BaseMvpView {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static long FlutterError;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    protected XPProgressDialogFragment IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String ColorUtilsCompanion = "";

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CompositeDisposable FlutterError = new CompositeDisposable();

    @Inject
    public IAdobe adobe;

    @Inject
    public SecurityScreenCachingConfig securityScreenCachingConfig;
    private static final byte[] $$c = {97, Ascii.DC4, Ascii.DC2, -95};
    private static final int $$f = 217;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {10, 16, -20, 93, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 121;
    private static int WakelockPlusApi = 0;
    private static int ColorUtils = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(int r7, byte r8, short r9) {
        /*
            byte[] r0 = br.com.xpinc.mobile.commons.mvp.BaseActivity.$$c
            int r9 = r9 * 4
            int r9 = r9 + 109
            int r8 = r8 + 4
            int r7 = r7 * 2
            int r7 = 1 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r9
            r4 = r2
            r9 = r8
            goto L2b
        L15:
            r3 = r2
        L16:
            int r8 = r8 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r7) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r6
        L2b:
            int r8 = -r8
            int r8 = r8 + r3
            r3 = r4
            r6 = r9
            r9 = r8
            r8 = r6
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.mvp.BaseActivity.$$g(int, byte, short):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i;
        int i8 = ~(i7 | i3);
        int i9 = ~(i3 | i);
        int i10 = i7 | (~i3);
        int i11 = i9 | (~(i10 | i5));
        int i12 = (~i5) | i10;
        int i13 = i3 + i + i2 + (1134938392 * i6) + ((-1730424158) * i4);
        int i14 = i13 * i13;
        int i15 = (1345404558 * i3) + 1061748736 + ((-382549644) * i) + (1727954202 * i8) + ((-1283506547) * i11) + (1283506547 * i12) + ((-1666056192) * i2) + (1924136960 * i6) + (748945408 * i4) + (912850944 * i14);
        int i16 = (i3 * 1914917686) + 639827133 + (i * 1914918628) + (i8 * (-942)) + (i11 * (-471)) + (i12 * 471) + (i2 * 1914918157) + (i6 * (-1451741640)) + (i4 * (-1338016710)) + (i14 * (-1605042176));
        return i15 + ((i16 * i16) * (-230752256)) != 1 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    private static void a(int i, short s, byte b, Object[] objArr) {
        int i2 = 37 - (i * 3);
        byte[] bArr = $$a;
        int i3 = (b * 3) + 67;
        byte[] bArr2 = new byte[25 - s];
        int i4 = 24 - s;
        int i5 = -1;
        if (bArr == null) {
            i3 = i4 + i3;
            i2++;
        }
        while (true) {
            i5++;
            bArr2[i5] = (byte) i3;
            if (i5 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i3 += bArr[i2];
                i2++;
            }
        }
    }

    @Inject
    public BaseActivity() {
    }

    /* JADX INFO: renamed from: br.com.xpinc.mobile.commons.mvp.BaseActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/mvp/BaseActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final SecurityScreenCachingConfig getSecurityScreenCachingConfig() {
        int i = 2 % 2;
        SecurityScreenCachingConfig securityScreenCachingConfig = this.securityScreenCachingConfig;
        if (securityScreenCachingConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return securityScreenCachingConfig;
    }

    public final IAdobe getAdobe() {
        int i = 2 % 2;
        IAdobe iAdobe = this.adobe;
        if (iAdobe != null) {
            int i2 = ColorUtils + 81;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return iAdobe;
            }
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = WakelockPlusApiCompanion + 75;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        double d;
        int i2 = 2 % 2;
        ToggleMessage toggleMessage = new ToggleMessage();
        toggleMessage.IsEnabledMessage = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (true) {
            int i3 = toggleMessage.IsEnabledMessageCompanion;
            int length2 = cArr.length;
            d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (i3 >= length2) {
                break;
            }
            int i4 = $11 + 83;
            $10 = i4 % 128;
            int i5 = i4 % 2;
            int i6 = toggleMessage.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                Object objColorUtils = ICustomTabsService.ColorUtils(1141310207);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b - 1);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (ImageFormat.getBitsPerPixel(0) + 56296), 1480 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), TextUtils.lastIndexOf("", '0') + 37, -1078681797, false, $$g(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i6] = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue() ^ (FlutterError ^ (-6171705376137800136L));
                Object[] objArr3 = {toggleMessage, toggleMessage};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 - 1);
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 703 - (Process.myTid() >> 22), 35 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 15601263, false, $$g(b3, b4, (byte) (-b4)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils2).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr2 = new char[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        int i7 = $11 + 63;
        $10 = i7 % 128;
        int i8 = i7 % 2;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
            try {
                Object[] objArr4 = {toggleMessage, toggleMessage};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = (byte) (b5 - 1);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == d ? 0 : -1)), 703 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 35 - (ViewConfiguration.getScrollBarSize() >> 8), 15601263, false, $$g(b5, b6, (byte) (-b6)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        objArr[0] = new String(cArr2);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle p0) {
        Object[] objArr;
        char c;
        Object[] objArr2;
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
            int scrollDefaultDelay = 872 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
            int tapTimeout2 = 35 - (ViewConfiguration.getTapTimeout() >> 16);
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a((byte) (-bArr[34]), bArr[15], (byte) (-bArr[18]), objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, scrollDefaultDelay, tapTimeout2, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(TextUtils.indexOf("", "", 0) + 42677, new char[]{50978, 24984, 35405, 13102, 24056, 34467, 12057, 18846, 62084, 7021, 17535, 61143, 5958, 45057, 56017, 957, 44158, 54533, 32661, 38979, 49412, 27633}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 42684, new char[]{50982, 25072, 35484, 13230, 23628, 34173, 11805, 22280, 61918, 6901, 17305, 60578, 5470, 48765, 59156}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
            int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 872;
            int i4 = 36 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
            Object[] objArr6 = new Object[1];
            a(r18[22], (byte) (-$$a[23]), r18[15], objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(mirror, maxKeyCode, i4, -1719256914, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                int threadPriority = 872 - ((Process.getThreadPriority(0) + 20) >> 6);
                int iIndexOf = TextUtils.indexOf("", "") + 35;
                byte[] bArr2 = $$a;
                byte b = bArr2[15];
                byte b2 = bArr2[24];
                byte b3 = bArr2[8];
                Object[] objArr7 = new Object[1];
                a(b, b2, b3, objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, threadPriority, iIndexOf, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr8[2])[0];
            int i6 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int iNextInt = new Random().nextInt();
            int i7 = ((((-2030040819) + (((~((~iNextInt) | (-1027108526))) | 128482007) * (-235))) + (((~((-1027108526) | iNextInt)) | 128482007) * (-470))) + (((~(iNextInt | (-940573737))) | 41947218) * 235)) - 1420303046;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            c = 3;
        } else {
            Object[] objArr9 = new Object[1];
            b(TextUtils.indexOf((CharSequence) "", '0', 0) + 46620, new char[]{50985, 28985, 43779, 58739, 7937, 18856, 33664, 15760, 30716, 41374, 55838, 5139, 20084, 63592, 12892, 27835}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 26993, new char[]{50986, 44708, 5152, 64420, 24891, 51365, 48677, 9647, 35603, 29369, 55342, 20362, 13604, 40075, 525, 59787}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr11 = {1666569218};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetAfter("", 0), 1187 - ExpandableListView.getPackedPositionChild(0L), 33 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -1420303046, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    int threadPriority2 = ((Process.getThreadPriority(0) + 20) >> 6) + 872;
                    int iMyPid = 35 - (Process.myPid() >> 22);
                    byte[] bArr3 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr3[15], bArr3[24], bArr3[8], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, threadPriority2, iMyPid, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 1090 - TextUtils.getOffsetBefore("", 0), 51 - ExpandableListView.getPackedPositionChild(0L)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c2 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    int i10 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
                    int iIndexOf2 = 35 - TextUtils.indexOf("", "");
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[15], bArr4[24], bArr4[8], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c2, i10, iIndexOf2, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr15 = new Object[1];
                    b((ViewConfiguration.getTapTimeout() >> 16) + 42677, new char[]{50978, 24984, 35405, 13102, 24056, 34467, 12057, 18846, 62084, 7021, 17535, 61143, 5958, 45057, 56017, 957, 44158, 54533, 32661, 38979, 49412, 27633}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 42701, new char[]{50982, 25072, 35484, 13230, 23628, 34173, 11805, 22280, 61918, 6901, 17305, 60578, 5470, 48765, 59156}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        int touchSlop2 = (ViewConfiguration.getTouchSlop() >> 8) + 872;
                        int size = 35 - View.MeasureSpec.getSize(0);
                        Object[] objArr17 = new Object[1];
                        a(r15[22], (byte) (-$$a[23]), r15[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), touchSlop2, size, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char defaultSize = (char) View.getDefaultSize(0, 0);
                        int iIndexOf3 = 871 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                        int i11 = 35 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr5[34]), bArr5[15], (byte) (-bArr5[18]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, iIndexOf3, i11, 573025130, false, (String) objArr18[0], null);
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
        int i12 = ((int[]) objArr[c])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 == i12) {
            int i14 = WakelockPlusApiCompanion + 95;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 804872920;
            int i19 = ~length;
            int i20 = i16 + 401016420 + (((~((-453613084) | i19)) | 151065097 | (~((-701977450) | i19))) * (-1136)) + (((~((-453613084) | length)) | (~((-701977450) | length)) | (~(1004525435 | i19))) * (-568)) + (((~(length | (-151065098))) | (~(i19 | 701977449)) | (~(453613083 | i19))) * 568);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr2[0])[0] = i22 ^ (i22 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                int i23 = ColorUtils + 117;
                WakelockPlusApiCompanion = i23 % 128;
                int i24 = 2;
                int i25 = i23 % 2;
                int i26 = 0;
                while (i26 < strArr3.length) {
                    int i27 = WakelockPlusApiCompanion + 49;
                    ColorUtils = i27 % 128;
                    if (i27 % i24 != 0) {
                        arrayList.add(strArr3[i26]);
                        i26 += 23;
                    } else {
                        arrayList.add(strArr3[i26]);
                        i26++;
                    }
                    i24 = 2;
                }
            }
            Toast.makeText((Context) null, i13 / (((i13 - 1) * i13) % 2), 0).show();
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i28 = ((int[]) objArr[0])[0];
            int i29 = ((int[]) objArr[2])[0];
            int i30 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i31 = ~iIdentityHashCode;
            int i32 = (-559052588) + (((~((-608605263) | i31)) | 537007110 | (~((-546985271) | i31)) | (~(618583422 | iIdentityHashCode))) * (-84));
            int i33 = (~(iIdentityHashCode | (-546985271))) | 608605262;
            int i34 = ~(i31 | 546985270);
            int i35 = i28 + i32 + ((i33 | i34) * (-84)) + (((-618583423) | i34) * 84);
            int i36 = (i35 << 13) ^ i35;
            int i37 = i36 ^ (i36 >>> 17);
            ((int[]) objArr2[0])[0] = i37 ^ (i37 << 5);
        }
        this.IsEnabledMessageCompanion = new XPProgressDialogFragment();
        Intent intent = getIntent();
        int i38 = ((int[]) objArr2[0])[0];
        int i39 = i38 * i38;
        int i40 = -(142470298 * i38);
        int i41 = (i39 & i40) + (i39 | i40);
        int i42 = -(i38 * (-1588385332));
        int i43 = ((i41 ^ i42) + ((i42 & i41) << 1)) - (-270560297);
        int i44 = i43 >> 20;
        int i45 = (i44 - 8191) / 4096;
        int i46 = (i43 - (~(((i45 | 1) << 1) - (i45 ^ 1)))) - 1;
        int i47 = (((i44 | (-8191)) << 1) - (i44 ^ (-8191))) / 4096;
        int i48 = -(((i47 ^ 1) + ((i47 & 1) << 1)) ^ i46);
        int i49 = ((i48 | 2) << 1) - (i48 ^ 2);
        int i50 = i49 >> 18;
        int i51 = ((i50 & (-32767)) + (i50 | (-32767))) / 16384;
        int i52 = (i51 ^ 1) + ((i51 & 1) << 1);
        Intrinsics.checkNotNullExpressionValue(intent, "9;getIntent(...)".substring(2052 / (((-((i52 & 1) + (i52 | 1))) & i49) * 513)));
        ColorUtilsCompanion(intent);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onNewIntent(p0);
        ColorUtilsCompanion(p0);
        int i4 = WakelockPlusApiCompanion + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public void setSupportActionBar(Toolbar p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(p0, "");
        int i4 = WakelockPlusApiCompanion + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private void IsEnabledMessageCompanion(Toolbar p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        super.setSupportActionBar(p0);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            int i2 = WakelockPlusApiCompanion + 7;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            supportActionBar.ColorUtilsCompanion(true);
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            int i4 = WakelockPlusApiCompanion + 53;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                supportActionBar2.WakelockPlusApi();
                int i5 = 44 / 0;
            } else {
                supportActionBar2.WakelockPlusApi();
            }
        }
        int iColorUtilsCompanion = FaceCaptchaPresenter$generateChallenge$2.ColorUtilsCompanion();
        ColorUtilsCompanion(-993735690, FaceCaptchaPresenter$generateChallenge$2.ColorUtilsCompanion(), 993735691, FaceCaptchaPresenter$generateChallenge$2.ColorUtilsCompanion(), iColorUtilsCompanion, u.b.ColorUtilsCompanion(), new Object[]{this, p1});
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        BaseActivity baseActivity = (BaseActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            baseActivity.ColorUtilsCompanion = str;
            baseActivity.getSupportActionBar();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        baseActivity.ColorUtilsCompanion = str;
        ActionBar supportActionBar = baseActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.IsEnabledMessage(baseActivity.ColorUtilsCompanion);
            int i3 = ColorUtils + 77;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        return null;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() == 16908332) {
            int i2 = WakelockPlusApiCompanion + 3;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            finish();
        }
        boolean zOnOptionsItemSelected = super.onOptionsItemSelected(item);
        int i4 = WakelockPlusApiCompanion + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return zOnOptionsItemSelected;
    }

    @Override // br.com.xpinc.mobile.commons.mvp.BaseMvpView
    public void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        XPProgressDialogFragment xPProgressDialogFragment = this.IsEnabledMessageCompanion;
        if (xPProgressDialogFragment != null) {
            XPProgressDialogFragment.IsEnabledMessage(xPProgressDialogFragment, getSupportFragmentManager());
        }
        int i3 = ColorUtils + 87;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        XPProgressDialogFragment xPProgressDialogFragment = this.IsEnabledMessageCompanion;
        if (xPProgressDialogFragment != null) {
            xPProgressDialogFragment.dismissNow();
        }
        int i4 = ColorUtils + 69;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
    }

    private void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewFlipper viewFlipper = (ViewFlipper) getWindow().getDecorView().getRootView().findViewWithTag("viewFlipper");
        if (viewFlipper != null) {
            int i4 = WakelockPlusApiCompanion + 25;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            viewFlipper.setDisplayedChild(0);
        }
        int i6 = WakelockPlusApiCompanion + 57;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        BaseActivity baseActivity = (BaseActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(baseActivity, "");
            baseActivity.FlutterError();
            return null;
        }
        Intrinsics.checkNotNullParameter(baseActivity, "");
        baseActivity.FlutterError();
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onWindowFocusChanged(p0);
        SecurityScreenCachingConfig securityScreenCachingConfig = getSecurityScreenCachingConfig();
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        if (simpleName == null) {
            int i4 = ColorUtils + 37;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            simpleName = "";
        }
        securityScreenCachingConfig.ColorUtils(simpleName, p0, new Function0() { // from class: br.com.xpinc.mobile.commons.mvp.BaseActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 87;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                BaseActivity baseActivity = this.FlutterError;
                if (i8 != 0) {
                    return BaseActivity.IsEnabledMessage(baseActivity);
                }
                BaseActivity.IsEnabledMessage(baseActivity);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }, new Function0() { // from class: br.com.xpinc.mobile.commons.mvp.BaseActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 45;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    BaseActivity.ColorUtils(this.ColorUtils);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Unit unitColorUtils = BaseActivity.ColorUtils(this.ColorUtils);
                int i8 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 63 / 0;
                }
                return unitColorUtils;
            }
        });
        int i6 = ColorUtils + 15;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final Unit ColorUtilsCompanion(BaseActivity baseActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(baseActivity, "");
        Window window = baseActivity.getWindow();
        if (window != null) {
            window.setFlags(8192, 8192);
            int i4 = ColorUtils + 11;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final Unit FlutterError(BaseActivity baseActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(baseActivity, "");
        Window window = baseActivity.getWindow();
        if (window != null) {
            int i4 = WakelockPlusApiCompanion + 45;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            window.clearFlags(8192);
        }
        return Unit.INSTANCE;
    }

    private void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 111;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion(Intent p0) {
        int i = 2 % 2;
        String action = p0.getAction();
        Uri data = p0.getData();
        if (!(!Intrinsics.areEqual(action, "android.intent.action.VIEW"))) {
            int i2 = WakelockPlusApiCompanion + 5;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            if (data != null) {
                IAdobe adobe = getAdobe();
                String string = data.toString();
                Intrinsics.checkNotNullExpressionValue(string, "");
                adobe.ColorUtilsCompanion(string);
            }
        }
        int i4 = ColorUtils + 113;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            int gidForName = 871 - Process.getGidForName("");
            int i2 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 36;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[34]), bArr[15], (byte) (-bArr[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, gidForName, i2, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 42676, new char[]{50978, 24984, 35405, 13102, 24056, 34467, 12057, 18846, 62084, 7021, 17535, 61143, 5958, 45057, 56017, 957, 44158, 54533, 32661, 38979, 49412, 27633}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(42719 - (ViewConfiguration.getJumpTapTimeout() >> 16), new char[]{50982, 25072, 35484, 13230, 23628, 34173, 11805, 22280, 61918, 6901, 17305, 60578, 5470, 48765, 59156}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
            int iBlue = 872 - Color.blue(0);
            int iMyPid = 35 - (Process.myPid() >> 22);
            Object[] objArr5 = new Object[1];
            a(r16[22], (byte) (-$$a[23]), r16[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iBlue, iMyPid, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
                int deadChar = KeyEvent.getDeadChar(0, 0) + 872;
                int scrollBarSize = 35 - (ViewConfiguration.getScrollBarSize() >> 8);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[15], bArr2[24], bArr2[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, deadChar, scrollBarSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i5 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().densityDpi;
            int i6 = ~i5;
            int i7 = (-577120704) + (((~((-1134441362) | i6)) | 21149171) * 226) + (((~(i6 | (-1117520385))) | (~((-21149172) | i5)) | 4228194) * PaymentManager.ERROR_ADDRESS_UPDATED_TIME_OUT) + ((~(i5 | (-1134441362))) * 113) + 1155901434;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            int i10 = ColorUtils + 103;
            WakelockPlusApiCompanion = i10 % 128;
            int i11 = i10 % 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 46584, new char[]{50985, 28985, 43779, 58739, 7937, 18856, 33664, 15760, 30716, 41374, 55838, 5139, 20084, 63592, 12892, 27835}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 26993, new char[]{50986, 44708, 5152, 64420, 24891, 51365, 48677, 9647, 35603, 29369, 55342, 20362, 13604, 40075, 525, 59787}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {75448520};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1188, View.MeasureSpec.getSize(0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1155901434, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
                    int i12 = 872 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[15], bArr3[24], bArr3[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, i12, iKeyCodeFromString, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.resolveSize(0, 0), 1090 - Gravity.getAbsoluteGravity(0, 0), (ViewConfiguration.getPressedStateDuration() >> 16) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int gidForName2 = Process.getGidForName("") + 873;
                    int gidForName3 = Process.getGidForName("") + 36;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[15], bArr4[24], bArr4[8], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, gidForName2, gidForName3, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.use_fingerprint_or_screen_lock_label).substring(0, 2).length() + 42675, new char[]{50978, 24984, 35405, 13102, 24056, 34467, 12057, 18846, 62084, 7021, 17535, 61143, 5958, 45057, 56017, 957, 44158, 54533, 32661, 38979, 49412, 27633}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(42718 - TextUtils.indexOf((CharSequence) "", '0'), new char[]{50982, 25072, 35484, 13230, 23628, 34173, 11805, 22280, 61918, 6901, 17305, 60578, 5470, 48765, 59156}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char scrollBarSize2 = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 872;
                        int iAxisFromString = MotionEvent.axisFromString("") + 36;
                        Object[] objArr17 = new Object[1];
                        a(r4[22], (byte) (-$$a[23]), r4[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize2, touchSlop, iAxisFromString, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c2 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                        int scrollBarSize3 = 872 - (ViewConfiguration.getScrollBarSize() >> 8);
                        int longPressTimeout = 35 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr5[34]), bArr5[15], (byte) (-bArr5[18]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c2, scrollBarSize3, longPressTimeout, 573025130, false, (String) objArr18[0], null);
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
        int i13 = ((int[]) objArr[3])[0];
        int i14 = ((int[]) objArr[2])[0];
        if (i14 == i13) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i18 = i15 + (((~((~r2) | (-12588321))) * TsExtractor.TS_STREAM_TYPE_HDMV_DTS) - 857931116) + (((~(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().keyboardHidden | (-12588321))) | 68976728) * TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr19[0])[0] = i20 ^ (i20 << 5);
            int i21 = ColorUtils + 11;
            WakelockPlusApiCompanion = i21 % 128;
            int i22 = i21 % 2;
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i23 = WakelockPlusApiCompanion + 73;
            ColorUtils = i23 % 128;
            for (int i24 = i23 % 2 != 0 ? 1 : 0; i24 < strArr3.length; i24++) {
                arrayList.add(strArr3[i24]);
            }
        }
        int[] iArr = new int[i14];
        int i25 = i14 - 1;
        iArr[i25] = 1;
        Toast.makeText((Context) null, iArr[((i14 * i25) % 2) - 1], 1).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i26 = ((int[]) objArr[0])[0];
        int i27 = ((int[]) objArr[2])[0];
        int i28 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int i29 = ~((((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 1473811366) | 795614069);
        int i30 = i26 + ((705171824 | i29) * (-196)) + 1383503728 + ((i29 | 90442245) * 196);
        int i31 = (i30 << 13) ^ i30;
        int i32 = i31 ^ (i31 >>> 17);
        ((int[]) objArr20[0])[0] = i32 ^ (i32 << 5);
    }

    static void G_() {
        FlutterError = -1752347307311771269L;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ColorUtils + 95;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ColorUtils + 81;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = WakelockPlusApiCompanion + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
    }

    private void IsEnabledMessageCompanion(String p0) {
        int iColorUtilsCompanion = FaceCaptchaPresenter$generateChallenge$2.ColorUtilsCompanion();
        ColorUtilsCompanion(-993735690, FaceCaptchaPresenter$generateChallenge$2.ColorUtilsCompanion(), 993735691, FaceCaptchaPresenter$generateChallenge$2.ColorUtilsCompanion(), iColorUtilsCompanion, u.b.ColorUtilsCompanion(), new Object[]{this, p0});
    }

    public final void setSecurityScreenCachingConfig(SecurityScreenCachingConfig securityScreenCachingConfig) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(securityScreenCachingConfig, "");
        this.securityScreenCachingConfig = securityScreenCachingConfig;
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setAdobe(IAdobe iAdobe) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iAdobe, "");
        this.adobe = iAdobe;
        int i4 = ColorUtils + 119;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(BaseActivity baseActivity) {
        int iColorUtilsCompanion = u.b.ColorUtilsCompanion();
        ColorUtilsCompanion(-920418533, u.b.ColorUtilsCompanion(), 920418533, u.b.ColorUtilsCompanion(), iColorUtilsCompanion, u.b.ColorUtilsCompanion(), new Object[]{baseActivity});
    }

    private static /* synthetic */ void ColorUtilsCompanion(BaseActivity baseActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                int iColorUtilsCompanion = u.b.ColorUtilsCompanion();
                ColorUtilsCompanion(-920418533, u.b.ColorUtilsCompanion(), 920418533, u.b.ColorUtilsCompanion(), iColorUtilsCompanion, u.b.ColorUtilsCompanion(), new Object[]{baseActivity});
                return;
            }
            int iColorUtilsCompanion2 = u.b.ColorUtilsCompanion();
            ColorUtilsCompanion(-920418533, u.b.ColorUtilsCompanion(), 920418533, u.b.ColorUtilsCompanion(), iColorUtilsCompanion2, u.b.ColorUtilsCompanion(), new Object[]{baseActivity});
            Callback.onClick_exit();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    static {
        ToggleMessage = 1;
        G_();
        INSTANCE = new Companion(null);
        int i = WakelockPlusApi + 45;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit ColorUtils(BaseActivity baseActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(baseActivity);
        if (i3 == 0) {
            int i4 = 30 / 0;
        }
        int i5 = ColorUtils + 15;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessage(BaseActivity baseActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(baseActivity);
        }
        ColorUtilsCompanion(baseActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(BaseActivity baseActivity, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(baseActivity, view);
        int i4 = WakelockPlusApiCompanion + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
