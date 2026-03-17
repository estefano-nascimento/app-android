package br.com.xpinc.treasury.summary.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasurySummaryRepository_Factory implements Factory<TreasurySummaryRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<ITreasurySummaryService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        TreasurySummaryRepository treasurySummaryRepositoryFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            treasurySummaryRepositoryFlutterError = FlutterError();
            int i3 = 9 / 0;
        } else {
            treasurySummaryRepositoryFlutterError = FlutterError();
        }
        int i4 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 87 / 0;
        }
        return treasurySummaryRepositoryFlutterError;
    }

    private TreasurySummaryRepository FlutterError() {
        int i = 2 % 2;
        TreasurySummaryRepository treasurySummaryRepository = new TreasurySummaryRepository(this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return treasurySummaryRepository;
    }
}
