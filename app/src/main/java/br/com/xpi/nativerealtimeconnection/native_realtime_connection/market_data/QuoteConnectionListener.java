package br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data;

import br.com.xpi.nativerealtimeconnection.native_realtime_connection.market_data.models.QuoteResponse;
import br.com.xpi.nativerealtimeconnection.native_realtime_connection.models.ConnectionStatus;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0007\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/QuoteConnectionListener;", "", "", "FlutterError", "()V", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;", "p0", "IsEnabledMessage", "(Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/models/ConnectionStatus;)V", "", "Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteResponse;", "(Ljava/util/List;)V", "IsEnabledMessageCompanion", "(Lbr/com/xpi/nativerealtimeconnection/native_realtime_connection/market_data/models/QuoteResponse;)V"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface QuoteConnectionListener {
    void FlutterError();

    void IsEnabledMessage(ConnectionStatus p0);

    void IsEnabledMessage(List<QuoteResponse> p0);

    void IsEnabledMessageCompanion(QuoteResponse p0);
}
