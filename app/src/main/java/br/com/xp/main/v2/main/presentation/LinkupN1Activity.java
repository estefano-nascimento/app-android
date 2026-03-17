package br.com.xp.main.v2.main.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.xp.main.R;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl;
import br.com.xpinc.mobile.commons.preference.SecureStorage;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import o.ICustomTabsService;
import o.WakelockPlusApiCodec;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/LinkupN1Activity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Lbr/com/xpinc/mobile/commons/preference/SecureStorage;", "secureStorage", "Lbr/com/xpinc/mobile/commons/preference/SecureStorage;", "getSecureStorage", "()Lbr/com/xpinc/mobile/commons/preference/SecureStorage;", "setSecureStorage", "(Lbr/com/xpinc/mobile/commons/preference/SecureStorage;)V", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "deeplinkCache", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "getDeeplinkCache", "()Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "setDeeplinkCache", "(Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;)V", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "customerCache", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "getCustomerCache", "()Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "setCustomerCache", "(Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LinkupN1Activity extends BaseMvvmActivity {
    private static short[] IsEnabledMessageCompanion;

    @Inject
    public CustomerCache customerCache;

    @Inject
    public IDeeplinkCache deeplinkCache;

    @Inject
    public SecureStorage secureStorage;
    private static final byte[] $$c = {Ascii.RS, 122, 113, -56};
    private static final int $$d = 85;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {3, 73, -7, 50, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 12;
    private static int WakelockPlusApi = 0;
    private static int Messages_gKt = 1;
    private static int FlutterError = -1687879;
    private static int ColorUtils = 486320558;
    private static int ColorUtilsCompanion = 440782942;
    private static byte[] IsEnabledMessage = {-72, -80, 76, ByteSourceJsonBootstrapper.UTF8_BOM_2, -111, 110, -80, 73, -71, 66, -98, -99, 3, PSSSigner.TRAILER_IMPLICIT, -7, 114, 67, 66, 69, -74, 78, -75, 65, SignedBytes.MAX_POWER_OF_TWO, PSSSigner.TRAILER_IMPLICIT, 77, -80, -77, 68, -85, 86, 71, 74, ByteSourceJsonBootstrapper.UTF8_BOM_2, -73, 77, ByteSourceJsonBootstrapper.UTF8_BOM_3, 66, -80, 73, -71, 66, -98, -99, 127, 65, -75, 77, -122, 117, 83, -83, 79, 66, -71, 77, -108, 99, 77, -86, -95, 119, -67, -77, 77, -66, -79, -71, 67};

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r7, short r8, byte r9) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r8 = r8 * 3
            int r8 = r8 + 1
            byte[] r0 = br.com.xp.main.v2.main.presentation.LinkupN1Activity.$$c
            int r9 = 116 - r9
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r9 = r7
            r3 = r8
            r5 = r2
            goto L29
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r6
        L29:
            int r7 = -r7
            int r7 = r7 + r3
            int r9 = r9 + 1
            r3 = r5
            r6 = r9
            r9 = r7
            r7 = r6
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.LinkupN1Activity.$$e(int, short, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 67
            int r0 = 25 - r7
            int r6 = r6 * 3
            int r6 = 37 - r6
            byte[] r1 = br.com.xp.main.v2.main.presentation.LinkupN1Activity.$$a
            byte[] r0 = new byte[r0]
            int r7 = 24 - r7
            r2 = 0
            if (r1 != 0) goto L17
            r8 = r6
            r4 = r7
            r3 = r2
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            r4 = r1[r6]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r5
        L2c:
            int r6 = r6 + r4
            int r8 = r8 + 1
            r5 = r8
            r8 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.LinkupN1Activity.a(short, byte, int, java.lang.Object[]):void");
    }

    public final SecureStorage getSecureStorage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SecureStorage secureStorage = this.secureStorage;
        if (secureStorage != null) {
            return secureStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = WakelockPlusApi + 3;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    public final IDeeplinkCache getDeeplinkCache() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 55;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        IDeeplinkCache iDeeplinkCache = this.deeplinkCache;
        if (iDeeplinkCache == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 43;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return iDeeplinkCache;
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
    
        r2 = r2 + 113;
        br.com.xp.main.v2.main.presentation.LinkupN1Activity.WakelockPlusApi = r2 % 128;
        r2 = r2 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.commons.session.customer.data.CustomerCache getCustomerCache() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.main.v2.main.presentation.LinkupN1Activity.WakelockPlusApi
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xp.main.v2.main.presentation.LinkupN1Activity.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r4.customerCache
            r3 = 87
            int r3 = r3 / 0
            if (r1 == 0) goto L23
            goto L1b
        L17:
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r1 = r4.customerCache
            if (r1 == 0) goto L23
        L1b:
            int r2 = r2 + 113
            int r3 = r2 % 128
            br.com.xp.main.v2.main.presentation.LinkupN1Activity.WakelockPlusApi = r3
            int r2 = r2 % r0
            return r1
        L23:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.main.v2.main.presentation.LinkupN1Activity.getCustomerCache():br.com.xpinc.mobile.commons.session.customer.data.CustomerCache");
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        Uri data;
        String host;
        int i = 2 % 2;
        super.onCreate(p0);
        setContentView(R.layout.ColorUtilsCompanion);
        Intent intent = getIntent();
        if (intent != null) {
            int i2 = Messages_gKt + 87;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            data = intent.getData();
        } else {
            data = null;
        }
        LinkupN1Activity linkupN1Activity = this;
        new Intent(linkupN1Activity, (Class<?>) MainActivity.class).setData(data);
        if (!getCustomerCache().WakelockPlusApiCompanion()) {
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(FlutterDeeplinkHandlerImpl.SPLASH_DEEP_LINK)), linkupN1Activity);
            int i4 = Messages_gKt + 43;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
        if (data != null) {
            int i6 = Messages_gKt + 61;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            host = data.getHost();
        } else {
            int i8 = WakelockPlusApi + 81;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
            host = null;
        }
        if (StringsKt.equals$default(host, "bottom_bar", false, 2, null)) {
            getDeeplinkCache().ColorUtils(String.valueOf(data));
        }
        finish();
        int i10 = Messages_gKt + 31;
        WakelockPlusApi = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 96 / 0;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
            int jumpTapTimeout2 = 872 - (ViewConfiguration.getJumpTapTimeout() >> 16);
            int gidForName = 34 - Process.getGidForName("");
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[34]), bArr[15], (byte) (-bArr[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(jumpTapTimeout, jumpTapTimeout2, gidForName, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_today_description).substring(1, 2).codePointAt(0) + PaymentManager.ERROR_TRANSACTION_TIMED_OUT), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 112818600, (byte) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_hw_not_present).substring(4, 6).codePointAt(0) - 55, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.confirm_device_credential_password).substring(0, 2).length() + 484796669, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(4) + PaymentManager.ERROR_TRANSACTION_TIMED_OUT), (-112818579) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length(), (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_paused_for_wifi).substring(0, 10).codePointAt(7) - 100), (-23) - TextUtils.indexOf("", ""), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 484796658, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
            int tapTimeout = 872 - (ViewConfiguration.getTapTimeout() >> 16);
            int deadChar = KeyEvent.getDeadChar(0, 0) + 35;
            Object[] objArr5 = new Object[1];
            a(r10[0], (byte) (-$$a[23]), r10[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, tapTimeout, deadChar, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c2 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                int threadPriority = 872 - ((Process.getThreadPriority(0) + 20) >> 6);
                int capsMode = 35 - TextUtils.getCapsMode("", 0, 0);
                byte[] bArr2 = $$a;
                byte b = bArr2[15];
                byte b2 = bArr2[24];
                byte b3 = bArr2[8];
                Object[] objArr6 = new Object[1];
                a(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c2, threadPriority, capsMode, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i6 = ~iMaxMemory;
            int i7 = (-1928232760) + ((1073734979 | i6) * (-369)) + (((~((-384279874) | i6)) | 771310659) * (-369)) + (((~(iMaxMemory | 384279873)) | 689455106 | (~(i6 | (-302424321)))) * 369) + 191564534;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            int i10 = Messages_gKt + 33;
            WakelockPlusApi = i10 % 128;
            int i11 = i10 % 2;
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(10) + PaymentManager.ERROR_TRANSACTION_TIMED_OUT), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_or_screen_lock_prompt_message).substring(0, 4).codePointAt(1) - 112818671, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 41, TextUtils.indexOf("", "", 0) + 484796708, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_snackbar_dismiss).substring(0, 3).codePointAt(2) + PaymentManager.ERROR_MAKING_SHEET_FAILED), View.combineMeasuredStates(0, 0) - 112818557, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 58, 484796724 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {572911903};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), View.resolveSize(0, 0) + 1188, TextUtils.indexOf((CharSequence) "", '0') + 34, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 191564534, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c3 = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 872;
                    int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[15], bArr3[24], bArr3[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c3, iMakeMeasureSpec, edgeSlop, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (Color.rgb(0, 0, 0) + 16777216), TextUtils.indexOf((CharSequence) "", '0') + 1091, Color.red(0) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char capsMode2 = (char) TextUtils.getCapsMode("", 0, 0);
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 873;
                    int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 36;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[15], bArr4[24], bArr4[8], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(capsMode2, iIndexOf, packedPositionChild, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.zxing_button_ok).substring(0, 2).codePointAt(1) - 75), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 112818600, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_story_index).substring(0, 11).codePointAt(1) + PaymentManager.ERROR_SPAY_RESET), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 58, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.days_text).substring(0, 1).codePointAt(0) + 484796571, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((short) (Process.myPid() >> 22), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.indeterminate).substring(0, 3).length() - 112818564, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), View.MeasureSpec.getMode(0) - 23, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(6) + 484796647, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                        int i12 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
                        int i13 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 34;
                        Object[] objArr16 = new Object[1];
                        a(r14[0], (byte) (-$$a[23]), r14[15], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(windowTouchSlop, i12, i13, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0'));
                        int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 872;
                        int packedPositionGroup = 35 - ExpandableListView.getPackedPositionGroup(0L);
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr5[34]), bArr5[15], (byte) (-bArr5[18]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, scrollDefaultDelay, packedPositionGroup, 573025130, false, (String) objArr17[0], null);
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
        if (((int[]) objArr[2])[0] == ((int[]) objArr[c])[0]) {
            int i14 = WakelockPlusApi + 103;
            Messages_gKt = i14 % 128;
            int i15 = i14 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i19 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigation;
            int i20 = i16 + (((~((-90932175) | i19)) | 688712) * (-283)) + 1350496028 + ((~(i19 | (-90243463))) * 283);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr18[0])[0] = i22 ^ (i22 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 == null) {
            throw null;
        }
        int i23 = Messages_gKt + 85;
        WakelockPlusApi = i23 % 128;
        for (int i24 = i23 % 2 == 0 ? 0 : 1; i24 < strArr3.length; i24++) {
            int i25 = Messages_gKt + 75;
            WakelockPlusApi = i25 % 128;
            int i26 = i25 % 2;
            arrayList.add(strArr3[i24]);
        }
        throw null;
    }

    private static void b(short s, int i, byte b, int i2, int i3, Object[] objArr) throws Throwable {
        int i4;
        long j;
        int i5 = 2;
        int i6 = 2 % 2;
        WakelockPlusApiCodec wakelockPlusApiCodec = new WakelockPlusApiCodec();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(ColorUtils)};
            Object objColorUtils = ICustomTabsService.ColorUtils(-61397787);
            if (objColorUtils == null) {
                byte b2 = (byte) 0;
                byte b3 = b2;
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (Color.blue(0) + 35024), 945 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 37 - Color.red(0), 132430113, false, $$e(b2, b3, b3), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                int i7 = $10 + 43;
                $11 = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 5 % 2;
                }
                i4 = 1;
            } else {
                i4 = 0;
            }
            if (i4 != 0) {
                byte[] bArr = IsEnabledMessage;
                char c = '0';
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i9 = 0;
                    while (i9 < length) {
                        int i10 = $11 + 7;
                        $10 = i10 % 128;
                        int i11 = i10 % i5;
                        Object[] objArr3 = {Integer.valueOf(bArr[i9])};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1960703134);
                        if (objColorUtils2 == null) {
                            byte b4 = (byte) 0;
                            byte b5 = b4;
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ('0' - AndroidCharacter.getMirror(c)), TextUtils.lastIndexOf("", c, 0, 0) + 3297, (Process.myTid() >> 22) + 34, -1888589478, false, $$e(b4, b5, (byte) (b5 + 1)), new Class[]{Integer.TYPE});
                        }
                        bArr2[i9] = ((Byte) ((Method) objColorUtils2).invoke(null, objArr3)).byteValue();
                        i9++;
                        i5 = 2;
                        c = '0';
                    }
                    bArr = bArr2;
                }
                if (bArr != null) {
                    byte[] bArr3 = IsEnabledMessage;
                    Object[] objArr4 = {Integer.valueOf(i3), Integer.valueOf(FlutterError)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(-61397787);
                    if (objColorUtils3 == null) {
                        byte b6 = (byte) 0;
                        byte b7 = b6;
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (35023 - Process.getGidForName("")), 944 - Gravity.getAbsoluteGravity(0, 0), 36 - TextUtils.lastIndexOf("", '0'), 132430113, false, $$e(b6, b7, b7), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue()]) ^ (-5252869659652478536L))) + ((int) (((long) ColorUtils) ^ (-5252869659652478536L))));
                    j = -5252869659652478536L;
                } else {
                    j = -5252869659652478536L;
                    iIntValue = (short) (((short) (((long) IsEnabledMessageCompanion[i3 + ((int) (((long) FlutterError) ^ (-5252869659652478536L)))]) ^ (-5252869659652478536L))) + ((int) (((long) ColorUtils) ^ (-5252869659652478536L))));
                }
            } else {
                j = -5252869659652478536L;
            }
            if (iIntValue > 0) {
                wakelockPlusApiCodec.IsEnabledMessage = ((i3 + iIntValue) - 2) + ((int) (((long) FlutterError) ^ j)) + i4;
                Object[] objArr5 = {wakelockPlusApiCodec, Integer.valueOf(i), Integer.valueOf(ColorUtilsCompanion), sb};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(232379972);
                if (objColorUtils4 == null) {
                    byte b8 = (byte) 0;
                    byte b9 = b8;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 907 - View.MeasureSpec.getMode(0), 38 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), -160806016, false, $$e(b8, b9, (byte) (b9 + 2)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objColorUtils4).invoke(null, objArr5)).append(wakelockPlusApiCodec.FlutterError);
                wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                byte[] bArr4 = IsEnabledMessage;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i12 = 0; i12 < length2; i12++) {
                        bArr5[i12] = (byte) (((long) bArr4[i12]) ^ (-5252869659652478536L));
                    }
                    bArr4 = bArr5;
                }
                boolean z = bArr4 != null;
                wakelockPlusApiCodec.ColorUtils = 1;
                while (wakelockPlusApiCodec.ColorUtils < iIntValue) {
                    int i13 = $11 + 49;
                    $10 = i13 % 128;
                    int i14 = i13 % 2;
                    if (z) {
                        byte[] bArr6 = IsEnabledMessage;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((byte) (((byte) (((long) bArr6[r7]) ^ (-5252869659652478536L))) + s)) ^ b));
                        int i15 = $10 + 95;
                        $11 = i15 % 128;
                        if (i15 % 2 == 0) {
                            int i16 = 5 % 3;
                        }
                    } else {
                        short[] sArr = IsEnabledMessageCompanion;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((short) (((short) (((long) sArr[r9]) ^ (-5252869659652478536L))) + s)) ^ b));
                    }
                    sb.append(wakelockPlusApiCodec.FlutterError);
                    wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                    wakelockPlusApiCodec.ColorUtils++;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setSecureStorage(SecureStorage secureStorage) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(secureStorage, "");
        this.secureStorage = secureStorage;
        int i4 = WakelockPlusApi + 75;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setDeeplinkCache(IDeeplinkCache iDeeplinkCache) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iDeeplinkCache, "");
        this.deeplinkCache = iDeeplinkCache;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApi + 1;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setCustomerCache(CustomerCache customerCache) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.customerCache = customerCache;
        int i4 = WakelockPlusApi + 49;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
