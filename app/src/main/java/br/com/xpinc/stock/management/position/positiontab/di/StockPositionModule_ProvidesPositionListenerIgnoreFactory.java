package br.com.xpinc.stock.management.position.positiontab.di;

import br.com.xpinc.credit.servicecore.R;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionModule_ProvidesPositionListenerIgnoreFactory implements Factory<PublishSubject<Boolean>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static final StockPositionModule_ProvidesPositionListenerIgnoreFactory IsEnabledMessageCompanion = new StockPositionModule_ProvidesPositionListenerIgnoreFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 57;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static PublishSubject<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private static PublishSubject<Boolean> ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PublishSubject<Boolean> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage((PublishSubject) StockPositionModule.ColorUtilsCompanion(new Object[0], R.raw.IsEnabledMessage(), 1516710753, R.raw.IsEnabledMessage(), R.raw.IsEnabledMessage(), -1516710752, R.raw.IsEnabledMessage()), "Cannot return null from a non-@Nullable @Provides method");
        int i3 = FlutterError + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return publishSubject;
    }

    public static StockPositionModule_ProvidesPositionListenerIgnoreFactory FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion;
        }
        throw null;
    }
}
