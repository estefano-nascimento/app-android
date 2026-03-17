package br.com.xp.productoperations.acquisition.di;

import android.content.Context;
import br.com.xp.productoperations.acquisition.data.service.AcquisitionFlowService;
import br.com.xp.productoperations.acquisition.di.AcquisitionFlowModule;
import br.com.xp.productoperations.acquisition.domain.AcquisitionFlowContract;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class AcquisitionFlowModule_Companion_ProvideRepositoryFactory implements Factory<AcquisitionFlowContract.IRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<Moshi> ColorUtils;
    private final Provider<AcquisitionFlowService> FlutterError;
    private final Provider<Context> IsEnabledMessage;
    private final AcquisitionFlowModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private AcquisitionFlowContract.IRepository ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        }
        IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        throw null;
    }

    private static AcquisitionFlowContract.IRepository IsEnabledMessage(AcquisitionFlowModule.Companion companion, AcquisitionFlowService acquisitionFlowService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionFlowContract.IRepository iRepository = (AcquisitionFlowContract.IRepository) Preconditions.IsEnabledMessage(companion.ColorUtils(acquisitionFlowService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = WakelockPlusApi + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
