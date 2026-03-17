package br.com.xp.push.summary.data;

import br.com.xp.push.summary.data.service.PushSummaryService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushSummaryRepository_Factory implements Factory<PushSummaryRepository> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<PushSummaryService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private PushSummaryRepository FlutterError() {
        int i = 2 % 2;
        PushSummaryRepository pushSummaryRepository = new PushSummaryRepository(this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pushSummaryRepository;
    }
}
