package androidx.media3.exoplayer.rtsp;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.rtsp.RtpDataChannel;
import androidx.media3.exoplayer.rtsp.RtpDataLoadable;
import androidx.media3.exoplayer.rtsp.RtspClient;
import androidx.media3.exoplayer.rtsp.RtspClient.MessageListener;
import androidx.media3.exoplayer.rtsp.RtspMediaPeriod;
import androidx.media3.exoplayer.rtsp.RtspMediaSource;
import androidx.media3.exoplayer.rtsp.RtspMessageChannel;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.net.BindException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes6.dex */
final class RtspMediaPeriod implements MediaPeriod {
    private long ArtificialStackFrames;
    boolean ColorUtils;
    final RtspClient ColorUtilsCompanion;
    private boolean CoroutineDebuggingKt;
    boolean FlutterError;
    private final List<RtpLoadInfo> ICustomTabsCallback;
    private IOException ICustomTabsCallbackDefault;
    private ImmutableList<TrackGroup> ICustomTabsCallbackStubProxy;
    private boolean ICustomTabsCallback_Parcel;
    final List<RtspLoaderWrapper> IsEnabledMessage;
    private final Allocator IsEnabledMessageCompanion;
    private final InternalListener Messages_gKt;
    private boolean ToggleMessage;
    private final Handler ToggleMessageCompanion = Util.IsEnabledMessageCompanion();
    private MediaPeriod.Callback WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private final Listener WakelockPlusApiCompanion;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private RtspMediaSource.RtspPlaybackException WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long WakelockPlusApiCompanioncodec2;
    private long _BOUNDARY;
    private final RtpDataChannel.Factory _CREATION;

    interface Listener {
        void ColorUtils();

        void IsEnabledMessageCompanion(RtspSessionTiming rtspSessionTiming);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long FlutterError(long j, SeekParameters seekParameters) {
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
    }

    static /* synthetic */ RtpDataLoadable ColorUtilsCompanion(RtspMediaPeriod rtspMediaPeriod, Uri uri) {
        for (int i = 0; i < rtspMediaPeriod.IsEnabledMessage.size(); i++) {
            if (!rtspMediaPeriod.IsEnabledMessage.get(i).FlutterError) {
                RtpLoadInfo rtpLoadInfo = rtspMediaPeriod.IsEnabledMessage.get(i).ColorUtils;
                if (rtpLoadInfo.FlutterError.WakelockPlusApi.FlutterError.equals(uri)) {
                    return rtpLoadInfo.FlutterError;
                }
            }
        }
        return null;
    }

    static /* synthetic */ int FlutterError(RtspMediaPeriod rtspMediaPeriod) {
        int i = rtspMediaPeriod.WakelockPlusApiCodec;
        rtspMediaPeriod.WakelockPlusApiCodec = i + 1;
        return i;
    }

