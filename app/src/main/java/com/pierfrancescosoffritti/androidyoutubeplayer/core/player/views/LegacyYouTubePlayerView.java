package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import com.pierfrancescosoffritti.androidyoutubeplayer.R;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayerBridge;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerCallback;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.options.IFramePlayerOptions;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.FullScreenHelper;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.NetworkListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.PlaybackResumer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.Utils;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.YouTubePlayerUtils;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.DefaultPlayerUiController;
import java.io.InputStream;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001e\u0010\u001cR\u001e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00128\u0001@BX\u0080\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u0014\u0010\u000f\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00160&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001fR\"\u0010)\u001a\u00020\u00128\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u0002028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b1\u00103R\u0014\u0010'\u001a\u0002058\u0001X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0019\u00106R$\u0010:\u001a\u0012\u0012\u0004\u0012\u00020807j\b\u0012\u0004\u0012\u000208`98\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b:\u0010;"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/LegacyYouTubePlayerView;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/SixteenByNineFrameLayout;", "Landroidx/lifecycle/LifecycleObserver;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "p0", "Landroid/view/View;", "FlutterError", "(I)Landroid/view/View;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerListener;", "", "p1", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/options/IFramePlayerOptions;", "p2", "", "ColorUtils", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerListener;ZLcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/options/IFramePlayerOptions;)V", "ColorUtilsCompanion", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerListener;Z)V", "onResume$core_release", "()V", "onStop$core_release", "release", "Z", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/DefaultPlayerUiController;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/DefaultPlayerUiController;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/utils/FullScreenHelper;", "IsEnabledMessage", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/utils/FullScreenHelper;", "IsEnabledMessageCompanion", "Lkotlin/Function0;", "WakelockPlusApiCompanion", "Lkotlin/jvm/functions/Function0;", "isYouTubePlayerReady", "isYouTubePlayerReady$core_release", "()Z", "setYouTubePlayerReady$core_release", "(Z)V", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/utils/NetworkListener;", "ToggleMessage", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/utils/NetworkListener;", "Messages_gKt", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/utils/PlaybackResumer;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/utils/PlaybackResumer;", "WakelockPlusApi", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/WebViewYouTubePlayer;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/WebViewYouTubePlayer;", "Ljava/util/HashSet;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerCallback;", "Lkotlin/collections/ColorUtils;", "ToggleMessageCompanion", "Ljava/util/HashSet;"}, k = 1, mv = {2, 2, 0})
public final class LegacyYouTubePlayerView extends SixteenByNineFrameLayout implements LifecycleObserver {
    boolean ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final WebViewYouTubePlayer WakelockPlusApiCompanion;
    final DefaultPlayerUiController FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final FullScreenHelper IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final PlaybackResumer WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final NetworkListener Messages_gKt;
    final HashSet<YouTubePlayerCallback> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Function0<Unit> IsEnabledMessage;
    boolean isYouTubePlayerReady;

