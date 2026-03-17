package br.com.xp.push.summary.presentation;

import br.com.xp.push.summary.data.service.PushSummaryService;
import br.com.xp.push.summary.presentation.PushSummaryModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class PushSummaryModule_Companion_ProvideServiceFactory implements Factory<PushSummaryService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final PushSummaryModule.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PushSummaryService pushSummaryServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return pushSummaryServiceIsEnabledMessageCompanion;
    }

    private PushSummaryService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        }
        IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion.get());
        throw null;
    }

    private static PushSummaryService IsEnabledMessageCompanion(PushSummaryModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PushSummaryService pushSummaryService = (PushSummaryService) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 41 / 0;
        }
        return pushSummaryService;
    }
}
