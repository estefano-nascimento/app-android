package androidx.media3.extractor.mp4;

import android.net.Uri;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.SniffFailure;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.emsg.EventMessageEncoder;
import androidx.media3.extractor.mp4.Atom;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentedMp4Extractor implements Extractor {
    private static final Format IsEnabledMessage;
    private TrackBundle ArtificialStackFrames;
    private final TrackOutput ColorUtilsCompanion;
    private long CoroutineDebuggingKt;
    private ParsableByteArray FlutterError;
    private final EventMessageEncoder ICustomTabsCallback;
    private final int ICustomTabsCallbackDefault;
    private final ParsableByteArray ICustomTabsCallbackStub;
    private final ParsableByteArray ICustomTabsCallbackStubProxy;
    private final ParsableByteArray ICustomTabsCallback_Parcel;
    private int ICustomTabsService;
    private ImmutableList<SniffFailure> ICustomTabsServiceDefault;
    private boolean ICustomTabsServiceStub;
    private int ICustomTabsServiceStubProxy;
    private int ICustomTabsService_Parcel;
    private long IEngagementSignalsCallback;
    private final ArrayDeque<MetadataSampleInfo> IEngagementSignalsCallbackDefault;
    private final ParsableByteArray IEngagementSignalsCallbackStub;
    private final byte[] IEngagementSignalsCallbackStubProxy;
    private long IEngagementSignalsCallback_Parcel;
    private int IPostMessageService;
    private int IPostMessageServiceDefault;
    private final Track IPostMessageServiceStub;
    private final TimestampAdjuster IPostMessageServiceStubProxy;
    private final SparseArray<TrackBundle> IPostMessageService_Parcel;
    private final SubtitleParser.Factory ITrustedWebActivityCallback;
    private TrackOutput[] Messages_gKt;
    private int ToggleMessage;
    private int ToggleMessageCompanion;
    private long WakelockPlusApi;
    private TrackOutput[] WakelockPlusApiCodec;
    private final ParsableByteArray WakelockPlusApiCompanion;
    private final List<Format> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final ArrayDeque<Atom.ContainerAtom> WakelockPlusApiCompanioncodec2;
    private boolean _BOUNDARY;
    private ExtractorOutput _CREATION;

    @Deprecated
    public static final ExtractorsFactory ColorUtils = new ExtractorsFactory() { // from class: androidx.media3.extractor.mp4.FragmentedMp4Extractor$$ExternalSyntheticLambda0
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
            return FragmentedMp4Extractor.FlutterError();
        }
    };
    private static final byte[] IsEnabledMessageCompanion = {-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    protected static Track IsEnabledMessageCompanion(Track track) {
        return track;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static /* synthetic */ Extractor[] ColorUtilsCompanion(SubtitleParser.Factory factory) {
        return new Extractor[]{new FragmentedMp4Extractor(factory)};
    }

    static {
        Format.Builder builder = new Format.Builder();
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_EMSG);
        IsEnabledMessage = new Format(builder, (byte) 0);
    }

    static /* synthetic */ Extractor[] FlutterError() {
        return new Extractor[]{new FragmentedMp4Extractor(SubtitleParser.Factory.ColorUtilsCompanion, 32)};
    }

    @Deprecated
    public FragmentedMp4Extractor() {
        this(SubtitleParser.Factory.ColorUtilsCompanion, 32, null, null, ImmutableList.of(), null);
    }

    private FragmentedMp4Extractor(SubtitleParser.Factory factory) {
        this(factory, 0, null, null, ImmutableList.of(), null);
    }

    public FragmentedMp4Extractor(SubtitleParser.Factory factory, int i) {
        this(factory, i, null, null, ImmutableList.of(), null);
    }

    public FragmentedMp4Extractor(SubtitleParser.Factory factory, int i, TimestampAdjuster timestampAdjuster, Track track, List<Format> list, TrackOutput trackOutput) {
        this.ITrustedWebActivityCallback = factory;
        this.ICustomTabsCallbackDefault = i;
        this.IPostMessageServiceStubProxy = timestampAdjuster;
        this.IPostMessageServiceStub = track;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Collections.unmodifiableList(list);
        this.ColorUtilsCompanion = trackOutput;
        this.ICustomTabsCallback = new EventMessageEncoder();
        this.WakelockPlusApiCompanion = new ParsableByteArray(16);
        this.ICustomTabsCallbackStub = new ParsableByteArray(NalUnitUtil.ColorUtils);
        this.ICustomTabsCallback_Parcel = new ParsableByteArray(5);
        this.ICustomTabsCallbackStubProxy = new ParsableByteArray();
        byte[] bArr = new byte[16];
        this.IEngagementSignalsCallbackStubProxy = bArr;
        this.IEngagementSignalsCallbackStub = new ParsableByteArray(bArr);
        this.WakelockPlusApiCompanioncodec2 = new ArrayDeque<>();
        this.IEngagementSignalsCallbackDefault = new ArrayDeque<>();
        this.IPostMessageService_Parcel = new SparseArray<>();
        this.ICustomTabsServiceDefault = ImmutableList.of();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = C.TIME_UNSET;
        this.IEngagementSignalsCallback = C.TIME_UNSET;
        this.IEngagementSignalsCallback_Parcel = C.TIME_UNSET;
        this._CREATION = ExtractorOutput.IEngagementSignalsCallbackStubProxy;
        this.WakelockPlusApiCodec = new TrackOutput[0];
        this.Messages_gKt = new TrackOutput[0];
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        SniffFailure sniffFailureFlutterError = Sniffer.FlutterError(extractorInput);
        this.ICustomTabsServiceDefault = sniffFailureFlutterError != null ? ImmutableList.of(sniffFailureFlutterError) : ImmutableList.of();
        return sniffFailureFlutterError == null;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        int i;
        ExtractorOutput subtitleTranscodingExtractorOutput = (this.ICustomTabsCallbackDefault & 32) == 0 ? new SubtitleTranscodingExtractorOutput(extractorOutput, this.ITrustedWebActivityCallback) : extractorOutput;
        this._CREATION = subtitleTranscodingExtractorOutput;
        this.ICustomTabsService = 0;
        this.ToggleMessage = 0;
        TrackOutput[] trackOutputArr = new TrackOutput[2];
        this.WakelockPlusApiCodec = trackOutputArr;
        TrackOutput trackOutput = this.ColorUtilsCompanion;
        if (trackOutput != null) {
            trackOutputArr[0] = trackOutput;
            i = 1;
        } else {
            i = 0;
        }
        int i2 = 100;
        if ((this.ICustomTabsCallbackDefault & 4) != 0) {
            trackOutputArr[i] = subtitleTranscodingExtractorOutput.IsEnabledMessage(100, 5);
            i++;
            i2 = 101;
        }
        TrackOutput[] trackOutputArr2 = (TrackOutput[]) Util.IsEnabledMessage(this.WakelockPlusApiCodec, i);
        this.WakelockPlusApiCodec = trackOutputArr2;
        for (TrackOutput trackOutput2 : trackOutputArr2) {
            trackOutput2.ColorUtilsCompanion(IsEnabledMessage);
        }
        this.Messages_gKt = new TrackOutput[this.WakelockPlusApiCompanionExternalSyntheticLambda0.size()];
        int i3 = 0;
        while (i3 < this.Messages_gKt.length) {
            TrackOutput trackOutputIsEnabledMessage = this._CREATION.IsEnabledMessage(i2, 3);
            trackOutputIsEnabledMessage.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(i3));
            this.Messages_gKt[i3] = trackOutputIsEnabledMessage;
            i3++;
            i2++;
        }
        Track track = this.IPostMessageServiceStub;
        if (track != null) {
            this.IPostMessageService_Parcel.put(0, new TrackBundle(extractorOutput.IsEnabledMessage(0, track.WakelockPlusApiCompanionExternalSyntheticLambda0), new TrackSampleTable(this.IPostMessageServiceStub, new long[0], new int[0], 0, new long[0], new int[0], 0L), new DefaultSampleValues(0, 0, 0, 0)));
            this._CREATION.ColorUtilsCompanion();
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        int size = this.IPostMessageService_Parcel.size();
        for (int i = 0; i < size; i++) {
            this.IPostMessageService_Parcel.valueAt(i).ColorUtils();
        }
        this.IEngagementSignalsCallbackDefault.clear();
        this.ICustomTabsService_Parcel = 0;
        this.IEngagementSignalsCallback = j2;
        this.WakelockPlusApiCompanioncodec2.clear();
        this.ICustomTabsService = 0;
        this.ToggleMessage = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01ea, code lost:
    
        if (r0.ICustomTabsServiceStub == false) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ec, code lost:
    
        r0.ICustomTabsCallbackStubProxy.ColorUtilsCompanion(r14);
        r1.IsEnabledMessage(r0.ICustomTabsCallbackStubProxy.IsEnabledMessage, 0, r0.IPostMessageService);
        r4.FlutterError(r0.ICustomTabsCallbackStubProxy, r0.IPostMessageService);
        r8 = r0.IPostMessageService;
        r14 = androidx.media3.container.NalUnitUtil.ColorUtils(r0.ICustomTabsCallbackStubProxy.IsEnabledMessage, r0.ICustomTabsCallbackStubProxy.ColorUtilsCompanion);
        r15 = r0.ICustomTabsCallbackStubProxy;
        r6 = com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_H265.equals(r3.ColorUtilsCompanion.MediaBrowserCompatApi21Impl);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x021b, code lost:
    
        if (r6 < 0) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x021f, code lost:
    
        if (r6 > r15.ColorUtilsCompanion) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0221, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0223, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0224, code lost:
    
        androidx.media3.common.util.Assertions.ColorUtilsCompanion(r12);
        r15.ColorUtils = r6 == true ? 1 : 0;
        r6 = r0.ICustomTabsCallbackStubProxy;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x022b, code lost:
    
        if (r14 < 0) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0230, code lost:
    
        if (r14 > r6.IsEnabledMessage.length) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0232, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0234, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0235, code lost:
    
        androidx.media3.common.util.Assertions.ColorUtilsCompanion(r12);
        r6.ColorUtilsCompanion = r14;
        androidx.media3.extractor.CeaUtil.ColorUtilsCompanion(r10, r0.ICustomTabsCallbackStubProxy, r0.Messages_gKt);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0242, code lost:
    
        r8 = r4.ColorUtils(r1, r14, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0246, code lost:
    
        r0.ICustomTabsServiceStubProxy += r8;
        r0.IPostMessageService -= r8;
        r6 = null;
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0255, code lost:
    
        r3 = r0.ICustomTabsServiceStubProxy;
        r5 = r0.IPostMessageServiceDefault;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0259, code lost:
    
        if (r3 >= r5) goto L418;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x025b, code lost:
    
        r0.ICustomTabsServiceStubProxy += r4.ColorUtils(r1, r5 - r3, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0268, code lost:
    
        if (r2.FlutterError != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x026a, code lost:
    
        r8 = r2.ToggleMessage.ColorUtilsCompanion[r2.ColorUtils];
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x027b, code lost:
    
        if (r2.WakelockPlusApi.ArtificialStackFrames[r2.ColorUtils] == false) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x027d, code lost:
    
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x027f, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0284, code lost:
    
        if (r2.FlutterError() == null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0286, code lost:
    
        r20 = 1073741824 | r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x028c, code lost:
    
        r20 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x028e, code lost:
    
        r1 = r2.FlutterError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0292, code lost:
    
        if (r1 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0294, code lost:
    
        r23 = r1.IsEnabledMessageCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0299, code lost:
    
        r23 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x029b, code lost:
    
        r4.ColorUtilsCompanion(r10, r20, r0.IPostMessageServiceDefault, 0, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02ae, code lost:
    
        if (r0.IEngagementSignalsCallbackDefault.isEmpty() != false) goto L414;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02b0, code lost:
    
        r1 = r0.IEngagementSignalsCallbackDefault.removeFirst();
        r0.ICustomTabsService_Parcel -= r1.IsEnabledMessageCompanion;
        r3 = r1.ColorUtilsCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02c3, code lost:
    
        if (r1.FlutterError == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02c5, code lost:
    
        r3 = r3 + r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02c6, code lost:
    
        r5 = r0.IPostMessageServiceStubProxy;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02c8, code lost:
    
        if (r5 == null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02ca, code lost:
    
        r3 = r5.IsEnabledMessage(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02ce, code lost:
    
        r5 = r0.WakelockPlusApiCodec;
        r6 = r5.length;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02d2, code lost:
    
        if (r7 >= r6) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02d4, code lost:
    
        r5[r7].ColorUtilsCompanion(r3, 1, r1.IsEnabledMessageCompanion, r0.ICustomTabsService_Parcel, null);
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02ec, code lost:
    
        if (r2.IsEnabledMessage() != false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02ee, code lost:
    
        r0.ArtificialStackFrames = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02f1, code lost:
    
        r0.ICustomTabsService = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02f4, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0096, code lost:
    
        if (r0.ICustomTabsService != 3) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009a, code lost:
    
        if (r2.FlutterError != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009c, code lost:
    
        r3 = r2.ToggleMessage.WakelockPlusApi[r2.ColorUtils];
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a5, code lost:
    
        r3 = r2.WakelockPlusApi.WakelockPlusApiCompanioncodec2[r2.ColorUtils];
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ad, code lost:
    
        r0.IPostMessageServiceDefault = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b3, code lost:
    
        if (r2.ColorUtils >= r2.WakelockPlusApiCompanion) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b5, code lost:
    
        r1.IsEnabledMessageCompanion(r0.IPostMessageServiceDefault);
        r1 = r2.FlutterError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00be, code lost:
    
        if (r1 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c0, code lost:
    
        r3 = r2.WakelockPlusApi.ToggleMessageCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c6, code lost:
    
        if (r1.FlutterError == 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c8, code lost:
    
        r3.IsEnabledMessageCompanion(r1.FlutterError);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cd, code lost:
    
        r1 = r2.WakelockPlusApi;
        r4 = r2.ColorUtils;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d3, code lost:
    
        if (r1.ColorUtilsCompanion == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d9, code lost:
    
        if (r1.WakelockPlusApiCodec[r4] == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00db, code lost:
    
        r3.IsEnabledMessageCompanion(r3._CREATION() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e8, code lost:
    
        if (r2.IsEnabledMessage() != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ea, code lost:
    
        r0.ArtificialStackFrames = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ec, code lost:
    
        r0.ICustomTabsService = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f6, code lost:
    
        if (r2.ToggleMessage.ToggleMessageCompanion.Messages_gKt != 1) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f8, code lost:
    
        r0.IPostMessageServiceDefault -= 8;
        r1.IsEnabledMessageCompanion(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0110, code lost:
    
        if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AC4.equals(r2.ToggleMessage.ToggleMessageCompanion.ColorUtilsCompanion.MediaBrowserCompatApi21Impl) == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0112, code lost:
    
        r0.ICustomTabsServiceStubProxy = r2.IsEnabledMessage(r0.IPostMessageServiceDefault, 7);
        androidx.media3.extractor.Ac4Util.IsEnabledMessage(r0.IPostMessageServiceDefault, r0.IEngagementSignalsCallbackStub);
        r2.ToggleMessageCompanion.FlutterError(r0.IEngagementSignalsCallbackStub, 7);
        r0.ICustomTabsServiceStubProxy += 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x012f, code lost:
    
        r0.ICustomTabsServiceStubProxy = r2.IsEnabledMessage(r0.IPostMessageServiceDefault, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0137, code lost:
    
        r0.IPostMessageServiceDefault += r0.ICustomTabsServiceStubProxy;
        r0.ICustomTabsService = 4;
        r0.IPostMessageService = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0143, code lost:
    
        r3 = r2.ToggleMessage.ToggleMessageCompanion;
        r4 = r2.ToggleMessageCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x014b, code lost:
    
        if (r2.FlutterError != false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014d, code lost:
    
        r10 = r2.ToggleMessage.ToggleMessage[r2.ColorUtils];
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0156, code lost:
    
        r10 = r2.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda0[r2.ColorUtils];
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x015e, code lost:
    
        r5 = r0.IPostMessageServiceStubProxy;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0160, code lost:
    
        if (r5 == null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0162, code lost:
    
        r10 = r5.IsEnabledMessage(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0168, code lost:
    
        if (r3.ToggleMessageCompanion == 0) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x016a, code lost:
    
        r5 = r0.ICustomTabsCallback_Parcel.IsEnabledMessage;
        r5[0] = 0;
        r5[1] = 0;
        r5[2] = 0;
        r7 = r3.ToggleMessageCompanion;
        r13 = 4 - r3.ToggleMessageCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0180, code lost:
    
        if (r0.ICustomTabsServiceStubProxy >= r0.IPostMessageServiceDefault) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0182, code lost:
    
        r14 = r0.IPostMessageService;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0184, code lost:
    
        if (r14 != 0) goto L408;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0186, code lost:
    
        r1.IsEnabledMessage(r5, r13, r7 + 1);
        r14 = r0.ICustomTabsCallback_Parcel;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x018f, code lost:
    
        if (r14.ColorUtilsCompanion < 0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0191, code lost:
    
        r15 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0193, code lost:
    
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0194, code lost:
    
        androidx.media3.common.util.Assertions.ColorUtilsCompanion(r15);
        r14.ColorUtils = 0;
        r14 = r0.ICustomTabsCallback_Parcel.FlutterError();
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x019f, code lost:
    
        if (r14 <= 0) goto L409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a1, code lost:
    
        r0.IPostMessageService = r14 - 1;
        r14 = r0.ICustomTabsCallbackStub;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a9, code lost:
    
        if (r14.ColorUtilsCompanion < 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ab, code lost:
    
        r15 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ad, code lost:
    
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ae, code lost:
    
        androidx.media3.common.util.Assertions.ColorUtilsCompanion(r15);
        r14.ColorUtils = 0;
        r4.FlutterError(r0.ICustomTabsCallbackStub, 4);
        r4.FlutterError(r0.ICustomTabsCallback_Parcel, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01c1, code lost:
    
        if (r0.Messages_gKt.length <= 0) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01cd, code lost:
    
        if (androidx.media3.container.NalUnitUtil.IsEnabledMessageCompanion(r3.ColorUtilsCompanion.MediaBrowserCompatApi21Impl, r5[4]) == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01cf, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d1, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01d2, code lost:
    
        r0.ICustomTabsServiceStub = r8;
        r0.ICustomTabsServiceStubProxy += 5;
        r0.IPostMessageServiceDefault += r13;
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e7, code lost:
    
        throw androidx.media3.common.ParserException.ColorUtils("Invalid NAL length", r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v34, types: [boolean] */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int IsEnabledMessage(androidx.media3.extractor.ExtractorInput r30, androidx.media3.extractor.PositionHolder r31) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2035
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.mp4.FragmentedMp4Extractor.IsEnabledMessage(androidx.media3.extractor.ExtractorInput, androidx.media3.extractor.PositionHolder):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0436  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessageCompanion(long r50) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instruction units count: 2290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.mp4.FragmentedMp4Extractor.IsEnabledMessageCompanion(long):void");
    }

    private static void IsEnabledMessage(ParsableByteArray parsableByteArray, int i, TrackFragment trackFragment) throws ParserException {
        int i2 = i + 8;
        Assertions.ColorUtilsCompanion(i2 >= 0 && i2 <= parsableByteArray.ColorUtilsCompanion);
        parsableByteArray.ColorUtils = i2;
        int iIsEnabledMessageCompanion = Atom.IsEnabledMessageCompanion(parsableByteArray.FlutterError());
        if ((iIsEnabledMessageCompanion & 1) != 0) {
            throw ParserException.IsEnabledMessageCompanion("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iIsEnabledMessageCompanion & 2) != 0;
        int i_BOUNDARY = parsableByteArray._BOUNDARY();
        if (i_BOUNDARY == 0) {
            Arrays.fill(trackFragment.WakelockPlusApiCodec, 0, trackFragment.Messages_gKt, false);
            return;
        }
        if (i_BOUNDARY != trackFragment.Messages_gKt) {
            StringBuilder sb = new StringBuilder("Senc sample count ");
            sb.append(i_BOUNDARY);
            sb.append(" is different from fragment sample count");
            sb.append(trackFragment.Messages_gKt);
            throw ParserException.ColorUtils(sb.toString(), null);
        }
        Arrays.fill(trackFragment.WakelockPlusApiCodec, 0, i_BOUNDARY, z);
        trackFragment.ToggleMessageCompanion.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils);
        trackFragment.ColorUtilsCompanion = true;
        trackFragment.WakelockPlusApiCompanion = true;
        parsableByteArray.IsEnabledMessageCompanion(trackFragment.ToggleMessageCompanion.IsEnabledMessage, 0, trackFragment.ToggleMessageCompanion.ColorUtilsCompanion);
        ParsableByteArray parsableByteArray2 = trackFragment.ToggleMessageCompanion;
        Assertions.ColorUtilsCompanion(parsableByteArray2.ColorUtilsCompanion >= 0);
        parsableByteArray2.ColorUtils = 0;
        trackFragment.WakelockPlusApiCompanion = false;
    }

    private static DrmInitData ColorUtilsCompanion(List<Atom.LeafAtom> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            Atom.LeafAtom leafAtom = list.get(i);
            if (leafAtom.IsEnabledMessage == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = leafAtom.FlutterError.IsEnabledMessage;
                UUID uuidIsEnabledMessageCompanion = PsshAtomUtil.IsEnabledMessageCompanion(bArr);
                if (uuidIsEnabledMessageCompanion == null) {
                    Log.ColorUtils("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidIsEnabledMessageCompanion, com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.VIDEO_MP4, bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    static final class MetadataSampleInfo {
        public final long ColorUtilsCompanion;
        public final boolean FlutterError;
        public final int IsEnabledMessageCompanion;

        public MetadataSampleInfo(long j, boolean z, int i) {
            this.ColorUtilsCompanion = j;
            this.FlutterError = z;
            this.IsEnabledMessageCompanion = i;
        }
    }

    static final class TrackBundle {
        public int ColorUtils;
        public int ColorUtilsCompanion;
        boolean FlutterError;
        public DefaultSampleValues IsEnabledMessage;
        public int IsEnabledMessageCompanion;
        public TrackSampleTable ToggleMessage;
        public final TrackOutput ToggleMessageCompanion;
        public int WakelockPlusApiCompanion;
        public final TrackFragment WakelockPlusApi = new TrackFragment();
        public final ParsableByteArray Messages_gKt = new ParsableByteArray();
        private final ParsableByteArray WakelockPlusApiCompanioncodec2 = new ParsableByteArray(1);
        private final ParsableByteArray ArtificialStackFrames = new ParsableByteArray();

        static /* synthetic */ boolean ColorUtilsCompanion(TrackBundle trackBundle) {
            trackBundle.FlutterError = true;
            return true;
        }

        public TrackBundle(TrackOutput trackOutput, TrackSampleTable trackSampleTable, DefaultSampleValues defaultSampleValues) {
            this.ToggleMessageCompanion = trackOutput;
            this.ToggleMessage = trackSampleTable;
            this.IsEnabledMessage = defaultSampleValues;
            this.ToggleMessage = trackSampleTable;
            this.IsEnabledMessage = defaultSampleValues;
            trackOutput.ColorUtilsCompanion(trackSampleTable.ToggleMessageCompanion.ColorUtilsCompanion);
            ColorUtils();
        }

        public final long ColorUtilsCompanion() {
            if (!this.FlutterError) {
                return this.ToggleMessage.IsEnabledMessage[this.ColorUtils];
            }
            return this.WakelockPlusApi.CoroutineDebuggingKt[this.IsEnabledMessageCompanion];
        }

        public final boolean IsEnabledMessage() {
            this.ColorUtils++;
            if (!this.FlutterError) {
                return false;
            }
            int i = this.ColorUtilsCompanion + 1;
            this.ColorUtilsCompanion = i;
            int[] iArr = this.WakelockPlusApi._BOUNDARY;
            int i2 = this.IsEnabledMessageCompanion;
            if (i != iArr[i2]) {
                return true;
            }
            this.IsEnabledMessageCompanion = i2 + 1;
            this.ColorUtilsCompanion = 0;
            return false;
        }

        public final int IsEnabledMessage(int i, int i2) {
            ParsableByteArray parsableByteArray;
            int length;
            TrackEncryptionBox trackEncryptionBoxFlutterError = FlutterError();
            if (trackEncryptionBoxFlutterError == null) {
                return 0;
            }
            if (trackEncryptionBoxFlutterError.FlutterError != 0) {
                parsableByteArray = this.WakelockPlusApi.ToggleMessageCompanion;
                length = trackEncryptionBoxFlutterError.FlutterError;
            } else {
                byte[] bArr = (byte[]) Util.ColorUtilsCompanion(trackEncryptionBoxFlutterError.ColorUtilsCompanion);
                ParsableByteArray parsableByteArray2 = this.ArtificialStackFrames;
                int length2 = bArr.length;
                parsableByteArray2.IsEnabledMessage = bArr;
                parsableByteArray2.ColorUtilsCompanion = length2;
                parsableByteArray2.ColorUtils = 0;
                parsableByteArray = this.ArtificialStackFrames;
                length = bArr.length;
            }
            TrackFragment trackFragment = this.WakelockPlusApi;
            boolean z = trackFragment.ColorUtilsCompanion && trackFragment.WakelockPlusApiCodec[this.ColorUtils];
            boolean z2 = z || i2 != 0;
            this.WakelockPlusApiCompanioncodec2.IsEnabledMessage[0] = (byte) ((z2 ? 128 : 0) | length);
            ParsableByteArray parsableByteArray3 = this.WakelockPlusApiCompanioncodec2;
            Assertions.ColorUtilsCompanion(parsableByteArray3.ColorUtilsCompanion >= 0);
            parsableByteArray3.ColorUtils = 0;
            this.ToggleMessageCompanion.IsEnabledMessage(this.WakelockPlusApiCompanioncodec2, 1, 1);
            this.ToggleMessageCompanion.IsEnabledMessage(parsableByteArray, length, 1);
            if (!z2) {
                return length + 1;
            }
            if (!z) {
                this.Messages_gKt.ColorUtilsCompanion(8);
                byte[] bArr2 = this.Messages_gKt.IsEnabledMessage;
                bArr2[0] = 0;
                bArr2[1] = 1;
                bArr2[2] = (byte) ((i2 >> 8) & 255);
                bArr2[3] = (byte) (i2 & 255);
                bArr2[4] = (byte) ((i >> 24) & 255);
                bArr2[5] = (byte) ((i >> 16) & 255);
                bArr2[6] = (byte) ((i >> 8) & 255);
                bArr2[7] = (byte) (i & 255);
                this.ToggleMessageCompanion.IsEnabledMessage(this.Messages_gKt, 8, 1);
                return length + 9;
            }
            ParsableByteArray parsableByteArray4 = this.WakelockPlusApi.ToggleMessageCompanion;
            int i_CREATION = parsableByteArray4._CREATION();
            parsableByteArray4.IsEnabledMessageCompanion(-2);
            int i3 = (i_CREATION * 6) + 2;
            if (i2 != 0) {
                this.Messages_gKt.ColorUtilsCompanion(i3);
                byte[] bArr3 = this.Messages_gKt.IsEnabledMessage;
                parsableByteArray4.IsEnabledMessageCompanion(bArr3, 0, i3);
                int i4 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
                bArr3[2] = (byte) ((i4 >> 8) & 255);
                bArr3[3] = (byte) (i4 & 255);
                parsableByteArray4 = this.Messages_gKt;
            }
            this.ToggleMessageCompanion.IsEnabledMessage(parsableByteArray4, i3, 1);
            return length + 1 + i3;
        }

        public final TrackEncryptionBox FlutterError() {
            TrackEncryptionBox trackEncryptionBox;
            if (!this.FlutterError) {
                return null;
            }
            int i = ((DefaultSampleValues) Util.ColorUtilsCompanion(this.WakelockPlusApi.ColorUtils)).ColorUtilsCompanion;
            if (this.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                trackEncryptionBox = this.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1;
            } else {
                TrackEncryptionBox[] trackEncryptionBoxArr = this.ToggleMessage.ToggleMessageCompanion.WakelockPlusApiCompanion;
                trackEncryptionBox = trackEncryptionBoxArr == null ? null : trackEncryptionBoxArr[i];
            }
            if (trackEncryptionBox == null || !trackEncryptionBox.ColorUtils) {
                return null;
            }
            return trackEncryptionBox;
        }

        public final void ColorUtils() {
            TrackFragment trackFragment = this.WakelockPlusApi;
            trackFragment._CREATION = 0;
            trackFragment.ToggleMessage = 0L;
            trackFragment.WakelockPlusApi = false;
            trackFragment.ColorUtilsCompanion = false;
            trackFragment.WakelockPlusApiCompanion = false;
            trackFragment.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
            this.ColorUtils = 0;
            this.IsEnabledMessageCompanion = 0;
            this.ColorUtilsCompanion = 0;
            this.WakelockPlusApiCompanion = 0;
            this.FlutterError = false;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* bridge */ /* synthetic */ List IsEnabledMessage() {
        return this.ICustomTabsServiceDefault;
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ Extractor ColorUtils() {
        return Extractor.CC.ColorUtilsCompanion(this);
    }
}
