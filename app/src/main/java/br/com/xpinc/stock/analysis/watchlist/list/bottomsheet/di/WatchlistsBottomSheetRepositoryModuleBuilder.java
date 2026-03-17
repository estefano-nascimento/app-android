package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.di;

import android.os.Bundle;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepository;
import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp;
import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.service.WatchlistsBottomSheetService;
import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistBottomSheetViewModel;
import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/di/WatchlistsBottomSheetRepositoryModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/WatchlistsBottomSheetRepositoryImp;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/WatchlistsBottomSheetRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/WatchlistsBottomSheetRepositoryImp;)Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/WatchlistsBottomSheetRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetViewModel;", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WatchlistsBottomSheetRepositoryModuleBuilder {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(WatchlistBottomSheetViewModel p0);

    @Binds
    public abstract WatchlistsBottomSheetRepository IsEnabledMessageCompanion(WatchlistsBottomSheetRepositoryImp p0);

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0007\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/di/WatchlistsBottomSheetRepositoryModuleBuilder$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/service/WatchlistsBottomSheetService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/service/WatchlistsBottomSheetService;", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistsBottomSheetFragment;", "", "(Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistsBottomSheetFragment;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final WatchlistsBottomSheetService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(WatchlistsBottomSheetService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(WatchlistsBottomSheetService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            WatchlistsBottomSheetService watchlistsBottomSheetService = (WatchlistsBottomSheetService) objIsEnabledMessage2;
            int i3 = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return watchlistsBottomSheetService;
        }

        @Provides
        @JvmStatic
        public final String ColorUtils(WatchlistsBottomSheetFragment p0) {
            String str = "";
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Bundle arguments = p0.getArguments();
            if (arguments != null) {
                int i2 = IsEnabledMessage + 27;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                String string = arguments.getString("selected_id");
                if (string != null) {
                    str = string;
                }
            }
            int i4 = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final String IsEnabledMessage(WatchlistsBottomSheetFragment watchlistsBottomSheetFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtils(watchlistsBottomSheetFragment);
            throw null;
        }
        String strColorUtils = INSTANCE.ColorUtils(watchlistsBottomSheetFragment);
        int i3 = IsEnabledMessageCompanion + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtils;
    }

    @Provides
    @JvmStatic
    public static final WatchlistsBottomSheetService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WatchlistsBottomSheetService watchlistsBottomSheetServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return watchlistsBottomSheetServiceColorUtils;
    }

    static {
        int i = IsEnabledMessage + 67;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
