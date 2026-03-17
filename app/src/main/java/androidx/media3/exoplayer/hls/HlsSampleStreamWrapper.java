package androidx.media3.exoplayer.hls;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseIntArray;
import androidx.media3.common.DataReader;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UriUtil;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.hls.HlsChunkSource;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.source.chunk.Chunk;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelectionUtil;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import androidx.media3.extractor.metadata.emsg.EventMessageDecoder;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
final class HlsSampleStreamWrapper implements Loader.Callback<Chunk>, Loader.ReleaseCallback, SequenceableLoader, ExtractorOutput, SampleQueue.UpstreamFormatChangedListener {
    private static final Set<Integer> IEngagementSignalsCallbackStub = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    boolean ArtificialStackFrames;
    final Callback ColorUtils;
    DrmInitData ColorUtilsCompanion;
    boolean CoroutineDebuggingKt;
    final HlsChunkSource FlutterError;
    int ICustomTabsCallback;
    boolean ICustomTabsCallbackDefault;
    boolean[] ICustomTabsCallbackStub;
    final List<HlsMediaChunk> ICustomTabsCallbackStubProxy;
    boolean ICustomTabsCallback_Parcel;
    Set<Integer> ICustomTabsService;
    HlsSampleQueue[] ICustomTabsServiceDefault;
    boolean[] ICustomTabsServiceStub;
    int[] ICustomTabsServiceStubProxy;
    TrackGroupArray ICustomTabsService_Parcel;
    boolean IEngagementSignalsCallback;
    boolean IEngagementSignalsCallbackDefault;
    private final Allocator IEngagementSignalsCallback_Parcel;
    private HlsMediaChunk INotificationSideChannel;
    private long INotificationSideChannelDefault;
    private final String INotificationSideChannelStub;
    Format IPostMessageService;
    final int IPostMessageServiceDefault;
    private Chunk IPostMessageServiceStub;
    private boolean IPostMessageServiceStubProxy;
    private final DrmSessionManager IPostMessageService_Parcel;
    private TrackOutput ITrustedWebActivityCallback;
    private final DrmSessionEventListener.EventDispatcher ITrustedWebActivityCallbackDefault;
    private final Format ITrustedWebActivityCallbackStub;
    private final Runnable ITrustedWebActivityCallbackStubProxy;
    private final Runnable ITrustedWebActivityService;
    private final int ITrustedWebActivityServiceDefault;
    private final Map<String, DrmInitData> ITrustedWebActivityServiceStub;
    private SparseIntArray ITrustedWebActivityServiceStubProxy;
    Format IsEnabledMessage;
    int IsEnabledMessageCompanion;
    final ArrayList<HlsSampleStream> Messages_gKt;
    private boolean RemoteActionCompatParcelizer;
    final Handler ToggleMessage;
    final LoadErrorHandlingPolicy WakelockPlusApi;
    long WakelockPlusApiCodec;
    long WakelockPlusApiCompanion;
    Set<TrackGroup> WakelockPlusApiCompanionExternalSyntheticLambda0;
    final ArrayList<HlsMediaChunk> WakelockPlusApiCompanionExternalSyntheticLambda1;
    final MediaSourceEventListener.EventDispatcher WakelockPlusApiCompanioncodec2;
    int _BOUNDARY;
    int _CREATION;
    final Loader ToggleMessageCompanion = new Loader("Loader:HlsSampleStreamWrapper");
    private final HlsChunkSource.HlsChunkHolder ITrustedWebActivityCallback_Parcel = new HlsChunkSource.HlsChunkHolder();
    private int[] ITrustedWebActivityService_Parcel = new int[0];

    public interface Callback extends SequenceableLoader.Callback<HlsSampleStreamWrapper> {
        void ColorUtils();

        void IsEnabledMessageCompanion(Uri uri);
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final void IsEnabledMessageCompanion(SeekMap seekMap) {
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ void ColorUtils(Loader.Loadable loadable, long j, long j2) {
        Chunk chunk = (Chunk) loadable;
        this.IPostMessageServiceStub = null;
        HlsChunkSource hlsChunkSource = this.FlutterError;
        if (chunk instanceof HlsChunkSource.EncryptionKeyChunk) {
            HlsChunkSource.EncryptionKeyChunk encryptionKeyChunk = (HlsChunkSource.EncryptionKeyChunk) chunk;
            hlsChunkSource._BOUNDARY = encryptionKeyChunk.ColorUtils;
            hlsChunkSource.Messages_gKt.ColorUtilsCompanion.put((Uri) Assertions.FlutterError(encryptionKeyChunk.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApi), (byte[]) Assertions.FlutterError((byte[]) Assertions.FlutterError(encryptionKeyChunk.FlutterError)));
        }
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.WakelockPlusApiCompanioncodec2, chunk.WakelockPlusApiCompanionExternalSyntheticLambda0, chunk.ToggleMessageCompanion(), chunk.IsEnabledMessageCompanion(), j, j2, chunk.ColorUtilsCompanion());
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApi;
        long j3 = chunk.WakelockPlusApiCompanioncodec2;
        loadErrorHandlingPolicy.ColorUtils();
        this.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(loadEventInfo, chunk.ICustomTabsCallbackDefault, this.IPostMessageServiceDefault, chunk.ICustomTabsCallback, chunk._CREATION, chunk.CoroutineDebuggingKt, chunk.ArtificialStackFrames, chunk.WakelockPlusApiCodec);
        if (!this.CoroutineDebuggingKt) {
            LoadingInfo.Builder builder = new LoadingInfo.Builder();
            builder.ColorUtils = this.WakelockPlusApiCompanion;
            FlutterError(new LoadingInfo(builder, (byte) 0));
            return;
        }
        this.ColorUtils.ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ void IsEnabledMessage(Loader.Loadable loadable, long j, long j2, boolean z) {
        Chunk chunk = (Chunk) loadable;
        this.IPostMessageServiceStub = null;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.WakelockPlusApiCompanioncodec2, chunk.WakelockPlusApiCompanionExternalSyntheticLambda0, chunk.ToggleMessageCompanion(), chunk.IsEnabledMessageCompanion(), j, j2, chunk.ColorUtilsCompanion());
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApi;
        long j3 = chunk.WakelockPlusApiCompanioncodec2;
        loadErrorHandlingPolicy.ColorUtils();
        this.WakelockPlusApiCompanioncodec2.ColorUtils(loadEventInfo, chunk.ICustomTabsCallbackDefault, this.IPostMessageServiceDefault, chunk.ICustomTabsCallback, chunk._CREATION, chunk.CoroutineDebuggingKt, chunk.ArtificialStackFrames, chunk.WakelockPlusApiCodec);
        if (z) {
            return;
        }
        if (this.WakelockPlusApiCodec != C.TIME_UNSET || this.IsEnabledMessageCompanion == 0) {
            IsEnabledMessageCompanion();
        }
        if (this.IsEnabledMessageCompanion > 0) {
            this.ColorUtils.ColorUtilsCompanion(this);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ Loader.LoadErrorAction IsEnabledMessageCompanion(Loader.Loadable loadable, long j, long j2, IOException iOException, int i) {
        boolean zIsEnabledMessageCompanion;
        Loader.LoadErrorAction loadErrorActionFlutterError;
        int i2;
        Chunk chunk = (Chunk) loadable;
        boolean z = chunk instanceof HlsMediaChunk;
        if (z && !((HlsMediaChunk) chunk).ColorUtils && (iOException instanceof HttpDataSource.InvalidResponseCodeException) && ((i2 = ((HttpDataSource.InvalidResponseCodeException) iOException).WakelockPlusApiCompanion) == 410 || i2 == 404)) {
            return Loader.IsEnabledMessageCompanion;
        }
        long jColorUtilsCompanion = chunk.ColorUtilsCompanion();
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.WakelockPlusApiCompanioncodec2, chunk.WakelockPlusApiCompanionExternalSyntheticLambda0, chunk.ToggleMessageCompanion(), chunk.IsEnabledMessageCompanion(), j, j2, jColorUtilsCompanion);
        LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo = new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(chunk.ICustomTabsCallbackDefault, this.IPostMessageServiceDefault, chunk.ICustomTabsCallback, chunk._CREATION, chunk.CoroutineDebuggingKt, Util.ColorUtils(chunk.ArtificialStackFrames), Util.ColorUtils(chunk.WakelockPlusApiCodec)), iOException, i);
        LoadErrorHandlingPolicy.FallbackSelection fallbackSelectionFlutterError = this.WakelockPlusApi.FlutterError(TrackSelectionUtil.IsEnabledMessage(this.FlutterError.ICustomTabsService), loadErrorInfo);
        if (fallbackSelectionFlutterError == null || fallbackSelectionFlutterError.ColorUtils != 2) {
            zIsEnabledMessageCompanion = false;
        } else {
            HlsChunkSource hlsChunkSource = this.FlutterError;
            long j3 = fallbackSelectionFlutterError.IsEnabledMessage;
            ExoTrackSelection exoTrackSelection = hlsChunkSource.ICustomTabsService;
            TrackGroup trackGroup = hlsChunkSource.ICustomTabsCallback;
            Format format = chunk.ICustomTabsCallback;
            int i3 = 0;
            while (true) {
                Format[] formatArr = trackGroup.IsEnabledMessageCompanion;
                if (i3 >= formatArr.length) {
                    i3 = -1;
                    break;
                }
                if (format == formatArr[i3]) {
                    break;
                }
                i3++;
            }
            zIsEnabledMessageCompanion = exoTrackSelection.IsEnabledMessageCompanion(exoTrackSelection.ColorUtilsCompanion(i3), j3);
        }
        if (zIsEnabledMessageCompanion) {
            if (z && jColorUtilsCompanion == 0) {
                ArrayList<HlsMediaChunk> arrayList = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                Assertions.FlutterError(arrayList.remove(arrayList.size() - 1) == chunk);
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.isEmpty()) {
                    this.WakelockPlusApiCodec = this.WakelockPlusApiCompanion;
                } else {
                    ((HlsMediaChunk) Iterables.getLast(this.WakelockPlusApiCompanionExternalSyntheticLambda1)).FlutterError = true;
                }
            }
            loadErrorActionFlutterError = Loader.ColorUtilsCompanion;
        } else {
            long jFlutterError = this.WakelockPlusApi.FlutterError(loadErrorInfo);
            if (jFlutterError != C.TIME_UNSET) {
                loadErrorActionFlutterError = Loader.FlutterError(false, jFlutterError);
            } else {
                loadErrorActionFlutterError = Loader.FlutterError;
            }
        }
        Loader.LoadErrorAction loadErrorAction = loadErrorActionFlutterError;
        int i4 = loadErrorAction.IsEnabledMessageCompanion;
        boolean z2 = !(i4 == 0 || i4 == 1);
        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(loadEventInfo, chunk.ICustomTabsCallbackDefault, this.IPostMessageServiceDefault, chunk.ICustomTabsCallback, chunk._CREATION, chunk.CoroutineDebuggingKt, chunk.ArtificialStackFrames, chunk.WakelockPlusApiCodec, iOException, z2);
        if (z2) {
            this.IPostMessageServiceStub = null;
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApi;
            long j4 = chunk.WakelockPlusApiCompanioncodec2;
            loadErrorHandlingPolicy.ColorUtils();
        }
        if (zIsEnabledMessageCompanion) {
            if (!this.CoroutineDebuggingKt) {
                LoadingInfo.Builder builder = new LoadingInfo.Builder();
                builder.ColorUtils = this.WakelockPlusApiCompanion;
                FlutterError(new LoadingInfo(builder, (byte) 0));
            } else {
                this.ColorUtils.ColorUtilsCompanion(this);
            }
        }
        return loadErrorAction;
    }

