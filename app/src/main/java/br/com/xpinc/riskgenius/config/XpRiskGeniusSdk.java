package br.com.xpinc.riskgenius.config;

import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import br.com.xpinc.riskgenius.config.di.RiskGeniusSdkInitializerModule;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModuleProvider;
import br.com.xpinc.riskgenius.library.di.RiskGeniusModulesInitializer;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.KoinComponent;
import org.koin.core.context.ContextFunctionsKt;
import org.koin.core.module.Module;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0004J#\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u0005\"\u00020\fH\u0002¢\u0006\u0004\b\t\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u0004"}, d2 = {"Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;", "Lorg/koin/core/KoinComponent;", "Landroidx/lifecycle/LifecycleObserver;", "<init>", "()V", "", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;", "p0", "", "ColorUtilsCompanion", "([Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModulesInitializer;)V", "IsEnabledMessage", "Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;", "([Lbr/com/xpinc/riskgenius/library/di/RiskGeniusModuleProvider;)V", "clearScope"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XpRiskGeniusSdk implements KoinComponent, LifecycleObserver {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    @Override // org.koin.core.KoinComponent
    public final Koin FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Koin koinIsEnabledMessageCompanion = KoinComponent.DefaultImpls.IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
        return koinIsEnabledMessageCompanion;
    }

    public static void ColorUtilsCompanion(RiskGeniusModulesInitializer... p0) {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            int length = p0.length;
            i = 1;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            int length2 = p0.length;
            i = 0;
        }
        while (i < 2) {
            int i4 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                RiskGeniusModuleProvider[] riskGeniusModuleProviderArrColorUtilsCompanion = p0[i].ColorUtilsCompanion();
                ColorUtilsCompanion((RiskGeniusModuleProvider[]) Arrays.copyOf(riskGeniusModuleProviderArrColorUtilsCompanion, riskGeniusModuleProviderArrColorUtilsCompanion.length));
                i += 98;
            } else {
                RiskGeniusModuleProvider[] riskGeniusModuleProviderArrColorUtilsCompanion2 = p0[i].ColorUtilsCompanion();
                ColorUtilsCompanion((RiskGeniusModuleProvider[]) Arrays.copyOf(riskGeniusModuleProviderArrColorUtilsCompanion2, riskGeniusModuleProviderArrColorUtilsCompanion2.length));
                i++;
            }
        }
    }

    public static void IsEnabledMessage() {
        int i = 2 % 2;
        Module moduleColorUtilsCompanion = new RiskGeniusSdkInitializerModule().ColorUtilsCompanion();
        ContextFunctionsKt.ColorUtils(moduleColorUtilsCompanion);
        ContextFunctionsKt.ColorUtilsCompanion(moduleColorUtilsCompanion);
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 65 / 0;
        }
    }

    private static void ColorUtilsCompanion(RiskGeniusModuleProvider... p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int length = p0.length;
        int i4 = 0;
        while (i4 < length) {
            int i5 = IsEnabledMessageCompanion + 45;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            RiskGeniusModuleProvider riskGeniusModuleProvider = p0[i4];
            ContextFunctionsKt.ColorUtils(riskGeniusModuleProvider.ColorUtilsCompanion());
            ContextFunctionsKt.ColorUtilsCompanion(riskGeniusModuleProvider.ColorUtilsCompanion());
            i4++;
            int i7 = IsEnabledMessageCompanion + 77;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 5 % 3;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void clearScope() {
        Koin koinFlutterError = FlutterError();
        StringQualifier stringQualifierWakelockPlusApi = QualifiersKt.WakelockPlusApi();
        Scope scope = koinFlutterError.IsEnabledMessage.IsEnabledMessageCompanion;
        if (scope != null) {
            Scope scope2 = (Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), stringQualifierWakelockPlusApi, null);
            synchronized (scope2) {
                scope2.IsEnabledMessageCompanion();
                scope2.IsEnabledMessage.IsEnabledMessage.FlutterError.remove(scope2.ToggleMessage);
                Unit unit = Unit.INSTANCE;
            }
            return;
        }
        throw new IllegalStateException("No root scoped initialized".toString());
    }
}
