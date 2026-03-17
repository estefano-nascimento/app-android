package br.com.xpinc.stock.analysis.watchlist.add.di;

import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class AddSymbolModule_ProvidesSubjectQuoteListPublisherFactory implements Factory<PublishSubject<List<QuoteSearchItem>>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static final AddSymbolModule_ProvidesSubjectQuoteListPublisherFactory IsEnabledMessageCompanion = new AddSymbolModule_ProvidesSubjectQuoteListPublisherFactory();

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        PublishSubject<List<QuoteSearchItem>> publishSubjectFlutterError = FlutterError();
        int i3 = FlutterError + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return publishSubjectFlutterError;
    }

    static {
        int i = ColorUtils + 103;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static PublishSubject<List<QuoteSearchItem>> FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        int i3 = 2 / 0;
        return IsEnabledMessageCompanion();
    }

    private static PublishSubject<List<QuoteSearchItem>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PublishSubject<List<QuoteSearchItem>> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(AddSymbolModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i3 = IsEnabledMessage + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return publishSubject;
    }

    public static AddSymbolModule_ProvidesSubjectQuoteListPublisherFactory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AddSymbolModule_ProvidesSubjectQuoteListPublisherFactory addSymbolModule_ProvidesSubjectQuoteListPublisherFactory = IsEnabledMessageCompanion;
        int i5 = i3 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return addSymbolModule_ProvidesSubjectQuoteListPublisherFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