    public HlsSampleStreamWrapper(String str, int i, Callback callback, HlsChunkSource hlsChunkSource, Map<String, DrmInitData> map, Allocator allocator, long j, Format format, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2, int i2) {
        this.INotificationSideChannelStub = str;
        this.IPostMessageServiceDefault = i;
        this.ColorUtils = callback;
        this.FlutterError = hlsChunkSource;
        this.ITrustedWebActivityServiceStub = map;
        this.IEngagementSignalsCallback_Parcel = allocator;
        this.ITrustedWebActivityCallbackStub = format;
        this.IPostMessageService_Parcel = drmSessionManager;
        this.ITrustedWebActivityCallbackDefault = eventDispatcher;
        this.WakelockPlusApi = loadErrorHandlingPolicy;
        this.WakelockPlusApiCompanioncodec2 = eventDispatcher2;
        this.ITrustedWebActivityServiceDefault = i2;
        Set<Integer> set = IEngagementSignalsCallbackStub;
        this.ICustomTabsService = new HashSet(set.size());
        this.ITrustedWebActivityServiceStubProxy = new SparseIntArray(set.size());
        this.ICustomTabsServiceDefault = new HlsSampleQueue[0];
        this.ICustomTabsCallbackStub = new boolean[0];
        this.ICustomTabsServiceStub = new boolean[0];
        ArrayList<HlsMediaChunk> arrayList = new ArrayList<>();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = arrayList;
        this.ICustomTabsCallbackStubProxy = Collections.unmodifiableList(arrayList);
        this.Messages_gKt = new ArrayList<>();
        this.ITrustedWebActivityService = new Runnable() { // from class: androidx.media3.exoplayer.hls.HlsSampleStreamWrapper$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.IsEnabledMessage.Messages_gKt();
            }
        };
        this.ITrustedWebActivityCallbackStubProxy = new Runnable() { // from class: androidx.media3.exoplayer.hls.HlsSampleStreamWrapper$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                HlsSampleStreamWrapper.ColorUtils(this.ColorUtilsCompanion);
            }
        };
        this.ToggleMessage = Util.IsEnabledMessageCompanion();
        this.WakelockPlusApiCompanion = j;
        this.WakelockPlusApiCodec = j;
    }

    public final void FlutterError() {
        if (this.CoroutineDebuggingKt) {
            return;
        }
        LoadingInfo.Builder builder = new LoadingInfo.Builder();
        builder.ColorUtils = this.WakelockPlusApiCompanion;
        FlutterError(new LoadingInfo(builder, (byte) 0));
    }

    public final void IsEnabledMessage(TrackGroup[] trackGroupArr, int... iArr) {
        this.ICustomTabsService_Parcel = ColorUtils(trackGroupArr);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new HashSet();
        for (int i : iArr) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.add(this.ICustomTabsService_Parcel.ColorUtils.get(i));
        }
        this._CREATION = 0;
        Handler handler = this.ToggleMessage;
        final Callback callback = this.ColorUtils;
        Objects.requireNonNull(callback);
        handler.post(new Runnable() { // from class: androidx.media3.exoplayer.hls.HlsSampleStreamWrapper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                callback.ColorUtils();
            }
        });
        this.CoroutineDebuggingKt = true;
    }

    public final int IsEnabledMessageCompanion(int i) {
        Assertions.FlutterError(this.CoroutineDebuggingKt);
        Assertions.FlutterError(this.ICustomTabsService_Parcel);
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        Assertions.FlutterError(this.ICustomTabsServiceStubProxy);
        int i2 = this.ICustomTabsServiceStubProxy[i];
        if (i2 == -1) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0.contains(this.ICustomTabsService_Parcel.ColorUtils.get(i)) ? -3 : -2;
        }
        boolean[] zArr = this.ICustomTabsServiceStub;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.ReleaseCallback
    public final void WakelockPlusApiCompanion() {
        for (HlsSampleQueue hlsSampleQueue : this.ICustomTabsServiceDefault) {
            hlsSampleQueue.CoroutineDebuggingKt();
        }
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final TrackOutput IsEnabledMessage(int i, int i2) {
        TrackOutput trackOutputIsEnabledMessageCompanion;
        Set<Integer> set = IEngagementSignalsCallbackStub;
        TrackOutput trackOutput = null;
        char c = 0;
        if (set.contains(Integer.valueOf(i2))) {
            Assertions.ColorUtilsCompanion(set.contains(Integer.valueOf(i2)));
            int i3 = this.ITrustedWebActivityServiceStubProxy.get(i2, -1);
            if (i3 != -1) {
                if (this.ICustomTabsService.add(Integer.valueOf(i2))) {
                    this.ITrustedWebActivityService_Parcel[i3] = i;
                }
                if (this.ITrustedWebActivityService_Parcel[i3] == i) {
                    trackOutputIsEnabledMessageCompanion = this.ICustomTabsServiceDefault[i3];
                } else {
                    trackOutputIsEnabledMessageCompanion = IsEnabledMessageCompanion(i, i2);
                }
                trackOutput = trackOutputIsEnabledMessageCompanion;
            }
        } else {
            int i4 = 0;
            while (true) {
                TrackOutput[] trackOutputArr = this.ICustomTabsServiceDefault;
                if (i4 >= trackOutputArr.length) {
                    break;
                }
                if (this.ITrustedWebActivityService_Parcel[i4] == i) {
                    trackOutput = trackOutputArr[i4];
                    break;
                }
                i4++;
            }
        }
        if (trackOutput == null) {
            if (this.RemoteActionCompatParcelizer) {
                return IsEnabledMessageCompanion(i, i2);
            }
            int length = this.ICustomTabsServiceDefault.length;
            boolean z = i2 == 1 || i2 == 2;
            HlsSampleQueue hlsSampleQueue = new HlsSampleQueue(this.IEngagementSignalsCallback_Parcel, this.IPostMessageService_Parcel, this.ITrustedWebActivityCallbackDefault, this.ITrustedWebActivityServiceStub, (byte) 0);
            hlsSampleQueue.ColorUtils(this.WakelockPlusApiCompanion);
            if (z) {
                hlsSampleQueue.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
            }
            hlsSampleQueue.FlutterError(this.INotificationSideChannelDefault);
            if (this.INotificationSideChannel != null) {
                hlsSampleQueue.IsEnabledMessage(r5.Messages_gKt);
            }
            hlsSampleQueue.IsEnabledMessage(this);
            int i5 = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(this.ITrustedWebActivityService_Parcel, i5);
            this.ITrustedWebActivityService_Parcel = iArrCopyOf;
            iArrCopyOf[length] = i;
            this.ICustomTabsServiceDefault = (HlsSampleQueue[]) Util.IsEnabledMessage(this.ICustomTabsServiceDefault, hlsSampleQueue);
            boolean[] zArrCopyOf = Arrays.copyOf(this.ICustomTabsCallbackStub, i5);
            this.ICustomTabsCallbackStub = zArrCopyOf;
            zArrCopyOf[length] = z;
            this.IPostMessageServiceStubProxy |= z;
            this.ICustomTabsService.add(Integer.valueOf(i2));
            this.ITrustedWebActivityServiceStubProxy.append(i2, length);
            char c2 = i2 != 1 ? i2 != 2 ? i2 != 3 ? (char) 0 : (char) 1 : (char) 3 : (char) 2;
            int i6 = this.ICustomTabsCallback;
            if (i6 == 1) {
                c = 2;
            } else if (i6 == 2) {
                c = 3;
            } else if (i6 == 3) {
                c = 1;
            }
            if (c2 > c) {
                this._BOUNDARY = length;
                this.ICustomTabsCallback = i2;
            }
            this.ICustomTabsServiceStub = Arrays.copyOf(this.ICustomTabsServiceStub, i5);
            trackOutput = hlsSampleQueue;
        }
        if (i2 != 5) {
            return trackOutput;
        }
        if (this.ITrustedWebActivityCallback == null) {
            this.ITrustedWebActivityCallback = new EmsgUnwrappingTrackOutput(trackOutput, this.ITrustedWebActivityServiceDefault);
        }
        return this.ITrustedWebActivityCallback;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final void ColorUtilsCompanion() {
        this.RemoteActionCompatParcelizer = true;
        this.ToggleMessage.post(this.ITrustedWebActivityCallbackStubProxy);
    }

    @Override // androidx.media3.exoplayer.source.SampleQueue.UpstreamFormatChangedListener
    public final void ToggleMessage() {
        this.ToggleMessage.post(this.ITrustedWebActivityService);
    }

    public final void ColorUtilsCompanion(long j) {
        if (this.INotificationSideChannelDefault != j) {
            this.INotificationSideChannelDefault = j;
            for (HlsSampleQueue hlsSampleQueue : this.ICustomTabsServiceDefault) {
                hlsSampleQueue.FlutterError(j);
            }
        }
    }

    final void IsEnabledMessageCompanion() {
        for (HlsSampleQueue hlsSampleQueue : this.ICustomTabsServiceDefault) {
            hlsSampleQueue.ColorUtils(this.ICustomTabsCallbackDefault);
        }
        this.ICustomTabsCallbackDefault = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Messages_gKt() {
        if (!this.ICustomTabsCallback_Parcel && this.ICustomTabsServiceStubProxy == null && this.IEngagementSignalsCallback) {
            for (HlsSampleQueue hlsSampleQueue : this.ICustomTabsServiceDefault) {
                if (hlsSampleQueue.Messages_gKt() == null) {
                    return;
                }
            }
            if (this.ICustomTabsService_Parcel != null) {
                ToggleMessageCompanion();
                return;
            }
            WakelockPlusApi();
            this.CoroutineDebuggingKt = true;
            this.ColorUtils.ColorUtils();
        }
    }

    @EnsuresNonNull
    @RequiresNonNull
    private void ToggleMessageCompanion() {
        int i = this.ICustomTabsService_Parcel.ColorUtilsCompanion;
        int[] iArr = new int[i];
        this.ICustomTabsServiceStubProxy = iArr;
        Arrays.fill(iArr, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                HlsSampleQueue[] hlsSampleQueueArr = this.ICustomTabsServiceDefault;
                if (i3 < hlsSampleQueueArr.length) {
                    Format format = (Format) Assertions.IsEnabledMessageCompanion(hlsSampleQueueArr[i3].Messages_gKt());
                    Format format2 = this.ICustomTabsService_Parcel.ColorUtils.get(i2).IsEnabledMessageCompanion[0];
                    String str = format.MediaBrowserCompatApi21Impl;
                    String str2 = format2.MediaBrowserCompatApi21Impl;
                    int iIsEnabledMessageCompanion = MimeTypes.IsEnabledMessageCompanion(str);
                    if (iIsEnabledMessageCompanion != 3) {
                        if (iIsEnabledMessageCompanion == MimeTypes.IsEnabledMessageCompanion(str2)) {
                            break;
                        } else {
                            i3++;
                        }
                    } else if (Util.IsEnabledMessageCompanion(str, str2) && (!(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_CEA608.equals(str) || com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_CEA708.equals(str)) || format.IPostMessageServiceDefault == format2.IPostMessageServiceDefault)) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.ICustomTabsServiceStubProxy[i2] = i3;
        }
        Iterator<HlsSampleStream> it = this.Messages_gKt.iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessageCompanion();
        }
    }

    @EnsuresNonNull
    private void WakelockPlusApi() {
        Format formatIsEnabledMessage;
        Format format;
        byte b;
        int length = this.ICustomTabsServiceDefault.length;
        int i = 0;
        byte b2 = -2;
        int i2 = -1;
        while (true) {
            if (i >= length) {
                break;
            }
            String str = ((Format) Assertions.IsEnabledMessageCompanion(this.ICustomTabsServiceDefault[i].Messages_gKt())).MediaBrowserCompatApi21Impl;
            if (MimeTypes.WakelockPlusApiCompanion(str)) {
                b = 2;
            } else if (MimeTypes.WakelockPlusApi(str)) {
                b = 1;
            } else {
                b = MimeTypes.ToggleMessage(str) ? (byte) 3 : (byte) -2;
            }
            if ((b != 1 ? b != 2 ? b != 3 ? (char) 0 : (char) 1 : (char) 3 : (char) 2) > (b2 != 1 ? b2 != 2 ? b2 != 3 ? (char) 0 : (char) 1 : (char) 3 : (char) 2)) {
                i2 = i;
                b2 = b;
            } else if (b == b2 && i2 != -1) {
                i2 = -1;
            }
            i++;
        }
        TrackGroup trackGroup = this.FlutterError.ICustomTabsCallback;
        int i3 = trackGroup.IsEnabledMessage;
        this._CREATION = -1;
        this.ICustomTabsServiceStubProxy = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            this.ICustomTabsServiceStubProxy[i4] = i4;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        int i5 = 0;
        while (i5 < length) {
            Format format2 = (Format) Assertions.IsEnabledMessageCompanion(this.ICustomTabsServiceDefault[i5].Messages_gKt());
            if (i5 == i2) {
                Format[] formatArr = new Format[i3];
                for (int i6 = 0; i6 < i3; i6++) {
                    Format formatFlutterError = trackGroup.IsEnabledMessageCompanion[i6];
                    if (b2 == 1 && (format = this.ITrustedWebActivityCallbackStub) != null) {
                        formatFlutterError = formatFlutterError.FlutterError(format);
                    }
                    if (i3 == 1) {
                        formatIsEnabledMessage = format2.FlutterError(formatFlutterError);
                    } else {
                        formatIsEnabledMessage = IsEnabledMessage(formatFlutterError, format2, true);
                    }
                    formatArr[i6] = formatIsEnabledMessage;
                }
                trackGroupArr[i5] = new TrackGroup(this.INotificationSideChannelStub, formatArr);
                this._CREATION = i5;
            } else {
                Format format3 = (b2 == 2 && MimeTypes.WakelockPlusApi(format2.MediaBrowserCompatApi21Impl)) ? this.ITrustedWebActivityCallbackStub : null;
                StringBuilder sb = new StringBuilder();
                sb.append(this.INotificationSideChannelStub);
                sb.append(":muxed:");
                sb.append(i5 < i2 ? i5 : i5 - 1);
                trackGroupArr[i5] = new TrackGroup(sb.toString(), IsEnabledMessage(format3, format2, false));
            }
            i5++;
        }
        this.ICustomTabsService_Parcel = ColorUtils(trackGroupArr);
        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0 == null);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Collections.emptySet();
    }

    private TrackGroupArray ColorUtils(TrackGroup[] trackGroupArr) {
        for (int i = 0; i < trackGroupArr.length; i++) {
            TrackGroup trackGroup = trackGroupArr[i];
            Format[] formatArr = new Format[trackGroup.IsEnabledMessage];
            for (int i2 = 0; i2 < trackGroup.IsEnabledMessage; i2++) {
                Format format = trackGroup.IsEnabledMessageCompanion[i2];
                int iIsEnabledMessage = this.IPostMessageService_Parcel.IsEnabledMessage(format);
                Format.Builder builder = new Format.Builder(format, (byte) 0);
                builder.ToggleMessageCompanion = iIsEnabledMessage;
                formatArr[i2] = new Format(builder, (byte) 0);
            }
            trackGroupArr[i] = new TrackGroup(trackGroup.ColorUtilsCompanion, formatArr);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    private boolean ColorUtils(long j, HlsMediaChunk hlsMediaChunk) {
        boolean zIsEnabledMessage;
        int length = this.ICustomTabsServiceDefault.length;
        for (int i = 0; i < length; i++) {
            HlsSampleQueue hlsSampleQueue = this.ICustomTabsServiceDefault[i];
            if (hlsMediaChunk != null) {
                zIsEnabledMessage = hlsSampleQueue.ColorUtilsCompanion(hlsMediaChunk.IsEnabledMessage(i));
            } else {
                zIsEnabledMessage = hlsSampleQueue.IsEnabledMessage(j, false);
            }
            if (!zIsEnabledMessage && (this.ICustomTabsCallbackStub[i] || !this.IPostMessageServiceStubProxy)) {
                return false;
            }
        }
        return true;
    }

    private static Format IsEnabledMessage(Format format, Format format2, boolean z) {
        String strColorUtils;
        String strFlutterError;
        if (format == null) {
            return format2;
        }
        int iIsEnabledMessageCompanion = MimeTypes.IsEnabledMessageCompanion(format2.MediaBrowserCompatApi21Impl);
        if (Util.IsEnabledMessageCompanion(format.IPostMessageServiceStub, iIsEnabledMessageCompanion) == 1) {
            strColorUtils = Util.IsEnabledMessage(format.IPostMessageServiceStub, iIsEnabledMessageCompanion);
            strFlutterError = MimeTypes.FlutterError(strColorUtils);
        } else {
            strColorUtils = MimeTypes.ColorUtils(format.IPostMessageServiceStub, format2.MediaBrowserCompatApi21Impl);
            strFlutterError = format2.MediaBrowserCompatApi21Impl;
        }
        Format.Builder builder = new Format.Builder(format2, (byte) 0);
        builder.WakelockPlusApiCompanioncodec2 = format.ITrustedWebActivityServiceStub;
        builder.CoroutineDebuggingKt = format.ITrustedWebActivityService_Parcel;
        builder.ICustomTabsCallbackDefault = ImmutableList.copyOf((Collection) format.ITrustedWebActivityServiceStubProxy);
        builder._BOUNDARY = format.INotificationSideChannel_Parcel;
        builder.IEngagementSignalsCallbackStub = format.MediaBrowserCompatCallbackHandler;
        builder.ICustomTabsService_Parcel = format.write;
        builder.IsEnabledMessageCompanion = z ? format.IEngagementSignalsCallback_Parcel : -1;
        builder.ICustomTabsServiceDefault = z ? format.IconCompatParcelizer : -1;
        builder.ColorUtilsCompanion = strColorUtils;
        if (iIsEnabledMessageCompanion == 2) {
            builder.IPostMessageServiceStub = format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
            builder.WakelockPlusApiCompanionExternalSyntheticLambda1 = format.INotificationSideChannel;
            builder.WakelockPlusApiCompanionExternalSyntheticLambda0 = format.ITrustedWebActivityServiceDefault;
        }
        if (strFlutterError != null) {
            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(strFlutterError);
        }
        if (format.IPostMessageService != -1 && iIsEnabledMessageCompanion == 1) {
            builder.FlutterError = format.IPostMessageService;
        }
        if (format.INotificationSideChannelStubProxy != null) {
            Metadata metadataIsEnabledMessageCompanion = format.INotificationSideChannelStubProxy;
            if (format2.INotificationSideChannelStubProxy != null) {
                Metadata metadata = format2.INotificationSideChannelStubProxy;
                metadataIsEnabledMessageCompanion = metadataIsEnabledMessageCompanion == null ? metadata : metadata.IsEnabledMessageCompanion(metadataIsEnabledMessageCompanion.entries);
            }
            builder.ICustomTabsCallbackStub = metadataIsEnabledMessageCompanion;
        }
        return new Format(builder, (byte) 0);
    }

    private static DiscardingTrackOutput IsEnabledMessageCompanion(int i, int i2) {
        StringBuilder sb = new StringBuilder("Unmapped track with id ");
        sb.append(i);
        sb.append(" of type ");
        sb.append(i2);
        Log.ColorUtils("HlsSampleStreamWrapper", sb.toString());
        return new DiscardingTrackOutput();
    }

    static final class HlsSampleQueue extends SampleQueue {
        private final Map<String, DrmInitData> FlutterError;
        private DrmInitData IsEnabledMessageCompanion;

        /* synthetic */ HlsSampleQueue(Allocator allocator, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, Map map, byte b) {
            this(allocator, drmSessionManager, eventDispatcher, map);
        }

        private HlsSampleQueue(Allocator allocator, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, Map<String, DrmInitData> map) {
            super(allocator, drmSessionManager, eventDispatcher);
            this.FlutterError = map;
        }

        public final void IsEnabledMessageCompanion(DrmInitData drmInitData) {
            this.IsEnabledMessageCompanion = drmInitData;
            WakelockPlusApiCompanioncodec2();
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
        @Override // androidx.media3.exoplayer.source.SampleQueue
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final androidx.media3.common.Format IsEnabledMessageCompanion(androidx.media3.common.Format r10) {
            /*
                r9 = this;
                androidx.media3.common.DrmInitData r0 = r9.IsEnabledMessageCompanion
                if (r0 != 0) goto L6
                androidx.media3.common.DrmInitData r0 = r10.ITrustedWebActivityService
            L6:
                if (r0 == 0) goto L15
                java.util.Map<java.lang.String, androidx.media3.common.DrmInitData> r1 = r9.FlutterError
                java.lang.String r2 = r0.schemeType
                java.lang.Object r1 = r1.get(r2)
                androidx.media3.common.DrmInitData r1 = (androidx.media3.common.DrmInitData) r1
                if (r1 == 0) goto L15
                r0 = r1
            L15:
                androidx.media3.common.Metadata r1 = r10.INotificationSideChannelStubProxy
                r2 = 0
                r3 = 0
                if (r1 != 0) goto L1d
            L1b:
                r1 = r2
                goto L61
            L1d:
                androidx.media3.common.Metadata$Entry[] r4 = r1.entries
                int r4 = r4.length
                r5 = r3
            L21:
                r6 = -1
                if (r5 >= r4) goto L3c
                androidx.media3.common.Metadata$Entry[] r7 = r1.entries
                r7 = r7[r5]
                boolean r8 = r7 instanceof androidx.media3.extractor.metadata.id3.PrivFrame
                if (r8 == 0) goto L39
                androidx.media3.extractor.metadata.id3.PrivFrame r7 = (androidx.media3.extractor.metadata.id3.PrivFrame) r7
                java.lang.String r8 = "com.apple.streaming.transportStreamTimestamp"
                java.lang.String r7 = r7.owner
                boolean r7 = r8.equals(r7)
                if (r7 == 0) goto L39
                goto L3d
            L39:
                int r5 = r5 + 1
                goto L21
            L3c:
                r5 = r6
            L3d:
                if (r5 != r6) goto L40
                goto L61
            L40:
                r6 = 1
                if (r4 != r6) goto L44
                goto L1b
            L44:
                int r2 = r4 + (-1)
                androidx.media3.common.Metadata$Entry[] r2 = new androidx.media3.common.Metadata.Entry[r2]
                r6 = r3
            L49:
                if (r6 >= r4) goto L5c
                if (r6 == r5) goto L59
                if (r6 >= r5) goto L51
                r7 = r6
                goto L53
            L51:
                int r7 = r6 + (-1)
            L53:
                androidx.media3.common.Metadata$Entry[] r8 = r1.entries
                r8 = r8[r6]
                r2[r7] = r8
            L59:
                int r6 = r6 + 1
                goto L49
            L5c:
                androidx.media3.common.Metadata r1 = new androidx.media3.common.Metadata
                r1.<init>(r2)
            L61:
                androidx.media3.common.DrmInitData r2 = r10.ITrustedWebActivityService
                if (r0 != r2) goto L69
                androidx.media3.common.Metadata r2 = r10.INotificationSideChannelStubProxy
                if (r1 == r2) goto L77
            L69:
                androidx.media3.common.Format$Builder r2 = new androidx.media3.common.Format$Builder
                r2.<init>(r10, r3)
                r2.Messages_gKt = r0
                r2.ICustomTabsCallbackStub = r1
                androidx.media3.common.Format r10 = new androidx.media3.common.Format
                r10.<init>(r2, r3)
            L77:
                androidx.media3.common.Format r10 = super.IsEnabledMessageCompanion(r10)
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.hls.HlsSampleStreamWrapper.HlsSampleQueue.IsEnabledMessageCompanion(androidx.media3.common.Format):androidx.media3.common.Format");
        }

        @Override // androidx.media3.exoplayer.source.SampleQueue, androidx.media3.extractor.TrackOutput
        public final void ColorUtilsCompanion(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
            super.ColorUtilsCompanion(j, i, i2, i3, cryptoData);
        }
    }

    static class EmsgUnwrappingTrackOutput implements TrackOutput {
        private static final Format IsEnabledMessage;
        private static final Format IsEnabledMessageCompanion;
        private byte[] ColorUtils;
        private int ColorUtilsCompanion;
        private final TrackOutput FlutterError;
        private final Format ToggleMessage;
        private final EventMessageDecoder ToggleMessageCompanion = new EventMessageDecoder();
        private Format WakelockPlusApiCompanion;

        static {
            Format.Builder builder = new Format.Builder();
            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_ID3);
            IsEnabledMessageCompanion = new Format(builder, (byte) 0);
            Format.Builder builder2 = new Format.Builder();
            builder2.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_EMSG);
            IsEnabledMessage = new Format(builder2, (byte) 0);
        }

        public EmsgUnwrappingTrackOutput(TrackOutput trackOutput, int i) {
            this.FlutterError = trackOutput;
            if (i == 1) {
                this.ToggleMessage = IsEnabledMessageCompanion;
            } else {
                if (i != 3) {
                    StringBuilder sb = new StringBuilder("Unknown metadataType: ");
                    sb.append(i);
                    throw new IllegalArgumentException(sb.toString());
                }
                this.ToggleMessage = IsEnabledMessage;
            }
            this.ColorUtils = new byte[0];
            this.ColorUtilsCompanion = 0;
        }

        @Override // androidx.media3.extractor.TrackOutput
        public void ColorUtilsCompanion(Format format) {
            this.WakelockPlusApiCompanion = format;
            this.FlutterError.ColorUtilsCompanion(this.ToggleMessage);
        }

        @Override // androidx.media3.extractor.TrackOutput
        public int FlutterError(DataReader dataReader, int i, boolean z, int i2) throws IOException {
            int i3 = this.ColorUtilsCompanion + i;
            byte[] bArr = this.ColorUtils;
            if (bArr.length < i3) {
                this.ColorUtils = Arrays.copyOf(bArr, i3 + (i3 / 2));
            }
            int iColorUtilsCompanion = dataReader.ColorUtilsCompanion(this.ColorUtils, this.ColorUtilsCompanion, i);
            if (iColorUtilsCompanion != -1) {
                this.ColorUtilsCompanion += iColorUtilsCompanion;
                return iColorUtilsCompanion;
            }
            if (z) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // androidx.media3.extractor.TrackOutput
        public void IsEnabledMessage(ParsableByteArray parsableByteArray, int i, int i2) {
            int i3 = this.ColorUtilsCompanion + i;
            byte[] bArr = this.ColorUtils;
            if (bArr.length < i3) {
                this.ColorUtils = Arrays.copyOf(bArr, i3 + (i3 / 2));
            }
            parsableByteArray.IsEnabledMessageCompanion(this.ColorUtils, this.ColorUtilsCompanion, i);
            this.ColorUtilsCompanion += i;
        }

        @Override // androidx.media3.extractor.TrackOutput
        public void ColorUtilsCompanion(long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
            Assertions.FlutterError(this.WakelockPlusApiCompanion);
            int i4 = this.ColorUtilsCompanion - i3;
            ParsableByteArray parsableByteArray = new ParsableByteArray(Arrays.copyOfRange(this.ColorUtils, i4 - i2, i4));
            byte[] bArr = this.ColorUtils;
            System.arraycopy(bArr, i4, bArr, 0, i3);
            this.ColorUtilsCompanion = i3;
            if (!Util.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion.MediaBrowserCompatApi21Impl, this.ToggleMessage.MediaBrowserCompatApi21Impl)) {
                if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_EMSG.equals(this.WakelockPlusApiCompanion.MediaBrowserCompatApi21Impl)) {
                    EventMessage eventMessageFlutterError = EventMessageDecoder.FlutterError(parsableByteArray);
                    Format formatColorUtils = eventMessageFlutterError.ColorUtils();
                    if (formatColorUtils == null || !Util.IsEnabledMessageCompanion(this.ToggleMessage.MediaBrowserCompatApi21Impl, formatColorUtils.MediaBrowserCompatApi21Impl)) {
                        Log.ColorUtils("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.ToggleMessage.MediaBrowserCompatApi21Impl, eventMessageFlutterError.ColorUtils()));
                        return;
                    }
                    parsableByteArray = new ParsableByteArray((byte[]) Assertions.FlutterError(eventMessageFlutterError.ColorUtilsCompanion()));
                } else {
                    StringBuilder sb = new StringBuilder("Ignoring sample for unsupported format: ");
                    sb.append(this.WakelockPlusApiCompanion.MediaBrowserCompatApi21Impl);
                    Log.ColorUtils("HlsSampleStreamWrapper", sb.toString());
                    return;
                }
            }
            int i5 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
            this.FlutterError.FlutterError(parsableByteArray, i5);
            this.FlutterError.ColorUtilsCompanion(j, i, i5, 0, cryptoData);
        }

        @Override // androidx.media3.extractor.TrackOutput
        public /* synthetic */ void FlutterError(ParsableByteArray parsableByteArray, int i) {
            TrackOutput.CC.ColorUtils(this, parsableByteArray, i);
        }

        @Override // androidx.media3.extractor.TrackOutput
        public /* synthetic */ int ColorUtils(DataReader dataReader, int i, boolean z) {
            return TrackOutput.CC.IsEnabledMessage(this, dataReader, i, z);
        }
    }

    public static /* synthetic */ void ColorUtils(HlsSampleStreamWrapper hlsSampleStreamWrapper) {
        hlsSampleStreamWrapper.IEngagementSignalsCallback = true;
        hlsSampleStreamWrapper.Messages_gKt();
    }

    private void ColorUtils(int i) {
        Assertions.FlutterError(!(this.ToggleMessageCompanion.IsEnabledMessage != null));
        int i2 = i;
        loop0: while (true) {
            if (i2 >= this.WakelockPlusApiCompanionExternalSyntheticLambda1.size()) {
                i2 = -1;
                break;
            }
            int i3 = i2;
            while (true) {
                if (i3 < this.WakelockPlusApiCompanionExternalSyntheticLambda1.size()) {
                    if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(i3).ToggleMessageCompanion) {
                        break;
                    } else {
                        i3++;
                    }
                } else {
                    HlsMediaChunk hlsMediaChunk = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(i2);
                    for (int i4 = 0; i4 < this.ICustomTabsServiceDefault.length; i4++) {
                        if (this.ICustomTabsServiceDefault[i4].ToggleMessage() > hlsMediaChunk.IsEnabledMessage(i4)) {
                            break;
                        }
                    }
                    break loop0;
                }
            }
            i2++;
        }
        if (i2 == -1) {
            return;
        }
        ArrayList<HlsMediaChunk> arrayList = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        long j = arrayList.get(arrayList.size() - 1).WakelockPlusApiCodec;
        HlsMediaChunk hlsMediaChunk2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(i2);
        ArrayList<HlsMediaChunk> arrayList2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Util.IsEnabledMessageCompanion(arrayList2, i2, arrayList2.size());
        for (int i5 = 0; i5 < this.ICustomTabsServiceDefault.length; i5++) {
            this.ICustomTabsServiceDefault[i5].IsEnabledMessageCompanion(hlsMediaChunk2.IsEnabledMessage(i5));
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.isEmpty()) {
            this.WakelockPlusApiCodec = this.WakelockPlusApiCompanion;
        } else {
            ((HlsMediaChunk) Iterables.getLast(this.WakelockPlusApiCompanionExternalSyntheticLambda1)).FlutterError = true;
        }
        this.ArtificialStackFrames = false;
        this.WakelockPlusApiCompanioncodec2.FlutterError(new MediaLoadData(1, this.ICustomTabsCallback, null, 3, null, Util.ColorUtils(hlsMediaChunk2.ArtificialStackFrames), Util.ColorUtils(j)));
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        List<HlsMediaChunk> listEmptyList;
        long jMax;
        int i;
        List<HlsMediaChunk> list;
        int i2;
        HlsChunkSource hlsChunkSource;
        long jColorUtilsCompanion;
        Uri uri;
        Uri uri2;
        HlsChunkSource.SegmentBaseHolder segmentBaseHolder;
        CmcdData.Factory factory;
        boolean zFlutterError;
        String strColorUtils;
        long j;
        if (this.ArtificialStackFrames || this.ToggleMessageCompanion.IsEnabledMessage != null || this.ToggleMessageCompanion.Messages_gKt != null) {
            return false;
        }
        if (this.WakelockPlusApiCodec != C.TIME_UNSET) {
            listEmptyList = Collections.emptyList();
            jMax = this.WakelockPlusApiCodec;
            for (HlsSampleQueue hlsSampleQueue : this.ICustomTabsServiceDefault) {
                hlsSampleQueue.ColorUtils(this.WakelockPlusApiCodec);
            }
        } else {
            listEmptyList = this.ICustomTabsCallbackStubProxy;
            ArrayList<HlsMediaChunk> arrayList = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            HlsMediaChunk hlsMediaChunk = arrayList.get(arrayList.size() - 1);
            if (hlsMediaChunk.IsEnabledMessage) {
                jMax = hlsMediaChunk.WakelockPlusApiCodec;
            } else {
                jMax = Math.max(this.WakelockPlusApiCompanion, hlsMediaChunk.ArtificialStackFrames);
            }
        }
        HlsChunkSource.HlsChunkHolder hlsChunkHolder = this.ITrustedWebActivityCallback_Parcel;
        hlsChunkHolder.IsEnabledMessageCompanion = null;
        hlsChunkHolder.ColorUtils = false;
        hlsChunkHolder.FlutterError = null;
        HlsChunkSource hlsChunkSource2 = this.FlutterError;
        boolean z = this.CoroutineDebuggingKt || !listEmptyList.isEmpty();
        HlsChunkSource.HlsChunkHolder hlsChunkHolder2 = this.ITrustedWebActivityCallback_Parcel;
        HlsMediaChunk hlsMediaChunk2 = listEmptyList.isEmpty() ? null : (HlsMediaChunk) Iterables.getLast(listEmptyList);
        if (hlsMediaChunk2 != null) {
            TrackGroup trackGroup = hlsChunkSource2.ICustomTabsCallback;
            Format format = hlsMediaChunk2.ICustomTabsCallback;
            int i3 = 0;
            while (true) {
                Format[] formatArr = trackGroup.IsEnabledMessageCompanion;
                if (i3 >= formatArr.length) {
                    break;
                }
                if (format == formatArr[i3]) {
                    i = i3;
                    break;
                }
                i3++;
            }
        } else {
            i = -1;
        }
        long j2 = loadingInfo.ColorUtilsCompanion;
        long jMax2 = jMax - j2;
        long j3 = hlsChunkSource2.ToggleMessage;
        long jMax3 = j3 != C.TIME_UNSET ? j3 - j2 : -9223372036854775807L;
        if (hlsMediaChunk2 == null || hlsChunkSource2.IsEnabledMessage) {
            list = listEmptyList;
            i2 = i;
            hlsChunkSource = hlsChunkSource2;
        } else {
            hlsChunkSource = hlsChunkSource2;
            long j4 = hlsMediaChunk2.WakelockPlusApiCodec - hlsMediaChunk2.ArtificialStackFrames;
            list = listEmptyList;
            i2 = i;
            jMax2 = Math.max(0L, jMax2 - j4);
            if (jMax3 != C.TIME_UNSET) {
                jMax3 = Math.max(0L, jMax3 - j4);
            }
        }
        long j5 = jMax2;
        HlsChunkSource hlsChunkSource3 = hlsChunkSource;
        HlsMediaChunk hlsMediaChunk3 = hlsMediaChunk2;
        hlsChunkSource3.ICustomTabsService.IsEnabledMessageCompanion(j2, j5, jMax3, list, hlsChunkSource3.ColorUtils(hlsMediaChunk2, jMax));
        int iWakelockPlusApi = hlsChunkSource3.ICustomTabsService.WakelockPlusApi();
        int i4 = i2;
        boolean z2 = i4 != iWakelockPlusApi;
        Uri uri3 = hlsChunkSource3.WakelockPlusApiCompanionExternalSyntheticLambda0[iWakelockPlusApi];
        if (!hlsChunkSource3.WakelockPlusApiCodec.IsEnabledMessageCompanion(uri3)) {
            hlsChunkHolder2.FlutterError = uri3;
            hlsChunkSource3.CoroutineDebuggingKt &= uri3.equals(hlsChunkSource3.IsEnabledMessageCompanion);
            hlsChunkSource3.IsEnabledMessageCompanion = uri3;
        } else {
            HlsMediaPlaylist hlsMediaPlaylistColorUtilsCompanion = hlsChunkSource3.WakelockPlusApiCodec.ColorUtilsCompanion(uri3, true);
            Assertions.FlutterError(hlsMediaPlaylistColorUtilsCompanion);
            hlsChunkSource3.IsEnabledMessage = hlsMediaPlaylistColorUtilsCompanion.ICustomTabsCallbackStubProxy;
            hlsChunkSource3.ToggleMessage = hlsMediaPlaylistColorUtilsCompanion.FlutterError ? C.TIME_UNSET : (hlsMediaPlaylistColorUtilsCompanion._CREATION + hlsMediaPlaylistColorUtilsCompanion.ColorUtilsCompanion) - hlsChunkSource3.WakelockPlusApiCodec.ColorUtilsCompanion();
            long jColorUtilsCompanion2 = hlsMediaPlaylistColorUtilsCompanion._CREATION - hlsChunkSource3.WakelockPlusApiCodec.ColorUtilsCompanion();
            long j6 = jMax;
            HlsMediaPlaylist hlsMediaPlaylistColorUtilsCompanion2 = hlsMediaPlaylistColorUtilsCompanion;
            Pair<Long, Integer> pairIsEnabledMessage = hlsChunkSource3.IsEnabledMessage(hlsMediaChunk3, z2, hlsMediaPlaylistColorUtilsCompanion, jColorUtilsCompanion2, j6);
            long jLongValue = ((Long) pairIsEnabledMessage.first).longValue();
            int iIntValue = ((Integer) pairIsEnabledMessage.second).intValue();
            if (jLongValue >= hlsMediaPlaylistColorUtilsCompanion2.Messages_gKt || hlsMediaChunk3 == null || !z2) {
                jColorUtilsCompanion = jColorUtilsCompanion2;
                uri = uri3;
            } else {
                Uri uri4 = hlsChunkSource3.WakelockPlusApiCompanionExternalSyntheticLambda0[i4];
                hlsMediaPlaylistColorUtilsCompanion2 = hlsChunkSource3.WakelockPlusApiCodec.ColorUtilsCompanion(uri4, true);
                Assertions.FlutterError(hlsMediaPlaylistColorUtilsCompanion2);
                jColorUtilsCompanion = hlsMediaPlaylistColorUtilsCompanion2._CREATION - hlsChunkSource3.WakelockPlusApiCodec.ColorUtilsCompanion();
                Pair<Long, Integer> pairIsEnabledMessage2 = hlsChunkSource3.IsEnabledMessage(hlsMediaChunk3, false, hlsMediaPlaylistColorUtilsCompanion2, jColorUtilsCompanion, j6);
                jLongValue = ((Long) pairIsEnabledMessage2.first).longValue();
                iIntValue = ((Integer) pairIsEnabledMessage2.second).intValue();
                uri = uri4;
                iWakelockPlusApi = i4;
            }
            if (iWakelockPlusApi != i4 && i4 != -1) {
                hlsChunkSource3.WakelockPlusApiCodec.ColorUtilsCompanion(hlsChunkSource3.WakelockPlusApiCompanionExternalSyntheticLambda0[i4]);
            }
            if (jLongValue < hlsMediaPlaylistColorUtilsCompanion2.Messages_gKt) {
                hlsChunkSource3.ColorUtilsCompanion = new BehindLiveWindowException();
            } else {
                HlsChunkSource.SegmentBaseHolder segmentBaseHolderIsEnabledMessageCompanion = HlsChunkSource.IsEnabledMessageCompanion(hlsMediaPlaylistColorUtilsCompanion2, jLongValue, iIntValue);
                if (segmentBaseHolderIsEnabledMessageCompanion != null) {
                    uri2 = uri;
                    segmentBaseHolder = segmentBaseHolderIsEnabledMessageCompanion;
                } else if (!hlsMediaPlaylistColorUtilsCompanion2.FlutterError) {
                    hlsChunkHolder2.FlutterError = uri;
                    hlsChunkSource3.CoroutineDebuggingKt &= uri.equals(hlsChunkSource3.IsEnabledMessageCompanion);
                    hlsChunkSource3.IsEnabledMessageCompanion = uri;
                } else if (z || hlsMediaPlaylistColorUtilsCompanion2.ArtificialStackFrames.isEmpty()) {
                    hlsChunkHolder2.ColorUtils = true;
                } else {
                    uri2 = uri;
                    segmentBaseHolder = new HlsChunkSource.SegmentBaseHolder((HlsMediaPlaylist.SegmentBase) Iterables.getLast(hlsMediaPlaylistColorUtilsCompanion2.ArtificialStackFrames), (hlsMediaPlaylistColorUtilsCompanion2.Messages_gKt + ((long) hlsMediaPlaylistColorUtilsCompanion2.ArtificialStackFrames.size())) - 1, -1);
                }
                hlsChunkSource3.CoroutineDebuggingKt = false;
                hlsChunkSource3.IsEnabledMessageCompanion = null;
                if (hlsChunkSource3.ColorUtils != null) {
                    factory = new CmcdData.Factory(hlsChunkSource3.ColorUtils, hlsChunkSource3.ICustomTabsService, Math.max(0L, j5), loadingInfo.IsEnabledMessage, "h", !hlsMediaPlaylistColorUtilsCompanion2.FlutterError, loadingInfo.FlutterError(hlsChunkSource3.WakelockPlusApi), list.isEmpty());
                    Format format2 = hlsChunkSource3.ICustomTabsCallback.IsEnabledMessageCompanion[hlsChunkSource3.ICustomTabsService.FlutterError()];
                    String strColorUtils2 = MimeTypes.ColorUtils(format2.IPostMessageServiceStub);
                    String strColorUtilsCompanion = MimeTypes.ColorUtilsCompanion(format2.IPostMessageServiceStub);
                    if (strColorUtils2 != null && strColorUtilsCompanion != null) {
                        strColorUtils = "av";
                    } else {
                        strColorUtils = CmcdData.Factory.ColorUtils(hlsChunkSource3.ICustomTabsService);
                    }
                    factory.FlutterError = strColorUtils;
                    if (segmentBaseHolder.FlutterError == -1) {
                        j = segmentBaseHolder.ColorUtils + 1;
                    } else {
                        j = segmentBaseHolder.ColorUtils;
                    }
                    HlsChunkSource.SegmentBaseHolder segmentBaseHolderIsEnabledMessageCompanion2 = HlsChunkSource.IsEnabledMessageCompanion(hlsMediaPlaylistColorUtilsCompanion2, j, segmentBaseHolder.FlutterError == -1 ? -1 : segmentBaseHolder.FlutterError + 1);
                    if (segmentBaseHolderIsEnabledMessageCompanion2 != null) {
                        factory.IsEnabledMessageCompanion = UriUtil.FlutterError(UriUtil.IsEnabledMessageCompanion(hlsMediaPlaylistColorUtilsCompanion2.ICustomTabsCallback, segmentBaseHolder.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0), UriUtil.IsEnabledMessageCompanion(hlsMediaPlaylistColorUtilsCompanion2.ICustomTabsCallback, segmentBaseHolderIsEnabledMessageCompanion2.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0));
                        StringBuilder sb = new StringBuilder();
                        sb.append(segmentBaseHolderIsEnabledMessageCompanion2.IsEnabledMessageCompanion.ColorUtils);
                        sb.append(Global.HYPHEN);
                        String string = sb.toString();
                        if (segmentBaseHolderIsEnabledMessageCompanion2.IsEnabledMessageCompanion.IsEnabledMessage != -1) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(string);
                            sb2.append(segmentBaseHolderIsEnabledMessageCompanion2.IsEnabledMessageCompanion.ColorUtils + segmentBaseHolderIsEnabledMessageCompanion2.IsEnabledMessageCompanion.IsEnabledMessage);
                            string = sb2.toString();
                        }
                        factory.IsEnabledMessage = string;
                    }
                } else {
                    factory = null;
                }
                hlsChunkSource3.WakelockPlusApi = SystemClock.elapsedRealtime();
                Uri uriIsEnabledMessage = HlsChunkSource.IsEnabledMessage(hlsMediaPlaylistColorUtilsCompanion2, segmentBaseHolder.IsEnabledMessageCompanion.WakelockPlusApiCodec);
                hlsChunkHolder2.IsEnabledMessageCompanion = hlsChunkSource3.ColorUtilsCompanion(uriIsEnabledMessage, iWakelockPlusApi, true, factory);
                if (hlsChunkHolder2.IsEnabledMessageCompanion == null) {
                    Uri uriIsEnabledMessage2 = HlsChunkSource.IsEnabledMessage(hlsMediaPlaylistColorUtilsCompanion2, segmentBaseHolder.IsEnabledMessageCompanion);
                    hlsChunkHolder2.IsEnabledMessageCompanion = hlsChunkSource3.ColorUtilsCompanion(uriIsEnabledMessage2, iWakelockPlusApi, false, factory);
                    if (hlsChunkHolder2.IsEnabledMessageCompanion == null && (!(zFlutterError = HlsMediaChunk.FlutterError(hlsMediaChunk3, uri2, hlsMediaPlaylistColorUtilsCompanion2, segmentBaseHolder, jColorUtilsCompanion)) || !segmentBaseHolder.IsEnabledMessage)) {
                        hlsChunkHolder2.IsEnabledMessageCompanion = HlsMediaChunk.IsEnabledMessageCompanion(hlsChunkSource3.FlutterError, hlsChunkSource3.ToggleMessageCompanion, hlsChunkSource3.ArtificialStackFrames[iWakelockPlusApi], jColorUtilsCompanion, hlsMediaPlaylistColorUtilsCompanion2, segmentBaseHolder, uri2, hlsChunkSource3.WakelockPlusApiCompanioncodec2, hlsChunkSource3.ICustomTabsService.ColorUtilsCompanion(), hlsChunkSource3.ICustomTabsService.ColorUtils(), hlsChunkSource3.WakelockPlusApiCompanion, hlsChunkSource3.ICustomTabsCallbackDefault, hlsChunkSource3._CREATION, hlsMediaChunk3, uriIsEnabledMessage2 == null ? null : hlsChunkSource3.Messages_gKt.ColorUtilsCompanion.get(uriIsEnabledMessage2), uriIsEnabledMessage == null ? null : hlsChunkSource3.Messages_gKt.ColorUtilsCompanion.get(uriIsEnabledMessage), zFlutterError, hlsChunkSource3.WakelockPlusApiCompanionExternalSyntheticLambda1, factory);
                    }
                }
            }
        }
        boolean z3 = this.ITrustedWebActivityCallback_Parcel.ColorUtils;
        Chunk chunk = this.ITrustedWebActivityCallback_Parcel.IsEnabledMessageCompanion;
        Uri uri5 = this.ITrustedWebActivityCallback_Parcel.FlutterError;
        if (z3) {
            this.WakelockPlusApiCodec = C.TIME_UNSET;
            this.ArtificialStackFrames = true;
            return true;
        }
        if (chunk == null) {
            if (uri5 == null) {
                return false;
            }
            this.ColorUtils.IsEnabledMessageCompanion(uri5);
            return false;
        }
        if (chunk instanceof HlsMediaChunk) {
            HlsMediaChunk hlsMediaChunk4 = (HlsMediaChunk) chunk;
            this.INotificationSideChannel = hlsMediaChunk4;
            this.IPostMessageService = hlsMediaChunk4.ICustomTabsCallback;
            this.WakelockPlusApiCodec = C.TIME_UNSET;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.add(hlsMediaChunk4);
            ImmutableList.Builder builder = ImmutableList.builder();
            for (HlsSampleQueue hlsSampleQueue2 : this.ICustomTabsServiceDefault) {
                builder.add(Integer.valueOf(hlsSampleQueue2.WakelockPlusApiCompanion()));
            }
            ImmutableList<Integer> immutableListBuild = builder.build();
            hlsMediaChunk4.ColorUtilsCompanion = this;
            hlsMediaChunk4.ToggleMessage = immutableListBuild;
            for (HlsSampleQueue hlsSampleQueue3 : this.ICustomTabsServiceDefault) {
                hlsSampleQueue3.IsEnabledMessage(hlsMediaChunk4.Messages_gKt);
                if (hlsMediaChunk4.ToggleMessageCompanion) {
                    hlsSampleQueue3.ICustomTabsCallbackDefault();
                }
            }
        }
        this.IPostMessageServiceStub = chunk;
        this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion(new LoadEventInfo(chunk.WakelockPlusApiCompanioncodec2, chunk.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ToggleMessageCompanion.IsEnabledMessage(chunk, this, this.WakelockPlusApi.ColorUtilsCompanion(chunk.ICustomTabsCallbackDefault))), chunk.ICustomTabsCallbackDefault, this.IPostMessageServiceDefault, chunk.ICustomTabsCallback, chunk._CREATION, chunk.CoroutineDebuggingKt, chunk.ArtificialStackFrames, chunk.WakelockPlusApiCodec);
        return true;
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:506)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:509)
        */
    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        /*
            r7 = this;
            boolean r0 = r7.ArtificialStackFrames
            if (r0 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            long r0 = r7.WakelockPlusApiCodec
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L13
            return r0
        L13:
            long r0 = r7.WakelockPlusApiCompanion
            java.util.ArrayList<androidx.media3.exoplayer.hls.HlsMediaChunk> r2 = r7.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r3 = r2.size()
            r4 = 1
            int r3 = r3 - r4
            java.lang.Object r2 = r2.get(r3)
            androidx.media3.exoplayer.hls.HlsMediaChunk r2 = (androidx.media3.exoplayer.hls.HlsMediaChunk) r2
            boolean r3 = r2.IsEnabledMessage
            if (r3 != 0) goto L3f
            java.util.ArrayList<androidx.media3.exoplayer.hls.HlsMediaChunk> r2 = r7.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r2 = r2.size()
            if (r2 <= r4) goto L3e
            java.util.ArrayList<androidx.media3.exoplayer.hls.HlsMediaChunk> r2 = r7.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r3 = r2.size()
            int r3 = r3 + (-2)
            java.lang.Object r2 = r2.get(r3)
            androidx.media3.exoplayer.hls.HlsMediaChunk r2 = (androidx.media3.exoplayer.hls.HlsMediaChunk) r2
            goto L3f
        L3e:
            r2 = 0
        L3f:
            if (r2 == 0) goto L47
            long r2 = r2.WakelockPlusApiCodec
            long r0 = java.lang.Math.max(r0, r2)
        L47:
            boolean r2 = r7.IEngagementSignalsCallback
            if (r2 == 0) goto L5e
            androidx.media3.exoplayer.hls.HlsSampleStreamWrapper$HlsSampleQueue[] r2 = r7.ICustomTabsServiceDefault
            int r3 = r2.length
            r4 = 0
        L4f:
            if (r4 >= r3) goto L5e
            r5 = r2[r4]
            long r5 = r5.WakelockPlusApi()
            long r0 = java.lang.Math.max(r0, r5)
            int r4 = r4 + 1
            goto L4f
        L5e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.hls.HlsSampleStreamWrapper.ColorUtils():long");
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        long j = this.WakelockPlusApiCodec;
        if (j != C.TIME_UNSET) {
            return j;
        }
        if (this.ArtificialStackFrames) {
            return Long.MIN_VALUE;
        }
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(r0.size() - 1).WakelockPlusApiCodec;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        return this.ToggleMessageCompanion.IsEnabledMessage != null;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
        int size;
        if (this.ToggleMessageCompanion.Messages_gKt == null && this.WakelockPlusApiCodec == C.TIME_UNSET) {
            if (this.ToggleMessageCompanion.IsEnabledMessage != null) {
                Assertions.FlutterError(this.IPostMessageServiceStub);
                HlsChunkSource hlsChunkSource = this.FlutterError;
                Chunk chunk = this.IPostMessageServiceStub;
                List<HlsMediaChunk> list = this.ICustomTabsCallbackStubProxy;
                if (hlsChunkSource.ColorUtilsCompanion == null && hlsChunkSource.ICustomTabsService.ColorUtils(j, chunk, list)) {
                    ((Loader.LoadTask) Assertions.IsEnabledMessageCompanion(this.ToggleMessageCompanion.IsEnabledMessage)).ColorUtils(false);
                    return;
                }
                return;
            }
            int size2 = this.ICustomTabsCallbackStubProxy.size();
            while (size2 > 0 && this.FlutterError.IsEnabledMessage(this.ICustomTabsCallbackStubProxy.get(size2 - 1)) == 2) {
                size2--;
            }
            if (size2 < this.ICustomTabsCallbackStubProxy.size()) {
                ColorUtils(size2);
            }
            HlsChunkSource hlsChunkSource2 = this.FlutterError;
            List<HlsMediaChunk> list2 = this.ICustomTabsCallbackStubProxy;
            if (hlsChunkSource2.ColorUtilsCompanion != null || hlsChunkSource2.ICustomTabsService.Messages_gKt() < 2) {
                size = list2.size();
            } else {
                size = hlsChunkSource2.ICustomTabsService.IsEnabledMessageCompanion(j, list2);
            }
            if (size < this.WakelockPlusApiCompanionExternalSyntheticLambda1.size()) {
                ColorUtils(size);
            }
        }
    }

    public final boolean IsEnabledMessageCompanion(long j, boolean z) {
        HlsMediaChunk hlsMediaChunk;
        this.WakelockPlusApiCompanion = j;
        if (this.WakelockPlusApiCodec != C.TIME_UNSET) {
            this.WakelockPlusApiCodec = j;
            return true;
        }
        if (this.FlutterError.IsEnabledMessage) {
            for (int i = 0; i < this.WakelockPlusApiCompanionExternalSyntheticLambda1.size(); i++) {
                hlsMediaChunk = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(i);
                if (hlsMediaChunk.ArtificialStackFrames == j) {
                    break;
                }
            }
            hlsMediaChunk = null;
        } else {
            hlsMediaChunk = null;
        }
        if (this.IEngagementSignalsCallback && !z && ColorUtils(j, hlsMediaChunk)) {
            return false;
        }
        this.WakelockPlusApiCodec = j;
        this.ArtificialStackFrames = false;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.clear();
        if (this.ToggleMessageCompanion.IsEnabledMessage != null) {
            if (this.IEngagementSignalsCallback) {
                for (HlsSampleQueue hlsSampleQueue : this.ICustomTabsServiceDefault) {
                    hlsSampleQueue.ColorUtils();
                }
            }
            ((Loader.LoadTask) Assertions.IsEnabledMessageCompanion(this.ToggleMessageCompanion.IsEnabledMessage)).ColorUtils(false);
        } else {
            this.ToggleMessageCompanion.Messages_gKt = null;
            IsEnabledMessageCompanion();
        }
        return true;
    }
}
