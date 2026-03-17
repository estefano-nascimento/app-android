package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import com.pierfrancescosoffritti.androidyoutubeplayer.R;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerCallback;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerFullScreenListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.options.IFramePlayerOptions;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.FullScreenHelper;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.YouTubePlayerUtils;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.PlayerUiController;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\n¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b(\u0010)J\u001d\u0010(\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u000f¢\u0006\u0004\b(\u0010+J'\u0010(\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b(\u0010.J\u001d\u0010/\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u000f¢\u0006\u0004\b/\u0010+J\r\u00100\u001a\u00020\u000f¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0017H\u0003¢\u0006\u0004\b2\u0010\u001bJ\u000f\u00103\u001a\u00020\u0017H\u0003¢\u0006\u0004\b3\u0010\u001bJ\u000f\u00104\u001a\u00020\u0017H\u0007¢\u0006\u0004\b4\u0010\u001bJ\u0015\u00105\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b5\u0010\u0011J\u0015\u00106\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b6\u0010\u0015J\r\u00107\u001a\u00020\u0017¢\u0006\u0004\b7\u0010\u001bR\"\u00108\u001a\u00020\u000f8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u00101\"\u0004\b;\u0010\u0019R\u0014\u0010=\u001a\u00020<8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b@\u0010A"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/YouTubePlayerView;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/SixteenByNineFrameLayout;", "Landroidx/lifecycle/LifecycleObserver;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerFullScreenListener;", "fullScreenListener", "", "addFullScreenListener", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerFullScreenListener;)Z", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerListener;", "youTubePlayerListener", "addYouTubePlayerListener", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerListener;)Z", "enable", "", "enableBackgroundPlayback", "(Z)V", "enterFullScreen", "()V", "exitFullScreen", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/PlayerUiController;", "getPlayerUiController", "()Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/PlayerUiController;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerCallback;", "youTubePlayerCallback", "getYouTubePlayerWhenReady", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerCallback;)V", "layoutId", "Landroid/view/View;", "inflateCustomPlayerUi", "(I)Landroid/view/View;", "initialize", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerListener;)V", "handleNetworkEvents", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerListener;Z)V", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/options/IFramePlayerOptions;", "playerOptions", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerListener;ZLcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/options/IFramePlayerOptions;)V", "initializeWithWebUi", "isFullScreen", "()Z", "onResume", "onStop", "release", "removeFullScreenListener", "removeYouTubePlayerListener", "toggleFullScreen", "enableAutomaticInitialization", "Z", "getEnableAutomaticInitialization", "setEnableAutomaticInitialization", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/utils/FullScreenHelper;", "FlutterError", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/utils/FullScreenHelper;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/LegacyYouTubePlayerView;", "ColorUtils", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/LegacyYouTubePlayerView;"}, k = 1, mv = {2, 2, 0})
public final class YouTubePlayerView extends SixteenByNineFrameLayout implements LifecycleObserver {
    private final LegacyYouTubePlayerView ColorUtils;
    private final FullScreenHelper FlutterError;
    private boolean enableAutomaticInitialization;

    public /* synthetic */ YouTubePlayerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public YouTubePlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LegacyYouTubePlayerView legacyYouTubePlayerView = new LegacyYouTubePlayerView(context);
        this.ColorUtils = legacyYouTubePlayerView;
        this.FlutterError = new FullScreenHelper(this);
        addView(legacyYouTubePlayerView, new FrameLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.INotificationSideChannel, 0, 0);
        this.enableAutomaticInitialization = typedArrayObtainStyledAttributes.getBoolean(R.styleable.INotificationSideChannel_Parcel, true);
        final boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ITrustedWebActivityServiceStub, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.RemoteActionCompatParcelizer, true);
        final String string = typedArrayObtainStyledAttributes.getString(R.styleable.AudioAttributesCompatParcelizer);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.write, false);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.INotificationSideChannelStubProxy, false);
        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AudioAttributesImplApi21Parcelizer, true);
        boolean z6 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.INotificationSideChannelStub, true);
        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AudioAttributesImplApi26Parcelizer, true);
        boolean z8 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.IconCompatParcelizer, true);
        boolean z9 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.read, true);
        typedArrayObtainStyledAttributes.recycle();
        if (!this.enableAutomaticInitialization && z3) {
            throw new IllegalStateException("YouTubePlayerView: 'enableAutomaticInitialization' is false and 'useWebUi' is set to true. This is not possible, if you want to manually initialize YouTubePlayerView and use the web ui, you should manually initialize the YouTubePlayerView using 'initializeWithWebUi'");
        }
        if (string == null && z) {
            throw new IllegalStateException("YouTubePlayerView: videoId is not set but autoPlay is set to true. This combination is not possible.");
        }
        if (!z3) {
            if (!legacyYouTubePlayerView.ColorUtilsCompanion) {
                legacyYouTubePlayerView.FlutterError.ColorUtilsCompanion(z4).WakelockPlusApi(z5).ColorUtils(z6).IsEnabledMessage(z7).IsEnabledMessageCompanion(z8).FlutterError(z9);
            } else {
                throw new RuntimeException("You have inflated a custom player Ui. You must manage it with your own controller.");
            }
        }
        AbstractYouTubePlayerListener abstractYouTubePlayerListener = new AbstractYouTubePlayerListener() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView$youTubePlayerListener$1
            @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener, com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
            public final void ColorUtils(YouTubePlayer p0) {
                if (string != null) {
                    YouTubePlayerUtils.IsEnabledMessage(p0, this.FlutterError.ColorUtils.ColorUtils && z, string, 0.0f);
                }
                p0.ColorUtilsCompanion(this);
            }
        };
        if (this.enableAutomaticInitialization) {
            if (z3) {
                legacyYouTubePlayerView.ColorUtilsCompanion(abstractYouTubePlayerListener, z2);
            } else {
                legacyYouTubePlayerView.ColorUtils(abstractYouTubePlayerListener, z2, null);
            }
        }
        legacyYouTubePlayerView.IsEnabledMessageCompanion.IsEnabledMessageCompanion.add(new YouTubePlayerFullScreenListener() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView.1
            @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerFullScreenListener
            public final void FlutterError() {
                YouTubePlayerView.this.FlutterError.IsEnabledMessageCompanion();
            }

            @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerFullScreenListener
            public final void IsEnabledMessageCompanion() {
                YouTubePlayerView.this.FlutterError.ColorUtils();
            }
        });
    }

    public YouTubePlayerView(Context context) {
        this(context, null, 0);
    }

    public YouTubePlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public /* synthetic */ YouTubePlayerView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void initialize(YouTubePlayerListener youTubePlayerListener, boolean handleNetworkEvents, IFramePlayerOptions playerOptions) {
        if (this.enableAutomaticInitialization) {
            throw new IllegalStateException("YouTubePlayerView: If you want to initialize this view manually, you need to set 'enableAutomaticInitialization' to false");
        }
        this.ColorUtils.ColorUtils(youTubePlayerListener, handleNetworkEvents, playerOptions);
    }

    public final void initialize(YouTubePlayerListener youTubePlayerListener, boolean handleNetworkEvents) {
        if (this.enableAutomaticInitialization) {
            throw new IllegalStateException("YouTubePlayerView: If you want to initialize this view manually, you need to set 'enableAutomaticInitialization' to false");
        }
        this.ColorUtils.ColorUtils(youTubePlayerListener, handleNetworkEvents, null);
    }

    public final void initializeWithWebUi(YouTubePlayerListener youTubePlayerListener, boolean handleNetworkEvents) {
        if (this.enableAutomaticInitialization) {
            throw new IllegalStateException("YouTubePlayerView: If you want to initialize this view manually, you need to set 'enableAutomaticInitialization' to false");
        }
        this.ColorUtils.ColorUtilsCompanion(youTubePlayerListener, handleNetworkEvents);
    }

    public final void getYouTubePlayerWhenReady(YouTubePlayerCallback youTubePlayerCallback) {
        LegacyYouTubePlayerView legacyYouTubePlayerView = this.ColorUtils;
        if (legacyYouTubePlayerView.isYouTubePlayerReady) {
            WebViewYouTubePlayer webViewYouTubePlayer = legacyYouTubePlayerView.WakelockPlusApiCompanion;
        } else {
            legacyYouTubePlayerView.ToggleMessageCompanion.add(youTubePlayerCallback);
        }
    }

    public final View inflateCustomPlayerUi(int layoutId) {
        return this.ColorUtils.FlutterError(layoutId);
    }

    public final PlayerUiController getPlayerUiController() {
        LegacyYouTubePlayerView legacyYouTubePlayerView = this.ColorUtils;
        if (legacyYouTubePlayerView.ColorUtilsCompanion) {
            throw new RuntimeException("You have inflated a custom player Ui. You must manage it with your own controller.");
        }
        return legacyYouTubePlayerView.FlutterError;
    }

    public final void enableBackgroundPlayback(boolean enable) {
        this.ColorUtils.WakelockPlusApiCompanion.setBackgroundPlaybackEnabled$core_release(enable);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void release() {
        this.ColorUtils.release();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        this.ColorUtils.onResume$core_release();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onStop() {
        this.ColorUtils.onStop$core_release();
    }

    public final void enterFullScreen() {
        this.ColorUtils.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
    }

    public final void exitFullScreen() {
        this.ColorUtils.IsEnabledMessageCompanion.ColorUtils();
    }

    public final void toggleFullScreen() {
        FullScreenHelper fullScreenHelper = this.ColorUtils.IsEnabledMessageCompanion;
        if (fullScreenHelper.ColorUtilsCompanion) {
            fullScreenHelper.ColorUtils();
        } else {
            fullScreenHelper.IsEnabledMessageCompanion();
        }
    }

    public final boolean addFullScreenListener(YouTubePlayerFullScreenListener fullScreenListener) {
        return this.FlutterError.IsEnabledMessageCompanion.add(fullScreenListener);
    }

    public final boolean removeFullScreenListener(YouTubePlayerFullScreenListener fullScreenListener) {
        return this.FlutterError.IsEnabledMessageCompanion.remove(fullScreenListener);
    }

    public final boolean addYouTubePlayerListener(YouTubePlayerListener youTubePlayerListener) {
        return this.ColorUtils.WakelockPlusApiCompanion.FlutterError.add(youTubePlayerListener);
    }

    public final void initialize(YouTubePlayerListener youTubePlayerListener) {
        if (this.enableAutomaticInitialization) {
            throw new IllegalStateException("YouTubePlayerView: If you want to initialize this view manually, you need to set 'enableAutomaticInitialization' to false");
        }
        this.ColorUtils.ColorUtils(youTubePlayerListener, true, null);
    }

    public final boolean isFullScreen() {
        return this.FlutterError.ColorUtilsCompanion;
    }

    public final boolean removeYouTubePlayerListener(YouTubePlayerListener youTubePlayerListener) {
        return this.ColorUtils.WakelockPlusApiCompanion.FlutterError.remove(youTubePlayerListener);
    }

    public final void setEnableAutomaticInitialization(boolean z) {
        this.enableAutomaticInitialization = z;
    }

    public final boolean getEnableAutomaticInitialization() {
        return this.enableAutomaticInitialization;
    }
}
