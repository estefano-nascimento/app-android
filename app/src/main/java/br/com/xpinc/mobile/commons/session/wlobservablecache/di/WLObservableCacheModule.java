package br.com.xpinc.mobile.commons.session.wlobservablecache.di;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.session.wlobservablecache.data.WLObservableCache;
import br.com.xpinc.mobile.commons.session.wlobservablecache.data.WLObservableCacheImpl;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/wlobservablecache/di/WLObservableCacheModule;", "", "<init>", "()V", "Landroid/content/SharedPreferences;", "p0", "Lbr/com/xpinc/mobile/commons/session/wlobservablecache/data/WLObservableCache;", "", "IsEnabledMessageCompanion", "(Landroid/content/SharedPreferences;)Lbr/com/xpinc/mobile/commons/session/wlobservablecache/data/WLObservableCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class WLObservableCacheModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Provides
    @Singleton
    public final WLObservableCache<Integer> IsEnabledMessageCompanion(SharedPreferences p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        WLObservableCacheImpl wLObservableCacheImpl = new WLObservableCacheImpl(p0, "badge_count_prefs");
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return wLObservableCacheImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/wlobservablecache/di/WLObservableCacheModule$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 97;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 16 / 0;
        }
    }
}
