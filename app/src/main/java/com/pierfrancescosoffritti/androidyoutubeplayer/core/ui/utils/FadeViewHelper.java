package com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.utils;

import android.animation.Animator;
import android.os.Handler;
import android.view.View;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\rH\u0016¢\u0006\u0004\b\f\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u000f\u0010\u0012J\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\tJ\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\b\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\tR\u0016\u0010\b\u001a\u00020\u00168\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0017\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0015\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\f\u001a\u00020\u00168\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0016\u0010\u000f\u001a\u00020\u00198\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001bR\u0016\u0010 \u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u0011\u0010\"\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0015\u0010!"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/utils/FadeViewHelper;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerListener;", "Landroid/view/View;", "p0", "<init>", "(Landroid/view/View;)V", "", "", "IsEnabledMessageCompanion", "(F)V", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayer;", "p1", "ColorUtilsCompanion", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/PlayerConstants$PlayerError;", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/PlayerConstants$PlayerError;)V", "ColorUtils", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayer;)V", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/PlayerConstants$PlayerState;", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayer;Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/PlayerConstants$PlayerState;)V", "", "(Ljava/lang/String;)V", "IsEnabledMessage", "", "FlutterError", "J", "", "WakelockPlusApi", "Z", "Ljava/lang/Runnable;", "Messages_gKt", "Ljava/lang/Runnable;", "ToggleMessageCompanion", "ToggleMessage", "Landroid/view/View;", "WakelockPlusApiCompanion", "Companion"}, k = 1, mv = {2, 2, 0})
public final class FadeViewHelper implements YouTubePlayerListener {
    public boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final View WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private boolean Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public boolean ToggleMessage = true;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Runnable IsEnabledMessage = new Runnable() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.utils.FadeViewHelper$fadeOut$1
        @Override // java.lang.Runnable
        public final void run() {
            this.ColorUtils.IsEnabledMessageCompanion(0.0f);
        }
    };

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public long IsEnabledMessageCompanion = 300;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public long ColorUtilsCompanion = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
    public final void ColorUtils(float f) {
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
    public final void ColorUtils(YouTubePlayer p0) {
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
    public final void ColorUtilsCompanion(float f) {
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
    public final void ColorUtilsCompanion(PlayerConstants.PlayerError playerError) {
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
    public final void IsEnabledMessage(float f) {
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
    public final void IsEnabledMessageCompanion(String str) {
    }

    public FadeViewHelper(View view) {
        this.WakelockPlusApiCompanion = view;
    }

    public final void IsEnabledMessageCompanion(final float p0) {
        if (!this.FlutterError || this.ColorUtils) {
            return;
        }
        this.ToggleMessage = p0 != 0.0f;
        if (p0 == 1.0f && this.Messages_gKt) {
            Handler handler = this.WakelockPlusApiCompanion.getHandler();
            if (handler != null) {
                handler.postDelayed(this.IsEnabledMessage, this.ColorUtilsCompanion);
            }
        } else {
            Handler handler2 = this.WakelockPlusApiCompanion.getHandler();
            if (handler2 != null) {
                handler2.removeCallbacks(this.IsEnabledMessage);
            }
        }
        this.WakelockPlusApiCompanion.animate().alpha(p0).setDuration(this.IsEnabledMessageCompanion).setListener(new Animator.AnimatorListener() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.utils.FadeViewHelper$fade$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator p02) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator p02) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator p02) {
                if (p0 == 0.0f) {
                    this.ColorUtils.WakelockPlusApiCompanion.setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator p02) {
                if (p0 == 1.0f) {
                    this.ColorUtils.WakelockPlusApiCompanion.setVisibility(0);
                }
            }
        }).start();
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
    public final void ColorUtils(YouTubePlayer p0, PlayerConstants.PlayerState p1) {
        int i = WhenMappings.$EnumSwitchMapping$0[p1.ordinal()];
        if (i == 1 || i == 2) {
            this.Messages_gKt = false;
        } else if (i == 3) {
            this.Messages_gKt = true;
        }
        switch (WhenMappings.$EnumSwitchMapping$1[p1.ordinal()]) {
            case 1:
            case 2:
            case 3:
                this.FlutterError = true;
                if (p1 == PlayerConstants.PlayerState.PLAYING) {
                    Handler handler = this.WakelockPlusApiCompanion.getHandler();
                    if (handler != null) {
                        handler.postDelayed(this.IsEnabledMessage, this.ColorUtilsCompanion);
                    }
                } else {
                    Handler handler2 = this.WakelockPlusApiCompanion.getHandler();
                    if (handler2 != null) {
                        handler2.removeCallbacks(this.IsEnabledMessage);
                    }
                }
                break;
            case 4:
            case 5:
                IsEnabledMessageCompanion(1.0f);
                this.FlutterError = false;
                break;
            case 6:
                IsEnabledMessageCompanion(1.0f);
                break;
            case 7:
                IsEnabledMessageCompanion(1.0f);
                break;
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {2, 2, 0})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PlayerConstants.PlayerState.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[PlayerConstants.PlayerState.ENDED.ordinal()] = 1;
            iArr[PlayerConstants.PlayerState.PAUSED.ordinal()] = 2;
            iArr[PlayerConstants.PlayerState.PLAYING.ordinal()] = 3;
            iArr[PlayerConstants.PlayerState.UNSTARTED.ordinal()] = 4;
            int[] iArr2 = new int[PlayerConstants.PlayerState.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[PlayerConstants.PlayerState.PLAYING.ordinal()] = 1;
            iArr2[PlayerConstants.PlayerState.PAUSED.ordinal()] = 2;
            iArr2[PlayerConstants.PlayerState.VIDEO_CUED.ordinal()] = 3;
            iArr2[PlayerConstants.PlayerState.BUFFERING.ordinal()] = 4;
            iArr2[PlayerConstants.PlayerState.UNSTARTED.ordinal()] = 5;
            iArr2[PlayerConstants.PlayerState.UNKNOWN.ordinal()] = 6;
            iArr2[PlayerConstants.PlayerState.ENDED.ordinal()] = 7;
        }
    }
}
