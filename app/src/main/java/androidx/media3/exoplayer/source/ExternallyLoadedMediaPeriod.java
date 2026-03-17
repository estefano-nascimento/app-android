package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.TrackGroup;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.ExternalLoader;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Charsets;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
final class ExternallyLoadedMediaPeriod implements MediaPeriod {
    private final AtomicReference<Throwable> ColorUtils;
    private final ExternalLoader ColorUtilsCompanion;
    private final AtomicBoolean FlutterError;
    private final byte[] IsEnabledMessage;
    ListenableFuture<?> IsEnabledMessageCompanion;
    private final TrackGroupArray Messages_gKt;
    private final Uri ToggleMessage;

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void ColorUtilsCompanion(long j, boolean z) {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long FlutterError(long j, SeekParameters seekParameters) {
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessage(long j) {
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessageCompanion() {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long ToggleMessageCompanion() {
        return C.TIME_UNSET;
    }

    public ExternallyLoadedMediaPeriod(Uri uri, String str, ExternalLoader externalLoader) {
        this.ToggleMessage = uri;
        Format.Builder builder = new Format.Builder();
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(str);
        Format format = new Format(builder, (byte) 0);
        this.ColorUtilsCompanion = externalLoader;
        this.Messages_gKt = new TrackGroupArray(new TrackGroup(format));
        this.IsEnabledMessage = uri.toString().getBytes(Charsets.UTF_8);
        this.FlutterError = new AtomicBoolean();
        this.ColorUtils = new AtomicReference<>();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
        callback.ColorUtilsCompanion((MediaPeriod) this);
        ExternalLoader externalLoader = this.ColorUtilsCompanion;
        new ExternalLoader.LoadRequest(this.ToggleMessage);
        ListenableFuture<?> listenableFutureColorUtils = externalLoader.ColorUtils();
        this.IsEnabledMessageCompanion = listenableFutureColorUtils;
        Futures.addCallback(listenableFutureColorUtils, new FutureCallback<Object>() { // from class: androidx.media3.exoplayer.source.ExternallyLoadedMediaPeriod.1
            @Override // com.google.common.util.concurrent.FutureCallback
            public void onSuccess(Object obj) {
                ExternallyLoadedMediaPeriod.this.FlutterError.set(true);
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public void onFailure(Throwable th) {
                ExternallyLoadedMediaPeriod.this.ColorUtils.set(th);
            }
        }, MoreExecutors.directExecutor());
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long IsEnabledMessageCompanion(ExoTrackSelection[] exoTrackSelectionArr, boolean[] zArr, SampleStream[] sampleStreamArr, boolean[] zArr2, long j) {
        for (int i = 0; i < exoTrackSelectionArr.length; i++) {
            if (sampleStreamArr[i] != null && (exoTrackSelectionArr[i] == null || !zArr[i])) {
                sampleStreamArr[i] = null;
            }
            if (sampleStreamArr[i] == null && exoTrackSelectionArr[i] != null) {
                sampleStreamArr[i] = new SampleStreamImpl();
                zArr2[i] = true;
            }
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        return this.FlutterError.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        return this.FlutterError.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        return !this.FlutterError.get();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        return !this.FlutterError.get();
    }

    final class SampleStreamImpl implements SampleStream {
        private int IsEnabledMessage = 0;

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int FlutterError(long j) {
            return 0;
        }

        public SampleStreamImpl() {
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final boolean C_() {
            return ExternallyLoadedMediaPeriod.this.FlutterError.get();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final void D_() throws IOException {
            Throwable th = (Throwable) ExternallyLoadedMediaPeriod.this.ColorUtils.get();
            if (th != null) {
                throw new IOException(th);
            }
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int ColorUtilsCompanion(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            int i2 = this.IsEnabledMessage;
            if (i2 == 2) {
                decoderInputBuffer.IsEnabledMessage |= 4;
                return -4;
            }
            if ((i & 2) == 0 && i2 != 0) {
                if (!ExternallyLoadedMediaPeriod.this.FlutterError.get()) {
                    return -3;
                }
                int length = ExternallyLoadedMediaPeriod.this.IsEnabledMessage.length;
                decoderInputBuffer.IsEnabledMessage |= 1;
                decoderInputBuffer.ToggleMessage = 0L;
                if ((i & 4) == 0) {
                    decoderInputBuffer.ColorUtilsCompanion(length);
                    decoderInputBuffer.IsEnabledMessageCompanion.put(ExternallyLoadedMediaPeriod.this.IsEnabledMessage, 0, length);
                }
                if ((i & 1) == 0) {
                    this.IsEnabledMessage = 2;
                }
                return -4;
            }
            formatHolder.IsEnabledMessageCompanion = ExternallyLoadedMediaPeriod.this.Messages_gKt.ColorUtils.get(0).IsEnabledMessageCompanion[0];
            this.IsEnabledMessage = 1;
            return -5;
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray FlutterError() {
        return this.Messages_gKt;
    }
}
