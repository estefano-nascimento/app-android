package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import androidx.view.LifecycleObserver;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentChannelImpl;
import br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudMFAEnrollmentFacade;
import br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudValidationChannelFacade;
import br.com.xpinc.mobile.commons.flutter.facade.antifraud.AntiFraudValidationChannelImpl;
import br.com.xpinc.mobile.commons.flutter.facade.di.FlutterChannelKey;
import br.com.xpinc.mobile.commons.flutter.facade.di.FlutterEventChannelKey;
import br.com.xpinc.mobile.commons.lifecycle.di.LifecycleObserverKey;
import br.com.xpinc.mobile.facade.BaseChannel;
import br.com.xpinc.mobile.facade.BaseEventChannel;
import com.appsflyer.AppsFlyerProperties;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/di/AntiFraudChannelModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudMFAEnrollmentChannelImpl;", AppsFlyerProperties.CHANNEL, "Landroidx/lifecycle/LifecycleObserver;", "bindsAntiFraudLifecycle", "(Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudMFAEnrollmentChannelImpl;)Landroidx/lifecycle/LifecycleObserver;", "Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudValidationChannelImpl;", "bindsValidationAntiFraudLifecycle", "(Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudValidationChannelImpl;)Landroidx/lifecycle/LifecycleObserver;", "Lbr/com/xpinc/mobile/facade/BaseChannel;", "bindAntifraudValidationChannel", "(Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudMFAEnrollmentChannelImpl;)Lbr/com/xpinc/mobile/facade/BaseChannel;", "Lbr/com/xpinc/mobile/facade/BaseEventChannel;", "bindsEventChannel", "(Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudMFAEnrollmentChannelImpl;)Lbr/com/xpinc/mobile/facade/BaseEventChannel;", "bindValidationAntifraudValidationChannel", "(Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudValidationChannelImpl;)Lbr/com/xpinc/mobile/facade/BaseChannel;", "bindsValidationEventChannel", "(Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/AntiFraudValidationChannelImpl;)Lbr/com/xpinc/mobile/facade/BaseEventChannel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AntiFraudChannelModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @FlutterChannelKey(AntiFraudMFAEnrollmentFacade.class)
    @Binds
    @IntoMap
    public abstract BaseChannel bindAntifraudValidationChannel(AntiFraudMFAEnrollmentChannelImpl channel);

    @FlutterChannelKey(AntiFraudValidationChannelFacade.class)
    @Binds
    @IntoMap
    public abstract BaseChannel bindValidationAntifraudValidationChannel(AntiFraudValidationChannelImpl channel);

    @LifecycleObserverKey
    @Binds
    @IntoMap
    public abstract LifecycleObserver bindsAntiFraudLifecycle(AntiFraudMFAEnrollmentChannelImpl channel);

    @FlutterEventChannelKey(AntiFraudMFAEnrollmentFacade.class)
    @Binds
    @IntoMap
    public abstract BaseEventChannel bindsEventChannel(AntiFraudMFAEnrollmentChannelImpl channel);

    @LifecycleObserverKey
    @Binds
    @IntoMap
    public abstract LifecycleObserver bindsValidationAntiFraudLifecycle(AntiFraudValidationChannelImpl channel);

    @FlutterEventChannelKey(AntiFraudValidationChannelFacade.class)
    @Binds
    @IntoMap
    public abstract BaseEventChannel bindsValidationEventChannel(AntiFraudValidationChannelImpl channel);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/di/AntiFraudChannelModule$Companion;", "", "<init>", "()V", "Lio/reactivex/subjects/PublishSubject;", "", "providesValidationChannelSubject", "()Lio/reactivex/subjects/PublishSubject;", "providesMFAChannelSubject"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @AntiFraudMFAChannelSubjectKey
        @ActivityScope
        public final PublishSubject<String> providesValidationChannelSubject() {
            int i = 2 % 2;
            int i2 = ColorUtils + 105;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullExpressionValue(PublishSubject.IsEnabledMessage(), "");
                throw null;
            }
            PublishSubject<String> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
            return publishSubjectIsEnabledMessage;
        }

        @Provides
        @JvmStatic
        @AntiFraudValidationChannelSubjectKey
        @ActivityScope
        public final PublishSubject<String> providesMFAChannelSubject() {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            PublishSubject<String> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
            int i4 = ColorUtils + 3;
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
    @AntiFraudMFAChannelSubjectKey
    @ActivityScope
    public static final PublishSubject<String> providesValidationChannelSubject() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.providesValidationChannelSubject();
        }
        companion.providesValidationChannelSubject();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @AntiFraudValidationChannelSubjectKey
    @ActivityScope
    public static final PublishSubject<String> providesMFAChannelSubject() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubjectProvidesMFAChannelSubject = INSTANCE.providesMFAChannelSubject();
        int i4 = ColorUtils + 41;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return publishSubjectProvidesMFAChannelSubject;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessage + 51;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