    public LegacyYouTubePlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        WebViewYouTubePlayer webViewYouTubePlayer = new WebViewYouTubePlayer(context, null, 0, 6, null);
        this.WakelockPlusApiCompanion = webViewYouTubePlayer;
        NetworkListener networkListener = new NetworkListener();
        this.Messages_gKt = networkListener;
        PlaybackResumer playbackResumer = new PlaybackResumer();
        this.WakelockPlusApi = playbackResumer;
        FullScreenHelper fullScreenHelper = new FullScreenHelper(this);
        this.IsEnabledMessageCompanion = fullScreenHelper;
        this.IsEnabledMessage = new Function0<Unit>() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.LegacyYouTubePlayerView$initialize$1
            public final void FlutterError() {
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                FlutterError();
                return Unit.INSTANCE;
            }
        };
        this.ToggleMessageCompanion = new HashSet<>();
        this.ColorUtils = true;
        addView(webViewYouTubePlayer, new FrameLayout.LayoutParams(-1, -1));
        DefaultPlayerUiController defaultPlayerUiController = new DefaultPlayerUiController(this, webViewYouTubePlayer);
        this.FlutterError = defaultPlayerUiController;
        fullScreenHelper.IsEnabledMessageCompanion.add(defaultPlayerUiController);
        webViewYouTubePlayer.FlutterError.add(defaultPlayerUiController);
        webViewYouTubePlayer.FlutterError.add(playbackResumer);
        webViewYouTubePlayer.FlutterError.add(new AbstractYouTubePlayerListener() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.LegacyYouTubePlayerView.1
            @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener, com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
            public final void ColorUtils(YouTubePlayer p0, PlayerConstants.PlayerState p1) {
                if (p1 == PlayerConstants.PlayerState.PLAYING) {
                    LegacyYouTubePlayerView legacyYouTubePlayerView = LegacyYouTubePlayerView.this;
                    if (legacyYouTubePlayerView.ColorUtils || legacyYouTubePlayerView.WakelockPlusApiCompanion.getIsBackgroundPlaybackEnabled()) {
                        return;
                    }
                    p0.IsEnabledMessage();
                }
            }
        });
        webViewYouTubePlayer.FlutterError.add(new AbstractYouTubePlayerListener() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.LegacyYouTubePlayerView.2
            @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener, com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
            public final void ColorUtils(YouTubePlayer p0) {
                LegacyYouTubePlayerView.this.setYouTubePlayerReady$core_release(true);
                for (YouTubePlayerCallback youTubePlayerCallback : LegacyYouTubePlayerView.this.ToggleMessageCompanion) {
                }
                LegacyYouTubePlayerView.this.ToggleMessageCompanion.clear();
                p0.ColorUtilsCompanion(this);
            }
        });
        networkListener.IsEnabledMessage = new Function0<Unit>() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.LegacyYouTubePlayerView.3
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                ColorUtilsCompanion();
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion() {
                if (!LegacyYouTubePlayerView.this.getIsYouTubePlayerReady()) {
                    LegacyYouTubePlayerView.this.IsEnabledMessage.invoke();
                    return;
                }
                PlaybackResumer playbackResumer2 = LegacyYouTubePlayerView.this.WakelockPlusApi;
                WebViewYouTubePlayer webViewYouTubePlayer2 = LegacyYouTubePlayerView.this.WakelockPlusApiCompanion;
                String str = playbackResumer2.IsEnabledMessage;
                if (str != null) {
                    if (playbackResumer2.ColorUtils && playbackResumer2.FlutterError == PlayerConstants.PlayerError.HTML_5_PLAYER) {
                        YouTubePlayerUtils.IsEnabledMessage(webViewYouTubePlayer2, playbackResumer2.IsEnabledMessageCompanion, str, playbackResumer2.ColorUtilsCompanion);
                    } else if (!playbackResumer2.ColorUtils && playbackResumer2.FlutterError == PlayerConstants.PlayerError.HTML_5_PLAYER) {
                        webViewYouTubePlayer2.ColorUtilsCompanion(str, playbackResumer2.ColorUtilsCompanion);
                    }
                }
                playbackResumer2.FlutterError = null;
            }

            {
                super(0);
            }
        };
    }

    public LegacyYouTubePlayerView(Context context) {
        this(context, null, 0);
    }

    public LegacyYouTubePlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void ColorUtils(final YouTubePlayerListener p0, boolean p1, final IFramePlayerOptions p2) {
        if (this.isYouTubePlayerReady) {
            throw new IllegalStateException("This YouTubePlayerView has already been initialized.");
        }
        if (p1) {
            getContext().registerReceiver(this.Messages_gKt, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.LegacyYouTubePlayerView$initialize$2
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() throws JSONException {
                FlutterError();
                return Unit.INSTANCE;
            }

            public final void FlutterError() throws JSONException {
                WebViewYouTubePlayer webViewYouTubePlayer = this.ColorUtils.WakelockPlusApiCompanion;
                Function1<YouTubePlayer, Unit> function1 = new Function1<YouTubePlayer, Unit>() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.LegacyYouTubePlayerView$initialize$2.1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(YouTubePlayer youTubePlayer) {
                        FlutterError(youTubePlayer);
                        return Unit.INSTANCE;
                    }

                    public final void FlutterError(YouTubePlayer youTubePlayer) {
                        youTubePlayer.IsEnabledMessage(p0);
                    }

                    {
                        super(1);
                    }
                };
                IFramePlayerOptions iFramePlayerOptionsIsEnabledMessageCompanion = p2;
                webViewYouTubePlayer.ColorUtils = function1;
                if (iFramePlayerOptionsIsEnabledMessageCompanion == null) {
                    IFramePlayerOptions.Companion companion = IFramePlayerOptions.INSTANCE;
                    iFramePlayerOptionsIsEnabledMessageCompanion = IFramePlayerOptions.Companion.IsEnabledMessageCompanion();
                }
                WebSettings settings = webViewYouTubePlayer.getSettings();
                Intrinsics.checkExpressionValueIsNotNull(settings, "");
                settings.setJavaScriptEnabled(true);
                WebSettings settings2 = webViewYouTubePlayer.getSettings();
                Intrinsics.checkExpressionValueIsNotNull(settings2, "");
                settings2.setMediaPlaybackRequiresUserGesture(false);
                WebSettings settings3 = webViewYouTubePlayer.getSettings();
                Intrinsics.checkExpressionValueIsNotNull(settings3, "");
                settings3.setCacheMode(2);
                webViewYouTubePlayer.addJavascriptInterface(new YouTubePlayerBridge(webViewYouTubePlayer), "YouTubePlayerBridge");
                Utils utils = Utils.INSTANCE;
                InputStream inputStreamOpenRawResource = webViewYouTubePlayer.getResources().openRawResource(R.raw.IsEnabledMessageCompanion);
                Intrinsics.checkExpressionValueIsNotNull(inputStreamOpenRawResource, "");
                String strReplace$default = StringsKt.replace$default(Utils.IsEnabledMessage(inputStreamOpenRawResource), "<<injectedPlayerVars>>", iFramePlayerOptionsIsEnabledMessageCompanion.toString(), false, 4, (Object) null);
                String string = iFramePlayerOptionsIsEnabledMessageCompanion.FlutterError.getString("origin");
                Intrinsics.checkExpressionValueIsNotNull(string, "");
                webViewYouTubePlayer.loadDataWithBaseURL(string, strReplace$default, "text/html", "utf-8", null);
                webViewYouTubePlayer.setWebChromeClient(new WebChromeClient() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.WebViewYouTubePlayer$initWebView$1
                    @Override // android.webkit.WebChromeClient
                    public final Bitmap getDefaultVideoPoster() {
                        Bitmap defaultVideoPoster = super.getDefaultVideoPoster();
                        return defaultVideoPoster == null ? Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565) : defaultVideoPoster;
                    }
                });
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        };
        this.IsEnabledMessage = function0;
        if (p1) {
            return;
        }
        function0.invoke();
    }

    public final void ColorUtilsCompanion(YouTubePlayerListener p0, boolean p1) {
        IFramePlayerOptions iFramePlayerOptions = new IFramePlayerOptions(new IFramePlayerOptions.Builder().FlutterError().ColorUtilsCompanion, null);
        FlutterError(R.layout.IsEnabledMessageCompanion);
        ColorUtils(p0, p1, iFramePlayerOptions);
    }

    public final View FlutterError(int p0) {
        removeViews(1, getChildCount() - 1);
        if (!this.ColorUtilsCompanion) {
            WebViewYouTubePlayer webViewYouTubePlayer = this.WakelockPlusApiCompanion;
            webViewYouTubePlayer.FlutterError.remove(this.FlutterError);
            FullScreenHelper fullScreenHelper = this.IsEnabledMessageCompanion;
            fullScreenHelper.IsEnabledMessageCompanion.remove(this.FlutterError);
        }
        this.ColorUtilsCompanion = true;
        View viewInflate = View.inflate(getContext(), p0, this);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "");
        return viewInflate;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void release() {
        removeView(this.WakelockPlusApiCompanion);
        this.WakelockPlusApiCompanion.removeAllViews();
        this.WakelockPlusApiCompanion.destroy();
        try {
            getContext().unregisterReceiver(this.Messages_gKt);
        } catch (Exception unused) {
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop$core_release() {
        WebViewYouTubePlayer webViewYouTubePlayer = this.WakelockPlusApiCompanion;
        webViewYouTubePlayer.ColorUtilsCompanion.post(new WebViewYouTubePlayer$pause$1(webViewYouTubePlayer));
        this.WakelockPlusApi.IsEnabledMessageCompanion = false;
        this.ColorUtils = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume$core_release() {
        this.WakelockPlusApi.IsEnabledMessageCompanion = true;
        this.ColorUtils = true;
    }

    public final void setYouTubePlayerReady$core_release(boolean z) {
        this.isYouTubePlayerReady = z;
    }

    /* JADX INFO: renamed from: isYouTubePlayerReady$core_release, reason: from getter */
    public final boolean getIsYouTubePlayerReady() {
        return this.isYouTubePlayerReady;
    }
}
