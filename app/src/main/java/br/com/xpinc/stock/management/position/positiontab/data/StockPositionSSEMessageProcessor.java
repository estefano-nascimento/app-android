package br.com.xpinc.stock.management.position.positiontab.data;

import br.com.xpinc.commons.shared.sse.model.ConnectionInfoResponse;
import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import br.com.xpinc.stock.exchange.domain.model.StockCustodyResponse;
import br.com.xpinc.stock.management.position.positiontab.data.model.StockPositionSSE;
import com.squareup.moshi.Moshi;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionSSEMessageProcessor;", "Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "Lcom/squareup/moshi/Moshi;", "p0", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "T", "", "p1", "Ljava/lang/reflect/Type;", "p2", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "Lcom/squareup/moshi/Moshi;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionSSEMessageProcessor implements SSEMessageProcessor {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Moshi FlutterError;

    public StockPositionSSEMessageProcessor(Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "");
        this.FlutterError = moshi;
    }

    @Override // br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor
    public final <T> T IsEnabledMessage(String p0, String p1, Type p2) {
        T t;
        int i;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (Intrinsics.areEqual(p1, StockCustodyResponse.RESPONSE_SSE_KEY)) {
            t = (T) new StockPositionSSE(p1, this.FlutterError.adapter((Class) StockCustodyResponse.class).fromJson(p0));
            i = ColorUtils + 3;
            ColorUtilsCompanion = i % 128;
        } else {
            if (Intrinsics.areEqual(p1, ConnectionInfoResponse.RESPONSE_SSE_KEY)) {
                return (T) new StockPositionSSE(p1, this.FlutterError.adapter((Class) ConnectionInfoResponse.class).fromJson(p0));
            }
            t = (T) new StockPositionSSE(p1, p0);
            i = ColorUtilsCompanion + 95;
            ColorUtils = i % 128;
        }
        int i3 = i % 2;
        return t;
    }
}
