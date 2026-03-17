package androidx.media3.exoplayer.source.preload;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.preload.TargetPreloadStatusControl;
import java.util.Comparator;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BasePreloadManager<T> {
    final Handler ColorUtils;
    protected final Comparator<T> ColorUtilsCompanion;
    private final TargetPreloadStatusControl<T> FlutterError;
    private final Object IsEnabledMessage;
    private final PriorityQueue<BasePreloadManager<T>.MediaSourceHolder> IsEnabledMessageCompanion;
    private TargetPreloadStatusControl.PreloadStatus ToggleMessageCompanion;

    protected static abstract class BuilderBase<T> {
    }

    protected abstract void ColorUtilsCompanion(MediaSource mediaSource);

    protected abstract void FlutterError(MediaSource mediaSource, long j);

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        FlutterError(r5.IsEnabledMessageCompanion, r5.ColorUtilsCompanion);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ void IsEnabledMessage(androidx.media3.exoplayer.source.MediaSource r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.IsEnabledMessage
            monitor-enter(r0)
            java.util.PriorityQueue<androidx.media3.exoplayer.source.preload.BasePreloadManager<T>$MediaSourceHolder> r1 = r4.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L57
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L57
            if (r1 != 0) goto L55
            java.util.PriorityQueue<androidx.media3.exoplayer.source.preload.BasePreloadManager<T>$MediaSourceHolder> r1 = r4.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L57
            java.lang.Object r1 = r1.peek()     // Catch: java.lang.Throwable -> L57
            androidx.media3.exoplayer.source.preload.BasePreloadManager$MediaSourceHolder r1 = (androidx.media3.exoplayer.source.preload.BasePreloadManager.MediaSourceHolder) r1     // Catch: java.lang.Throwable -> L57
            java.lang.Object r1 = androidx.media3.common.util.Assertions.FlutterError(r1)     // Catch: java.lang.Throwable -> L57
            androidx.media3.exoplayer.source.preload.BasePreloadManager$MediaSourceHolder r1 = (androidx.media3.exoplayer.source.preload.BasePreloadManager.MediaSourceHolder) r1     // Catch: java.lang.Throwable -> L57
            androidx.media3.exoplayer.source.MediaSource r1 = r1.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L57
            if (r1 == r5) goto L1e
            goto L55
        L1e:
            java.util.PriorityQueue<androidx.media3.exoplayer.source.preload.BasePreloadManager<T>$MediaSourceHolder> r5 = r4.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L57
            r5.poll()     // Catch: java.lang.Throwable -> L57
            java.util.PriorityQueue<androidx.media3.exoplayer.source.preload.BasePreloadManager<T>$MediaSourceHolder> r5 = r4.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L57
            boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L57
            if (r5 != 0) goto L53
            java.util.PriorityQueue<androidx.media3.exoplayer.source.preload.BasePreloadManager<T>$MediaSourceHolder> r5 = r4.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L57
            java.lang.Object r5 = r5.peek()     // Catch: java.lang.Throwable -> L57
            androidx.media3.exoplayer.source.preload.BasePreloadManager$MediaSourceHolder r5 = (androidx.media3.exoplayer.source.preload.BasePreloadManager.MediaSourceHolder) r5     // Catch: java.lang.Throwable -> L57
            java.lang.Object r5 = androidx.media3.common.util.Assertions.FlutterError(r5)     // Catch: java.lang.Throwable -> L57
            androidx.media3.exoplayer.source.preload.BasePreloadManager$MediaSourceHolder r5 = (androidx.media3.exoplayer.source.preload.BasePreloadManager.MediaSourceHolder) r5     // Catch: java.lang.Throwable -> L57
            androidx.media3.exoplayer.source.preload.TargetPreloadStatusControl<T> r1 = r4.FlutterError     // Catch: java.lang.Throwable -> L57
            T r2 = r5.IsEnabledMessage     // Catch: java.lang.Throwable -> L57
            androidx.media3.exoplayer.source.preload.TargetPreloadStatusControl$PreloadStatus r1 = r1.ColorUtils()     // Catch: java.lang.Throwable -> L57
            r4.ToggleMessageCompanion = r1     // Catch: java.lang.Throwable -> L57
            if (r1 == 0) goto L4d
            androidx.media3.exoplayer.source.MediaSource r1 = r5.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L57
            long r2 = r5.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L57
            r4.FlutterError(r1, r2)     // Catch: java.lang.Throwable -> L57
            goto L53
        L4d:
            androidx.media3.exoplayer.source.MediaSource r5 = r5.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L57
            r4.ColorUtilsCompanion(r5)     // Catch: java.lang.Throwable -> L57
            goto L1e
        L53:
            monitor-exit(r0)
            return
        L55:
            monitor-exit(r0)
            return
        L57:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.preload.BasePreloadManager.IsEnabledMessage(androidx.media3.exoplayer.source.MediaSource):void");
    }

    protected final TargetPreloadStatusControl.PreloadStatus IsEnabledMessageCompanion(MediaSource mediaSource) {
        synchronized (this.IsEnabledMessage) {
            if (!this.IsEnabledMessageCompanion.isEmpty() && ((MediaSourceHolder) Assertions.FlutterError(this.IsEnabledMessageCompanion.peek())).IsEnabledMessageCompanion == mediaSource) {
                return this.ToggleMessageCompanion;
            }
            return null;
        }
    }

    final class MediaSourceHolder implements Comparable<BasePreloadManager<T>.MediaSourceHolder> {
        final /* synthetic */ BasePreloadManager ColorUtils;
        public final long ColorUtilsCompanion;
        public final T IsEnabledMessage;
        public final MediaSource IsEnabledMessageCompanion;

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            return this.ColorUtils.ColorUtilsCompanion.compare(this.IsEnabledMessage, ((MediaSourceHolder) obj).IsEnabledMessage);
        }
    }
}
