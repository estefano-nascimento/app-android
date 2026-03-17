package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import android.os.Handler;
import android.util.Base64;
import android.util.SparseArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.rtsp.RtspClient;
import androidx.media3.exoplayer.rtsp.RtspClient.KeepAliveMonitor;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.media3.exoplayer.rtsp.RtspMediaPeriod;
import androidx.media3.exoplayer.rtsp.RtspMediaSource;
import androidx.media3.exoplayer.rtsp.RtspMessageChannel;
import androidx.media3.exoplayer.rtsp.RtspMessageUtil;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import com.google.common.base.Joiner;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.net.HttpHeaders;
import java.io.Closeable;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes6.dex */
final class RtspClient implements Closeable {
    private boolean ArtificialStackFrames;
    boolean ColorUtils;
    private RtspMessageUtil.RtspAuthUserInfo CoroutineDebuggingKt;
    private final SessionInfoListener ICustomTabsCallbackDefault;
    final PlaybackEventListener IsEnabledMessageCompanion;
    String Messages_gKt;
    Uri ToggleMessage;
    RtspAuthenticationInfo ToggleMessageCompanion;
    private final boolean WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private KeepAliveMonitor WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final SocketFactory _BOUNDARY;
    private final String _CREATION;
    final ArrayDeque<RtspMediaPeriod.RtpLoadInfo> IsEnabledMessage = new ArrayDeque<>();
    private final SparseArray<RtspRequest> WakelockPlusApiCodec = new SparseArray<>();
    final MessageSender FlutterError = new MessageSender(this, 0);
    RtspMessageChannel ColorUtilsCompanion = new RtspMessageChannel(new MessageListener());
    private long ICustomTabsCallback = 60000;
    private long WakelockPlusApiCompanioncodec2 = C.TIME_UNSET;
    int WakelockPlusApi = -1;

    public interface PlaybackEventListener {
        void ColorUtilsCompanion(long j, ImmutableList<RtspTrackTiming> immutableList);

        void FlutterError(RtspMediaSource.RtspPlaybackException rtspPlaybackException);

        void IsEnabledMessageCompanion();
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface RtspState {
    }

    public interface SessionInfoListener {
        void ColorUtils(RtspSessionTiming rtspSessionTiming, ImmutableList<RtspMediaTrack> immutableList);

        void ColorUtils(String str, Throwable th);
    }

    static /* synthetic */ boolean ColorUtilsCompanion(RtspClient rtspClient, boolean z) {
        rtspClient.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        return false;
    }

    static /* synthetic */ void IsEnabledMessage(RtspClient rtspClient, List list) {
        if (rtspClient.WakelockPlusApiCompanion) {
            Log.IsEnabledMessage("RtspClient", Joiner.on(Global.NEWLINE).join(list));
        }
    }

    static /* synthetic */ boolean WakelockPlusApi(RtspClient rtspClient) {
        rtspClient.ArtificialStackFrames = true;
        return true;
    }

    static /* synthetic */ boolean WakelockPlusApiCompanion(RtspClient rtspClient) {
        rtspClient.ColorUtils = true;
        return true;
    }

    static /* synthetic */ long WakelockPlusApiCompanionExternalSyntheticLambda0(RtspClient rtspClient) {
        rtspClient.WakelockPlusApiCompanioncodec2 = C.TIME_UNSET;
        return C.TIME_UNSET;
    }

    public RtspClient(SessionInfoListener sessionInfoListener, PlaybackEventListener playbackEventListener, String str, Uri uri, SocketFactory socketFactory, boolean z) {
        this.ICustomTabsCallbackDefault = sessionInfoListener;
        this.IsEnabledMessageCompanion = playbackEventListener;
        this._CREATION = str;
        this._BOUNDARY = socketFactory;
        this.WakelockPlusApiCompanion = z;
        this.ToggleMessage = RtspMessageUtil.IsEnabledMessage(uri);
        this.CoroutineDebuggingKt = RtspMessageUtil.IsEnabledMessageCompanion(uri);
    }

