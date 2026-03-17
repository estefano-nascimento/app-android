package br.com.xpinc.stock.commonsui.characteristic.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.BehaviorSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class StockCharacteristicModule_ProvideChangerNumberLinesFactory implements Factory<BehaviorSubject<Integer>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static final StockCharacteristicModule_ProvideChangerNumberLinesFactory IsEnabledMessage = new StockCharacteristicModule_ProvideChangerNumberLinesFactory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        BehaviorSubject<Integer> behaviorSubjectColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 51 / 0;
        }
        return behaviorSubjectColorUtilsCompanion;
    }

    static {
        int i = ColorUtils + 83;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 47 / 0;
        }
    }

    private static BehaviorSubject<Integer> ColorUtilsCompanion() {
        BehaviorSubject<Integer> behaviorSubjectIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            behaviorSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 43 / 0;
        } else {
            behaviorSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = FlutterError + 37;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return behaviorSubjectIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static BehaviorSubject<Integer> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        BehaviorSubject<Integer> behaviorSubject = (BehaviorSubject) Preconditions.IsEnabledMessage(StockCharacteristicModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i3 = IsEnabledMessageCompanion + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return behaviorSubject;
    }

    public static StockCharacteristicModule_ProvideChangerNumberLinesFactory FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockCharacteristicModule_ProvideChangerNumberLinesFactory stockCharacteristicModule_ProvideChangerNumberLinesFactory = IsEnabledMessage;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stockCharacteristicModule_ProvideChangerNumberLinesFactory;
    }
}
