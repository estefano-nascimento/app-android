package br.com.xp.push.pendingItem.fragments.editOrder.presentation;

import android.content.Context;
import br.com.xp.push.pendingItem.fragments.editOrder.data.service.EditOrderViewService;
import br.com.xp.push.pendingItem.fragments.editOrder.domain.EditOrderViewContract;
import br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewModule;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class EditOrderViewModule_Companion_ProvideRepositoryFactory implements Factory<EditOrderViewContract.IRepository> {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final EditOrderViewModule.Companion ColorUtils;
    private final Provider<Context> ColorUtilsCompanion;
    private final Provider<Moshi> FlutterError;
    private final Provider<EditOrderViewService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewContract.IRepository iRepositoryIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryIsEnabledMessage;
    }

    private EditOrderViewContract.IRepository IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewContract.IRepository iRepositoryColorUtils = ColorUtils(this.ColorUtils, this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i4 = IsEnabledMessageCompanion + 35;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return iRepositoryColorUtils;
    }

    private static EditOrderViewContract.IRepository ColorUtils(EditOrderViewModule.Companion companion, EditOrderViewService editOrderViewService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewContract.IRepository iRepository = (EditOrderViewContract.IRepository) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(editOrderViewService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 85;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return iRepository;
    }
}
