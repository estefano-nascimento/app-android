package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.drm.DrmSessionManagerProvider;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy;
import androidx.media3.extractor.text.SubtitleParser;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface MediaSourceFactory extends MediaSource.Factory {
    public static final MediaSourceFactory IsEnabledMessageCompanion = new MediaSourceFactory() { // from class: androidx.media3.exoplayer.source.MediaSourceFactory.1
        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* bridge */ /* synthetic */ MediaSource.Factory ColorUtils(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* bridge */ /* synthetic */ MediaSource.Factory ColorUtilsCompanion(DrmSessionManagerProvider drmSessionManagerProvider) {
            return this;
        }

        AnonymousClass1() {
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final int[] IsEnabledMessageCompanion() {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final MediaSource IsEnabledMessageCompanion(MediaItem mediaItem) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory ColorUtilsCompanion(SubtitleParser.Factory factory) {
            return MediaSource.Factory.CC.FlutterError(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(CmcdConfiguration.Factory factory) {
            return MediaSource.Factory.CC.IsEnabledMessageCompanion(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(boolean z) {
            return MediaSource.Factory.CC.IsEnabledMessage(this);
        }
    };

    /* JADX INFO: renamed from: androidx.media3.exoplayer.source.MediaSourceFactory$1 */
    class AnonymousClass1 implements MediaSourceFactory {
        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* bridge */ /* synthetic */ MediaSource.Factory ColorUtils(LoadErrorHandlingPolicy loadErrorHandlingPolicy) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* bridge */ /* synthetic */ MediaSource.Factory ColorUtilsCompanion(DrmSessionManagerProvider drmSessionManagerProvider) {
            return this;
        }

        AnonymousClass1() {
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final int[] IsEnabledMessageCompanion() {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final MediaSource IsEnabledMessageCompanion(MediaItem mediaItem) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory ColorUtilsCompanion(SubtitleParser.Factory factory) {
            return MediaSource.Factory.CC.FlutterError(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(CmcdConfiguration.Factory factory) {
            return MediaSource.Factory.CC.IsEnabledMessageCompanion(this);
        }

        @Override // androidx.media3.exoplayer.source.MediaSource.Factory
        public final /* synthetic */ MediaSource.Factory IsEnabledMessageCompanion(boolean z) {
            return MediaSource.Factory.CC.IsEnabledMessage(this);
        }
    }
}
