package br.com.xpinc.financecomponenents.biometric.base;

import android.content.Intent;
import br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig;
import br.com.xpinc.financecomponenents.biometric.IFacialBiometrictSdkFactory;
import br.com.xpinc.financecomponenents.biometric.base.BiometryAuth;
import br.com.xpinc.mobile.commons.base.BaseMvvmDialogFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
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

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0014\u001a\u00020\u00138\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019RA\u0010\u001f\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u001b\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u001d0\u001c¢\u0006\u0002\b\u001e0\u001a8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010'\u001a\u0004\u0018\u00010%8VX\u0097\u0084\u0002¢\u0006\u0006\n\u0004\b\u0012\u0010&"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthDialogFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmDialogFragment;", "Lbr/com/xpinc/financecomponenents/biometric/base/BiometryAuth;", "<init>", "()V", "", "p0", "p1", "Landroid/content/Intent;", "p2", "", "onActivityResult", "(IILandroid/content/Intent;)V", "Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthViewModel;", "FlutterError", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessage", "()Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthViewModel;", "ColorUtils", "Lbr/com/xpinc/financecomponenents/biometric/IFacialBiometrictSdkFactory;", "biometricSdkFactory", "Lbr/com/xpinc/financecomponenents/biometric/IFacialBiometrictSdkFactory;", "getBiometricSdkFactory", "()Lbr/com/xpinc/financecomponenents/biometric/IFacialBiometrictSdkFactory;", "setBiometricSdkFactory", "(Lbr/com/xpinc/financecomponenents/biometric/IFacialBiometrictSdkFactory;)V", "", "Ljava/lang/Class;", "Ljavax/inject/Provider;", "Lbr/com/xpinc/financecomponenents/biometric/FacialBiometricConfig;", "Lkotlin/jvm/JvmSuppressWildcards;", "biometricConfigMap", "Ljava/util/Map;", "getBiometricConfigMap", "()Ljava/util/Map;", "setBiometricConfigMap", "(Ljava/util/Map;)V", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;", "Lkotlin/Lazy;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseBiometryAuthDialogFragment extends BaseMvvmDialogFragment implements BiometryAuth {
    private static int ColorUtilsCompanion = 0;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(BaseBiometryAuthDialogFragment.class, "vm", "getVm()Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthViewModel;", 0))};
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.biometric.base.BaseBiometryAuthDialogFragment$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            FacialBiometricsSDK facialBiometricsSDKFlutterError;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 53;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                facialBiometricsSDKFlutterError = BaseBiometryAuthDialogFragment.FlutterError(this.IsEnabledMessageCompanion);
                int i3 = 9 / 0;
            } else {
                facialBiometricsSDKFlutterError = BaseBiometryAuthDialogFragment.FlutterError(this.IsEnabledMessageCompanion);
            }
            int i4 = ColorUtilsCompanion + 11;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return facialBiometricsSDKFlutterError;
            }
            throw null;
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtils;

    @Inject
    public Map<Class<? extends BaseBiometryAuthDialogFragment>, Provider<FacialBiometricConfig>> biometricConfigMap;

    @Inject
    public IFacialBiometrictSdkFactory biometricSdkFactory;

    public BaseBiometryAuthDialogFragment() {
        final BaseBiometryAuthDialogFragment baseBiometryAuthDialogFragment = this;
        this.ColorUtils = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(BaseBiometryAuthViewModel.class), baseBiometryAuthDialogFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.financecomponenents.biometric.base.BaseBiometryAuthDialogFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = FlutterError + 15;
                ColorUtils = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    baseBiometryAuthDialogFragment.getFactory();
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory factory = baseBiometryAuthDialogFragment.getFactory();
                int i3 = ColorUtils + 73;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    return factory;
                }
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 97;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i4 = FlutterError + 5;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 27 / 0;
                }
                return daggerViewModelFactoryFlutterError;
            }
        });
    }

    @Override // br.com.xpinc.financecomponenents.biometric.base.BiometryAuth
    public final void FlutterError(int i, Intent intent) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        BiometryAuth.DefaultImpls.FlutterError(this, i, intent);
        int i5 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    static {
        int i = WakelockPlusApiCompanion + 99;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    @Override // br.com.xpinc.financecomponenents.biometric.base.BiometryAuth
    public final BaseBiometryAuthViewModel IsEnabledMessage() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        BaseBiometryAuthDialogFragment baseBiometryAuthDialogFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = this.ColorUtils;
            baseBiometryAuthDialogFragment = this;
            kProperty = IsEnabledMessage[0];
        } else {
            fragmentViewModelDelegate = this.ColorUtils;
            baseBiometryAuthDialogFragment = this;
            kProperty = IsEnabledMessage[0];
        }
        return (BaseBiometryAuthViewModel) fragmentViewModelDelegate.FlutterError(baseBiometryAuthDialogFragment, kProperty);
    }

    public final IFacialBiometrictSdkFactory getBiometricSdkFactory() {
        int i = 2 % 2;
        IFacialBiometrictSdkFactory iFacialBiometrictSdkFactory = this.biometricSdkFactory;
        if (iFacialBiometrictSdkFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return iFacialBiometrictSdkFactory;
        }
        throw null;
    }

    public final Map<Class<? extends BaseBiometryAuthDialogFragment>, Provider<FacialBiometricConfig>> getBiometricConfigMap() {
        int i = 2 % 2;
        Map<Class<? extends BaseBiometryAuthDialogFragment>, Provider<FacialBiometricConfig>> map = this.biometricConfigMap;
        Object obj = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = i3 + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return map;
    }

    private static final FacialBiometricsSDK IsEnabledMessage(BaseBiometryAuthDialogFragment baseBiometryAuthDialogFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(baseBiometryAuthDialogFragment, "");
        try {
            IFacialBiometrictSdkFactory biometricSdkFactory = baseBiometryAuthDialogFragment.getBiometricSdkFactory();
            Provider<FacialBiometricConfig> provider = baseBiometryAuthDialogFragment.getBiometricConfigMap().get(baseBiometryAuthDialogFragment.getClass());
            Intrinsics.checkNotNull(provider);
            FacialBiometricConfig facialBiometricConfig = provider.get();
            Intrinsics.checkNotNullExpressionValue(facialBiometricConfig, "");
            FacialBiometricsSDK facialBiometricsSDKColorUtilsCompanion = biometricSdkFactory.ColorUtilsCompanion(facialBiometricConfig);
            int i4 = ColorUtilsCompanion + 67;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return facialBiometricsSDKColorUtilsCompanion;
        } catch (Exception e) {
            baseBiometryAuthDialogFragment.IsEnabledMessage().FlutterError(e);
            return null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onActivityResult(p0, p1, p2);
        FlutterError(p0, p2);
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
    }

    public final void setBiometricSdkFactory(IFacialBiometrictSdkFactory iFacialBiometrictSdkFactory) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(iFacialBiometrictSdkFactory, "");
        this.biometricSdkFactory = iFacialBiometrictSdkFactory;
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setBiometricConfigMap(Map<Class<? extends BaseBiometryAuthDialogFragment>, Provider<FacialBiometricConfig>> map) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        this.biometricConfigMap = map;
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ FacialBiometricsSDK FlutterError(BaseBiometryAuthDialogFragment baseBiometryAuthDialogFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDKIsEnabledMessage = IsEnabledMessage(baseBiometryAuthDialogFragment);
        int i4 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return facialBiometricsSDKIsEnabledMessage;
        }
        throw null;
    }
}
