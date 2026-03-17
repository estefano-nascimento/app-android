package br.com.xpinc.mobile.commons.session.balanceprovider.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/BalanceIntent;", "", "<init>", "()V", "LoadFromApi", "ForceUpdate", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/BalanceIntent$ForceUpdate;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/BalanceIntent$LoadFromApi;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BalanceIntent {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/BalanceIntent$LoadFromApi;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/BalanceIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LoadFromApi extends BalanceIntent {
        public static final LoadFromApi INSTANCE = new LoadFromApi();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private LoadFromApi() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 103;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private BalanceIntent() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/BalanceIntent$ForceUpdate;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/BalanceIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ForceUpdate extends BalanceIntent {
        private static int ColorUtils = 0;
        public static final ForceUpdate INSTANCE = new ForceUpdate();
        private static int IsEnabledMessage = 1;

        private ForceUpdate() {
            super(null);
        }

        static {
            int i = ColorUtils + 109;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ BalanceIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