    static /* synthetic */ void ICustomTabsCallback(RtspMediaPeriod rtspMediaPeriod) {
        rtspMediaPeriod.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
        for (int i = 0; i < rtspMediaPeriod.IsEnabledMessage.size(); i++) {
            rtspMediaPeriod.WakelockPlusApiCompanionExternalSyntheticLambda0 &= rtspMediaPeriod.IsEnabledMessage.get(i).FlutterError;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void ICustomTabsCallbackStubProxy(RtspMediaPeriod rtspMediaPeriod) {
        rtspMediaPeriod.ToggleMessage = true;
        RtspClient rtspClient = rtspMediaPeriod.ColorUtilsCompanion;
        try {
            rtspClient.close();
            RtspMessageChannel rtspMessageChannel = new RtspMessageChannel(rtspClient.new MessageListener());
            rtspClient.ColorUtilsCompanion = rtspMessageChannel;
            rtspMessageChannel.ColorUtils(rtspClient.ColorUtils(rtspClient.ToggleMessage));
            rtspClient.Messages_gKt = null;
            rtspClient.ColorUtils = false;
            rtspClient.ToggleMessageCompanion = null;
        } catch (IOException e) {
            rtspClient.IsEnabledMessageCompanion.FlutterError(new RtspMediaSource.RtspPlaybackException(e));
        }
        RtpDataChannel.Factory factoryIsEnabledMessage = rtspMediaPeriod._CREATION.IsEnabledMessage();
        if (factoryIsEnabledMessage == null) {
            rtspMediaPeriod.WakelockPlusApiCompanionExternalSyntheticLambda1 = new RtspMediaSource.RtspPlaybackException("No fallback data channel factory for TCP retry");
            return;
        }
        ArrayList arrayList = new ArrayList(rtspMediaPeriod.IsEnabledMessage.size());
        ArrayList arrayList2 = new ArrayList(rtspMediaPeriod.ICustomTabsCallback.size());
        for (int i = 0; i < rtspMediaPeriod.IsEnabledMessage.size(); i++) {
            RtspLoaderWrapper rtspLoaderWrapper = rtspMediaPeriod.IsEnabledMessage.get(i);
            if (!rtspLoaderWrapper.FlutterError) {
                RtspLoaderWrapper rtspLoaderWrapper2 = rtspMediaPeriod.new RtspLoaderWrapper(rtspLoaderWrapper.ColorUtils.IsEnabledMessage, i, factoryIsEnabledMessage);
                arrayList.add(rtspLoaderWrapper2);
                rtspLoaderWrapper2.IsEnabledMessageCompanion.IsEnabledMessage(rtspLoaderWrapper2.ColorUtils.FlutterError, RtspMediaPeriod.this.Messages_gKt, 0);
                if (rtspMediaPeriod.ICustomTabsCallback.contains(rtspLoaderWrapper.ColorUtils)) {
                    arrayList2.add(rtspLoaderWrapper2.ColorUtils);
                }
            } else {
                arrayList.add(rtspLoaderWrapper);
            }
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) rtspMediaPeriod.IsEnabledMessage);
        rtspMediaPeriod.IsEnabledMessage.clear();
        rtspMediaPeriod.IsEnabledMessage.addAll(arrayList);
        rtspMediaPeriod.ICustomTabsCallback.clear();
        rtspMediaPeriod.ICustomTabsCallback.addAll(arrayList2);
        for (int i2 = 0; i2 < immutableListCopyOf.size(); i2++) {
            RtspLoaderWrapper rtspLoaderWrapper3 = (RtspLoaderWrapper) immutableListCopyOf.get(i2);
            if (!rtspLoaderWrapper3.FlutterError) {
                rtspLoaderWrapper3.ColorUtils.FlutterError.FlutterError = true;
                rtspLoaderWrapper3.FlutterError = true;
                ICustomTabsCallback(RtspMediaPeriod.this);
            }
        }
    }

    static /* synthetic */ boolean ICustomTabsService(RtspMediaPeriod rtspMediaPeriod) {
        rtspMediaPeriod.ToggleMessage = true;
        return true;
    }

    static /* synthetic */ long IsEnabledMessageCompanion(RtspMediaPeriod rtspMediaPeriod) {
        rtspMediaPeriod.WakelockPlusApiCompanioncodec2 = C.TIME_UNSET;
        return C.TIME_UNSET;
    }

    static /* synthetic */ long ToggleMessage(RtspMediaPeriod rtspMediaPeriod) {
        rtspMediaPeriod.ArtificialStackFrames = C.TIME_UNSET;
        return C.TIME_UNSET;
    }

    static /* synthetic */ boolean WakelockPlusApiCodec(RtspMediaPeriod rtspMediaPeriod) {
        rtspMediaPeriod.FlutterError = true;
        return true;
    }

    static /* synthetic */ long WakelockPlusApiCompanionExternalSyntheticLambda1(RtspMediaPeriod rtspMediaPeriod) {
        rtspMediaPeriod._BOUNDARY = C.TIME_UNSET;
        return C.TIME_UNSET;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void _BOUNDARY(RtspMediaPeriod rtspMediaPeriod) {
        if (rtspMediaPeriod.ColorUtils || rtspMediaPeriod.CoroutineDebuggingKt) {
            return;
        }
        for (int i = 0; i < rtspMediaPeriod.IsEnabledMessage.size(); i++) {
            if (rtspMediaPeriod.IsEnabledMessage.get(i).IsEnabledMessage.Messages_gKt() == null) {
                return;
            }
        }
        rtspMediaPeriod.CoroutineDebuggingKt = true;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) rtspMediaPeriod.IsEnabledMessage);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        for (int i2 = 0; i2 < immutableListCopyOf.size(); i2++) {
            builder.add(new TrackGroup(Integer.toString(i2), (Format) Assertions.FlutterError(((RtspLoaderWrapper) immutableListCopyOf.get(i2)).IsEnabledMessage.Messages_gKt())));
        }
        rtspMediaPeriod.ICustomTabsCallbackStubProxy = builder.build();
        ((MediaPeriod.Callback) Assertions.FlutterError(rtspMediaPeriod.WakelockPlusApi)).ColorUtilsCompanion((MediaPeriod) rtspMediaPeriod);
    }

