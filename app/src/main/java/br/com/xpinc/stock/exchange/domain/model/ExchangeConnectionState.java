package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState;", "", "<init>", "()V", "CONNECTED", "CONNECTING", "DISCONNECTED", "Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState$CONNECTED;", "Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState$CONNECTING;", "Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState$DISCONNECTED;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ExchangeConnectionState {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState$CONNECTED;", "Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState;", "", "serverName", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState$CONNECTED;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getServerName"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class CONNECTED extends ExchangeConnectionState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final String serverName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CONNECTED(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.serverName = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.serverName;
            StringBuilder sb = new StringBuilder("CONNECTED(serverName=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 107;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.serverName.hashCode();
            int i4 = ColorUtils + 43;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getServerName() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 53;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.serverName;
            int i5 = i2 + 85;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 117;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof CONNECTED)) {
                return false;
            }
            if (Intrinsics.areEqual(this.serverName, ((CONNECTED) other).serverName)) {
                return true;
            }
            int i3 = IsEnabledMessageCompanion + 57;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        public final CONNECTED copy(String serverName) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(serverName, "");
            CONNECTED connected = new CONNECTED(serverName);
            int i2 = IsEnabledMessageCompanion + 89;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 42 / 0;
            }
            return connected;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 47;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.serverName;
            int i5 = i3 + 119;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ CONNECTED copy$default(CONNECTED connected, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessageCompanion + 107;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    str = connected.serverName;
                    int i4 = 96 / 0;
                } else {
                    str = connected.serverName;
                }
            }
            CONNECTED connectedCopy = connected.copy(str);
            int i5 = ColorUtils + 121;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 13 / 0;
            }
            return connectedCopy;
        }
    }

    private ExchangeConnectionState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState$CONNECTING;", "Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CONNECTING extends ExchangeConnectionState {
        private static int ColorUtilsCompanion = 1;
        public static final CONNECTING INSTANCE = new CONNECTING();
        private static int IsEnabledMessageCompanion;

        private CONNECTING() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 107;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState$DISCONNECTED;", "Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DISCONNECTED extends ExchangeConnectionState {
        private static int ColorUtils = 1;
        public static final DISCONNECTED INSTANCE = new DISCONNECTED();
        private static int IsEnabledMessage;

        private DISCONNECTED() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 113;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ ExchangeConnectionState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
