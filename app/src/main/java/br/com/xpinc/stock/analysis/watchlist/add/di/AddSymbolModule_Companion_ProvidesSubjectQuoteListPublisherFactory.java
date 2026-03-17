package br.com.xpinc.stock.analysis.watchlist.add.di;

import br.com.xpinc.stock.analysis.watchlist.add.di.AddSymbolModule;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class AddSymbolModule_Companion_ProvidesSubjectQuoteListPublisherFactory implements Factory<PublishSubject<List<QuoteSearchItem>>> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final AddSymbolModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<List<QuoteSearchItem>> publishSubjectColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectColorUtils;
    }

    private PublishSubject<List<QuoteSearchItem>> ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.IsEnabledMessage);
        }
        int i3 = 76 / 0;
        return ColorUtils(this.IsEnabledMessage);
    }

    private static PublishSubject<List<QuoteSearchItem>> ColorUtils(AddSymbolModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<List<QuoteSearchItem>> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(companion.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubject;
    }
}
