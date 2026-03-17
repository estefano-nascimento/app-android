package br.com.xpinc.stock.analysis.watchlistdetail.di;

import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.BehaviorSubject;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailModule_ProvidesSubjectQuoteListPublisherFactory implements Factory<BehaviorSubject<InsightContent>> {
    private static int ColorUtils = 1;
    private static final WatchlistDetailModule_ProvidesSubjectQuoteListPublisherFactory ColorUtilsCompanion = new WatchlistDetailModule_ProvidesSubjectQuoteListPublisherFactory();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<InsightContent> behaviorSubjectFlutterError = FlutterError();
        int i4 = FlutterError + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubjectFlutterError;
    }

    static {
        int i = IsEnabledMessage + 25;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 39 / 0;
        }
    }

    private static BehaviorSubject<InsightContent> FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<InsightContent> behaviorSubjectIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return behaviorSubjectIsEnabledMessage;
        }
        throw null;
    }

    private static BehaviorSubject<InsightContent> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<InsightContent> behaviorSubject = (BehaviorSubject) Preconditions.IsEnabledMessage(WatchlistDetailModule.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return behaviorSubject;
    }

    public static WatchlistDetailModule_ProvidesSubjectQuoteListPublisherFactory ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        WatchlistDetailModule_ProvidesSubjectQuoteListPublisherFactory watchlistDetailModule_ProvidesSubjectQuoteListPublisherFactory = ColorUtilsCompanion;
        int i5 = i3 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return watchlistDetailModule_ProvidesSubjectQuoteListPublisherFactory;
    }
}
