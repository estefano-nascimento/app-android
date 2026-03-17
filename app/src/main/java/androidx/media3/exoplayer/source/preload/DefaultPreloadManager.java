package androidx.media3.exoplayer.source.preload;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.preload.DefaultPreloadManager;
import androidx.media3.exoplayer.source.preload.PreloadMediaSource;
import androidx.media3.exoplayer.source.preload.TargetPreloadStatusControl;
import com.google.common.base.Predicate;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public final class DefaultPreloadManager extends BasePreloadManager<Integer> {

    public static class Status implements TargetPreloadStatusControl.PreloadStatus {
        final long ColorUtils;
        final int IsEnabledMessageCompanion;

        /* JADX INFO: loaded from: classes2.dex */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Stage {
        }
    }

    @Override // androidx.media3.exoplayer.source.preload.BasePreloadManager
    protected final void FlutterError(MediaSource mediaSource, final long j) {
        Assertions.ColorUtilsCompanion(mediaSource instanceof PreloadMediaSource);
        final PreloadMediaSource preloadMediaSource = (PreloadMediaSource) mediaSource;
        preloadMediaSource.ColorUtilsCompanion.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.PreloadMediaSource$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                preloadMediaSource.IsEnabledMessage(j);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.preload.BasePreloadManager
    protected final void ColorUtilsCompanion(MediaSource mediaSource) {
        Assertions.ColorUtilsCompanion(mediaSource instanceof PreloadMediaSource);
        PreloadMediaSource preloadMediaSource = (PreloadMediaSource) mediaSource;
        preloadMediaSource.ColorUtilsCompanion.post(new PreloadMediaSource$$ExternalSyntheticLambda0(preloadMediaSource));
    }

    static final class RankingDataComparator implements Comparator<Integer> {
        public int ColorUtilsCompanion = -1;

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Integer num, Integer num2) {
            return Integer.compare(Math.abs(num.intValue() - this.ColorUtilsCompanion), Math.abs(num2.intValue() - this.ColorUtilsCompanion));
        }
    }

    final class SourcePreloadControl implements PreloadMediaSource.PreloadControl {
        final /* synthetic */ DefaultPreloadManager IsEnabledMessage;

        @Override // androidx.media3.exoplayer.source.preload.PreloadMediaSource.PreloadControl
        public final boolean ColorUtils(PreloadMediaSource preloadMediaSource) {
            return ColorUtils(preloadMediaSource, new Predicate() { // from class: androidx.media3.exoplayer.source.preload.DefaultPreloadManager$SourcePreloadControl$$ExternalSyntheticLambda0
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return DefaultPreloadManager.SourcePreloadControl.IsEnabledMessage((DefaultPreloadManager.Status) obj);
                }
            }, true);
        }

        @Override // androidx.media3.exoplayer.source.preload.PreloadMediaSource.PreloadControl
        public final boolean FlutterError(PreloadMediaSource preloadMediaSource) {
            return ColorUtils(preloadMediaSource, new Predicate() { // from class: androidx.media3.exoplayer.source.preload.DefaultPreloadManager$SourcePreloadControl$$ExternalSyntheticLambda2
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return DefaultPreloadManager.SourcePreloadControl.IsEnabledMessageCompanion((DefaultPreloadManager.Status) obj);
                }
            }, false);
        }

        @Override // androidx.media3.exoplayer.source.preload.PreloadMediaSource.PreloadControl
        public final boolean ColorUtils(PreloadMediaSource preloadMediaSource, final long j) {
            return ColorUtils(preloadMediaSource, new Predicate() { // from class: androidx.media3.exoplayer.source.preload.DefaultPreloadManager$SourcePreloadControl$$ExternalSyntheticLambda1
                @Override // com.google.common.base.Predicate
                public final boolean apply(Object obj) {
                    return DefaultPreloadManager.SourcePreloadControl.IsEnabledMessageCompanion(j, (DefaultPreloadManager.Status) obj);
                }
            }, false);
        }

        @Override // androidx.media3.exoplayer.source.preload.PreloadMediaSource.PreloadControl
        public final void IsEnabledMessage(PreloadMediaSource preloadMediaSource) {
            DefaultPreloadManager defaultPreloadManager = this.IsEnabledMessage;
            defaultPreloadManager.ColorUtils.post(new BasePreloadManager$$ExternalSyntheticLambda0(defaultPreloadManager, preloadMediaSource));
        }

        @Override // androidx.media3.exoplayer.source.preload.PreloadMediaSource.PreloadControl
        public final void ColorUtilsCompanion(PreloadMediaSource preloadMediaSource) {
            DefaultPreloadManager defaultPreloadManager = this.IsEnabledMessage;
            defaultPreloadManager.ColorUtils.post(new BasePreloadManager$$ExternalSyntheticLambda0(defaultPreloadManager, preloadMediaSource));
        }

        private boolean ColorUtils(PreloadMediaSource preloadMediaSource, Predicate<Status> predicate, boolean z) {
            TargetPreloadStatusControl.PreloadStatus preloadStatusIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(preloadMediaSource);
            if (preloadStatusIsEnabledMessageCompanion != null) {
                if (predicate.apply((Status) Assertions.FlutterError((Status) preloadStatusIsEnabledMessageCompanion))) {
                    return true;
                }
                if (z) {
                    Assertions.ColorUtilsCompanion(preloadMediaSource instanceof PreloadMediaSource);
                    preloadMediaSource.ColorUtilsCompanion.post(new PreloadMediaSource$$ExternalSyntheticLambda0(preloadMediaSource));
                }
            }
            DefaultPreloadManager defaultPreloadManager = this.IsEnabledMessage;
            defaultPreloadManager.ColorUtils.post(new BasePreloadManager$$ExternalSyntheticLambda0(defaultPreloadManager, preloadMediaSource));
            return false;
        }

        static /* synthetic */ boolean IsEnabledMessageCompanion(long j, Status status) {
            return status.IsEnabledMessageCompanion == 2 && status.ColorUtils > Util.ColorUtils(j);
        }

        static /* synthetic */ boolean IsEnabledMessage(Status status) {
            return status.IsEnabledMessageCompanion > 0;
        }

        static /* synthetic */ boolean IsEnabledMessageCompanion(Status status) {
            return status.IsEnabledMessageCompanion > 1;
        }
    }
}
