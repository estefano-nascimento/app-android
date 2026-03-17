package br.com.xpinc.acquisition.checkout.fixedincome.summary.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FixedIncomeSummaryRepository_Factory implements Factory<FixedIncomeSummaryRepository> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<FixedIncomeSummaryService> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeSummaryRepository fixedIncomeSummaryRepositoryIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return fixedIncomeSummaryRepositoryIsEnabledMessage;
        }
        throw null;
    }

    private FixedIncomeSummaryRepository IsEnabledMessage() {
        int i = 2 % 2;
        FixedIncomeSummaryRepository fixedIncomeSummaryRepository = new FixedIncomeSummaryRepository(this.FlutterError.get());
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return fixedIncomeSummaryRepository;
    }
}