    public final void IsEnabledMessage(long j) {
        MessageSender messageSender = this.FlutterError;
        Uri uri = this.ToggleMessage;
        String str = (String) Assertions.FlutterError(this.Messages_gKt);
        boolean z = true;
        if (RtspClient.this.WakelockPlusApi != 1 && RtspClient.this.WakelockPlusApi != 2) {
            z = false;
        }
        Assertions.FlutterError(z);
        messageSender.IsEnabledMessageCompanion(messageSender.ColorUtils(6, str, ImmutableMap.of(HttpHeaders.RANGE, RtspSessionTiming.IsEnabledMessageCompanion(j)), uri));
    }

    public final void ColorUtils(long j) {
        if (this.WakelockPlusApi == 2 && !this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            MessageSender messageSender = this.FlutterError;
            Uri uri = this.ToggleMessage;
            String str = (String) Assertions.FlutterError(this.Messages_gKt);
            Assertions.FlutterError(RtspClient.this.WakelockPlusApi == 2);
            messageSender.IsEnabledMessageCompanion(messageSender.ColorUtils(5, str, ImmutableMap.of(), uri));
            RtspClient.this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        }
        this.WakelockPlusApiCompanioncodec2 = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        KeepAliveMonitor keepAliveMonitor = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (keepAliveMonitor != null) {
            keepAliveMonitor.close();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
            MessageSender messageSender = this.FlutterError;
            Uri uri = this.ToggleMessage;
            String str = (String) Assertions.FlutterError(this.Messages_gKt);
            if (RtspClient.this.WakelockPlusApi != -1 && RtspClient.this.WakelockPlusApi != 0) {
                RtspClient.this.WakelockPlusApi = 0;
                messageSender.IsEnabledMessageCompanion(messageSender.ColorUtils(12, str, ImmutableMap.of(), uri));
            }
        }
        this.ColorUtilsCompanion.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void ColorUtilsCompanion() {
        RtspMediaPeriod.RtpLoadInfo rtpLoadInfoPollFirst = this.IsEnabledMessage.pollFirst();
        if (rtpLoadInfoPollFirst == null) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            return;
        }
        MessageSender messageSender = this.FlutterError;
        Uri uri = rtpLoadInfoPollFirst.FlutterError.WakelockPlusApi.FlutterError;
        Assertions.IsEnabledMessageCompanion(rtpLoadInfoPollFirst.ColorUtils);
        String str = rtpLoadInfoPollFirst.ColorUtils;
        String str2 = this.Messages_gKt;
        RtspClient.this.WakelockPlusApi = 0;
        messageSender.IsEnabledMessageCompanion(messageSender.ColorUtils(10, str2, ImmutableMap.of("Transport", str), uri));
    }

    final Socket ColorUtils(Uri uri) throws IOException {
        Assertions.ColorUtilsCompanion(uri.getHost() != null);
        return this._BOUNDARY.createSocket((String) Assertions.FlutterError(uri.getHost()), uri.getPort() > 0 ? uri.getPort() : 554);
    }

    final class MessageSender {
        RtspRequest IsEnabledMessage;
        int IsEnabledMessageCompanion;

        private MessageSender() {
        }

        /* synthetic */ MessageSender(RtspClient rtspClient, byte b) {
            this();
        }

        final RtspRequest ColorUtils(int i, String str, Map<String, String> map, Uri uri) {
            String strIsEnabledMessage;
            String str2 = RtspClient.this._CREATION;
            int i2 = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = i2 + 1;
            RtspHeaders.Builder builder = new RtspHeaders.Builder(str2, str, i2);
            if (RtspClient.this.ToggleMessageCompanion != null) {
                Assertions.IsEnabledMessageCompanion(RtspClient.this.CoroutineDebuggingKt);
                try {
                    RtspAuthenticationInfo rtspAuthenticationInfo = RtspClient.this.ToggleMessageCompanion;
                    RtspMessageUtil.RtspAuthUserInfo rtspAuthUserInfo = RtspClient.this.CoroutineDebuggingKt;
                    int i3 = rtspAuthenticationInfo.IsEnabledMessageCompanion;
                    if (i3 == 1) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(rtspAuthUserInfo.FlutterError);
                        sb.append(Global.COLON);
                        sb.append(rtspAuthUserInfo.IsEnabledMessageCompanion);
                        strIsEnabledMessage = Util.IsEnabledMessage("Basic %s", Base64.encodeToString(RtspMessageUtil.IsEnabledMessage(sb.toString()), 0));
                    } else if (i3 == 2) {
                        strIsEnabledMessage = rtspAuthenticationInfo.IsEnabledMessageCompanion(rtspAuthUserInfo, uri, i);
                    } else {
                        throw ParserException.ColorUtils(new UnsupportedOperationException());
                    }
                    builder.IsEnabledMessage.put(RtspHeaders.ColorUtils(HttpHeaders.AUTHORIZATION), strIsEnabledMessage.trim());
                } catch (ParserException e) {
                    RtspClient.IsEnabledMessage(RtspClient.this, new RtspMediaSource.RtspPlaybackException(e));
                }
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builder.IsEnabledMessage.put(RtspHeaders.ColorUtils(entry.getKey().trim()), entry.getValue().trim());
            }
            return new RtspRequest(uri, i, new RtspHeaders(builder, (byte) 0), "");
        }

