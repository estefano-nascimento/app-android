package br.com.xpinc.stock.analysis.watchlist.create.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.PublishSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class CreateWatchlistModule_ProvidesSearchTextChangedtPublisherFactory implements Factory<PublishSubject<String>> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final CreateWatchlistModule_ProvidesSearchTextChangedtPublisherFactory IsEnabledMessage = new CreateWatchlistModule_ProvidesSearchTextChangedtPublisherFactory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        PublishSubject<String> publishSubjectColorUtils = ColorUtils();
        int i3 = ColorUtils + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return publishSubjectColorUtils;
    }

    static {
        int i = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private static PublishSubject<String> ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static PublishSubject<String> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubject = (PublishSubject) Preconditions.IsEnabledMessage(CreateWatchlistModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return publishSubject;
    }

    public static CreateWatchlistModule_ProvidesSearchTextChangedtPublisherFactory IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        CreateWatchlistModule_ProvidesSearchTextChangedtPublisherFactory createWatchlistModule_ProvidesSearchTextChangedtPublisherFactory = IsEnabledMessage;
        int i5 = i3 + 111;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return createWatchlistModule_ProvidesSearchTextChangedtPublisherFactory;
    }
}
