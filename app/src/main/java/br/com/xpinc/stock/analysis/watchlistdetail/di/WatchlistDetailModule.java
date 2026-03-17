package br.com.xpinc.stock.analysis.watchlistdetail.di;

import android.content.Intent;
import android.net.Uri;
import androidx.view.MutableLiveData;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.analysis.watchlistdetail.data.WarningConfig;
import br.com.xpinc.stock.analysis.watchlistdetail.data.WarningConfigImpl;
import br.com.xpinc.stock.analysis.watchlistdetail.data.WatchlistDetailRepository;
import br.com.xpinc.stock.analysis.watchlistdetail.data.WatchlistDetailRepositoryImpl;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import br.com.xpinc.stock.analysis.watchlistdetail.data.service.WatchlistDetailService;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.IWatchlistDetailAnalytics;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailAnalyticsImpl;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractor;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.WatchlistDetailInteractorImpl;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailViewModel;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.commonsui.selectionfilter.LoadingSelectionViewModelState;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0015H'¢\u0006\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/di/WatchlistDetailModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailInteractorImpl;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailInteractor;", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailInteractorImpl;)Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailInteractor;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WatchlistDetailRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WatchlistDetailRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WatchlistDetailRepositoryImpl;)Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WatchlistDetailRepository;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/IWatchlistDetailAnalytics;", "FlutterError", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailAnalyticsImpl;)Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/IWatchlistDetailAnalytics;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WarningConfigImpl;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WarningConfig;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WarningConfigImpl;)Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WarningConfig;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WatchlistDetailModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Binds
    @ActivityScope
    public abstract WatchlistDetailInteractor ColorUtils(WatchlistDetailInteractorImpl p0);

    @Binds
    @ActivityScope
    public abstract WarningConfig ColorUtilsCompanion(WarningConfigImpl p0);

    @Binds
    @ActivityScope
    public abstract IWatchlistDetailAnalytics FlutterError(WatchlistDetailAnalyticsImpl p0);

    @Binds
    @ActivityScope
    public abstract WatchlistDetailRepository IsEnabledMessage(WatchlistDetailRepositoryImpl p0);

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel IsEnabledMessageCompanion(WatchlistDetailViewModel p0);

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0007¢\u0006\u0004\b\u0007\u0010\u0014J\u0017\u0010\f\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\f\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/di/WatchlistDetailModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailActivity;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/WatchlistDetailActivity;)Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "FlutterError", "()Lbr/com/xpinc/mobile/commons/livedata/SingleLiveEvent;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState;", "ColorUtils", "()Landroidx/lifecycle/MutableLiveData;", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;", "()Lio/reactivex/subjects/BehaviorSubject;", "Lretrofit2/Retrofit;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/service/WatchlistDetailService;", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/analysis/watchlistdetail/data/service/WatchlistDetailService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final String IsEnabledMessageCompanion(WatchlistDetailActivity p0) {
            Uri data;
            String queryParameter;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i2 % 128;
            try {
                if (i2 % 2 != 0) {
                    Intrinsics.checkNotNullParameter(p0, "");
                    ActivityExtensionsKt.IsEnabledMessageCompanion(p0, "QUOTE_NAME");
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Intrinsics.checkNotNullParameter(p0, "");
                String strIsEnabledMessageCompanion = ActivityExtensionsKt.IsEnabledMessageCompanion(p0, "QUOTE_NAME");
                int i3 = ColorUtilsCompanion + 71;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return strIsEnabledMessageCompanion;
            } catch (Exception unused) {
                Intent intent = p0.getIntent();
                return (intent == null || (data = intent.getData()) == null || (queryParameter = data.getQueryParameter("productName")) == null) ? "" : queryParameter;
            }
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final SingleLiveEvent<List<SimpleVO>> FlutterError() {
            int i = 2 % 2;
            SingleLiveEvent<List<SimpleVO>> singleLiveEvent = new SingleLiveEvent<>();
            int i2 = ColorUtilsCompanion + 123;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return singleLiveEvent;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final MutableLiveData<LoadingSelectionViewModelState> ColorUtils() {
            int i = 2 % 2;
            MutableLiveData<LoadingSelectionViewModelState> mutableLiveData = new MutableLiveData<>();
            int i2 = IsEnabledMessage + 41;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return mutableLiveData;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "PublisherSubjectInsight")
        @ActivityScope
        public final BehaviorSubject<InsightContent> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullExpressionValue(BehaviorSubject.FlutterError(), "");
                throw null;
            }
            BehaviorSubject<InsightContent> behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
            Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
            int i3 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return behaviorSubjectFlutterError;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final WatchlistDetailService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(WatchlistDetailService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(WatchlistDetailService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            WatchlistDetailService watchlistDetailService = (WatchlistDetailService) objIsEnabledMessage2;
            int i3 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 39 / 0;
            }
            return watchlistDetailService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final MutableLiveData<LoadingSelectionViewModelState> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        MutableLiveData<LoadingSelectionViewModelState> mutableLiveDataColorUtils = INSTANCE.ColorUtils();
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return mutableLiveDataColorUtils;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final SingleLiveEvent<List<SimpleVO>> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent<List<SimpleVO>> singleLiveEventFlutterError = INSTANCE.FlutterError();
        int i4 = IsEnabledMessage + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return singleLiveEventFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "PublisherSubjectInsight")
    @ActivityScope
    public static final BehaviorSubject<InsightContent> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessageCompanion();
            throw null;
        }
        BehaviorSubject<InsightContent> behaviorSubjectIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion();
        int i3 = IsEnabledMessage + 93;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return behaviorSubjectIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    public static final String ColorUtils(WatchlistDetailActivity watchlistDetailActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(watchlistDetailActivity);
        int i4 = ColorUtils + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return strIsEnabledMessageCompanion;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final WatchlistDetailService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WatchlistDetailService watchlistDetailServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = IsEnabledMessage + 65;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 94 / 0;
        }
        return watchlistDetailServiceFlutterError;
    }

    static {
        int i = ColorUtilsCompanion + 107;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
