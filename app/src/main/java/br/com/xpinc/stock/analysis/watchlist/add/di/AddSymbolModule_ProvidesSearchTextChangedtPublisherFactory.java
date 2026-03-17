package br.com.xpinc.stock.analysis.watchlist.add.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class AddSymbolModule_ProvidesSearchTextChangedtPublisherFactory implements Factory<PublishSubject<String>> {
    private static final AddSymbolModule_ProvidesSearchTextChangedtPublisherFactory ColorUtils = new AddSymbolModule_ProvidesSearchTextChangedtPublisherFactory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PublishSubject<String> publishSubjectFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return publishSubjectFlutterError;
    }

    static {
        int i = FlutterError + 113;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static PublishSubject<String> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private static PublishSubject<String> IsEnabledMessage() {
        PublishSubject<String> publishSubject;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(AddSymbolModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
            int i3 = 27 / 0;
        } else {
            publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(AddSymbolModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        }
        int i4 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubject;
    }

    public static AddSymbolModule_ProvidesSearchTextChangedtPublisherFactory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AddSymbolModule_ProvidesSearchTextChangedtPublisherFactory addSymbolModule_ProvidesSearchTextChangedtPublisherFactory = ColorUtils;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return addSymbolModule_ProvidesSearchTextChangedtPublisherFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
