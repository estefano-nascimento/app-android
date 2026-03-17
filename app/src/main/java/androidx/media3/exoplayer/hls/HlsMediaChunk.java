package androidx.media3.exoplayer.hls;

import android.net.Uri;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.UriUtil;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSourceUtil;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.hls.HlsChunkSource;
import androidx.media3.exoplayer.hls.HlsSampleStreamWrapper;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.DefaultExtractorInput;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import androidx.media3.extractor.metadata.id3.PrivFrame;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
final class HlsMediaChunk extends MediaChunk {
    private static final AtomicInteger ICustomTabsService = new AtomicInteger();
    boolean ColorUtils;
    HlsSampleStreamWrapper ColorUtilsCompanion;
    boolean FlutterError;
    private HlsMediaChunkExtractor ICustomTabsCallbackStub;
    private final boolean ICustomTabsCallbackStubProxy;
    private final DrmInitData ICustomTabsCallback_Parcel;
    private final HlsExtractorFactory ICustomTabsServiceDefault;
    private final boolean ICustomTabsServiceStub;
    private final DataSource ICustomTabsServiceStubProxy;
    private boolean ICustomTabsService_Parcel;
    private final Id3Decoder IEngagementSignalsCallback;
    private final DataSpec IEngagementSignalsCallbackDefault;
    private int IEngagementSignalsCallbackStub;
    private final boolean IEngagementSignalsCallbackStubProxy;
    private volatile boolean IEngagementSignalsCallback_Parcel;
    private final List<Format> IPostMessageService;
    private final boolean IPostMessageServiceDefault;
    private final TimestampAdjuster IPostMessageServiceStub;
    private final ParsableByteArray IPostMessageServiceStubProxy;
    private final PlayerId IPostMessageService_Parcel;
    private final HlsMediaChunkExtractor ITrustedWebActivityCallback;
    private final long ITrustedWebActivityCallbackDefault;
    boolean IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    public final int Messages_gKt;
    ImmutableList<Integer> ToggleMessage;
    public final boolean ToggleMessageCompanion;
    public final Uri WakelockPlusApi;
    public final int WakelockPlusApiCompanion;

