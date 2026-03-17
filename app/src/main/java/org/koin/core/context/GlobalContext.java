package org.koin.core.context;

import kotlin.Metadata;
import kotlin.Unit;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;
import org.koin.core.error.KoinAppAlreadyStartedException;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lorg/koin/core/context/GlobalContext;", "Lorg/koin/core/context/KoinContext;", "<init>", "()V", "Lorg/koin/core/Koin;", "ColorUtils", "()Lorg/koin/core/Koin;", "Lorg/koin/core/KoinApplication;", "p0", "", "FlutterError", "(Lorg/koin/core/KoinApplication;)V", "IsEnabledMessageCompanion", "Lorg/koin/core/Koin;"}, k = 1, mv = {2, 2, 0})
public final class GlobalContext implements KoinContext {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Koin ColorUtils;

    @Override // org.koin.core.context.KoinContext
    public final Koin ColorUtils() {
        Koin koin = this.ColorUtils;
        if (koin != null) {
            return koin;
        }
        throw new IllegalStateException("KoinApplication has not been started".toString());
    }

    @Override // org.koin.core.context.KoinContext
    public final void FlutterError(KoinApplication p0) {
        synchronized (this) {
            if (this.ColorUtils != null) {
                throw new KoinAppAlreadyStartedException("A Koin Application has already been started");
            }
            this.ColorUtils = p0.ColorUtilsCompanion;
            Unit unit = Unit.INSTANCE;
        }
    }
}
