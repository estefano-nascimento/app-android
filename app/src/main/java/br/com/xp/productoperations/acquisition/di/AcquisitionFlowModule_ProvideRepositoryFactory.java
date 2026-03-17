package br.com.xp.productoperations.acquisition.di;

import android.content.Context;
import br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AcquisitionFlowModule_ProvideRepositoryFactory implements Factory<AcquisitionFlowContract.IRepository> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<Moshi> FlutterError;
    private final Provider<AcquisitionFlowService> IsEnabledMessage;
    private final Provider<Context> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        AcquisitionFlowContract.IRepository iRepositoryIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iRepositoryIsEnabledMessage;
    }

    private AcquisitionFlowContract.IRepository IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
        }
        int i3 = 6 / 0;
        return IsEnabledMessage(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.FlutterError.get());
    }

    public static AcquisitionFlowContract.IRepository IsEnabledMessage(AcquisitionFlowService acquisitionFlowService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowContract.IRepository iRepository = (AcquisitionFlowContract.IRepository) Preconditions.IsEnabledMessage(AcquisitionFlowModule.FlutterError(acquisitionFlowService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
        return iRepository;
    }
}
