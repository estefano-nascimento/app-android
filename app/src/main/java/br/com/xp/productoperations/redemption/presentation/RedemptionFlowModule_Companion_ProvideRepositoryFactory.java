package br.com.xp.productoperations.redemption.presentation;

import android.content.Context;
import br.com.xp.productoperations.redemption.data.service.RedemptionFlowService;
import br.com.xp.productoperations.redemption.domain.RedemptionFlowContract;
import br.com.xp.productoperations.redemption.presentation.RedemptionFlowModule;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class RedemptionFlowModule_Companion_ProvideRepositoryFactory implements Factory<RedemptionFlowContract.IRepository> {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<Moshi> ColorUtils;
    private final Provider<Context> ColorUtilsCompanion;
    private final RedemptionFlowModule.Companion FlutterError;
    private final Provider<RedemptionFlowService> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        RedemptionFlowContract.IRepository iRepositoryIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            iRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 33 / 0;
        } else {
            iRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessageCompanion + 103;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return iRepositoryIsEnabledMessageCompanion;
        }
        throw null;
    }

    private RedemptionFlowContract.IRepository IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowContract.IRepository iRepositoryFlutterError = FlutterError(this.FlutterError, this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i4 = WakelockPlusApi + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryFlutterError;
    }

    private static RedemptionFlowContract.IRepository FlutterError(RedemptionFlowModule.Companion companion, RedemptionFlowService redemptionFlowService, Context context, Moshi moshi) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RedemptionFlowContract.IRepository iRepository = (RedemptionFlowContract.IRepository) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(redemptionFlowService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return iRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
