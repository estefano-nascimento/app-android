package br.com.xpinc.preferencecenter.core.di;

import br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalytics;
import br.com.xpinc.preferencecenter.core.data.PreferenceCenterAnalyticsImpl;
import br.com.xpinc.preferencecenter.core.data.PreferenceCenterRemoteConfigRepository;
import br.com.xpinc.preferencecenter.core.data.PreferenceCenterRemoteConfigRepositoryImpl;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/preferencecenter/core/di/PreferenceCenterCoreModule;", "", "<init>", "()V", "Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterRemoteConfigRepositoryImpl;", "p0", "Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterRemoteConfigRepository;", "FlutterError", "(Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterRemoteConfigRepositoryImpl;)Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterRemoteConfigRepository;", "Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalyticsImpl;", "Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalytics;", "ColorUtils", "(Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalyticsImpl;)Lbr/com/xpinc/preferencecenter/core/data/PreferenceCenterAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PreferenceCenterCoreModule {
    @Binds
    public abstract PreferenceCenterAnalytics ColorUtils(PreferenceCenterAnalyticsImpl p0);

    @Binds
    public abstract PreferenceCenterRemoteConfigRepository FlutterError(PreferenceCenterRemoteConfigRepositoryImpl p0);
}
