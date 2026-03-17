package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/Environment;", "", "<init>", "()V", "WebSocket", "Tcp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Environment {
    public static final Environment INSTANCE = new Environment();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u0011\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001a\u0010\u0013\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001a\u0010\u0019\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/Environment$WebSocket;", "", "<init>", "()V", "Lrico/com/br/library/bull/socketsdk/data/model/WebSocketEnvironment;", "QUOTE_PROD", "Lrico/com/br/library/bull/socketsdk/data/model/WebSocketEnvironment;", "getQUOTE_PROD", "()Lrico/com/br/library/bull/socketsdk/data/model/WebSocketEnvironment;", "TRADE_PROD", "getTRADE_PROD", "QUOTE_HOMOLOG", "getQUOTE_HOMOLOG", "TRADE_HOMOLOG", "getTRADE_HOMOLOG", "DEV", "getDEV", "STAGE", "getSTAGE", "PROD_HUB_1", "getPROD_HUB_1", "PROD_HUB_2", "getPROD_HUB_2", "PROD_HUB_3", "getPROD_HUB_3", "PROD_LEGACY", "getPROD_LEGACY"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class WebSocket {
        private static final WebSocketEnvironment DEV;
        public static final WebSocket INSTANCE = new WebSocket();
        private static final WebSocketEnvironment PROD_HUB_1;
        private static final WebSocketEnvironment PROD_HUB_2;
        private static final WebSocketEnvironment PROD_HUB_3;
        private static final WebSocketEnvironment PROD_LEGACY;
        private static final WebSocketEnvironment QUOTE_HOMOLOG;
        private static final WebSocketEnvironment QUOTE_PROD;
        private static final WebSocketEnvironment STAGE;
        private static final WebSocketEnvironment TRADE_HOMOLOG;
        private static final WebSocketEnvironment TRADE_PROD;

        private WebSocket() {
        }

        static {
            WebSocketEnvironment webSocketEnvironment = new WebSocketEnvironment("wss://hub-mobile-ws.xpi.com.br", 443, "quote", SocketEnvironment.ChannelType.QUOTE);
            QUOTE_PROD = webSocketEnvironment;
            TRADE_PROD = new WebSocketEnvironment("wss://hub-mobile-ws.xpi.com.br", 443, "trade", SocketEnvironment.ChannelType.TRADE);
            QUOTE_HOMOLOG = new WebSocketEnvironment("wss://10.50.0.233", 8095, "Corporate.Platforms.Hub/Quote?ListenerName=MainWS", SocketEnvironment.ChannelType.QUOTE);
            TRADE_HOMOLOG = new WebSocketEnvironment("wss://10.50.0.233", 8095, "Corporate.Platforms.Hub/Trade?ListenerName=MainWS", SocketEnvironment.ChannelType.TRADE);
            DEV = new WebSocketEnvironment("wss://10.40.0.93", 8095, "Corporate.Platforms.Hub/Trade?ListenerName=MainWS", SocketEnvironment.ChannelType.TRADE);
            STAGE = webSocketEnvironment;
            PROD_HUB_1 = new WebSocketEnvironment("ws://hub01-api.xpi.com.br", 8095, "Corporate.Platforms.Hub/Quote?ListenerName=MainWS", SocketEnvironment.ChannelType.QUOTE);
            PROD_HUB_2 = new WebSocketEnvironment("ws://hub02-api.xpi.com.br", 8095, "Corporate.Platforms.Hub/Quote?ListenerName=MainWS", SocketEnvironment.ChannelType.QUOTE);
            PROD_HUB_3 = new WebSocketEnvironment("ws://hub03-api.xpi.com.br", 8095, "Corporate.Platforms.Hub/Quote?ListenerName=MainWS", SocketEnvironment.ChannelType.QUOTE);
            PROD_LEGACY = new WebSocketEnvironment("ws://hub-api.xpi.com.br", 8095, "Corporate.Platforms.Hub/Quote?ListenerName=MainWS", SocketEnvironment.ChannelType.QUOTE);
        }

        public final WebSocketEnvironment getTRADE_PROD() {
            return TRADE_PROD;
        }

        public final WebSocketEnvironment getTRADE_HOMOLOG() {
            return TRADE_HOMOLOG;
        }

        public final WebSocketEnvironment getSTAGE() {
            return STAGE;
        }

        public final WebSocketEnvironment getQUOTE_PROD() {
            return QUOTE_PROD;
        }

        public final WebSocketEnvironment getQUOTE_HOMOLOG() {
            return QUOTE_HOMOLOG;
        }

        public final WebSocketEnvironment getPROD_LEGACY() {
            return PROD_LEGACY;
        }

        public final WebSocketEnvironment getPROD_HUB_3() {
            return PROD_HUB_3;
        }

        public final WebSocketEnvironment getPROD_HUB_2() {
            return PROD_HUB_2;
        }

        public final WebSocketEnvironment getPROD_HUB_1() {
            return PROD_HUB_1;
        }

        public final WebSocketEnvironment getDEV() {
            return DEV;
        }
    }

    private Environment() {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001a\u0010\u0011\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u001a\u0010\u0013\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u001a\u0010\u0019\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u001a\u0010\u001d\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u001a\u0010\u001f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u001a\u0010!\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u001a\u0010#\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/Environment$Tcp;", "", "<init>", "()V", "Lrico/com/br/library/bull/socketsdk/data/model/TcpEnvironment;", "PROD", "Lrico/com/br/library/bull/socketsdk/data/model/TcpEnvironment;", "getPROD", "()Lrico/com/br/library/bull/socketsdk/data/model/TcpEnvironment;", "QUOTE_PROD", "getQUOTE_PROD", "TRADE_PROD", "getTRADE_PROD", "PRE_PROD", "getPRE_PROD", "HOMOLOG", "getHOMOLOG", "QUOTE_HOMOLOG", "getQUOTE_HOMOLOG", "TRADE_HOMOLOG", "getTRADE_HOMOLOG", "DEV", "getDEV", "QUOTE_DEV", "getQUOTE_DEV", "TRADE_DEV", "getTRADE_DEV", "STAGE", "getSTAGE", "PROD_HUB_1", "getPROD_HUB_1", "PROD_HUB_2", "getPROD_HUB_2", "PROD_HUB_3", "getPROD_HUB_3", "PROD_LEGACY", "getPROD_LEGACY"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Tcp {
        private static final TcpEnvironment DEV;
        private static final TcpEnvironment HOMOLOG;
        public static final Tcp INSTANCE = new Tcp();
        private static final TcpEnvironment PRE_PROD;
        private static final TcpEnvironment PROD;
        private static final TcpEnvironment PROD_HUB_1;
        private static final TcpEnvironment PROD_HUB_2;
        private static final TcpEnvironment PROD_HUB_3;
        private static final TcpEnvironment PROD_LEGACY;
        private static final TcpEnvironment QUOTE_DEV;
        private static final TcpEnvironment QUOTE_HOMOLOG;
        private static final TcpEnvironment QUOTE_PROD;
        private static final TcpEnvironment STAGE;
        private static final TcpEnvironment TRADE_DEV;
        private static final TcpEnvironment TRADE_HOMOLOG;
        private static final TcpEnvironment TRADE_PROD;

        private Tcp() {
        }

        static {
            TcpEnvironment tcpEnvironment = new TcpEnvironment("hub-mobile-api.xpi.com.br", 80, SocketEnvironment.ChannelType.QUOTE);
            PROD = tcpEnvironment;
            QUOTE_PROD = new TcpEnvironment("hub-mobile-api.xpi.com.br", 80, SocketEnvironment.ChannelType.QUOTE);
            TRADE_PROD = new TcpEnvironment("hub-mobile-api.xpi.com.br", 80, SocketEnvironment.ChannelType.TRADE);
            PRE_PROD = new TcpEnvironment("191.237.253.201", 80, SocketEnvironment.ChannelType.ALL);
            HOMOLOG = new TcpEnvironment("hub-hml-api.xpi.com.br", 80, SocketEnvironment.ChannelType.ALL);
            QUOTE_HOMOLOG = new TcpEnvironment("hub-hml-api.xpi.com.br", 80, SocketEnvironment.ChannelType.QUOTE);
            TRADE_HOMOLOG = new TcpEnvironment("hub-hml-api.xpi.com.br", 80, SocketEnvironment.ChannelType.TRADE);
            DEV = new TcpEnvironment("10.40.0.93", 80, SocketEnvironment.ChannelType.ALL);
            QUOTE_DEV = new TcpEnvironment("10.40.0.93", 80, SocketEnvironment.ChannelType.QUOTE);
            TRADE_DEV = new TcpEnvironment("10.40.0.93", 80, SocketEnvironment.ChannelType.TRADE);
            STAGE = tcpEnvironment;
            PROD_HUB_1 = new TcpEnvironment("hub01-api.xpi.com.br", 80, SocketEnvironment.ChannelType.ALL);
            PROD_HUB_2 = new TcpEnvironment("hub02-api.xpi.com.br", 80, SocketEnvironment.ChannelType.ALL);
            PROD_HUB_3 = new TcpEnvironment("hub03-api.xpi.com.br", 80, SocketEnvironment.ChannelType.ALL);
            PROD_LEGACY = new TcpEnvironment("hub-api.xpi.com.br", 80, SocketEnvironment.ChannelType.ALL);
        }

        public final TcpEnvironment getTRADE_PROD() {
            return TRADE_PROD;
        }

        public final TcpEnvironment getTRADE_HOMOLOG() {
            return TRADE_HOMOLOG;
        }

        public final TcpEnvironment getTRADE_DEV() {
            return TRADE_DEV;
        }

        public final TcpEnvironment getSTAGE() {
            return STAGE;
        }

        public final TcpEnvironment getQUOTE_PROD() {
            return QUOTE_PROD;
        }

        public final TcpEnvironment getQUOTE_HOMOLOG() {
            return QUOTE_HOMOLOG;
        }

        public final TcpEnvironment getQUOTE_DEV() {
            return QUOTE_DEV;
        }

        public final TcpEnvironment getPROD_LEGACY() {
            return PROD_LEGACY;
        }

        public final TcpEnvironment getPROD_HUB_3() {
            return PROD_HUB_3;
        }

        public final TcpEnvironment getPROD_HUB_2() {
            return PROD_HUB_2;
        }

        public final TcpEnvironment getPROD_HUB_1() {
            return PROD_HUB_1;
        }

        public final TcpEnvironment getPROD() {
            return PROD;
        }

        public final TcpEnvironment getPRE_PROD() {
            return PRE_PROD;
        }

        public final TcpEnvironment getHOMOLOG() {
            return HOMOLOG;
        }

        public final TcpEnvironment getDEV() {
            return DEV;
        }
    }
}
