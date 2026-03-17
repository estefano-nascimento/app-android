package com.appsamurai.storyly.storylylist;

import android.content.Context;
import com.appsamurai.storyly.data.i0;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q {
    public final Context a;
    public ExoPlayer b;
    public i0 c;
    public Function1<? super i0, Unit> d;
    public Function2<? super i0, ? super VideoSize, Unit> e;
    public Function1<? super i0, ? extends o> f;
    public com.appsamurai.storyly.util.q g;
    public e0 h;
    public boolean i;
    public Long j;

    public q(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.a = context;
        this.i = true;
    }

    public final void a(i0 i0Var) {
        String str = i0Var == null ? null : i0Var.a;
        i0 i0Var2 = this.c;
        if (Intrinsics.areEqual(str, i0Var2 != null ? i0Var2.a : null)) {
            d();
            c();
        }
    }

    public final void b() {
        o oVarInvoke;
        ExoPlayer exoPlayer;
        ExoPlayer exoPlayer2 = this.b;
        if (exoPlayer2 != null && exoPlayer2.isPlaying() && (exoPlayer = this.b) != null) {
            exoPlayer.stop();
        }
        ExoPlayer exoPlayer3 = this.b;
        if (exoPlayer3 != null) {
            exoPlayer3.release();
        }
        this.b = null;
        this.d = null;
        this.e = null;
        Function1<? super i0, ? extends o> function1 = this.f;
        if (function1 != null && (oVarInvoke = function1.invoke(this.c)) != null) {
            oVarInvoke.c();
        }
        c();
        d();
    }

    public final void d() {
        com.appsamurai.storyly.util.q qVar = this.g;
        if (qVar != null) {
            qVar.a();
        }
        this.g = null;
    }

    public final void e() {
        Function1<? super i0, ? extends o> function1;
        o oVarInvoke;
        ExoPlayer exoPlayer = this.b;
        if (exoPlayer != null) {
            exoPlayer.play();
        }
        com.appsamurai.storyly.util.q qVar = this.g;
        if (qVar != null) {
            qVar.d();
        }
        com.appsamurai.storyly.util.q qVar2 = this.g;
        if (qVar2 == null || qVar2.i || qVar2.h || (function1 = this.f) == null || (oVarInvoke = function1.invoke(this.c)) == null) {
            return;
        }
        oVarInvoke.e();
    }

    public final void f() {
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this.a).build();
        this.b = exoPlayerBuild;
        if (exoPlayerBuild != null) {
            exoPlayerBuild.addListener(new a());
        }
    }

    public final void c() {
        e0 e0Var = this.h;
        if (e0Var != null) {
            e0Var.c = true;
            e0Var.a().removeCallbacks(e0Var.b());
        }
        this.h = null;
    }

    public final void a(i0 i0Var, List<i0> list) {
        ExoPlayer exoPlayer;
        Object next;
        Intrinsics.checkNotNullParameter(list, "");
        if (list.isEmpty()) {
            return;
        }
        com.appsamurai.storyly.util.q qVar = this.g;
        Unit unit = null;
        if ((qVar != null && !qVar.i && !qVar.h) || ((exoPlayer = this.b) != null && exoPlayer.isPlaying())) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str = ((i0) next).a;
                i0 i0Var2 = this.c;
                if (Intrinsics.areEqual(str, i0Var2 == null ? null : i0Var2.a)) {
                    break;
                }
            }
            if (next != null) {
                return;
            }
        }
        Function1<? super i0, ? extends o> function1 = this.f;
        o oVarInvoke = function1 == null ? null : function1.invoke(i0Var);
        this.c = oVarInvoke == null ? null : oVarInvoke.getStorylyGroupItem();
        Boolean boolValueOf = oVarInvoke == null ? null : Boolean.valueOf(oVarInvoke.a(this.b));
        ExoPlayer exoPlayer2 = this.b;
        if (exoPlayer2 != null) {
            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                exoPlayer2 = null;
            }
            if (exoPlayer2 != null) {
                Long l = this.j;
                c();
                e0 e0Var = new e0(exoPlayer2);
                e0Var.b = new p(l, this);
                e0Var.c = false;
                e0Var.a().postDelayed(e0Var.b(), 200L);
                unit = Unit.INSTANCE;
                this.h = e0Var;
            }
        }
        if (unit == null) {
            Long l2 = this.j;
            d();
            if (l2 != null) {
                com.appsamurai.storyly.util.q qVar2 = new com.appsamurai.storyly.util.q(this.a, l2.longValue(), 200L);
                qVar2.e = new r(this);
                qVar2.e();
                Unit unit2 = Unit.INSTANCE;
                this.g = qVar2;
            }
        }
    }

    public final void a() {
        Function1<? super i0, ? extends o> function1;
        o oVarInvoke;
        ExoPlayer exoPlayer = this.b;
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
        com.appsamurai.storyly.util.q qVar = this.g;
        if (qVar != null) {
            qVar.c();
        }
        com.appsamurai.storyly.util.q qVar2 = this.g;
        if (qVar2 == null || !qVar2.i || (function1 = this.f) == null || (oVarInvoke = function1.invoke(this.c)) == null) {
            return;
        }
        oVarInvoke.a();
    }

    public final i0 a(List<i0> list) {
        i0 i0Var;
        if (this.i) {
            if (list == null) {
                list = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((i0) obj).d != null) {
                        arrayList.add(obj);
                    }
                }
                list = arrayList;
            }
        }
        String str = (list == null || (i0Var = (i0) CollectionsKt.lastOrNull((List) list)) == null) ? null : i0Var.a;
        i0 i0Var2 = this.c;
        if (Intrinsics.areEqual(str, i0Var2 == null ? null : i0Var2.a)) {
            if (list == null) {
                return null;
            }
            return (i0) CollectionsKt.firstOrNull((List) list);
        }
        int i = 0;
        if (list != null) {
            Iterator<i0> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                String str2 = it.next().a;
                i0 i0Var3 = this.c;
                if (Intrinsics.areEqual(str2, i0Var3 == null ? null : i0Var3.a)) {
                    break;
                }
                i++;
            }
        }
        i0 i0Var4 = list == null ? null : (i0) com.appsamurai.storyly.util.f.a(list, Integer.valueOf(i + 1));
        if (i0Var4 != null) {
            return i0Var4;
        }
        if (list == null) {
            return null;
        }
        return (i0) CollectionsKt.firstOrNull((List) list);
    }

    public static final void a(q qVar) {
        ExoPlayer exoPlayer = qVar.b;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        qVar.c();
        qVar.d();
        Function1<? super i0, Unit> function1 = qVar.d;
        if (function1 != null) {
            function1.invoke(qVar.c);
        }
    }

    public static final class a implements Player.Listener {
        public a() {
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final void onVideoSizeChanged(VideoSize videoSize) {
            Intrinsics.checkNotNullParameter(videoSize, "");
            Player.Listener.CC.$default$onVideoSizeChanged(this, videoSize);
            q qVar = q.this;
            Function2<? super i0, ? super VideoSize, Unit> function2 = qVar.e;
            if (function2 != null) {
                function2.invoke(qVar.c, videoSize);
            }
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
        public final /* synthetic */ void onRenderedFirstFrame() {
            Player.Listener.CC.$default$onRenderedFirstFrame(this);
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
        public final /* synthetic */ void onPlayerError(PlaybackException playbackException) {
            Player.Listener.CC.$default$onPlayerError(this, playbackException);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
            Player.Listener.CC.$default$onPlaybackSuppressionReasonChanged(this, i);
        }

        @Override // com.appsamurai.storyly.exoplayer2.common.Player.Listener
        public final /* synthetic */ void onPlaybackStateChanged(int i) {
            Player.Listener.CC.$default$onPlaybackStateChanged(this, i);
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
}
