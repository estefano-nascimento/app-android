package br.com.xpinc.stock.commonsui.booking.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Module;
import dagger.Provides;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/di/StockBookingModule;", "", "<init>", "()V", "Lio/reactivex/subjects/PublishSubject;", "", "IsEnabledMessage", "()Lio/reactivex/subjects/PublishSubject;", "Lio/reactivex/subjects/BehaviorSubject;", "", "IsEnabledMessageCompanion", "()Lio/reactivex/subjects/BehaviorSubject;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class StockBookingModule {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Provides
    @ActivityScope
    public final PublishSubject<Boolean> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(PublishSubject.IsEnabledMessage(), "");
            throw null;
        }
        PublishSubject<Boolean> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
        return publishSubjectIsEnabledMessage;
    }

    @Provides
    @ActivityScope
    public final BehaviorSubject<Integer> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        BehaviorSubject<Integer> behaviorSubjectColorUtils = BehaviorSubject.ColorUtils(i2 % 2 == 0 ? 43 : 10);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectColorUtils, "");
        int i3 = FlutterError + 77;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return behaviorSubjectColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
