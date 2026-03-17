package br.com.xpinc.stock.trading.newturbotrade.domain;

import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.exchange.domain.model.BookingTopPriceBuySell;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.newturbotrade.domain.model.StockTrade;
import br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings;
import br.com.xpinc.stock.widget.input.options.model.BottomSheetOption;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005H&¢\u0006\u0004\b\u0015\u0010\bJ\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005H&¢\u0006\u0004\b\u0016\u0010\bJ\u000f\u0010\u0017\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0004J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH&¢\u0006\u0004\b\u001f\u0010\u001eJ/\u0010\u0016\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010 H&¢\u0006\u0004\b\u0016\u0010$J#\u0010\u0016\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\b\u0016\u0010&J\u000f\u0010'\u001a\u00020\tH&¢\u0006\u0004\b'\u0010\u000bJ%\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010!\u001a\u00020%2\u0006\u0010\"\u001a\u00020\tH&¢\u0006\u0004\b\u001f\u0010*J9\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020-0\u00052\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010 2\u0006\u0010,\u001a\u00020+H&¢\u0006\u0004\b\u0016\u0010.J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020)0/2\u0006\u0010!\u001a\u00020\tH&¢\u0006\u0004\b\u001a\u00100J\u000f\u00101\u001a\u00020\u001cH&¢\u0006\u0004\b1\u0010\u001eJ\u000f\u00102\u001a\u00020\tH&¢\u0006\u0004\b2\u0010\u000bJ\u000f\u00103\u001a\u00020\tH&¢\u0006\u0004\b3\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/domain/StockTurboTradingInteractor;", "", "", "ToggleMessageCompanion", "()V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;", "FlutterError", "()Lio/reactivex/Single;", "", "ToggleMessage", "()Z", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "WakelockPlusApiCompanion", "()Lio/reactivex/Observable;", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/trading/newturbotrade/domain/model/StockTrade;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "WakelockPlusApiCompanioncodec2", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/BookingTopPriceBuySell;", "ColorUtils", "()Lio/reactivex/subjects/BehaviorSubject;", "Lio/reactivex/Completable;", "ArtificialStackFrames", "()Lio/reactivex/Completable;", "IsEnabledMessage", "", "p0", "p1", "p2", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Ljava/lang/Double;", "", "(Ljava/lang/Double;Ljava/lang/Integer;)D", "WakelockPlusApiCodec", "", "Lbr/com/xpinc/stock/widget/input/options/model/BottomSheetOption;", "(IZ)Ljava/util/List;", "Lbr/com/xpinc/stock/exchange/domain/model/Side;", "p3", "", "(DLbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;Ljava/lang/Double;Lbr/com/xpinc/stock/exchange/domain/model/Side;)Lio/reactivex/Single;", "", "(Z)Ljava/util/List;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApi", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTurboTradingInteractor {
    Completable ArtificialStackFrames();

    BehaviorSubject<BookingTopPriceBuySell> ColorUtils();

    List<BottomSheetOption> ColorUtils(boolean p0);

    double ColorUtilsCompanion(Double p0, Integer p1);

    Single<StockTrade> ColorUtilsCompanion();

    Single<String> ColorUtilsCompanion(double p0, StockTradingSettings p1, Double p2, Side p3);

    Double ColorUtilsCompanion(Double p0, Double p1, Double p2);

    Single<StockTradingSettings> FlutterError();

    Completable IsEnabledMessage();

    List<BottomSheetOption> IsEnabledMessage(int p0, boolean p1);

    Single<ConnectionResult> IsEnabledMessageCompanion();

    boolean Messages_gKt();

    boolean ToggleMessage();

    void ToggleMessageCompanion();

    boolean WakelockPlusApi();

    boolean WakelockPlusApiCodec();

    Observable<StockExchangeConnectionStateResult> WakelockPlusApiCompanion();

    Completable WakelockPlusApiCompanionExternalSyntheticLambda0();

    Flowable<StockTrade> WakelockPlusApiCompanionExternalSyntheticLambda1();

    void WakelockPlusApiCompanioncodec2();
}
