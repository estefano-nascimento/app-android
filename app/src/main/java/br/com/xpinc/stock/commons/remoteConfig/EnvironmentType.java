package br.com.xpinc.stock.commons.remoteConfig;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xpinc/stock/commons/remoteConfig/EnvironmentType;", "", "<init>", "()V", "WebSocket", "Lbr/com/xpinc/stock/commons/remoteConfig/EnvironmentType$WebSocket;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class EnvironmentType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commons/remoteConfig/EnvironmentType$WebSocket;", "Lbr/com/xpinc/stock/commons/remoteConfig/EnvironmentType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class WebSocket extends EnvironmentType {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final WebSocket INSTANCE = new WebSocket();

        private WebSocket() {
            super(null);
        }

        static {
            int i = FlutterError + 117;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    private EnvironmentType() {
    }

    public /* synthetic */ EnvironmentType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
