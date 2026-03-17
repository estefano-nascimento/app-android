package br.com.xpinc.stock.management.position.positiontab.data;

import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u000b\u0010\tJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000b\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000b\u0010\u0011J\u0017\u0010\n\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\n\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionRepository;", "", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "ColorUtilsCompanion", "()Lio/reactivex/Observable;", "", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "IsEnabledMessage", "FlutterError", "", "p0", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;", "", "(Ljava/lang/String;)Z", "", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockPositionRepository {
    String ColorUtils(String p0);

    Observable<StockExchangeConnectionStateResult> ColorUtilsCompanion();

    List<StockPositionTypeColumnEnum> FlutterError();

    boolean FlutterError(String p0);

    List<StockPositionTypeColumnEnum> IsEnabledMessage();

    void IsEnabledMessage(String p0);

    List<StockPositionTypeColumnEnum> IsEnabledMessageCompanion();
}
