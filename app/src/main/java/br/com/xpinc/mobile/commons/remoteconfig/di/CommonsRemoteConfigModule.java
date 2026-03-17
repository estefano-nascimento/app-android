package br.com.xpinc.mobile.commons.remoteconfig.di;

import android.content.SharedPreferences;
import androidx.view.LifecycleObserver;
import br.com.xpinc.mobile.commons.cache.Cache;
import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.lifecycle.di.LifecycleObserverKey;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfigLifecycleObserver;
import br.com.xpinc.mobile.commons.remoteconfig.data.RemoteConfigTracker;
import br.com.xpinc.mobile.commons.remoteconfig.data.RemoteConfigTrackerImpl;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.google.firebase.remoteconfig.ktx.RemoteConfigKt;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0007\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0007\u0010\rJ\u0017\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0007\u0010\u0010J\u001f\u0010\n\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\n\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/commons/remoteconfig/di/CommonsRemoteConfigModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfigLifecycleObserver;", "p0", "Landroidx/lifecycle/LifecycleObserver;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfigLifecycleObserver;)Landroidx/lifecycle/LifecycleObserver;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "IsEnabledMessageCompanion", "()Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "()Lbr/com/xpinc/mobile/commons/cache/ICache;", "Landroid/content/SharedPreferences;", "Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigTracker;", "(Landroid/content/SharedPreferences;)Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigTracker;", "p1", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xpinc/mobile/commons/remoteconfig/data/RemoteConfigTracker;)Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class CommonsRemoteConfigModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Provides
    @LifecycleObserverKey
    @IntoMap
    public final LifecycleObserver ColorUtilsCompanion(RemoteConfigLifecycleObserver p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return p0;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        throw null;
    }

    private static final Unit IsEnabledMessage(FirebaseRemoteConfigSettings.Builder builder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(builder, "");
        builder.setMinimumFetchIntervalInSeconds(60L);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
        return unit;
    }

    @Provides
    public final FirebaseRemoteConfig IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FirebaseRemoteConfig firebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
        Intrinsics.checkNotNullExpressionValue(firebaseRemoteConfig, "");
        firebaseRemoteConfig.setConfigSettingsAsync(RemoteConfigKt.remoteConfigSettings(new Function1() { // from class: br.com.xpinc.mobile.commons.remoteconfig.di.CommonsRemoteConfigModule$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 77;
                IsEnabledMessageCompanion = i3 % 128;
                FirebaseRemoteConfigSettings.Builder builder = (FirebaseRemoteConfigSettings.Builder) obj;
                if (i3 % 2 == 0) {
                    CommonsRemoteConfigModule.ColorUtils(builder);
                    throw null;
                }
                Unit unitColorUtils = CommonsRemoteConfigModule.ColorUtils(builder);
                int i4 = IsEnabledMessageCompanion + 43;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 48 / 0;
                }
                return unitColorUtils;
            }
        }));
        int i2 = IsEnabledMessage + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return firebaseRemoteConfig;
    }

    @Provides
    @Singleton
    public final ICache ColorUtilsCompanion() {
        int i = 2 % 2;
        Cache cache = new Cache();
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 67 / 0;
        }
        return cache;
    }

    @Provides
    public final RemoteConfigTracker ColorUtilsCompanion(SharedPreferences p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RemoteConfigTrackerImpl remoteConfigTrackerImpl = new RemoteConfigTrackerImpl(p0);
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return remoteConfigTrackerImpl;
    }

    @Provides
    public final RemoteConfig IsEnabledMessageCompanion(FirebaseRemoteConfig p0, RemoteConfigTracker p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        RemoteConfig remoteConfig = new RemoteConfig(p0, p1);
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return remoteConfig;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/remoteconfig/di/CommonsRemoteConfigModule$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit ColorUtils(FirebaseRemoteConfigSettings.Builder builder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(builder);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(builder);
        int i3 = ColorUtils + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }
}
