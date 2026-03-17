package br.com.xp.push.summary.presentation;

import android.content.Context;
import br.com.xp.push.summary.data.service.PushSummaryService;
import br.com.xp.push.summary.domain.PushSummaryContract;
import br.com.xp.push.summary.presentation.PushSummaryModule;
import com.squareup.moshi.Moshi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushSummaryModule_Companion_ProvideRepositoryFactory implements Factory<PushSummaryContract.IRepository> {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<Moshi> ColorUtils;
    private final Provider<Context> ColorUtilsCompanion;
    private final PushSummaryModule.Companion IsEnabledMessage;
    private final Provider<PushSummaryService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        int i3 = 2 / 0;
        return ColorUtilsCompanion();
    }

    private PushSummaryContract.IRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PushSummaryContract.IRepository iRepositoryIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i4 = ToggleMessageCompanion + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iRepositoryIsEnabledMessage;
    }

    private static PushSummaryContract.IRepository IsEnabledMessage(PushSummaryModule.Companion companion, PushSummaryService pushSummaryService, Context context, Moshi moshi) {
        PushSummaryContract.IRepository iRepository;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(pushSummaryService, context, moshi), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            iRepository = (PushSummaryContract.IRepository) objIsEnabledMessage;
            int i4 = 15 / 0;
        } else {
            iRepository = (PushSummaryContract.IRepository) objIsEnabledMessage;
        }
        int i5 = ToggleMessageCompanion + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return iRepository;
    }
}
