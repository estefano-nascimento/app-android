package br.com.xpinc.stock.analysis.watchlist.add.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.analysis.watchlist.add.data.AddSymbolRepository;
import br.com.xpinc.stock.analysis.watchlist.add.data.AddSymbolRepositoryImpl;
import br.com.xpinc.stock.analysis.watchlist.add.data.service.AddSymbolService;
import br.com.xpinc.stock.analysis.watchlist.add.domain.AddSymbolAnalytics;
import br.com.xpinc.stock.analysis.watchlist.add.domain.AddSymbolAnalyticsImpl;
import br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolViewModel;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/add/di/AddSymbolModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/watchlist/add/presentation/AddSymbolViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/add/data/AddSymbolRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/add/data/AddSymbolRepository;", "FlutterError", "(Lbr/com/xpinc/stock/analysis/watchlist/add/data/AddSymbolRepositoryImpl;)Lbr/com/xpinc/stock/analysis/watchlist/add/data/AddSymbolRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/add/domain/AddSymbolAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/add/domain/AddSymbolAnalytics;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/add/domain/AddSymbolAnalyticsImpl;)Lbr/com/xpinc/stock/analysis/watchlist/add/domain/AddSymbolAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AddSymbolModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(AddSymbolViewModel p0);

    @Binds
    public abstract AddSymbolRepository FlutterError(AddSymbolRepositoryImpl p0);

    @Binds
    public abstract AddSymbolAnalytics IsEnabledMessageCompanion(AddSymbolAnalyticsImpl p0);

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\tH\u0007¢\u0006\u0004\b\u000f\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/add/di/AddSymbolModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/add/data/service/AddSymbolService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/analysis/watchlist/add/data/service/AddSymbolService;", "Lio/reactivex/subjects/PublishSubject;", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "FlutterError", "()Lio/reactivex/subjects/PublishSubject;", "", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final AddSymbolService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 31;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(AddSymbolService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            AddSymbolService addSymbolService = (AddSymbolService) objIsEnabledMessage;
            int i4 = FlutterError + 83;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return addSymbolService;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "PublisherSubjectList")
        @ActivityScope
        public final PublishSubject<List<QuoteSearchItem>> FlutterError() {
            int i = 2 % 2;
            int i2 = FlutterError + 109;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullExpressionValue(PublishSubject.IsEnabledMessage(), "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            PublishSubject<List<QuoteSearchItem>> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
            int i3 = FlutterError + 9;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return publishSubjectIsEnabledMessage;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "PublisherSearchTextChanged")
        @ActivityScope
        public final PublishSubject<String> ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 73;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullExpressionValue(PublishSubject.IsEnabledMessage(), "");
                throw null;
            }
            PublishSubject<String> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
            int i3 = ColorUtilsCompanion + 63;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return publishSubjectIsEnabledMessage;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "PublisherSubjectList")
    @ActivityScope
    public static final PublishSubject<List<QuoteSearchItem>> IsEnabledMessageCompanion() {
        PublishSubject<List<QuoteSearchItem>> publishSubjectFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            publishSubjectFlutterError = INSTANCE.FlutterError();
            int i3 = 35 / 0;
        } else {
            publishSubjectFlutterError = INSTANCE.FlutterError();
        }
        int i4 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectFlutterError;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "PublisherSearchTextChanged")
    @ActivityScope
    public static final PublishSubject<String> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubjectColorUtilsCompanion = INSTANCE.ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        return publishSubjectColorUtilsCompanion;
    }

    @Provides
    @JvmStatic
    public static final AddSymbolService FlutterError(Retrofit retrofit) {
        AddSymbolService addSymbolServiceColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            addSymbolServiceColorUtils = INSTANCE.ColorUtils(retrofit);
            int i3 = 31 / 0;
        } else {
            addSymbolServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        }
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return addSymbolServiceColorUtils;
    }

    static {
        int i = IsEnabledMessageCompanion + 117;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 2 / 0;
        }
    }
}
