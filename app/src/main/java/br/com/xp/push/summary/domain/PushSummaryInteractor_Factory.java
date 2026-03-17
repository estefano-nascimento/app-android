package br.com.xp.push.summary.domain;

import br.com.xp.push.summary.domain.PushSummaryContract;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class PushSummaryInteractor_Factory implements Factory<PushSummaryInteractor> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<String> IsEnabledMessage;
    private final Provider<PushSummaryContract.IRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PushSummaryInteractor pushSummaryInteractorIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pushSummaryInteractorIsEnabledMessage;
    }

    private PushSummaryInteractor IsEnabledMessage() {
        int i = 2 % 2;
        PushSummaryInteractor pushSummaryInteractor = new PushSummaryInteractor(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pushSummaryInteractor;
    }
}
