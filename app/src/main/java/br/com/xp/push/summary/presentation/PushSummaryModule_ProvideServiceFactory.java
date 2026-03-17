package br.com.xp.push.summary.presentation;

import br.com.xp.push.summary.data.service.PushSummaryService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class PushSummaryModule_ProvideServiceFactory implements Factory<PushSummaryService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PushSummaryService pushSummaryServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pushSummaryServiceColorUtilsCompanion;
        }
        throw null;
    }

    private PushSummaryService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(this.IsEnabledMessageCompanion.get());
        }
        int i3 = 71 / 0;
        return ColorUtils(this.IsEnabledMessageCompanion.get());
    }

    public static PushSummaryService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PushSummaryService pushSummaryService = (PushSummaryService) Preconditions.IsEnabledMessage(PushSummaryModule.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pushSummaryService;
    }
}
