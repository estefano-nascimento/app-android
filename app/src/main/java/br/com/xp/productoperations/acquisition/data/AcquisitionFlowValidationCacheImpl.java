package br.com.xp.productoperations.acquisition.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR$\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u0007\u0010\u000eR$\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000b8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\r\"\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCacheImpl;", "Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "", "ColorUtils", "()V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "", "FlutterError", "()Z", "(Z)V", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionFlowValidationCacheImpl implements AcquisitionFlowValidationCache {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ICache ColorUtils;

    @Inject
    public AcquisitionFlowValidationCacheImpl(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.ColorUtils = iCache;
    }

    @Override // br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache
    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) this.ColorUtils.ColorUtils("hasRiskGeniusContent");
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        int i4 = ColorUtilsCompanion + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
        return zBooleanValue;
    }

    @Override // br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache
    public final void ColorUtils(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.ColorUtils("hasRiskGeniusContent", Boolean.valueOf(z));
            return;
        }
        this.ColorUtils.ColorUtils("hasRiskGeniusContent", Boolean.valueOf(z));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache
    public final boolean IsEnabledMessage() {
        boolean zBooleanValue;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) this.ColorUtils.ColorUtils("isRiskGeniusEnabled");
        if (bool != null) {
            int i4 = ColorUtils + 67;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            zBooleanValue = bool.booleanValue();
            if (i5 != 0) {
                int i6 = 26 / 0;
            }
        } else {
            int i7 = ColorUtilsCompanion + 77;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            zBooleanValue = false;
        }
        int i9 = ColorUtilsCompanion + 3;
        ColorUtils = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 19 / 0;
        }
        return zBooleanValue;
    }

    @Override // br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache
    public final void ColorUtilsCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ColorUtils("isRiskGeniusEnabled", Boolean.valueOf(z));
        int i4 = ColorUtilsCompanion + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 52 / 0;
        }
    }

    @Override // br.com.xp.productoperations.acquisition.data.AcquisitionFlowValidationCache
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.IsEnabledMessageCompanion("isRiskGeniusEnabled");
        this.ColorUtils.IsEnabledMessageCompanion("hasRiskGeniusContent");
        int i4 = ColorUtils + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/acquisition/data/AcquisitionFlowValidationCacheImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 13;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
