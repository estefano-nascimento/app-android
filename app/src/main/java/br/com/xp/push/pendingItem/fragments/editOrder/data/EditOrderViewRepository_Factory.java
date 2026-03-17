package br.com.xp.push.pendingItem.fragments.editOrder.data;

import br.com.xp.push.pendingItem.fragments.editOrder.data.service.EditOrderViewService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class EditOrderViewRepository_Factory implements Factory<EditOrderViewRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<EditOrderViewService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        EditOrderViewRepository editOrderViewRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return editOrderViewRepositoryIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private EditOrderViewRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        EditOrderViewRepository editOrderViewRepository = new EditOrderViewRepository(this.ColorUtils.get());
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 70 / 0;
        }
        return editOrderViewRepository;
    }
}
