package br.com.xpinc.stock.analysis.watchlist.add.di;

import br.com.xpinc.stock.analysis.watchlist.add.di.AddSymbolModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class AddSymbolModule_Companion_ProvidesSearchTextChangedtPublisherFactory implements Factory<PublishSubject<String>> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final AddSymbolModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        PublishSubject<String> publishSubjectIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            publishSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 26 / 0;
        } else {
            publishSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectIsEnabledMessageCompanion;
    }

    private PublishSubject<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubjectIsEnabledMessage = IsEnabledMessage(this.FlutterError);
        int i4 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return publishSubjectIsEnabledMessage;
        }
        throw null;
    }

    private static PublishSubject<String> IsEnabledMessage(AddSymbolModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return publishSubject;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
