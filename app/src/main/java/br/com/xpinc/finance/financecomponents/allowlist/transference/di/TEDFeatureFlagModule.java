package br.com.xpinc.finance.financecomponents.allowlist.transference.di;

import br.com.xpinc.finance.financecomponents.allowlist.transference.ITEDFeatureFlag;
import br.com.xpinc.finance.financecomponents.allowlist.transference.TEDFeatureFlag;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/transference/di/TEDFeatureFlagModule;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class TEDFeatureFlagModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/transference/di/TEDFeatureFlagModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "Lbr/com/xpinc/finance/financecomponents/allowlist/transference/ITEDFeatureFlag;", "FlutterError", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)Lbr/com/xpinc/finance/financecomponents/allowlist/transference/ITEDFeatureFlag;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ITEDFeatureFlag FlutterError(ICache p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            TEDFeatureFlag tEDFeatureFlag = new TEDFeatureFlag(p0, "isTEDToSameOwnershipEnabled");
            int i2 = IsEnabledMessage + 17;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return tEDFeatureFlag;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final ITEDFeatureFlag ColorUtilsCompanion(ICache p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            TEDFeatureFlag tEDFeatureFlag = new TEDFeatureFlag(p0, "isTEDToOtherOwnershipEnabled");
            int i2 = IsEnabledMessage + 103;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return tEDFeatureFlag;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ITEDFeatureFlag ColorUtilsCompanion(ICache iCache) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ITEDFeatureFlag iTEDFeatureFlagFlutterError = INSTANCE.FlutterError(iCache);
        int i4 = FlutterError + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iTEDFeatureFlagFlutterError;
    }

    @Provides
    @JvmStatic
    public static final ITEDFeatureFlag FlutterError(ICache iCache) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.ColorUtilsCompanion(iCache);
            throw null;
        }
        ITEDFeatureFlag iTEDFeatureFlagColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(iCache);
        int i3 = FlutterError + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iTEDFeatureFlagColorUtilsCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
