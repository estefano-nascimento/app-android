package io.grpc;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes5.dex */
public final class InternalChannelz {
    private static final Logger ToggleMessageCompanion = Logger.getLogger(InternalChannelz.class.getName());
    private static final InternalChannelz IsEnabledMessageCompanion = new InternalChannelz();
    private final ConcurrentNavigableMap<Long, InternalInstrumented<ServerStats>> WakelockPlusApiCompanion = new ConcurrentSkipListMap();
    public final ConcurrentNavigableMap<Long, InternalInstrumented<ChannelStats>> IsEnabledMessage = new ConcurrentSkipListMap();
    public final ConcurrentMap<Long, InternalInstrumented<ChannelStats>> ColorUtilsCompanion = new ConcurrentHashMap();
    public final ConcurrentMap<Long, InternalInstrumented<SocketStats>> FlutterError = new ConcurrentHashMap();
    public final ConcurrentMap<Long, ServerSocketMap> ColorUtils = new ConcurrentHashMap();

    public static final class OtherSecurity {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class RootChannelList {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class ServerList {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class ServerSocketsList {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class ServerStats {

        public static final class Builder {
            public List<InternalInstrumented<SocketStats>> ColorUtilsCompanion = new ArrayList();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class SocketOptions {

        public static final class Builder {
            private final Map<String, String> FlutterError = new HashMap();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class SocketStats {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class TcpInfo {

        public static final class Builder {
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class TransportStats {
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class ServerSocketMap extends ConcurrentSkipListMap<Long, InternalInstrumented<SocketStats>> {
        private ServerSocketMap() {
        }
    }

    public static <T extends InternalInstrumented<?>> void ColorUtilsCompanion(Map<Long, T> map, T t) {
        map.put(Long.valueOf(t.ColorUtils().ColorUtils), t);
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class ChannelStats {
        public final long ColorUtils;

        @Nullable
        public final ChannelTrace ColorUtilsCompanion;
        public final long FlutterError;
        public final long IsEnabledMessage;
        public final long IsEnabledMessageCompanion;
        public final ConnectivityState ToggleMessage;
        public final List<InternalWithLogId> ToggleMessageCompanion;
        public final List<InternalWithLogId> WakelockPlusApi;
        public final String WakelockPlusApiCompanion;

        /* synthetic */ ChannelStats(String str, ConnectivityState connectivityState, ChannelTrace channelTrace, long j, long j2, long j3, long j4, List list, List list2, byte b) {
            this(str, connectivityState, channelTrace, j, j2, j3, j4, list, list2);
        }

        private ChannelStats(String str, ConnectivityState connectivityState, @Nullable ChannelTrace channelTrace, long j, long j2, long j3, long j4, List<InternalWithLogId> list, List<InternalWithLogId> list2) {
            Preconditions.checkState(list.isEmpty() || list2.isEmpty(), "channels can have subchannels only, subchannels can have either sockets OR subchannels, neither can have both");
            this.WakelockPlusApiCompanion = str;
            this.ToggleMessage = connectivityState;
            this.ColorUtilsCompanion = channelTrace;
            this.IsEnabledMessageCompanion = j;
            this.FlutterError = j2;
            this.IsEnabledMessage = j3;
            this.ColorUtils = j4;
            this.WakelockPlusApi = (List) Preconditions.checkNotNull(list);
            this.ToggleMessageCompanion = (List) Preconditions.checkNotNull(list2);
        }

        public static final class Builder {
            public long ColorUtils;
            public long ColorUtilsCompanion;
            public long FlutterError;
            public long IsEnabledMessage;
            public ChannelTrace IsEnabledMessageCompanion;
            public String ToggleMessage;
            public ConnectivityState WakelockPlusApi;
            public List<InternalWithLogId> ToggleMessageCompanion = Collections.emptyList();
            public List<InternalWithLogId> WakelockPlusApiCompanion = Collections.emptyList();

            public final ChannelStats FlutterError() {
                return new ChannelStats(this.ToggleMessage, this.WakelockPlusApi, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.FlutterError, this.IsEnabledMessage, this.ColorUtils, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, (byte) 0);
            }
        }
    }

    public static final class ChannelTrace {
        public final long ColorUtils;
        public final long FlutterError;
        public final List<Event> IsEnabledMessageCompanion;

        /* JADX INFO: loaded from: classes10.dex */
        public static final class Builder {
            public Long ColorUtils;
            public List<Event> ColorUtilsCompanion = Collections.emptyList();
            public Long IsEnabledMessageCompanion;
        }

        public /* synthetic */ ChannelTrace(long j, long j2, List list, byte b) {
            this(j, j2, list);
        }

        private ChannelTrace(long j, long j2, List<Event> list) {
            this.FlutterError = j;
            this.ColorUtils = j2;
            this.IsEnabledMessageCompanion = list;
        }

        public static final class Event {

            @Nullable
            public final InternalWithLogId ColorUtils;
            public final Severity ColorUtilsCompanion;
            public final long FlutterError;

            @Nullable
            public final InternalWithLogId IsEnabledMessage;
            public final String IsEnabledMessageCompanion;

            public enum Severity {
                CT_UNKNOWN,
                CT_INFO,
                CT_WARNING,
                CT_ERROR
            }

            /* synthetic */ Event(String str, Severity severity, long j, InternalWithLogId internalWithLogId, InternalWithLogId internalWithLogId2, byte b) {
                this(str, severity, j, internalWithLogId, internalWithLogId2);
            }

            private Event(String str, Severity severity, long j, @Nullable InternalWithLogId internalWithLogId, @Nullable InternalWithLogId internalWithLogId2) {
                this.IsEnabledMessageCompanion = str;
                this.ColorUtilsCompanion = (Severity) Preconditions.checkNotNull(severity, "severity");
                this.FlutterError = j;
                this.ColorUtils = internalWithLogId;
                this.IsEnabledMessage = internalWithLogId2;
            }

            public final int hashCode() {
                return Objects.hashCode(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, Long.valueOf(this.FlutterError), this.ColorUtils, this.IsEnabledMessage);
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof Event)) {
                    return false;
                }
                Event event = (Event) obj;
                return Objects.equal(this.IsEnabledMessageCompanion, event.IsEnabledMessageCompanion) && Objects.equal(this.ColorUtilsCompanion, event.ColorUtilsCompanion) && this.FlutterError == event.FlutterError && Objects.equal(this.ColorUtils, event.ColorUtils) && Objects.equal(this.IsEnabledMessage, event.IsEnabledMessage);
            }

            public final String toString() {
                return MoreObjects.toStringHelper(this).add("description", this.IsEnabledMessageCompanion).add("severity", this.ColorUtilsCompanion).add("timestampNanos", this.FlutterError).add("channelRef", this.ColorUtils).add("subchannelRef", this.IsEnabledMessage).toString();
            }

            public static final class Builder {
                public Long ColorUtils;
                private InternalWithLogId ColorUtilsCompanion;
                public String FlutterError;
                public Severity IsEnabledMessage;
                public InternalWithLogId IsEnabledMessageCompanion;

                public final Event ColorUtils() {
                    Preconditions.checkNotNull(this.FlutterError, "description");
                    Preconditions.checkNotNull(this.IsEnabledMessage, "severity");
                    Preconditions.checkNotNull(this.ColorUtils, "timestampNanos");
                    Preconditions.checkState(this.ColorUtilsCompanion == null || this.IsEnabledMessageCompanion == null, "at least one of channelRef and subchannelRef must be null");
                    return new Event(this.FlutterError, this.IsEnabledMessage, this.ColorUtils.longValue(), this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, (byte) 0);
                }
            }
        }
    }

    public static final class Security {

        @Nullable
        public final OtherSecurity ColorUtils = null;

        @Nullable
        public final Tls IsEnabledMessageCompanion;

        public Security(Tls tls) {
            this.IsEnabledMessageCompanion = (Tls) Preconditions.checkNotNull(tls);
        }
    }

    public static final class Tls {

        @Nullable
        public final Certificate ColorUtils;
        public final String FlutterError;

        @Nullable
        public final Certificate IsEnabledMessageCompanion;

        public Tls(SSLSession sSLSession) {
            String cipherSuite = sSLSession.getCipherSuite();
            Certificate[] localCertificates = sSLSession.getLocalCertificates();
            Certificate certificate = null;
            Certificate certificate2 = localCertificates != null ? localCertificates[0] : null;
            try {
                Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                if (peerCertificates != null) {
                    certificate = peerCertificates[0];
                }
            } catch (SSLPeerUnverifiedException e) {
                InternalChannelz.ToggleMessageCompanion.log(Level.FINE, String.format("Peer cert not available for peerHost=%s", sSLSession.getPeerHost()), (Throwable) e);
            }
            this.FlutterError = cipherSuite;
            this.IsEnabledMessageCompanion = certificate2;
            this.ColorUtils = certificate;
        }
    }

    public static long FlutterError(InternalWithLogId internalWithLogId) {
        return internalWithLogId.ColorUtils().ColorUtils;
    }

    public static <T extends InternalInstrumented<?>> void IsEnabledMessage(Map<Long, T> map, T t) {
        map.remove(Long.valueOf(t.ColorUtils().ColorUtils));
    }

    public final void FlutterError(InternalInstrumented<ServerStats> internalInstrumented) {
        this.WakelockPlusApiCompanion.remove(Long.valueOf(internalInstrumented.ColorUtils().ColorUtils));
        this.ColorUtils.remove(Long.valueOf(internalInstrumented.ColorUtils().ColorUtils));
    }

    public static InternalChannelz ColorUtils() {
        return IsEnabledMessageCompanion;
    }
}
