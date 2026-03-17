package com.pierfrancescosoffritti.androidyoutubeplayer.core.player;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.dynatrace.android.agent.AdkSettings;
import com.google.firebase.messaging.Constants;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002$%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0018\u0010\fJ\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\""}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayerBridge;", "", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayerBridge$YouTubePlayerBridgeCallbacks;", "p0", "<init>", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayerBridge$YouTubePlayerBridgeCallbacks;)V", "", "sendApiChange", "()V", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "sendError", "(Ljava/lang/String;)V", "quality", "sendPlaybackQualityChange", "rate", "sendPlaybackRateChange", "sendReady", "state", "sendStateChange", "seconds", "sendVideoCurrentTime", "sendVideoDuration", "videoId", "sendVideoId", "fraction", "sendVideoLoadedFraction", "", "sendYouTubeIFrameAPIReady", "()Z", "Landroid/os/Handler;", "FlutterError", "Landroid/os/Handler;", "ColorUtils", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayerBridge$YouTubePlayerBridgeCallbacks;", "ColorUtilsCompanion", "Companion", "YouTubePlayerBridgeCallbacks"}, k = 1, mv = {2, 2, 0})
public final class YouTubePlayerBridge {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final YouTubePlayerBridgeCallbacks ColorUtilsCompanion;
    private final Handler FlutterError = new Handler(Looper.getMainLooper());

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayerBridge$YouTubePlayerBridgeCallbacks;", "", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayer;", "ColorUtilsCompanion", "()Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayer;", "", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerListener;", "IsEnabledMessageCompanion", "()Ljava/util/Collection;", "", "ColorUtils", "()V"}, k = 1, mv = {2, 2, 0})
    public interface YouTubePlayerBridgeCallbacks {
        void ColorUtils();

        YouTubePlayer ColorUtilsCompanion();

        Collection<YouTubePlayerListener> IsEnabledMessageCompanion();
    }

