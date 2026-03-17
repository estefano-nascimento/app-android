package br.com.xp.push.pendingItem.fragments.editOrder.presentation;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.editOrder.data.service.EditOrderViewService;
import br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class EditOrderViewModule_ProvideRepositoryFactory implements Factory<EditOrderViewContract.IRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<EditOrderViewService> ColorUtils;
    private final Provider<Context> FlutterError;
    private final Provider<Moshi> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private EditOrderViewContract.IRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
            throw null;
        }
        EditOrderViewContract.IRepository iRepositoryFlutterError = FlutterError(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i3 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iRepositoryFlutterError;
    }

    public static EditOrderViewContract.IRepository FlutterError(EditOrderViewService editOrderViewService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewContract.IRepository iRepository = (EditOrderViewContract.IRepository) Preconditions.IsEnabledMessage(EditOrderViewModule.ColorUtilsCompanion(editOrderViewService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