    public RtspMediaPeriod(Allocator allocator, RtpDataChannel.Factory factory, Uri uri, Listener listener, String str, SocketFactory socketFactory, boolean z) {
        this.IsEnabledMessageCompanion = allocator;
        this._CREATION = factory;
        this.WakelockPlusApiCompanion = listener;
        InternalListener internalListener = new InternalListener(this, (byte) 0);
        this.Messages_gKt = internalListener;
        this.ColorUtilsCompanion = new RtspClient(internalListener, internalListener, str, uri, socketFactory, z);
        this.IsEnabledMessage = new ArrayList();
        this.ICustomTabsCallback = new ArrayList();
        this.WakelockPlusApiCompanioncodec2 = C.TIME_UNSET;
        this._BOUNDARY = C.TIME_UNSET;
        this.ArtificialStackFrames = C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
        this.WakelockPlusApi = callback;
        try {
            RtspClient rtspClient = this.ColorUtilsCompanion;
            try {
                rtspClient.ColorUtilsCompanion.ColorUtils(rtspClient.ColorUtils(rtspClient.ToggleMessage));
                RtspClient.MessageSender messageSender = rtspClient.FlutterError;
                messageSender.IsEnabledMessageCompanion(messageSender.ColorUtils(4, rtspClient.Messages_gKt, ImmutableMap.of(), rtspClient.ToggleMessage));
            } catch (IOException e) {
                Util.FlutterError(rtspClient.ColorUtilsCompanion);
                throw e;
            }
        } catch (IOException e2) {
            this.ICustomTabsCallbackDefault = e2;
            Util.FlutterError(this.ColorUtilsCompanion);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessageCompanion() throws IOException {
        IOException iOException = this.ICustomTabsCallbackDefault;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray FlutterError() {
        Assertions.FlutterError(this.CoroutineDebuggingKt);
        return new TrackGroupArray((TrackGroup[]) ((ImmutableList) Assertions.FlutterError(this.ICustomTabsCallbackStubProxy)).toArray(new TrackGroup[0]));
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            if (sampleStreamArr[i] != null && (exoTrackSelectionArr[i] == null || !zArr[i])) {
                sampleStreamArr[i] = null;
            }
        }
        this.ICustomTabsCallback.clear();
        for (int i2 = 0; i2 < exoTrackSelectionArr.length; i2++) {
            ExoTrackSelection exoTrackSelection = exoTrackSelectionArr[i2];
            if (exoTrackSelection != null) {
                TrackGroup trackGroupToggleMessageCompanion = exoTrackSelection.ToggleMessageCompanion();
                int iIndexOf = ((ImmutableList) Assertions.FlutterError(this.ICustomTabsCallbackStubProxy)).indexOf(trackGroupToggleMessageCompanion);
                this.ICustomTabsCallback.add(((RtspLoaderWrapper) Assertions.FlutterError(this.IsEnabledMessage.get(iIndexOf))).ColorUtils);
                if (this.ICustomTabsCallbackStubProxy.contains(trackGroupToggleMessageCompanion) && sampleStreamArr[i2] == null) {
                    sampleStreamArr[i2] = new SampleStreamImpl(iIndexOf);
                    zArr2[i2] = true;
                }
            }
        }
        for (int i3 = 0; i3 < this.IsEnabledMessage.size(); i3++) {
            RtspLoaderWrapper rtspLoaderWrapper = this.IsEnabledMessage.get(i3);
            if (!this.ICustomTabsCallback.contains(rtspLoaderWrapper.ColorUtils) && !rtspLoaderWrapper.FlutterError) {
                rtspLoaderWrapper.ColorUtils.FlutterError.FlutterError = true;
                rtspLoaderWrapper.FlutterError = true;
                ICustomTabsCallback(RtspMediaPeriod.this);
            }
        }
        this.ICustomTabsCallback_Parcel = true;
        if (j != 0) {
            this._BOUNDARY = j;
            this.WakelockPlusApiCompanioncodec2 = j;
            this.ArtificialStackFrames = j;
        }
        Messages_gKt();
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessage(long j) {
        if (ColorUtils() == 0 && !this.ToggleMessage) {
            this.ArtificialStackFrames = j;
            return j;
        }
        ColorUtilsCompanion(j, false);
        this._BOUNDARY = j;
        if (this.WakelockPlusApiCompanioncodec2 != C.TIME_UNSET) {
            int i = this.ColorUtilsCompanion.WakelockPlusApi;
            if (i == 1) {
                return j;
            }
            if (i == 2) {
                this.WakelockPlusApiCompanioncodec2 = j;
                this.ColorUtilsCompanion.ColorUtils(j);
                return j;
            }
            throw new IllegalStateException();
        }
        for (int i2 = 0; i2 < this.IsEnabledMessage.size(); i2++) {
            if (!this.IsEnabledMessage.get(i2).IsEnabledMessage.IsEnabledMessage(j, false)) {
                this.WakelockPlusApiCompanioncodec2 = j;
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                    for (int i3 = 0; i3 < this.IsEnabledMessage.size(); i3++) {
                        RtspLoaderWrapper rtspLoaderWrapper = this.IsEnabledMessage.get(i3);
                        Assertions.FlutterError(rtspLoaderWrapper.FlutterError);
                        rtspLoaderWrapper.FlutterError = false;
                        ICustomTabsCallback(RtspMediaPeriod.this);
                        rtspLoaderWrapper.IsEnabledMessageCompanion.IsEnabledMessage(rtspLoaderWrapper.ColorUtils.FlutterError, RtspMediaPeriod.this.Messages_gKt, 0);
                    }
                    if (this.ToggleMessage) {
                        this.ColorUtilsCompanion.IsEnabledMessage(Util.ColorUtils(j));
                    } else {
                        this.ColorUtilsCompanion.ColorUtils(j);
                    }
                } else {
                    this.ColorUtilsCompanion.ColorUtils(j);
                }
                for (int i4 = 0; i4 < this.IsEnabledMessage.size(); i4++) {
                    RtspLoaderWrapper rtspLoaderWrapper2 = this.IsEnabledMessage.get(i4);
                    if (!rtspLoaderWrapper2.FlutterError) {
                        RtpExtractor rtpExtractor = (RtpExtractor) Assertions.FlutterError(rtspLoaderWrapper2.ColorUtils.FlutterError.ColorUtils);
                        synchronized (rtpExtractor.ColorUtils) {
                            rtpExtractor.IsEnabledMessageCompanion = true;
                        }
                        rtspLoaderWrapper2.IsEnabledMessage.ICustomTabsCallback();
                        rtspLoaderWrapper2.IsEnabledMessage.ColorUtils(j);
                    }
                }
                return j;
            }
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 || this.IsEnabledMessage.isEmpty()) {
            return Long.MIN_VALUE;
        }
        long j = this._BOUNDARY;
        if (j != C.TIME_UNSET) {
            return j;
        }
        boolean z = true;
        long jMin = Long.MAX_VALUE;
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            RtspLoaderWrapper rtspLoaderWrapper = this.IsEnabledMessage.get(i);
            if (!rtspLoaderWrapper.FlutterError) {
                jMin = Math.min(jMin, rtspLoaderWrapper.IsEnabledMessage.WakelockPlusApi());
                z = false;
            }
        }
        if (z || jMin == Long.MIN_VALUE) {
            return 0L;
        }
        return jMin;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        return ColorUtils();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        return A_();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Messages_gKt() {
        boolean z = true;
        for (int i = 0; i < this.ICustomTabsCallback.size(); i++) {
            z &= this.ICustomTabsCallback.get(i).ColorUtils != null;
        }
        if (z && this.ICustomTabsCallback_Parcel) {
            RtspClient rtspClient = this.ColorUtilsCompanion;
            rtspClient.IsEnabledMessage.addAll(this.ICustomTabsCallback);
            rtspClient.ColorUtilsCompanion();
        }
    }

    final class ExtractorOutputImpl implements ExtractorOutput {
        private final TrackOutput ColorUtils;

        @Override // androidx.media3.extractor.ExtractorOutput
        public final void IsEnabledMessageCompanion(SeekMap seekMap) {
        }

        /* synthetic */ ExtractorOutputImpl(RtspMediaPeriod rtspMediaPeriod, TrackOutput trackOutput, byte b) {
            this(trackOutput);
        }

        private ExtractorOutputImpl(TrackOutput trackOutput) {
            this.ColorUtils = trackOutput;
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        public final void ColorUtilsCompanion() {
            Handler handler = RtspMediaPeriod.this.ToggleMessageCompanion;
            final RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.RtspMediaPeriod$ExtractorOutputImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    RtspMediaPeriod._BOUNDARY(rtspMediaPeriod);
                }
            });
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        public final TrackOutput IsEnabledMessage(int i, int i2) {
            return this.ColorUtils;
        }
    }

    final class InternalListener implements Loader.Callback<RtpDataLoadable>, SampleQueue.UpstreamFormatChangedListener, RtspClient.SessionInfoListener, RtspClient.PlaybackEventListener {
        private InternalListener() {
        }

        /* synthetic */ InternalListener(RtspMediaPeriod rtspMediaPeriod, byte b) {
            this();
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* synthetic */ void ColorUtils(Loader.Loadable loadable, long j, long j2) {
            RtpDataLoadable rtpDataLoadable = (RtpDataLoadable) loadable;
            if (RtspMediaPeriod.this.ColorUtils() == 0) {
                if (RtspMediaPeriod.this.ToggleMessage) {
                    return;
                }
                RtspMediaPeriod.ICustomTabsCallbackStubProxy(RtspMediaPeriod.this);
                return;
            }
            int i = 0;
            while (true) {
                if (i >= RtspMediaPeriod.this.IsEnabledMessage.size()) {
                    break;
                }
                RtspLoaderWrapper rtspLoaderWrapper = (RtspLoaderWrapper) RtspMediaPeriod.this.IsEnabledMessage.get(i);
                if (rtspLoaderWrapper.ColorUtils.FlutterError != rtpDataLoadable) {
                    i++;
                } else if (!rtspLoaderWrapper.FlutterError) {
                    rtspLoaderWrapper.ColorUtils.FlutterError.FlutterError = true;
                    rtspLoaderWrapper.FlutterError = true;
                    RtspMediaPeriod.ICustomTabsCallback(RtspMediaPeriod.this);
                }
            }
            RtspMediaPeriod.this.ColorUtilsCompanion.WakelockPlusApi = 1;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* bridge */ /* synthetic */ void IsEnabledMessage(Loader.Loadable loadable, long j, long j2, boolean z) {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.Callback
        public final /* synthetic */ Loader.LoadErrorAction IsEnabledMessageCompanion(Loader.Loadable loadable, long j, long j2, IOException iOException, int i) {
            RtpDataLoadable rtpDataLoadable = (RtpDataLoadable) loadable;
            if (!RtspMediaPeriod.this.CoroutineDebuggingKt) {
                RtspMediaPeriod.this.ICustomTabsCallbackDefault = iOException;
            } else if (!(iOException.getCause() instanceof BindException)) {
                RtspMediaPeriod.this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new RtspMediaSource.RtspPlaybackException(rtpDataLoadable.WakelockPlusApi.FlutterError.toString(), iOException);
            } else if (RtspMediaPeriod.FlutterError(RtspMediaPeriod.this) < 3) {
                return Loader.IsEnabledMessageCompanion;
            }
            return Loader.ColorUtilsCompanion;
        }

        @Override // androidx.media3.exoplayer.source.SampleQueue.UpstreamFormatChangedListener
        public final void ToggleMessage() {
            Handler handler = RtspMediaPeriod.this.ToggleMessageCompanion;
            final RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.rtsp.RtspMediaPeriod$InternalListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    RtspMediaPeriod._BOUNDARY(rtspMediaPeriod);
                }
            });
        }

        @Override // androidx.media3.exoplayer.rtsp.RtspClient.PlaybackEventListener
        public final void IsEnabledMessageCompanion() {
            RtspMediaPeriod.this.ColorUtilsCompanion.IsEnabledMessage(RtspMediaPeriod.this.WakelockPlusApiCompanioncodec2 != C.TIME_UNSET ? Util.ColorUtils(RtspMediaPeriod.this.WakelockPlusApiCompanioncodec2) : RtspMediaPeriod.this.ArtificialStackFrames != C.TIME_UNSET ? Util.ColorUtils(RtspMediaPeriod.this.ArtificialStackFrames) : 0L);
        }

        @Override // androidx.media3.exoplayer.rtsp.RtspClient.PlaybackEventListener
        public final void ColorUtilsCompanion(long j, ImmutableList<RtspTrackTiming> immutableList) {
            ArrayList arrayList = new ArrayList(immutableList.size());
            for (int i = 0; i < immutableList.size(); i++) {
                arrayList.add((String) Assertions.FlutterError(immutableList.get(i).FlutterError.getPath()));
            }
            for (int i2 = 0; i2 < RtspMediaPeriod.this.ICustomTabsCallback.size(); i2++) {
                if (!arrayList.contains(((RtpLoadInfo) RtspMediaPeriod.this.ICustomTabsCallback.get(i2)).FlutterError.WakelockPlusApi.FlutterError.getPath())) {
                    RtspMediaPeriod.this.WakelockPlusApiCompanion.ColorUtils();
                    if (RtspMediaPeriod.WakelockPlusApiCompanion(RtspMediaPeriod.this)) {
                        RtspMediaPeriod.WakelockPlusApiCodec(RtspMediaPeriod.this);
                        RtspMediaPeriod.IsEnabledMessageCompanion(RtspMediaPeriod.this);
                        RtspMediaPeriod.WakelockPlusApiCompanionExternalSyntheticLambda1(RtspMediaPeriod.this);
                        RtspMediaPeriod.ToggleMessage(RtspMediaPeriod.this);
                    }
                }
            }
            for (int i3 = 0; i3 < immutableList.size(); i3++) {
                RtspTrackTiming rtspTrackTiming = immutableList.get(i3);
                RtpDataLoadable rtpDataLoadableColorUtilsCompanion = RtspMediaPeriod.ColorUtilsCompanion(RtspMediaPeriod.this, rtspTrackTiming.FlutterError);
                if (rtpDataLoadableColorUtilsCompanion != null) {
                    long j2 = rtspTrackTiming.IsEnabledMessage;
                    if (j2 != C.TIME_UNSET && !((RtpExtractor) Assertions.FlutterError(rtpDataLoadableColorUtilsCompanion.ColorUtils)).IsEnabledMessage) {
                        rtpDataLoadableColorUtilsCompanion.ColorUtils.ColorUtilsCompanion = j2;
                    }
                    int i4 = rtspTrackTiming.IsEnabledMessageCompanion;
                    if (!((RtpExtractor) Assertions.FlutterError(rtpDataLoadableColorUtilsCompanion.ColorUtils)).IsEnabledMessage) {
                        rtpDataLoadableColorUtilsCompanion.ColorUtils.FlutterError = i4;
                    }
                    if (RtspMediaPeriod.WakelockPlusApiCompanion(RtspMediaPeriod.this) && RtspMediaPeriod.this.WakelockPlusApiCompanioncodec2 == RtspMediaPeriod.this._BOUNDARY) {
                        long j3 = rtspTrackTiming.IsEnabledMessage;
                        rtpDataLoadableColorUtilsCompanion.IsEnabledMessageCompanion = j;
                        rtpDataLoadableColorUtilsCompanion.ColorUtilsCompanion = j3;
                    }
                }
            }
            if (!RtspMediaPeriod.WakelockPlusApiCompanion(RtspMediaPeriod.this)) {
                if (RtspMediaPeriod.this.ArtificialStackFrames == C.TIME_UNSET || !RtspMediaPeriod.this.ToggleMessage) {
                    return;
                }
                RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
                rtspMediaPeriod.IsEnabledMessage(rtspMediaPeriod.ArtificialStackFrames);
                RtspMediaPeriod.ToggleMessage(RtspMediaPeriod.this);
                return;
            }
            if (RtspMediaPeriod.this.WakelockPlusApiCompanioncodec2 == RtspMediaPeriod.this._BOUNDARY) {
                RtspMediaPeriod.IsEnabledMessageCompanion(RtspMediaPeriod.this);
                RtspMediaPeriod.WakelockPlusApiCompanionExternalSyntheticLambda1(RtspMediaPeriod.this);
            } else {
                RtspMediaPeriod.IsEnabledMessageCompanion(RtspMediaPeriod.this);
                RtspMediaPeriod rtspMediaPeriod2 = RtspMediaPeriod.this;
                rtspMediaPeriod2.IsEnabledMessage(rtspMediaPeriod2._BOUNDARY);
            }
        }

        @Override // androidx.media3.exoplayer.rtsp.RtspClient.PlaybackEventListener
        public final void FlutterError(RtspMediaSource.RtspPlaybackException rtspPlaybackException) {
            if (!(rtspPlaybackException instanceof RtspMediaSource.RtspUdpUnsupportedTransportException) || RtspMediaPeriod.this.ToggleMessage) {
                RtspMediaPeriod.this.WakelockPlusApiCompanionExternalSyntheticLambda1 = rtspPlaybackException;
            } else {
                RtspMediaPeriod.ICustomTabsCallbackStubProxy(RtspMediaPeriod.this);
            }
        }

        @Override // androidx.media3.exoplayer.rtsp.RtspClient.SessionInfoListener
        public final void ColorUtils(RtspSessionTiming rtspSessionTiming, ImmutableList<RtspMediaTrack> immutableList) {
            for (int i = 0; i < immutableList.size(); i++) {
                RtspMediaTrack rtspMediaTrack = immutableList.get(i);
                RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
                RtspLoaderWrapper rtspLoaderWrapper = rtspMediaPeriod.new RtspLoaderWrapper(rtspMediaTrack, i, rtspMediaPeriod._CREATION);
                RtspMediaPeriod.this.IsEnabledMessage.add(rtspLoaderWrapper);
                rtspLoaderWrapper.IsEnabledMessageCompanion.IsEnabledMessage(rtspLoaderWrapper.ColorUtils.FlutterError, RtspMediaPeriod.this.Messages_gKt, 0);
            }
            RtspMediaPeriod.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(rtspSessionTiming);
        }

        @Override // androidx.media3.exoplayer.rtsp.RtspClient.SessionInfoListener
        public final void ColorUtils(String str, Throwable th) {
            RtspMediaPeriod.this.ICustomTabsCallbackDefault = th == null ? new IOException(str) : new IOException(str, th);
        }
    }

    final class SampleStreamImpl implements SampleStream {
        private final int ColorUtils;

        public SampleStreamImpl(int i) {
            this.ColorUtils = i;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final void D_() throws RtspMediaSource.RtspPlaybackException {
            if (RtspMediaPeriod.this.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                throw RtspMediaPeriod.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final boolean C_() {
            RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
            int i = this.ColorUtils;
            if (!rtspMediaPeriod.FlutterError) {
                RtspLoaderWrapper rtspLoaderWrapper = rtspMediaPeriod.IsEnabledMessage.get(i);
                if (rtspLoaderWrapper.IsEnabledMessage.IsEnabledMessage(rtspLoaderWrapper.FlutterError)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int ColorUtilsCompanion(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
            int i2 = this.ColorUtils;
            if (rtspMediaPeriod.FlutterError) {
                return -3;
            }
            RtspLoaderWrapper rtspLoaderWrapper = rtspMediaPeriod.IsEnabledMessage.get(i2);
            return rtspLoaderWrapper.IsEnabledMessage.FlutterError(formatHolder, decoderInputBuffer, i, rtspLoaderWrapper.FlutterError);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int FlutterError(long j) {
            RtspMediaPeriod rtspMediaPeriod = RtspMediaPeriod.this;
            int i = this.ColorUtils;
            if (rtspMediaPeriod.FlutterError) {
                return -3;
            }
            RtspLoaderWrapper rtspLoaderWrapper = rtspMediaPeriod.IsEnabledMessage.get(i);
            int iColorUtilsCompanion = rtspLoaderWrapper.IsEnabledMessage.ColorUtilsCompanion(j, rtspLoaderWrapper.FlutterError);
            rtspLoaderWrapper.IsEnabledMessage.ColorUtils(iColorUtilsCompanion);
            return iColorUtilsCompanion;
        }
    }

    final class RtspLoaderWrapper {
        public final RtpLoadInfo ColorUtils;
        boolean ColorUtilsCompanion;
        boolean FlutterError;
        final SampleQueue IsEnabledMessage;
        final Loader IsEnabledMessageCompanion;

        public RtspLoaderWrapper(RtspMediaTrack rtspMediaTrack, int i, RtpDataChannel.Factory factory) {
            StringBuilder sb = new StringBuilder("ExoPlayer:RtspMediaPeriod:RtspLoaderWrapper ");
            sb.append(i);
            this.IsEnabledMessageCompanion = new Loader(sb.toString());
            SampleQueue sampleQueueColorUtils = SampleQueue.ColorUtils(RtspMediaPeriod.this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = sampleQueueColorUtils;
            this.ColorUtils = RtspMediaPeriod.this.new RtpLoadInfo(rtspMediaTrack, i, sampleQueueColorUtils, factory);
            sampleQueueColorUtils.IsEnabledMessage(RtspMediaPeriod.this.Messages_gKt);
        }
    }

    final class RtpLoadInfo {
        String ColorUtils;
        final RtpDataLoadable FlutterError;
        public final RtspMediaTrack IsEnabledMessage;

        public RtpLoadInfo(RtspMediaTrack rtspMediaTrack, int i, TrackOutput trackOutput, RtpDataChannel.Factory factory) {
            this.IsEnabledMessage = rtspMediaTrack;
            this.FlutterError = new RtpDataLoadable(i, rtspMediaTrack, new RtpDataLoadable.EventListener() { // from class: androidx.media3.exoplayer.rtsp.RtspMediaPeriod$RtpLoadInfo$$ExternalSyntheticLambda0
                @Override // androidx.media3.exoplayer.rtsp.RtpDataLoadable.EventListener
                public final void FlutterError(String str, RtpDataChannel rtpDataChannel) {
                    RtspMediaPeriod.RtpLoadInfo rtpLoadInfo = this.ColorUtilsCompanion;
                    rtpLoadInfo.ColorUtils = str;
                    RtspMessageChannel.InterleavedBinaryDataListener interleavedBinaryDataListenerFlutterError = rtpDataChannel.FlutterError();
                    if (interleavedBinaryDataListenerFlutterError != null) {
                        RtspMediaPeriod.this.ColorUtilsCompanion.ColorUtilsCompanion.ColorUtils.put(Integer.valueOf(rtpDataChannel.IsEnabledMessage()), interleavedBinaryDataListenerFlutterError);
                        RtspMediaPeriod.ICustomTabsService(RtspMediaPeriod.this);
                    }
                    RtspMediaPeriod.this.Messages_gKt();
                }
            }, new ExtractorOutputImpl(RtspMediaPeriod.this, trackOutput, (byte) 0), factory);
        }
    }

    static /* synthetic */ boolean WakelockPlusApiCompanion(RtspMediaPeriod rtspMediaPeriod) {
        return rtspMediaPeriod.WakelockPlusApiCompanioncodec2 != C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void ColorUtilsCompanion(long j, boolean z) {
        if (this.WakelockPlusApiCompanioncodec2 != C.TIME_UNSET) {
            return;
        }
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            RtspLoaderWrapper rtspLoaderWrapper = this.IsEnabledMessage.get(i);
            if (!rtspLoaderWrapper.FlutterError) {
                rtspLoaderWrapper.IsEnabledMessage.ColorUtilsCompanion(j, z, true);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        return !this.WakelockPlusApiCompanionExternalSyntheticLambda0 && (this.ColorUtilsCompanion.WakelockPlusApi == 2 || this.ColorUtilsCompanion.WakelockPlusApi == 1);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long ToggleMessageCompanion() {
        if (!this.FlutterError) {
            return C.TIME_UNSET;
        }
        this.FlutterError = false;
        return 0L;
    }
}
