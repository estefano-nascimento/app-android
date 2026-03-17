package br.com.xpinc.stock.analysis.watchlist.create.di;

import br.com.xpinc.stock.analysis.watchlist.create.di.CreateWatchlistModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class CreateWatchlistModule_Companion_ProvidesSearchTextChangedtPublisherFactory implements Factory<PublishSubject<String>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final CreateWatchlistModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PublishSubject<String> publishSubjectIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtilsCompanion + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return publishSubjectIsEnabledMessageCompanion;
    }

    private PublishSubject<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubjectColorUtils = ColorUtils(this.IsEnabledMessage);
        int i4 = ColorUtils + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectColorUtils;
    }

    private static PublishSubject<String> ColorUtils(CreateWatchlistModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(companion.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubject;
    }
}
