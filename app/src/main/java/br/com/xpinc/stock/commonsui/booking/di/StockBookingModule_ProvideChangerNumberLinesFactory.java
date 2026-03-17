package br.com.xpinc.stock.commonsui.booking.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.BehaviorSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class StockBookingModule_ProvideChangerNumberLinesFactory implements Factory<BehaviorSubject<Integer>> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final StockBookingModule FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockBookingModule_ProvideChangerNumberLinesFactory(StockBookingModule stockBookingModule) {
        this.FlutterError = stockBookingModule;
    }

    private BehaviorSubject<Integer> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<Integer> behaviorSubjectColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError);
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubjectColorUtilsCompanion;
    }

    public static StockBookingModule_ProvideChangerNumberLinesFactory IsEnabledMessage(StockBookingModule stockBookingModule) {
        int i = 2 % 2;
        StockBookingModule_ProvideChangerNumberLinesFactory stockBookingModule_ProvideChangerNumberLinesFactory = new StockBookingModule_ProvideChangerNumberLinesFactory(stockBookingModule);
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 90 / 0;
        }
        return stockBookingModule_ProvideChangerNumberLinesFactory;
    }

    private static BehaviorSubject<Integer> ColorUtilsCompanion(StockBookingModule stockBookingModule) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<Integer> behaviorSubject = (BehaviorSubject) Preconditions.IsEnabledMessage(stockBookingModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubject;
    }
}
