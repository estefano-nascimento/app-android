package br.com.xp.shared.repositories.remoteConfig;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Create specific repositories for each feature.")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xp/shared/repositories/remoteConfig/RemoteConfigRepositoryImpl;", "Lbr/com/xp/shared/repositories/remoteConfig/RemoteConfigRepository;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteConfigRepositoryImpl implements RemoteConfigRepository {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RemoteConfig ColorUtils;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/repositories/remoteConfig/RemoteConfigRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Inject
    public RemoteConfigRepositoryImpl(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.ColorUtils = remoteConfig;
    }

    static {
        int i = ColorUtilsCompanion + 9;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
