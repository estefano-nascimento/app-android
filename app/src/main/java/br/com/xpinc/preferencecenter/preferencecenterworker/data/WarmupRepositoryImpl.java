package br.com.xpinc.preferencecenter.preferencecenterworker.data;

import io.reactivex.Completable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupRepositoryImpl;", "Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupRepository;", "Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupService;", "p0", "<init>", "(Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupService;)V", "Lio/reactivex/Completable;", "FlutterError", "()Lio/reactivex/Completable;", "IsEnabledMessage", "Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupService;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WarmupRepositoryImpl implements WarmupRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final WarmupService IsEnabledMessageCompanion;

    @Inject
    public WarmupRepositoryImpl(WarmupService warmupService) {
        Intrinsics.checkNotNullParameter(warmupService, "");
        this.IsEnabledMessageCompanion = warmupService;
    }

    @Override // br.com.xpinc.preferencecenter.preferencecenterworker.data.WarmupRepository
    public final Completable FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            throw null;
        }
        Completable completableColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        int i3 = ColorUtils + 67;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return completableColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }
}
