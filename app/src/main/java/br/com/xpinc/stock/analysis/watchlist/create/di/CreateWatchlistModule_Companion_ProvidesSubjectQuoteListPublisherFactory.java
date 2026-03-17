package br.com.xpinc.stock.analysis.watchlist.create.di;

import br.com.xpinc.stock.analysis.watchlist.create.di.CreateWatchlistModule;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class CreateWatchlistModule_Companion_ProvidesSubjectQuoteListPublisherFactory implements Factory<PublishSubject<List<QuoteSearchItem>>> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final CreateWatchlistModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<List<QuoteSearchItem>> publishSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectIsEnabledMessageCompanion;
    }

    private PublishSubject<List<QuoteSearchItem>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<List<QuoteSearchItem>> publishSubjectFlutterError = FlutterError(this.FlutterError);
        int i4 = IsEnabledMessage + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectFlutterError;
    }

    private static PublishSubject<List<QuoteSearchItem>> FlutterError(CreateWatchlistModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<List<QuoteSearchItem>> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
        return publishSubject;
    }
}
