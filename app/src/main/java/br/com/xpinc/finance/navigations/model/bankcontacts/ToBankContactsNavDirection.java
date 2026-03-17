package br.com.xpinc.finance.navigations.model.bankcontacts;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/bankcontacts/ToBankContactsNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "<init>", "()V", "ToPixLobby", "ToDigitalAccountTransferenceLobby", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/ToBankContactsNavDirection$ToDigitalAccountTransferenceLobby;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/ToBankContactsNavDirection$ToPixLobby;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ToBankContactsNavDirection implements NavDirection {

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/bankcontacts/ToBankContactsNavDirection$ToPixLobby;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/ToBankContactsNavDirection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ToPixLobby extends ToBankContactsNavDirection {
        private static int ColorUtilsCompanion = 1;
        public static final ToPixLobby INSTANCE = new ToPixLobby();
        private static int IsEnabledMessage;

        private ToPixLobby() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 77;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    private ToBankContactsNavDirection() {
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/bankcontacts/ToBankContactsNavDirection$ToDigitalAccountTransferenceLobby;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/ToBankContactsNavDirection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ToDigitalAccountTransferenceLobby extends ToBankContactsNavDirection {
        private static int ColorUtils = 1;
        public static final ToDigitalAccountTransferenceLobby INSTANCE = new ToDigitalAccountTransferenceLobby();
        private static int IsEnabledMessage;

        private ToDigitalAccountTransferenceLobby() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 41;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ ToBankContactsNavDirection(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