        final void IsEnabledMessageCompanion(RtspRequest rtspRequest) {
            ImmutableList<String> immutableList = rtspRequest.ColorUtilsCompanion.ColorUtils.get(RtspHeaders.ColorUtils("CSeq"));
            int i = Integer.parseInt((String) Assertions.FlutterError(immutableList.isEmpty() ? null : (String) Iterables.getLast(immutableList)));
            Assertions.FlutterError(RtspClient.this.WakelockPlusApiCodec.get(i) == null);
            RtspClient.this.WakelockPlusApiCodec.append(i, rtspRequest);
            ImmutableList<String> immutableListIsEnabledMessageCompanion = RtspMessageUtil.IsEnabledMessageCompanion(rtspRequest);
            RtspClient.IsEnabledMessage(RtspClient.this, immutableListIsEnabledMessageCompanion);
            RtspMessageChannel rtspMessageChannel = RtspClient.this.ColorUtilsCompanion;
            Assertions.IsEnabledMessageCompanion(rtspMessageChannel.IsEnabledMessageCompanion);
            RtspMessageChannel.Sender sender = rtspMessageChannel.IsEnabledMessageCompanion;
            sender.IsEnabledMessage.post(new RtspMessageChannel$Sender$$ExternalSyntheticLambda0(sender, RtspMessageUtil.FlutterError(immutableListIsEnabledMessageCompanion), immutableListIsEnabledMessageCompanion));
            this.IsEnabledMessage = rtspRequest;
        }
    }

    final class MessageListener implements RtspMessageChannel.MessageListener {
        private final Handler IsEnabledMessage = Util.IsEnabledMessageCompanion();

        public MessageListener() {
        }

