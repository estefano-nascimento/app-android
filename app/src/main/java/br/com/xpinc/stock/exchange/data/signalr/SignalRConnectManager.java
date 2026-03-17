package br.com.xpinc.stock.exchange.data.signalr;

import br.com.xpinc.stock.exchange.data.model.SignalRConnectionState;
import com.microsoft.signalr.HubConnection;
import io.reactivex.Completable;
import io.reactivex.Observable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\r8'@&X¦\f¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/signalr/SignalRConnectManager;", "", "", "IsEnabledMessageCompanion", "()Z", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "()Lio/reactivex/Completable;", "FlutterError", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/SignalRConnectionState;", "IsEnabledMessage", "()Lio/reactivex/Observable;", "Lcom/microsoft/signalr/HubConnection;", "ColorUtils", "()Lcom/microsoft/signalr/HubConnection;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SignalRConnectManager {
    HubConnection ColorUtils();

    Completable ColorUtilsCompanion();

    Completable FlutterError();

    Observable<SignalRConnectionState> IsEnabledMessage();

    boolean IsEnabledMessageCompanion();
}
