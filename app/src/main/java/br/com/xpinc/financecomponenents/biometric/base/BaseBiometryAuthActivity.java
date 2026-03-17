package br.com.xpinc.financecomponenents.biometric.base;

import android.content.Context;
import android.content.Intent;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.rico.mobile.R;
import br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig;
import br.com.xpinc.financecomponenents.biometric.IFacialBiometrictSdkFactory;
import br.com.xpinc.financecomponenents.biometric.base.BiometryAuth;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;
import o.WakelockPlusApiCodec;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0014\u001a\u00020\u00138\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019RA\u0010\u001f\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u001b\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\u0002\b\u001e0\u001a8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010\u000e\u001a\u0004\u0018\u00010%8VX\u0097\u0084\u0002¢\u0006\u0006\n\u0004\b&\u0010'"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "Lbr/com/xpinc/financecomponenents/biometric/base/BiometryAuth;", "<init>", "()V", "", "p0", "p1", "Landroid/content/Intent;", "p2", "", "onActivityResult", "(IILandroid/content/Intent;)V", "Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthViewModel;", "FlutterError", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "IsEnabledMessage", "()Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthViewModel;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/biometric/IFacialBiometrictSdkFactory;", "biometricSdkFactory", "Lbr/com/xpinc/financecomponenents/biometric/IFacialBiometrictSdkFactory;", "getBiometricSdkFactory", "()Lbr/com/xpinc/financecomponenents/biometric/IFacialBiometrictSdkFactory;", "setBiometricSdkFactory", "(Lbr/com/xpinc/financecomponenents/biometric/IFacialBiometrictSdkFactory;)V", "", "Ljava/lang/Class;", "Ljavax/inject/Provider;", "Lbr/com/xpinc/financecomponenents/biometric/FacialBiometricConfig;", "Lkotlin/jvm/JvmSuppressWildcards;", "biometricConfigMap", "Ljava/util/Map;", "getBiometricConfigMap", "()Ljava/util/Map;", "setBiometricConfigMap", "(Ljava/util/Map;)V", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;", "IsEnabledMessageCompanion", "Lkotlin/Lazy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseBiometryAuthActivity extends BaseMvvmActivity implements BiometryAuth {
    static final /* synthetic */ KProperty<Object>[] ColorUtils;
    private static int ColorUtilsCompanion;
    private static int IsEnabledMessage;
    private static int ToggleMessageCompanion;
    private static short[] WakelockPlusApi;
    private static byte[] WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.biometric.base.BaseBiometryAuthActivity$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            FacialBiometricsSDK facialBiometricsSDKColorUtils = BaseBiometryAuthActivity.ColorUtils(this.IsEnabledMessageCompanion);
            int i4 = ColorUtilsCompanion + 11;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return facialBiometricsSDKColorUtils;
        }
    });

    @Inject
    public Map<Class<? extends BaseBiometryAuthActivity>, Provider<FacialBiometricConfig>> biometricConfigMap;

    @Inject
    public IFacialBiometrictSdkFactory biometricSdkFactory;
    private static final byte[] $$c = {97, Ascii.DC4, Ascii.DC2, -95};
    private static final int $$d = 35;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {53, -18, 68, -110, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 143;
    private static int ArtificialStackFrames = 1;
    private static int ToggleMessage = 0;
    private static int Messages_gKt = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, byte r7, short r8) {
        /*
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r8 = r8 * 2
            int r8 = r8 + 1
            int r6 = r6 + 114
            byte[] r0 = br.com.xpinc.financecomponenents.biometric.base.BaseBiometryAuthActivity.$$c
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r6
            r6 = r8
            r4 = r2
            goto L27
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r7 = r7 + 1
            r3 = r0[r7]
        L27:
            int r6 = r6 + r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.biometric.base.BaseBiometryAuthActivity.$$e(short, byte, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xpinc.financecomponenents.biometric.base.BaseBiometryAuthActivity.$$a
            int r1 = r8 + 10
            int r7 = r7 * 3
            int r7 = r7 + 67
            int r6 = r6 + 4
            byte[] r1 = new byte[r1]
            int r8 = r8 + 9
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r7
            r3 = r2
            r7 = r6
            goto L2c
        L15:
            r3 = r2
        L16:
            int r6 = r6 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r7
            r7 = r6
            r6 = r5
        L2c:
            int r4 = -r4
            int r6 = r6 + r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.biometric.base.BaseBiometryAuthActivity.a(int, byte, int, java.lang.Object[]):void");
    }

    public BaseBiometryAuthActivity() {
        final BaseBiometryAuthActivity baseBiometryAuthActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(BaseBiometryAuthViewModel.class), baseBiometryAuthActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.financecomponenents.biometric.base.BaseBiometryAuthActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtils + 63;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = baseBiometryAuthActivity.getVmFactory();
                int i4 = ColorUtils + 11;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return vmFactory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 83;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return FlutterError();
                }
                FlutterError();
                throw null;
            }
        });
    }

    @Override // br.com.xpinc.financecomponenents.biometric.base.BiometryAuth
    public final void FlutterError(int i, Intent intent) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 7;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        BiometryAuth.DefaultImpls.FlutterError(this, i, intent);
        int i5 = Messages_gKt + 89;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        WakelockPlusApiCompanioncodec2 = 0;
        ColorUtils();
        ColorUtils = new KProperty[]{Reflection.property1(new PropertyReference1Impl(BaseBiometryAuthActivity.class, "vm", "getVm()Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthViewModel;", 0))};
        int i = ArtificialStackFrames + 123;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    @Override // br.com.xpinc.financecomponenents.biometric.base.BiometryAuth
    public final BaseBiometryAuthViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        BaseBiometryAuthViewModel baseBiometryAuthViewModel = (BaseBiometryAuthViewModel) this.ColorUtils.FlutterError(this, ColorUtils[0]);
        int i4 = ToggleMessage + 59;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return baseBiometryAuthViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final IFacialBiometrictSdkFactory getBiometricSdkFactory() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 97;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        IFacialBiometrictSdkFactory iFacialBiometrictSdkFactory = this.biometricSdkFactory;
        Object obj = null;
        if (iFacialBiometrictSdkFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 43;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return iFacialBiometrictSdkFactory;
        }
        obj.hashCode();
        throw null;
    }

    public final Map<Class<? extends BaseBiometryAuthActivity>, Provider<FacialBiometricConfig>> getBiometricConfigMap() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 43;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Map<Class<? extends BaseBiometryAuthActivity>, Provider<FacialBiometricConfig>> map = this.biometricConfigMap;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 73;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return map;
    }

    private static final FacialBiometricsSDK IsEnabledMessageCompanion(BaseBiometryAuthActivity baseBiometryAuthActivity) {
        FacialBiometricsSDK facialBiometricsSDKColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(baseBiometryAuthActivity, "");
        try {
            IFacialBiometrictSdkFactory biometricSdkFactory = baseBiometryAuthActivity.getBiometricSdkFactory();
            Provider<FacialBiometricConfig> provider = baseBiometryAuthActivity.getBiometricConfigMap().get(baseBiometryAuthActivity.getClass());
            Intrinsics.checkNotNull(provider);
            FacialBiometricConfig facialBiometricConfig = provider.get();
            Intrinsics.checkNotNullExpressionValue(facialBiometricConfig, "");
            facialBiometricsSDKColorUtilsCompanion = biometricSdkFactory.ColorUtilsCompanion(facialBiometricConfig);
        } catch (Exception e) {
            baseBiometryAuthActivity.IsEnabledMessage().FlutterError(e);
            facialBiometricsSDKColorUtilsCompanion = null;
        }
        int i4 = Messages_gKt + 21;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsSDKColorUtilsCompanion;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            super.onActivityResult(p0, p1, p2);
            FlutterError(p0, p2);
        } else {
            super.onActivityResult(p0, p1, p2);
            FlutterError(p0, p2);
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        int i;
        Object[] objArr;
        char c;
        int i2 = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
            int iAxisFromString = MotionEvent.axisFromString("") + 873;
            int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[8], bArr[18], bArr[23], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, iAxisFromString, packedPositionType, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((short) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_promo_code_tooltip_copied_text).substring(0, 4).codePointAt(2) + 96394781, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_removing).substring(0, 5).codePointAt(3) - 214, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 813714781, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(9) + 96394798, (byte) (Process.getGidForName("") + 1), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 145, (-813714725) - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c2 = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
            int offsetBefore = TextUtils.getOffsetBefore("", 0) + 872;
            int keyRepeatTimeout = 35 - (ViewConfiguration.getKeyRepeatTimeout() >> 16);
            byte[] bArr2 = $$a;
            byte b = bArr2[12];
            byte b2 = bArr2[15];
            Object[] objArr5 = new Object[1];
            a(b, b2, b2, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, offsetBefore, keyRepeatTimeout, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                int defaultSize = 872 - View.getDefaultSize(0, 0);
                int gidForName = 34 - Process.getGidForName("");
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a((byte) 32, bArr3[11], bArr3[18], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), defaultSize, gidForName, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.biometric_or_screen_lock_prompt_message).substring(0, 4).length() + 854084773;
            int i5 = 96271176 + (((~((-1114116740) | length)) | (-41473794)) * (-964)) + (((~((~length) | (-1114116740))) | 1073741954) * (-964)) + 1802360110;
            int i6 = (i5 << 13) ^ i5;
            int i7 = i6 ^ (i6 >>> 17);
            ((int[]) objArr[0])[0] = i7 ^ (i7 << 5);
            c = 3;
            i = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b((short) View.MeasureSpec.getSize(0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 96394884, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 127, View.combineMeasuredStates(0, 0) - 813714711, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.default_popup_window_title).substring(6, 7).length() + 96394900, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_headline_description).substring(7, 8).length() - 1), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 127, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_switch_to_input_mode).substring(23, 25).codePointAt(1) - 813714797, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {31069688};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Gravity.getAbsoluteGravity(0, 0), TextUtils.getOffsetBefore("", 0) + 1188, 32 - Process.getGidForName(""), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1802360110, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char mode = (char) View.MeasureSpec.getMode(0);
                    int iResolveOpacity = 872 - Drawable.resolveOpacity(0, 0);
                    int pressedStateDuration = (ViewConfiguration.getPressedStateDuration() >> 16) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a((byte) 32, bArr4[11], bArr4[18], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(mode, iResolveOpacity, pressedStateDuration, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1090, 51 - TextUtils.lastIndexOf("", '0')), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 872;
                    int i8 = 35 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a((byte) 32, bArr5[11], bArr5[18], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, scrollBarFadeDuration, i8, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), 96394893 - TextUtils.getOffsetBefore("", 0), (byte) (ViewConfiguration.getJumpTapTimeout() >> 16), (-103) - ExpandableListView.getPackedPositionType(0L), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) - 813714745, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((short) (Process.myTid() >> 22), (Process.myTid() >> 22) + 96394897, (byte) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) - 156, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 813714760, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c3 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1);
                        int offsetAfter = TextUtils.getOffsetAfter("", 0) + 872;
                        int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0', 0, 0);
                        byte[] bArr6 = $$a;
                        byte b3 = bArr6[12];
                        byte b4 = bArr6[15];
                        Object[] objArr17 = new Object[1];
                        a(b3, b4, b4, objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c3, offsetAfter, iLastIndexOf, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0') + 1);
                        int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 872;
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 35;
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr7[8], bArr7[18], bArr7[23], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, tapTimeout, iNormalizeMetaState, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i9 = ToggleMessage + 45;
                    Messages_gKt = i9 % 128;
                    i = 2;
                    int i10 = i9 % 2;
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
        int i11 = ((int[]) objArr[c])[0];
        int i12 = ((int[]) objArr[i])[0];
        if (i12 != i11) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i13 = Messages_gKt + 35;
                ToggleMessage = i13 % 128;
                int i14 = i13 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i12));
        }
        int i15 = ToggleMessage + 39;
        Messages_gKt = i15 % 128;
        int i16 = i15 % i;
        Object[] objArr19 = new Object[4];
        objArr19[0] = new int[1];
        objArr19[i] = new int[]{i};
        objArr19[3] = new int[]{i};
        int i17 = ((int[]) objArr[0])[0];
        int i18 = ((int[]) objArr[i])[0];
        int i19 = ((int[]) objArr[3])[0];
        objArr19[1] = (String[]) objArr[1];
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int i20 = ~iUptimeMillis;
        int i21 = (~((-492112169) | i20)) | 408160544 | (~(663478364 | i20));
        int i22 = i17 + (-1166217300) + (((~(iUptimeMillis | (-579526741))) | i21) * 590) + (i21 * (-1180)) + (((~((-663478365) | i20)) | (~(i20 | 492112168))) * 590);
        int i23 = (i22 << 13) ^ i22;
        int i24 = i23 ^ (i23 >>> 17);
        ((int[]) objArr19[0])[0] = i24 ^ (i24 << 5);
        int i25 = Messages_gKt + 7;
        ToggleMessage = i25 % 128;
        int i26 = i25 % 2;
    }

    private static void b(short s, int i, byte b, int i2, int i3, Object[] objArr) throws Throwable {
        int i4;
        long j;
        int i5 = 2;
        int i6 = 2 % 2;
        WakelockPlusApiCodec wakelockPlusApiCodec = new WakelockPlusApiCodec();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(ColorUtilsCompanion)};
            Object objColorUtils = ICustomTabsService.ColorUtils(-61397787);
            if (objColorUtils == null) {
                char edgeSlop = (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 35024);
                int gidForName = Process.getGidForName("") + 945;
                int bitsPerPixel = 36 - ImageFormat.getBitsPerPixel(0);
                byte b2 = (byte) ($$d & 14);
                byte b3 = (byte) (b2 - 2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, gidForName, bitsPerPixel, 132430113, false, $$e(b2, b3, b3), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                i4 = 1;
            } else {
                int i7 = $10 + 77;
                $11 = i7 % 128;
                int i8 = i7 % 2;
                i4 = 0;
            }
            if (i4 == 0) {
                j = -5252869659652478536L;
            } else {
                byte[] bArr = WakelockPlusApiCompanion;
                if (bArr != null) {
                    int i9 = $11 + 19;
                    $10 = i9 % 128;
                    int i10 = i9 % 2;
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i11 = 0;
                    while (i11 < length) {
                        int i12 = $10 + 39;
                        $11 = i12 % 128;
                        int i13 = i12 % i5;
                        Object[] objArr3 = {Integer.valueOf(bArr[i11])};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1960703134);
                        if (objColorUtils2 == null) {
                            char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 3297;
                            int offsetAfter = TextUtils.getOffsetAfter("", 0) + 34;
                            byte b4 = (byte) ($$d & 5);
                            byte b5 = (byte) (b4 - 1);
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, iIndexOf, offsetAfter, -1888589478, false, $$e(b4, b5, b5), new Class[]{Integer.TYPE});
                        }
                        bArr2[i11] = ((Byte) ((Method) objColorUtils2).invoke(null, objArr3)).byteValue();
                        i11++;
                        i5 = 2;
                    }
                    bArr = bArr2;
                }
                if (bArr != null) {
                    byte[] bArr3 = WakelockPlusApiCompanion;
                    Object[] objArr4 = {Integer.valueOf(i3), Integer.valueOf(IsEnabledMessage)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(-61397787);
                    if (objColorUtils3 == null) {
                        char touchSlop = (char) ((ViewConfiguration.getTouchSlop() >> 8) + 35024);
                        int iMyTid = (Process.myTid() >> 22) + 944;
                        int i14 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 36;
                        byte b6 = (byte) ($$d & 14);
                        byte b7 = (byte) (b6 - 2);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, iMyTid, i14, 132430113, false, $$e(b6, b7, b7), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue()]) ^ (-5252869659652478536L))) + ((int) (((long) ColorUtilsCompanion) ^ (-5252869659652478536L))));
                    j = -5252869659652478536L;
                } else {
                    j = -5252869659652478536L;
                    iIntValue = (short) (((short) (((long) WakelockPlusApi[i3 + ((int) (((long) IsEnabledMessage) ^ (-5252869659652478536L)))]) ^ (-5252869659652478536L))) + ((int) (((long) ColorUtilsCompanion) ^ (-5252869659652478536L))));
                }
            }
            if (iIntValue > 0) {
                wakelockPlusApiCodec.IsEnabledMessage = ((i3 + iIntValue) - 2) + ((int) (((long) IsEnabledMessage) ^ j)) + i4;
                Object[] objArr5 = {wakelockPlusApiCodec, Integer.valueOf(i), Integer.valueOf(ToggleMessageCompanion), sb};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(232379972);
                if (objColorUtils4 == null) {
                    byte b8 = (byte) 0;
                    byte b9 = b8;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getScrollBarSize() >> 8) + 907, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 37, -160806016, false, $$e(b8, b9, b9), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objColorUtils4).invoke(null, objArr5)).append(wakelockPlusApiCodec.FlutterError);
                wakelockPlusApiCodec.ColorUtilsCompanion = wakelockPlusApiCodec.FlutterError;
                byte[] bArr4 = WakelockPlusApiCompanion;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i15 = 0; i15 < length2; i15++) {
                        bArr5[i15] = (byte) (((long) bArr4[i15]) ^ (-5252869659652478536L));
                    }
                    bArr4 = bArr5;
                }
                boolean z = bArr4 != null;
                wakelockPlusApiCodec.ColorUtils = 1;
                int i16 = $10 + 45;
                $11 = i16 % 128;
                int i17 = i16 % 2;
                while (wakelockPlusApiCodec.ColorUtils < iIntValue) {
                    if (z) {
                        byte[] bArr6 = WakelockPlusApiCompanion;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((byte) (((byte) (((long) bArr6[r7]) ^ (-5252869659652478536L))) + s)) ^ b));
                    } else {
                        short[] sArr = WakelockPlusApi;
                        wakelockPlusApiCodec.IsEnabledMessage = wakelockPlusApiCodec.IsEnabledMessage - 1;
                        wakelockPlusApiCodec.FlutterError = (char) (wakelockPlusApiCodec.ColorUtilsCompanion + (((short) (((short) (((long) sArr[r7]) ^ (-5252869659652478536L))) + s)) ^ b));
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

    static void ColorUtils() {
        IsEnabledMessage = 746382466;
        ColorUtilsCompanion = 486320581;
        ToggleMessageCompanion = -423786388;
        WakelockPlusApiCompanion = new byte[]{-80, 76, ByteSourceJsonBootstrapper.UTF8_BOM_2, -111, 110, -80, 73, -71, 66, -98, -99, 3, PSSSigner.TRAILER_IMPLICIT, -7, 114, 67, 66, 69, -74, 78, -75, SignedBytes.MAX_POWER_OF_TWO, PSSSigner.TRAILER_IMPLICIT, 77, -80, -77, 68, -85, 86, 71, 74, ByteSourceJsonBootstrapper.UTF8_BOM_2, -73, 77, ByteSourceJsonBootstrapper.UTF8_BOM_3, -80, 73, -71, 66, -98, -99, 127, 65, -75, 77, -122, 117, 83, -83, 79, -71, 77, -108, 99, 77, -86, -95, 119, -67, -77, 77, -66, -79, -71, 67, -72, -72, -72, -72};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = Messages_gKt + 23;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onResume() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ToggleMessage + 41;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ToggleMessage + 109;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(bundle);
        int i4 = Messages_gKt + 37;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBiometricSdkFactory(IFacialBiometrictSdkFactory iFacialBiometrictSdkFactory) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iFacialBiometrictSdkFactory, "");
        this.biometricSdkFactory = iFacialBiometrictSdkFactory;
        int i4 = Messages_gKt + 79;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBiometricConfigMap(Map<Class<? extends BaseBiometryAuthActivity>, Provider<FacialBiometricConfig>> map) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        this.biometricConfigMap = map;
        int i4 = Messages_gKt + 67;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ FacialBiometricsSDK ColorUtils(BaseBiometryAuthActivity baseBiometryAuthActivity) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDKIsEnabledMessageCompanion = IsEnabledMessageCompanion(baseBiometryAuthActivity);
        int i4 = Messages_gKt + 57;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsSDKIsEnabledMessageCompanion;
    }
}
