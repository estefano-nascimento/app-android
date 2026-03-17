package br.com.xpinc.riskgenius.core.cache;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.riskgenius.simulate.domain.model.SimulateRiskContent;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR(\u0010\t\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCacheImpl;", "Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "", "ColorUtils", "()V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateRiskContent;", "IsEnabledMessage", "()Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateRiskContent;", "FlutterError", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateRiskContent;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimulateRiskCacheImpl implements SimulateRiskCache {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ICache ColorUtils;

    @Inject
    public SimulateRiskCacheImpl(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.ColorUtils = iCache;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCacheImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.riskgenius.core.cache.SimulateRiskCache
    public final SimulateRiskContent IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SimulateRiskContent simulateRiskContent = (SimulateRiskContent) this.ColorUtils.ColorUtils("simulateContentEntry");
        int i4 = ColorUtils + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return simulateRiskContent;
        }
        throw null;
    }

    @Override // br.com.xpinc.riskgenius.core.cache.SimulateRiskCache
    public final void FlutterError(SimulateRiskContent simulateRiskContent) {
        int i = 2 % 2;
        if (simulateRiskContent != null) {
            int i2 = ColorUtils + 59;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                this.ColorUtils.ColorUtils("simulateContentEntry", simulateRiskContent);
                int i3 = 32 / 0;
            } else {
                this.ColorUtils.ColorUtils("simulateContentEntry", simulateRiskContent);
            }
        }
        int i4 = FlutterError + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.riskgenius.core.cache.SimulateRiskCache
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.ColorUtils.IsEnabledMessageCompanion("simulateContentEntry");
            obj.hashCode();
            throw null;
        }
        this.ColorUtils.IsEnabledMessageCompanion("simulateContentEntry");
        int i3 = FlutterError + 53;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 72 / 0;
        }
    }
}
