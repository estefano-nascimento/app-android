package androidx.media3.exoplayer.hls.playlist;

import android.util.Base64;
import androidx.media3.common.C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.upstream.ParsingLoadable;
import androidx.media3.extractor.mp4.PsshAtomUtil;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.Queue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes6.dex */
public final class HlsPlaylistParser implements ParsingLoadable.Parser<HlsPlaylist> {
    private static final Pattern ColorUtils;
    private static final Pattern ColorUtilsCompanion;
    private static final Pattern CoroutineDebuggingKt;
    private static final Pattern ICustomTabsCallbackStub;
    private static final Pattern ICustomTabsCallbackStubProxy;
    private static final Pattern ICustomTabsCallback_Parcel;
    private static final Pattern ICustomTabsService;
    private static final Pattern ICustomTabsServiceDefault;
    private static final Pattern ICustomTabsServiceStub;
    private static final Pattern ICustomTabsServiceStubProxy;
    private static final Pattern ICustomTabsService_Parcel;
    private static final Pattern IEngagementSignalsCallback;
    private static final Pattern IEngagementSignalsCallbackDefault;
    private static final Pattern IEngagementSignalsCallbackStub;
    private static final Pattern IEngagementSignalsCallbackStubProxy;
    private static final Pattern IEngagementSignalsCallback_Parcel;
    private static final Pattern INotificationSideChannel;
    private static final Pattern INotificationSideChannelDefault;
    private static final Pattern IPostMessageService;
    private static final Pattern IPostMessageServiceDefault;
    private static final Pattern IPostMessageServiceStubProxy;
    private static final Pattern IPostMessageService_Parcel;
    private static final Pattern ITrustedWebActivityCallback;
    private static final Pattern ITrustedWebActivityService;
    private static final Pattern ITrustedWebActivityServiceDefault;
    private static final Pattern ITrustedWebActivityServiceStub;
    private static final Pattern ITrustedWebActivityServiceStubProxy;
    private static final Pattern ITrustedWebActivityService_Parcel;
    private static final Pattern Messages_gKt;
    private static final Pattern ToggleMessage;
    private static final Pattern ToggleMessageCompanion;
    private static final Pattern WakelockPlusApiCodec;
    private static final Pattern WakelockPlusApiCompanion;
    private static final Pattern WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final Pattern _BOUNDARY;
    private static final Pattern _CREATION;
    private final HlsMediaPlaylist INotificationSideChannel_Parcel;
    private final HlsMultivariantPlaylist read;
    private static final Pattern IsEnabledMessageCompanion = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    private static final Pattern INotificationSideChannelStub = Pattern.compile("VIDEO=\"(.+?)\"");
    private static final Pattern IsEnabledMessage = Pattern.compile("AUDIO=\"(.+?)\"");
    private static final Pattern ITrustedWebActivityCallbackStub = Pattern.compile("SUBTITLES=\"(.+?)\"");
    private static final Pattern WakelockPlusApiCompanioncodec2 = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");
    private static final Pattern WakelockPlusApi = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    private static final Pattern ArtificialStackFrames = Pattern.compile("CHANNELS=\"(.+?)\"");
    private static final Pattern ICustomTabsCallback = Pattern.compile("CODECS=\"(.+?)\"");
    private static final Pattern ITrustedWebActivityCallbackStubProxy = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    private static final Pattern ICustomTabsCallbackDefault = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    private static final Pattern ITrustedWebActivityCallback_Parcel = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    private static final Pattern FlutterError = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    private static final Pattern IPostMessageServiceStub = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    private static final Pattern RemoteActionCompatParcelizer = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    private static final Pattern ITrustedWebActivityCallbackDefault = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    private static final Pattern WakelockPlusApiCompanionExternalSyntheticLambda0 = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    public static final class DeltaUpdateException extends IOException {
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("CAN-SKIP-DATERANGES");
        sb.append("=(NO|YES)");
        WakelockPlusApiCompanionExternalSyntheticLambda1 = Pattern.compile(sb.toString());
        ITrustedWebActivityServiceDefault = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
        ICustomTabsService = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
        IPostMessageServiceStubProxy = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CAN-BLOCK-RELOAD");
        sb2.append("=(NO|YES)");
        ToggleMessage = Pattern.compile(sb2.toString());
        IEngagementSignalsCallbackStub = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
        IEngagementSignalsCallback_Parcel = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
        IEngagementSignalsCallbackStubProxy = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
        ICustomTabsService_Parcel = Pattern.compile("LAST-MSN=(\\d+)\\b");
        IPostMessageService = Pattern.compile("LAST-PART=(\\d+)\\b");
        INotificationSideChannel = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
        Messages_gKt = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
        ColorUtilsCompanion = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
        ToggleMessageCompanion = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
        WakelockPlusApiCompanion = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
        IPostMessageServiceDefault = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
        ICustomTabsServiceStub = Pattern.compile("KEYFORMAT=\"(.+?)\"");
        IEngagementSignalsCallback = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
        INotificationSideChannelDefault = Pattern.compile("URI=\"(.+?)\"");
        ICustomTabsServiceStubProxy = Pattern.compile("IV=([^,.*]+)");
        ITrustedWebActivityService_Parcel = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
        ITrustedWebActivityService = Pattern.compile("TYPE=(PART|MAP)");
        IEngagementSignalsCallbackDefault = Pattern.compile("LANGUAGE=\"(.+?)\"");
        IPostMessageService_Parcel = Pattern.compile("NAME=\"(.+?)\"");
        ICustomTabsCallbackStub = Pattern.compile("GROUP-ID=\"(.+?)\"");
        WakelockPlusApiCodec = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
        ICustomTabsCallbackStubProxy = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("AUTOSELECT");
        sb3.append("=(NO|YES)");
        ColorUtils = Pattern.compile(sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append("DEFAULT");
        sb4.append("=(NO|YES)");
        _BOUNDARY = Pattern.compile(sb4.toString());
        StringBuilder sb5 = new StringBuilder();
        sb5.append("FORCED");
        sb5.append("=(NO|YES)");
        CoroutineDebuggingKt = Pattern.compile(sb5.toString());
        StringBuilder sb6 = new StringBuilder();
        sb6.append("INDEPENDENT");
        sb6.append("=(NO|YES)");
        ICustomTabsCallback_Parcel = Pattern.compile(sb6.toString());
        StringBuilder sb7 = new StringBuilder();
        sb7.append("GAP");
        sb7.append("=(NO|YES)");
        _CREATION = Pattern.compile(sb7.toString());
        StringBuilder sb8 = new StringBuilder();
        sb8.append("PRECISE");
        sb8.append("=(NO|YES)");
        ITrustedWebActivityCallback = Pattern.compile(sb8.toString());
        ITrustedWebActivityServiceStubProxy = Pattern.compile("VALUE=\"(.+?)\"");
        ICustomTabsServiceDefault = Pattern.compile("IMPORT=\"(.+?)\"");
        ITrustedWebActivityServiceStub = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");
    }

    public HlsPlaylistParser() {
        this(HlsMultivariantPlaylist.FlutterError, null);
    }

    public HlsPlaylistParser(HlsMultivariantPlaylist hlsMultivariantPlaylist, HlsMediaPlaylist hlsMediaPlaylist) {
        this.read = hlsMultivariantPlaylist;
        this.INotificationSideChannel_Parcel = hlsMediaPlaylist;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x024e, code lost:
    
        r4 = new androidx.media3.common.Format.Builder();
        r4.WakelockPlusApiCompanioncodec2 = java.lang.Integer.toString(r15.size());
        r4.ToggleMessage = androidx.media3.common.MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_M3U8);
        r4.ColorUtilsCompanion = r8;
        r4.IsEnabledMessageCompanion = r7;
        r4.ICustomTabsServiceDefault = r3;
        r4.IPostMessageServiceStub = r13;
        r4.WakelockPlusApiCompanionExternalSyntheticLambda1 = r11;
        r4.WakelockPlusApiCompanionExternalSyntheticLambda0 = r9;
        r4.ICustomTabsService_Parcel = r12;
        r15.add(new androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist.Variant(r1, new androidx.media3.common.Format(r4, (byte) 0), r14, r14, r14, r14));
        r4 = r40;
        r6 = (java.util.ArrayList) r4.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0297, code lost:
    
        if (r6 != null) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0299, code lost:
    
        r6 = new java.util.ArrayList();
        r4.put(r1, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02a1, code lost:
    
        r6.add(new androidx.media3.exoplayer.hls.HlsTrackMetadataEntry.VariantInfo(r7, r3, r14, r14, r14, r14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02b7, code lost:
    
        r8 = r122;
        r6 = r4;
        r12 = r23;
        r3 = r26;
        r7 = r27;
        r4 = r28;
        r13 = r36;
        r11 = r37;
        r14 = r38;
        r9 = r39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02d3, code lost:
    
        throw new java.util.NoSuchElementException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02db, code lost:
    
        throw androidx.media3.common.ParserException.FlutterError("#EXT-X-STREAM-INF must be followed by another line", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02e3, code lost:
    
        throw new java.util.NoSuchElementException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x02e4, code lost:
    
        r28 = r4;
        r4 = r6;
        r27 = r7;
        r122 = r8;
        r39 = r9;
        r37 = r11;
        r36 = r13;
        r38 = r14;
        r1 = new java.util.ArrayList();
        r2 = new java.util.HashSet();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0302, code lost:
    
        if (r3 >= r15.size()) goto L684;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0304, code lost:
    
        r6 = (androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist.Variant) r15.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0310, code lost:
    
        if (r2.add(r6.IsEnabledMessageCompanion) == false) goto L686;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0316, code lost:
    
        if (r6.ColorUtilsCompanion.INotificationSideChannelStubProxy != null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0318, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x031a, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x031b, code lost:
    
        androidx.media3.common.util.Assertions.FlutterError(r7);
        r8 = new androidx.media3.common.Metadata(new androidx.media3.exoplayer.hls.HlsTrackMetadataEntry(null, null, (java.util.List) androidx.media3.common.util.Assertions.FlutterError((java.util.ArrayList) r4.get(r6.IsEnabledMessageCompanion))));
        r11 = new androidx.media3.common.Format.Builder(r6.ColorUtilsCompanion, (byte) 0);
        r11.ICustomTabsCallbackStub = r8;
        r1.add(new androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist.Variant(r6.IsEnabledMessageCompanion, new androidx.media3.common.Format(r11, (byte) 0), r6.WakelockPlusApiCompanion, r6.ColorUtils, r6.IsEnabledMessage, r6.FlutterError));
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x036b, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x036e, code lost:
    
        r2 = 0;
        r3 = null;
        r23 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0376, code lost:
    
        if (r2 >= r39.size()) goto L687;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0378, code lost:
    
        r4 = r39;
        r6 = (java.lang.String) r4.get(r2);
        r7 = IsEnabledMessage(r6, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ICustomTabsCallbackStub, r10);
        r8 = IsEnabledMessage(r6, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IPostMessageService_Parcel, r10);
        r9 = new androidx.media3.common.Format.Builder();
        r11 = new java.lang.StringBuilder();
        r11.append(r7);
        r11.append(com.dynatrace.android.agent.Global.COLON);
        r11.append(r8);
        r9.WakelockPlusApiCompanioncodec2 = r11.toString();
        r9.CoroutineDebuggingKt = r8;
        r9.ToggleMessage = androidx.media3.common.MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_M3U8);
        r11 = androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser._BOUNDARY.matcher(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x03bb, code lost:
    
        if (r11.find() == false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x03be, code lost:
    
        r11 = "YES".equals(r11.group(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x03c7, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x03c8, code lost:
    
        r12 = androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.CoroutineDebuggingKt.matcher(r6);
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x03d2, code lost:
    
        if (r12.find() == false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x03d4, code lost:
    
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x03dd, code lost:
    
        if ("YES".equals(r12.group(1)) == false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x03df, code lost:
    
        r11 = (r11 ? 1 : 0) | 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x03e1, code lost:
    
        r12 = androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ColorUtils.matcher(r6);
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x03eb, code lost:
    
        if (r12.find() == false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x03ed, code lost:
    
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03f6, code lost:
    
        if ("YES".equals(r12.group(1)) == false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x03f8, code lost:
    
        r11 = (r11 == true ? 1 : 0) | 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x03fa, code lost:
    
        r9.IEngagementSignalsCallbackStub = r11;
        r11 = ColorUtilsCompanion(r6, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.WakelockPlusApiCodec, null, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0407, code lost:
    
        if (android.text.TextUtils.isEmpty(r11) == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0409, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x040b, code lost:
    
        r11 = androidx.media3.common.util.Util.ColorUtilsCompanion(r11, ",");
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0417, code lost:
    
        if (androidx.media3.common.util.Util.FlutterError(r11, "public.accessibility.describes-video") == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0419, code lost:
    
        r12 = 512;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x041c, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0423, code lost:
    
        if (androidx.media3.common.util.Util.FlutterError(r11, "public.accessibility.transcribes-spoken-dialog") == false) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0425, code lost:
    
        r12 = r12 | 4096;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x042d, code lost:
    
        if (androidx.media3.common.util.Util.FlutterError(r11, "public.accessibility.describes-music-and-sound") == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x042f, code lost:
    
        r12 = r12 | 1024;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0437, code lost:
    
        if (androidx.media3.common.util.Util.FlutterError(r11, "public.easy-to-read") == false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0439, code lost:
    
        r11 = r12 | 8192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x043c, code lost:
    
        r11 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x043d, code lost:
    
        r9.ICustomTabsService_Parcel = r11;
        r9._BOUNDARY = ColorUtilsCompanion(r6, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IEngagementSignalsCallbackDefault, null, r10);
        r11 = ColorUtilsCompanion(r6, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.INotificationSideChannelDefault, null, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x044e, code lost:
    
        if (r11 != null) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0450, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0453, code lost:
    
        r11 = androidx.media3.common.util.UriUtil.IsEnabledMessageCompanion(r5, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0458, code lost:
    
        r12 = new androidx.media3.common.Metadata(new androidx.media3.exoplayer.hls.HlsTrackMetadataEntry(r7, r8, java.util.Collections.emptyList()));
        r13 = IsEnabledMessage(r6, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ITrustedWebActivityService_Parcel, r10);
        r13.hashCode();
        r39 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x047b, code lost:
    
        switch(r13.hashCode()) {
            case -959297733: goto L175;
            case -333210994: goto L172;
            case 62628790: goto L169;
            case 81665115: goto L166;
            default: goto L165;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0485, code lost:
    
        if (r13.equals("VIDEO") == false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0487, code lost:
    
        r13 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x048f, code lost:
    
        if (r13.equals("AUDIO") == false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0491, code lost:
    
        r13 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0499, code lost:
    
        if (r13.equals("CLOSED-CAPTIONS") == false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x049b, code lost:
    
        r13 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x04a3, code lost:
    
        if (r13.equals("SUBTITLES") == false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x04a5, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x04a7, code lost:
    
        r13 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x04a8, code lost:
    
        if (r13 == 0) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x04ab, code lost:
    
        if (r13 == 1) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x04ae, code lost:
    
        if (r13 == 2) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x04b0, code lost:
    
        if (r13 == 3) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x04b2, code lost:
    
        r13 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x04b5, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x04ba, code lost:
    
        if (r4 >= r15.size()) goto L692;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x04bc, code lost:
    
        r6 = (androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist.Variant) r15.get(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x04c8, code lost:
    
        if (r7.equals(r6.WakelockPlusApiCompanion) == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x04cb, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x04ce, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04cf, code lost:
    
        if (r6 == null) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x04d1, code lost:
    
        r4 = r6.ColorUtilsCompanion;
        r6 = androidx.media3.common.util.Util.IsEnabledMessage(r4.IPostMessageServiceStub, 2);
        r9.FlutterError(r6).IsEnabledMessage(androidx.media3.common.MimeTypes.FlutterError(r6)).Messages_gKt(r4.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal).ColorUtilsCompanion(r4.INotificationSideChannel).IsEnabledMessageCompanion(r4.ITrustedWebActivityServiceDefault);
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x04f7, code lost:
    
        if (r11 == null) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x04f9, code lost:
    
        r9.FlutterError(r12);
        r13 = r38;
        r13.add(new androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist.Rendition(r11, r9.IsEnabledMessage(), r7, r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x050a, code lost:
    
        r38 = r13;
        r6 = r36;
        r13 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0512, code lost:
    
        r13 = r38;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0519, code lost:
    
        if (r4 >= r15.size()) goto L694;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x051b, code lost:
    
        r14 = (androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist.Variant) r15.get(r4);
        r38 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0529, code lost:
    
        if (r7.equals(r14.ColorUtils) == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x052c, code lost:
    
        r4 = r4 + 1;
        r13 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0531, code lost:
    
        r38 = r13;
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0534, code lost:
    
        if (r14 == null) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0536, code lost:
    
        r4 = androidx.media3.common.util.Util.IsEnabledMessage(r14.ColorUtilsCompanion.IPostMessageServiceStub, 1);
        r9.FlutterError(r4);
        r4 = androidx.media3.common.MimeTypes.FlutterError(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0547, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0548, code lost:
    
        r6 = ColorUtilsCompanion(r6, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ArtificialStackFrames, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x054e, code lost:
    
        if (r6 == null) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0550, code lost:
    
        r9.ColorUtils(java.lang.Integer.parseInt(androidx.media3.common.util.Util.ColorUtils(r6, "/")[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0567, code lost:
    
        if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_E_AC3.equals(r4) == false) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x056f, code lost:
    
        if (r6.endsWith("/JOC") == false) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0571, code lost:
    
        r9.FlutterError(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.CODEC_E_AC3_JOC);
        r4 = com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_E_AC3_JOC;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0578, code lost:
    
        r9.IsEnabledMessage(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x057b, code lost:
    
        if (r11 == null) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x057d, code lost:
    
        r9.FlutterError(r12);
        r13 = r37;
        r13.add(new androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist.Rendition(r11, r9.IsEnabledMessage(), r7, r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x058f, code lost:
    
        r13 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0591, code lost:
    
        if (r14 == null) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0593, code lost:
    
        r23 = r9.IsEnabledMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x059c, code lost:
    
        r13 = r37;
        r4 = IsEnabledMessage(r6, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ICustomTabsCallbackStubProxy, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x05aa, code lost:
    
        if (r4.startsWith("CC") == false) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x05ac, code lost:
    
        r4 = java.lang.Integer.parseInt(r4.substring(2));
        r7 = com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_CEA608;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x05ba, code lost:
    
        r4 = java.lang.Integer.parseInt(r4.substring(7));
        r7 = com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_CEA708;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x05c6, code lost:
    
        if (r3 != null) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x05c8, code lost:
    
        r3 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x05cd, code lost:
    
        r9.IsEnabledMessage(r7).IsEnabledMessage(r4);
        r3.add(r9.IsEnabledMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x05db, code lost:
    
        r6 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x05de, code lost:
    
        r13 = r37;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x05e5, code lost:
    
        if (r6 >= r15.size()) goto L696;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x05e7, code lost:
    
        r14 = (androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist.Variant) r15.get(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x05f3, code lost:
    
        if (r7.equals(r14.IsEnabledMessage) == false) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x05f6, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x05fa, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x05fb, code lost:
    
        if (r14 == null) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x05fd, code lost:
    
        r4 = androidx.media3.common.util.Util.IsEnabledMessage(r14.ColorUtilsCompanion.IPostMessageServiceStub, 3);
        r9.FlutterError(r4);
        r4 = androidx.media3.common.MimeTypes.FlutterError(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x060e, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x060f, code lost:
    
        if (r4 != null) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0611, code lost:
    
        r4 = com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.TEXT_VTT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0613, code lost:
    
        r9.IsEnabledMessage(r4).FlutterError(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x061a, code lost:
    
        if (r11 == null) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x061c, code lost:
    
        r6 = r36;
        r6.add(new androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist.Rendition(r11, r9.IsEnabledMessage(), r7, r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x062b, code lost:
    
        r6 = r36;
        androidx.media3.common.util.Log.ColorUtils("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0634, code lost:
    
        r2 = r2 + 1;
        r36 = r6;
        r37 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
    
        if (androidx.media3.common.util.Util.WakelockPlusApiCodec(IsEnabledMessageCompanion(r4, false, r6)) == false) goto L589;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x063c, code lost:
    
        r6 = r36;
        r13 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0640, code lost:
    
        if (r21 == false) goto L253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x0642, code lost:
    
        r24 = java.util.Collections.emptyList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x0649, code lost:
    
        r24 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x064b, code lost:
    
        r2 = new androidx.media3.exoplayer.hls.playlist.HlsMultivariantPlaylist(r5, r122, r1, r38, r13, r6, r22, r23, r24, r25, r10, r27);
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x065f, code lost:
    
        androidx.media3.common.util.Util.FlutterError(r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0662, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0663, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0664, code lost:
    
        r28 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0666, code lost:
    
        r1 = r0;
        r22 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        r6 = r4.readLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x066b, code lost:
    
        r26 = r3;
        r28 = r4;
        r1 = r11;
        r23 = "identity";
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0676, code lost:
    
        r8 = "#EXT-X-KEY";
        r9 = "#EXTINF";
        r10 = "#EXT-X-MEDIA-SEQUENCE";
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0680, code lost:
    
        if (r6.startsWith("#EXT-X-TARGETDURATION") != false) goto L617;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0686, code lost:
    
        if (r6.startsWith("#EXT-X-MEDIA-SEQUENCE") != false) goto L618;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x068c, code lost:
    
        if (r6.startsWith("#EXTINF") != false) goto L619;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0692, code lost:
    
        if (r6.startsWith("#EXT-X-KEY") != false) goto L620;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
    
        if (r6 == null) goto L615;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x0698, code lost:
    
        if (r6.startsWith("#EXT-X-BYTERANGE") != false) goto L621;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x069e, code lost:
    
        if (r6.equals("#EXT-X-DISCONTINUITY") != false) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x06a6, code lost:
    
        if (r6.equals("#EXT-X-DISCONTINUITY-SEQUENCE") != false) goto L623;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x06ae, code lost:
    
        if (r6.equals("#EXT-X-ENDLIST") == false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x06b1, code lost:
    
        r5.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0063, code lost:
    
        r6 = r6.trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x06b4, code lost:
    
        r11 = r1;
        r3 = r26;
        r4 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x06bf, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x06c1, code lost:
    
        r5.add(r6);
        r3 = r121.read;
        r6 = r121.INotificationSideChannel_Parcel;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x06ce, code lost:
    
        r11 = new androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.LineIterator(r5, r28);
        r5 = r122.toString();
        r13 = r3.ICustomTabsCallbackStubProxy;
        r14 = new java.util.HashMap();
        r15 = new java.util.HashMap();
        r1 = new java.util.ArrayList();
        r16 = new java.util.ArrayList();
        r13 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x06f4, code lost:
    
        r12 = new java.util.ArrayList();
        r33 = new androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.ServerControl(com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET, false, com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET, com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET, false);
        r122 = r15;
        r15 = new java.util.TreeMap();
        r24 = r13;
        r13 = "";
        r49 = "#EXT-X-BYTERANGE";
        r62 = "";
        r74 = r16;
        r70 = r13;
        r55 = -9223372036854775807L;
        r66 = -9223372036854775807L;
        r68 = -9223372036854775807L;
        r77 = -1;
        r58 = 0;
        r63 = 0;
        r75 = 0;
        r79 = 0;
        r81 = 0;
        r83 = 0;
        r85 = 0;
        r87 = 0;
        r73 = r33;
        r7 = null;
        r39 = null;
        r45 = null;
        r50 = null;
        r51 = null;
        r52 = 0;
        r53 = false;
        r54 = 0;
        r57 = false;
        r60 = false;
        r61 = 0;
        r65 = 1;
        r71 = false;
        r72 = false;
        r21 = "#EXT-X-DISCONTINUITY";
        r16 = r5;
        r4 = null;
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x076e, code lost:
    
        if (r11.IsEnabledMessage() == false) goto L629;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        if (r6.isEmpty() == false) goto L616;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0774, code lost:
    
        if (r11.IsEnabledMessage() == false) goto L630;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0776, code lost:
    
        r89 = r7;
        r7 = r11.ColorUtilsCompanion;
        r90 = r15;
        r11.ColorUtilsCompanion = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0785, code lost:
    
        if (r7.startsWith("#EXT") == false) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0787, code lost:
    
        r12.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0790, code lost:
    
        if (r7.startsWith("#EXT-X-PLAYLIST-TYPE") == false) goto L631;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0792, code lost:
    
        r7 = IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ITrustedWebActivityCallbackDefault, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x079e, code lost:
    
        if ("VOD".equals(r7) == false) goto L632;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x07a0, code lost:
    
        r7 = r89;
        r15 = r90;
        r54 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x07ad, code lost:
    
        if ("EVENT".equals(r7) == false) goto L634;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x07af, code lost:
    
        r7 = r89;
        r15 = r90;
        r54 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x07b6, code lost:
    
        r7 = r89;
        r15 = r90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x07c1, code lost:
    
        if (r7.equals("#EXT-X-I-FRAMES-ONLY") == false) goto L637;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x07c3, code lost:
    
        r7 = r89;
        r15 = r90;
        r53 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x07d5, code lost:
    
        if (r7.startsWith("#EXT-X-START") == false) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x07d7, code lost:
    
        r15 = r11;
        r91 = r12;
        r11 = (long) (ColorUtils(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.INotificationSideChannel) * 1000000.0d);
        r57 = ColorUtilsCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ITrustedWebActivityCallback);
        r11 = r15;
        r55 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x07ee, code lost:
    
        r7 = r89;
        r15 = r90;
        r12 = r91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x07f6, code lost:
    
        r15 = r11;
        r91 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x07ff, code lost:
    
        if (r7.startsWith("#EXT-X-SERVER-CONTROL") == false) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x0801, code lost:
    
        r11 = IsEnabledMessageCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.WakelockPlusApiCompanionExternalSyntheticLambda0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x080b, code lost:
    
        if (r11 != (-9.223372036854776E18d)) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x080d, code lost:
    
        r93 = -9223372036854775807L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0810, code lost:
    
        r93 = (long) (r11 * 1000000.0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0815, code lost:
    
        r95 = ColorUtilsCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.WakelockPlusApiCompanionExternalSyntheticLambda1);
        r11 = IsEnabledMessageCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ICustomTabsService);
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x0823, code lost:
    
        if (r11 != (-9.223372036854776E18d)) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0825, code lost:
    
        r96 = -9223372036854775807L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
    
        r12 = "identity";
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0828, code lost:
    
        r96 = (long) (r11 * 1000000.0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x082d, code lost:
    
        r11 = IsEnabledMessageCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IPostMessageServiceStubProxy);
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0835, code lost:
    
        if (r11 == (-9.223372036854776E18d)) goto L324;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0837, code lost:
    
        r98 = (long) (r11 * 1000000.0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x083d, code lost:
    
        r98 = -9223372036854775807L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x083f, code lost:
    
        r73 = new androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.ServerControl(r93, r95, r96, r98, ColorUtilsCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ToggleMessage));
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x0853, code lost:
    
        if (r7.startsWith("#EXT-X-PART-INF") == false) goto L330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0855, code lost:
    
        r68 = (long) (ColorUtils(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IPostMessageServiceStub) * 1000000.0d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x0860, code lost:
    
        r11 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0074, code lost:
    
        if (r6.startsWith(r3) == false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x086a, code lost:
    
        if (r7.startsWith("#EXT-X-MAP") == false) goto L639;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x086c, code lost:
    
        r32 = IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.INotificationSideChannelDefault, r14);
        r7 = ColorUtilsCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ColorUtilsCompanion, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0878, code lost:
    
        if (r7 == null) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x087a, code lost:
    
        r7 = androidx.media3.common.util.Util.ColorUtilsCompanion(r7, "@");
        r77 = java.lang.Long.parseLong(r7[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0887, code lost:
    
        if (r7.length <= 1) goto L338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0889, code lost:
    
        r75 = java.lang.Long.parseLong(r7[1]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0891, code lost:
    
        if (r77 != (-1)) goto L341;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        r5.add(r6);
        r2 = new androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.LineIterator(r5, r4);
        r5 = r122.toString();
        r6 = new java.util.HashMap();
        r10 = new java.util.HashMap();
        r15 = new java.util.ArrayList();
        r14 = new java.util.ArrayList();
        r11 = new java.util.ArrayList();
        r13 = new java.util.ArrayList();
        r22 = new java.util.ArrayList();
        r9 = new java.util.ArrayList();
        r7 = new java.util.ArrayList();
        r8 = new java.util.ArrayList();
        r21 = false;
        r25 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0893, code lost:
    
        r75 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0895, code lost:
    
        if (r5 == null) goto L346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0897, code lost:
    
        if (r4 == null) goto L640;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x08a1, code lost:
    
        throw androidx.media3.common.ParserException.FlutterError("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x08a2, code lost:
    
        r51 = new androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.Segment(r32, r75, r77, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x08b1, code lost:
    
        if (r77 == (-1)) goto L349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x08b3, code lost:
    
        r75 = r75 + r77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x08b5, code lost:
    
        r11 = r15;
        r77 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x08be, code lost:
    
        if (r7.startsWith(r2) == false) goto L357;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x08c0, code lost:
    
        r66 = ((long) IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ITrustedWebActivityCallback_Parcel)) * 1000000;
        r119 = r1;
        r92 = r2;
        r93 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x08d2, code lost:
    
        r112 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x08d4, code lost:
    
        r118 = r8;
        r113 = r9;
        r116 = r10;
        r115 = r13;
        r114 = r14;
        r117 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x08e0, code lost:
    
        r10 = r74;
        r2 = r81;
        r7 = r89;
        r81 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x08e8, code lost:
    
        r120 = r23;
        r23 = r16;
        r16 = r21;
        r21 = r120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x08f6, code lost:
    
        if (r7.startsWith(r10) == false) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x08f8, code lost:
    
        r63 = java.lang.Long.parseLong(IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IEngagementSignalsCallbackStub, java.util.Collections.emptyMap()));
        r119 = r1;
        r92 = r2;
        r93 = r3;
        r112 = r6;
        r118 = r8;
        r113 = r9;
        r116 = r10;
        r115 = r13;
        r114 = r14;
        r117 = r15;
        r81 = r24;
        r2 = r63;
        r10 = r74;
        r7 = r89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00be, code lost:
    
        if (r2.IsEnabledMessage() == false) goto L677;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x0929, code lost:
    
        if (r7.startsWith("#EXT-X-VERSION") == false) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x092b, code lost:
    
        r119 = r1;
        r92 = r2;
        r93 = r3;
        r112 = r6;
        r65 = IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.RemoteActionCompatParcelizer);
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0942, code lost:
    
        if (r7.startsWith("#EXT-X-DEFINE") == false) goto L372;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0944, code lost:
    
        r11 = ColorUtilsCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ICustomTabsServiceDefault, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x094a, code lost:
    
        if (r11 == null) goto L370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x094c, code lost:
    
        r7 = r3.ToggleMessageCompanion.get(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x0954, code lost:
    
        if (r7 == null) goto L371;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x0956, code lost:
    
        r14.put(r11, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x095a, code lost:
    
        r14.put(IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IPostMessageService_Parcel, r14), IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ITrustedWebActivityServiceStubProxy, r14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0969, code lost:
    
        r7 = r122;
        r92 = r2;
        r93 = r3;
        r112 = r6;
        r118 = r8;
        r113 = r9;
        r116 = r10;
        r115 = r13;
        r6 = r14;
        r117 = r15;
        r10 = r74;
        r2 = r81;
        r8 = r89;
        r15 = r1;
        r81 = r24;
        r120 = r23;
        r23 = r16;
        r16 = r21;
        r21 = r120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0994, code lost:
    
        if (r7.startsWith(r9) == false) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0996, code lost:
    
        r92 = r2;
        r93 = r3;
        r85 = new java.math.BigDecimal(IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IEngagementSignalsCallback_Parcel, java.util.Collections.emptyMap())).multiply(new java.math.BigDecimal(1000000L)).longValue();
        r62 = ColorUtilsCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IEngagementSignalsCallbackStubProxy, r13, r14);
        r119 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x09c3, code lost:
    
        r92 = r2;
        r93 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x09cd, code lost:
    
        if (r7.startsWith("#EXT-X-SKIP") == false) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x09cf, code lost:
    
        r2 = IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ITrustedWebActivityServiceDefault);
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x09d5, code lost:
    
        if (r6 == null) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c4, code lost:
    
        if (r2.IsEnabledMessage() == false) goto L678;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x09db, code lost:
    
        if (r1.isEmpty() == false) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x09dd, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x09df, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x09e0, code lost:
    
        androidx.media3.common.util.Assertions.FlutterError(r3);
        r3 = (int) (r63 - ((androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist) androidx.media3.common.util.Util.ColorUtilsCompanion(r6)).Messages_gKt);
        r2 = r2 + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x09ef, code lost:
    
        if (r3 < 0) goto L645;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x09f7, code lost:
    
        if (r2 > r6.ArtificialStackFrames.size()) goto L646;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x09f9, code lost:
    
        if (r3 >= r2) goto L670;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x09fb, code lost:
    
        r5 = r6.ArtificialStackFrames.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0a07, code lost:
    
        if (r63 == r6.Messages_gKt) goto L395;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c6, code lost:
    
        r1 = r2.ColorUtilsCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0a09, code lost:
    
        r7 = (r6.IsEnabledMessage - r61) + r5.ArtificialStackFrames;
        r11 = new java.util.ArrayList();
        r33 = r2;
        r31 = r79;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0a20, code lost:
    
        if (r12 >= r5.IsEnabledMessageCompanion.size()) goto L673;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x0a22, code lost:
    
        r2 = r5.IsEnabledMessageCompanion.get(r12);
        r35 = r11;
        r35.add(new androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.Part(r2.WakelockPlusApiCompanionExternalSyntheticLambda0, r2.WakelockPlusApiCodec, r2.Messages_gKt, r7, r31, r2.ToggleMessage, r2.WakelockPlusApi, r2.WakelockPlusApiCompanion, r2.ColorUtils, r2.IsEnabledMessage, r2.ToggleMessageCompanion, r2.ColorUtilsCompanion, r2.IsEnabledMessageCompanion));
        r31 = r31 + r2.Messages_gKt;
        r12 = r12 + 1;
        r11 = r35;
        r4 = r4;
        r5 = r5;
        r3 = r3;
        r6 = r6;
        r9 = r9;
        r14 = r14;
        r13 = r13;
        r10 = r10;
        r15 = r15;
        r8 = r8;
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0aa1, code lost:
    
        r40 = r3;
        r34 = r4;
        r112 = r6;
        r118 = r8;
        r113 = r9;
        r116 = r10;
        r115 = r13;
        r114 = r14;
        r117 = r15;
        r5 = new androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.Segment(r5.WakelockPlusApiCompanionExternalSyntheticLambda0, r5.WakelockPlusApiCodec, r5.FlutterError, r5.Messages_gKt, r7, r79, r5.ToggleMessage, r5.WakelockPlusApi, r5.WakelockPlusApiCompanion, r5.ColorUtils, r5.IsEnabledMessage, r5.ToggleMessageCompanion, r11);
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0af3, code lost:
    
        r33 = r2;
        r40 = r3;
        r34 = r4;
        r112 = r6;
        r118 = r8;
        r113 = r9;
        r116 = r10;
        r115 = r13;
        r114 = r14;
        r117 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x0b07, code lost:
    
        r1.add(r5);
        r87 = r79 + r5.Messages_gKt;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0b12, code lost:
    
        if (r5.IsEnabledMessage == (-1)) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0b14, code lost:
    
        r75 = r5.ColorUtils + r5.IsEnabledMessage;
     */
    /* JADX WARN: Code restructure failed: missing block: B:399:0x0b1b, code lost:
    
        r2 = r5.ArtificialStackFrames;
        r3 = r5.WakelockPlusApiCodec;
        r4 = r5.ToggleMessage;
        r6 = r5.WakelockPlusApi;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c8, code lost:
    
        r28 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x0b25, code lost:
    
        if (r5.WakelockPlusApiCompanion == null) goto L403;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0b31, code lost:
    
        if (r5.WakelockPlusApiCompanion.equals(java.lang.Long.toHexString(r81)) != false) goto L672;
     */
    /* JADX WARN: Code restructure failed: missing block: B:403:0x0b33, code lost:
    
        r34 = r5.WakelockPlusApiCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x0b37, code lost:
    
        r81 = r81 + 1;
        r52 = r2;
        r51 = r3;
        r39 = r4;
        r3 = r40 + 1;
        r5 = r6;
        r2 = r33;
        r4 = r34;
        r79 = r87;
        r6 = r112;
        r9 = r113;
        r14 = r114;
        r13 = r115;
        r10 = r116;
        r15 = r117;
        r8 = r118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x0b5b, code lost:
    
        r112 = r6;
        r113 = r9;
        r116 = r10;
        r115 = r13;
        r117 = r15;
        r119 = r1;
        r118 = r8;
        r114 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x0b74, code lost:
    
        throw new androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.DeltaUpdateException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0b75, code lost:
    
        r112 = r6;
        r2 = r8;
        r113 = r9;
        r116 = r10;
        r115 = r13;
        r114 = r14;
        r117 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x0b86, code lost:
    
        if (r7.startsWith(r2) == false) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
    
        r2.ColorUtilsCompanion = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0b88, code lost:
    
        r6 = r114;
        r3 = IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IPostMessageServiceDefault, r6);
        r8 = r23;
        r4 = ColorUtilsCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ICustomTabsServiceStub, r8, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x0b9e, code lost:
    
        if ("NONE".equals(r3) == false) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x0ba0, code lost:
    
        r90.clear();
        r7 = r89;
        r9 = r90;
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x0ba9, code lost:
    
        r5 = ColorUtilsCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ICustomTabsServiceStubProxy, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x0bb3, code lost:
    
        if (r8.equals(r4) == false) goto L419;
     */
    /* JADX WARN: Code restructure failed: missing block: B:416:0x0bbb, code lost:
    
        if ("AES-128".equals(r3) == false) goto L418;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x0bbd, code lost:
    
        r4 = IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.INotificationSideChannelDefault, r6);
        r7 = r89;
        r9 = r90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0bc8, code lost:
    
        r7 = r89;
        r9 = r90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x0bcd, code lost:
    
        if (r89 != null) goto L421;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d3, code lost:
    
        if (r1.startsWith("#EXT") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:420:0x0bcf, code lost:
    
        r3 = ColorUtilsCompanion(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x0bd4, code lost:
    
        r3 = r89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x0bd6, code lost:
    
        r7 = FlutterError(r7, r4, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x0bda, code lost:
    
        if (r7 == null) goto L426;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x0bdc, code lost:
    
        r9 = r90;
        r9.put(r4, r7);
        r7 = r3;
        r4 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0be3, code lost:
    
        r5 = r4;
        r4 = null;
        r39 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0be8, code lost:
    
        r9 = r90;
        r7 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x0beb, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x0bec, code lost:
    
        r10 = r21;
        r3 = r49;
        r120 = r5;
        r5 = r4;
        r4 = r120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:429:0x0bf7, code lost:
    
        r8 = r23;
        r3 = r49;
        r9 = r90;
        r6 = r114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d5, code lost:
    
        r8.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0c03, code lost:
    
        if (r7.startsWith(r3) == false) goto L435;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x0c05, code lost:
    
        r7 = androidx.media3.common.util.Util.ColorUtilsCompanion(IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.Messages_gKt, r6), "@");
        r77 = java.lang.Long.parseLong(r7[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0c18, code lost:
    
        if (r7.length <= 1) goto L434;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0c1a, code lost:
    
        r75 = java.lang.Long.parseLong(r7[1]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0c20, code lost:
    
        r10 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0c29, code lost:
    
        if (r7.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE") == false) goto L439;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x0c2b, code lost:
    
        r61 = java.lang.Integer.parseInt(r7.substring(r7.indexOf(58) + 1));
        r49 = r3;
        r14 = r6;
        r23 = r8;
        r15 = r9;
        r7 = r89;
        r12 = r91;
        r3 = r93;
        r6 = r112;
        r9 = r113;
        r13 = r115;
        r10 = r116;
        r11 = r117;
        r60 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0c53, code lost:
    
        r8 = r2;
        r2 = r92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x0c58, code lost:
    
        r10 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d8, code lost:
    
        r4 = r1.startsWith("#EXT-X-I-FRAME-STREAM-INF");
        r122 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0c5e, code lost:
    
        if (r7.equals(r10) == false) goto L442;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0c60, code lost:
    
        r52 = r52 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x0c69, code lost:
    
        if (r7.startsWith("#EXT-X-PROGRAM-DATE-TIME") == false) goto L450;
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x0c6d, code lost:
    
        if (r58 != 0) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x0c6f, code lost:
    
        r58 = androidx.media3.common.util.Util.ColorUtilsCompanion(androidx.media3.common.util.Util.WakelockPlusApiCompanion(r7.substring(r7.indexOf(58) + 1))) - r79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x0c85, code lost:
    
        r7 = r89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0c87, code lost:
    
        r119 = r1;
        r118 = r2;
        r49 = r3;
        r114 = r6;
        r21 = r8;
        r90 = r9;
        r23 = r16;
        r2 = r81;
        r16 = r10;
        r81 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0c9d, code lost:
    
        r7 = r122;
        r15 = r1;
        r118 = r2;
        r49 = r3;
        r21 = r8;
        r90 = r9;
        r23 = r16;
        r2 = r81;
        r8 = r89;
        r16 = r10;
        r81 = r24;
        r10 = r74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e6, code lost:
    
        if (r1.startsWith("#EXT-X-DEFINE") == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0cbd, code lost:
    
        if (r7.equals("#EXT-X-GAP") == false) goto L453;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x0cbf, code lost:
    
        r49 = r3;
        r14 = r6;
        r23 = r8;
        r15 = r9;
        r21 = r10;
        r7 = r89;
        r12 = r91;
        r3 = r93;
        r6 = r112;
        r9 = r113;
        r13 = r115;
        r10 = r116;
        r11 = r117;
        r72 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x0ce1, code lost:
    
        if (r7.equals("#EXT-X-INDEPENDENT-SEGMENTS") == false) goto L456;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x0ce3, code lost:
    
        r49 = r3;
        r14 = r6;
        r23 = r8;
        r15 = r9;
        r21 = r10;
        r7 = r89;
        r12 = r91;
        r3 = r93;
        r6 = r112;
        r9 = r113;
        r13 = r115;
        r10 = r116;
        r11 = r117;
        r70 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0d05, code lost:
    
        if (r7.equals("#EXT-X-ENDLIST") == false) goto L655;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x0d07, code lost:
    
        r49 = r3;
        r14 = r6;
        r23 = r8;
        r15 = r9;
        r21 = r10;
        r7 = r89;
        r12 = r91;
        r3 = r93;
        r6 = r112;
        r9 = r113;
        r13 = r115;
        r10 = r116;
        r11 = r117;
        r71 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e8, code lost:
    
        r10.put(IsEnabledMessage(r1, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IPostMessageService_Parcel, r10), IsEnabledMessage(r1, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ITrustedWebActivityServiceStubProxy, r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x0d29, code lost:
    
        if (r7.startsWith("#EXT-X-RENDITION-REPORT") == false) goto L466;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x0d2b, code lost:
    
        r11 = FlutterError(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ICustomTabsService_Parcel);
        r13 = androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IPostMessageService.matcher(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x0d3b, code lost:
    
        if (r13.find() == false) goto L464;
     */
    /* JADX WARN: Code restructure failed: missing block: B:463:0x0d3d, code lost:
    
        r13 = java.lang.Integer.parseInt((java.lang.String) androidx.media3.common.util.Assertions.FlutterError(r13.group(1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x0d4d, code lost:
    
        r13 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x0d4e, code lost:
    
        r14 = r16;
        r15 = new androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.RenditionReport(android.net.Uri.parse(androidx.media3.common.util.UriUtil.ColorUtils(r14, IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.INotificationSideChannelDefault, r6))), r11, r13);
        r11 = r24;
        r11.add(r15);
        r7 = r122;
        r15 = r1;
        r118 = r2;
        r49 = r3;
        r21 = r8;
        r90 = r9;
        r16 = r10;
        r23 = r14;
        r10 = r74;
        r2 = r81;
        r8 = r89;
        r81 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x0d82, code lost:
    
        r14 = r16;
        r11 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x0d8c, code lost:
    
        if (r7.startsWith("#EXT-X-PRELOAD-HINT") == false) goto L495;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x0d8e, code lost:
    
        r13 = r50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x0d90, code lost:
    
        if (r13 == null) goto L471;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f7, code lost:
    
        r23 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x0d92, code lost:
    
        r118 = r2;
        r49 = r3;
        r21 = r8;
        r2 = r81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x0daa, code lost:
    
        if ("PART".equals(IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ITrustedWebActivityService, r6)) == false) goto L470;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x0dac, code lost:
    
        r32 = IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.INotificationSideChannelDefault, r6);
        r15 = FlutterError(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ToggleMessageCompanion);
        r23 = FlutterError(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.WakelockPlusApiCompanion);
        r118 = r2;
        r49 = r3;
        r2 = r81;
        r41 = FlutterError(r2, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x0dc8, code lost:
    
        if (r39 != null) goto L480;
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x0dce, code lost:
    
        if (r9.isEmpty() != false) goto L480;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x0dd0, code lost:
    
        r21 = r8;
        r7 = (androidx.media3.common.DrmInitData.SchemeData[]) r9.values().toArray(new androidx.media3.common.DrmInitData.SchemeData[0]);
        r12 = r89;
        r8 = new androidx.media3.common.DrmInitData(r12, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x0de6, code lost:
    
        if (r45 != null) goto L481;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x0de8, code lost:
    
        r45 = ColorUtils(r12, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x0ded, code lost:
    
        r21 = r8;
        r12 = r89;
        r8 = r39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x0df3, code lost:
    
        r7 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0df7, code lost:
    
        if (r15 == (-1)) goto L487;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x0dfb, code lost:
    
        if (r23 == (-1)) goto L486;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x0dfe, code lost:
    
        r50 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x0e01, code lost:
    
        if (r15 != (-1)) goto L489;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x0e03, code lost:
    
        r42 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0e06, code lost:
    
        r42 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0101, code lost:
    
        if (r1.equals("#EXT-X-INDEPENDENT-SEGMENTS") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x0e08, code lost:
    
        r50 = new androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.Part(r32, r51, 0, r52, r87, r8, r5, r41, r42, r23, false, false, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x0e23, code lost:
    
        r119 = r1;
        r114 = r6;
        r45 = r7;
        r39 = r8;
        r90 = r9;
        r16 = r10;
        r81 = r11;
        r7 = r12;
        r23 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x0e34, code lost:
    
        r10 = r74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x0e38, code lost:
    
        r7 = r122;
        r15 = r1;
        r90 = r9;
        r16 = r10;
        r81 = r11;
        r8 = r89;
        r50 = r13;
        r23 = r14;
        r10 = r74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x0e4b, code lost:
    
        r118 = r2;
        r49 = r3;
        r21 = r8;
        r13 = r50;
        r2 = r81;
        r8 = r89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:496:0x0e5d, code lost:
    
        if (r7.startsWith("#EXT-X-PART") == false) goto L528;
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x0e5f, code lost:
    
        r41 = FlutterError(r2, r5, r4);
        r15 = IsEnabledMessage(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.INotificationSideChannelDefault, r6);
        r16 = r10;
        r50 = r13;
        r13 = (long) (ColorUtils(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.FlutterError) * 1000000.0d);
        r23 = r14;
        r10 = ColorUtilsCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ICustomTabsCallback_Parcel);
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x0e7f, code lost:
    
        if (r70 == false) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0103, code lost:
    
        r26 = r3;
        r4 = r6;
        r27 = r7;
        r39 = r9;
        r37 = r11;
        r23 = r12;
        r36 = r13;
        r38 = r14;
        r25 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0e85, code lost:
    
        if (r74.isEmpty() == false) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x0e87, code lost:
    
        r81 = r11;
        r24 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x0e8c, code lost:
    
        r81 = r11;
        r24 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x0e90, code lost:
    
        r46 = ColorUtilsCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser._CREATION);
        r7 = ColorUtilsCompanion(r7, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ColorUtilsCompanion, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x0e9c, code lost:
    
        if (r7 == null) goto L509;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x0e9e, code lost:
    
        r7 = androidx.media3.common.util.Util.ColorUtilsCompanion(r7, "@");
        r11 = java.lang.Long.parseLong(r7[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0ead, code lost:
    
        if (r7.length <= 1) goto L508;
     */
    /* JADX WARN: Code restructure failed: missing block: B:507:0x0eaf, code lost:
    
        r83 = java.lang.Long.parseLong(r7[1]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x0eb5, code lost:
    
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x0eb8, code lost:
    
        r11 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x0ebc, code lost:
    
        if (r11 != (-1)) goto L513;
     */
    /* JADX WARN: Code restructure failed: missing block: B:512:0x0ebe, code lost:
    
        r83 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:513:0x0ec0, code lost:
    
        if (r39 != null) goto L519;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x0ec6, code lost:
    
        if (r9.isEmpty() != false) goto L519;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0ec8, code lost:
    
        r119 = r1;
        r114 = r6;
        r90 = r9;
        r1 = (androidx.media3.common.DrmInitData.SchemeData[]) r9.values().toArray(new androidx.media3.common.DrmInitData.SchemeData[0]);
        r6 = new androidx.media3.common.DrmInitData(r8, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x0ee0, code lost:
    
        if (r45 != null) goto L520;
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x0ee2, code lost:
    
        r1 = ColorUtils(r8, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x0ee7, code lost:
    
        r119 = r1;
        r114 = r6;
        r90 = r9;
        r6 = r39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x011c, code lost:
    
        if (r1.startsWith("#EXT-X-MEDIA") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:520:0x0eef, code lost:
    
        r1 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x0ef1, code lost:
    
        r9 = new androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.Part(r15, r51, r13, r52, r87, r6, r5, r41, r83, r11, r46, r10 | r24, false);
        r10 = r74;
        r10.add(r9);
        r87 = r87 + r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:522:0x0f15, code lost:
    
        if (r11 == (-1)) goto L524;
     */
    /* JADX WARN: Code restructure failed: missing block: B:523:0x0f17, code lost:
    
        r83 = r83 + r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:524:0x0f19, code lost:
    
        r45 = r1;
        r39 = r6;
        r7 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:525:0x0f1e, code lost:
    
        r74 = r10;
        r24 = r81;
        r15 = r90;
        r12 = r91;
        r6 = r112;
        r9 = r113;
        r14 = r114;
        r13 = r115;
        r10 = r116;
        r11 = r117;
        r8 = r118;
        r1 = r119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:526:0x0f36, code lost:
    
        r81 = r2;
        r2 = r92;
        r3 = r93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:527:0x0f3c, code lost:
    
        r120 = r21;
        r21 = r16;
        r16 = r23;
        r23 = r120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:528:0x0f46, code lost:
    
        r119 = r1;
        r90 = r9;
        r16 = r10;
        r81 = r11;
        r50 = r13;
        r23 = r14;
        r10 = r74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:529:0x0f5c, code lost:
    
        if (r7.startsWith("#") != false) goto L552;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011e, code lost:
    
        r9.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x0f5e, code lost:
    
        r42 = FlutterError(r2, r5, r4);
        r1 = r2 + 1;
        r3 = ColorUtilsCompanion(r7, r6);
        r7 = r122;
        r9 = (androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.Segment) r7.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:531:0x0f76, code lost:
    
        if (r77 != (-1)) goto L533;
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x0f78, code lost:
    
        r75 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:533:0x0f7b, code lost:
    
        if (r53 == false) goto L537;
     */
    /* JADX WARN: Code restructure failed: missing block: B:534:0x0f7d, code lost:
    
        if (r51 != null) goto L537;
     */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x0f7f, code lost:
    
        if (r9 != null) goto L537;
     */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x0f81, code lost:
    
        r9 = new androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.Segment(r3, 0, r75, null, null);
        r7.put(r3, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x0f95, code lost:
    
        if (r39 != null) goto L543;
     */
    /* JADX WARN: Code restructure failed: missing block: B:539:0x0f9b, code lost:
    
        if (r90.isEmpty() != false) goto L543;
     */
    /* JADX WARN: Code restructure failed: missing block: B:540:0x0f9d, code lost:
    
        r13 = false;
        r12 = (androidx.media3.common.DrmInitData.SchemeData[]) r90.values().toArray(new androidx.media3.common.DrmInitData.SchemeData[0]);
        r14 = new androidx.media3.common.DrmInitData(r8, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:541:0x0faf, code lost:
    
        if (r45 != null) goto L544;
     */
    /* JADX WARN: Code restructure failed: missing block: B:542:0x0fb1, code lost:
    
        r12 = ColorUtils(r8, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:543:0x0fb6, code lost:
    
        r13 = false;
        r14 = r39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x0fb9, code lost:
    
        r12 = r45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:545:0x0fbb, code lost:
    
        if (r51 == null) goto L547;
     */
    /* JADX WARN: Code restructure failed: missing block: B:546:0x0fbd, code lost:
    
        r33 = r51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:547:0x0fc0, code lost:
    
        r33 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:548:0x0fc2, code lost:
    
        r119.add(new androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.Segment(r3, r33, r62, r85, r52, r79, r14, r5, r42, r75, r77, r72, r10));
        r87 = r79 + r85;
        r74 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:549:0x0feb, code lost:
    
        if (r77 == (-1)) goto L551;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0128, code lost:
    
        if (r1.startsWith("#EXT-X-SESSION-KEY") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:550:0x0fed, code lost:
    
        r75 = r75 + r77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:551:0x0fef, code lost:
    
        r122 = r7;
        r7 = r8;
        r45 = r12;
        r72 = r13;
        r39 = r14;
        r77 = -1;
        r85 = 0;
        r24 = r81;
        r79 = r87;
        r12 = r91;
        r3 = r93;
        r9 = r113;
        r13 = r115;
        r62 = r13;
        r10 = r116;
        r11 = r117;
        r8 = r118;
        r81 = r1;
        r14 = r6;
        r1 = r119;
        r15 = r90;
        r2 = r92;
        r6 = r112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:552:0x101c, code lost:
    
        r7 = r122;
        r6 = r6;
        r15 = r119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:553:0x1024, code lost:
    
        r14 = r6;
        r122 = r7;
        r7 = r8;
        r74 = r10;
        r1 = r15;
        r24 = r81;
        r15 = r90;
        r12 = r91;
        r6 = r112;
        r9 = r113;
        r13 = r115;
        r10 = r116;
        r11 = r117;
        r8 = r118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:555:0x1044, code lost:
    
        throw new java.util.NoSuchElementException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:556:0x1045, code lost:
    
        r15 = r1;
        r91 = r12;
        r23 = r16;
        r81 = r24;
        r10 = r74;
        r1 = new java.util.HashMap();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x1059, code lost:
    
        if (r8 >= r81.size()) goto L674;
     */
    /* JADX WARN: Code restructure failed: missing block: B:559:0x105b, code lost:
    
        r2 = r81;
        r3 = (androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.RenditionReport) r2.get(r8);
        r4 = r3.ColorUtils;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x012a, code lost:
    
        r4 = FlutterError(r1, ColorUtilsCompanion(r1, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ICustomTabsServiceStub, r12, r10), r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x1067, code lost:
    
        if (r4 != (-1)) goto L562;
     */
    /* JADX WARN: Code restructure failed: missing block: B:561:0x1069, code lost:
    
        r4 = (r63 + ((long) r15.size())) - (r10.isEmpty() ? 1 : 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:562:0x1076, code lost:
    
        r6 = r3.IsEnabledMessage;
     */
    /* JADX WARN: Code restructure failed: missing block: B:563:0x1079, code lost:
    
        if (r6 != (-1)) goto L571;
     */
    /* JADX WARN: Code restructure failed: missing block: B:565:0x107d, code lost:
    
        if (r68 == com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET) goto L571;
     */
    /* JADX WARN: Code restructure failed: missing block: B:567:0x1083, code lost:
    
        if (r10.isEmpty() == false) goto L569;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x1085, code lost:
    
        r74 = ((androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.Segment) com.google.common.collect.Iterables.getLast(r15)).IsEnabledMessageCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x1090, code lost:
    
        r74 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0134, code lost:
    
        if (r4 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:570:0x1092, code lost:
    
        r6 = r74.size() - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x109a, code lost:
    
        r1.put(r3.FlutterError, new androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist.RenditionReport(r3.FlutterError, r4, r6));
        r8 = r8 + 1;
        r81 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x10ac, code lost:
    
        if (r50 == null) goto L576;
     */
    /* JADX WARN: Code restructure failed: missing block: B:575:0x10ae, code lost:
    
        r10.add(r50);
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x10b5, code lost:
    
        if (r58 == 0) goto L579;
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x10b7, code lost:
    
        r44 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x10ba, code lost:
    
        r44 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0136, code lost:
    
        r1 = IsEnabledMessage(r1, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IPostMessageServiceDefault, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x10bc, code lost:
    
        r2 = new androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist(r54, r23, r91, r55, r57, r58, r60, r61, r63, r65, r66, r68, r70, r71, r44, r45, r15, r10, r73, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x10e7, code lost:
    
        androidx.media3.common.util.Util.FlutterError(r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x10ea, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:583:0x10eb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x10ec, code lost:
    
        r22 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:585:0x10ef, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:586:0x10f0, code lost:
    
        r22 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x10f3, code lost:
    
        androidx.media3.common.util.Util.FlutterError(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x10ff, code lost:
    
        throw androidx.media3.common.ParserException.FlutterError("Failed to parse the playlist, could not identify any tags.", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0142, code lost:
    
        if ("SAMPLE-AES-CENC".equals(r1) != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x110f, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014a, code lost:
    
        if ("SAMPLE-AES-CTR".equals(r1) != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014c, code lost:
    
        r1 = com.appsamurai.storyly.exoplayer2.common.C.CENC_TYPE_cbcs;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x014f, code lost:
    
        r1 = com.appsamurai.storyly.exoplayer2.common.C.CENC_TYPE_cenc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0151, code lost:
    
        r23 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0159, code lost:
    
        r7.add(new androidx.media3.common.DrmInitData(r1, r4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0162, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0165, code lost:
    
        r23 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x016b, code lost:
    
        if (r1.startsWith(r3) != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x016d, code lost:
    
        if (r4 != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x016f, code lost:
    
        r26 = r3;
        r4 = r6;
        r27 = r7;
        r39 = r9;
        r37 = r11;
        r36 = r13;
        r38 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017e, code lost:
    
        r8 = r21 | r1.contains("CLOSED-CAPTIONS=NONE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0186, code lost:
    
        if (r4 == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0188, code lost:
    
        r12 = 16384;
        r26 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x018d, code lost:
    
        r26 = r3;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0190, code lost:
    
        r21 = r8;
        r3 = java.lang.Integer.parseInt(IsEnabledMessage(r1, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.WakelockPlusApi, java.util.Collections.emptyMap()));
        r8 = androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IsEnabledMessageCompanion.matcher(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01aa, code lost:
    
        if (r8.find() == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01ac, code lost:
    
        r27 = r7;
        r7 = java.lang.Integer.parseInt((java.lang.String) androidx.media3.common.util.Assertions.FlutterError(r8.group(1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01be, code lost:
    
        r27 = r7;
        r7 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01c1, code lost:
    
        r36 = r13;
        r8 = ColorUtilsCompanion(r1, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ICustomTabsCallback, null, r10);
        r37 = r11;
        r11 = ColorUtilsCompanion(r1, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ITrustedWebActivityCallbackStubProxy, null, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01d2, code lost:
    
        if (r11 == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01d4, code lost:
    
        r11 = androidx.media3.common.util.Util.ColorUtilsCompanion(r11, "x");
        r13 = java.lang.Integer.parseInt(r11[0]);
        r11 = java.lang.Integer.parseInt(r11[1]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01e9, code lost:
    
        if (r13 <= 0) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01eb, code lost:
    
        if (r11 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01ee, code lost:
    
        r38 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01f1, code lost:
    
        r38 = r14;
        r11 = -1;
        r13 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01f5, code lost:
    
        r39 = r9;
        r14 = ColorUtilsCompanion(r1, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ICustomTabsCallbackDefault, null, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01fe, code lost:
    
        if (r14 == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0200, code lost:
    
        r9 = java.lang.Float.parseFloat(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0205, code lost:
    
        r9 = -1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0207, code lost:
    
        r40 = r6;
        r14 = ColorUtilsCompanion(r1, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.INotificationSideChannelStub, null, r10);
        r14 = ColorUtilsCompanion(r1, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IsEnabledMessage, null, r10);
        r14 = ColorUtilsCompanion(r1, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.ITrustedWebActivityCallbackStub, null, r10);
        r14 = ColorUtilsCompanion(r1, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.WakelockPlusApiCompanioncodec2, null, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0228, code lost:
    
        if (r4 == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x022a, code lost:
    
        r1 = androidx.media3.common.util.UriUtil.IsEnabledMessageCompanion(r5, IsEnabledMessage(r1, androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.INotificationSideChannelDefault, r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0239, code lost:
    
        if (r2.IsEnabledMessage() == false) goto L679;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x023f, code lost:
    
        if (r2.IsEnabledMessage() == false) goto L680;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0241, code lost:
    
        r1 = r2.ColorUtilsCompanion;
        r2.ColorUtilsCompanion = null;
        r1 = androidx.media3.common.util.UriUtil.IsEnabledMessageCompanion(r5, ColorUtilsCompanion(r1, r10));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #2 {all -> 0x0034, blocks: (B:6:0x001f, B:8:0x0027, B:10:0x002f, B:19:0x0044, B:21:0x004c), top: B:603:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0053 A[EDGE_INSN: B:613:0x0053->B:23:0x0053 BREAK  A[LOOP:0: B:17:0x0041->B:22:0x0050], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v160 */
    /* JADX WARN: Type inference failed for: r11v161 */
    /* JADX WARN: Type inference failed for: r11v162 */
    @Override // androidx.media3.exoplayer.upstream.ParsingLoadable.Parser
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.media3.exoplayer.hls.playlist.HlsPlaylist IsEnabledMessageCompanion(android.net.Uri r122, java.io.InputStream r123) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 4390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser.IsEnabledMessageCompanion(android.net.Uri, java.io.InputStream):androidx.media3.exoplayer.hls.playlist.HlsPlaylist");
    }

    private static int IsEnabledMessageCompanion(BufferedReader bufferedReader, boolean z, int i) throws IOException {
        while (i != -1 && Character.isWhitespace(i) && (z || !Util.WakelockPlusApiCodec(i))) {
            i = bufferedReader.read();
        }
        return i;
    }

    private static DrmInitData ColorUtils(String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i = 0; i < schemeDataArr.length; i++) {
            DrmInitData.SchemeData schemeData = schemeDataArr[i];
            schemeDataArr2[i] = new DrmInitData.SchemeData(schemeData.uuid, schemeData.licenseServerUrl, schemeData.mimeType, null);
        }
        return new DrmInitData(str, schemeDataArr2);
    }

    private static String FlutterError(long j, String str, String str2) {
        if (str == null) {
            return null;
        }
        return str2 != null ? str2 : Long.toHexString(j);
    }

    private static DrmInitData.SchemeData FlutterError(String str, String str2, Map<String, String> map) throws ParserException {
        String strColorUtilsCompanion = ColorUtilsCompanion(str, IEngagementSignalsCallback, "1", map);
        if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2)) {
            String strIsEnabledMessage = IsEnabledMessage(str, INotificationSideChannelDefault, map);
            return new DrmInitData.SchemeData(C.FlutterError, MimeTypes.VIDEO_MP4, Base64.decode(strIsEnabledMessage.substring(strIsEnabledMessage.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            return new DrmInitData.SchemeData(C.FlutterError, "hls", Util.IsEnabledMessage(str));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strColorUtilsCompanion)) {
            return null;
        }
        String strIsEnabledMessage2 = IsEnabledMessage(str, INotificationSideChannelDefault, map);
        return new DrmInitData.SchemeData(C.IsEnabledMessageCompanion, MimeTypes.VIDEO_MP4, PsshAtomUtil.IsEnabledMessageCompanion(C.IsEnabledMessageCompanion, Base64.decode(strIsEnabledMessage2.substring(strIsEnabledMessage2.indexOf(44)), 0)));
    }

    private static String ColorUtilsCompanion(String str) {
        return ("SAMPLE-AES-CENC".equals(str) || "SAMPLE-AES-CTR".equals(str)) ? com.appsamurai.storyly.exoplayer2.common.C.CENC_TYPE_cenc : com.appsamurai.storyly.exoplayer2.common.C.CENC_TYPE_cbcs;
    }

    private static int IsEnabledMessage(String str, Pattern pattern) throws ParserException {
        return Integer.parseInt(IsEnabledMessage(str, pattern, Collections.emptyMap()));
    }

    private static long FlutterError(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return Long.parseLong((String) Assertions.FlutterError(matcher.group(1)));
        }
        return -1L;
    }

    private static double ColorUtils(String str, Pattern pattern) throws ParserException {
        return Double.parseDouble(IsEnabledMessage(str, pattern, Collections.emptyMap()));
    }

    private static String ColorUtilsCompanion(String str, Pattern pattern, Map<String, String> map) {
        return ColorUtilsCompanion(str, pattern, null, map);
    }

    private static String ColorUtilsCompanion(String str, Pattern pattern, String str2, Map<String, String> map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = (String) Assertions.FlutterError(matcher.group(1));
        }
        return (map.isEmpty() || str2 == null) ? str2 : ColorUtilsCompanion(str2, map);
    }

    private static double IsEnabledMessageCompanion(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return Double.parseDouble((String) Assertions.FlutterError(matcher.group(1)));
        }
        return -9.223372036854776E18d;
    }

    private static String ColorUtilsCompanion(String str, Map<String, String> map) {
        Matcher matcher = ITrustedWebActivityServiceStub.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    private static boolean ColorUtilsCompanion(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    static class LineIterator {
        private final BufferedReader ColorUtils;
        String ColorUtilsCompanion;
        private final Queue<String> IsEnabledMessage;

        public LineIterator(Queue<String> queue, BufferedReader bufferedReader) {
            this.IsEnabledMessage = queue;
            this.ColorUtils = bufferedReader;
        }

        @EnsuresNonNullIf
        public final boolean IsEnabledMessage() throws IOException {
            String strTrim;
            if (this.ColorUtilsCompanion != null) {
                return true;
            }
            if (!this.IsEnabledMessage.isEmpty()) {
                this.ColorUtilsCompanion = (String) Assertions.FlutterError(this.IsEnabledMessage.poll());
                return true;
            }
            do {
                String line = this.ColorUtils.readLine();
                this.ColorUtilsCompanion = line;
                if (line == null) {
                    return false;
                }
                strTrim = line.trim();
                this.ColorUtilsCompanion = strTrim;
            } while (strTrim.isEmpty());
            return true;
        }
    }

    private static String IsEnabledMessage(String str, Pattern pattern, Map<String, String> map) throws ParserException {
        String strColorUtilsCompanion = ColorUtilsCompanion(str, pattern, null, map);
        if (strColorUtilsCompanion != null) {
            return strColorUtilsCompanion;
        }
        StringBuilder sb = new StringBuilder("Couldn't match ");
        sb.append(pattern.pattern());
        sb.append(" in ");
        sb.append(str);
        throw ParserException.FlutterError(sb.toString(), null);
    }
}
