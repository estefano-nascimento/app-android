package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DataSpec;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public final class SingleSampleMediaSource extends BaseMediaSource {
    private final LoadErrorHandlingPolicy ColorUtils;
    private final DataSpec ColorUtilsCompanion;
    private final long FlutterError;
    private final Format IsEnabledMessage;
    private final DataSource.Factory IsEnabledMessageCompanion;
    private TransferListener ToggleMessage;
    private final Timeline ToggleMessageCompanion;
    private final boolean WakelockPlusApiCodec;
    private final MediaItem WakelockPlusApiCompanion;

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    protected final void ColorUtils() {
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void FlutterError() {
    }

    /* synthetic */ SingleSampleMediaSource(String str, MediaItem.SubtitleConfiguration subtitleConfiguration, DataSource.Factory factory, long j, LoadErrorHandlingPolicy loadErrorHandlingPolicy, boolean z, Object obj, byte b) {
        this(str, subtitleConfiguration, factory, C.TIME_UNSET, loadErrorHandlingPolicy, z, obj);
    }

    public static final class Factory {
        Object ColorUtilsCompanion;
        String FlutterError;
        final DataSource.Factory IsEnabledMessage;
        LoadErrorHandlingPolicy ColorUtils = new DefaultLoadErrorHandlingPolicy();
        boolean IsEnabledMessageCompanion = true;

        public Factory(DataSource.Factory factory) {
            this.IsEnabledMessage = (DataSource.Factory) Assertions.FlutterError(factory);
        }
    }

    private SingleSampleMediaSource(String str, MediaItem.SubtitleConfiguration subtitleConfiguration, DataSource.Factory factory, long j, LoadErrorHandlingPolicy loadErrorHandlingPolicy, boolean z, Object obj) {
        this.IsEnabledMessageCompanion = factory;
        this.FlutterError = j;
        this.ColorUtils = loadErrorHandlingPolicy;
        this.WakelockPlusApiCodec = z;
        MediaItem.Builder builder = new MediaItem.Builder();
        builder.ToggleMessageCompanion = Uri.EMPTY;
        builder.IsEnabledMessage = (String) Assertions.FlutterError(subtitleConfiguration.ArtificialStackFrames.toString());
        builder.ToggleMessage = ImmutableList.copyOf((Collection) ImmutableList.of(subtitleConfiguration));
        builder.WakelockPlusApi = obj;
        MediaItem mediaItemColorUtils = builder.ColorUtils();
        this.WakelockPlusApiCompanion = mediaItemColorUtils;
        Format.Builder builder2 = new Format.Builder();
        builder2.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames((String) MoreObjects.firstNonNull(subtitleConfiguration.WakelockPlusApiCompanionExternalSyntheticLambda1, com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.TEXT_UNKNOWN));
        builder2._BOUNDARY = subtitleConfiguration.WakelockPlusApiCompanion;
        builder2.IEngagementSignalsCallbackStub = subtitleConfiguration.WakelockPlusApiCodec;
        builder2.ICustomTabsService_Parcel = subtitleConfiguration.WakelockPlusApiCompanionExternalSyntheticLambda0;
        builder2.CoroutineDebuggingKt = subtitleConfiguration.ToggleMessage;
        builder2.WakelockPlusApiCompanioncodec2 = subtitleConfiguration.ToggleMessageCompanion != null ? subtitleConfiguration.ToggleMessageCompanion : str;
        this.IsEnabledMessage = new Format(builder2, (byte) 0);
        DataSpec.Builder builder3 = new DataSpec.Builder();
        builder3.ToggleMessage = subtitleConfiguration.ArtificialStackFrames;
        builder3.FlutterError = 1;
        this.ColorUtilsCompanion = builder3.ColorUtils();
        this.ToggleMessageCompanion = new SinglePeriodTimeline(j, true, false, mediaItemColorUtils);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource
    protected final void ColorUtilsCompanion(TransferListener transferListener) {
        this.ToggleMessage = transferListener;
        ColorUtilsCompanion(this.ToggleMessageCompanion);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        return new SingleSampleMediaPeriod(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ToggleMessage, this.IsEnabledMessage, this.FlutterError, this.ColorUtils, new MediaSourceEventListener.EventDispatcher(this.WakelockPlusApi.ColorUtils, 0, mediaPeriodId), this.WakelockPlusApiCodec);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        ((SingleSampleMediaPeriod) mediaPeriod).IsEnabledMessage.ColorUtils(null);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaItem IsEnabledMessageCompanion() {
        return this.WakelockPlusApiCompanion;
    }
}
