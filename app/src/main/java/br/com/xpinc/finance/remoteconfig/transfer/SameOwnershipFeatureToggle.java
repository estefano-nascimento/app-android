package br.com.xpinc.finance.remoteconfig.transfer;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002"}, d2 = {"Lbr/com/xpinc/finance/remoteconfig/transfer/SameOwnershipFeatureToggle;", "Lbr/com/xpinc/finance/remoteconfig/transfer/IOwnershipFeatureToggle;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SameOwnershipFeatureToggle implements IOwnershipFeatureToggle {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/remoteconfig/transfer/SameOwnershipFeatureToggle$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 79;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
