package br.com.xp.push.pendingItem.fragments.editOrder.presentation;

import br.com.xp.push.pendingItem.fragments.editOrder.data.service.EditOrderViewService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class EditOrderViewModule_ProvideServiceFactory implements Factory<EditOrderViewService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewService editOrderViewServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return editOrderViewServiceIsEnabledMessageCompanion;
    }

    private EditOrderViewService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewService editOrderViewServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return editOrderViewServiceColorUtilsCompanion;
    }

    public static EditOrderViewService ColorUtilsCompanion(Retrofit retrofit) {
        EditOrderViewService editOrderViewService;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(EditOrderViewModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            editOrderViewService = (EditOrderViewService) objIsEnabledMessage;
            int i4 = 1 / 0;
        } else {
            editOrderViewService = (EditOrderViewService) objIsEnabledMessage;
        }
        int i5 = ColorUtilsCompanion + 107;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return editOrderViewService;
    }
}
