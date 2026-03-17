package br.com.xpinc.stock.commonsui.characteristic.di;

import br.com.xpinc.stock.commonsui.characteristic.di.StockCharacteristicModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.BehaviorSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class StockCharacteristicModule_Companion_ProvideChangerNumberLinesFactory implements Factory<BehaviorSubject<Integer>> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final StockCharacteristicModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        BehaviorSubject<Integer> behaviorSubjectFlutterError;
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            behaviorSubjectFlutterError = FlutterError();
            int i3 = 25 / 0;
        } else {
            behaviorSubjectFlutterError = FlutterError();
        }
        int i4 = FlutterError + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubjectFlutterError;
    }

    private BehaviorSubject<Integer> FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.IsEnabledMessage);
        }
        IsEnabledMessageCompanion(this.IsEnabledMessage);
        throw null;
    }

    private static BehaviorSubject<Integer> IsEnabledMessageCompanion(StockCharacteristicModule.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<Integer> behaviorSubject = (BehaviorSubject) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubject;
    }
}
