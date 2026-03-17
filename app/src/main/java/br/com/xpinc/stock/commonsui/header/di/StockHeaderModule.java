package br.com.xpinc.stock.commonsui.header.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import dagger.Module;
import dagger.Provides;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/commonsui/header/di/StockHeaderModule;", "", "<init>", "()V", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "IsEnabledMessage", "()Lio/reactivex/subjects/BehaviorSubject;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class StockHeaderModule {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    @Provides
    @ActivityScope
    public final BehaviorSubject<Quote> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(BehaviorSubject.FlutterError(), "");
            obj.hashCode();
            throw null;
        }
        BehaviorSubject<Quote> behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
        int i3 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return behaviorSubjectFlutterError;
        }
        throw null;
    }
}
