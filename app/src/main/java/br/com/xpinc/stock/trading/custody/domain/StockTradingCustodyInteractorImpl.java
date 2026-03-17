package br.com.xpinc.stock.trading.custody.domain;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel$$ExternalSyntheticLambda56;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.data.ExchangeBookingDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSource;
import br.com.xpinc.stock.exchange.data.ExchangePositionDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import br.com.xpinc.stock.exchange.data.ExchangeSecurityListDataSource;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockPositionAveragePriceResponse;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Custody;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.QuoteKt;
import br.com.xpinc.stock.exchange.domain.model.SecurityList;
import br.com.xpinc.stock.exchange.domain.model.StockCustody;
import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.exchange.domain.model.StockPositionAveragePrice;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import br.com.xpinc.stock.trading.custody.domain.model.StockTradingCustody;
import com.dynatrace.android.agent.Global;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00150\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0019\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0018*\b\u0012\u0004\u0012\u00020\u00180\u00150\u00150\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001b\u001a\f\u0012\b\u0012\u0006*\u00020\u001a0\u001a0\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u0017J!\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00150\u00150\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0014H\u0016¢\u0006\u0004\b#\u0010\u0017J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010*\u001a\u00020,2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0015H\u0002¢\u0006\u0004\b*\u0010-J;\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00150\u00150\u00142\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b#\u0010.J\r\u0010/\u001a\u00020,¢\u0006\u0004\b/\u00100J+\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00150\u00150\u00142\b\u0010\u0003\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b\u0019\u00102J!\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00150\u00150\u0014H\u0000¢\u0006\u0004\b3\u0010\u0017J\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020\u00180\u001cH\u0016¢\u0006\u0004\b4\u0010\u001eJ\u000f\u0010*\u001a\u000205H\u0016¢\u0006\u0004\b*\u00106J\u0015\u00108\u001a\b\u0012\u0004\u0012\u0002070\u0014H\u0016¢\u0006\u0004\b8\u0010\u0017J\u0015\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u0014H\u0002¢\u0006\u0004\b:\u0010\u0017J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u0002010;H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\b\u0012\u0004\u0012\u0002070\u001cH\u0016¢\u0006\u0004\bA\u0010\u001eJ\u0017\u0010\u001b\u001a\u0002072\u0006\u0010\u0003\u001a\u000201H\u0016¢\u0006\u0004\b\u001b\u0010BR\u0014\u0010*\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010CR\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010DR\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010ER\u0014\u0010\u0016\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010FR\u0014\u0010\u001b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010GR\u0014\u0010&\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010HR\u0014\u0010(\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010IR\u0014\u0010\u001d\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010JR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010ER\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002010K8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\bA\u0010LR\u0018\u0010:\u001a\u0004\u0018\u0001098\u0000@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b*\u0010MR\u0018\u0010<\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b#\u0010NR\u0018\u0010?\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u001b\u0010NR\u0018\u0010A\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u0016\u0010OR\u0018\u00104\u001a\u0004\u0018\u00010P8\u0000@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u0019\u0010Q"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractorImpl;", "Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractor;", "Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "p0", "Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;", "p1", "", "p2", "Landroid/content/res/Resources;", "p3", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p4", "Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSource;", "p5", "Lbr/com/xpinc/stock/exchange/data/ExchangeSecurityListDataSource;", "p6", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "p7", "<init>", "(Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;Ljava/lang/String;Landroid/content/res/Resources;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSource;Lbr/com/xpinc/stock/exchange/data/ExchangeSecurityListDataSource;Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;)V", "Lio/reactivex/Single;", "", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;", "IsEnabledMessage", "Lio/reactivex/Flowable;", "Messages_gKt", "()Lio/reactivex/Flowable;", "", "ToggleMessageCompanion", "()Z", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "ColorUtils", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "WakelockPlusApiCompanion", "()Lio/reactivex/Observable;", "WakelockPlusApi", "()Ljava/lang/String;", "FlutterError", "(Lbr/com/xpinc/stock/exchange/domain/model/Custody;)Ljava/lang/String;", "", "(Ljava/util/List;)V", "(Ljava/util/List;Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;)Lio/reactivex/Single;", "ICustomTabsCallback", "()V", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)Lio/reactivex/Single;", "_CREATION", "WakelockPlusApiCompanioncodec2", "", "()D", "Lbr/com/xpinc/stock/trading/custody/domain/model/StockTradingCustody;", "ToggleMessage", "Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "WakelockPlusApiCodec", "Lio/reactivex/Maybe;", "ArtificialStackFrames", "()Lio/reactivex/Maybe;", "Lio/reactivex/Completable;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Lio/reactivex/Completable;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)Lbr/com/xpinc/stock/trading/custody/domain/model/StockTradingCustody;", "Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;", "Ljava/lang/String;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/stock/exchange/data/ExchangePositionDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeSecurityListDataSource;", "Lbr/com/xpinc/stock/exchange/data/ExchangeQuoteDataSource;", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/MutableLiveData;", "Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;", "Lbr/com/xpinc/stock/exchange/domain/model/StockPositionAveragePrice;", "Lbr/com/xpinc/stock/exchange/domain/model/StockPositionAveragePrice;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingCustodyInteractorImpl implements StockTradingCustodyInteractor {
    private static int ICustomTabsCallback = 0;
    private static int _BOUNDARY = 1;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public Custody ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public StockPositionAveragePriceResponse WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public StockPosition WakelockPlusApiCodec;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public Custody WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public StockPositionAveragePrice WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private String ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final ExchangeBookingDataSource IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final ExchangeOrderDataSource FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final ExchangeQuoteDataSource Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final RemoteConfigRepository IsEnabledMessage;
    private final ExchangePositionDataSource WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final ExchangeSecurityListDataSource WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MutableLiveData<Quote> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Resources ColorUtilsCompanion;

    @Inject
    public StockTradingCustodyInteractorImpl(ExchangeOrderDataSource exchangeOrderDataSource, ExchangeBookingDataSource exchangeBookingDataSource, String str, Resources resources, RemoteConfigRepository remoteConfigRepository, ExchangePositionDataSource exchangePositionDataSource, ExchangeSecurityListDataSource exchangeSecurityListDataSource, ExchangeQuoteDataSource exchangeQuoteDataSource) {
        Intrinsics.checkNotNullParameter(exchangeOrderDataSource, "");
        Intrinsics.checkNotNullParameter(exchangeBookingDataSource, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(exchangePositionDataSource, "");
        Intrinsics.checkNotNullParameter(exchangeSecurityListDataSource, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteDataSource, "");
        this.FlutterError = exchangeOrderDataSource;
        this.IsEnabledMessageCompanion = exchangeBookingDataSource;
        this.ColorUtils = str;
        this.ColorUtilsCompanion = resources;
        this.IsEnabledMessage = remoteConfigRepository;
        this.WakelockPlusApiCompanion = exchangePositionDataSource;
        this.WakelockPlusApi = exchangeSecurityListDataSource;
        this.Messages_gKt = exchangeQuoteDataSource;
        this.ToggleMessageCompanion = "";
        this.ToggleMessage = new MutableLiveData<>();
    }

    private static final SingleSource WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 123;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = ICustomTabsCallback + 95;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final Single<List<List<String>>> ColorUtilsCompanion() {
        int i = 2 % 2;
        Single<Double> singleFlutterError = this.IsEnabledMessageCompanion.FlutterError(this.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda16
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 75;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = StockTradingCustodyInteractorImpl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Double) obj);
                int i5 = IsEnabledMessageCompanion + 5;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceIsEnabledMessageCompanion;
                }
                throw null;
            }
        };
        Single singleFlatMap = singleFlutterError.flatMap(new Function() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda17
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    StockTradingCustodyInteractorImpl.FlutterError(function1, obj);
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceFlutterError = StockTradingCustodyInteractorImpl.FlutterError(function1, obj);
                int i4 = FlutterError + 111;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleSourceFlutterError;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = ICustomTabsCallback + 51;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 9;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Custody custody = (Custody) function1.invoke(obj);
        int i4 = ICustomTabsCallback + 75;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 62 / 0;
        }
        return custody;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0045, code lost:
    
        return (br.com.xpinc.stock.exchange.domain.model.Custody) r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.stock.exchange.domain.model.Custody IsEnabledMessageCompanion(br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl r5, java.util.List r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl._BOUNDARY
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl.ICustomTabsCallback = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L1a:
            boolean r1 = r6.hasNext()
            r1 = r1 ^ 1
            r2 = 0
            if (r1 == 0) goto L24
            goto L43
        L24:
            java.lang.Object r1 = r6.next()
            r3 = r1
            br.com.xpinc.stock.exchange.domain.model.Custody r3 = (br.com.xpinc.stock.exchange.domain.model.Custody) r3
            java.lang.String r4 = r5.ColorUtils
            java.lang.String r3 = r3.getStock()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            if (r3 == 0) goto L1a
            int r5 = br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl.ICustomTabsCallback
            int r5 = r5 + 15
            int r6 = r5 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl._BOUNDARY = r6
            int r5 = r5 % r0
            if (r5 == 0) goto L46
            r2 = r1
        L43:
            br.com.xpinc.stock.exchange.domain.model.Custody r2 = (br.com.xpinc.stock.exchange.domain.model.Custody) r2
            return r2
        L46:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl.IsEnabledMessageCompanion(br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl, java.util.List):br.com.xpinc.stock.exchange.domain.model.Custody");
    }

    private static final List ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 107;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final List IsEnabledMessageCompanion(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, Double d, Custody custody) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 41;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyInteractorImpl, "");
        Intrinsics.checkNotNullParameter(d, "");
        Intrinsics.checkNotNullParameter(custody, "");
        stockTradingCustodyInteractorImpl.ToggleMessageCompanion = FlutterError(custody);
        List<List<String>> listIsEnabledMessageCompanion = StockTradingCustodyMapperKt.IsEnabledMessageCompanion(custody, d.doubleValue(), stockTradingCustodyInteractorImpl.ColorUtilsCompanion);
        int i4 = ICustomTabsCallback + 45;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return listIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object WakelockPlusApiCodec(Object[] objArr) {
        final StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl = (StockTradingCustodyInteractorImpl) objArr[0];
        final Double d = (Double) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyInteractorImpl, "");
        Intrinsics.checkNotNullParameter(d, "");
        Single<List<Custody>> singleIsEnabledMessage = stockTradingCustodyInteractorImpl.FlutterError.IsEnabledMessage(stockTradingCustodyInteractorImpl.ColorUtils, TradeModule.SWING_TRADE);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 87;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Custody custodyIsEnabledMessage = StockTradingCustodyInteractorImpl.IsEnabledMessage(this.IsEnabledMessageCompanion, (List) obj);
                int i5 = IsEnabledMessage + 101;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return custodyIsEnabledMessage;
            }
        };
        Single<R> map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 99;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Custody custodyToggleMessage = StockTradingCustodyInteractorImpl.ToggleMessage(function1, obj);
                if (i4 != 0) {
                    int i5 = 42 / 0;
                }
                return custodyToggleMessage;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                List listColorUtilsCompanion = StockTradingCustodyInteractorImpl.ColorUtilsCompanion(this.FlutterError, d, (Custody) obj);
                int i5 = ColorUtils + 17;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return listColorUtilsCompanion;
                }
                throw null;
            }
        };
        Single singleOnErrorReturn = map.map(new Function() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                List listColorUtils;
                int i2 = 2 % 2;
                int i3 = FlutterError + 39;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    listColorUtils = StockTradingCustodyInteractorImpl.ColorUtils(function12, obj);
                    int i4 = 33 / 0;
                } else {
                    listColorUtils = StockTradingCustodyInteractorImpl.ColorUtils(function12, obj);
                }
                int i5 = FlutterError + 65;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 95 / 0;
                }
                return listColorUtils;
            }
        }).onErrorReturn(new Function() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda13
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                List listColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    listColorUtilsCompanion = StockTradingCustodyInteractorImpl.ColorUtilsCompanion(this.FlutterError, (Throwable) obj);
                    int i4 = 25 / 0;
                } else {
                    listColorUtilsCompanion = StockTradingCustodyInteractorImpl.ColorUtilsCompanion(this.FlutterError, (Throwable) obj);
                }
                int i5 = IsEnabledMessage + 1;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return listColorUtilsCompanion;
                }
                throw null;
            }
        });
        int i2 = _BOUNDARY + 83;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
        }
        return singleOnErrorReturn;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0(Object[] objArr) {
        StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl = (StockTradingCustodyInteractorImpl) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 13;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyInteractorImpl, "");
        Intrinsics.checkNotNullParameter(th, "");
        stockTradingCustodyInteractorImpl.ToggleMessageCompanion = Global.HYPHEN;
        List<List<String>> listIsEnabledMessage = StockTradingCustodyMapperKt.IsEnabledMessage(stockTradingCustodyInteractorImpl.ColorUtilsCompanion);
        int i4 = ICustomTabsCallback + 73;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return listIsEnabledMessage;
    }

    private static final List WakelockPlusApiCodec(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 35;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final Single<List<Custody>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Single<List<Custody>> singleIsEnabledMessage = this.FlutterError.IsEnabledMessage(this.ColorUtils, null);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                List list = (List) StockTradingCustodyInteractorImpl.FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -884237978, new Object[]{this.ColorUtils, (List) obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 884237984);
                int i5 = FlutterError + 101;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return list;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                List list;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 23;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    list = (List) StockTradingCustodyInteractorImpl.FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1887111969, new Object[]{function1, obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1887111971);
                    int i4 = 99 / 0;
                } else {
                    list = (List) StockTradingCustodyInteractorImpl.FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1887111969, new Object[]{function1, obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1887111971);
                }
                int i5 = FlutterError + 19;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return list;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ICustomTabsCallback + 5;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final StockPositionAveragePriceResponse ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 7;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (StockPositionAveragePriceResponse) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final Single<StockPositionAveragePriceResponse> IsEnabledMessage() {
        int i = 2 % 2;
        Single<List<StockPositionAveragePriceResponse>> singleIsEnabledMessage = this.FlutterError.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda14
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 85;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockPositionAveragePriceResponse stockPositionAveragePriceResponseColorUtilsCompanion = StockTradingCustodyInteractorImpl.ColorUtilsCompanion(this.IsEnabledMessage, (List) obj);
                int i5 = FlutterError + 31;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 87 / 0;
                }
                return stockPositionAveragePriceResponseColorUtilsCompanion;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda15
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 75;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockPositionAveragePriceResponse stockPositionAveragePriceResponse = (StockPositionAveragePriceResponse) StockTradingCustodyInteractorImpl.FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -749012445, new Object[]{function1, obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 749012445);
                int i5 = FlutterError + 53;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 39 / 0;
                }
                return stockPositionAveragePriceResponse;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ICustomTabsCallback + 25;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final StockPositionAveragePriceResponse FlutterError(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, List list) {
        Object next;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyInteractorImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i2 = _BOUNDARY + 79;
        while (true) {
            ICustomTabsCallback = i2 % 128;
            int i3 = i2 % 2;
            while (it.hasNext()) {
                int i4 = ICustomTabsCallback + 99;
                _BOUNDARY = i4 % 128;
                int i5 = i4 % 2;
                next = it.next();
                if (!Intrinsics.areEqual(((StockPositionAveragePriceResponse) next).getSymbol(), stockTradingCustodyInteractorImpl.ColorUtils)) {
                }
            }
            return (StockPositionAveragePriceResponse) CollectionsKt.first((List) arrayList);
            arrayList.add(next);
            i2 = _BOUNDARY + 27;
        }
    }

    private static final Publisher ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 125;
        _BOUNDARY = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Publisher publisher = (Publisher) function1.invoke(obj);
        int i3 = ICustomTabsCallback + 69;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return publisher;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final Flowable<List<List<String>>> Messages_gKt() {
        int i = 2 % 2;
        Flowable<Custody> flowableWakelockPlusApiCompanion = this.FlutterError.WakelockPlusApiCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda21
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Publisher publisherFlutterError = StockTradingCustodyInteractorImpl.FlutterError(this.FlutterError, (Custody) obj);
                int i5 = IsEnabledMessageCompanion + 69;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return publisherFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Flowable flowableFlatMap = flowableWakelockPlusApiCompanion.flatMap(new Function() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTradingCustodyInteractorImpl.IsEnabledMessageCompanion(function1, obj);
                    throw null;
                }
                Publisher publisherIsEnabledMessageCompanion = StockTradingCustodyInteractorImpl.IsEnabledMessageCompanion(function1, obj);
                int i4 = ColorUtilsCompanion + 73;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return publisherIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(flowableFlatMap, "");
        int i2 = _BOUNDARY + 13;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return flowableFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List ICustomTabsCallbackDefault(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 99;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = _BOUNDARY + 101;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final List IsEnabledMessage(Custody custody, StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, Double d) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 7;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(custody, "");
        Intrinsics.checkNotNullParameter(stockTradingCustodyInteractorImpl, "");
        Intrinsics.checkNotNullParameter(d, "");
        List<List<String>> listIsEnabledMessageCompanion = StockTradingCustodyMapperKt.IsEnabledMessageCompanion(custody, d.doubleValue(), stockTradingCustodyInteractorImpl.ColorUtilsCompanion);
        int i4 = _BOUNDARY + 83;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return listIsEnabledMessageCompanion;
    }

    private static final Publisher ColorUtils(final StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, final Custody custody) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyInteractorImpl, "");
        Intrinsics.checkNotNullParameter(custody, "");
        Single<Double> singleFlutterError = stockTradingCustodyInteractorImpl.IsEnabledMessageCompanion.FlutterError(stockTradingCustodyInteractorImpl.ColorUtils);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda18
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                List listIsEnabledMessageCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 95;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    listIsEnabledMessageCompanion = StockTradingCustodyInteractorImpl.IsEnabledMessageCompanion(custody, stockTradingCustodyInteractorImpl, (Double) obj);
                    int i4 = 26 / 0;
                } else {
                    listIsEnabledMessageCompanion = StockTradingCustodyInteractorImpl.IsEnabledMessageCompanion(custody, stockTradingCustodyInteractorImpl, (Double) obj);
                }
                int i5 = ColorUtilsCompanion + 77;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 84 / 0;
                }
                return listIsEnabledMessageCompanion;
            }
        };
        Flowable flowable = singleFlutterError.map(new Function() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda19
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 85;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                List listWakelockPlusApiCompanion = StockTradingCustodyInteractorImpl.WakelockPlusApiCompanion(function1, obj);
                int i5 = ColorUtils + 19;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return listWakelockPlusApiCompanion;
            }
        }).toFlowable();
        int i2 = _BOUNDARY + 19;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 54 / 0;
        }
        return flowable;
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final boolean ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 103;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        boolean zFlutterError = this.FlutterError.FlutterError();
        int i4 = _BOUNDARY + 125;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            return zFlutterError;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final Single<ConnectionResult> ColorUtils() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 39;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Single<ConnectionResult> singleColorUtils = this.FlutterError.ColorUtils();
        int i4 = _BOUNDARY + 83;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            return singleColorUtils;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final Observable<StockExchangeConnectionState> WakelockPlusApiCompanion() {
        Observable<StockExchangeConnectionState> observableIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 75;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            observableIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
            int i3 = 17 / 0;
        } else {
            observableIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion();
        }
        int i4 = _BOUNDARY + 51;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return observableIsEnabledMessageCompanion;
    }

    private static String FlutterError(Custody p0) {
        int i = 2 % 2;
        if (p0 != null) {
            int i2 = ICustomTabsCallback + 13;
            _BOUNDARY = i2 % 128;
            if (i2 % 2 == 0) {
                Integer.valueOf((int) p0.getQuantity()).toString();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String string = Integer.valueOf((int) p0.getQuantity()).toString();
            if (string != null) {
                return string;
            }
        }
        int i3 = _BOUNDARY + 47;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        return Global.HYPHEN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a4, code lost:
    
        r6.ArtificialStackFrames = (br.com.xpinc.stock.exchange.domain.model.Custody) r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(java.util.List<br.com.xpinc.stock.exchange.domain.model.Custody> r7) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl.FlutterError(java.util.List):void");
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final Single<List<List<String>>> ColorUtils(List<Custody> p0, StockPositionAveragePriceResponse p1) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 33;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = p1;
            FlutterError(p0);
            ICustomTabsCallback();
            return _CREATION();
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = p1;
        FlutterError(p0);
        ICustomTabsCallback();
        int i3 = 79 / 0;
        return _CREATION();
    }

    private void ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = _BOUNDARY;
        int i3 = i2 + 1;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        StockPosition stockPosition = this.WakelockPlusApiCodec;
        if (stockPosition != null) {
            int i5 = i2 + 87;
            ICustomTabsCallback = i5 % 128;
            if (i5 % 2 == 0) {
                stockPosition.updateAveragePrice(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            } else {
                stockPosition.updateAveragePrice(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                int i6 = 51 / 0;
            }
        }
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final Single<List<List<String>>> IsEnabledMessageCompanion(Quote p0) {
        Double lastPrice;
        int i = 2 % 2;
        this.ToggleMessage.setValue(p0);
        Quote value = this.ToggleMessage.getValue();
        Object obj = null;
        if (value != null && QuoteKt.IsEnabledMessageCompanion(value.getValue())) {
            int i2 = ICustomTabsCallback;
            int i3 = i2 + 31;
            _BOUNDARY = i3 % 128;
            int i4 = i3 % 2;
            StockPosition stockPosition = this.WakelockPlusApiCodec;
            if (stockPosition != null) {
                int i5 = i2 + 37;
                _BOUNDARY = i5 % 128;
                int i6 = i5 % 2;
                lastPrice = stockPosition.getLastPrice();
            } else {
                lastPrice = null;
            }
            if (!Intrinsics.areEqual(lastPrice, value.getValue())) {
                FlutterError((List<Custody>) null);
                StockPosition stockPosition2 = this.WakelockPlusApiCodec;
                if (stockPosition2 != null) {
                    stockPosition2.updateQuote(value);
                }
                ICustomTabsCallback();
            }
        }
        Single<List<List<String>>> single_CREATION = _CREATION();
        int i7 = ICustomTabsCallback + 1;
        _BOUNDARY = i7 % 128;
        if (i7 % 2 != 0) {
            return single_CREATION;
        }
        obj.hashCode();
        throw null;
    }

    private static final List ColorUtils(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 101;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingCustodyInteractorImpl, "");
            Intrinsics.checkNotNullParameter(th, "");
            return StockTradingCustodyMapperKt.IsEnabledMessage(stockTradingCustodyInteractorImpl.ColorUtilsCompanion);
        }
        Intrinsics.checkNotNullParameter(stockTradingCustodyInteractorImpl, "");
        Intrinsics.checkNotNullParameter(th, "");
        StockTradingCustodyMapperKt.IsEnabledMessage(stockTradingCustodyInteractorImpl.ColorUtilsCompanion);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r1
      0x001b: PHI (r1v5 br.com.xpinc.stock.exchange.domain.model.Custody) = (r1v4 br.com.xpinc.stock.exchange.domain.model.Custody), (r1v13 br.com.xpinc.stock.exchange.domain.model.Custody) binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private io.reactivex.Single<java.util.List<java.util.List<java.lang.String>>> _CREATION() {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl._BOUNDARY
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl.ICustomTabsCallback = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xpinc.stock.exchange.domain.model.Custody r1 = r9.ArtificialStackFrames
            r3 = 63
            int r3 = r3 / 0
            if (r1 == 0) goto L71
            goto L1b
        L17:
            br.com.xpinc.stock.exchange.domain.model.Custody r1 = r9.ArtificialStackFrames
            if (r1 == 0) goto L71
        L1b:
            r3 = r1
            br.com.xpinc.stock.exchange.domain.model.StockPosition r1 = r9.WakelockPlusApiCodec
            r4 = 0
            if (r1 == 0) goto L36
            int r2 = r2 + 83
            int r5 = r2 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl._BOUNDARY = r5
            int r2 = r2 % r0
            if (r2 == 0) goto L2f
            java.lang.Double r1 = r1.getTotalQuantity()
            goto L3e
        L2f:
            r1.getTotalQuantity()
            r4.hashCode()
            throw r4
        L36:
            int r2 = r2 + 75
            int r1 = r2 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl._BOUNDARY = r1
            int r2 = r2 % r0
            r1 = r4
        L3e:
            br.com.xpinc.stock.exchange.domain.model.StockPosition r2 = r9.WakelockPlusApiCodec
            if (r2 == 0) goto L48
            java.lang.Double r2 = r2.getTotalAveragePrice()
            r5 = r2
            goto L49
        L48:
            r5 = r4
        L49:
            br.com.xpinc.stock.exchange.domain.model.StockPosition r2 = r9.WakelockPlusApiCodec
            if (r2 == 0) goto L53
            java.lang.Double r2 = r2.getTotalProfitLoss()
            r6 = r2
            goto L54
        L53:
            r6 = r4
        L54:
            br.com.xpinc.stock.exchange.domain.model.StockPosition r2 = r9.WakelockPlusApiCodec
            if (r2 == 0) goto L67
            int r4 = br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl._BOUNDARY
            int r4 = r4 + 81
            int r7 = r4 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl.ICustomTabsCallback = r7
            int r4 = r4 % r0
            java.lang.Double r0 = r2.getTotalPosition()
            r7 = r0
            goto L68
        L67:
            r7 = r4
        L68:
            android.content.res.Resources r8 = r9.ColorUtilsCompanion
            r4 = r1
            java.util.List r0 = br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyMapperKt.IsEnabledMessageCompanion(r3, r4, r5, r6, r7, r8)
            if (r0 != 0) goto L77
        L71:
            android.content.res.Resources r0 = r9.ColorUtilsCompanion
            java.util.List r0 = br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyMapperKt.IsEnabledMessage(r0)
        L77:
            io.reactivex.Single r0 = io.reactivex.Single.just(r0)
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda20 r1 = new br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda20
            r1.<init>()
            io.reactivex.Single r0 = r0.onErrorReturn(r1)
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl._CREATION():io.reactivex.Single");
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final Flowable<Custody> WakelockPlusApiCompanioncodec2() {
        Flowable<Custody> flowableWakelockPlusApiCompanion;
        int i = 2 % 2;
        int i2 = _BOUNDARY + 23;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 != 0) {
            flowableWakelockPlusApiCompanion = this.FlutterError.WakelockPlusApiCompanion();
            int i3 = 52 / 0;
        } else {
            flowableWakelockPlusApiCompanion = this.FlutterError.WakelockPlusApiCompanion();
        }
        int i4 = _BOUNDARY + 39;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return flowableWakelockPlusApiCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessageCompanion(java.lang.Object[] r4) {
        /*
            r0 = 0
            r4 = r4[r0]
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl r4 = (br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl) r4
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl._BOUNDARY
            int r2 = r2 + 97
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl.ICustomTabsCallback = r3
            int r2 = r2 % r1
            br.com.xpinc.stock.exchange.domain.model.StockPosition r4 = r4.WakelockPlusApiCodec
            if (r4 == 0) goto L41
            int r3 = r3 + 103
            int r2 = r3 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl._BOUNDARY = r2
            int r3 = r3 % r1
            java.lang.Double r4 = r4.getTotalQuantity()
            if (r3 != 0) goto L28
            r2 = 90
            int r2 = r2 / r0
            if (r4 == 0) goto L41
            goto L2a
        L28:
            if (r4 == 0) goto L41
        L2a:
            int r0 = br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl.ICustomTabsCallback
            int r0 = r0 + 103
            int r2 = r0 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl._BOUNDARY = r2
            int r0 = r0 % r1
            double r2 = r4.doubleValue()
            int r4 = br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl.ICustomTabsCallback
            int r4 = r4 + 91
            int r0 = r4 % 128
            br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl._BOUNDARY = r0
            int r4 = r4 % r1
            goto L43
        L41:
            r2 = 0
        L43:
            java.lang.Double r4 = java.lang.Double.valueOf(r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl.ToggleMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 49;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        StockTradingCustody stockTradingCustody = (StockTradingCustody) function1.invoke(obj);
        int i3 = ICustomTabsCallback + 103;
        _BOUNDARY = i3 % 128;
        int i4 = i3 % 2;
        return stockTradingCustody;
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final Single<StockTradingCustody> ToggleMessage() {
        int i = 2 % 2;
        Single<StockPosition> singleWakelockPlusApiCodec = WakelockPlusApiCodec();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 11;
                FlutterError = i3 % 128;
                StockPosition stockPosition = (StockPosition) obj;
                Object[] objArr = new Object[1];
                if (i3 % 2 == 0) {
                    objArr[0] = stockPosition;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                objArr[0] = stockPosition;
                StockTradingCustody stockTradingCustody = (StockTradingCustody) StockTradingCustodyInteractorImpl.FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -796485225, objArr, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 796485226);
                int i4 = FlutterError + 39;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 99 / 0;
                }
                return stockTradingCustody;
            }
        };
        Single map = singleWakelockPlusApiCodec.map(new Function() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 51;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    StockTradingCustodyInteractorImpl.IsEnabledMessage(function1, obj);
                    throw null;
                }
                StockTradingCustody stockTradingCustodyIsEnabledMessage = StockTradingCustodyInteractorImpl.IsEnabledMessage(function1, obj);
                int i4 = ColorUtilsCompanion + 57;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return stockTradingCustodyIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ICustomTabsCallback + 21;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 25 / 0;
        }
        return map;
    }

    private static final StockTradingCustody ColorUtils(StockPosition stockPosition) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 37;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPosition, "");
        StockTradingCustody stockTradingCustodyIsEnabledMessageCompanion = StockTradingCustodyMapperKt.IsEnabledMessageCompanion(stockPosition);
        int i4 = ICustomTabsCallback + 105;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingCustodyIsEnabledMessageCompanion;
    }

    private static final StockPosition ColorUtils(Function3 function3, Object obj, Object obj2, Object obj3) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 75;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function3, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(obj2, "");
        Intrinsics.checkNotNullParameter(obj3, "");
        StockPosition stockPosition = (StockPosition) function3.invoke(obj, obj2, obj3);
        int i4 = _BOUNDARY + 97;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return stockPosition;
    }

    private final Single<StockPosition> WakelockPlusApiCodec() {
        int i = 2 % 2;
        Single<StockCustody> singleIsEnabledMessageCompanion = this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(this.ColorUtils);
        Single<SecurityList> singleColorUtilsCompanion = this.WakelockPlusApi.ColorUtilsCompanion(this.ColorUtils);
        Single<StockPositionAveragePrice> singleColorUtils = this.WakelockPlusApiCompanion.ColorUtils(this.ColorUtils);
        final Function3 function3 = new Function3() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 93;
                FlutterError = i3 % 128;
                Object obj4 = null;
                if (i3 % 2 == 0) {
                    obj4.hashCode();
                    throw null;
                }
                StockPosition stockPosition = (StockPosition) StockTradingCustodyInteractorImpl.FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 340390712, new Object[]{this.IsEnabledMessageCompanion, (StockCustody) obj, (SecurityList) obj2, (StockPositionAveragePrice) obj3}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -340390702);
                int i4 = ColorUtilsCompanion + 101;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return stockPosition;
                }
                throw null;
            }
        };
        Single<StockPosition> singleZip = Single.zip(singleIsEnabledMessageCompanion, singleColorUtilsCompanion, singleColorUtils, new io.reactivex.functions.Function3() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda3
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function3
            public final Object apply(Object obj, Object obj2, Object obj3) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 37;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StockPosition stockPositionIsEnabledMessageCompanion = StockTradingCustodyInteractorImpl.IsEnabledMessageCompanion(function3, obj, obj2, obj3);
                int i5 = FlutterError + 69;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return stockPositionIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleZip, "");
        int i2 = ICustomTabsCallback + 101;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 65 / 0;
        }
        return singleZip;
    }

    private static final StockPosition IsEnabledMessage(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, StockCustody stockCustody, SecurityList securityList, StockPositionAveragePrice stockPositionAveragePrice) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 43;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyInteractorImpl, "");
        Intrinsics.checkNotNullParameter(stockCustody, "");
        Intrinsics.checkNotNullParameter(securityList, "");
        Intrinsics.checkNotNullParameter(stockPositionAveragePrice, "");
        StockPosition stockPositionBlockingGet = stockTradingCustodyInteractorImpl.WakelockPlusApiCompanion.ColorUtilsCompanion(stockCustody, securityList).blockingGet();
        stockPositionBlockingGet.updateAveragePrice(stockPositionAveragePrice);
        stockTradingCustodyInteractorImpl.WakelockPlusApiCodec = stockPositionBlockingGet;
        stockTradingCustodyInteractorImpl.WakelockPlusApiCompanioncodec2 = stockPositionAveragePrice;
        int i4 = _BOUNDARY + 85;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            return stockPositionBlockingGet;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final Maybe<Quote> ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 41;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Maybe<Quote> maybeAndThen = this.Messages_gKt.WakelockPlusApi().andThen(this.Messages_gKt.ColorUtilsCompanion(this.ColorUtils));
            Intrinsics.checkNotNullExpressionValue(maybeAndThen, "");
            return maybeAndThen;
        }
        Maybe<Quote> maybeAndThen2 = this.Messages_gKt.WakelockPlusApi().andThen(this.Messages_gKt.ColorUtilsCompanion(this.ColorUtils));
        Intrinsics.checkNotNullExpressionValue(maybeAndThen2, "");
        int i3 = 14 / 0;
        return maybeAndThen2;
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final Completable WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 15;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return this.Messages_gKt.FlutterError(CollectionsKt.listOf(this.ColorUtils));
        }
        this.Messages_gKt.FlutterError(CollectionsKt.listOf(this.ColorUtils));
        throw null;
    }

    private static final StockTradingCustody _BOUNDARY(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 77;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (StockTradingCustody) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final Flowable<StockTradingCustody> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int i = 2 % 2;
        this.Messages_gKt.ColorUtilsCompanion();
        Flowable<Quote> flowableColorUtils = this.Messages_gKt.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                StockTradingCustody stockTradingCustody;
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    stockTradingCustody = (StockTradingCustody) StockTradingCustodyInteractorImpl.FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 616071754, new Object[]{this.ColorUtilsCompanion, (Quote) obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -616071749);
                    int i4 = 37 / 0;
                } else {
                    stockTradingCustody = (StockTradingCustody) StockTradingCustodyInteractorImpl.FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 616071754, new Object[]{this.ColorUtilsCompanion, (Quote) obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -616071749);
                }
                int i5 = FlutterError + 3;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return stockTradingCustody;
                }
                throw null;
            }
        };
        Flowable map = flowableColorUtils.map(new Function() { // from class: br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractorImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 53;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return StockTradingCustodyInteractorImpl.ColorUtilsCompanion(function12, obj);
                }
                StockTradingCustodyInteractorImpl.ColorUtilsCompanion(function12, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ICustomTabsCallback + 11;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        throw null;
    }

    private static final StockTradingCustody ColorUtils(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, Quote quote) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 89;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyInteractorImpl, "");
        Intrinsics.checkNotNullParameter(quote, "");
        if (!Intrinsics.areEqual(quote.getName(), stockTradingCustodyInteractorImpl.ColorUtils)) {
            StockTradingCustody stockTradingCustodyIsEnabledMessageCompanion = StockTradingCustodyMapperKt.IsEnabledMessageCompanion(stockTradingCustodyInteractorImpl.WakelockPlusApiCodec);
            int i4 = _BOUNDARY + 5;
            ICustomTabsCallback = i4 % 128;
            int i5 = i4 % 2;
            return stockTradingCustodyIsEnabledMessageCompanion;
        }
        int i6 = ICustomTabsCallback + 75;
        _BOUNDARY = i6 % 128;
        if (i6 % 2 != 0) {
            return (StockTradingCustody) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 246607103, new Object[]{stockTradingCustodyInteractorImpl, quote}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -246607094);
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        Double lastPrice;
        StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl = (StockTradingCustodyInteractorImpl) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quote, "");
        StockPosition stockPosition = stockTradingCustodyInteractorImpl.WakelockPlusApiCodec;
        if (stockPosition != null) {
            lastPrice = stockPosition.getLastPrice();
            int i2 = ICustomTabsCallback + 85;
            _BOUNDARY = i2 % 128;
            int i3 = i2 % 2;
        } else {
            lastPrice = null;
        }
        if (!Intrinsics.areEqual(lastPrice, quote.getValue())) {
            int i4 = ICustomTabsCallback + 103;
            _BOUNDARY = i4 % 128;
            if (i4 % 2 == 0) {
                QuoteKt.IsEnabledMessageCompanion(quote.getValue());
                throw null;
            }
            if (QuoteKt.IsEnabledMessageCompanion(quote.getValue())) {
                StockPosition stockPosition2 = stockTradingCustodyInteractorImpl.WakelockPlusApiCodec;
                if (stockPosition2 != null) {
                    stockPosition2.updateQuote(quote);
                }
                StockPosition stockPosition3 = stockTradingCustodyInteractorImpl.WakelockPlusApiCodec;
                if (stockPosition3 != null) {
                    stockPosition3.updateAveragePrice(stockTradingCustodyInteractorImpl.WakelockPlusApiCompanioncodec2);
                }
            }
        }
        return StockTradingCustodyMapperKt.IsEnabledMessageCompanion(stockTradingCustodyInteractorImpl.WakelockPlusApiCodec);
    }

    private static final List Messages_gKt(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingCustodyInteractorImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int i2 = ICustomTabsCallback + 105;
            _BOUNDARY = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                Intrinsics.areEqual(stockTradingCustodyInteractorImpl.ColorUtils, ((Custody) it.next()).getStock());
                throw null;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(stockTradingCustodyInteractorImpl.ColorUtils, ((Custody) next).getStock())) {
                int i3 = ICustomTabsCallback + 39;
                _BOUNDARY = i3 % 128;
                if (i3 % 2 == 0) {
                    arrayList.add(next);
                    obj.hashCode();
                    throw null;
                }
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i3);
        int i9 = ~i6;
        int i10 = ~i3;
        int i11 = (~(i10 | i7)) | i9;
        int i12 = (~(i2 | i3)) | (~(i7 | i9 | i10));
        int i13 = i6 + i3 + i4 + ((-1136091917) * i) + (376669458 * i5);
        int i14 = i13 * i13;
        int i15 = ((-905468225) * i6) + 1718550528 + ((-1748215485) * i3) + (i8 * (-421373630)) + (421373630 * i11) + ((-421373630) * i12) + ((-1326841856) * i4) + ((-2044854272) * i) + (41156608 * i5) + (1721171968 * i14);
        int i16 = ((i6 * (-924404593)) - 1636593565) + (i3 * (-924403757)) + (i8 * 418) + (i11 * (-418)) + (i12 * 418) + (i4 * (-924404175)) + (i * (-2083730301)) + (i5 * 182666354) + (i14 * (-51970048));
        switch (i15 + (i16 * i16 * (-653721600))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return IsEnabledMessage(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return FlutterError(objArr);
            case 5:
                return IsEnabledMessageCompanion(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                return WakelockPlusApiCompanion(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            case 9:
                return ToggleMessage(objArr);
            case 10:
                return Messages_gKt(objArr);
            case 11:
                return WakelockPlusApiCompanionExternalSyntheticLambda0(objArr);
            case 12:
                return WakelockPlusApiCodec(objArr);
            default:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i17 = 2 % 2;
                int i18 = _BOUNDARY + 25;
                ICustomTabsCallback = i18 % 128;
                int i19 = i18 % 2;
                StockPositionAveragePriceResponse stockPositionAveragePriceResponseToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
                int i20 = _BOUNDARY + 1;
                ICustomTabsCallback = i20 % 128;
                int i21 = i20 % 2;
                return stockPositionAveragePriceResponseToggleMessageCompanion;
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl = (StockTradingCustodyInteractorImpl) objArr[0];
        StockCustody stockCustody = (StockCustody) objArr[1];
        SecurityList securityList = (SecurityList) objArr[2];
        StockPositionAveragePrice stockPositionAveragePrice = (StockPositionAveragePrice) objArr[3];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 63;
        ICustomTabsCallback = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(stockTradingCustodyInteractorImpl, stockCustody, securityList, stockPositionAveragePrice);
        }
        IsEnabledMessage(stockTradingCustodyInteractorImpl, stockCustody, securityList, stockPositionAveragePrice);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl = (StockTradingCustodyInteractorImpl) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 81;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            Messages_gKt(stockTradingCustodyInteractorImpl, list);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List listMessages_gKt = Messages_gKt(stockTradingCustodyInteractorImpl, list);
        int i3 = _BOUNDARY + 27;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        return listMessages_gKt;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl = (StockTradingCustodyInteractorImpl) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i = 2 % 2;
        int i2 = _BOUNDARY + 121;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        StockTradingCustody stockTradingCustodyColorUtils = ColorUtils(stockTradingCustodyInteractorImpl, quote);
        int i4 = ICustomTabsCallback + 121;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return stockTradingCustodyColorUtils;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl = (StockTradingCustodyInteractorImpl) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 7;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtils = ColorUtils(stockTradingCustodyInteractorImpl, th);
        int i4 = ICustomTabsCallback + 75;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return listColorUtils;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 37;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApiCodec(function1, obj);
            throw null;
        }
        List listWakelockPlusApiCodec = WakelockPlusApiCodec(function1, obj);
        int i3 = _BOUNDARY + 123;
        ICustomTabsCallback = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 32 / 0;
        }
        return listWakelockPlusApiCodec;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockPosition stockPosition = (StockPosition) objArr[0];
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 17;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(stockPosition);
        }
        ColorUtils(stockPosition);
        throw null;
    }

    private StockTradingCustody IsEnabledMessage(Quote p0) {
        return (StockTradingCustody) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 246607103, new Object[]{this, p0}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -246607094);
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final String WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = _BOUNDARY;
        int i3 = i2 + 53;
        ICustomTabsCallback = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ToggleMessageCompanion;
        int i5 = i2 + 71;
        ICustomTabsCallback = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return str;
    }

    @Override // br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor
    public final double FlutterError() {
        return ((Double) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1144372426, new Object[]{this}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1144372418)).doubleValue();
    }

    private static final StockTradingCustody WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        return (StockTradingCustody) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 773206556, new Object[]{function1, obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -773206549);
    }

    private static final List FlutterError(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, Throwable th) {
        return (List) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 89051538, new Object[]{stockTradingCustodyInteractorImpl, th}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -89051527);
    }

    private static final Custody WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        return (Custody) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 316322820, new Object[]{function1, obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -316322817);
    }

    private static final SingleSource ColorUtils(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, Double d) {
        return (SingleSource) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1989207101, new Object[]{stockTradingCustodyInteractorImpl, d}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1989207089);
    }

    public static /* synthetic */ StockPositionAveragePriceResponse ColorUtilsCompanion(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, List list) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 39;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        StockPositionAveragePriceResponse stockPositionAveragePriceResponseFlutterError = FlutterError(stockTradingCustodyInteractorImpl, list);
        int i4 = _BOUNDARY + 43;
        ICustomTabsCallback = i4 % 128;
        if (i4 % 2 == 0) {
            return stockPositionAveragePriceResponseFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ List WakelockPlusApi(Function1 function1, Object obj) {
        return (List) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1887111969, new Object[]{function1, obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1887111971);
    }

    public static /* synthetic */ List WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 45;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        List listICustomTabsCallbackDefault = ICustomTabsCallbackDefault(function1, obj);
        int i4 = ICustomTabsCallback + 43;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return listICustomTabsCallbackDefault;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ StockPosition IsEnabledMessageCompanion(Function3 function3, Object obj, Object obj2, Object obj3) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 55;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        StockPosition stockPositionColorUtils = ColorUtils(function3, obj, obj2, obj3);
        int i4 = ICustomTabsCallback + 51;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return stockPositionColorUtils;
    }

    public static /* synthetic */ StockTradingCustody IsEnabledMessageCompanion(StockPosition stockPosition) {
        return (StockTradingCustody) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -796485225, new Object[]{stockPosition}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 796485226);
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, Double d) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 85;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1989207101, new Object[]{stockTradingCustodyInteractorImpl, d}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1989207089);
        int i4 = _BOUNDARY + 51;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    public static /* synthetic */ List ColorUtilsCompanion(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, Double d, Custody custody) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 65;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingCustodyInteractorImpl, d, custody);
        int i4 = ICustomTabsCallback + 119;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return listIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Custody IsEnabledMessage(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, List list) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 119;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Custody custodyIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingCustodyInteractorImpl, list);
        if (i3 != 0) {
            int i4 = 55 / 0;
        }
        int i5 = ICustomTabsCallback + 121;
        _BOUNDARY = i5 % 128;
        int i6 = i5 % 2;
        return custodyIsEnabledMessageCompanion;
    }

    public static /* synthetic */ StockPositionAveragePriceResponse Messages_gKt(Function1 function1, Object obj) {
        return (StockPositionAveragePriceResponse) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -749012445, new Object[]{function1, obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 749012445);
    }

    public static /* synthetic */ Custody ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 69;
        ICustomTabsCallback = i2 % 128;
        Object obj2 = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            throw null;
        }
        objArr[0] = function1;
        objArr[1] = obj;
        Custody custody = (Custody) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 316322820, objArr, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -316322817);
        int i3 = ICustomTabsCallback + 19;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return custody;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 53;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherICustomTabsCallback = ICustomTabsCallback(function1, obj);
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        return publisherICustomTabsCallback;
    }

    public static /* synthetic */ StockPosition FlutterError(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, StockCustody stockCustody, SecurityList securityList, StockPositionAveragePrice stockPositionAveragePrice) {
        return (StockPosition) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 340390712, new Object[]{stockTradingCustodyInteractorImpl, stockCustody, securityList, stockPositionAveragePrice}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -340390702);
    }

    public static /* synthetic */ StockTradingCustody ColorUtilsCompanion(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, Quote quote) {
        return (StockTradingCustody) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 616071754, new Object[]{stockTradingCustodyInteractorImpl, quote}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -616071749);
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, Throwable th) {
        return (List) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1512182201, new Object[]{stockTradingCustodyInteractorImpl, th}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1512182197);
    }

    public static /* synthetic */ StockTradingCustody IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 61;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        StockTradingCustody stockTradingCustody = (StockTradingCustody) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 773206556, new Object[]{function1, obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -773206549);
        int i4 = ICustomTabsCallback + 53;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingCustody;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 121;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(function1, obj);
        int i4 = _BOUNDARY + 39;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return singleSourceWakelockPlusApiCompanioncodec2;
    }

    public static /* synthetic */ List ColorUtils(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, List list) {
        return (List) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -884237978, new Object[]{stockTradingCustodyInteractorImpl, list}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 884237984);
    }

    public static /* synthetic */ List ColorUtilsCompanion(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 25;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return (List) FlutterError(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 89051538, new Object[]{stockTradingCustodyInteractorImpl, th}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -89051527);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(Custody custody, StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, Double d) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 101;
        _BOUNDARY = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage(custody, stockTradingCustodyInteractorImpl, d);
            throw null;
        }
        List listIsEnabledMessage = IsEnabledMessage(custody, stockTradingCustodyInteractorImpl, d);
        int i3 = ICustomTabsCallback + 19;
        _BOUNDARY = i3 % 128;
        if (i3 % 2 != 0) {
            return listIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Publisher FlutterError(StockTradingCustodyInteractorImpl stockTradingCustodyInteractorImpl, Custody custody) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 89;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherColorUtils = ColorUtils(stockTradingCustodyInteractorImpl, custody);
        int i4 = ICustomTabsCallback + 73;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return publisherColorUtils;
    }

    public static /* synthetic */ List ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 113;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        List listArtificialStackFrames = ArtificialStackFrames(function1, obj);
        int i4 = ICustomTabsCallback + 1;
        _BOUNDARY = i4 % 128;
        int i5 = i4 % 2;
        return listArtificialStackFrames;
    }

    public static /* synthetic */ StockTradingCustody ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 83;
        _BOUNDARY = i2 % 128;
        int i3 = i2 % 2;
        StockTradingCustody stockTradingCustody_BOUNDARY = _BOUNDARY(function1, obj);
        int i4 = ICustomTabsCallback + 113;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 78 / 0;
        }
        return stockTradingCustody_BOUNDARY;
    }
}