    public YouTubePlayerBridge(YouTubePlayerBridgeCallbacks youTubePlayerBridgeCallbacks) {
        this.ColorUtilsCompanion = youTubePlayerBridgeCallbacks;
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge$sendYouTubeIFrameAPIReady$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {2, 2, 0})
    static final class RunnableC03711 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtils();
        }

        RunnableC03711() {
        }
    }

    @JavascriptInterface
    public final boolean sendYouTubeIFrameAPIReady() {
        return this.FlutterError.post(new Runnable() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge.sendYouTubeIFrameAPIReady.1
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtils();
            }

            RunnableC03711() {
            }
        });
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge$sendReady$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {2, 2, 0})
    static final class RunnableC03651 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            Iterator<YouTubePlayerListener> it = YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion().iterator();
            while (it.hasNext()) {
                it.next().ColorUtils(YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion());
            }
        }

        RunnableC03651() {
        }
    }

    @JavascriptInterface
    public final void sendReady() {
        this.FlutterError.post(new Runnable() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge.sendReady.1
            @Override // java.lang.Runnable
            public final void run() {
                Iterator<YouTubePlayerListener> it = YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion().iterator();
                while (it.hasNext()) {
                    it.next().ColorUtils(YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion());
                }
            }

            RunnableC03651() {
            }
        });
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge$sendStateChange$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {2, 2, 0})
    static final class RunnableC03661 implements Runnable {
        final /* synthetic */ PlayerConstants.PlayerState $IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public final void run() {
            Iterator<YouTubePlayerListener> it = YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion().iterator();
            while (it.hasNext()) {
                it.next().ColorUtils(YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion(), playerState);
            }
        }

        RunnableC03661(PlayerConstants.PlayerState playerState) {
            playerState = playerState;
        }
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge$sendPlaybackQualityChange$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {2, 2, 0})
    static final class RunnableC03631 implements Runnable {
        final /* synthetic */ PlayerConstants.PlaybackQuality $ColorUtils;

        @Override // java.lang.Runnable
        public final void run() {
            for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
            }
        }

        RunnableC03631(PlayerConstants.PlaybackQuality playbackQuality) {
            playbackQuality = playbackQuality;
        }
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge$sendPlaybackRateChange$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {2, 2, 0})
    static final class RunnableC03641 implements Runnable {
        final /* synthetic */ PlayerConstants.PlaybackRate $ColorUtils;

        @Override // java.lang.Runnable
        public final void run() {
            for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
            }
        }

        RunnableC03641(PlayerConstants.PlaybackRate playbackRate) {
            playbackRate = playbackRate;
        }
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge$sendError$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {2, 2, 0})
    static final class RunnableC03621 implements Runnable {
        final /* synthetic */ PlayerConstants.PlayerError $FlutterError;

        @Override // java.lang.Runnable
        public final void run() {
            for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
                youTubePlayerListener.ColorUtilsCompanion(playerError);
            }
        }

        RunnableC03621(PlayerConstants.PlayerError playerError) {
            playerError = playerError;
        }
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge$sendApiChange$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {2, 2, 0})
    static final class AnonymousClass1 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
            }
        }

        AnonymousClass1() {
        }
    }

    @JavascriptInterface
    public final void sendApiChange() {
        this.FlutterError.post(new Runnable() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge.sendApiChange.1
            @Override // java.lang.Runnable
            public final void run() {
                for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                    YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
                }
            }

            AnonymousClass1() {
            }
        });
    }

    @JavascriptInterface
    public final void sendVideoCurrentTime(String seconds) {
        try {
            this.FlutterError.post(new Runnable() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge.sendVideoCurrentTime.1
                final /* synthetic */ float $IsEnabledMessage;

                @Override // java.lang.Runnable
                public final void run() {
                    for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                        YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
                        youTubePlayerListener.ColorUtilsCompanion(f);
                    }
                }

                RunnableC03671(float f) {
                    f = f;
                }
            });
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge$sendVideoCurrentTime$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {2, 2, 0})
    static final class RunnableC03671 implements Runnable {
        final /* synthetic */ float $IsEnabledMessage;

        @Override // java.lang.Runnable
        public final void run() {
            for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
                youTubePlayerListener.ColorUtilsCompanion(f);
            }
        }

        RunnableC03671(float f) {
            f = f;
        }
    }

    @JavascriptInterface
    public final void sendVideoDuration(String seconds) {
        try {
            if (TextUtils.isEmpty(seconds)) {
                seconds = AdkSettings.PLATFORM_TYPE_MOBILE;
            }
            this.FlutterError.post(new Runnable() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge.sendVideoDuration.1
                final /* synthetic */ float $FlutterError;

                @Override // java.lang.Runnable
                public final void run() {
                    for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                        YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
                        youTubePlayerListener.ColorUtils(f);
                    }
                }

                RunnableC03681(float f) {
                    f = f;
                }
            });
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge$sendVideoDuration$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {2, 2, 0})
    static final class RunnableC03681 implements Runnable {
        final /* synthetic */ float $FlutterError;

        @Override // java.lang.Runnable
        public final void run() {
            for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
                youTubePlayerListener.ColorUtils(f);
            }
        }

        RunnableC03681(float f) {
            f = f;
        }
    }

    @JavascriptInterface
    public final void sendVideoLoadedFraction(String fraction) {
        try {
            this.FlutterError.post(new Runnable() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge.sendVideoLoadedFraction.1
                final /* synthetic */ float $IsEnabledMessage;

                @Override // java.lang.Runnable
                public final void run() {
                    for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                        YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
                        youTubePlayerListener.IsEnabledMessage(f);
                    }
                }

                RunnableC03701(float f) {
                    f = f;
                }
            });
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge$sendVideoLoadedFraction$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {2, 2, 0})
    static final class RunnableC03701 implements Runnable {
        final /* synthetic */ float $IsEnabledMessage;

        @Override // java.lang.Runnable
        public final void run() {
            for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
                youTubePlayerListener.IsEnabledMessage(f);
            }
        }

        RunnableC03701(float f) {
            f = f;
        }
    }

    /* JADX INFO: renamed from: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge$sendVideoId$1 */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V"}, k = 3, mv = {2, 2, 0})
    static final class RunnableC03691 implements Runnable {
        final /* synthetic */ String $IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public final void run() {
            for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
                youTubePlayerListener.IsEnabledMessageCompanion(str);
            }
        }

        RunnableC03691(String str) {
            str = str;
        }
    }

    @JavascriptInterface
    public final void sendVideoId(String videoId) {
        this.FlutterError.post(new Runnable() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge.sendVideoId.1
            final /* synthetic */ String $IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public final void run() {
                for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                    YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
                    youTubePlayerListener.IsEnabledMessageCompanion(str);
                }
            }

            RunnableC03691(String videoId2) {
                str = videoId2;
            }
        });
    }

    @JavascriptInterface
    public final void sendError(String str) {
        PlayerConstants.PlayerError playerError;
        if (StringsKt.equals(str, "2", true)) {
            playerError = PlayerConstants.PlayerError.INVALID_PARAMETER_IN_REQUEST;
        } else if (StringsKt.equals(str, "5", true)) {
            playerError = PlayerConstants.PlayerError.HTML_5_PLAYER;
        } else if (StringsKt.equals(str, "100", true)) {
            playerError = PlayerConstants.PlayerError.VIDEO_NOT_FOUND;
        } else {
            playerError = (StringsKt.equals(str, "101", true) || StringsKt.equals(str, "150", true)) ? PlayerConstants.PlayerError.VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER : PlayerConstants.PlayerError.UNKNOWN;
        }
        this.FlutterError.post(new Runnable() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge.sendError.1
            final /* synthetic */ PlayerConstants.PlayerError $FlutterError;

            @Override // java.lang.Runnable
            public final void run() {
                for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                    YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
                    youTubePlayerListener.ColorUtilsCompanion(playerError);
                }
            }

            RunnableC03621(PlayerConstants.PlayerError playerError2) {
                playerError = playerError2;
            }
        });
    }

    @JavascriptInterface
    public final void sendPlaybackQualityChange(String quality) {
        PlayerConstants.PlaybackQuality playbackQuality;
        if (StringsKt.equals(quality, "small", true)) {
            playbackQuality = PlayerConstants.PlaybackQuality.SMALL;
        } else if (StringsKt.equals(quality, "medium", true)) {
            playbackQuality = PlayerConstants.PlaybackQuality.MEDIUM;
        } else if (StringsKt.equals(quality, "large", true)) {
            playbackQuality = PlayerConstants.PlaybackQuality.LARGE;
        } else if (StringsKt.equals(quality, "hd720", true)) {
            playbackQuality = PlayerConstants.PlaybackQuality.HD720;
        } else if (StringsKt.equals(quality, "hd1080", true)) {
            playbackQuality = PlayerConstants.PlaybackQuality.HD1080;
        } else if (StringsKt.equals(quality, "highres", true)) {
            playbackQuality = PlayerConstants.PlaybackQuality.HIGH_RES;
        } else {
            playbackQuality = StringsKt.equals(quality, "default", true) ? PlayerConstants.PlaybackQuality.DEFAULT : PlayerConstants.PlaybackQuality.UNKNOWN;
        }
        this.FlutterError.post(new Runnable() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge.sendPlaybackQualityChange.1
            final /* synthetic */ PlayerConstants.PlaybackQuality $ColorUtils;

            @Override // java.lang.Runnable
            public final void run() {
                for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                    YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
                }
            }

            RunnableC03631(PlayerConstants.PlaybackQuality playbackQuality2) {
                playbackQuality = playbackQuality2;
            }
        });
    }

    @JavascriptInterface
    public final void sendPlaybackRateChange(String rate) {
        PlayerConstants.PlaybackRate playbackRate;
        if (StringsKt.equals(rate, "0.25", true)) {
            playbackRate = PlayerConstants.PlaybackRate.RATE_0_25;
        } else if (StringsKt.equals(rate, "0.5", true)) {
            playbackRate = PlayerConstants.PlaybackRate.RATE_0_5;
        } else if (StringsKt.equals(rate, "1", true)) {
            playbackRate = PlayerConstants.PlaybackRate.RATE_1;
        } else if (StringsKt.equals(rate, "1.5", true)) {
            playbackRate = PlayerConstants.PlaybackRate.RATE_1_5;
        } else {
            playbackRate = StringsKt.equals(rate, "2", true) ? PlayerConstants.PlaybackRate.RATE_2 : PlayerConstants.PlaybackRate.UNKNOWN;
        }
        this.FlutterError.post(new Runnable() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge.sendPlaybackRateChange.1
            final /* synthetic */ PlayerConstants.PlaybackRate $ColorUtils;

            @Override // java.lang.Runnable
            public final void run() {
                for (YouTubePlayerListener youTubePlayerListener : YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion()) {
                    YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion();
                }
            }

            RunnableC03641(PlayerConstants.PlaybackRate playbackRate2) {
                playbackRate = playbackRate2;
            }
        });
    }

    @JavascriptInterface
    public final void sendStateChange(String state) {
        PlayerConstants.PlayerState playerState;
        if (StringsKt.equals(state, "UNSTARTED", true)) {
            playerState = PlayerConstants.PlayerState.UNSTARTED;
        } else if (StringsKt.equals(state, "ENDED", true)) {
            playerState = PlayerConstants.PlayerState.ENDED;
        } else if (StringsKt.equals(state, "PLAYING", true)) {
            playerState = PlayerConstants.PlayerState.PLAYING;
        } else if (StringsKt.equals(state, "PAUSED", true)) {
            playerState = PlayerConstants.PlayerState.PAUSED;
        } else if (StringsKt.equals(state, "BUFFERING", true)) {
            playerState = PlayerConstants.PlayerState.BUFFERING;
        } else {
            playerState = StringsKt.equals(state, "CUED", true) ? PlayerConstants.PlayerState.VIDEO_CUED : PlayerConstants.PlayerState.UNKNOWN;
        }
        this.FlutterError.post(new Runnable() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge.sendStateChange.1
            final /* synthetic */ PlayerConstants.PlayerState $IsEnabledMessageCompanion;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<YouTubePlayerListener> it = YouTubePlayerBridge.this.ColorUtilsCompanion.IsEnabledMessageCompanion().iterator();
                while (it.hasNext()) {
                    it.next().ColorUtils(YouTubePlayerBridge.this.ColorUtilsCompanion.ColorUtilsCompanion(), playerState);
                }
            }

            RunnableC03661(PlayerConstants.PlayerState playerState2) {
                playerState = playerState2;
            }
        });
    }
}
