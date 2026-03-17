package br.com.xpinc.riskgenius.summary.domain;

import br.com.xpinc.riskgenius.core.cache.GeniusStateCache;
import br.com.xpinc.riskgenius.simulate.domain.model.GeniusState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/riskgenius/summary/domain/GeniusStateUseCase;", "", "Lbr/com/xpinc/riskgenius/core/cache/GeniusStateCache;", "p0", "<init>", "(Lbr/com/xpinc/riskgenius/core/cache/GeniusStateCache;)V", "ColorUtils", "Lbr/com/xpinc/riskgenius/core/cache/GeniusStateCache;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeniusStateUseCase {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final GeniusStateCache FlutterError;

    public GeniusStateUseCase(GeniusStateCache geniusStateCache) {
        Intrinsics.checkNotNullParameter(geniusStateCache, "");
        this.FlutterError = geniusStateCache;
    }

    private static final GeniusState FlutterError(GeniusStateUseCase geniusStateUseCase) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(geniusStateUseCase, "");
        GeniusState geniusStateColorUtilsCompanion = geniusStateUseCase.FlutterError.ColorUtilsCompanion();
        if (geniusStateColorUtilsCompanion != null) {
            return geniusStateColorUtilsCompanion;
        }
        int i4 = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return GeniusState.UNKNOWN;
        }
        GeniusState geniusState = GeniusState.UNKNOWN;
        throw null;
    }

    public static /* synthetic */ GeniusState ColorUtilsCompanion(GeniusStateUseCase geniusStateUseCase) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        GeniusState geniusStateFlutterError = FlutterError(geniusStateUseCase);
        int i4 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return geniusStateFlutterError;
    }
}
