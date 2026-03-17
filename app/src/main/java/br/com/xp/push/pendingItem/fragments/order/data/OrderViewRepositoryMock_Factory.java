package br.com.xp.push.pendingItem.fragments.order.data;

import android.content.Context;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class OrderViewRepositoryMock_Factory implements Factory<OrderViewRepositoryMock> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Context> ColorUtilsCompanion;
    private final Provider<Moshi> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError();
            obj.hashCode();
            throw null;
        }
        OrderViewRepositoryMock orderViewRepositoryMockFlutterError = FlutterError();
        int i3 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return orderViewRepositoryMockFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private OrderViewRepositoryMock FlutterError() {
        int i = 2 % 2;
        OrderViewRepositoryMock orderViewRepositoryMock = new OrderViewRepositoryMock(this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return orderViewRepositoryMock;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
