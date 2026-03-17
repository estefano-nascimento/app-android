package br.com.xpinc.stock.management.position.positiontab.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.BehaviorSubject;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionModule_ProvidesStockPositionSwingOrDayFactory implements Factory<BehaviorSubject<String>> {
    private static final StockPositionModule_ProvidesStockPositionSwingOrDayFactory ColorUtils = new StockPositionModule_ProvidesStockPositionSwingOrDayFactory();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<String> behaviorSubjectFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubjectFlutterError;
    }

    static {
        int i = FlutterError + 7;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static BehaviorSubject<String> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<String> behaviorSubjectColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return behaviorSubjectColorUtilsCompanion;
        }
        throw null;
    }

    private static BehaviorSubject<String> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<String> behaviorSubject = (BehaviorSubject) Preconditions.IsEnabledMessage(StockPositionModule.WakelockPlusApi(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return behaviorSubject;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockPositionModule_ProvidesStockPositionSwingOrDayFactory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        StockPositionModule_ProvidesStockPositionSwingOrDayFactory stockPositionModule_ProvidesStockPositionSwingOrDayFactory = ColorUtils;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 12 / 0;
        }
        return stockPositionModule_ProvidesStockPositionSwingOrDayFactory;
    }
}
