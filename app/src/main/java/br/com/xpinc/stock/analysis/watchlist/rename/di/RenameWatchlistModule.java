package br.com.xpinc.stock.analysis.watchlist.rename.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.analysis.watchlist.rename.data.RenameWatchlistRepository;
import br.com.xpinc.stock.analysis.watchlist.rename.data.RenameWatchlistRepositoryImpl;
import br.com.xpinc.stock.analysis.watchlist.rename.data.service.RenameWatchlistService;
import br.com.xpinc.stock.analysis.watchlist.rename.domain.RenameWatchlistAnalytics;
import br.com.xpinc.stock.analysis.watchlist.rename.domain.RenameWatchlistAnalyticsImpl;
import br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/rename/di/RenameWatchlistModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/stock/analysis/watchlist/rename/presentation/RenameWatchlistViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/rename/data/RenameWatchlistRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/rename/data/RenameWatchlistRepository;", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/watchlist/rename/data/RenameWatchlistRepositoryImpl;)Lbr/com/xpinc/stock/analysis/watchlist/rename/data/RenameWatchlistRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/rename/domain/RenameWatchlistAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/rename/domain/RenameWatchlistAnalytics;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/rename/domain/RenameWatchlistAnalyticsImpl;)Lbr/com/xpinc/stock/analysis/watchlist/rename/domain/RenameWatchlistAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RenameWatchlistModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract RenameWatchlistRepository ColorUtils(RenameWatchlistRepositoryImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(RenameWatchlistViewModel p0);

    @Binds
    public abstract RenameWatchlistAnalytics IsEnabledMessageCompanion(RenameWatchlistAnalyticsImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/rename/di/RenameWatchlistModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/rename/data/service/RenameWatchlistService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/analysis/watchlist/rename/data/service/RenameWatchlistService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final RenameWatchlistService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 109;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(RenameWatchlistService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            RenameWatchlistService renameWatchlistService = (RenameWatchlistService) objIsEnabledMessage;
            int i4 = IsEnabledMessage + 75;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return renameWatchlistService;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final RenameWatchlistService IsEnabledMessageCompanion(Retrofit retrofit) {
        RenameWatchlistService renameWatchlistServiceColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            renameWatchlistServiceColorUtils = INSTANCE.ColorUtils(retrofit);
            int i3 = 26 / 0;
        } else {
            renameWatchlistServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        }
        int i4 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return renameWatchlistServiceColorUtils;
    }

    static {
        int i = IsEnabledMessage + 97;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 68 / 0;
        }
    }
}
