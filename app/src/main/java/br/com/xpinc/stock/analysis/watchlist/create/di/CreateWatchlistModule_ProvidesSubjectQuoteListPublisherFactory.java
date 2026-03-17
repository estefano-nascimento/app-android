package br.com.xpinc.stock.analysis.watchlist.create.di;

import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class CreateWatchlistModule_ProvidesSubjectQuoteListPublisherFactory implements Factory<PublishSubject<List<QuoteSearchItem>>> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final CreateWatchlistModule_ProvidesSubjectQuoteListPublisherFactory IsEnabledMessage = new CreateWatchlistModule_ProvidesSubjectQuoteListPublisherFactory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<List<QuoteSearchItem>> publishSubjectFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return publishSubjectFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 101;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static PublishSubject<List<QuoteSearchItem>> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<List<QuoteSearchItem>> publishSubjectIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectIsEnabledMessage;
    }

    private static PublishSubject<List<QuoteSearchItem>> IsEnabledMessage() {
        PublishSubject<List<QuoteSearchItem>> publishSubject;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(CreateWatchlistModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
            int i3 = 26 / 0;
        } else {
            publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(CreateWatchlistModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        }
        int i4 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return publishSubject;
        }
        throw null;
    }

    public static CreateWatchlistModule_ProvidesSubjectQuoteListPublisherFactory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CreateWatchlistModule_ProvidesSubjectQuoteListPublisherFactory createWatchlistModule_ProvidesSubjectQuoteListPublisherFactory = IsEnabledMessage;
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        return createWatchlistModule_ProvidesSubjectQuoteListPublisherFactory;
    }
}
