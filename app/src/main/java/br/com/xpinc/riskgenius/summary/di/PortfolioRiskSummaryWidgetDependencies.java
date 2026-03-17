package br.com.xpinc.riskgenius.summary.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import br.com.xpinc.riskgenius.library.di.QualifiersKt;
import br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryWidgetViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/summary/di/PortfolioRiskSummaryWidgetDependencies;", "", "<init>", "()V", "Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryWidgetViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/riskgenius/summary/presentation/PortfolioRiskSummaryWidgetViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PortfolioRiskSummaryWidgetDependencies {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(PortfolioRiskSummaryWidgetViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/summary/di/PortfolioRiskSummaryWidgetDependencies$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;", "p0", "Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/riskgenius/config/XpRiskGeniusSdk;)Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final SimulateRiskCache IsEnabledMessageCompanion(XpRiskGeniusSdk p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            StringQualifier stringQualifierWakelockPlusApi = QualifiersKt.WakelockPlusApi();
            Scope scope = p0.FlutterError().IsEnabledMessage.IsEnabledMessageCompanion;
            if (scope == null) {
                throw new IllegalStateException("No root scoped initialized".toString());
            }
            int i2 = ColorUtils;
            int i3 = i2 + 79;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 4;
            }
            int i5 = i2 + 67;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return (SimulateRiskCache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), stringQualifierWakelockPlusApi, null)).ColorUtils(Reflection.getOrCreateKotlinClass(SimulateRiskCache.class), null, null);
            }
            int i6 = 49 / 0;
            return (SimulateRiskCache) ((Scope) scope.ColorUtils(Reflection.getOrCreateKotlinClass(Scope.class), stringQualifierWakelockPlusApi, null)).ColorUtils(Reflection.getOrCreateKotlinClass(SimulateRiskCache.class), null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final SimulateRiskCache ColorUtilsCompanion(XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SimulateRiskCache simulateRiskCacheIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(xpRiskGeniusSdk);
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return simulateRiskCacheIsEnabledMessageCompanion;
        }
        throw null;
    }

    static {
        int i = FlutterError + 123;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
