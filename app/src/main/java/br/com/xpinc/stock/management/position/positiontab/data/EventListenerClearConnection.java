package br.com.xpinc.stock.management.position.positiontab.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.EventListener;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/data/EventListenerClearConnection;", "Lokhttp3/EventListener;", "<init>", "()V", "Lokhttp3/Call;", "p0", "", "callEnd", "(Lokhttp3/Call;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EventListenerClearConnection extends EventListener {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    @Override // okhttp3.EventListener
    public final void callEnd(Call p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.cancel();
        super.callEnd(p0);
        int i4 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