        @Override // androidx.media3.exoplayer.rtsp.RtspMessageChannel.MessageListener
        public final void IsEnabledMessageCompanion(final List<String> list) {
            this.IsEnabledMessage.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.RtspClient$MessageListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ImmutableList<RtspTrackTiming> immutableListOf;
                    RtspClient.MessageListener messageListener = this.ColorUtilsCompanion;
                    List list2 = list;
                    RtspClient.IsEnabledMessage(RtspClient.this, list2);
                    if (!RtspMessageUtil.IsEnabledMessageCompanion((List<String>) list2)) {
                        RtspClient.MessageSender messageSender = RtspClient.this.FlutterError;
                        ImmutableList<String> immutableList = RtspMessageUtil.IsEnabledMessage((List<String>) list2).ColorUtilsCompanion.ColorUtils.get(RtspHeaders.ColorUtils("CSeq"));
                        int i = Integer.parseInt((String) Assertions.FlutterError(immutableList.isEmpty() ? null : (String) Iterables.getLast(immutableList)));
                        ImmutableList<String> immutableListFlutterError = RtspMessageUtil.FlutterError(new RtspResponse(new RtspHeaders(new RtspHeaders.Builder(RtspClient.this._CREATION, RtspClient.this.Messages_gKt, i), (byte) 0)));
                        RtspClient.IsEnabledMessage(RtspClient.this, immutableListFlutterError);
                        RtspMessageChannel rtspMessageChannel = RtspClient.this.ColorUtilsCompanion;
                        Assertions.IsEnabledMessageCompanion(rtspMessageChannel.IsEnabledMessageCompanion);
                        RtspMessageChannel.Sender sender = rtspMessageChannel.IsEnabledMessageCompanion;
                        sender.IsEnabledMessage.post(new RtspMessageChannel$Sender$$ExternalSyntheticLambda0(sender, RtspMessageUtil.FlutterError(immutableListFlutterError), immutableListFlutterError));
                        messageSender.IsEnabledMessageCompanion = Math.max(messageSender.IsEnabledMessageCompanion, i + 1);
                        return;
                    }
                    RtspResponse rtspResponseColorUtils = RtspMessageUtil.ColorUtils((List<String>) list2);
                    ImmutableList<String> immutableList2 = rtspResponseColorUtils.ColorUtilsCompanion.ColorUtils.get(RtspHeaders.ColorUtils("CSeq"));
                    int i2 = Integer.parseInt((String) Assertions.FlutterError(immutableList2.isEmpty() ? null : (String) Iterables.getLast(immutableList2)));
                    RtspRequest rtspRequest = (RtspRequest) RtspClient.this.WakelockPlusApiCodec.get(i2);
                    if (rtspRequest != null) {
                        RtspClient.this.WakelockPlusApiCodec.remove(i2);
                        int i3 = rtspRequest.FlutterError;
                        try {
                            try {
                                int i4 = rtspResponseColorUtils.IsEnabledMessage;
                                if (i4 != 200) {
                                    if (i4 == 401) {
                                        if (RtspClient.this.CoroutineDebuggingKt == null || RtspClient.this.ColorUtils) {
                                            RtspClient rtspClient = RtspClient.this;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(RtspMessageUtil.IsEnabledMessage(i3));
                                            sb.append(" ");
                                            sb.append(rtspResponseColorUtils.IsEnabledMessage);
                                            RtspClient.IsEnabledMessage(rtspClient, new RtspMediaSource.RtspPlaybackException(sb.toString()));
                                            return;
                                        }
                                        ImmutableList<String> immutableList3 = rtspResponseColorUtils.ColorUtilsCompanion.ColorUtils.get(RtspHeaders.ColorUtils(HttpHeaders.WWW_AUTHENTICATE));
                                        if (immutableList3.isEmpty()) {
                                            throw ParserException.FlutterError("Missing WWW-Authenticate header in a 401 response.", null);
                                        }
                                        for (int i5 = 0; i5 < immutableList3.size(); i5++) {
                                            RtspClient.this.ToggleMessageCompanion = RtspMessageUtil.ToggleMessageCompanion(immutableList3.get(i5));
                                            if (RtspClient.this.ToggleMessageCompanion.IsEnabledMessageCompanion == 2) {
                                                break;
                                            }
                                        }
                                        RtspClient.MessageSender messageSender2 = RtspClient.this.FlutterError;
                                        Assertions.IsEnabledMessageCompanion(messageSender2.IsEnabledMessage);
                                        ImmutableListMultimap<String, String> immutableListMultimap = messageSender2.IsEnabledMessage.ColorUtilsCompanion.ColorUtils;
                                        HashMap map = new HashMap();
                                        for (String str : immutableListMultimap.keySet()) {
                                            if (!str.equals("CSeq") && !str.equals(HttpHeaders.USER_AGENT) && !str.equals("Session") && !str.equals(HttpHeaders.AUTHORIZATION)) {
                                                map.put(str, (String) Iterables.getLast(immutableListMultimap.get(str)));
                                            }
                                        }
                                        messageSender2.IsEnabledMessageCompanion(messageSender2.ColorUtils(messageSender2.IsEnabledMessage.FlutterError, RtspClient.this.Messages_gKt, map, messageSender2.IsEnabledMessage.IsEnabledMessage));
                                        RtspClient.WakelockPlusApiCompanion(RtspClient.this);
                                        return;
                                    }
                                    if (i4 == 461) {
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(RtspMessageUtil.IsEnabledMessage(i3));
                                        sb2.append(" ");
                                        sb2.append(rtspResponseColorUtils.IsEnabledMessage);
                                        String string = sb2.toString();
                                        ImmutableList<String> immutableList4 = rtspRequest.ColorUtilsCompanion.ColorUtils.get(RtspHeaders.ColorUtils("Transport"));
                                        if (!immutableList4.isEmpty()) {
                                            str = (String) Iterables.getLast(immutableList4);
                                        }
                                        RtspClient.IsEnabledMessage(RtspClient.this, (i3 != 10 || ((String) Assertions.FlutterError(str)).contains("TCP")) ? new RtspMediaSource.RtspPlaybackException(string) : new RtspMediaSource.RtspUdpUnsupportedTransportException(string));
                                        return;
                                    }
                                    if (i4 != 301 && i4 != 302) {
                                        RtspClient rtspClient2 = RtspClient.this;
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(RtspMessageUtil.IsEnabledMessage(i3));
                                        sb3.append(" ");
                                        sb3.append(rtspResponseColorUtils.IsEnabledMessage);
                                        RtspClient.IsEnabledMessage(rtspClient2, new RtspMediaSource.RtspPlaybackException(sb3.toString()));
                                        return;
                                    }
                                    if (RtspClient.this.WakelockPlusApi != -1) {
                                        RtspClient.this.WakelockPlusApi = 0;
                                    }
                                    ImmutableList<String> immutableList5 = rtspResponseColorUtils.ColorUtilsCompanion.ColorUtils.get(RtspHeaders.ColorUtils(HttpHeaders.LOCATION));
                                    String str2 = immutableList5.isEmpty() ? null : (String) Iterables.getLast(immutableList5);
                                    if (str2 == null) {
                                        RtspClient.this.ICustomTabsCallbackDefault.ColorUtils("Redirection without new location.", (Throwable) null);
                                        return;
                                    }
                                    Uri uri = Uri.parse(str2);
                                    RtspClient.this.ToggleMessage = RtspMessageUtil.IsEnabledMessage(uri);
                                    RtspClient.this.CoroutineDebuggingKt = RtspMessageUtil.IsEnabledMessageCompanion(uri);
                                    RtspClient.MessageSender messageSender3 = RtspClient.this.FlutterError;
                                    messageSender3.IsEnabledMessageCompanion(messageSender3.ColorUtils(2, RtspClient.this.Messages_gKt, ImmutableMap.of(), RtspClient.this.ToggleMessage));
                                    return;
                                }
                                switch (i3) {
                                    case 1:
                                    case 3:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 11:
                                    case 12:
                                        return;
                                    case 2:
                                        RtspDescribeResponse rtspDescribeResponse = new RtspDescribeResponse(rtspResponseColorUtils.ColorUtilsCompanion, rtspResponseColorUtils.IsEnabledMessage, SessionDescriptionParser.ColorUtilsCompanion(rtspResponseColorUtils.FlutterError));
                                        RtspSessionTiming rtspSessionTimingColorUtilsCompanion = RtspSessionTiming.IsEnabledMessageCompanion;
                                        String str3 = rtspDescribeResponse.ColorUtilsCompanion.IsEnabledMessage.get("range");
                                        if (str3 != null) {
                                            try {
                                                rtspSessionTimingColorUtilsCompanion = RtspSessionTiming.ColorUtilsCompanion(str3);
                                            } catch (ParserException e) {
                                                RtspClient.this.ICustomTabsCallbackDefault.ColorUtils("SDP format error.", e);
                                                return;
                                            }
                                        }
                                        ImmutableList<RtspMediaTrack> immutableListFlutterError2 = RtspClient.FlutterError(rtspDescribeResponse, RtspClient.this.ToggleMessage);
                                        if (immutableListFlutterError2.isEmpty()) {
                                            RtspClient.this.ICustomTabsCallbackDefault.ColorUtils("No playable track.", (Throwable) null);
                                            return;
                                        } else {
                                            RtspClient.this.ICustomTabsCallbackDefault.ColorUtils(rtspSessionTimingColorUtilsCompanion, immutableListFlutterError2);
                                            RtspClient.WakelockPlusApi(RtspClient.this);
                                            return;
                                        }
                                    case 4:
                                        int i6 = rtspResponseColorUtils.IsEnabledMessage;
                                        ImmutableList<String> immutableList6 = rtspResponseColorUtils.ColorUtilsCompanion.ColorUtils.get(RtspHeaders.ColorUtils("Public"));
                                        RtspOptionsResponse rtspOptionsResponse = new RtspOptionsResponse(i6, RtspMessageUtil.IsEnabledMessageCompanion(immutableList6.isEmpty() ? null : (String) Iterables.getLast(immutableList6)));
                                        if (RtspClient.this.WakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
                                            if (!RtspClient.ColorUtils(rtspOptionsResponse.IsEnabledMessage)) {
                                                RtspClient.this.ICustomTabsCallbackDefault.ColorUtils("DESCRIBE not supported.", (Throwable) null);
                                                return;
                                            } else {
                                                RtspClient.MessageSender messageSender4 = RtspClient.this.FlutterError;
                                                messageSender4.IsEnabledMessageCompanion(messageSender4.ColorUtils(2, RtspClient.this.Messages_gKt, ImmutableMap.of(), RtspClient.this.ToggleMessage));
                                                return;
                                            }
                                        }
                                        return;
                                    case 5:
                                        Assertions.FlutterError(RtspClient.this.WakelockPlusApi == 2);
                                        RtspClient.this.WakelockPlusApi = 1;
                                        RtspClient.ColorUtilsCompanion(RtspClient.this, false);
                                        if (RtspClient.this.WakelockPlusApiCompanioncodec2 != C.TIME_UNSET) {
                                            RtspClient rtspClient3 = RtspClient.this;
                                            rtspClient3.IsEnabledMessage(Util.ColorUtils(rtspClient3.WakelockPlusApiCompanioncodec2));
                                            return;
                                        }
                                        return;
                                    case 6:
                                        ImmutableList<String> immutableList7 = rtspResponseColorUtils.ColorUtilsCompanion.ColorUtils.get(RtspHeaders.ColorUtils(HttpHeaders.RANGE));
                                        String str4 = immutableList7.isEmpty() ? null : (String) Iterables.getLast(immutableList7);
                                        RtspSessionTiming rtspSessionTimingColorUtilsCompanion2 = str4 == null ? RtspSessionTiming.IsEnabledMessageCompanion : RtspSessionTiming.ColorUtilsCompanion(str4);
                                        try {
                                            ImmutableList<String> immutableList8 = rtspResponseColorUtils.ColorUtilsCompanion.ColorUtils.get(RtspHeaders.ColorUtils("RTP-Info"));
                                            if (!immutableList8.isEmpty()) {
                                                str = (String) Iterables.getLast(immutableList8);
                                            }
                                            immutableListOf = str == null ? ImmutableList.of() : RtspTrackTiming.FlutterError(str, RtspClient.this.ToggleMessage);
                                        } catch (ParserException unused) {
                                            immutableListOf = ImmutableList.of();
                                        }
                                        RtspPlayResponse rtspPlayResponse = new RtspPlayResponse(rtspResponseColorUtils.IsEnabledMessage, rtspSessionTimingColorUtilsCompanion2, immutableListOf);
                                        Assertions.FlutterError(RtspClient.this.WakelockPlusApi == 1 || RtspClient.this.WakelockPlusApi == 2);
                                        RtspClient.this.WakelockPlusApi = 2;
                                        if (RtspClient.this.WakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
                                            RtspClient rtspClient4 = RtspClient.this;
                                            rtspClient4.WakelockPlusApiCompanionExternalSyntheticLambda1 = rtspClient4.new KeepAliveMonitor(rtspClient4.ICustomTabsCallback / 2);
                                            RtspClient.KeepAliveMonitor keepAliveMonitor = RtspClient.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                                            if (!keepAliveMonitor.IsEnabledMessageCompanion) {
                                                keepAliveMonitor.IsEnabledMessageCompanion = true;
                                                keepAliveMonitor.IsEnabledMessage.postDelayed(keepAliveMonitor, keepAliveMonitor.ColorUtilsCompanion);
                                            }
                                        }
                                        RtspClient.WakelockPlusApiCompanionExternalSyntheticLambda0(RtspClient.this);
                                        RtspClient.this.IsEnabledMessageCompanion.ColorUtilsCompanion(Util.ColorUtilsCompanion(rtspPlayResponse.FlutterError.ColorUtilsCompanion), rtspPlayResponse.IsEnabledMessageCompanion);
                                        return;
                                    case 10:
                                        ImmutableList<String> immutableList9 = rtspResponseColorUtils.ColorUtilsCompanion.ColorUtils.get(RtspHeaders.ColorUtils("Session"));
                                        String str5 = immutableList9.isEmpty() ? null : (String) Iterables.getLast(immutableList9);
                                        ImmutableList<String> immutableList10 = rtspResponseColorUtils.ColorUtilsCompanion.ColorUtils.get(RtspHeaders.ColorUtils("Transport"));
                                        String str6 = immutableList10.isEmpty() ? null : (String) Iterables.getLast(immutableList10);
                                        if (str5 == null || str6 == null) {
                                            throw ParserException.FlutterError("Missing mandatory session or transport header", null);
                                        }
                                        RtspSetupResponse rtspSetupResponse = new RtspSetupResponse(rtspResponseColorUtils.IsEnabledMessage, RtspMessageUtil.ToggleMessage(str5), str6);
                                        Assertions.FlutterError(RtspClient.this.WakelockPlusApi != -1);
                                        RtspClient.this.WakelockPlusApi = 1;
                                        RtspClient.this.Messages_gKt = rtspSetupResponse.ColorUtilsCompanion.IsEnabledMessage;
                                        RtspClient.this.ICustomTabsCallback = rtspSetupResponse.ColorUtilsCompanion.ColorUtils;
                                        RtspClient.this.ColorUtilsCompanion();
                                        return;
                                    default:
                                        throw new IllegalStateException();
                                }
                            } catch (IllegalArgumentException e2) {
                                e = e2;
                                RtspClient.IsEnabledMessage(RtspClient.this, new RtspMediaSource.RtspPlaybackException(e));
                            }
                        } catch (ParserException e3) {
                            e = e3;
                            RtspClient.IsEnabledMessage(RtspClient.this, new RtspMediaSource.RtspPlaybackException(e));
                        }
                    }
                }
            });
        }

        @Override // androidx.media3.exoplayer.rtsp.RtspMessageChannel.MessageListener
        public final /* synthetic */ void IsEnabledMessageCompanion() {
            RtspMessageChannel.MessageListener.CC.IsEnabledMessage();
        }

        @Override // androidx.media3.exoplayer.rtsp.RtspMessageChannel.MessageListener
        public final /* synthetic */ void ColorUtils() {
            RtspMessageChannel.MessageListener.CC.FlutterError();
        }
    }

    final class KeepAliveMonitor implements Runnable, Closeable {
        final long ColorUtilsCompanion;
        final Handler IsEnabledMessage = Util.IsEnabledMessageCompanion();
        boolean IsEnabledMessageCompanion;

        public KeepAliveMonitor(long j) {
            this.ColorUtilsCompanion = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MessageSender messageSender = RtspClient.this.FlutterError;
            messageSender.IsEnabledMessageCompanion(messageSender.ColorUtils(4, RtspClient.this.Messages_gKt, ImmutableMap.of(), RtspClient.this.ToggleMessage));
            this.IsEnabledMessage.postDelayed(this, this.ColorUtilsCompanion);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.IsEnabledMessageCompanion = false;
            this.IsEnabledMessage.removeCallbacks(this);
        }
    }

    static /* synthetic */ boolean ColorUtils(List list) {
        return list.isEmpty() || list.contains(2);
    }

    static /* synthetic */ ImmutableList FlutterError(RtspDescribeResponse rtspDescribeResponse, Uri uri) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int i = 0; i < rtspDescribeResponse.ColorUtilsCompanion.Messages_gKt.size(); i++) {
            MediaDescription mediaDescription = rtspDescribeResponse.ColorUtilsCompanion.Messages_gKt.get(i);
            if (RtpPayloadFormat.FlutterError(mediaDescription)) {
                builder.add(new RtspMediaTrack(rtspDescribeResponse.IsEnabledMessageCompanion, mediaDescription, uri));
            }
        }
        return builder.build();
    }

    static /* synthetic */ void IsEnabledMessage(RtspClient rtspClient, Throwable th) {
        RtspMediaSource.RtspPlaybackException rtspPlaybackException = (RtspMediaSource.RtspPlaybackException) th;
        if (rtspClient.ArtificialStackFrames) {
            rtspClient.IsEnabledMessageCompanion.FlutterError(rtspPlaybackException);
        } else {
            rtspClient.ICustomTabsCallbackDefault.ColorUtils(Strings.nullToEmpty(th.getMessage()), th);
        }
    }
}
