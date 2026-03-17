package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaPeriod;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.SequenceableLoader;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.upstream.Allocator;
import com.google.common.util.concurrent.SettableFuture;

/* JADX INFO: loaded from: classes6.dex */
public final class MetadataRetriever {
    private MetadataRetriever() {
    }

    static final class MetadataRetrieverInternal {
        private final SettableFuture<TrackGroupArray> ColorUtilsCompanion;
        private final HandlerWrapper FlutterError;
        private final HandlerThread IsEnabledMessage;
        private final MediaSource.Factory IsEnabledMessageCompanion;

        final class MediaSourceHandlerCallback implements Handler.Callback {
            private final MediaSourceCaller ColorUtils;
            private MediaSource ColorUtilsCompanion;
            private MediaPeriod FlutterError;
            final /* synthetic */ MetadataRetrieverInternal IsEnabledMessageCompanion;

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    MediaSource mediaSourceIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.IsEnabledMessageCompanion((MediaItem) message.obj);
                    this.ColorUtilsCompanion = mediaSourceIsEnabledMessageCompanion;
                    mediaSourceIsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtils, null, PlayerId.IsEnabledMessage);
                    this.IsEnabledMessageCompanion.FlutterError.IsEnabledMessageCompanion(2);
                    return true;
                }
                if (i == 2) {
                    try {
                        MediaPeriod mediaPeriod = this.FlutterError;
                        if (mediaPeriod == null) {
                            ((MediaSource) Assertions.FlutterError(this.ColorUtilsCompanion)).FlutterError();
                        } else {
                            mediaPeriod.IsEnabledMessageCompanion();
                        }
                        this.IsEnabledMessageCompanion.FlutterError.ColorUtilsCompanion();
                    } catch (Exception e) {
                        this.IsEnabledMessageCompanion.ColorUtilsCompanion.setException(e);
                        this.IsEnabledMessageCompanion.FlutterError.ColorUtilsCompanion(4).ColorUtils();
                    }
                    return true;
                }
                if (i == 3) {
                    MediaPeriod mediaPeriod2 = (MediaPeriod) Assertions.FlutterError(this.FlutterError);
                    LoadingInfo.Builder builder = new LoadingInfo.Builder();
                    builder.ColorUtils = 0L;
                    mediaPeriod2.FlutterError(new LoadingInfo(builder, (byte) 0));
                    return true;
                }
                if (i != 4) {
                    return false;
                }
                if (this.FlutterError != null) {
                    ((MediaSource) Assertions.FlutterError(this.ColorUtilsCompanion)).IsEnabledMessageCompanion(this.FlutterError);
                }
                ((MediaSource) Assertions.FlutterError(this.ColorUtilsCompanion)).ColorUtils(this.ColorUtils);
                this.IsEnabledMessageCompanion.FlutterError.IsEnabledMessage();
                this.IsEnabledMessageCompanion.IsEnabledMessage.quit();
                return true;
            }

            final class MediaSourceCaller implements MediaSource.MediaSourceCaller {
                private final Allocator ColorUtils;
                private boolean ColorUtilsCompanion;
                private final MediaPeriodCallback FlutterError;
                final /* synthetic */ MediaSourceHandlerCallback IsEnabledMessage;

                @Override // androidx.media3.exoplayer.source.MediaSource.MediaSourceCaller
                public final void ColorUtils(MediaSource mediaSource, Timeline timeline) {
                    if (this.ColorUtilsCompanion) {
                        return;
                    }
                    this.ColorUtilsCompanion = true;
                    this.IsEnabledMessage.FlutterError = mediaSource.ColorUtilsCompanion(new MediaSource.MediaPeriodId(timeline.ColorUtils(0)), this.ColorUtils, 0L);
                    this.IsEnabledMessage.FlutterError.IsEnabledMessage(this.FlutterError, 0L);
                }

                final class MediaPeriodCallback implements MediaPeriod.Callback {
                    final /* synthetic */ MediaSourceCaller ColorUtils;

                    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
                    public final /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
                        this.ColorUtils.IsEnabledMessage.IsEnabledMessageCompanion.FlutterError.ColorUtilsCompanion(3).ColorUtils();
                    }

                    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
                    public final void ColorUtilsCompanion(MediaPeriod mediaPeriod) {
                        this.ColorUtils.IsEnabledMessage.IsEnabledMessageCompanion.ColorUtilsCompanion.set(mediaPeriod.FlutterError());
                        this.ColorUtils.IsEnabledMessage.IsEnabledMessageCompanion.FlutterError.ColorUtilsCompanion(4).ColorUtils();
                    }
                }
            }
        }
    }
}
