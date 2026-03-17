package br.com.xpinc.stock.trading.custody.domain;

import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockPositionAveragePriceResponse;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Custody;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.trading.custody.domain.model.StockTradingCustody;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002H&¢\u0006\u0004\b\u000e\u0010\u0006J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00030\u0002H&¢\u0006\u0004\b\u0016\u0010\u0006J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0002H&¢\u0006\u0004\b\u0018\u0010\u0006J;\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u00022\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017H&¢\u0006\u0004\b\u000e\u0010\u001bJ+\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00030\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u001cH&¢\u0006\u0004\b\u0016\u0010\u001dJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007H&¢\u0006\u0004\b\u001e\u0010\tJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0002H&¢\u0006\u0004\b#\u0010\u0006J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u0007H&¢\u0006\u0004\b$\u0010\tJ\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0%H&¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H&¢\u0006\u0004\b)\u0010*"}, d2 = {"Lbr/com/xpinc/stock/trading/custody/domain/StockTradingCustodyInteractor;", "", "Lio/reactivex/Single;", "", "", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lio/reactivex/Flowable;", "Messages_gKt", "()Lio/reactivex/Flowable;", "", "ToggleMessageCompanion", "()Z", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "ColorUtils", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "WakelockPlusApiCompanion", "()Lio/reactivex/Observable;", "WakelockPlusApi", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;", "IsEnabledMessage", "p0", "p1", "(Ljava/util/List;Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)Lio/reactivex/Single;", "WakelockPlusApiCompanioncodec2", "", "FlutterError", "()D", "Lbr/com/xpinc/stock/trading/custody/domain/model/StockTradingCustody;", "ToggleMessage", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lio/reactivex/Maybe;", "ArtificialStackFrames", "()Lio/reactivex/Maybe;", "Lio/reactivex/Completable;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingCustodyInteractor {
    Maybe<Quote> ArtificialStackFrames();

    Single<ConnectionResult> ColorUtils();

    Single<List<List<String>>> ColorUtils(List<Custody> p0, StockPositionAveragePriceResponse p1);

    Single<List<List<String>>> ColorUtilsCompanion();

    double FlutterError();

    Single<StockPositionAveragePriceResponse> IsEnabledMessage();

    Single<List<Custody>> IsEnabledMessageCompanion();

    Single<List<List<String>>> IsEnabledMessageCompanion(Quote p0);

    Flowable<List<List<String>>> Messages_gKt();

    Single<StockTradingCustody> ToggleMessage();

    boolean ToggleMessageCompanion();

    String WakelockPlusApi();

    Observable<StockExchangeConnectionState> WakelockPlusApiCompanion();

    Completable WakelockPlusApiCompanionExternalSyntheticLambda0();

    Flowable<StockTradingCustody> WakelockPlusApiCompanionExternalSyntheticLambda1();

    Flowable<Custody> WakelockPlusApiCompanioncodec2();
}
