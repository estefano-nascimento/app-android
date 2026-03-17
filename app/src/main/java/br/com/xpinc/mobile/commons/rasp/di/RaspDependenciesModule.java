package br.com.xpinc.mobile.commons.rasp.di;

import br.com.xpinc.mobile.commons.cache.Cache;
import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.rasp.data.RaspCache;
import br.com.xpinc.mobile.commons.rasp.data.RaspCacheImpl;
import br.com.xpinc.mobile.commons.rasp.domain.RaspInteractor;
import br.com.xpinc.mobile.commons.rasp.domain.RaspInteractorImpl;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/rasp/di/RaspDependenciesModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/rasp/data/RaspCacheImpl;", "p0", "Lbr/com/xpinc/mobile/commons/rasp/data/RaspCache;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/rasp/data/RaspCacheImpl;)Lbr/com/xpinc/mobile/commons/rasp/data/RaspCache;", "Lbr/com/xpinc/mobile/commons/rasp/domain/RaspInteractorImpl;", "Lbr/com/xpinc/mobile/commons/rasp/domain/RaspInteractor;", "(Lbr/com/xpinc/mobile/commons/rasp/domain/RaspInteractorImpl;)Lbr/com/xpinc/mobile/commons/rasp/domain/RaspInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class RaspDependenciesModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Singleton
    @Binds
    public abstract RaspCache IsEnabledMessage(RaspCacheImpl p0);

    @Binds
    public abstract RaspInteractor IsEnabledMessage(RaspInteractorImpl p0);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/rasp/di/RaspDependenciesModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "ColorUtils", "()Lbr/com/xpinc/mobile/commons/cache/ICache;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ICache ColorUtils() {
            int i = 2 % 2;
            Cache cache = new Cache();
            int i2 = ColorUtilsCompanion + 27;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return cache;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ICache IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ICache iCacheColorUtils = INSTANCE.ColorUtils();
        int i4 = FlutterError + 77;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iCacheColorUtils;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessageCompanion + 105;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