    public static HlsMediaChunk IsEnabledMessageCompanion(HlsExtractorFactory hlsExtractorFactory, DataSource dataSource, Format format, long j, HlsMediaPlaylist hlsMediaPlaylist, HlsChunkSource.SegmentBaseHolder segmentBaseHolder, Uri uri, List<Format> list, int i, Object obj, boolean z, TimestampAdjusterProvider timestampAdjusterProvider, long j2, HlsMediaChunk hlsMediaChunk, byte[] bArr, byte[] bArr2, boolean z2, PlayerId playerId, CmcdData.Factory factory) {
        DataSource aes128DataSource;
        DataSource dataSource2;
        DataSpec dataSpec;
        DataSpec dataSpecColorUtils;
        boolean z3;
        Id3Decoder id3Decoder;
        ParsableByteArray parsableByteArray;
        HlsMediaChunkExtractor hlsMediaChunkExtractor;
        DataSource aes128DataSource2 = dataSource;
        HlsMediaPlaylist.SegmentBase segmentBase = segmentBaseHolder.IsEnabledMessageCompanion;
        DataSpec.Builder builder = new DataSpec.Builder();
        builder.ToggleMessage = UriUtil.IsEnabledMessageCompanion(hlsMediaPlaylist.ICustomTabsCallback, segmentBase.WakelockPlusApiCompanionExternalSyntheticLambda0);
        builder.WakelockPlusApiCompanion = segmentBase.ColorUtils;
        builder.WakelockPlusApi = segmentBase.IsEnabledMessage;
        builder.FlutterError = segmentBaseHolder.IsEnabledMessage ? 8 : 0;
        DataSpec dataSpecColorUtils2 = builder.ColorUtils();
        if (factory != null) {
            long j3 = segmentBase.Messages_gKt;
            Assertions.ColorUtilsCompanion(j3 >= 0);
            factory.ColorUtilsCompanion = j3;
            dataSpecColorUtils2 = factory.IsEnabledMessageCompanion().IsEnabledMessageCompanion(dataSpecColorUtils2);
        }
        DataSpec dataSpec2 = dataSpecColorUtils2;
        boolean z4 = bArr != null;
        byte[] bArrIsEnabledMessageCompanion = z4 ? IsEnabledMessageCompanion((String) Assertions.FlutterError(segmentBase.WakelockPlusApiCompanion)) : null;
        if (bArr != null) {
            Assertions.FlutterError(bArrIsEnabledMessageCompanion);
            aes128DataSource = new Aes128DataSource(aes128DataSource2, bArr, bArrIsEnabledMessageCompanion);
        } else {
            aes128DataSource = aes128DataSource2;
        }
        HlsMediaPlaylist.Segment segment = segmentBase.WakelockPlusApiCodec;
        if (segment != null) {
            boolean z5 = bArr2 != null;
            byte[] bArrIsEnabledMessageCompanion2 = z5 ? IsEnabledMessageCompanion((String) Assertions.FlutterError(segment.WakelockPlusApiCompanion)) : null;
            Uri uriIsEnabledMessageCompanion = UriUtil.IsEnabledMessageCompanion(hlsMediaPlaylist.ICustomTabsCallback, segment.WakelockPlusApiCompanionExternalSyntheticLambda0);
            DataSpec.Builder builder2 = new DataSpec.Builder();
            builder2.ToggleMessage = uriIsEnabledMessageCompanion;
            dataSource2 = aes128DataSource;
            dataSpec = dataSpec2;
            builder2.WakelockPlusApiCompanion = segment.ColorUtils;
            builder2.WakelockPlusApi = segment.IsEnabledMessage;
            dataSpecColorUtils = builder2.ColorUtils();
            if (factory != null) {
                factory.FlutterError = "i";
                dataSpecColorUtils = factory.IsEnabledMessageCompanion().IsEnabledMessageCompanion(dataSpecColorUtils);
            }
            if (bArr2 != null) {
                Assertions.FlutterError(bArrIsEnabledMessageCompanion2);
                aes128DataSource2 = new Aes128DataSource(aes128DataSource2, bArr2, bArrIsEnabledMessageCompanion2);
            }
            z3 = z5;
        } else {
            dataSource2 = aes128DataSource;
            dataSpec = dataSpec2;
            aes128DataSource2 = null;
            dataSpecColorUtils = null;
            z3 = false;
        }
        long j4 = j + segmentBase.WakelockPlusApiCompanionExternalSyntheticLambda1;
        long j5 = segmentBase.Messages_gKt;
        int i2 = hlsMediaPlaylist.IsEnabledMessage + segmentBase.ArtificialStackFrames;
        if (hlsMediaChunk != null) {
            DataSpec dataSpec3 = hlsMediaChunk.IEngagementSignalsCallbackDefault;
            boolean z6 = dataSpecColorUtils == dataSpec3 || (dataSpecColorUtils != null && dataSpec3 != null && dataSpecColorUtils.WakelockPlusApi.equals(hlsMediaChunk.IEngagementSignalsCallbackDefault.WakelockPlusApi) && dataSpecColorUtils.ToggleMessage == hlsMediaChunk.IEngagementSignalsCallbackDefault.ToggleMessage);
            boolean z7 = uri.equals(hlsMediaChunk.WakelockPlusApi) && hlsMediaChunk.IsEnabledMessage;
            id3Decoder = hlsMediaChunk.IEngagementSignalsCallback;
            parsableByteArray = hlsMediaChunk.IPostMessageServiceStubProxy;
            hlsMediaChunkExtractor = (z6 && z7 && !hlsMediaChunk.FlutterError && hlsMediaChunk.IsEnabledMessageCompanion == i2) ? hlsMediaChunk.ICustomTabsCallbackStub : null;
        } else {
            id3Decoder = new Id3Decoder();
            parsableByteArray = new ParsableByteArray(10);
            hlsMediaChunkExtractor = null;
        }
        long j6 = segmentBaseHolder.ColorUtils;
        int i3 = segmentBaseHolder.FlutterError;
        boolean z8 = segmentBaseHolder.IsEnabledMessage;
        boolean z9 = segmentBase.ToggleMessageCompanion;
        long j7 = j4 + j5;
        boolean z10 = !z8;
        TimestampAdjuster timestampAdjuster = timestampAdjusterProvider.IsEnabledMessage.get(i2);
        if (timestampAdjuster == null) {
            timestampAdjuster = new TimestampAdjuster(com.appsamurai.storyly.exoplayer2.common.util.TimestampAdjuster.MODE_SHARED);
            timestampAdjusterProvider.IsEnabledMessage.put(i2, timestampAdjuster);
        }
        return new HlsMediaChunk(hlsExtractorFactory, dataSource2, dataSpec, format, z4, aes128DataSource2, dataSpecColorUtils, z3, uri, list, i, obj, j4, j7, j6, i3, z10, i2, z9, z, timestampAdjuster, j2, segmentBase.ToggleMessage, hlsMediaChunkExtractor, id3Decoder, parsableByteArray, z2, playerId);
    }

