package br.com.xpinc.stock.commonsui.characteristic.domain;

import br.com.xpinc.stock.exchange.domain.model.Quote;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/domain/StockCharacteristicInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "ColorUtils", "()Lio/reactivex/Single;", "Lio/reactivex/Observable;", "IsEnabledMessage", "()Lio/reactivex/Observable;", "", "IsEnabledMessageCompanion", "()V", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockCharacteristicInteractor {
    Single<Quote> ColorUtils();

    void FlutterError();

    Observable<Quote> IsEnabledMessage();

    void IsEnabledMessageCompanion();
}
