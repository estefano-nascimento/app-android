package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.drm.DrmSessionManager;
import androidx.media3.exoplayer.source.LoadEventInfo;
import androidx.media3.exoplayer.source.MediaLoadData;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.exoplayer.source.SampleStream;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.chunk.ChunkSource;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.Loader;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ChunkSampleStream<T extends ChunkSource> implements SampleStream, SequenceableLoader, Loader.Callback<Chunk>, Loader.ReleaseCallback {
    private final Loader ArtificialStackFrames;
    public final T ColorUtils;
    public final SampleQueue[] ColorUtilsCompanion;
    private int CoroutineDebuggingKt;
    public final int[] FlutterError;
    private final ArrayList<BaseMediaChunk> ICustomTabsCallback;
    private Format ICustomTabsCallbackDefault;
    private final List<BaseMediaChunk> ICustomTabsCallbackStubProxy;
    private ReleaseCallback<T> ICustomTabsCallback_Parcel;
    private final SampleQueue ICustomTabsServiceDefault;
    boolean IsEnabledMessage;
    public final boolean[] IsEnabledMessageCompanion;
    private BaseMediaChunk Messages_gKt;
    private final SequenceableLoader.Callback<ChunkSampleStream<T>> ToggleMessage;
    long ToggleMessageCompanion;
    private final BaseMediaChunkOutput WakelockPlusApi;
    private Chunk WakelockPlusApiCodec;
    public final int WakelockPlusApiCompanion;
    private final LoadErrorHandlingPolicy WakelockPlusApiCompanionExternalSyntheticLambda0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Format[] WakelockPlusApiCompanioncodec2;
    private final ChunkHolder _BOUNDARY;
    private final MediaSourceEventListener.EventDispatcher _CREATION;

    public interface ReleaseCallback<T extends ChunkSource> {
        void IsEnabledMessageCompanion(ChunkSampleStream<T> chunkSampleStream);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ void ColorUtils(Loader.Loadable loadable, long j, long j2) {
        Chunk chunk = (Chunk) loadable;
        this.WakelockPlusApiCodec = null;
        this.ColorUtils.IsEnabledMessage(chunk);
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.WakelockPlusApiCompanioncodec2, chunk.WakelockPlusApiCompanionExternalSyntheticLambda0, chunk.ToggleMessageCompanion(), chunk.IsEnabledMessageCompanion(), j, j2, chunk.ColorUtilsCompanion());
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        long j3 = chunk.WakelockPlusApiCompanioncodec2;
        loadErrorHandlingPolicy.ColorUtils();
        this._CREATION.ColorUtilsCompanion(loadEventInfo, chunk.ICustomTabsCallbackDefault, this.WakelockPlusApiCompanion, chunk.ICustomTabsCallback, chunk._CREATION, chunk.CoroutineDebuggingKt, chunk.ArtificialStackFrames, chunk.WakelockPlusApiCodec);
        this.ToggleMessage.ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ void IsEnabledMessage(Loader.Loadable loadable, long j, long j2, boolean z) {
        Chunk chunk = (Chunk) loadable;
        this.WakelockPlusApiCodec = null;
        this.Messages_gKt = null;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.WakelockPlusApiCompanioncodec2, chunk.WakelockPlusApiCompanionExternalSyntheticLambda0, chunk.ToggleMessageCompanion(), chunk.IsEnabledMessageCompanion(), j, j2, chunk.ColorUtilsCompanion());
        LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        long j3 = chunk.WakelockPlusApiCompanioncodec2;
        loadErrorHandlingPolicy.ColorUtils();
        this._CREATION.ColorUtils(loadEventInfo, chunk.ICustomTabsCallbackDefault, this.WakelockPlusApiCompanion, chunk.ICustomTabsCallback, chunk._CREATION, chunk.CoroutineDebuggingKt, chunk.ArtificialStackFrames, chunk.WakelockPlusApiCodec);
        if (z) {
            return;
        }
        if (this.ToggleMessageCompanion != C.TIME_UNSET) {
            IsEnabledMessageCompanion();
        } else if (chunk instanceof BaseMediaChunk) {
            FlutterError(this.ICustomTabsCallback.size() - 1);
            if (this.ICustomTabsCallback.isEmpty()) {
                this.ToggleMessageCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }
        }
        this.ToggleMessage.ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.Callback
    public final /* synthetic */ Loader.LoadErrorAction IsEnabledMessageCompanion(Loader.Loadable loadable, long j, long j2, IOException iOException, int i) {
        Loader.LoadErrorAction loadErrorActionFlutterError;
        boolean z;
        Chunk chunk = (Chunk) loadable;
        long jColorUtilsCompanion = chunk.ColorUtilsCompanion();
        boolean z2 = chunk instanceof BaseMediaChunk;
        int size = this.ICustomTabsCallback.size() - 1;
        boolean z3 = (jColorUtilsCompanion != 0 && z2 && ColorUtilsCompanion(size)) ? false : true;
        LoadEventInfo loadEventInfo = new LoadEventInfo(chunk.WakelockPlusApiCompanioncodec2, chunk.WakelockPlusApiCompanionExternalSyntheticLambda0, chunk.ToggleMessageCompanion(), chunk.IsEnabledMessageCompanion(), j, j2, jColorUtilsCompanion);
        LoadErrorHandlingPolicy.LoadErrorInfo loadErrorInfo = new LoadErrorHandlingPolicy.LoadErrorInfo(loadEventInfo, new MediaLoadData(chunk.ICustomTabsCallbackDefault, this.WakelockPlusApiCompanion, chunk.ICustomTabsCallback, chunk._CREATION, chunk.CoroutineDebuggingKt, Util.ColorUtils(chunk.ArtificialStackFrames), Util.ColorUtils(chunk.WakelockPlusApiCodec)), iOException, i);
        if (!this.ColorUtils.IsEnabledMessage(chunk, z3, loadErrorInfo, this.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
            loadErrorActionFlutterError = null;
        } else if (z3) {
            loadErrorActionFlutterError = Loader.ColorUtilsCompanion;
            if (z2) {
                Assertions.FlutterError(FlutterError(size) == chunk);
                if (this.ICustomTabsCallback.isEmpty()) {
                    this.ToggleMessageCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                }
            }
        } else {
            Log.ColorUtils("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
            loadErrorActionFlutterError = null;
        }
        if (loadErrorActionFlutterError == null) {
            long jFlutterError = this.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(loadErrorInfo);
            if (jFlutterError != C.TIME_UNSET) {
                z = false;
                loadErrorActionFlutterError = Loader.FlutterError(false, jFlutterError);
            } else {
                z = false;
                loadErrorActionFlutterError = Loader.FlutterError;
            }
        } else {
            z = false;
        }
        int i2 = loadErrorActionFlutterError.IsEnabledMessageCompanion;
        boolean z4 = !((i2 == 0 || i2 == 1) ? true : z);
        Loader.LoadErrorAction loadErrorAction = loadErrorActionFlutterError;
        this._CREATION.IsEnabledMessage(loadEventInfo, chunk.ICustomTabsCallbackDefault, this.WakelockPlusApiCompanion, chunk.ICustomTabsCallback, chunk._CREATION, chunk.CoroutineDebuggingKt, chunk.ArtificialStackFrames, chunk.WakelockPlusApiCodec, iOException, z4);
        if (z4) {
            this.WakelockPlusApiCodec = null;
            LoadErrorHandlingPolicy loadErrorHandlingPolicy = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            long j3 = chunk.WakelockPlusApiCompanioncodec2;
            loadErrorHandlingPolicy.ColorUtils();
            this.ToggleMessage.ColorUtilsCompanion(this);
        }
        return loadErrorAction;
    }

    public ChunkSampleStream(int i, int[] iArr, Format[] formatArr, T t, SequenceableLoader.Callback<ChunkSampleStream<T>> callback, Allocator allocator, long j, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher, LoadErrorHandlingPolicy loadErrorHandlingPolicy, MediaSourceEventListener.EventDispatcher eventDispatcher2) {
        this.WakelockPlusApiCompanion = i;
        int i2 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.FlutterError = iArr;
        this.WakelockPlusApiCompanioncodec2 = formatArr == null ? new Format[0] : formatArr;
        this.ColorUtils = t;
        this.ToggleMessage = callback;
        this._CREATION = eventDispatcher2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = loadErrorHandlingPolicy;
        this.ArtificialStackFrames = new Loader("ChunkSampleStream");
        this._BOUNDARY = new ChunkHolder();
        ArrayList<BaseMediaChunk> arrayList = new ArrayList<>();
        this.ICustomTabsCallback = arrayList;
        this.ICustomTabsCallbackStubProxy = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.ColorUtilsCompanion = new SampleQueue[length];
        this.IsEnabledMessageCompanion = new boolean[length];
        int i3 = length + 1;
        int[] iArr2 = new int[i3];
        SampleQueue[] sampleQueueArr = new SampleQueue[i3];
        SampleQueue sampleQueueIsEnabledMessageCompanion = SampleQueue.IsEnabledMessageCompanion(allocator, drmSessionManager, eventDispatcher);
        this.ICustomTabsServiceDefault = sampleQueueIsEnabledMessageCompanion;
        iArr2[0] = i;
        sampleQueueArr[0] = sampleQueueIsEnabledMessageCompanion;
        while (i2 < length) {
            SampleQueue sampleQueueColorUtils = SampleQueue.ColorUtils(allocator);
            this.ColorUtilsCompanion[i2] = sampleQueueColorUtils;
            int i4 = i2 + 1;
            sampleQueueArr[i4] = sampleQueueColorUtils;
            iArr2[i4] = this.FlutterError[i2];
            i2 = i4;
        }
        this.WakelockPlusApi = new BaseMediaChunkOutput(iArr2, sampleQueueArr);
        this.ToggleMessageCompanion = j;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j;
    }

    public final void IsEnabledMessage(ReleaseCallback<T> releaseCallback) {
        this.ICustomTabsCallback_Parcel = releaseCallback;
        this.ICustomTabsServiceDefault.ArtificialStackFrames();
        for (SampleQueue sampleQueue : this.ColorUtilsCompanion) {
            sampleQueue.ArtificialStackFrames();
        }
        this.ArtificialStackFrames.ColorUtils(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.ReleaseCallback
    public final void WakelockPlusApiCompanion() {
        this.ICustomTabsServiceDefault.CoroutineDebuggingKt();
        for (SampleQueue sampleQueue : this.ColorUtilsCompanion) {
            sampleQueue.CoroutineDebuggingKt();
        }
        this.ColorUtils.ColorUtilsCompanion();
        ReleaseCallback<T> releaseCallback = this.ICustomTabsCallback_Parcel;
        if (releaseCallback != null) {
            releaseCallback.IsEnabledMessageCompanion(this);
        }
    }

    private void IsEnabledMessageCompanion() {
        this.ICustomTabsServiceDefault.ICustomTabsCallback();
        for (SampleQueue sampleQueue : this.ColorUtilsCompanion) {
            sampleQueue.ICustomTabsCallback();
        }
    }

    private boolean ColorUtilsCompanion(int i) {
        int iToggleMessage;
        BaseMediaChunk baseMediaChunk = this.ICustomTabsCallback.get(i);
        if (this.ICustomTabsServiceDefault.ToggleMessage() > ((int[]) Assertions.IsEnabledMessageCompanion(baseMediaChunk.FlutterError))[0]) {
            return true;
        }
        int i2 = 0;
        do {
            SampleQueue[] sampleQueueArr = this.ColorUtilsCompanion;
            if (i2 >= sampleQueueArr.length) {
                return false;
            }
            iToggleMessage = sampleQueueArr[i2].ToggleMessage();
            i2++;
        } while (iToggleMessage <= ((int[]) Assertions.IsEnabledMessageCompanion(baseMediaChunk.FlutterError))[i2]);
        return true;
    }

    private void IsEnabledMessage(int i) {
        int iMin = Math.min(ColorUtilsCompanion(i, 0), this.CoroutineDebuggingKt);
        if (iMin > 0) {
            Util.IsEnabledMessageCompanion(this.ICustomTabsCallback, 0, iMin);
            this.CoroutineDebuggingKt -= iMin;
        }
    }

    private void FlutterError() {
        int iColorUtilsCompanion = ColorUtilsCompanion(this.ICustomTabsServiceDefault.ToggleMessage(), this.CoroutineDebuggingKt - 1);
        while (true) {
            int i = this.CoroutineDebuggingKt;
            if (i > iColorUtilsCompanion) {
                return;
            }
            this.CoroutineDebuggingKt = i + 1;
            BaseMediaChunk baseMediaChunk = this.ICustomTabsCallback.get(i);
            Format format = baseMediaChunk.ICustomTabsCallback;
            if (!format.equals(this.ICustomTabsCallbackDefault)) {
                this._CREATION.ColorUtils(new MediaLoadData(1, this.WakelockPlusApiCompanion, format, baseMediaChunk._CREATION, baseMediaChunk.CoroutineDebuggingKt, Util.ColorUtils(baseMediaChunk.ArtificialStackFrames), C.TIME_UNSET));
            }
            this.ICustomTabsCallbackDefault = format;
        }
    }

    private int ColorUtilsCompanion(int i, int i2) {
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= this.ICustomTabsCallback.size()) {
                return this.ICustomTabsCallback.size() - 1;
            }
            if (((int[]) Assertions.IsEnabledMessageCompanion(this.ICustomTabsCallback.get(i3).FlutterError))[0] > i) {
                return i2;
            }
            i2 = i3;
        }
    }

    private BaseMediaChunk FlutterError(int i) {
        BaseMediaChunk baseMediaChunk = this.ICustomTabsCallback.get(i);
        ArrayList<BaseMediaChunk> arrayList = this.ICustomTabsCallback;
        Util.IsEnabledMessageCompanion(arrayList, i, arrayList.size());
        this.CoroutineDebuggingKt = Math.max(this.CoroutineDebuggingKt, this.ICustomTabsCallback.size());
        int i2 = 0;
        this.ICustomTabsServiceDefault.IsEnabledMessageCompanion(((int[]) Assertions.IsEnabledMessageCompanion(baseMediaChunk.FlutterError))[0]);
        while (true) {
            SampleQueue[] sampleQueueArr = this.ColorUtilsCompanion;
            if (i2 >= sampleQueueArr.length) {
                return baseMediaChunk;
            }
            SampleQueue sampleQueue = sampleQueueArr[i2];
            i2++;
            sampleQueue.IsEnabledMessageCompanion(((int[]) Assertions.IsEnabledMessageCompanion(baseMediaChunk.FlutterError))[i2]);
        }
    }

    public final class EmbeddedSampleStream implements SampleStream {
        private final SampleQueue ColorUtils;
        public final ChunkSampleStream<T> ColorUtilsCompanion;
        public final int FlutterError;
        private boolean IsEnabledMessageCompanion;

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final void D_() {
        }

        public EmbeddedSampleStream(ChunkSampleStream<T> chunkSampleStream, SampleQueue sampleQueue, int i) {
            this.ColorUtilsCompanion = chunkSampleStream;
            this.ColorUtils = sampleQueue;
            this.FlutterError = i;
        }

        private void FlutterError() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            ChunkSampleStream.this._CREATION.ColorUtils(new MediaLoadData(1, ChunkSampleStream.this.FlutterError[this.FlutterError], ChunkSampleStream.this.WakelockPlusApiCompanioncodec2[this.FlutterError], 0, null, Util.ColorUtils(ChunkSampleStream.this.WakelockPlusApiCompanionExternalSyntheticLambda1), C.TIME_UNSET));
            this.IsEnabledMessageCompanion = true;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final boolean C_() {
            return ChunkSampleStream.this.ToggleMessageCompanion == C.TIME_UNSET && this.ColorUtils.IsEnabledMessage(ChunkSampleStream.this.IsEnabledMessage);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int ColorUtilsCompanion(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            if (ChunkSampleStream.this.ToggleMessageCompanion != C.TIME_UNSET) {
                return -3;
            }
            if (ChunkSampleStream.this.Messages_gKt != null) {
                BaseMediaChunk baseMediaChunk = ChunkSampleStream.this.Messages_gKt;
                if (((int[]) Assertions.IsEnabledMessageCompanion(baseMediaChunk.FlutterError))[this.FlutterError + 1] <= this.ColorUtils.ToggleMessage()) {
                    return -3;
                }
            }
            FlutterError();
            return this.ColorUtils.FlutterError(formatHolder, decoderInputBuffer, i, ChunkSampleStream.this.IsEnabledMessage);
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int FlutterError(long j) {
            if (ChunkSampleStream.this.ToggleMessageCompanion != C.TIME_UNSET) {
                return 0;
            }
            int iColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(j, ChunkSampleStream.this.IsEnabledMessage);
            if (ChunkSampleStream.this.Messages_gKt != null) {
                BaseMediaChunk baseMediaChunk = ChunkSampleStream.this.Messages_gKt;
                iColorUtilsCompanion = Math.min(iColorUtilsCompanion, ((int[]) Assertions.IsEnabledMessageCompanion(baseMediaChunk.FlutterError))[this.FlutterError + 1] - this.ColorUtils.ToggleMessage());
            }
            this.ColorUtils.ColorUtils(iColorUtilsCompanion);
            if (iColorUtilsCompanion > 0) {
                FlutterError();
            }
            return iColorUtilsCompanion;
        }
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        List<BaseMediaChunk> listEmptyList;
        long j;
        int i = 0;
        if (this.IsEnabledMessage || this.ArtificialStackFrames.IsEnabledMessage != null || this.ArtificialStackFrames.Messages_gKt != null) {
            return false;
        }
        boolean z = this.ToggleMessageCompanion != C.TIME_UNSET;
        if (z) {
            listEmptyList = Collections.emptyList();
            j = this.ToggleMessageCompanion;
        } else {
            listEmptyList = this.ICustomTabsCallbackStubProxy;
            ArrayList<BaseMediaChunk> arrayList = this.ICustomTabsCallback;
            j = arrayList.get(arrayList.size() - 1).WakelockPlusApiCodec;
        }
        this.ColorUtils.IsEnabledMessage(loadingInfo, j, listEmptyList, this._BOUNDARY);
        boolean z2 = this._BOUNDARY.FlutterError;
        Chunk chunk = this._BOUNDARY.ColorUtils;
        ChunkHolder chunkHolder = this._BOUNDARY;
        chunkHolder.ColorUtils = null;
        chunkHolder.FlutterError = false;
        if (z2) {
            this.ToggleMessageCompanion = C.TIME_UNSET;
            this.IsEnabledMessage = true;
            return true;
        }
        if (chunk == null) {
            return false;
        }
        this.WakelockPlusApiCodec = chunk;
        if (chunk instanceof BaseMediaChunk) {
            BaseMediaChunk baseMediaChunk = (BaseMediaChunk) chunk;
            if (z) {
                long j2 = baseMediaChunk.ArtificialStackFrames;
                long j3 = this.ToggleMessageCompanion;
                if (j2 != j3) {
                    this.ICustomTabsServiceDefault.ColorUtils(j3);
                    for (SampleQueue sampleQueue : this.ColorUtilsCompanion) {
                        sampleQueue.ColorUtils(this.ToggleMessageCompanion);
                    }
                }
                this.ToggleMessageCompanion = C.TIME_UNSET;
            }
            BaseMediaChunkOutput baseMediaChunkOutput = this.WakelockPlusApi;
            baseMediaChunk.IsEnabledMessageCompanion = baseMediaChunkOutput;
            int[] iArr = new int[baseMediaChunkOutput.ColorUtils.length];
            while (true) {
                SampleQueue[] sampleQueueArr = baseMediaChunkOutput.ColorUtils;
                if (i >= sampleQueueArr.length) {
                    break;
                }
                iArr[i] = sampleQueueArr[i].WakelockPlusApiCompanion();
                i++;
            }
            baseMediaChunk.FlutterError = iArr;
            this.ICustomTabsCallback.add(baseMediaChunk);
        } else if (chunk instanceof InitializationChunk) {
            ((InitializationChunk) chunk).ColorUtils = this.WakelockPlusApi;
        }
        this._CREATION.IsEnabledMessageCompanion(new LoadEventInfo(chunk.WakelockPlusApiCompanioncodec2, chunk.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ArtificialStackFrames.IsEnabledMessage(chunk, this, this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(chunk.ICustomTabsCallbackDefault))), chunk.ICustomTabsCallbackDefault, this.WakelockPlusApiCompanion, chunk.ICustomTabsCallback, chunk._CREATION, chunk.CoroutineDebuggingKt, chunk.ArtificialStackFrames, chunk.WakelockPlusApiCodec);
        return true;
    }

    public final void IsEnabledMessageCompanion(long j, boolean z) {
        if (this.ToggleMessageCompanion != C.TIME_UNSET) {
            return;
        }
        int iIsEnabledMessageCompanion = this.ICustomTabsServiceDefault.IsEnabledMessageCompanion();
        this.ICustomTabsServiceDefault.ColorUtilsCompanion(j, z, true);
        int iIsEnabledMessageCompanion2 = this.ICustomTabsServiceDefault.IsEnabledMessageCompanion();
        if (iIsEnabledMessageCompanion2 > iIsEnabledMessageCompanion) {
            long jIsEnabledMessage = this.ICustomTabsServiceDefault.IsEnabledMessage();
            int i = 0;
            while (true) {
                SampleQueue[] sampleQueueArr = this.ColorUtilsCompanion;
                if (i >= sampleQueueArr.length) {
                    break;
                }
                sampleQueueArr[i].ColorUtilsCompanion(jIsEnabledMessage, z, this.IsEnabledMessageCompanion[i]);
                i++;
            }
        }
        IsEnabledMessage(iIsEnabledMessageCompanion2);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        if (this.IsEnabledMessage) {
            return Long.MIN_VALUE;
        }
        long j = this.ToggleMessageCompanion;
        if (j != C.TIME_UNSET) {
            return j;
        }
        long jMax = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        ArrayList<BaseMediaChunk> arrayList = this.ICustomTabsCallback;
        BaseMediaChunk baseMediaChunk = arrayList.get(arrayList.size() - 1);
        if (!baseMediaChunk.ColorUtils()) {
            if (this.ICustomTabsCallback.size() > 1) {
                baseMediaChunk = this.ICustomTabsCallback.get(r2.size() - 2);
            } else {
                baseMediaChunk = null;
            }
        }
        if (baseMediaChunk != null) {
            jMax = Math.max(jMax, baseMediaChunk.WakelockPlusApiCodec);
        }
        return Math.max(jMax, this.ICustomTabsServiceDefault.WakelockPlusApi());
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        long j = this.ToggleMessageCompanion;
        if (j != C.TIME_UNSET) {
            return j;
        }
        if (this.IsEnabledMessage) {
            return Long.MIN_VALUE;
        }
        return this.ICustomTabsCallback.get(r0.size() - 1).WakelockPlusApiCodec;
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        return this.ArtificialStackFrames.IsEnabledMessage != null;
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final boolean C_() {
        return this.ToggleMessageCompanion == C.TIME_UNSET && this.ICustomTabsServiceDefault.IsEnabledMessage(this.IsEnabledMessage);
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final void D_() throws IOException {
        this.ArtificialStackFrames.FlutterError(Integer.MIN_VALUE);
        this.ICustomTabsServiceDefault.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (this.ArtificialStackFrames.IsEnabledMessage != null) {
            return;
        }
        this.ColorUtils.FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final int ColorUtilsCompanion(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
        if (this.ToggleMessageCompanion != C.TIME_UNSET) {
            return -3;
        }
        BaseMediaChunk baseMediaChunk = this.Messages_gKt;
        if (baseMediaChunk != null && ((int[]) Assertions.IsEnabledMessageCompanion(baseMediaChunk.FlutterError))[0] <= this.ICustomTabsServiceDefault.ToggleMessage()) {
            return -3;
        }
        FlutterError();
        return this.ICustomTabsServiceDefault.FlutterError(formatHolder, decoderInputBuffer, i, this.IsEnabledMessage);
    }

    @Override // androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
        if (this.ArtificialStackFrames.Messages_gKt == null && this.ToggleMessageCompanion == C.TIME_UNSET) {
            if (this.ArtificialStackFrames.IsEnabledMessage != null) {
                Chunk chunk = (Chunk) Assertions.FlutterError(this.WakelockPlusApiCodec);
                boolean z = chunk instanceof BaseMediaChunk;
                if (!(z && ColorUtilsCompanion(this.ICustomTabsCallback.size() - 1)) && this.ColorUtils.IsEnabledMessageCompanion(j, chunk, this.ICustomTabsCallbackStubProxy)) {
                    ((Loader.LoadTask) Assertions.IsEnabledMessageCompanion(this.ArtificialStackFrames.IsEnabledMessage)).ColorUtils(false);
                    if (z) {
                        this.Messages_gKt = (BaseMediaChunk) chunk;
                        return;
                    }
                    return;
                }
                return;
            }
            int iIsEnabledMessage = this.ColorUtils.IsEnabledMessage(j, this.ICustomTabsCallbackStubProxy);
            if (iIsEnabledMessage < this.ICustomTabsCallback.size()) {
                Assertions.FlutterError(!(this.ArtificialStackFrames.IsEnabledMessage != null));
                int size = this.ICustomTabsCallback.size();
                while (true) {
                    if (iIsEnabledMessage >= size) {
                        iIsEnabledMessage = -1;
                        break;
                    } else if (!ColorUtilsCompanion(iIsEnabledMessage)) {
                        break;
                    } else {
                        iIsEnabledMessage++;
                    }
                }
                if (iIsEnabledMessage != -1) {
                    ArrayList<BaseMediaChunk> arrayList = this.ICustomTabsCallback;
                    long j2 = arrayList.get(arrayList.size() - 1).WakelockPlusApiCodec;
                    BaseMediaChunk baseMediaChunkFlutterError = FlutterError(iIsEnabledMessage);
                    if (this.ICustomTabsCallback.isEmpty()) {
                        this.ToggleMessageCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    }
                    this.IsEnabledMessage = false;
                    this._CREATION.FlutterError(new MediaLoadData(1, this.WakelockPlusApiCompanion, null, 3, null, Util.ColorUtils(baseMediaChunkFlutterError.ArtificialStackFrames), Util.ColorUtils(j2)));
                }
            }
        }
    }

    public final void ColorUtilsCompanion(long j) {
        BaseMediaChunk baseMediaChunk;
        boolean zIsEnabledMessage;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j;
        if (this.ToggleMessageCompanion != C.TIME_UNSET) {
            this.ToggleMessageCompanion = j;
            return;
        }
        for (int i = 0; i < this.ICustomTabsCallback.size(); i++) {
            baseMediaChunk = this.ICustomTabsCallback.get(i);
            long j2 = baseMediaChunk.ArtificialStackFrames;
            if (j2 == j && baseMediaChunk.ColorUtilsCompanion == C.TIME_UNSET) {
                break;
            } else {
                if (j2 > j) {
                    break;
                }
            }
        }
        baseMediaChunk = null;
        if (baseMediaChunk != null) {
            zIsEnabledMessage = this.ICustomTabsServiceDefault.ColorUtilsCompanion(((int[]) Assertions.IsEnabledMessageCompanion(baseMediaChunk.FlutterError))[0]);
        } else {
            zIsEnabledMessage = this.ICustomTabsServiceDefault.IsEnabledMessage(j, j < IsEnabledMessage());
        }
        if (zIsEnabledMessage) {
            this.CoroutineDebuggingKt = ColorUtilsCompanion(this.ICustomTabsServiceDefault.ToggleMessage(), 0);
            for (SampleQueue sampleQueue : this.ColorUtilsCompanion) {
                sampleQueue.IsEnabledMessage(j, true);
            }
            return;
        }
        this.ToggleMessageCompanion = j;
        this.IsEnabledMessage = false;
        this.ICustomTabsCallback.clear();
        this.CoroutineDebuggingKt = 0;
        if (this.ArtificialStackFrames.IsEnabledMessage != null) {
            this.ICustomTabsServiceDefault.ColorUtils();
            for (SampleQueue sampleQueue2 : this.ColorUtilsCompanion) {
                sampleQueue2.ColorUtils();
            }
            ((Loader.LoadTask) Assertions.IsEnabledMessageCompanion(this.ArtificialStackFrames.IsEnabledMessage)).ColorUtils(false);
            return;
        }
        this.ArtificialStackFrames.Messages_gKt = null;
        IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.SampleStream
    public final int FlutterError(long j) {
        if (this.ToggleMessageCompanion != C.TIME_UNSET) {
            return 0;
        }
        int iColorUtilsCompanion = this.ICustomTabsServiceDefault.ColorUtilsCompanion(j, this.IsEnabledMessage);
        BaseMediaChunk baseMediaChunk = this.Messages_gKt;
        if (baseMediaChunk != null) {
            iColorUtilsCompanion = Math.min(iColorUtilsCompanion, ((int[]) Assertions.IsEnabledMessageCompanion(baseMediaChunk.FlutterError))[0] - this.ICustomTabsServiceDefault.ToggleMessage());
        }
        this.ICustomTabsServiceDefault.ColorUtils(iColorUtilsCompanion);
        FlutterError();
        return iColorUtilsCompanion;
    }
}