    public static boolean FlutterError(HlsMediaChunk hlsMediaChunk, Uri uri, HlsMediaPlaylist hlsMediaPlaylist, HlsChunkSource.SegmentBaseHolder segmentBaseHolder, long j) {
        if (hlsMediaChunk == null) {
            return false;
        }
        if (uri.equals(hlsMediaChunk.WakelockPlusApi) && hlsMediaChunk.IsEnabledMessage) {
            return false;
        }
        long j2 = segmentBaseHolder.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (!(segmentBaseHolder.IsEnabledMessageCompanion instanceof HlsMediaPlaylist.Part) ? hlsMediaPlaylist.ICustomTabsCallbackStubProxy : !(!((HlsMediaPlaylist.Part) segmentBaseHolder.IsEnabledMessageCompanion).ColorUtilsCompanion && (segmentBaseHolder.FlutterError != 0 || !hlsMediaPlaylist.ICustomTabsCallbackStubProxy))) {
            if (j + j2 >= hlsMediaChunk.WakelockPlusApiCodec) {
                return false;
            }
        }
        return true;
    }

    private HlsMediaChunk(HlsExtractorFactory hlsExtractorFactory, DataSource dataSource, DataSpec dataSpec, Format format, boolean z, DataSource dataSource2, DataSpec dataSpec2, boolean z2, Uri uri, List<Format> list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, TimestampAdjuster timestampAdjuster, long j4, DrmInitData drmInitData, HlsMediaChunkExtractor hlsMediaChunkExtractor, Id3Decoder id3Decoder, ParsableByteArray parsableByteArray, boolean z6, PlayerId playerId) {
        super(dataSource, dataSpec, format, i, obj, j, j2, j3);
        this.IPostMessageServiceDefault = z;
        this.WakelockPlusApiCompanion = i2;
        this.ColorUtils = z3;
        this.IsEnabledMessageCompanion = i3;
        this.IEngagementSignalsCallbackDefault = dataSpec2;
        this.ICustomTabsServiceStubProxy = dataSource2;
        this.ICustomTabsService_Parcel = dataSpec2 != null;
        this.ICustomTabsServiceStub = z2;
        this.WakelockPlusApi = uri;
        this.IEngagementSignalsCallbackStubProxy = z5;
        this.IPostMessageServiceStub = timestampAdjuster;
        this.ITrustedWebActivityCallbackDefault = j4;
        this.ICustomTabsCallbackStubProxy = z4;
        this.ICustomTabsServiceDefault = hlsExtractorFactory;
        this.IPostMessageService = list;
        this.ICustomTabsCallback_Parcel = drmInitData;
        this.ITrustedWebActivityCallback = hlsMediaChunkExtractor;
        this.IEngagementSignalsCallback = id3Decoder;
        this.IPostMessageServiceStubProxy = parsableByteArray;
        this.ToggleMessageCompanion = z6;
        this.IPostMessageService_Parcel = playerId;
        this.ToggleMessage = ImmutableList.of();
        this.Messages_gKt = ICustomTabsService.getAndIncrement();
    }

    public final int IsEnabledMessage(int i) {
        Assertions.FlutterError(!this.ToggleMessageCompanion);
        if (i >= this.ToggleMessage.size()) {
            return 0;
        }
        return this.ToggleMessage.get(i).intValue();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void IsEnabledMessage() throws IOException {
        HlsMediaChunkExtractor hlsMediaChunkExtractor;
        Assertions.FlutterError(this.ColorUtilsCompanion);
        if (this.ICustomTabsCallbackStub == null && (hlsMediaChunkExtractor = this.ITrustedWebActivityCallback) != null && hlsMediaChunkExtractor.IsEnabledMessage()) {
            this.ICustomTabsCallbackStub = this.ITrustedWebActivityCallback;
            this.ICustomTabsService_Parcel = false;
        }
        if (this.ICustomTabsService_Parcel) {
            Assertions.FlutterError(this.ICustomTabsServiceStubProxy);
            Assertions.FlutterError(this.IEngagementSignalsCallbackDefault);
            IsEnabledMessage(this.ICustomTabsServiceStubProxy, this.IEngagementSignalsCallbackDefault, this.ICustomTabsServiceStub, false);
            this.IEngagementSignalsCallbackStub = 0;
            this.ICustomTabsService_Parcel = false;
        }
        if (this.IEngagementSignalsCallback_Parcel) {
            return;
        }
        if (!this.ICustomTabsCallbackStubProxy) {
            IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.IPostMessageServiceDefault, true);
        }
        this.IsEnabledMessage = !this.IEngagementSignalsCallback_Parcel;
    }

