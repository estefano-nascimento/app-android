package br.com.xpinc.stock.di;

import br.com.xpinc.mobile.commons.di.ActivityScope;
import dagger.Module;
import dagger.Provides;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/di/StockPublishModule;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockPublishModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/di/StockPublishModule$Companion;", "", "<init>", "()V", "Lio/reactivex/subjects/PublishSubject;", "", "ColorUtilsCompanion", "()Lio/reactivex/subjects/PublishSubject;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "publisherViewPagerServices")
        @ActivityScope
        public final PublishSubject<Boolean> ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 15;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                PublishSubject<Boolean> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
                Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
                return publishSubjectIsEnabledMessage;
            }
            PublishSubject<Boolean> publishSubjectIsEnabledMessage2 = PublishSubject.IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage2, "");
            int i3 = 29 / 0;
            return publishSubjectIsEnabledMessage2;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "publisherViewPagerHome")
        @ActivityScope
        public final PublishSubject<Boolean> ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 81;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            PublishSubject<Boolean> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
            int i4 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return publishSubjectIsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "publisherViewPagerServices")
    @ActivityScope
    public static final PublishSubject<Boolean> FlutterError() {
        PublishSubject<Boolean> publishSubjectColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            publishSubjectColorUtilsCompanion = INSTANCE.ColorUtilsCompanion();
            int i3 = 27 / 0;
        } else {
            publishSubjectColorUtilsCompanion = INSTANCE.ColorUtilsCompanion();
        }
        int i4 = ColorUtilsCompanion + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
        return publishSubjectColorUtilsCompanion;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "publisherViewPagerHome")
    @ActivityScope
    public static final PublishSubject<Boolean> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<Boolean> publishSubjectColorUtils = INSTANCE.ColorUtils();
        int i4 = FlutterError + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return publishSubjectColorUtils;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessage + 79;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
