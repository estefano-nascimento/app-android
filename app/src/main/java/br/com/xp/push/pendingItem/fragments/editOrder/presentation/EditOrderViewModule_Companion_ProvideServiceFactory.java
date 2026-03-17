package br.com.xp.push.pendingItem.fragments.editOrder.presentation;

import br.com.xp.push.pendingItem.fragments.editOrder.data.service.EditOrderViewService;
import br.com.xp.push.pendingItem.fragments.editOrder.presentation.EditOrderViewModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class EditOrderViewModule_Companion_ProvideServiceFactory implements Factory<EditOrderViewService> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Retrofit> FlutterError;
    private final EditOrderViewModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewService editOrderViewServiceFlutterError = FlutterError();
        int i4 = ColorUtils + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return editOrderViewServiceFlutterError;
    }

    private EditOrderViewService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewService editOrderViewServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
        int i4 = ColorUtilsCompanion + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return editOrderViewServiceColorUtilsCompanion;
    }

    private static EditOrderViewService ColorUtilsCompanion(EditOrderViewModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewService editOrderViewService = (EditOrderViewService) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return editOrderViewService;
    }
}
