package br.com.xpinc.stock.analysis.watchlistdetail.di;

import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import br.com.xpinc.stock.analysis.watchlistdetail.di.WatchlistDetailModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.subjects.BehaviorSubject;

/* JADX INFO: loaded from: classes8.dex */
public final class WatchlistDetailModule_Companion_ProvidesSubjectQuoteListPublisherFactory implements Factory<BehaviorSubject<InsightContent>> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final WatchlistDetailModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private BehaviorSubject<InsightContent> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<InsightContent> behaviorSubjectColorUtils = ColorUtils(this.FlutterError);
        int i4 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return behaviorSubjectColorUtils;
        }
        throw null;
    }

    private static BehaviorSubject<InsightContent> ColorUtils(WatchlistDetailModule.Companion companion) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (BehaviorSubject) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
