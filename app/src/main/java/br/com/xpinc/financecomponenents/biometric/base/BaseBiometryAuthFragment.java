package br.com.xpinc.financecomponenents.biometric.base;

import android.content.Intent;
import br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig;
import br.com.xpinc.financecomponenents.biometric.IFacialBiometrictSdkFactory;
import br.com.xpinc.financecomponenents.biometric.base.BiometryAuth;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\r8WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018RA\u0010\u001e\u001a!\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u001a\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0002\b\u001d0\u00198\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010\u0010\u001a\u0004\u0018\u00010$8VX\u0097\u0084\u0002¢\u0006\u0006\n\u0004\b%\u0010&"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xpinc/financecomponenents/biometric/base/BiometryAuth;", "<init>", "()V", "", "p0", "p1", "Landroid/content/Intent;", "p2", "", "onActivityResult", "(IILandroid/content/Intent;)V", "Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthViewModel;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessage", "()Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthViewModel;", "Lbr/com/xpinc/financecomponenents/biometric/IFacialBiometrictSdkFactory;", "biometricSdkFactory", "Lbr/com/xpinc/financecomponenents/biometric/IFacialBiometrictSdkFactory;", "getBiometricSdkFactory", "()Lbr/com/xpinc/financecomponenents/biometric/IFacialBiometrictSdkFactory;", "setBiometricSdkFactory", "(Lbr/com/xpinc/financecomponenents/biometric/IFacialBiometrictSdkFactory;)V", "", "Ljava/lang/Class;", "Ljavax/inject/Provider;", "Lbr/com/xpinc/financecomponenents/biometric/FacialBiometricConfig;", "Lkotlin/jvm/JvmSuppressWildcards;", "biometricConfigMap", "Ljava/util/Map;", "getBiometricConfigMap", "()Ljava/util/Map;", "setBiometricConfigMap", "(Ljava/util/Map;)V", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;", "IsEnabledMessageCompanion", "Lkotlin/Lazy;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseBiometryAuthFragment extends BaseMvvmFragment implements BiometryAuth {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(BaseBiometryAuthFragment.class, "vm", "getVm()Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthViewModel;", 0))};
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private final FragmentViewModelDelegate ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.biometric.base.BaseBiometryAuthFragment$$ExternalSyntheticLambda0
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            FacialBiometricsSDK facialBiometricsSDKColorUtils;
            int i = 2 % 2;
            int i2 = FlutterError + 83;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                facialBiometricsSDKColorUtils = BaseBiometryAuthFragment.ColorUtils(this.ColorUtils);
                int i3 = 75 / 0;
            } else {
                facialBiometricsSDKColorUtils = BaseBiometryAuthFragment.ColorUtils(this.ColorUtils);
            }
            int i4 = IsEnabledMessage + 17;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return facialBiometricsSDKColorUtils;
        }
    });

    @Inject
    public Map<Class<? extends BaseBiometryAuthFragment>, Provider<FacialBiometricConfig>> biometricConfigMap;

    @Inject
    public IFacialBiometrictSdkFactory biometricSdkFactory;

    public BaseBiometryAuthFragment() {
        final BaseBiometryAuthFragment baseBiometryAuthFragment = this;
        this.ColorUtilsCompanion = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(BaseBiometryAuthViewModel.class), baseBiometryAuthFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.financecomponenents.biometric.base.BaseBiometryAuthFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 123;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = baseBiometryAuthFragment.getFactory();
                int i4 = ColorUtils + 115;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return factory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 85;
                ColorUtilsCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    FlutterError();
                    obj.hashCode();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i3 = ColorUtilsCompanion + 67;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return daggerViewModelFactoryFlutterError;
                }
                throw null;
            }
        });
    }

    @Override // br.com.xpinc.financecomponenents.biometric.base.BiometryAuth
    public final void FlutterError(int i, Intent intent) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        BiometryAuth.DefaultImpls.FlutterError(this, i, intent);
        int i5 = ColorUtils + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = WakelockPlusApi + 89;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    @Override // br.com.xpinc.financecomponenents.biometric.base.BiometryAuth
    public final BaseBiometryAuthViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BaseBiometryAuthViewModel baseBiometryAuthViewModel = (BaseBiometryAuthViewModel) this.ColorUtilsCompanion.FlutterError(this, IsEnabledMessage[0]);
        int i4 = ColorUtils + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return baseBiometryAuthViewModel;
    }

    public final IFacialBiometrictSdkFactory getBiometricSdkFactory() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        IFacialBiometrictSdkFactory iFacialBiometrictSdkFactory = this.biometricSdkFactory;
        if (iFacialBiometrictSdkFactory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iFacialBiometrictSdkFactory;
        }
        throw null;
    }

    public final Map<Class<? extends BaseBiometryAuthFragment>, Provider<FacialBiometricConfig>> getBiometricConfigMap() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Map<Class<? extends BaseBiometryAuthFragment>, Provider<FacialBiometricConfig>> map = this.biometricConfigMap;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i2 + 83;
        FlutterError = i7 % 128;
        if (i7 % 2 != 0) {
            return map;
        }
        throw null;
    }

    private static final FacialBiometricsSDK ColorUtilsCompanion(BaseBiometryAuthFragment baseBiometryAuthFragment) {
        FacialBiometricsSDK facialBiometricsSDKColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(baseBiometryAuthFragment, "");
        try {
            IFacialBiometrictSdkFactory biometricSdkFactory = baseBiometryAuthFragment.getBiometricSdkFactory();
            Provider<FacialBiometricConfig> provider = baseBiometryAuthFragment.getBiometricConfigMap().get(baseBiometryAuthFragment.getClass());
            Intrinsics.checkNotNull(provider);
            FacialBiometricConfig facialBiometricConfig = provider.get();
            Intrinsics.checkNotNullExpressionValue(facialBiometricConfig, "");
            facialBiometricsSDKColorUtilsCompanion = biometricSdkFactory.ColorUtilsCompanion(facialBiometricConfig);
        } catch (Exception e) {
            baseBiometryAuthFragment.IsEnabledMessage().FlutterError(e);
            facialBiometricsSDKColorUtilsCompanion = null;
        }
        int i4 = ColorUtils + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
        return facialBiometricsSDKColorUtilsCompanion;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int p0, int p1, Intent p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            super.onActivityResult(p0, p1, p2);
            FlutterError(p0, p2);
            int i3 = ColorUtils + 5;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        super.onActivityResult(p0, p1, p2);
        FlutterError(p0, p2);
        obj.hashCode();
        throw null;
    }

    public final void setBiometricSdkFactory(IFacialBiometrictSdkFactory iFacialBiometrictSdkFactory) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iFacialBiometrictSdkFactory, "");
        this.biometricSdkFactory = iFacialBiometrictSdkFactory;
        int i4 = FlutterError + 3;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBiometricConfigMap(Map<Class<? extends BaseBiometryAuthFragment>, Provider<FacialBiometricConfig>> map) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(map, "");
        this.biometricConfigMap = map;
        int i4 = FlutterError + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ FacialBiometricsSDK ColorUtils(BaseBiometryAuthFragment baseBiometryAuthFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsSDK facialBiometricsSDKColorUtilsCompanion = ColorUtilsCompanion(baseBiometryAuthFragment);
        int i4 = ColorUtils + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
        return facialBiometricsSDKColorUtilsCompanion;
    }
}
