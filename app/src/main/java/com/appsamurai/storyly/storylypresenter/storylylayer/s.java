package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import com.appsamurai.storyly.exoplayer2.common.DeviceInfo;
import com.appsamurai.storyly.exoplayer2.common.MediaItem;
import com.appsamurai.storyly.exoplayer2.common.MediaMetadata;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import com.appsamurai.storyly.exoplayer2.common.PlaybackParameters;
import com.appsamurai.storyly.exoplayer2.common.Player;
import com.appsamurai.storyly.exoplayer2.common.Timeline;
import com.appsamurai.storyly.exoplayer2.common.Tracks;
import com.appsamurai.storyly.exoplayer2.common.audio.AudioAttributes;
import com.appsamurai.storyly.exoplayer2.common.metadata.Metadata;
import com.appsamurai.storyly.exoplayer2.common.text.CueGroup;
import com.appsamurai.storyly.exoplayer2.common.trackselection.TrackSelectionParameters;
import com.appsamurai.storyly.exoplayer2.common.video.VideoSize;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.exoplayer2.core.source.MediaSource;
import com.appsamurai.storyly.exoplayer2.core.source.ProgressiveMediaSource;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.DataSource;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.DefaultDataSource;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.DefaultHttpDataSource;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CacheSpan;
import com.appsamurai.storyly.exoplayer2.hls.HlsMediaSource;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.target.PreloadTarget;
import com.bumptech.glide.util.Executors;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends b3 {
    public final com.appsamurai.storyly.data.m0 h;
    public final com.appsamurai.storyly.data.i0 i;
    public Function0<Unit> j;
    public Function0<Unit> k;
    public Function1<? super Integer, Unit> l;
    public Function1<? super Long, Unit> m;
    public com.appsamurai.storyly.data.f1 n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Lazy f99o;
    public final Lazy p;
    public final Lazy q;
    public ExoPlayer r;
    public VideoSize s;
    public int t;
    public long u;
    public final Lazy v;
    public final Lazy w;

    public final class a extends TextureView {
        public final /* synthetic */ s a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(s sVar, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(sVar, "");
            Intrinsics.checkNotNullParameter(context, "");
            this.a = sVar;
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            com.appsamurai.storyly.data.f1 f1Var = this.a.n;
            if (f1Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                f1Var = null;
            }
            if (f1Var.b != null && f1Var.a != null) {
                super.onMeasure(i, i2);
                return;
            }
            VideoSize videoSize = this.a.s;
            if (videoSize == null) {
                super.onMeasure(i, i2);
                return;
            }
            int iMin = Math.min(View.MeasureSpec.getSize(i), this.a.getMeasuredWidth());
            int iMin2 = Math.min(View.MeasureSpec.getSize(i2), this.a.getMeasuredHeight());
            double d = ((double) videoSize.height) / ((double) videoSize.width);
            int i3 = (int) (((double) iMin) * d);
            if (iMin2 > i3) {
                iMin2 = i3;
            } else {
                iMin = (int) (((double) iMin2) / d);
            }
            setMeasuredDimension(iMin, iMin2);
        }
    }

    public static final class c implements Player.Listener {

        public static final class a extends AnimatorListenerAdapter {
            public final /* synthetic */ s a;

            public a(s sVar) {
                this.a = sVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "");
                this.a.getThumbnailView().setVisibility(8);
                this.a.getThumbnailView().setAlpha(1.0f);
            }
        }

        public c() {
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onPlaybackStateChanged(int i) {
            if (i == 2) {
                s sVar = s.this;
                if (sVar.t == 3) {
                    sVar.getOnBufferStart$storyly_release().invoke();
                }
            } else if (i == 3) {
                s sVar2 = s.this;
                int i2 = sVar2.t;
                if (i2 == 1) {
                    Function1<Integer, Unit> onVideoReady$storyly_release = sVar2.getOnVideoReady$storyly_release();
                    ExoPlayer exoPlayer = s.this.r;
                    onVideoReady$storyly_release.invoke(exoPlayer == null ? null : Integer.valueOf((int) exoPlayer.getContentDuration()));
                    s.this.getTimerHandler().postDelayed(s.this.getTimerRunnable(), 200L);
                } else if (i2 == 2) {
                    sVar2.getOnBufferEnd$storyly_release().invoke();
                }
            } else if (i == 4) {
                s.this.getTimerHandler().removeCallbacks(s.this.getTimerRunnable());
            }
            s.this.t = i;
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onPlayerError(PlaybackException playbackException) {
            Intrinsics.checkNotNullParameter(playbackException, "");
            s.this.getOnLayerLoadFail$storyly_release().invoke();
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onRenderedFirstFrame() {
            s.this.getThumbnailView().animate().alpha(0.0f).setDuration(200L).setListener(new a(s.this));
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onVideoSizeChanged(VideoSize videoSize) {
            Intrinsics.checkNotNullParameter(videoSize, "");
            s sVar = s.this;
            if (sVar.s != null) {
                return;
            }
            sVar.s = videoSize;
            sVar.getTextureView().requestLayout();
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onVolumeChanged(float f) {
            Player.Listener.CC.$default$onVolumeChanged(this, f);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onTracksChanged(Tracks tracks) {
            Player.Listener.CC.$default$onTracksChanged(this, tracks);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            Player.Listener.CC.$default$onTrackSelectionParametersChanged(this, trackSelectionParameters);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onTimelineChanged(Timeline timeline, int i) {
            Player.Listener.CC.$default$onTimelineChanged(this, timeline, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
            Player.Listener.CC.$default$onSurfaceSizeChanged(this, i, i2);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
            Player.Listener.CC.$default$onSkipSilenceEnabledChanged(this, z);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            Player.Listener.CC.$default$onShuffleModeEnabledChanged(this, z);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onSeekProcessed() {
            Player.Listener.CC.$default$onSeekProcessed(this);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onSeekForwardIncrementChanged(long j) {
            Player.Listener.CC.$default$onSeekForwardIncrementChanged(this, j);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onSeekBackIncrementChanged(long j) {
            Player.Listener.CC.$default$onSeekBackIncrementChanged(this, j);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onRepeatModeChanged(int i) {
            Player.Listener.CC.$default$onRepeatModeChanged(this, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            Player.Listener.CC.$default$onPositionDiscontinuity(this, positionInfo, positionInfo2, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onPositionDiscontinuity(int i) {
            Player.Listener.CC.$default$onPositionDiscontinuity(this, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            Player.Listener.CC.$default$onPlaylistMetadataChanged(this, mediaMetadata);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            Player.Listener.CC.$default$onPlayerStateChanged(this, z, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            Player.Listener.CC.$default$onPlayerErrorChanged(this, playbackException);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
            Player.Listener.CC.$default$onPlaybackSuppressionReasonChanged(this, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            Player.Listener.CC.$default$onPlaybackParametersChanged(this, playbackParameters);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            Player.Listener.CC.$default$onPlayWhenReadyChanged(this, z, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onMetadata(Metadata metadata) {
            Player.Listener.CC.$default$onMetadata(this, metadata);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            Player.Listener.CC.$default$onMediaMetadataChanged(this, mediaMetadata);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i) {
            Player.Listener.CC.$default$onMediaItemTransition(this, mediaItem, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
            Player.Listener.CC.$default$onMaxSeekToPreviousPositionChanged(this, j);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onLoadingChanged(boolean z) {
            Player.Listener.CC.$default$onLoadingChanged(this, z);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onIsPlayingChanged(boolean z) {
            Player.Listener.CC.$default$onIsPlayingChanged(this, z);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onIsLoadingChanged(boolean z) {
            Player.Listener.CC.$default$onIsLoadingChanged(this, z);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onEvents(Player player, Player.Events events) {
            Player.Listener.CC.$default$onEvents(this, player, events);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
            Player.Listener.CC.$default$onDeviceVolumeChanged(this, i, z);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            Player.Listener.CC.$default$onDeviceInfoChanged(this, deviceInfo);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onCues(List list) {
            Player.Listener.CC.$default$onCues(this, list);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onCues(CueGroup cueGroup) {
            Player.Listener.CC.$default$onCues(this, cueGroup);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
            Player.Listener.CC.$default$onAvailableCommandsChanged(this, commands);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onAudioSessionIdChanged(int i) {
            Player.Listener.CC.$default$onAudioSessionIdChanged(this, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            Player.Listener.CC.$default$onAudioAttributesChanged(this, audioAttributes);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Context context, com.appsamurai.storyly.data.m0 m0Var, com.appsamurai.storyly.data.i0 i0Var) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(m0Var, "");
        Intrinsics.checkNotNullParameter(i0Var, "");
        this.h = m0Var;
        this.i = i0Var;
        this.f99o = LazyKt.lazy(new h(context));
        this.p = LazyKt.lazy(new e(context));
        this.q = LazyKt.lazy(new d(context));
        this.t = 1;
        this.v = LazyKt.lazy(f.a);
        this.w = LazyKt.lazy(new g());
    }

    private final File getCachedFile() {
        com.appsamurai.storyly.data.f1 f1Var = this.n;
        if (f1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            f1Var = null;
        }
        String str = f1Var.c;
        if (str == null) {
            return null;
        }
        CacheSpan cacheSpanPollFirst = com.appsamurai.storyly.data.managers.cache.a.d.a(getVideoCache().a).getCachedSpans(str).pollFirst();
        Intrinsics.checkNotNullExpressionValue(cacheSpanPollFirst, "");
        CacheSpan cacheSpan = cacheSpanPollFirst;
        File file = cacheSpan.file;
        if (cacheSpan.isCached && file != null && file.exists()) {
            return file;
        }
        com.appsamurai.storyly.log.a.a.a("The video has not been cached yet, and the cachedFile does not exist.");
        return null;
    }

    private final Integer getPositionGravity() {
        com.appsamurai.storyly.data.f1 f1Var = this.n;
        if (f1Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            f1Var = null;
        }
        com.appsamurai.storyly.data.t tVar = f1Var.b;
        switch (tVar == null ? -1 : b.$EnumSwitchMapping$0[tVar.ordinal()]) {
            case -1:
                return null;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                return 51;
            case 2:
                return 49;
            case 3:
                return 53;
            case 4:
                return 19;
            case 5:
                return 17;
            case 6:
                return 21;
            case 7:
                return 83;
            case 8:
                return 81;
            case 9:
                return 85;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a getTextureView() {
        return (a) this.q.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getThumbnailView() {
        return (ImageView) this.p.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler getTimerHandler() {
        return (Handler) this.v.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable getTimerRunnable() {
        return (Runnable) this.w.getValue();
    }

    private final com.appsamurai.storyly.data.managers.cache.a getVideoCache() {
        return (com.appsamurai.storyly.data.managers.cache.a) this.f99o.getValue();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        ExoPlayer exoPlayer;
        getTimerHandler().removeCallbacks(getTimerRunnable());
        ExoPlayer exoPlayer2 = this.r;
        if (exoPlayer2 != null && exoPlayer2.isPlaying() && (exoPlayer = this.r) != null) {
            exoPlayer.stop();
        }
        this.s = null;
        removeAllViews();
        ExoPlayer exoPlayer3 = this.r;
        if (exoPlayer3 != null) {
            exoPlayer3.release();
        }
        this.r = null;
        Glide.ColorUtils(getContext().getApplicationContext()).ColorUtils(new RequestManager.ClearTarget(getThumbnailView()));
        getThumbnailView().setVisibility(4);
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void g() {
        ExoPlayer exoPlayer = this.r;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final Bitmap getCurrentBitmap$storyly_release() {
        return getTextureView().getBitmap();
    }

    public final Function0<Unit> getOnBufferEnd$storyly_release() {
        Function0<Unit> function0 = this.k;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function0<Unit> getOnBufferStart$storyly_release() {
        Function0<Unit> function0 = this.j;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Long, Unit> getOnSessionTimeUpdated$storyly_release() {
        Function1 function1 = this.m;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function1<Integer, Unit> getOnVideoReady$storyly_release() {
        Function1 function1 = this.l;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final File getVideoFile() {
        File file = new File(getContext().getCacheDir(), "stryly_videos");
        file.mkdirs();
        File file2 = new File(file, "temp_content.mp4");
        File cachedFile = getCachedFile();
        if (cachedFile != null) {
            try {
                FilesKt.copyTo$default(cachedFile, file2, true, 0, 4, null);
            } catch (Exception unused) {
                com.appsamurai.storyly.log.a.a.b("Failed to copy the video file to a temporary file.");
                return null;
            }
        }
        return file2;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void h() {
        ExoPlayer exoPlayer = this.r;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
        }
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.f1 f1Var = p0Var instanceof com.appsamurai.storyly.data.f1 ? (com.appsamurai.storyly.data.f1) p0Var : null;
        if (f1Var == null) {
            return;
        }
        this.n = f1Var;
        setStorylyLayerItem$storyly_release(q0Var);
        setRotation(q0Var.h);
        com.appsamurai.storyly.data.f1 f1Var2 = this.n;
        if (f1Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            f1Var2 = null;
        }
        String str = f1Var2.d;
        if (str == null) {
            getOnLayerLoad$storyly_release().invoke();
        } else {
            RequestBuilder<Drawable> requestBuilderIsEnabledMessageCompanion = Glide.ColorUtils(getContext().getApplicationContext()).IsEnabledMessageCompanion(str);
            t tVar = new t(this);
            requestBuilderIsEnabledMessageCompanion.IsEnabledMessage = null;
            RequestBuilder<Drawable> requestBuilderIsEnabledMessage = requestBuilderIsEnabledMessageCompanion.IsEnabledMessage(tVar);
            requestBuilderIsEnabledMessage.ColorUtilsCompanion(PreloadTarget.IsEnabledMessageCompanion(requestBuilderIsEnabledMessage.ToggleMessage, Integer.MIN_VALUE, Integer.MIN_VALUE), null, requestBuilderIsEnabledMessage, Executors.FlutterError());
        }
        this.r = new ExoPlayer.Builder(getContext()).build();
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(3).build();
        Intrinsics.checkNotNullExpressionValue(audioAttributesBuild, "");
        ExoPlayer exoPlayer = this.r;
        if (exoPlayer != null) {
            exoPlayer.setAudioAttributes(audioAttributesBuild, true);
        }
        StringBuilder sb = new StringBuilder("Storyly/4.15.0 (Linux;Android ");
        sb.append((Object) Build.VERSION.RELEASE);
        sb.append(") Player/2.18.1");
        String string = sb.toString();
        Context context = getContext();
        DefaultHttpDataSource.Factory factory = new DefaultHttpDataSource.Factory();
        factory.setUserAgent(string);
        Unit unit = Unit.INSTANCE;
        DefaultDataSource.Factory factory2 = new DefaultDataSource.Factory(context, factory);
        com.appsamurai.storyly.data.f1 f1Var3 = this.n;
        if (f1Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            f1Var3 = null;
        }
        String str2 = f1Var3.c;
        if (str2 == null) {
            return;
        }
        Uri uri = Uri.parse(str2);
        MediaItem mediaItemFromUri = MediaItem.fromUri(uri);
        Intrinsics.checkNotNullExpressionValue(mediaItemFromUri, "");
        String path = uri.getPath();
        MediaSource mediaSourceCreateMediaSource = (path == null || !StringsKt.endsWith$default(path, "m3u8", false, 2, (Object) null)) ? new ProgressiveMediaSource.Factory((DataSource.Factory) getVideoCache().c.getValue()).createMediaSource(mediaItemFromUri) : new HlsMediaSource.Factory(factory2).createMediaSource(mediaItemFromUri);
        ExoPlayer exoPlayer2 = this.r;
        if (exoPlayer2 != null) {
            exoPlayer2.setVolume(1.0f);
        }
        ExoPlayer exoPlayer3 = this.r;
        if (exoPlayer3 != null) {
            exoPlayer3.setMediaSource(mediaSourceCreateMediaSource);
        }
        ExoPlayer exoPlayer4 = this.r;
        if (exoPlayer4 != null) {
            exoPlayer4.prepare();
        }
        ExoPlayer exoPlayer5 = this.r;
        if (exoPlayer5 != null) {
            exoPlayer5.addListener(new c());
        }
        ExoPlayer exoPlayer6 = this.r;
        if (exoPlayer6 != null) {
            exoPlayer6.setVideoTextureView(getTextureView());
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void b(long j) {
        ExoPlayer exoPlayer = this.r;
        if (exoPlayer != null) {
            exoPlayer.seekTo(j);
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void c() {
        ExoPlayer exoPlayer = this.r;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void d() {
        c();
        ExoPlayer exoPlayer = this.r;
        if (exoPlayer != null) {
            exoPlayer.seekTo(0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a9  */
    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.appsamurai.storyly.storylypresenter.storylylayer.f r14) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.storylylayer.s.a(com.appsamurai.storyly.storylypresenter.storylylayer.f):void");
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a(long j) {
        ExoPlayer exoPlayer = this.r;
        if (exoPlayer == null) {
            return;
        }
        exoPlayer.seekTo(Math.max(exoPlayer.getCurrentPosition() + j, 0L));
    }

    public final void setOnVideoReady$storyly_release(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.l = function1;
    }

    public final void setOnSessionTimeUpdated$storyly_release(Function1<? super Long, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        this.m = function1;
    }

    public final void setOnBufferStart$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.j = function0;
    }

    public static final class f extends Lambda implements Function0<Handler> {
        public static final f a = new f();

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }

        public f() {
            super(0);
        }
    }

    public final void setOnBufferEnd$storyly_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.k = function0;
    }

    public final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.appsamurai.storyly.data.t.values().length];
            com.appsamurai.storyly.data.t tVar = com.appsamurai.storyly.data.t.TopLeft;
            iArr[0] = 1;
            com.appsamurai.storyly.data.t tVar2 = com.appsamurai.storyly.data.t.TopCenter;
            iArr[1] = 2;
            com.appsamurai.storyly.data.t tVar3 = com.appsamurai.storyly.data.t.TopRight;
            iArr[2] = 3;
            com.appsamurai.storyly.data.t tVar4 = com.appsamurai.storyly.data.t.Left;
            iArr[3] = 4;
            com.appsamurai.storyly.data.t tVar5 = com.appsamurai.storyly.data.t.Center;
            iArr[4] = 5;
            com.appsamurai.storyly.data.t tVar6 = com.appsamurai.storyly.data.t.Right;
            iArr[5] = 6;
            com.appsamurai.storyly.data.t tVar7 = com.appsamurai.storyly.data.t.BottomLeft;
            iArr[6] = 7;
            com.appsamurai.storyly.data.t tVar8 = com.appsamurai.storyly.data.t.BottomCenter;
            iArr[7] = 8;
            com.appsamurai.storyly.data.t tVar9 = com.appsamurai.storyly.data.t.BottomRight;
            iArr[8] = 9;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class d extends Lambda implements Function0<a> {
        public final /* synthetic */ Context b;

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            a aVar = new a(s.this, this.b);
            aVar.setEnabled(false);
            return aVar;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.b = context;
        }
    }

    public static final class e extends Lambda implements Function0<ImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = new ImageView(this.a);
            imageView.setEnabled(false);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            return imageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class g extends Lambda implements Function0<u> {
        @Override // kotlin.jvm.functions.Function0
        public final u invoke() {
            return new u(s.this);
        }

        public g() {
            super(0);
        }
    }

    public static final class h extends Lambda implements Function0<com.appsamurai.storyly.data.managers.cache.a> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final com.appsamurai.storyly.data.managers.cache.a invoke() {
            StringBuilder sb = new StringBuilder("Storyly/4.15.0 (Linux;Android ");
            sb.append((Object) Build.VERSION.RELEASE);
            sb.append(") Player/2.18.1");
            return new com.appsamurai.storyly.data.managers.cache.a(this.a, sb.toString());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.a = context;
        }
    }

    public final com.appsamurai.storyly.data.m0 getStorylyItem() {
        return this.h;
    }

    public final com.appsamurai.storyly.data.i0 getStorylyGroupItem() {
        return this.i;
    }
}
