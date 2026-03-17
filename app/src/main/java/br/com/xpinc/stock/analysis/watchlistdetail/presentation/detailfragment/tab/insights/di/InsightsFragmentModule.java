package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.data.InsightInteractor;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.data.InsightInteractorImpl;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsViewModel;
import br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/di/InsightsFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/presentation/InsightsViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/presentation/InsightsViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/data/InsightInteractorImpl;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/data/InsightInteractor;", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/data/InsightInteractorImpl;)Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/data/InsightInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class InsightsFragmentModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @FragmentScope
    @Binds
    @ViewModelKey
    @IntoMap
    public abstract ViewModel IsEnabledMessage(InsightsViewModel p0);

    @FragmentScope
    @Binds
    public abstract InsightInteractor IsEnabledMessage(InsightInteractorImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/di/InsightsFragmentModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/presentation/InsightsFragment;", "p0", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/presentation/InsightsFragment;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @FragmentScope
        @Named(IsEnabledMessage = "IsNews")
        public final boolean IsEnabledMessage(InsightsFragment p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                FragmentExtensionsKt.IsEnabledMessage(p0, "EXTRA_IS_NEWS");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            boolean zIsEnabledMessage = FragmentExtensionsKt.IsEnabledMessage(p0, "EXTRA_IS_NEWS");
            int i3 = FlutterError + 101;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return zIsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @FragmentScope
    @Named(IsEnabledMessage = "IsNews")
    public static final boolean ColorUtilsCompanion(InsightsFragment insightsFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessage(insightsFragment);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean zIsEnabledMessage = INSTANCE.IsEnabledMessage(insightsFragment);
        int i3 = IsEnabledMessageCompanion + 89;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 45 / 0;
        }
        return zIsEnabledMessage;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 53;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
