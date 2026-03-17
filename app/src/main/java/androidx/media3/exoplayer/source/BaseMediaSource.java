package androidx.media3.exoplayer.source;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.MediaSourceEventListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseMediaSource implements MediaSource {
    private PlayerId ColorUtilsCompanion;
    private Timeline FlutterError;
    private Looper IsEnabledMessageCompanion;
    private final ArrayList<MediaSource.MediaSourceCaller> ColorUtils = new ArrayList<>(1);
    private final HashSet<MediaSource.MediaSourceCaller> IsEnabledMessage = new HashSet<>(1);
    public final MediaSourceEventListener.EventDispatcher WakelockPlusApi = new MediaSourceEventListener.EventDispatcher();
    public final DrmSessionEventListener.EventDispatcher Messages_gKt = new DrmSessionEventListener.EventDispatcher();

    protected abstract void ColorUtils();

    protected abstract void ColorUtilsCompanion(TransferListener transferListener);

    protected void ToggleMessageCompanion() {
    }

    protected void WakelockPlusApi() {
    }

    protected final void ColorUtilsCompanion(Timeline timeline) {
        this.FlutterError = timeline;
        Iterator<MediaSource.MediaSourceCaller> it = this.ColorUtils.iterator();
        while (it.hasNext()) {
            it.next().ColorUtils(this, timeline);
        }
    }

    protected final boolean ToggleMessage() {
        return !this.IsEnabledMessage.isEmpty();
    }

    protected final PlayerId Messages_gKt() {
        return (PlayerId) Assertions.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
    }

    public final boolean ArtificialStackFrames() {
        return !this.ColorUtils.isEmpty();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessage(Handler handler, MediaSourceEventListener mediaSourceEventListener) {
        Assertions.FlutterError(handler);
        Assertions.FlutterError(mediaSourceEventListener);
        MediaSourceEventListener.EventDispatcher eventDispatcher = this.WakelockPlusApi;
        Assertions.FlutterError(handler);
        Assertions.FlutterError(mediaSourceEventListener);
        eventDispatcher.ColorUtils.add(new MediaSourceEventListener.EventDispatcher.ListenerAndHandler(handler, mediaSourceEventListener));
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaSourceEventListener mediaSourceEventListener) {
        MediaSourceEventListener.EventDispatcher eventDispatcher = this.WakelockPlusApi;
        for (MediaSourceEventListener.EventDispatcher.ListenerAndHandler listenerAndHandler : eventDispatcher.ColorUtils) {
            if (listenerAndHandler.ColorUtils == mediaSourceEventListener) {
                eventDispatcher.ColorUtils.remove(listenerAndHandler);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessage(Handler handler, DrmSessionEventListener drmSessionEventListener) {
        Assertions.FlutterError(handler);
        Assertions.FlutterError(drmSessionEventListener);
        DrmSessionEventListener.EventDispatcher eventDispatcher = this.Messages_gKt;
        Assertions.FlutterError(handler);
        Assertions.FlutterError(drmSessionEventListener);
        eventDispatcher.ColorUtilsCompanion.add(new DrmSessionEventListener.EventDispatcher.ListenerAndHandler(handler, drmSessionEventListener));
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void ColorUtilsCompanion(DrmSessionEventListener drmSessionEventListener) {
        DrmSessionEventListener.EventDispatcher eventDispatcher = this.Messages_gKt;
        for (DrmSessionEventListener.EventDispatcher.ListenerAndHandler listenerAndHandler : eventDispatcher.ColorUtilsCompanion) {
            if (listenerAndHandler.ColorUtils == drmSessionEventListener) {
                eventDispatcher.ColorUtilsCompanion.remove(listenerAndHandler);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessage(MediaSource.MediaSourceCaller mediaSourceCaller, TransferListener transferListener, PlayerId playerId) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.IsEnabledMessageCompanion;
        Assertions.ColorUtilsCompanion(looper == null || looper == looperMyLooper);
        this.ColorUtilsCompanion = playerId;
        Timeline timeline = this.FlutterError;
        this.ColorUtils.add(mediaSourceCaller);
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = looperMyLooper;
            this.IsEnabledMessage.add(mediaSourceCaller);
            ColorUtilsCompanion(transferListener);
        } else if (timeline != null) {
            IsEnabledMessageCompanion(mediaSourceCaller);
            mediaSourceCaller.ColorUtils(this, timeline);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaSource.MediaSourceCaller mediaSourceCaller) {
        Assertions.FlutterError(this.IsEnabledMessageCompanion);
        boolean zIsEmpty = this.IsEnabledMessage.isEmpty();
        this.IsEnabledMessage.add(mediaSourceCaller);
        if (zIsEmpty) {
            ToggleMessageCompanion();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessage(MediaSource.MediaSourceCaller mediaSourceCaller) {
        boolean zIsEmpty = this.IsEnabledMessage.isEmpty();
        this.IsEnabledMessage.remove(mediaSourceCaller);
        if ((!zIsEmpty) && this.IsEnabledMessage.isEmpty()) {
            WakelockPlusApi();
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final void ColorUtils(MediaSource.MediaSourceCaller mediaSourceCaller) {
        this.ColorUtils.remove(mediaSourceCaller);
        if (this.ColorUtils.isEmpty()) {
            this.IsEnabledMessageCompanion = null;
            this.FlutterError = null;
            this.ColorUtilsCompanion = null;
            this.IsEnabledMessage.clear();
            ColorUtils();
            return;
        }
        IsEnabledMessage(mediaSourceCaller);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public /* synthetic */ void ColorUtils(MediaItem mediaItem) {
        MediaSource.CC.IsEnabledMessageCompanion();
    }

    protected final void FlutterError(PlayerId playerId) {
        this.ColorUtilsCompanion = playerId;
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public /* synthetic */ boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return MediaSource.CC.ColorUtils();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public /* synthetic */ Timeline WakelockPlusApiCompanion() {
        return MediaSource.CC.ColorUtilsCompanion();
    }
}
