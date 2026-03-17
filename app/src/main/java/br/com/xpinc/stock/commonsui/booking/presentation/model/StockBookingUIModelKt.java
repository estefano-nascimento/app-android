package br.com.xpinc.stock.commonsui.booking.presentation.model;

import br.com.xpinc.stock.exchange.domain.model.Booking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Booking;", "Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingUIModel;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/exchange/domain/model/Booking;)Lbr/com/xpinc/stock/commonsui/booking/presentation/model/StockBookingUIModel;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockBookingUIModelKt {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static final StockBookingUIModel IsEnabledMessage(Booking booking) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(booking, "");
        StockBookingUIModel stockBookingUIModel = new StockBookingUIModel(booking.getBuyQuantity(), booking.getBuyPrice(), booking.getSellQuantity(), booking.getSellPrice());
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockBookingUIModel;
    }
}
