package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.stock.management.position.positiontab.di.StockPositionModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.BehaviorSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class StockPositionModule_Companion_ProvidesStockPositionSwingOrDayFactory implements Factory<BehaviorSubject<String>> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final StockPositionModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        BehaviorSubject<String> behaviorSubjectColorUtils = ColorUtils();
        int i3 = IsEnabledMessageCompanion + 99;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return behaviorSubjectColorUtils;
    }

    private BehaviorSubject<String> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.FlutterError);
        }
        int i3 = 74 / 0;
        return ColorUtilsCompanion(this.FlutterError);
    }

    private static BehaviorSubject<String> ColorUtilsCompanion(StockPositionModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<String> behaviorSubject = (BehaviorSubject) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return behaviorSubject;
        }
        throw null;
    }
}
