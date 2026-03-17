package androidx.media3.extractor.mkv;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.TrueHdSampleRechunker;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.tagmanager.ModuleDescriptor;
import com.google.firebase.FirebaseError;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public class MatroskaExtractor implements Extractor {
    static final Map<String, Integer> ColorUtilsCompanion;
    long ArtificialStackFrames;
    private boolean AudioAttributesCompatParcelizer;
    private final ParsableByteArray AudioAttributesImplApi21Parcelizer;
    private long AudioAttributesImplApi26Parcelizer;
    LongArray CoroutineDebuggingKt;
    int FlutterError;
    Track ICustomTabsCallback;
    long ICustomTabsCallbackDefault;
    final ParsableByteArray ICustomTabsCallbackStub;
    long ICustomTabsCallbackStubProxy;
    ExtractorOutput ICustomTabsCallback_Parcel;
    int ICustomTabsService;
    long ICustomTabsServiceDefault;
    final ParsableByteArray ICustomTabsServiceStub;
    long ICustomTabsServiceStubProxy;
    long ICustomTabsService_Parcel;
    boolean IEngagementSignalsCallback;
    long IEngagementSignalsCallbackDefault;
    final VarintReader IEngagementSignalsCallbackStub;
    final SparseArray<Track> IEngagementSignalsCallbackStubProxy;
    boolean IEngagementSignalsCallback_Parcel;
    private int INotificationSideChannel;
    private int INotificationSideChannelDefault;
    private boolean INotificationSideChannelStub;
    private byte INotificationSideChannelStubProxy;
    private int INotificationSideChannel_Parcel;
    final ParsableByteArray IPostMessageService;
    long IPostMessageServiceDefault;
    private final ParsableByteArray ITrustedWebActivityCallback;
    private final ParsableByteArray ITrustedWebActivityCallbackStub;
    private boolean ITrustedWebActivityCallbackStubProxy;
    private final ParsableByteArray ITrustedWebActivityCallback_Parcel;
    private ByteBuffer ITrustedWebActivityService;
    private final ParsableByteArray ITrustedWebActivityServiceDefault;
    private final EbmlReader ITrustedWebActivityServiceStub;
    private int ITrustedWebActivityServiceStubProxy;
    private final boolean ITrustedWebActivityService_Parcel;
    private final boolean IconCompatParcelizer;
    long IsEnabledMessage;
    private final ParsableByteArray MediaBrowserCompat;
    private final SubtitleParser.Factory MediaBrowserCompatApi21Impl;
    private final ParsableByteArray MediaBrowserCompatCallbackHandler;
    int Messages_gKt;
    private boolean RemoteActionCompatParcelizer;
    int ToggleMessage;
    boolean ToggleMessageCompanion;
    long WakelockPlusApi;
    int[] WakelockPlusApiCodec;
    int WakelockPlusApiCompanion;
    int WakelockPlusApiCompanionExternalSyntheticLambda0;
    int WakelockPlusApiCompanionExternalSyntheticLambda1;
    int WakelockPlusApiCompanioncodec2;
    LongArray _BOUNDARY;
    long _CREATION;
    private boolean read;
    private boolean write;

    @Deprecated
    public static final ExtractorsFactory ColorUtils = new ExtractorsFactory() { // from class: androidx.media3.extractor.mkv.MatroskaExtractor$$ExternalSyntheticLambda0
        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ ExtractorsFactory ColorUtils(SubtitleParser.Factory factory) {
            return ExtractorsFactory.CC.ColorUtilsCompanion(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ ExtractorsFactory FlutterError(boolean z) {
            return ExtractorsFactory.CC.ColorUtils(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ Extractor[] FlutterError(Uri uri, Map map) {
            return ExtractorsFactory.CC.IsEnabledMessageCompanion(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] ColorUtils() {
            return MatroskaExtractor.FlutterError();
        }
    };
    private static final byte[] IPostMessageServiceStub = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    static final byte[] IsEnabledMessageCompanion = Util.IsEnabledMessage("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] IPostMessageService_Parcel = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final byte[] ITrustedWebActivityCallbackDefault = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
    private static final UUID IPostMessageServiceStubProxy = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    protected static int ColorUtils(int i) {
        switch (i) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case ModuleDescriptor.MODULE_VERSION /* 215 */:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21938:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
            case FirebaseError.ERROR_WEAK_PASSWORD /* 17026 */:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    protected static boolean IsEnabledMessageCompanion(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static /* synthetic */ Extractor[] IsEnabledMessageCompanion(SubtitleParser.Factory factory) {
        return new Extractor[]{new MatroskaExtractor(factory)};
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        ColorUtilsCompanion = Collections.unmodifiableMap(map);
    }

    static /* synthetic */ Extractor[] FlutterError() {
        return new Extractor[]{new MatroskaExtractor(SubtitleParser.Factory.ColorUtilsCompanion, 2)};
    }

    @Deprecated
    public MatroskaExtractor() {
        this(new DefaultEbmlReader(), 2, SubtitleParser.Factory.ColorUtilsCompanion);
    }

    private MatroskaExtractor(SubtitleParser.Factory factory) {
        this(new DefaultEbmlReader(), 0, factory);
    }

    public MatroskaExtractor(SubtitleParser.Factory factory, int i) {
        this(new DefaultEbmlReader(), i, factory);
    }

    private MatroskaExtractor(EbmlReader ebmlReader, int i, SubtitleParser.Factory factory) {
        this.ICustomTabsService_Parcel = -1L;
        this.IPostMessageServiceDefault = C.TIME_UNSET;
        this.ICustomTabsServiceDefault = C.TIME_UNSET;
        this.ICustomTabsCallbackStubProxy = C.TIME_UNSET;
        this._CREATION = -1L;
        this.AudioAttributesImplApi26Parcelizer = -1L;
        this.ICustomTabsCallbackDefault = C.TIME_UNSET;
        this.ITrustedWebActivityServiceStub = ebmlReader;
        ebmlReader.IsEnabledMessageCompanion(new InnerEbmlProcessor(this, 0 == true ? 1 : 0));
        this.MediaBrowserCompatApi21Impl = factory;
        this.IconCompatParcelizer = (i & 1) == 0;
        this.ITrustedWebActivityService_Parcel = (i & 2) == 0;
        this.IEngagementSignalsCallbackStub = new VarintReader();
        this.IEngagementSignalsCallbackStubProxy = new SparseArray<>();
        this.ICustomTabsCallbackStub = new ParsableByteArray(4);
        this.MediaBrowserCompat = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.ICustomTabsServiceStub = new ParsableByteArray(4);
        this.ITrustedWebActivityCallbackStub = new ParsableByteArray(NalUnitUtil.ColorUtils);
        this.ITrustedWebActivityCallback_Parcel = new ParsableByteArray(4);
        this.AudioAttributesImplApi21Parcelizer = new ParsableByteArray();
        this.MediaBrowserCompatCallbackHandler = new ParsableByteArray();
        this.ITrustedWebActivityCallback = new ParsableByteArray(8);
        this.ITrustedWebActivityServiceDefault = new ParsableByteArray();
        this.IPostMessageService = new ParsableByteArray();
        this.WakelockPlusApiCodec = new int[1];
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        Sniffer sniffer = new Sniffer();
        long jColorUtils = extractorInput.ColorUtils();
        long j = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        if (jColorUtils != -1 && jColorUtils <= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) {
            j = jColorUtils;
        }
        int i = (int) j;
        extractorInput.IsEnabledMessageCompanion(sniffer.IsEnabledMessage.IsEnabledMessage, 0, 4);
        sniffer.ColorUtils = 4;
        for (long jICustomTabsCallbackDefault = sniffer.IsEnabledMessage.ICustomTabsCallbackDefault(); jICustomTabsCallbackDefault != 440786851; jICustomTabsCallbackDefault = ((jICustomTabsCallbackDefault << 8) & (-256)) | ((long) (sniffer.IsEnabledMessage.IsEnabledMessage[0] & 255))) {
            int i2 = sniffer.ColorUtils + 1;
            sniffer.ColorUtils = i2;
            if (i2 == i) {
                return false;
            }
            extractorInput.IsEnabledMessageCompanion(sniffer.IsEnabledMessage.IsEnabledMessage, 0, 1);
        }
        long jFlutterError = sniffer.FlutterError(extractorInput);
        long j2 = sniffer.ColorUtils;
        if (jFlutterError == Long.MIN_VALUE) {
            return false;
        }
        if (jColorUtils != -1 && j2 + jFlutterError >= jColorUtils) {
            return false;
        }
        while (true) {
            long j3 = sniffer.ColorUtils;
            long j4 = j2 + jFlutterError;
            if (j3 >= j4) {
                return j3 == j4;
            }
            if (sniffer.FlutterError(extractorInput) == Long.MIN_VALUE) {
                return false;
            }
            long jFlutterError2 = sniffer.FlutterError(extractorInput);
            if (jFlutterError2 < 0 || jFlutterError2 > 2147483647L) {
                break;
            }
            if (jFlutterError2 != 0) {
                int i3 = (int) jFlutterError2;
                extractorInput.IsEnabledMessage(i3);
                sniffer.ColorUtils += i3;
            }
        }
        return false;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.ICustomTabsCallback_Parcel = extractorOutput;
        if (this.ITrustedWebActivityService_Parcel) {
            extractorOutput = new SubtitleTranscodingExtractorOutput(extractorOutput, this.MediaBrowserCompatApi21Impl);
        }
        this.ICustomTabsCallback_Parcel = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        this.ICustomTabsCallbackDefault = C.TIME_UNSET;
        this.WakelockPlusApiCompanioncodec2 = 0;
        this.ITrustedWebActivityServiceStub.IsEnabledMessageCompanion();
        VarintReader varintReader = this.IEngagementSignalsCallbackStub;
        varintReader.IsEnabledMessage = 0;
        varintReader.IsEnabledMessageCompanion = 0;
        ToggleMessageCompanion();
        for (int i = 0; i < this.IEngagementSignalsCallbackStubProxy.size(); i++) {
            TrueHdSampleRechunker trueHdSampleRechunker = this.IEngagementSignalsCallbackStubProxy.valueAt(i).INotificationSideChannelDefault;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.FlutterError = false;
                trueHdSampleRechunker.IsEnabledMessageCompanion = 0;
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        this.ITrustedWebActivityCallbackStubProxy = false;
        boolean zIsEnabledMessage = true;
        while (zIsEnabledMessage && !this.ITrustedWebActivityCallbackStubProxy) {
            zIsEnabledMessage = this.ITrustedWebActivityServiceStub.IsEnabledMessage(extractorInput);
            if (zIsEnabledMessage) {
                long jColorUtilsCompanion = extractorInput.ColorUtilsCompanion();
                if (this.AudioAttributesCompatParcelizer) {
                    this.AudioAttributesImplApi26Parcelizer = jColorUtilsCompanion;
                    positionHolder.ColorUtils = this._CREATION;
                    this.AudioAttributesCompatParcelizer = false;
                } else if (this.IEngagementSignalsCallback_Parcel) {
                    long j = this.AudioAttributesImplApi26Parcelizer;
                    if (j != -1) {
                        positionHolder.ColorUtils = j;
                        this.AudioAttributesImplApi26Parcelizer = -1L;
                    }
                } else {
                    continue;
                }
                return 1;
            }
        }
        if (zIsEnabledMessage) {
            return 0;
        }
        for (int i = 0; i < this.IEngagementSignalsCallbackStubProxy.size(); i++) {
            Track trackValueAt = this.IEngagementSignalsCallbackStubProxy.valueAt(i);
            Track.ColorUtils(trackValueAt);
            TrueHdSampleRechunker trueHdSampleRechunker = trackValueAt.INotificationSideChannelDefault;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.FlutterError(trackValueAt.IPostMessageService, trackValueAt.ToggleMessage);
            }
        }
        return -1;
    }

    protected final void ColorUtils(int i, long j, long j2) throws ParserException {
        Assertions.IsEnabledMessageCompanion(this.ICustomTabsCallback_Parcel);
        if (i == 160) {
            this.ToggleMessageCompanion = false;
            this.WakelockPlusApi = 0L;
            return;
        }
        if (i == 174) {
            this.ICustomTabsCallback = new Track();
            return;
        }
        if (i == 187) {
            this.IEngagementSignalsCallback = false;
            return;
        }
        if (i == 19899) {
            this.ICustomTabsService = -1;
            this.IEngagementSignalsCallbackDefault = -1L;
            return;
        }
        if (i == 20533) {
            IsEnabledMessage(i);
            this.ICustomTabsCallback.ICustomTabsCallback = true;
            return;
        }
        if (i == 21968) {
            IsEnabledMessage(i);
            this.ICustomTabsCallback._BOUNDARY = true;
            return;
        }
        if (i == 408125543) {
            long j3 = this.ICustomTabsService_Parcel;
            if (j3 != -1 && j3 != j) {
                throw ParserException.ColorUtils("Multiple Segment elements not supported", null);
            }
            this.ICustomTabsService_Parcel = j;
            this.ICustomTabsServiceStubProxy = j2;
            return;
        }
        if (i != 475249515) {
            if (i != 524531317 || this.IEngagementSignalsCallback_Parcel) {
                return;
            }
            if (this.IconCompatParcelizer && this._CREATION != -1) {
                this.AudioAttributesCompatParcelizer = true;
                return;
            } else {
                this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion(new SeekMap.Unseekable(this.ICustomTabsCallbackStubProxy));
                this.IEngagementSignalsCallback_Parcel = true;
                return;
            }
        }
        this.CoroutineDebuggingKt = new LongArray();
        this._BOUNDARY = new LongArray();
    }

    @EnsuresNonNull
    void IsEnabledMessage(int i) throws ParserException {
        if (this.ICustomTabsCallback != null) {
            return;
        }
        StringBuilder sb = new StringBuilder("Element ");
        sb.append(i);
        sb.append(" must be in a TrackEntry");
        throw ParserException.ColorUtils(sb.toString(), null);
    }

    @EnsuresNonNull
    void ColorUtilsCompanion(int i) throws ParserException {
        if (this.CoroutineDebuggingKt == null || this._BOUNDARY == null) {
            StringBuilder sb = new StringBuilder("Element ");
            sb.append(i);
            sb.append(" must be in a Cues");
            throw ParserException.ColorUtils(sb.toString(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e9 A[EDGE_INSN: B:68:0x00e9->B:57:0x00e9 BREAK  A[LOOP:0: B:45:0x00c6->B:56:0x00e6], SYNTHETIC] */
    @org.checkerframework.checker.nullness.qual.RequiresNonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void ColorUtilsCompanion(androidx.media3.extractor.mkv.MatroskaExtractor.Track r17, long r18, int r20, int r21, int r22) {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.mkv.MatroskaExtractor.ColorUtilsCompanion(androidx.media3.extractor.mkv.MatroskaExtractor$Track, long, int, int, int):void");
    }

    @RequiresNonNull
    int IsEnabledMessageCompanion(ExtractorInput extractorInput, Track track, int i, boolean z) throws IOException {
        int i2;
        if ("S_TEXT/UTF8".equals(track.ColorUtilsCompanion)) {
            IsEnabledMessageCompanion(extractorInput, IPostMessageServiceStub, i);
            int i3 = this.INotificationSideChannel;
            ToggleMessageCompanion();
            return i3;
        }
        if ("S_TEXT/ASS".equals(track.ColorUtilsCompanion)) {
            IsEnabledMessageCompanion(extractorInput, IPostMessageService_Parcel, i);
            int i4 = this.INotificationSideChannel;
            ToggleMessageCompanion();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(track.ColorUtilsCompanion)) {
            IsEnabledMessageCompanion(extractorInput, ITrustedWebActivityCallbackDefault, i);
            int i5 = this.INotificationSideChannel;
            ToggleMessageCompanion();
            return i5;
        }
        TrackOutput trackOutput = track.IPostMessageService;
        if (!this.RemoteActionCompatParcelizer) {
            if (track.ICustomTabsCallback) {
                this.Messages_gKt &= -1073741825;
                if (!this.write) {
                    extractorInput.IsEnabledMessage(this.ICustomTabsCallbackStub.IsEnabledMessage, 0, 1);
                    this.INotificationSideChannelDefault++;
                    if ((this.ICustomTabsCallbackStub.IsEnabledMessage[0] & 128) == 128) {
                        throw ParserException.ColorUtils("Extension bit is set in signal byte", null);
                    }
                    this.INotificationSideChannelStubProxy = this.ICustomTabsCallbackStub.IsEnabledMessage[0];
                    this.write = true;
                }
                byte b = this.INotificationSideChannelStubProxy;
                if ((b & 1) == 1) {
                    boolean z2 = (b & 2) == 2;
                    this.Messages_gKt |= 1073741824;
                    if (!this.INotificationSideChannelStub) {
                        extractorInput.IsEnabledMessage(this.ITrustedWebActivityCallback.IsEnabledMessage, 0, 8);
                        this.INotificationSideChannelDefault += 8;
                        this.INotificationSideChannelStub = true;
                        this.ICustomTabsCallbackStub.IsEnabledMessage[0] = (byte) ((z2 ? 128 : 0) | 8);
                        ParsableByteArray parsableByteArray = this.ICustomTabsCallbackStub;
                        Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
                        parsableByteArray.ColorUtils = 0;
                        trackOutput.IsEnabledMessage(this.ICustomTabsCallbackStub, 1, 1);
                        this.INotificationSideChannel++;
                        ParsableByteArray parsableByteArray2 = this.ITrustedWebActivityCallback;
                        Assertions.ColorUtilsCompanion(parsableByteArray2.ColorUtilsCompanion >= 0);
                        parsableByteArray2.ColorUtils = 0;
                        trackOutput.IsEnabledMessage(this.ITrustedWebActivityCallback, 8, 1);
                        this.INotificationSideChannel += 8;
                    }
                    if (z2) {
                        if (!this.read) {
                            extractorInput.IsEnabledMessage(this.ICustomTabsCallbackStub.IsEnabledMessage, 0, 1);
                            this.INotificationSideChannelDefault++;
                            ParsableByteArray parsableByteArray3 = this.ICustomTabsCallbackStub;
                            Assertions.ColorUtilsCompanion(parsableByteArray3.ColorUtilsCompanion >= 0);
                            parsableByteArray3.ColorUtils = 0;
                            ParsableByteArray parsableByteArray4 = this.ICustomTabsCallbackStub;
                            byte[] bArr = parsableByteArray4.IsEnabledMessage;
                            int i6 = parsableByteArray4.ColorUtils;
                            parsableByteArray4.ColorUtils = i6 + 1;
                            this.INotificationSideChannel_Parcel = bArr[i6] & 255;
                            this.read = true;
                        }
                        int i7 = this.INotificationSideChannel_Parcel * 4;
                        this.ICustomTabsCallbackStub.ColorUtilsCompanion(i7);
                        extractorInput.IsEnabledMessage(this.ICustomTabsCallbackStub.IsEnabledMessage, 0, i7);
                        this.INotificationSideChannelDefault += i7;
                        short s = (short) ((this.INotificationSideChannel_Parcel / 2) + 1);
                        int i8 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.ITrustedWebActivityService;
                        if (byteBuffer == null || byteBuffer.capacity() < i8) {
                            this.ITrustedWebActivityService = ByteBuffer.allocate(i8);
                        }
                        this.ITrustedWebActivityService.position(0);
                        this.ITrustedWebActivityService.putShort(s);
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            i2 = this.INotificationSideChannel_Parcel;
                            if (i9 >= i2) {
                                break;
                            }
                            int i_BOUNDARY = this.ICustomTabsCallbackStub._BOUNDARY();
                            if (i9 % 2 == 0) {
                                this.ITrustedWebActivityService.putShort((short) (i_BOUNDARY - i10));
                            } else {
                                this.ITrustedWebActivityService.putInt(i_BOUNDARY - i10);
                            }
                            i9++;
                            i10 = i_BOUNDARY;
                        }
                        int i11 = (i - this.INotificationSideChannelDefault) - i10;
                        if (i2 % 2 == 1) {
                            this.ITrustedWebActivityService.putInt(i11);
                        } else {
                            this.ITrustedWebActivityService.putShort((short) i11);
                            this.ITrustedWebActivityService.putInt(0);
                        }
                        ParsableByteArray parsableByteArray5 = this.ITrustedWebActivityServiceDefault;
                        parsableByteArray5.IsEnabledMessage = this.ITrustedWebActivityService.array();
                        parsableByteArray5.ColorUtilsCompanion = i8;
                        parsableByteArray5.ColorUtils = 0;
                        trackOutput.IsEnabledMessage(this.ITrustedWebActivityServiceDefault, i8, 1);
                        this.INotificationSideChannel += i8;
                    }
                }
            } else if (track.ITrustedWebActivityService != null) {
                ParsableByteArray parsableByteArray6 = this.AudioAttributesImplApi21Parcelizer;
                byte[] bArr2 = track.ITrustedWebActivityService;
                int length = track.ITrustedWebActivityService.length;
                parsableByteArray6.IsEnabledMessage = bArr2;
                parsableByteArray6.ColorUtilsCompanion = length;
                parsableByteArray6.ColorUtils = 0;
            }
            if (Track.IsEnabledMessage(track, z)) {
                this.Messages_gKt |= 268435456;
                this.IPostMessageService.ColorUtilsCompanion(0);
                int i12 = (this.AudioAttributesImplApi21Parcelizer.ColorUtilsCompanion + i) - this.INotificationSideChannelDefault;
                this.ICustomTabsCallbackStub.ColorUtilsCompanion(4);
                this.ICustomTabsCallbackStub.IsEnabledMessage[0] = (byte) ((i12 >> 24) & 255);
                this.ICustomTabsCallbackStub.IsEnabledMessage[1] = (byte) ((i12 >> 16) & 255);
                this.ICustomTabsCallbackStub.IsEnabledMessage[2] = (byte) ((i12 >> 8) & 255);
                this.ICustomTabsCallbackStub.IsEnabledMessage[3] = (byte) (i12 & 255);
                trackOutput.IsEnabledMessage(this.ICustomTabsCallbackStub, 4, 2);
                this.INotificationSideChannel += 4;
            }
            this.RemoteActionCompatParcelizer = true;
        }
        int i13 = i + this.AudioAttributesImplApi21Parcelizer.ColorUtilsCompanion;
        if (!"V_MPEG4/ISO/AVC".equals(track.ColorUtilsCompanion) && !"V_MPEGH/ISO/HEVC".equals(track.ColorUtilsCompanion)) {
            if (track.INotificationSideChannelDefault != null) {
                Assertions.FlutterError(this.AudioAttributesImplApi21Parcelizer.ColorUtilsCompanion == 0);
                track.INotificationSideChannelDefault.ColorUtilsCompanion(extractorInput);
            }
            while (true) {
                int i14 = this.INotificationSideChannelDefault;
                if (i14 >= i13) {
                    break;
                }
                int iIsEnabledMessage = IsEnabledMessage(extractorInput, trackOutput, i13 - i14);
                this.INotificationSideChannelDefault += iIsEnabledMessage;
                this.INotificationSideChannel += iIsEnabledMessage;
            }
        } else {
            byte[] bArr3 = this.ITrustedWebActivityCallback_Parcel.IsEnabledMessage;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i15 = track.ICustomTabsServiceStubProxy;
            int i16 = track.ICustomTabsServiceStubProxy;
            while (this.INotificationSideChannelDefault < i13) {
                int i17 = this.ITrustedWebActivityServiceStubProxy;
                if (i17 == 0) {
                    int i18 = 4 - i16;
                    ParsableByteArray parsableByteArray7 = this.AudioAttributesImplApi21Parcelizer;
                    int iMin = Math.min(i15, parsableByteArray7.ColorUtilsCompanion - parsableByteArray7.ColorUtils);
                    extractorInput.IsEnabledMessage(bArr3, i18 + iMin, i15 - iMin);
                    if (iMin > 0) {
                        this.AudioAttributesImplApi21Parcelizer.IsEnabledMessageCompanion(bArr3, i18, iMin);
                    }
                    this.INotificationSideChannelDefault += i15;
                    ParsableByteArray parsableByteArray8 = this.ITrustedWebActivityCallback_Parcel;
                    Assertions.ColorUtilsCompanion(parsableByteArray8.ColorUtilsCompanion >= 0);
                    parsableByteArray8.ColorUtils = 0;
                    this.ITrustedWebActivityServiceStubProxy = this.ITrustedWebActivityCallback_Parcel._BOUNDARY();
                    ParsableByteArray parsableByteArray9 = this.ITrustedWebActivityCallbackStub;
                    Assertions.ColorUtilsCompanion(parsableByteArray9.ColorUtilsCompanion >= 0);
                    parsableByteArray9.ColorUtils = 0;
                    trackOutput.FlutterError(this.ITrustedWebActivityCallbackStub, 4);
                    this.INotificationSideChannel += 4;
                } else {
                    int iIsEnabledMessage2 = IsEnabledMessage(extractorInput, trackOutput, i17);
                    this.INotificationSideChannelDefault += iIsEnabledMessage2;
                    this.INotificationSideChannel += iIsEnabledMessage2;
                    this.ITrustedWebActivityServiceStubProxy -= iIsEnabledMessage2;
                }
            }
        }
        if ("A_VORBIS".equals(track.ColorUtilsCompanion)) {
            ParsableByteArray parsableByteArray10 = this.MediaBrowserCompat;
            Assertions.ColorUtilsCompanion(parsableByteArray10.ColorUtilsCompanion >= 0);
            parsableByteArray10.ColorUtils = 0;
            trackOutput.FlutterError(this.MediaBrowserCompat, 4);
            this.INotificationSideChannel += 4;
        }
        int i19 = this.INotificationSideChannel;
        ToggleMessageCompanion();
        return i19;
    }

    private void ToggleMessageCompanion() {
        this.INotificationSideChannelDefault = 0;
        this.INotificationSideChannel = 0;
        this.ITrustedWebActivityServiceStubProxy = 0;
        this.RemoteActionCompatParcelizer = false;
        this.write = false;
        this.read = false;
        this.INotificationSideChannel_Parcel = 0;
        this.INotificationSideChannelStubProxy = (byte) 0;
        this.INotificationSideChannelStub = false;
        this.AudioAttributesImplApi21Parcelizer.ColorUtilsCompanion(0);
    }

    private void IsEnabledMessageCompanion(ExtractorInput extractorInput, byte[] bArr, int i) throws IOException {
        int length = bArr.length + i;
        boolean z = false;
        if (this.MediaBrowserCompatCallbackHandler.IsEnabledMessage.length < length) {
            ParsableByteArray parsableByteArray = this.MediaBrowserCompatCallbackHandler;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i);
            int length2 = bArrCopyOf.length;
            parsableByteArray.IsEnabledMessage = bArrCopyOf;
            parsableByteArray.ColorUtilsCompanion = length2;
            parsableByteArray.ColorUtils = 0;
        } else {
            System.arraycopy(bArr, 0, this.MediaBrowserCompatCallbackHandler.IsEnabledMessage, 0, bArr.length);
        }
        extractorInput.IsEnabledMessage(this.MediaBrowserCompatCallbackHandler.IsEnabledMessage, bArr.length, i);
        ParsableByteArray parsableByteArray2 = this.MediaBrowserCompatCallbackHandler;
        Assertions.ColorUtilsCompanion(parsableByteArray2.ColorUtilsCompanion >= 0);
        parsableByteArray2.ColorUtils = 0;
        ParsableByteArray parsableByteArray3 = this.MediaBrowserCompatCallbackHandler;
        if (length >= 0 && length <= parsableByteArray3.IsEnabledMessage.length) {
            z = true;
        }
        Assertions.ColorUtilsCompanion(z);
        parsableByteArray3.ColorUtilsCompanion = length;
    }

    private static byte[] ColorUtils(long j, String str, long j2) {
        Assertions.ColorUtilsCompanion(j != C.TIME_UNSET);
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) i) * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) i2) * 60000000);
        int i3 = (int) (j4 / 1000000);
        return Util.IsEnabledMessage(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2))));
    }

    final class InnerEbmlProcessor implements EbmlProcessor {
        private InnerEbmlProcessor() {
        }

        /* synthetic */ InnerEbmlProcessor(MatroskaExtractor matroskaExtractor, byte b) {
            this();
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public final int FlutterError(int i) {
            return MatroskaExtractor.ColorUtils(i);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public final boolean ColorUtils(int i) {
            return MatroskaExtractor.IsEnabledMessageCompanion(i);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public final void ColorUtils(int i, long j, long j2) throws ParserException {
            MatroskaExtractor.this.ColorUtils(i, j, j2);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public final void ColorUtilsCompanion(int i, long j) throws ParserException {
            MatroskaExtractor matroskaExtractor = MatroskaExtractor.this;
            if (i == 20529) {
                if (j == 0) {
                    return;
                }
                StringBuilder sb = new StringBuilder("ContentEncodingOrder ");
                sb.append(j);
                sb.append(" not supported");
                throw ParserException.ColorUtils(sb.toString(), null);
            }
            if (i == 20530) {
                if (j == 1) {
                    return;
                }
                StringBuilder sb2 = new StringBuilder("ContentEncodingScope ");
                sb2.append(j);
                sb2.append(" not supported");
                throw ParserException.ColorUtils(sb2.toString(), null);
            }
            switch (i) {
                case 131:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityServiceStubProxy = (int) j;
                    return;
                case 136:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.CoroutineDebuggingKt = j == 1;
                    return;
                case 155:
                    long j2 = matroskaExtractor.IPostMessageServiceDefault;
                    if (j2 != C.TIME_UNSET) {
                        matroskaExtractor.IsEnabledMessage = Util.ColorUtils(j, j2, 1000L);
                        return;
                    }
                    throw ParserException.ColorUtils("Can't scale timecode prior to timecodeScale being set.", null);
                case 159:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.ColorUtils = (int) j;
                    return;
                case 176:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.RemoteActionCompatParcelizer = (int) j;
                    return;
                case 179:
                    matroskaExtractor.ColorUtilsCompanion(i);
                    LongArray longArray = matroskaExtractor.CoroutineDebuggingKt;
                    long j3 = matroskaExtractor.IPostMessageServiceDefault;
                    if (j3 != C.TIME_UNSET) {
                        longArray.ColorUtilsCompanion(Util.ColorUtils(j, j3, 1000L));
                        return;
                    }
                    throw ParserException.ColorUtils("Can't scale timecode prior to timecodeScale being set.", null);
                case 186:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.ICustomTabsCallbackStubProxy = (int) j;
                    return;
                case ModuleDescriptor.MODULE_VERSION /* 215 */:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.ICustomTabsService_Parcel = (int) j;
                    return;
                case 231:
                    long j4 = matroskaExtractor.IPostMessageServiceDefault;
                    if (j4 != C.TIME_UNSET) {
                        matroskaExtractor.ICustomTabsCallbackDefault = Util.ColorUtils(j, j4, 1000L);
                        return;
                    }
                    throw ParserException.ColorUtils("Can't scale timecode prior to timecodeScale being set.", null);
                case 238:
                    matroskaExtractor.FlutterError = (int) j;
                    return;
                case 241:
                    if (matroskaExtractor.IEngagementSignalsCallback) {
                        return;
                    }
                    matroskaExtractor.ColorUtilsCompanion(i);
                    matroskaExtractor._BOUNDARY.ColorUtilsCompanion(j);
                    matroskaExtractor.IEngagementSignalsCallback = true;
                    return;
                case 251:
                    matroskaExtractor.ToggleMessageCompanion = true;
                    return;
                case 16871:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.INotificationSideChannelStub = (int) j;
                    return;
                case 16980:
                    if (j == 3) {
                        return;
                    }
                    StringBuilder sb3 = new StringBuilder("ContentCompAlgo ");
                    sb3.append(j);
                    sb3.append(" not supported");
                    throw ParserException.ColorUtils(sb3.toString(), null);
                case 17029:
                    if (j < 1 || j > 2) {
                        StringBuilder sb4 = new StringBuilder("DocTypeReadVersion ");
                        sb4.append(j);
                        sb4.append(" not supported");
                        throw ParserException.ColorUtils(sb4.toString(), null);
                    }
                    return;
                case 17143:
                    if (j == 1) {
                        return;
                    }
                    StringBuilder sb5 = new StringBuilder("EBMLReadVersion ");
                    sb5.append(j);
                    sb5.append(" not supported");
                    throw ParserException.ColorUtils(sb5.toString(), null);
                case 18401:
                    if (j == 5) {
                        return;
                    }
                    StringBuilder sb6 = new StringBuilder("ContentEncAlgo ");
                    sb6.append(j);
                    sb6.append(" not supported");
                    throw ParserException.ColorUtils(sb6.toString(), null);
                case 18408:
                    if (j == 1) {
                        return;
                    }
                    StringBuilder sb7 = new StringBuilder("AESSettingsCipherMode ");
                    sb7.append(j);
                    sb7.append(" not supported");
                    throw ParserException.ColorUtils(sb7.toString(), null);
                case 21420:
                    matroskaExtractor.IEngagementSignalsCallbackDefault = j + matroskaExtractor.ICustomTabsService_Parcel;
                    return;
                case 21432:
                    int i2 = (int) j;
                    matroskaExtractor.IsEnabledMessage(i);
                    if (i2 == 0) {
                        matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityService_Parcel = 0;
                        return;
                    }
                    if (i2 == 1) {
                        matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityService_Parcel = 2;
                        return;
                    } else if (i2 == 3) {
                        matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityService_Parcel = 1;
                        return;
                    } else {
                        if (i2 == 15) {
                            matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityService_Parcel = 3;
                            return;
                        }
                        return;
                    }
                case 21680:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda1 = (int) j;
                    return;
                case 21682:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.WakelockPlusApiCompanioncodec2 = (int) j;
                    return;
                case 21690:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.WakelockPlusApiCodec = (int) j;
                    return;
                case 21930:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.ICustomTabsCallbackDefault = j == 1;
                    return;
                case 21938:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback._BOUNDARY = true;
                    matroskaExtractor.ICustomTabsCallback.FlutterError = (int) j;
                    return;
                case 21998:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.ICustomTabsCallbackStub = (int) j;
                    return;
                case 22186:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.IsEnabledMessageCompanion = j;
                    return;
                case 22203:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityCallbackStub = j;
                    return;
                case 25188:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.IsEnabledMessage = (int) j;
                    return;
                case 30114:
                    matroskaExtractor.WakelockPlusApi = j;
                    return;
                case 30321:
                    matroskaExtractor.IsEnabledMessage(i);
                    int i3 = (int) j;
                    if (i3 == 0) {
                        matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityCallback_Parcel = 0;
                        return;
                    }
                    if (i3 == 1) {
                        matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityCallback_Parcel = 1;
                        return;
                    } else if (i3 == 2) {
                        matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityCallback_Parcel = 2;
                        return;
                    } else {
                        if (i3 == 3) {
                            matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityCallback_Parcel = 3;
                            return;
                        }
                        return;
                    }
                case 2352003:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.ArtificialStackFrames = (int) j;
                    return;
                case 2807729:
                    matroskaExtractor.IPostMessageServiceDefault = j;
                    return;
                default:
                    switch (i) {
                        case 21945:
                            matroskaExtractor.IsEnabledMessage(i);
                            int i4 = (int) j;
                            if (i4 == 1) {
                                matroskaExtractor.ICustomTabsCallback.Messages_gKt = 2;
                                return;
                            } else {
                                if (i4 == 2) {
                                    matroskaExtractor.ICustomTabsCallback.Messages_gKt = 1;
                                    return;
                                }
                                return;
                            }
                        case 21946:
                            matroskaExtractor.IsEnabledMessage(i);
                            int iIsEnabledMessage = ColorInfo.IsEnabledMessage((int) j);
                            if (iIsEnabledMessage != -1) {
                                matroskaExtractor.ICustomTabsCallback.ToggleMessageCompanion = iIsEnabledMessage;
                                return;
                            }
                            return;
                        case 21947:
                            matroskaExtractor.IsEnabledMessage(i);
                            matroskaExtractor.ICustomTabsCallback._BOUNDARY = true;
                            int iIsEnabledMessageCompanion = ColorInfo.IsEnabledMessageCompanion((int) j);
                            if (iIsEnabledMessageCompanion != -1) {
                                matroskaExtractor.ICustomTabsCallback.WakelockPlusApi = iIsEnabledMessageCompanion;
                                return;
                            }
                            return;
                        case 21948:
                            matroskaExtractor.IsEnabledMessage(i);
                            matroskaExtractor.ICustomTabsCallback.ICustomTabsServiceDefault = (int) j;
                            return;
                        case 21949:
                            matroskaExtractor.IsEnabledMessage(i);
                            matroskaExtractor.ICustomTabsCallback.ICustomTabsCallback_Parcel = (int) j;
                            return;
                        default:
                            return;
                    }
            }
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public final void ColorUtils(int i, int i2, ExtractorInput extractorInput) throws IOException {
            long j;
            int i3;
            int i4;
            int i5;
            MatroskaExtractor matroskaExtractor = MatroskaExtractor.this;
            int i6 = 4;
            int i7 = 1;
            int i8 = 0;
            if (i != 161 && i != 163) {
                if (i == 165) {
                    if (matroskaExtractor.WakelockPlusApiCompanioncodec2 == 2) {
                        Track track = matroskaExtractor.IEngagementSignalsCallbackStubProxy.get(matroskaExtractor.WakelockPlusApiCompanionExternalSyntheticLambda1);
                        if (matroskaExtractor.FlutterError == 4 && "V_VP9".equals(track.ColorUtilsCompanion)) {
                            matroskaExtractor.IPostMessageService.ColorUtilsCompanion(i2);
                            extractorInput.IsEnabledMessage(matroskaExtractor.IPostMessageService.IsEnabledMessage, 0, i2);
                            return;
                        } else {
                            extractorInput.IsEnabledMessageCompanion(i2);
                            return;
                        }
                    }
                    return;
                }
                if (i == 16877) {
                    matroskaExtractor.IsEnabledMessage(i);
                    Track track2 = matroskaExtractor.ICustomTabsCallback;
                    if (track2.INotificationSideChannelStub == 1685485123 || track2.INotificationSideChannelStub == 1685480259) {
                        track2.WakelockPlusApiCompanionExternalSyntheticLambda0 = new byte[i2];
                        extractorInput.IsEnabledMessage(track2.WakelockPlusApiCompanionExternalSyntheticLambda0, 0, i2);
                        return;
                    } else {
                        extractorInput.IsEnabledMessageCompanion(i2);
                        return;
                    }
                }
                if (i == 16981) {
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityService = new byte[i2];
                    extractorInput.IsEnabledMessage(matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityService, 0, i2);
                    return;
                }
                if (i == 18402) {
                    byte[] bArr = new byte[i2];
                    extractorInput.IsEnabledMessage(bArr, 0, i2);
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.ToggleMessage = new TrackOutput.CryptoData(1, bArr, 0, 0);
                    return;
                }
                if (i == 21419) {
                    Arrays.fill(matroskaExtractor.ICustomTabsServiceStub.IsEnabledMessage, (byte) 0);
                    extractorInput.IsEnabledMessage(matroskaExtractor.ICustomTabsServiceStub.IsEnabledMessage, 4 - i2, i2);
                    ParsableByteArray parsableByteArray = matroskaExtractor.ICustomTabsServiceStub;
                    Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
                    parsableByteArray.ColorUtils = 0;
                    matroskaExtractor.ICustomTabsService = (int) matroskaExtractor.ICustomTabsServiceStub.ICustomTabsCallbackDefault();
                    return;
                }
                if (i == 25506) {
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.WakelockPlusApiCompanion = new byte[i2];
                    extractorInput.IsEnabledMessage(matroskaExtractor.ICustomTabsCallback.WakelockPlusApiCompanion, 0, i2);
                    return;
                } else if (i == 30322) {
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.IPostMessageService_Parcel = new byte[i2];
                    extractorInput.IsEnabledMessage(matroskaExtractor.ICustomTabsCallback.IPostMessageService_Parcel, 0, i2);
                    return;
                } else {
                    StringBuilder sb = new StringBuilder("Unexpected id: ");
                    sb.append(i);
                    throw ParserException.ColorUtils(sb.toString(), null);
                }
            }
            if (matroskaExtractor.WakelockPlusApiCompanioncodec2 == 0) {
                matroskaExtractor.WakelockPlusApiCompanionExternalSyntheticLambda1 = (int) matroskaExtractor.IEngagementSignalsCallbackStub.IsEnabledMessageCompanion(extractorInput, false, true, 8);
                matroskaExtractor.WakelockPlusApiCompanionExternalSyntheticLambda0 = matroskaExtractor.IEngagementSignalsCallbackStub.IsEnabledMessageCompanion;
                matroskaExtractor.IsEnabledMessage = C.TIME_UNSET;
                matroskaExtractor.WakelockPlusApiCompanioncodec2 = 1;
                matroskaExtractor.ICustomTabsCallbackStub.ColorUtilsCompanion(0);
            }
            Track track3 = matroskaExtractor.IEngagementSignalsCallbackStubProxy.get(matroskaExtractor.WakelockPlusApiCompanionExternalSyntheticLambda1);
            if (track3 == null) {
                extractorInput.IsEnabledMessageCompanion(i2 - matroskaExtractor.WakelockPlusApiCompanionExternalSyntheticLambda0);
                matroskaExtractor.WakelockPlusApiCompanioncodec2 = 0;
                return;
            }
            Track.ColorUtils(track3);
            if (matroskaExtractor.WakelockPlusApiCompanioncodec2 == 1) {
                matroskaExtractor.IsEnabledMessage(extractorInput, 3);
                int i9 = (matroskaExtractor.ICustomTabsCallbackStub.IsEnabledMessage[2] & 6) >> 1;
                if (i9 == 0) {
                    matroskaExtractor.WakelockPlusApiCompanion = 1;
                    int[] iArr = matroskaExtractor.WakelockPlusApiCodec;
                    if (iArr == null) {
                        iArr = new int[1];
                    } else if (iArr.length <= 0) {
                        iArr = new int[Math.max(iArr.length * 2, 1)];
                    }
                    matroskaExtractor.WakelockPlusApiCodec = iArr;
                    iArr[0] = (i2 - matroskaExtractor.WakelockPlusApiCompanionExternalSyntheticLambda0) - 3;
                } else {
                    matroskaExtractor.IsEnabledMessage(extractorInput, 4);
                    int i10 = (matroskaExtractor.ICustomTabsCallbackStub.IsEnabledMessage[3] & 255) + 1;
                    matroskaExtractor.WakelockPlusApiCompanion = i10;
                    int[] iArr2 = matroskaExtractor.WakelockPlusApiCodec;
                    if (iArr2 == null) {
                        iArr2 = new int[i10];
                    } else if (iArr2.length < i10) {
                        iArr2 = new int[Math.max(iArr2.length * 2, i10)];
                    }
                    matroskaExtractor.WakelockPlusApiCodec = iArr2;
                    if (i9 == 2) {
                        int i11 = matroskaExtractor.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        int i12 = matroskaExtractor.WakelockPlusApiCompanion;
                        Arrays.fill(iArr2, 0, i12, ((i2 - i11) - 4) / i12);
                    } else {
                        if (i9 != 1) {
                            if (i9 == 3) {
                                int i13 = 0;
                                int i14 = 0;
                                while (true) {
                                    int i15 = matroskaExtractor.WakelockPlusApiCompanion - i7;
                                    if (i13 < i15) {
                                        matroskaExtractor.WakelockPlusApiCodec[i13] = i8;
                                        int i16 = i6 + 1;
                                        matroskaExtractor.IsEnabledMessage(extractorInput, i16);
                                        if (matroskaExtractor.ICustomTabsCallbackStub.IsEnabledMessage[i6] == 0) {
                                            throw ParserException.ColorUtils("No valid varint length mask found", null);
                                        }
                                        int i17 = i8;
                                        while (true) {
                                            if (i17 >= 8) {
                                                j = 0;
                                                i6 = i16;
                                                break;
                                            }
                                            int i18 = i7 << (7 - i17);
                                            if ((matroskaExtractor.ICustomTabsCallbackStub.IsEnabledMessage[i6] & i18) != 0) {
                                                int i19 = i16 + i17;
                                                matroskaExtractor.IsEnabledMessage(extractorInput, i19);
                                                j = matroskaExtractor.ICustomTabsCallbackStub.IsEnabledMessage[i6] & 255 & (~i18);
                                                while (i16 < i19) {
                                                    j = (j << 8) | ((long) (matroskaExtractor.ICustomTabsCallbackStub.IsEnabledMessage[i16] & 255));
                                                    i16++;
                                                    i19 = i19;
                                                }
                                                int i20 = i19;
                                                if (i13 > 0) {
                                                    j -= (1 << ((i17 * 7) + 6)) - 1;
                                                }
                                                i6 = i20;
                                            } else {
                                                i17++;
                                                i7 = 1;
                                            }
                                        }
                                        if (j < -2147483648L || j > 2147483647L) {
                                            break;
                                        }
                                        int i21 = (int) j;
                                        int[] iArr3 = matroskaExtractor.WakelockPlusApiCodec;
                                        if (i13 != 0) {
                                            i21 += iArr3[i13 - 1];
                                        }
                                        iArr3[i13] = i21;
                                        i14 += i21;
                                        i13++;
                                        i7 = 1;
                                        i8 = 0;
                                    } else {
                                        matroskaExtractor.WakelockPlusApiCodec[i15] = ((i2 - matroskaExtractor.WakelockPlusApiCompanionExternalSyntheticLambda0) - i6) - i14;
                                        break;
                                    }
                                }
                                throw ParserException.ColorUtils("EBML lacing sample size out of range.", null);
                            }
                            StringBuilder sb2 = new StringBuilder("Unexpected lacing value: ");
                            sb2.append(i9);
                            throw ParserException.ColorUtils(sb2.toString(), null);
                        }
                        int i22 = 0;
                        int i23 = 0;
                        while (true) {
                            i3 = matroskaExtractor.WakelockPlusApiCompanion - 1;
                            if (i22 >= i3) {
                                break;
                            }
                            matroskaExtractor.WakelockPlusApiCodec[i22] = 0;
                            while (true) {
                                i4 = i6 + 1;
                                matroskaExtractor.IsEnabledMessage(extractorInput, i4);
                                int i24 = matroskaExtractor.ICustomTabsCallbackStub.IsEnabledMessage[i6] & 255;
                                int[] iArr4 = matroskaExtractor.WakelockPlusApiCodec;
                                i5 = iArr4[i22] + i24;
                                iArr4[i22] = i5;
                                if (i24 != 255) {
                                    break;
                                } else {
                                    i6 = i4;
                                }
                            }
                            i23 += i5;
                            i22++;
                            i6 = i4;
                        }
                        matroskaExtractor.WakelockPlusApiCodec[i3] = ((i2 - matroskaExtractor.WakelockPlusApiCompanionExternalSyntheticLambda0) - i6) - i23;
                    }
                }
                byte b = matroskaExtractor.ICustomTabsCallbackStub.IsEnabledMessage[0];
                byte b2 = matroskaExtractor.ICustomTabsCallbackStub.IsEnabledMessage[1];
                long j2 = matroskaExtractor.ICustomTabsCallbackDefault;
                long j3 = (b << 8) | (b2 & 255);
                long j4 = matroskaExtractor.IPostMessageServiceDefault;
                if (j4 != C.TIME_UNSET) {
                    matroskaExtractor.ArtificialStackFrames = j2 + Util.ColorUtils(j3, j4, 1000L);
                    matroskaExtractor.Messages_gKt = (track3.ITrustedWebActivityServiceStubProxy == 2 || (i == 163 && (matroskaExtractor.ICustomTabsCallbackStub.IsEnabledMessage[2] & 128) == 128)) ? 1 : 0;
                    matroskaExtractor.WakelockPlusApiCompanioncodec2 = 2;
                    matroskaExtractor.ToggleMessage = 0;
                } else {
                    throw ParserException.ColorUtils("Can't scale timecode prior to timecodeScale being set.", null);
                }
            }
            if (i == 163) {
                while (true) {
                    int i25 = matroskaExtractor.ToggleMessage;
                    if (i25 >= matroskaExtractor.WakelockPlusApiCompanion) {
                        matroskaExtractor.WakelockPlusApiCompanioncodec2 = 0;
                        return;
                    }
                    matroskaExtractor.ColorUtilsCompanion(track3, matroskaExtractor.ArtificialStackFrames + ((long) ((matroskaExtractor.ToggleMessage * track3.ArtificialStackFrames) / 1000)), matroskaExtractor.Messages_gKt, matroskaExtractor.IsEnabledMessageCompanion(extractorInput, track3, matroskaExtractor.WakelockPlusApiCodec[i25], false), 0);
                    matroskaExtractor.ToggleMessage++;
                    track3 = track3;
                }
            } else {
                while (true) {
                    int i26 = matroskaExtractor.ToggleMessage;
                    if (i26 >= matroskaExtractor.WakelockPlusApiCompanion) {
                        return;
                    }
                    int[] iArr5 = matroskaExtractor.WakelockPlusApiCodec;
                    iArr5[i26] = matroskaExtractor.IsEnabledMessageCompanion(extractorInput, track3, iArr5[i26], true);
                    matroskaExtractor.ToggleMessage++;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:370:0x06e4  */
        /* JADX WARN: Removed duplicated region for block: B:375:0x06fc  */
        /* JADX WARN: Removed duplicated region for block: B:376:0x06fe  */
        /* JADX WARN: Removed duplicated region for block: B:379:0x070a  */
        /* JADX WARN: Removed duplicated region for block: B:380:0x0717  */
        /* JADX WARN: Removed duplicated region for block: B:449:0x08a4  */
        /* JADX WARN: Removed duplicated region for block: B:468:0x08fa  */
        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void IsEnabledMessageCompanion(int r24) throws androidx.media3.common.ParserException {
            /*
                Method dump skipped, instruction units count: 2912
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.mkv.MatroskaExtractor.InnerEbmlProcessor.IsEnabledMessageCompanion(int):void");
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public final void ColorUtilsCompanion(int i, double d) throws ParserException {
            MatroskaExtractor matroskaExtractor = MatroskaExtractor.this;
            if (i == 181) {
                matroskaExtractor.IsEnabledMessage(i);
                matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityCallbackStubProxy = (int) d;
                return;
            }
            if (i == 17545) {
                matroskaExtractor.ICustomTabsServiceDefault = (long) d;
                return;
            }
            switch (i) {
                case 21969:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.IPostMessageServiceStubProxy = (float) d;
                    break;
                case 21970:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityCallbackDefault = (float) d;
                    break;
                case 21971:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.IEngagementSignalsCallback_Parcel = (float) d;
                    break;
                case 21972:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.IEngagementSignalsCallbackStubProxy = (float) d;
                    break;
                case 21973:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.IPostMessageServiceDefault = (float) d;
                    break;
                case 21974:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.IEngagementSignalsCallbackStub = (float) d;
                    break;
                case 21975:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.INotificationSideChannel = (float) d;
                    break;
                case 21976:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityServiceStub = (float) d;
                    break;
                case 21977:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.ICustomTabsServiceStub = (float) d;
                    break;
                case 21978:
                    matroskaExtractor.IsEnabledMessage(i);
                    matroskaExtractor.ICustomTabsCallback.IEngagementSignalsCallback = (float) d;
                    break;
                default:
                    switch (i) {
                        case 30323:
                            matroskaExtractor.IsEnabledMessage(i);
                            matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityServiceDefault = (float) d;
                            break;
                        case 30324:
                            matroskaExtractor.IsEnabledMessage(i);
                            matroskaExtractor.ICustomTabsCallback.ITrustedWebActivityCallback = (float) d;
                            break;
                        case 30325:
                            matroskaExtractor.IsEnabledMessage(i);
                            matroskaExtractor.ICustomTabsCallback.IPostMessageServiceStub = (float) d;
                            break;
                    }
                    break;
            }
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        public final void IsEnabledMessageCompanion(int i, String str) throws ParserException {
            MatroskaExtractor matroskaExtractor = MatroskaExtractor.this;
            if (i == 134) {
                matroskaExtractor.IsEnabledMessage(i);
                matroskaExtractor.ICustomTabsCallback.ColorUtilsCompanion = str;
                return;
            }
            if (i == 17026) {
                if ("webm".equals(str) || "matroska".equals(str)) {
                    return;
                }
                StringBuilder sb = new StringBuilder("DocType ");
                sb.append(str);
                sb.append(" not supported");
                throw ParserException.ColorUtils(sb.toString(), null);
            }
            if (i == 21358) {
                matroskaExtractor.IsEnabledMessage(i);
                matroskaExtractor.ICustomTabsCallback.IEngagementSignalsCallbackDefault = str;
            } else if (i == 2274716) {
                matroskaExtractor.IsEnabledMessage(i);
                matroskaExtractor.ICustomTabsCallback.ICustomTabsService = str;
            }
        }
    }

    protected static final class Track {
        public int ArtificialStackFrames;
        public String ColorUtilsCompanion;
        public boolean ICustomTabsCallback;
        public boolean ICustomTabsCallbackDefault;
        public int ICustomTabsCallbackStub;
        public int ICustomTabsServiceStubProxy;
        public int ICustomTabsService_Parcel;
        public String IEngagementSignalsCallbackDefault;
        public TrueHdSampleRechunker INotificationSideChannelDefault;
        private int INotificationSideChannelStub;
        public TrackOutput IPostMessageService;
        public byte[] ITrustedWebActivityService;
        public int ITrustedWebActivityServiceStubProxy;
        public TrackOutput.CryptoData ToggleMessage;
        public byte[] WakelockPlusApiCompanion;
        public byte[] WakelockPlusApiCompanionExternalSyntheticLambda0;
        public DrmInitData _CREATION;
        public int RemoteActionCompatParcelizer = -1;
        public int ICustomTabsCallbackStubProxy = -1;
        public int FlutterError = -1;
        public int WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
        public int WakelockPlusApiCodec = -1;
        public int WakelockPlusApiCompanioncodec2 = 0;
        public int ITrustedWebActivityCallback_Parcel = -1;
        public float ITrustedWebActivityServiceDefault = 0.0f;
        public float ITrustedWebActivityCallback = 0.0f;
        public float IPostMessageServiceStub = 0.0f;
        public byte[] IPostMessageService_Parcel = null;
        public int ITrustedWebActivityService_Parcel = -1;
        public boolean _BOUNDARY = false;
        public int WakelockPlusApi = -1;
        public int ToggleMessageCompanion = -1;
        public int Messages_gKt = -1;
        public int ICustomTabsServiceDefault = 1000;
        public int ICustomTabsCallback_Parcel = 200;
        public float IPostMessageServiceStubProxy = -1.0f;
        public float ITrustedWebActivityCallbackDefault = -1.0f;
        public float IEngagementSignalsCallback_Parcel = -1.0f;
        public float IEngagementSignalsCallbackStubProxy = -1.0f;
        public float IPostMessageServiceDefault = -1.0f;
        public float IEngagementSignalsCallbackStub = -1.0f;
        public float INotificationSideChannel = -1.0f;
        public float ITrustedWebActivityServiceStub = -1.0f;
        public float ICustomTabsServiceStub = -1.0f;
        public float IEngagementSignalsCallback = -1.0f;
        public int ColorUtils = 1;
        public int IsEnabledMessage = -1;
        public int ITrustedWebActivityCallbackStubProxy = 8000;
        public long IsEnabledMessageCompanion = 0;
        public long ITrustedWebActivityCallbackStub = 0;
        public boolean CoroutineDebuggingKt = true;
        String ICustomTabsService = "eng";

        protected Track() {
        }

        static /* synthetic */ void ColorUtils(Track track) {
            Assertions.FlutterError(track.IPostMessageService);
        }

        static /* synthetic */ boolean IsEnabledMessage(Track track, boolean z) {
            return !"A_OPUS".equals(track.ColorUtilsCompanion) ? track.ICustomTabsCallbackStub > 0 : z;
        }

        static Pair<String, List<byte[]>> IsEnabledMessageCompanion(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                parsableByteArray.IsEnabledMessageCompanion(16);
                long jWakelockPlusApiCompanion = parsableByteArray.WakelockPlusApiCompanion();
                if (jWakelockPlusApiCompanion == 1482049860) {
                    return new Pair<>(MimeTypes.VIDEO_DIVX, null);
                }
                if (jWakelockPlusApiCompanion == 859189832) {
                    return new Pair<>(MimeTypes.VIDEO_H263, null);
                }
                if (jWakelockPlusApiCompanion != 826496599) {
                    Log.ColorUtils("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>(MimeTypes.VIDEO_UNKNOWN, null);
                }
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                for (int i = parsableByteArray.ColorUtils + 20; i < bArr.length - 4; i++) {
                    if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 1 && bArr[i + 3] == 15) {
                        return new Pair<>(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArr, i, bArr.length)));
                    }
                }
                throw ParserException.ColorUtils("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.ColorUtils("Error parsing FourCC private data", null);
            }
        }

        static List<byte[]> ColorUtils(byte[] bArr) throws ParserException {
            int i;
            int i2;
            try {
                if (bArr[0] != 2) {
                    throw ParserException.ColorUtils("Error parsing vorbis codec private", null);
                }
                int i3 = 0;
                int i4 = 1;
                while (true) {
                    i = bArr[i4] & 255;
                    if (i != 255) {
                        break;
                    }
                    i3 += 255;
                    i4++;
                }
                int i5 = i4 + 1;
                int i6 = i3 + i;
                int i7 = 0;
                while (true) {
                    i2 = bArr[i5] & 255;
                    if (i2 != 255) {
                        break;
                    }
                    i7 += 255;
                    i5++;
                }
                int i8 = i5 + 1;
                if (bArr[i8] != 1) {
                    throw ParserException.ColorUtils("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i6];
                System.arraycopy(bArr, i8, bArr2, 0, i6);
                int i9 = i8 + i6;
                if (bArr[i9] != 3) {
                    throw ParserException.ColorUtils("Error parsing vorbis codec private", null);
                }
                int i10 = i9 + i7 + i2;
                if (bArr[i10] != 5) {
                    throw ParserException.ColorUtils("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i10];
                System.arraycopy(bArr, i10, bArr3, 0, bArr.length - i10);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.ColorUtils("Error parsing vorbis codec private", null);
            }
        }

        static boolean ColorUtils(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                int iToggleMessageCompanion = parsableByteArray.ToggleMessageCompanion();
                if (iToggleMessageCompanion == 1) {
                    return true;
                }
                if (iToggleMessageCompanion != 65534) {
                    return false;
                }
                Assertions.ColorUtilsCompanion(24 <= parsableByteArray.ColorUtilsCompanion);
                parsableByteArray.ColorUtils = 24;
                if (parsableByteArray.WakelockPlusApi() == MatroskaExtractor.IPostMessageServiceStubProxy.getMostSignificantBits()) {
                    if (parsableByteArray.WakelockPlusApi() == MatroskaExtractor.IPostMessageServiceStubProxy.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.ColorUtils("Error parsing MS/ACM codec private", null);
            }
        }

        @EnsuresNonNull
        final byte[] IsEnabledMessage(String str) throws ParserException {
            byte[] bArr = this.WakelockPlusApiCompanion;
            if (bArr != null) {
                return bArr;
            }
            StringBuilder sb = new StringBuilder("Missing CodecPrivate for codec ");
            sb.append(str);
            throw ParserException.ColorUtils(sb.toString(), null);
        }
    }

    void IsEnabledMessage(ExtractorInput extractorInput, int i) throws IOException {
        if (this.ICustomTabsCallbackStub.ColorUtilsCompanion >= i) {
            return;
        }
        if (this.ICustomTabsCallbackStub.IsEnabledMessage.length < i) {
            ParsableByteArray parsableByteArray = this.ICustomTabsCallbackStub;
            int iMax = Math.max(parsableByteArray.IsEnabledMessage.length * 2, i);
            if (iMax > parsableByteArray.IsEnabledMessage.length) {
                parsableByteArray.IsEnabledMessage = Arrays.copyOf(parsableByteArray.IsEnabledMessage, iMax);
            }
        }
        extractorInput.IsEnabledMessage(this.ICustomTabsCallbackStub.IsEnabledMessage, this.ICustomTabsCallbackStub.ColorUtilsCompanion, i - this.ICustomTabsCallbackStub.ColorUtilsCompanion);
        ParsableByteArray parsableByteArray2 = this.ICustomTabsCallbackStub;
        Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray2.IsEnabledMessage.length);
        parsableByteArray2.ColorUtilsCompanion = i;
    }

    private int IsEnabledMessage(ExtractorInput extractorInput, TrackOutput trackOutput, int i) throws IOException {
        ParsableByteArray parsableByteArray = this.AudioAttributesImplApi21Parcelizer;
        int i2 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
        if (i2 > 0) {
            int iMin = Math.min(i, i2);
            trackOutput.FlutterError(this.AudioAttributesImplApi21Parcelizer, iMin);
            return iMin;
        }
        return trackOutput.ColorUtils(extractorInput, i, false);
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ Extractor ColorUtils() {
        return Extractor.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ List IsEnabledMessage() {
        return Extractor.CC.FlutterError();
    }
}
