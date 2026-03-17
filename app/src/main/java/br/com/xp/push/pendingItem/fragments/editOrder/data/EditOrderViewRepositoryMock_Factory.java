package br.com.xp.push.pendingItem.fragments.editOrder.data;

import android.content.Context;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class EditOrderViewRepositoryMock_Factory implements Factory<EditOrderViewRepositoryMock> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Context> FlutterError;
    private final Provider<Moshi> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewRepositoryMock editOrderViewRepositoryMockColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return editOrderViewRepositoryMockColorUtils;
    }

    private EditOrderViewRepositoryMock ColorUtils() {
        int i = 2 % 2;
        EditOrderViewRepositoryMock editOrderViewRepositoryMock = new EditOrderViewRepositoryMock(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return editOrderViewRepositoryMock;
    }
}