    @RequiresNonNull
    private void IsEnabledMessage(DataSource dataSource, DataSpec dataSpec, boolean z, boolean z2) throws IOException {
        DataSpec dataSpecIsEnabledMessage;
        long jColorUtilsCompanion;
        if (z) {
            z = this.IEngagementSignalsCallbackStub != 0;
            dataSpecIsEnabledMessage = dataSpec;
        } else {
            long j = this.IEngagementSignalsCallbackStub;
            long j2 = dataSpec.ToggleMessageCompanion;
            dataSpecIsEnabledMessage = dataSpec.IsEnabledMessage(j, j2 != -1 ? j2 - j : -1L);
        }
        try {
            DefaultExtractorInput defaultExtractorInputFlutterError = FlutterError(dataSource, dataSpecIsEnabledMessage, z2);
            if (z) {
                defaultExtractorInputFlutterError.IsEnabledMessageCompanion(this.IEngagementSignalsCallbackStub);
            }
            while (!this.IEngagementSignalsCallback_Parcel && this.ICustomTabsCallbackStub.ColorUtils(defaultExtractorInputFlutterError)) {
                try {
                    try {
                    } catch (Throwable th) {
                        this.IEngagementSignalsCallbackStub = (int) (defaultExtractorInputFlutterError.ColorUtilsCompanion() - dataSpec.ToggleMessage);
                        throw th;
                    }
                } catch (EOFException e) {
                    if ((this.ICustomTabsCallback.write & 16384) != 0) {
                        this.ICustomTabsCallbackStub.ColorUtilsCompanion();
                        jColorUtilsCompanion = defaultExtractorInputFlutterError.ColorUtilsCompanion();
                    } else {
                        throw e;
                    }
                }
            }
            jColorUtilsCompanion = defaultExtractorInputFlutterError.ColorUtilsCompanion();
            this.IEngagementSignalsCallbackStub = (int) (jColorUtilsCompanion - dataSpec.ToggleMessage);
        } finally {
            DataSourceUtil.ColorUtilsCompanion(dataSource);
        }
    }

    @EnsuresNonNull
    @RequiresNonNull
    private DefaultExtractorInput FlutterError(DataSource dataSource, DataSpec dataSpec, boolean z) throws Throwable {
        HlsMediaChunkExtractor hlsMediaChunkExtractorIsEnabledMessage;
        long jFlutterError;
        long jColorUtilsCompanion = dataSource.ColorUtilsCompanion(dataSpec);
        if (z) {
            try {
                this.IPostMessageServiceStub.ColorUtilsCompanion(this.IEngagementSignalsCallbackStubProxy, this.ArtificialStackFrames, this.ITrustedWebActivityCallbackDefault);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e) {
                throw new IOException(e);
            }
        }
        DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(dataSource, dataSpec.ToggleMessage, jColorUtilsCompanion);
        int i = 0;
        if (this.ICustomTabsCallbackStub == null) {
            long jFlutterError2 = FlutterError(defaultExtractorInput);
            defaultExtractorInput.IsEnabledMessageCompanion = 0;
            HlsMediaChunkExtractor hlsMediaChunkExtractor = this.ITrustedWebActivityCallback;
            if (hlsMediaChunkExtractor != null) {
                hlsMediaChunkExtractorIsEnabledMessage = hlsMediaChunkExtractor.FlutterError();
            } else {
                hlsMediaChunkExtractorIsEnabledMessage = this.ICustomTabsServiceDefault.IsEnabledMessage(dataSpec.WakelockPlusApi, this.ICustomTabsCallback, this.IPostMessageService, this.IPostMessageServiceStub, dataSource.ColorUtils(), defaultExtractorInput, this.IPostMessageService_Parcel);
            }
            this.ICustomTabsCallbackStub = hlsMediaChunkExtractorIsEnabledMessage;
            if (hlsMediaChunkExtractorIsEnabledMessage.IsEnabledMessageCompanion()) {
                HlsSampleStreamWrapper hlsSampleStreamWrapper = this.ColorUtilsCompanion;
                if (jFlutterError2 != C.TIME_UNSET) {
                    jFlutterError = this.IPostMessageServiceStub.FlutterError(jFlutterError2);
                } else {
                    jFlutterError = this.ArtificialStackFrames;
                }
                hlsSampleStreamWrapper.ColorUtilsCompanion(jFlutterError);
            } else {
                this.ColorUtilsCompanion.ColorUtilsCompanion(0L);
            }
            this.ColorUtilsCompanion.ICustomTabsService.clear();
            this.ICustomTabsCallbackStub.FlutterError(this.ColorUtilsCompanion);
        }
        HlsSampleStreamWrapper hlsSampleStreamWrapper2 = this.ColorUtilsCompanion;
        DrmInitData drmInitData = this.ICustomTabsCallback_Parcel;
        if (!Util.IsEnabledMessageCompanion(hlsSampleStreamWrapper2.ColorUtilsCompanion, drmInitData)) {
            hlsSampleStreamWrapper2.ColorUtilsCompanion = drmInitData;
            while (true) {
                HlsSampleStreamWrapper.HlsSampleQueue[] hlsSampleQueueArr = hlsSampleStreamWrapper2.ICustomTabsServiceDefault;
                if (i >= hlsSampleQueueArr.length) {
                    break;
                }
                if (hlsSampleStreamWrapper2.ICustomTabsCallbackStub[i]) {
                    hlsSampleQueueArr[i].IsEnabledMessageCompanion(drmInitData);
                }
                i++;
            }
        }
        return defaultExtractorInput;
    }

