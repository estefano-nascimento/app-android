package br.com.xpinc.stock.exchange.model;

import br.com.xpinc.stock.exchange.data.model.SignalRConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockConnectionStateResult;
import br.com.xpinc.stock.exchange.data.model.StockTypeChannel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/SignalRConnectionState;", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionStateResult;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/exchange/data/model/SignalRConnectionState;)Lbr/com/xpinc/stock/exchange/data/model/StockConnectionStateResult;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SignalRConnectionExtensionKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public static final StockConnectionStateResult IsEnabledMessageCompanion(SignalRConnectionState signalRConnectionState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(signalRConnectionState, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[signalRConnectionState.ordinal()];
        if (i2 == 1) {
            return new StockConnectionStateResult(StockTypeChannel.QUOTE, new StockConnectionState.CONNECTED("SignalR"));
        }
        if (i2 == 2) {
            StockConnectionStateResult stockConnectionStateResult = new StockConnectionStateResult(StockTypeChannel.QUOTE, StockConnectionState.CONNECTING.INSTANCE);
            int i3 = IsEnabledMessage + 17;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return stockConnectionStateResult;
        }
        int i5 = IsEnabledMessage + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        if (i2 == 3) {
            return new StockConnectionStateResult(StockTypeChannel.QUOTE, StockConnectionState.DISCONNECTED.INSTANCE);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[SignalRConnectionState.values().length];
            try {
                iArr[SignalRConnectionState.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SignalRConnectionState.CONNECTING.ordinal()] = 2;
                int i = IsEnabledMessage + 95;
                ColorUtilsCompanion = i % 128;
                if (i % 2 != 0) {
                    int i2 = 4 / 4;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SignalRConnectionState.DISCONNECTED.ordinal()] = 3;
                int i4 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
