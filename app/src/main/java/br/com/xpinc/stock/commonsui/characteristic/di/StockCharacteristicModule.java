package br.com.xpinc.stock.commonsui.characteristic.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import dagger.Module;
import dagger.Provides;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/di/StockCharacteristicModule;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class StockCharacteristicModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H\u0007¢\u0006\u0004\b\t\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/di/StockCharacteristicModule$Companion;", "", "<init>", "()V", "Lio/reactivex/subjects/BehaviorSubject;", "", "IsEnabledMessage", "()Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final BehaviorSubject<Integer> IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            ColorUtils = i2 % 128;
            BehaviorSubject<Integer> behaviorSubjectColorUtils = BehaviorSubject.ColorUtils(i2 % 2 == 0 ? 71 : 20);
            Intrinsics.checkNotNullExpressionValue(behaviorSubjectColorUtils, "");
            return behaviorSubjectColorUtils;
        }

        @Provides
        @JvmStatic
        @ActivityScope
        public final BehaviorSubject<Quote> FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils + 65;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            BehaviorSubject<Quote> behaviorSubjectFlutterError = BehaviorSubject.FlutterError();
            Intrinsics.checkNotNullExpressionValue(behaviorSubjectFlutterError, "");
            int i4 = ColorUtils + 39;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return behaviorSubjectFlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final BehaviorSubject<Quote> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BehaviorSubject<Quote> behaviorSubjectFlutterError = INSTANCE.FlutterError();
        int i4 = FlutterError + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return behaviorSubjectFlutterError;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    @ActivityScope
    public static final BehaviorSubject<Integer> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessage();
        }
        companion.IsEnabledMessage();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
