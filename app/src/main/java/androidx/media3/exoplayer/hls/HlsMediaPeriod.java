package androidx.media3.exoplayer.hls;

import android.net.Uri;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Label;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.hls.HlsSampleStreamWrapper;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.source.TrackGroupArray$$ExternalSyntheticLambda0;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class HlsMediaPeriod implements MediaPeriod, HlsPlaylistTracker.PlaylistEventListener {
    private final HlsExtractorFactory ArtificialStackFrames;
    MediaPeriod.Callback ColorUtils;
    private final Allocator ColorUtilsCompanion;
    private final boolean FlutterError;
    private final TransferListener ICustomTabsCallback;
    private final int ICustomTabsCallbackDefault;
    private final long ICustomTabsCallbackStubProxy;
    private final PlayerId ICustomTabsService;
    private TrackGroupArray ICustomTabsServiceStub;
    private final boolean ICustomTabsService_Parcel;
    final HlsPlaylistTracker IsEnabledMessageCompanion;
    private final HlsDataSourceFactory Messages_gKt;
    private final CompositeSequenceableLoaderFactory ToggleMessage;
    private int ToggleMessageCompanion;
    private SequenceableLoader WakelockPlusApi;
    private final CmcdConfiguration WakelockPlusApiCompanion;
    private final MediaSourceEventListener.EventDispatcher WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final DrmSessionEventListener.EventDispatcher WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final DrmSessionManager WakelockPlusApiCompanioncodec2;
    private final LoadErrorHandlingPolicy _BOUNDARY;
    private int _CREATION;
    private final HlsSampleStreamWrapper.Callback ICustomTabsServiceDefault = new SampleStreamWrapperCallback(this, 0);
    private final IdentityHashMap<SampleStream, Integer> ICustomTabsCallback_Parcel = new IdentityHashMap<>();
    private final TimestampAdjusterProvider ICustomTabsCallbackStub = new TimestampAdjusterProvider();
    HlsSampleStreamWrapper[] IsEnabledMessage = new HlsSampleStreamWrapper[0];
    private HlsSampleStreamWrapper[] WakelockPlusApiCodec = new HlsSampleStreamWrapper[0];
    private int[][] CoroutineDebuggingKt = new int[0][];

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long ToggleMessageCompanion() {
        return C.TIME_UNSET;
    }

    static /* synthetic */ int IsEnabledMessage(HlsMediaPeriod hlsMediaPeriod) {
        int i = hlsMediaPeriod._CREATION - 1;
        hlsMediaPeriod._CREATION = i;
        return i;
    }

    public HlsMediaPeriod(HlsExtractorFactory hlsExtractorFactory, HlsPlaylistTracker hlsPlaylistTracker, HlsDataSourceFactory hlsDataSourceFactory, TransferListener transferListener, CmcdConfiguration cmcdConfiguration, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, Allocator allocator, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, boolean z, int i, boolean z2, PlayerId playerId, long j) {
        this.ArtificialStackFrames = hlsExtractorFactory;
        this.IsEnabledMessageCompanion = hlsPlaylistTracker;
        this.Messages_gKt = hlsDataSourceFactory;
        this.ICustomTabsCallback = transferListener;
        this.WakelockPlusApiCompanion = cmcdConfiguration;
        this.WakelockPlusApiCompanioncodec2 = drmSessionManager;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = eventDispatcher;
        this._BOUNDARY = loadErrorHandlingPolicy;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = eventDispatcher2;
        this.ColorUtilsCompanion = allocator;
        this.ToggleMessage = compositeSequenceableLoaderFactory;
        this.FlutterError = z;
        this.ICustomTabsCallbackDefault = i;
        this.ICustomTabsService_Parcel = z2;
        this.ICustomTabsService = playerId;
        this.ICustomTabsCallbackStubProxy = j;
        this.WakelockPlusApi = compositeSequenceableLoaderFactory.FlutterError();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x026a  */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r25v0, types: [androidx.media3.exoplayer.hls.HlsMediaPeriod, androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker$PlaylistEventListener] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v51, types: [java.util.AbstractMap, java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.Map] */
    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(androidx.media3.exoplayer.source.MediaPeriod.Callback r26, long r27) {
        /*
            Method dump skipped, instruction units count: 1143
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.hls.HlsMediaPeriod.IsEnabledMessage(androidx.media3.exoplayer.source.MediaPeriod$Callback, long):void");
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessageCompanion() throws IOException {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.IsEnabledMessage) {
            hlsSampleStreamWrapper.ToggleMessageCompanion.FlutterError(Integer.MIN_VALUE);
            hlsSampleStreamWrapper.FlutterError.ColorUtils();
            if (hlsSampleStreamWrapper.ArtificialStackFrames && !hlsSampleStreamWrapper.CoroutineDebuggingKt) {
                throw ParserException.ColorUtils("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray FlutterError() {
        return (TrackGroupArray) Assertions.FlutterError(this.ICustomTabsServiceStub);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0350  */
    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long IsEnabledMessageCompanion(androidx.media3.exoplayer.trackselection.ExoTrackSelection[] r39, boolean[] r40, androidx.media3.exoplayer.source.SampleStream[] r41, boolean[] r42, long r43) {
        /*
            Method dump skipped, instruction units count: 941
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.hls.HlsMediaPeriod.IsEnabledMessageCompanion(androidx.media3.exoplayer.trackselection.ExoTrackSelection[], boolean[], androidx.media3.exoplayer.source.SampleStream[], boolean[], long):long");
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void ColorUtilsCompanion(long j, boolean z) {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.WakelockPlusApiCodec) {
            if (hlsSampleStreamWrapper.IEngagementSignalsCallback && hlsSampleStreamWrapper.WakelockPlusApiCodec == C.TIME_UNSET) {
                int length = hlsSampleStreamWrapper.ICustomTabsServiceDefault.length;
                for (int i = 0; i < length; i++) {
                    hlsSampleStreamWrapper.ICustomTabsServiceDefault[i].ColorUtilsCompanion(j, z, hlsSampleStreamWrapper.ICustomTabsServiceStub[i]);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
        this.WakelockPlusApi.IsEnabledMessageCompanion(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        if (this.ICustomTabsServiceStub == null) {
            for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.IsEnabledMessage) {
                hlsSampleStreamWrapper.FlutterError();
            }
            return false;
        }
        return this.WakelockPlusApi.FlutterError(loadingInfo);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        return this.WakelockPlusApi.A_();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        return this.WakelockPlusApi.IsEnabledMessage();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        return this.WakelockPlusApi.ColorUtils();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessage(long j) {
        HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr = this.WakelockPlusApiCodec;
        if (hlsSampleStreamWrapperArr.length > 0) {
            boolean zIsEnabledMessageCompanion = hlsSampleStreamWrapperArr[0].IsEnabledMessageCompanion(j, false);
            int i = 1;
            while (true) {
                HlsSampleStreamWrapper[] hlsSampleStreamWrapperArr2 = this.WakelockPlusApiCodec;
                if (i >= hlsSampleStreamWrapperArr2.length) {
                    break;
                }
                hlsSampleStreamWrapperArr2[i].IsEnabledMessageCompanion(j, zIsEnabledMessageCompanion);
                i++;
            }
            if (zIsEnabledMessageCompanion) {
                this.ICustomTabsCallbackStub.IsEnabledMessage.clear();
            }
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long FlutterError(long j, SeekParameters seekParameters) {
        for (HlsSampleStreamWrapper hlsSampleStreamWrapper : this.WakelockPlusApiCodec) {
            if (hlsSampleStreamWrapper.ICustomTabsCallback == 2) {
                HlsChunkSource hlsChunkSource = hlsSampleStreamWrapper.FlutterError;
                int iFlutterError = hlsChunkSource.ICustomTabsService.FlutterError();
                Uri[] uriArr = hlsChunkSource.WakelockPlusApiCompanionExternalSyntheticLambda0;
                HlsMediaPlaylist hlsMediaPlaylistColorUtilsCompanion = (iFlutterError >= uriArr.length || iFlutterError == -1) ? null : hlsChunkSource.WakelockPlusApiCodec.ColorUtilsCompanion(uriArr[hlsChunkSource.ICustomTabsService.WakelockPlusApi()], true);
                if (hlsMediaPlaylistColorUtilsCompanion == null || hlsMediaPlaylistColorUtilsCompanion.ArtificialStackFrames.isEmpty() || !hlsMediaPlaylistColorUtilsCompanion.ICustomTabsCallbackStubProxy) {
                    return j;
                }
                long jColorUtilsCompanion = hlsMediaPlaylistColorUtilsCompanion._CREATION - hlsChunkSource.WakelockPlusApiCodec.ColorUtilsCompanion();
                long j2 = j - jColorUtilsCompanion;
                int iIsEnabledMessageCompanion = Util.IsEnabledMessageCompanion((List<? extends Comparable<? super Long>>) hlsMediaPlaylistColorUtilsCompanion.ArtificialStackFrames, Long.valueOf(j2), true, true);
                long j3 = hlsMediaPlaylistColorUtilsCompanion.ArtificialStackFrames.get(iIsEnabledMessageCompanion).WakelockPlusApiCompanionExternalSyntheticLambda1;
                return seekParameters.ColorUtilsCompanion(j2, j3, iIsEnabledMessageCompanion != hlsMediaPlaylistColorUtilsCompanion.ArtificialStackFrames.size() - 1 ? hlsMediaPlaylistColorUtilsCompanion.ArtificialStackFrames.get(iIsEnabledMessageCompanion + 1).WakelockPlusApiCompanionExternalSyntheticLambda1 : j3) + jColorUtilsCompanion;
            }
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
    public final void WakelockPlusApi() {
        for (final HlsSampleStreamWrapper hlsSampleStreamWrapper : this.IsEnabledMessage) {
            if (!hlsSampleStreamWrapper.WakelockPlusApiCompanionExternalSyntheticLambda1.isEmpty()) {
                final HlsMediaChunk hlsMediaChunk = (HlsMediaChunk) Iterables.getLast(hlsSampleStreamWrapper.WakelockPlusApiCompanionExternalSyntheticLambda1);
                int iIsEnabledMessage = hlsSampleStreamWrapper.FlutterError.IsEnabledMessage(hlsMediaChunk);
                if (iIsEnabledMessage == 1) {
                    hlsMediaChunk.ColorUtils = true;
                } else if (iIsEnabledMessage == 0) {
                    hlsSampleStreamWrapper.ToggleMessage.post(new Runnable() { // from class: androidx.media3.exoplayer.hls.HlsSampleStreamWrapper$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            hlsSampleStreamWrapper.ColorUtils.IsEnabledMessageCompanion(hlsMediaChunk.WakelockPlusApi);
                        }
                    });
                } else if (iIsEnabledMessage == 2 && !hlsSampleStreamWrapper.ArtificialStackFrames && hlsSampleStreamWrapper.ToggleMessageCompanion.IsEnabledMessage != null) {
                    ((Loader.LoadTask) Assertions.IsEnabledMessageCompanion(hlsSampleStreamWrapper.ToggleMessageCompanion.IsEnabledMessage)).ColorUtils(false);
                }
            }
        }
        this.ColorUtils.ColorUtilsCompanion(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.PlaylistEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtils(android.net.Uri r17, androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy.LoadErrorInfo r18, boolean r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            androidx.media3.exoplayer.hls.HlsSampleStreamWrapper[] r2 = r0.IsEnabledMessage
            int r3 = r2.length
            r6 = 0
            r7 = 1
        L9:
            if (r6 >= r3) goto L8b
            r8 = r2[r6]
            androidx.media3.exoplayer.hls.HlsChunkSource r9 = r8.FlutterError
            android.net.Uri[] r9 = r9.WakelockPlusApiCompanionExternalSyntheticLambda0
            boolean r9 = androidx.media3.common.util.Util.FlutterError(r9, r1)
            if (r9 != 0) goto L1c
            r13 = r18
        L19:
            r4 = 1
            goto L86
        L1c:
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r19 != 0) goto L3d
            androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy r11 = r8.WakelockPlusApi
            androidx.media3.exoplayer.hls.HlsChunkSource r12 = r8.FlutterError
            androidx.media3.exoplayer.trackselection.ExoTrackSelection r12 = r12.ICustomTabsService
            androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy$FallbackOptions r12 = androidx.media3.exoplayer.trackselection.TrackSelectionUtil.IsEnabledMessage(r12)
            r13 = r18
            androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy$FallbackSelection r11 = r11.FlutterError(r12, r13)
            if (r11 == 0) goto L3f
            int r12 = r11.ColorUtils
            r14 = 2
            if (r12 != r14) goto L3f
            long r11 = r11.IsEnabledMessage
            goto L40
        L3d:
            r13 = r18
        L3f:
            r11 = r9
        L40:
            androidx.media3.exoplayer.hls.HlsChunkSource r8 = r8.FlutterError
            r14 = 0
        L43:
            android.net.Uri[] r15 = r8.WakelockPlusApiCompanionExternalSyntheticLambda0
            int r4 = r15.length
            r5 = -1
            if (r14 >= r4) goto L54
            r4 = r15[r14]
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L55
            int r14 = r14 + 1
            goto L43
        L54:
            r14 = r5
        L55:
            if (r14 != r5) goto L58
            goto L80
        L58:
            androidx.media3.exoplayer.trackselection.ExoTrackSelection r4 = r8.ICustomTabsService
            int r4 = r4.ColorUtilsCompanion(r14)
            if (r4 != r5) goto L61
            goto L80
        L61:
            boolean r5 = r8.CoroutineDebuggingKt
            android.net.Uri r14 = r8.IsEnabledMessageCompanion
            boolean r14 = r1.equals(r14)
            r5 = r5 | r14
            r8.CoroutineDebuggingKt = r5
            int r5 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r5 == 0) goto L80
            androidx.media3.exoplayer.trackselection.ExoTrackSelection r5 = r8.ICustomTabsService
            boolean r4 = r5.IsEnabledMessageCompanion(r4, r11)
            if (r4 == 0) goto L85
            androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker r4 = r8.WakelockPlusApiCodec
            boolean r4 = r4.FlutterError(r1, r11)
            if (r4 == 0) goto L85
        L80:
            int r4 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r4 == 0) goto L85
            goto L19
        L85:
            r4 = 0
        L86:
            r7 = r7 & r4
            int r6 = r6 + 1
            goto L9
        L8b:
            androidx.media3.exoplayer.source.MediaPeriod$Callback r1 = r0.ColorUtils
            r1.ColorUtilsCompanion(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.hls.HlsMediaPeriod.ColorUtils(android.net.Uri, androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy$LoadErrorInfo, boolean):boolean");
    }

    private HlsSampleStreamWrapper IsEnabledMessageCompanion(String str, int i, Uri[] uriArr, Format[] formatArr, Format format, List<Format> list, Map<String, DrmInitData> map, long j) {
        return new HlsSampleStreamWrapper(str, i, this.ICustomTabsServiceDefault, new HlsChunkSource(this.ArtificialStackFrames, this.IsEnabledMessageCompanion, uriArr, formatArr, this.Messages_gKt, this.ICustomTabsCallback, this.ICustomTabsCallbackStub, this.ICustomTabsCallbackStubProxy, list, this.ICustomTabsService, this.WakelockPlusApiCompanion), map, this.ColorUtilsCompanion, j, format, this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this._BOUNDARY, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ICustomTabsCallbackDefault);
    }

    private static Format ColorUtilsCompanion(Format format, Format format2, boolean z) {
        Metadata metadata;
        int i;
        int i2;
        String str;
        String str2;
        int i3;
        String str3;
        List<Label> list;
        List<Label> listOf = ImmutableList.of();
        if (format2 != null) {
            str3 = format2.IPostMessageServiceStub;
            metadata = format2.INotificationSideChannelStubProxy;
            i3 = format2.IPostMessageService;
            i = format2.MediaBrowserCompatCallbackHandler;
            i2 = format2.write;
            str = format2.INotificationSideChannel_Parcel;
            str2 = format2.ITrustedWebActivityService_Parcel;
            list = format2.ITrustedWebActivityServiceStubProxy;
        } else {
            String strIsEnabledMessage = Util.IsEnabledMessage(format.IPostMessageServiceStub, 1);
            metadata = format.INotificationSideChannelStubProxy;
            if (z) {
                int i4 = format.IPostMessageService;
                int i5 = format.MediaBrowserCompatCallbackHandler;
                int i6 = format.write;
                String str4 = format.INotificationSideChannel_Parcel;
                String str5 = format.ITrustedWebActivityService_Parcel;
                i3 = i4;
                listOf = format.ITrustedWebActivityServiceStubProxy;
                str2 = str5;
                str = str4;
                i2 = i6;
                i = i5;
            } else {
                i = 0;
                i2 = 0;
                str = null;
                str2 = null;
                i3 = -1;
            }
            List<Label> list2 = listOf;
            str3 = strIsEnabledMessage;
            list = list2;
        }
        String strFlutterError = MimeTypes.FlutterError(str3);
        int i7 = z ? format.IEngagementSignalsCallback_Parcel : -1;
        int i8 = z ? format.IconCompatParcelizer : -1;
        Format.Builder builder = new Format.Builder();
        builder.WakelockPlusApiCompanioncodec2 = format.ITrustedWebActivityServiceStub;
        builder.CoroutineDebuggingKt = str2;
        builder.ICustomTabsCallbackDefault = ImmutableList.copyOf((Collection) list);
        builder.ToggleMessage = MimeTypes.ArtificialStackFrames(format.IPostMessageService_Parcel);
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(strFlutterError);
        builder.ColorUtilsCompanion = str3;
        builder.ICustomTabsCallbackStub = metadata;
        builder.IsEnabledMessageCompanion = i7;
        builder.ICustomTabsServiceDefault = i8;
        builder.FlutterError = i3;
        builder.IEngagementSignalsCallbackStub = i;
        builder.ICustomTabsService_Parcel = i2;
        builder._BOUNDARY = str;
        return new Format(builder, (byte) 0);
    }

    class SampleStreamWrapperCallback implements HlsSampleStreamWrapper.Callback {
        private SampleStreamWrapperCallback() {
        }

        /* synthetic */ SampleStreamWrapperCallback(HlsMediaPeriod hlsMediaPeriod, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
        public final /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
            HlsMediaPeriod.this.ColorUtils.ColorUtilsCompanion(HlsMediaPeriod.this);
        }

        @Override // androidx.media3.exoplayer.hls.HlsSampleStreamWrapper.Callback
        public final void ColorUtils() {
            if (HlsMediaPeriod.IsEnabledMessage(HlsMediaPeriod.this) > 0) {
                return;
            }
            int i = 0;
            for (HlsSampleStreamWrapper hlsSampleStreamWrapper : HlsMediaPeriod.this.IsEnabledMessage) {
                Assertions.FlutterError(hlsSampleStreamWrapper.CoroutineDebuggingKt);
                Assertions.FlutterError(hlsSampleStreamWrapper.ICustomTabsService_Parcel);
                Assertions.FlutterError(hlsSampleStreamWrapper.WakelockPlusApiCompanionExternalSyntheticLambda0);
                i += hlsSampleStreamWrapper.ICustomTabsService_Parcel.ColorUtilsCompanion;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i];
            int i2 = 0;
            for (HlsSampleStreamWrapper hlsSampleStreamWrapper2 : HlsMediaPeriod.this.IsEnabledMessage) {
                Assertions.FlutterError(hlsSampleStreamWrapper2.CoroutineDebuggingKt);
                Assertions.FlutterError(hlsSampleStreamWrapper2.ICustomTabsService_Parcel);
                Assertions.FlutterError(hlsSampleStreamWrapper2.WakelockPlusApiCompanionExternalSyntheticLambda0);
                int i3 = hlsSampleStreamWrapper2.ICustomTabsService_Parcel.ColorUtilsCompanion;
                int i4 = 0;
                while (i4 < i3) {
                    Assertions.FlutterError(hlsSampleStreamWrapper2.CoroutineDebuggingKt);
                    Assertions.FlutterError(hlsSampleStreamWrapper2.ICustomTabsService_Parcel);
                    Assertions.FlutterError(hlsSampleStreamWrapper2.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    trackGroupArr[i2] = hlsSampleStreamWrapper2.ICustomTabsService_Parcel.ColorUtils.get(i4);
                    i4++;
                    i2++;
                }
            }
            HlsMediaPeriod.this.ICustomTabsServiceStub = new TrackGroupArray(trackGroupArr);
            HlsMediaPeriod.this.ColorUtils.ColorUtilsCompanion((MediaPeriod) HlsMediaPeriod.this);
        }

        @Override // androidx.media3.exoplayer.hls.HlsSampleStreamWrapper.Callback
        public final void IsEnabledMessageCompanion(Uri uri) {
            HlsMediaPeriod.this.IsEnabledMessageCompanion.ColorUtils(uri);
        }
    }

    static /* synthetic */ List IsEnabledMessageCompanion(HlsSampleStreamWrapper hlsSampleStreamWrapper) {
        Assertions.FlutterError(hlsSampleStreamWrapper.CoroutineDebuggingKt);
        Assertions.FlutterError(hlsSampleStreamWrapper.ICustomTabsService_Parcel);
        Assertions.FlutterError(hlsSampleStreamWrapper.WakelockPlusApiCompanionExternalSyntheticLambda0);
        return ImmutableList.copyOf((Collection) Lists.transform(hlsSampleStreamWrapper.ICustomTabsService_Parcel.ColorUtils, new TrackGroupArray$$ExternalSyntheticLambda0()));
    }
}