    private long FlutterError(ExtractorInput extractorInput) throws Throwable {
        extractorInput.IsEnabledMessageCompanion();
        try {
            this.IPostMessageServiceStubProxy.ColorUtilsCompanion(10);
            extractorInput.IsEnabledMessageCompanion(this.IPostMessageServiceStubProxy.IsEnabledMessage, 0, 10);
        } catch (EOFException unused) {
        }
        if (this.IPostMessageServiceStubProxy.CoroutineDebuggingKt() != 4801587) {
            return C.TIME_UNSET;
        }
        this.IPostMessageServiceStubProxy.IsEnabledMessageCompanion(3);
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = this.IPostMessageServiceStubProxy.WakelockPlusApiCompanionExternalSyntheticLambda0();
        int i = iWakelockPlusApiCompanionExternalSyntheticLambda0 + 10;
        if (i > this.IPostMessageServiceStubProxy.IsEnabledMessage.length) {
            byte[] bArr = this.IPostMessageServiceStubProxy.IsEnabledMessage;
            this.IPostMessageServiceStubProxy.ColorUtilsCompanion(i);
            System.arraycopy(bArr, 0, this.IPostMessageServiceStubProxy.IsEnabledMessage, 0, 10);
        }
        extractorInput.IsEnabledMessageCompanion(this.IPostMessageServiceStubProxy.IsEnabledMessage, 10, iWakelockPlusApiCompanionExternalSyntheticLambda0);
        Metadata metadataFlutterError = this.IEngagementSignalsCallback.FlutterError(this.IPostMessageServiceStubProxy.IsEnabledMessage, iWakelockPlusApiCompanionExternalSyntheticLambda0);
        if (metadataFlutterError == null) {
            return C.TIME_UNSET;
        }
        int length = metadataFlutterError.entries.length;
        for (int i2 = 0; i2 < length; i2++) {
            Metadata.Entry entry = metadataFlutterError.entries[i2];
            if (entry instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) entry;
                if (com.appsamurai.storyly.exoplayer2.hls.HlsMediaChunk.PRIV_TIMESTAMP_FRAME_OWNER.equals(privFrame.owner)) {
                    System.arraycopy(privFrame.privateData, 0, this.IPostMessageServiceStubProxy.IsEnabledMessage, 0, 8);
                    ParsableByteArray parsableByteArray = this.IPostMessageServiceStubProxy;
                    Assertions.ColorUtilsCompanion(parsableByteArray.ColorUtilsCompanion >= 0);
                    parsableByteArray.ColorUtils = 0;
                    ParsableByteArray parsableByteArray2 = this.IPostMessageServiceStubProxy;
                    Assertions.ColorUtilsCompanion(8 <= parsableByteArray2.IsEnabledMessage.length);
                    parsableByteArray2.ColorUtilsCompanion = 8;
                    return this.IPostMessageServiceStubProxy.WakelockPlusApi() & 8589934591L;
                }
            }
        }
        return C.TIME_UNSET;
    }

    private static byte[] IsEnabledMessageCompanion(String str) {
        if (Ascii.toLowerCase(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // androidx.media3.exoplayer.source.chunk.MediaChunk
    public final boolean ColorUtils() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Loadable
    public final void FlutterError() {
        this.IEngagementSignalsCallback_Parcel = true;
    }
}
