package br.com.xpinc.stock.management.position.positiontab.domain;

import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.StockCustodyResponse;
import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockFooterPosition;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH&J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\nH&J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\nH&J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\nH&J\u0014\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\n0\u0016H&J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0016H&J\u0016\u0010\u0019\u001a\u00020\u00182\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\nH&J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0016H&J\b\u0010\u001c\u001a\u00020\u001dH&J\b\u0010\u001e\u001a\u00020\u0018H&J\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H&J\b\u0010\"\u001a\u00020#H&J\b\u0010$\u001a\u00020#H&J\u001c\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\n0&2\u0006\u0010'\u001a\u00020(H&J\u0014\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\n0\u0016H&J\b\u0010*\u001a\u00020+H&J\b\u0010,\u001a\u00020+H&J\b\u0010-\u001a\u00020\u0010H&J\u0010\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\u0010H&J\u0010\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u0010H&J\u0010\u00102\u001a\u00020#2\u0006\u00101\u001a\u00020\u0010H&J\u0010\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040&H&J\"\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\n0\u00162\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00100\nH&J\u0014\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\n0\u0016H&J0\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\n0\u00162\f\u0010;\u001a\b\u0012\u0004\u0012\u0002090\n2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002060\nH&J\"\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030>2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\"\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\n0>2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010B\u001a\u00020\u001dH&R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006C"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionInteractor;", "", "positions", "", "Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "getPositions$annotations", "()V", "getPositions", "()Ljava/util/List;", "getFilterOptions", "", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "vo", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "getFirstOptionFilter", "optionFilterString", "", "getColumnsConsolidated", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "getColumnsIntraDay", "getColumnsPosition", "getColumnsCustom", "Lio/reactivex/Single;", "hasUserOrderTableSettings", "", "verifyIfHasUndefinedPrice", "connect", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "disconnect", "Lio/reactivex/Completable;", "isConnected", "listenConnectionEvents", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "ignoreListeningPublicationsEmitter", "", "listeningPublicationsEmitter", "registerPublication", "Lio/reactivex/Flowable;", "scheduler", "Lio/reactivex/Scheduler;", "getCustodyQuotePosition", "getStockFooterPosition", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockFooterPosition;", "getStockFooterDefault", "getDefaultOptionFilter", "saveCurrentOptionFilter", "value", "isHiddenDialogDescription", "optionFilter", "closeForeverDialogDescription", "updatePositionSSE", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection;", "getSecurityList", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "symbols", "callPositionCustodyBff", "Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse;", "buildStockPositionBff", "custodyList", "securityListResponse", "buildStockPositionWithAverageCode", "Lio/reactivex/Maybe;", "subscribeQuoteSignalR", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "listStockPosition", "unsubscribeQuoteSignalR", "management_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockPositionInteractor {
    StockFooterPosition ArtificialStackFrames();

    Single<List<StockCustodyResponse>> ColorUtils();

    OptionFilterVO ColorUtilsCompanion(String str);

    Maybe<List<StockPosition>> ColorUtilsCompanion(List<StockPosition> list);

    List<StockPositionTypeColumnEnum> ColorUtilsCompanion();

    List<SimpleVO> ColorUtilsCompanion(OptionFilterVO optionFilterVO);

    Flowable<StockPositionSSEStateConnection> CoroutineDebuggingKt();

    Maybe<List<Quote>> FlutterError(List<StockPosition> list);

    Single<ConnectionResult> FlutterError();

    Single<List<StockPosition>> FlutterError(List<StockCustodyResponse> list, List<SecurityListResponse> list2);

    void FlutterError(String str);

    Completable ICustomTabsCallback();

    Completable IsEnabledMessage();

    Flowable<List<StockPosition>> IsEnabledMessage(Scheduler scheduler);

    Single<List<SecurityListResponse>> IsEnabledMessage(List<String> list);

    Single<List<StockPositionTypeColumnEnum>> IsEnabledMessageCompanion();

    boolean IsEnabledMessageCompanion(String str);

    boolean IsEnabledMessageCompanion(List<StockPosition> list);

    List<StockPositionTypeColumnEnum> Messages_gKt();

    Single<List<StockPosition>> ToggleMessage();

    List<StockPositionTypeColumnEnum> ToggleMessageCompanion();

    StockFooterPosition WakelockPlusApi();

    void WakelockPlusApiCodec();

    String WakelockPlusApiCompanion();

    Single<Boolean> WakelockPlusApiCompanionExternalSyntheticLambda0();

    Observable<StockExchangeConnectionStateResult> WakelockPlusApiCompanionExternalSyntheticLambda1();

    void WakelockPlusApiCompanioncodec2();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        public static /* synthetic */ List IsEnabledMessage(StockPositionInteractor stockPositionInteractor) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 125;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            List<SimpleVO> listColorUtilsCompanion = stockPositionInteractor.ColorUtilsCompanion((OptionFilterVO) null);
            int i4 = ColorUtilsCompanion + 115;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return listColorUtilsCompanion;
            }
            throw null;
        }
    }
}
