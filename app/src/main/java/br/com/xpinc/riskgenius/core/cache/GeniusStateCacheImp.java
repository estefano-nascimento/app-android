package br.com.xpinc.riskgenius.core.cache;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.riskgenius.simulate.domain.model.GeniusState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR(\u0010\t\u001a\u0004\u0018\u00010\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\f8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\r\"\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/riskgenius/core/cache/GeniusStateCacheImp;", "Lbr/com/xpinc/riskgenius/core/cache/GeniusStateCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "", "IsEnabledMessageCompanion", "()V", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "FlutterError", "Lbr/com/xpinc/riskgenius/simulate/domain/model/GeniusState;", "()Lbr/com/xpinc/riskgenius/simulate/domain/model/GeniusState;", "IsEnabledMessage", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/GeniusState;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GeniusStateCacheImp implements GeniusStateCache {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ICache FlutterError;

    public GeniusStateCacheImp(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.FlutterError = iCache;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/core/cache/GeniusStateCacheImp$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.riskgenius.core.cache.GeniusStateCache
    public final GeniusState ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        GeniusState geniusState = (GeniusState) this.FlutterError.ColorUtils("geniusStateEntry");
        int i4 = ColorUtils + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return geniusState;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // br.com.xpinc.riskgenius.core.cache.GeniusStateCache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(br.com.xpinc.riskgenius.simulate.domain.model.GeniusState r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.riskgenius.core.cache.GeniusStateCacheImp.IsEnabledMessageCompanion
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.core.cache.GeniusStateCacheImp.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L14
            r1 = 7
            int r1 = r1 / 0
            if (r4 == 0) goto L1d
            goto L16
        L14:
            if (r4 == 0) goto L1d
        L16:
            br.com.xpinc.mobile.commons.cache.ICache r1 = r3.FlutterError
            java.lang.String r2 = "geniusStateEntry"
            r1.ColorUtils(r2, r4)
        L1d:
            int r4 = br.com.xpinc.riskgenius.core.cache.GeniusStateCacheImp.IsEnabledMessageCompanion
            int r4 = r4 + 33
            int r1 = r4 % 128
            br.com.xpinc.riskgenius.core.cache.GeniusStateCacheImp.ColorUtils = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L29
            return
        L29:
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.core.cache.GeniusStateCacheImp.IsEnabledMessage(br.com.xpinc.riskgenius.simulate.domain.model.GeniusState):void");
    }

    @Override // br.com.xpinc.riskgenius.core.cache.GeniusStateCache
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.FlutterError.IsEnabledMessageCompanion("geniusStateEntry");
            int i3 = 13 / 0;
        } else {
            this.FlutterError.IsEnabledMessageCompanion("geniusStateEntry");
        }
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 19;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
