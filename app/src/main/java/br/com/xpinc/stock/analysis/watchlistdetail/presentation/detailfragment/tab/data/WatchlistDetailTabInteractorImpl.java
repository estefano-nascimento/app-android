package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.data;

import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import io.reactivex.Single;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/data/WatchlistDetailTabInteractorImpl;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/data/WatchlistDetailTabInteractor;", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;", "p0", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p1", "<init>", "(Lio/reactivex/subjects/BehaviorSubject;Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;)V", "Lio/reactivex/Single;", "ColorUtils", "()Lio/reactivex/Single;", "", "IsEnabledMessage", "()V", "FlutterError", "Lio/reactivex/subjects/BehaviorSubject;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistDetailTabInteractorImpl implements WatchlistDetailTabInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final BehaviorSubject<InsightContent> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource IsEnabledMessageCompanion;

    @Inject
    public WatchlistDetailTabInteractorImpl(@Named(IsEnabledMessage = "PublisherSubjectInsight") BehaviorSubject<InsightContent> behaviorSubject, ExchangeQuoteDataSource exchangeQuoteDataSource) {
        Intrinsics.checkNotNullParameter(behaviorSubject, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        this.ColorUtilsCompanion = behaviorSubject;
        this.IsEnabledMessageCompanion = exchangeQuoteDataSource;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.data.WatchlistDetailTabInteractor
    public final Single<InsightContent> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(this.ColorUtilsCompanion.firstOrError(), "");
            obj.hashCode();
            throw null;
        }
        Single<InsightContent> singleFirstOrError = this.ColorUtilsCompanion.firstOrError();
        Intrinsics.checkNotNullExpressionValue(singleFirstOrError, "");
        int i3 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return singleFirstOrError;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.data.WatchlistDetailTabInteractor
    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        int i3 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.data.WatchlistDetailTabInteractor
    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
