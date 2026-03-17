package com.pierfrancescosoffritti.androidyoutubeplayer.core.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.callback.Callback;
import com.pierfrancescosoffritti.androidyoutubeplayer.R;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerFullScreenListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.FullScreenHelper;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.LegacyYouTubePlayerView;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.menu.YouTubePlayerMenu;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.menu.defaultMenu.DefaultYouTubePlayerMenu;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.utils.FadeViewHelper;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.views.YouTubePlayerSeekBar;
import com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.views.YouTubePlayerSeekBarListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\f\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\f\u0010\u0010J\u001f\u0010\f\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\f\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0013\u0010\u0016J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u001cJ\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u0010J\u0017\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\rJ\u0017\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\rJ\u0017\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\rR\u0014\u0010\u0018\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR\u0014\u0010\u0013\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u0014\u0010\u001a\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u0014\u0010\u001b\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010#R\u0014\u0010\f\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u0014\u0010&\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010!R\u0016\u0010'\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010)\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0016\u0010*\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\u0016\u0010\u001d\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010,\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010!R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00101R\u0014\u00100\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u001fR\u0014\u00105\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010!R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010-R\u0014\u00107\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010!R\u0014\u00104\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010=\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/DefaultPlayerUiController;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/PlayerUiController;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerListener;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/listeners/YouTubePlayerFullScreenListener;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/views/YouTubePlayerSeekBarListener;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/LegacyYouTubePlayerView;", "p0", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayer;", "p1", "<init>", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/LegacyYouTubePlayerView;Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayer;)V", "", "ColorUtilsCompanion", "(Z)Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/PlayerUiController;", "", "", "(F)V", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/PlayerConstants$PlayerError;", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/PlayerConstants$PlayerError;)V", "ColorUtils", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayer;)V", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/PlayerConstants$PlayerState;", "(Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayer;Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/PlayerConstants$PlayerState;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "IsEnabledMessage", "FlutterError", "()V", "WakelockPlusApi", "Landroid/view/View;", "Landroid/view/View;", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/utils/FadeViewHelper;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/utils/FadeViewHelper;", "WakelockPlusApiCompanion", "ToggleMessage", "Z", "ToggleMessageCompanion", "Messages_gKt", "Landroid/widget/TextView;", "WakelockPlusApiCompanioncodec2", "Landroid/widget/TextView;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroid/view/View$OnClickListener;", "ArtificialStackFrames", "Landroid/view/View$OnClickListener;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "CoroutineDebuggingKt", "_BOUNDARY", "Landroid/widget/ProgressBar;", "ICustomTabsCallbackDefault", "Landroid/widget/ProgressBar;", "ICustomTabsCallback", "_CREATION", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/YouTubePlayer;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/menu/YouTubePlayerMenu;", "ICustomTabsCallbackStubProxy", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/menu/YouTubePlayerMenu;", "ICustomTabsCallback_Parcel", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/views/LegacyYouTubePlayerView;", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/views/YouTubePlayerSeekBar;", "ICustomTabsCallbackStub", "Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/views/YouTubePlayerSeekBar;"}, k = 1, mv = {2, 2, 0})
public final class DefaultPlayerUiController implements PlayerUiController, YouTubePlayerListener, YouTubePlayerFullScreenListener, YouTubePlayerSeekBarListener {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private View.OnClickListener WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LinearLayout FlutterError;
    private final FadeViewHelper ColorUtilsCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final ImageView _BOUNDARY;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final View IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final TextView _CREATION;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final ProgressBar ICustomTabsCallback;
    private final YouTubePlayerSeekBar ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private YouTubePlayerMenu ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final LegacyYouTubePlayerView ICustomTabsCallbackStubProxy;
    private final ImageView IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ImageView ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private boolean WakelockPlusApi;
    private boolean ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private boolean Messages_gKt = true;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final View ArtificialStackFrames;
    private final ImageView WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private View.OnClickListener WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final ImageView WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final TextView WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final ImageView ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final YouTubePlayer CoroutineDebuggingKt;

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

    public DefaultPlayerUiController(LegacyYouTubePlayerView legacyYouTubePlayerView, YouTubePlayer youTubePlayer) {
        this.ICustomTabsCallbackStubProxy = legacyYouTubePlayerView;
        this.CoroutineDebuggingKt = youTubePlayer;
        View viewInflate = View.inflate(legacyYouTubePlayerView.getContext(), R.layout.ColorUtils, legacyYouTubePlayerView);
        Context context = legacyYouTubePlayerView.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "");
        this.ICustomTabsCallback_Parcel = new DefaultYouTubePlayerMenu(context);
        View viewFindViewById = viewInflate.findViewById(R.id.Messages_gKt);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "");
        this.ArtificialStackFrames = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.IsEnabledMessage);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "");
        this.IsEnabledMessageCompanion = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.ColorUtilsCompanion);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "");
        this.FlutterError = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.ArtificialStackFrames);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "");
        this._CREATION = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.ToggleMessage);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById5, "");
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.WakelockPlusApiCompanion);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById6, "");
        this.ICustomTabsCallback = (ProgressBar) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.ToggleMessageCompanion);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById7, "");
        ImageView imageView = (ImageView) viewFindViewById7;
        this.WakelockPlusApiCompanioncodec2 = imageView;
        View viewFindViewById8 = viewInflate.findViewById(R.id.WakelockPlusApi);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById8, "");
        ImageView imageView2 = (ImageView) viewFindViewById8;
        this._BOUNDARY = imageView2;
        View viewFindViewById9 = viewInflate.findViewById(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById9, "");
        this.ICustomTabsCallbackDefault = (ImageView) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R.id.ColorUtils);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById10, "");
        ImageView imageView3 = (ImageView) viewFindViewById10;
        this.WakelockPlusApiCompanion = imageView3;
        View viewFindViewById11 = viewInflate.findViewById(R.id.FlutterError);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById11, "");
        this.ColorUtils = (ImageView) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R.id.IsEnabledMessageCompanion);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById12, "");
        this.IsEnabledMessage = (ImageView) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R.id.WakelockPlusApiCodec);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById13, "");
        YouTubePlayerSeekBar youTubePlayerSeekBar = (YouTubePlayerSeekBar) viewFindViewById13;
        this.ICustomTabsCallbackStub = youTubePlayerSeekBar;
        FadeViewHelper fadeViewHelper = new FadeViewHelper(viewFindViewById2);
        this.ColorUtilsCompanion = fadeViewHelper;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new View.OnClickListener() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.DefaultPlayerUiController.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Callback.onClick_enter(view);
                try {
                    FullScreenHelper fullScreenHelper = DefaultPlayerUiController.this.ICustomTabsCallbackStubProxy.IsEnabledMessageCompanion;
                    if (fullScreenHelper.ColorUtilsCompanion) {
                        fullScreenHelper.ColorUtils();
                    } else {
                        fullScreenHelper.IsEnabledMessageCompanion();
                    }
                } finally {
                    Callback.onClick_exit();
                }
            }
        };
        this.WakelockPlusApiCodec = new View.OnClickListener() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.DefaultPlayerUiController.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Callback.onClick_enter(view);
                try {
                    DefaultPlayerUiController.this.ICustomTabsCallback_Parcel.FlutterError(DefaultPlayerUiController.this.WakelockPlusApiCompanioncodec2);
                } finally {
                    Callback.onClick_exit();
                }
            }
        };
        youTubePlayer.IsEnabledMessage(youTubePlayerSeekBar);
        youTubePlayer.IsEnabledMessage(fadeViewHelper);
        youTubePlayerSeekBar.setYoutubePlayerSeekBarListener(this);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.DefaultPlayerUiController$initClickListeners$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Callback.onClick_enter(view);
                try {
                    FadeViewHelper fadeViewHelper2 = this.IsEnabledMessageCompanion.ColorUtilsCompanion;
                    fadeViewHelper2.IsEnabledMessageCompanion(fadeViewHelper2.ToggleMessage ? 0.0f : 1.0f);
                } finally {
                    Callback.onClick_exit();
                }
            }
        });
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.DefaultPlayerUiController$initClickListeners$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Callback.onClick_enter(view);
                try {
                    DefaultPlayerUiController.ToggleMessageCompanion(this.IsEnabledMessageCompanion);
                } finally {
                    Callback.onClick_exit();
                }
            }
        });
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.DefaultPlayerUiController$initClickListeners$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Callback.onClick_enter(view);
                try {
                    this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0.onClick(this.ColorUtilsCompanion.WakelockPlusApiCompanion);
                } finally {
                    Callback.onClick_exit();
                }
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.DefaultPlayerUiController$initClickListeners$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Callback.onClick_enter(view);
                try {
                    this.FlutterError.WakelockPlusApiCodec.onClick(this.FlutterError.WakelockPlusApiCompanioncodec2);
                } finally {
                    Callback.onClick_exit();
                }
            }
        });
    }

    public static final /* synthetic */ void ToggleMessageCompanion(DefaultPlayerUiController defaultPlayerUiController) {
        if (defaultPlayerUiController.WakelockPlusApi) {
            defaultPlayerUiController.CoroutineDebuggingKt.IsEnabledMessage();
        } else {
            defaultPlayerUiController.CoroutineDebuggingKt.FlutterError();
        }
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.PlayerUiController
    public final PlayerUiController ColorUtilsCompanion(boolean p0) {
        this.ICustomTabsCallbackStub.setVisibility(p0 ? 4 : 0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.setVisibility(p0 ? 0 : 8);
        return this;
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.PlayerUiController
    public final PlayerUiController WakelockPlusApi(boolean p0) {
        this.ICustomTabsCallbackDefault.setVisibility(p0 ? 0 : 8);
        return this;
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.PlayerUiController
    public final PlayerUiController ColorUtils(boolean p0) {
        this.WakelockPlusApiCompanion.setVisibility(p0 ? 0 : 8);
        return this;
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerFullScreenListener
    public final void FlutterError() {
        this.WakelockPlusApiCompanion.setImageResource(R.drawable.FlutterError);
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerFullScreenListener
    public final void IsEnabledMessageCompanion() {
        this.WakelockPlusApiCompanion.setImageResource(R.drawable.IsEnabledMessageCompanion);
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.views.YouTubePlayerSeekBarListener
    public final void FlutterError(float p0) {
        this.CoroutineDebuggingKt.FlutterError(p0);
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
    public final void IsEnabledMessageCompanion(final String str) {
        this.ICustomTabsCallbackDefault.setOnClickListener(new View.OnClickListener() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.DefaultPlayerUiController$onVideoId$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Callback.onClick_enter(view);
                try {
                    StringBuilder sb = new StringBuilder("http://www.youtube.com/watch?v=");
                    sb.append(str);
                    sb.append("#t=");
                    sb.append(this.IsEnabledMessageCompanion.ICustomTabsCallbackStub.ColorUtils.getProgress());
                    try {
                        this.IsEnabledMessageCompanion.ICustomTabsCallbackDefault.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(sb.toString())));
                    } catch (Exception e) {
                        e.getMessage();
                    }
                } finally {
                    Callback.onClick_exit();
                }
            }
        });
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.YouTubePlayerListener
    public final void ColorUtils(YouTubePlayer p0, PlayerConstants.PlayerState p1) {
        int i = WhenMappings.$EnumSwitchMapping$0[p1.ordinal()];
        if (i == 1 || i == 2) {
            this.WakelockPlusApi = false;
        } else if (i == 3) {
            this.WakelockPlusApi = true;
        }
        this._BOUNDARY.setImageResource(this.WakelockPlusApi ^ true ? R.drawable.IsEnabledMessage : R.drawable.ColorUtilsCompanion);
        if (p1 == PlayerConstants.PlayerState.PLAYING || p1 == PlayerConstants.PlayerState.PAUSED || p1 == PlayerConstants.PlayerState.VIDEO_CUED) {
            View view = this.ArtificialStackFrames;
            view.setBackgroundColor(ContextCompat.getColor(view.getContext(), android.R.color.transparent));
            this.ICustomTabsCallback.setVisibility(8);
            if (this.Messages_gKt) {
                this._BOUNDARY.setVisibility(0);
            }
            if (this.ToggleMessage) {
                this.ColorUtils.setVisibility(0);
            }
            if (this.ToggleMessageCompanion) {
                this.IsEnabledMessage.setVisibility(0);
            }
            this._BOUNDARY.setImageResource(p1 == PlayerConstants.PlayerState.PLAYING ? R.drawable.IsEnabledMessage : R.drawable.ColorUtilsCompanion);
            return;
        }
        this._BOUNDARY.setImageResource(R.drawable.ColorUtilsCompanion);
        if (p1 == PlayerConstants.PlayerState.BUFFERING) {
            this.ICustomTabsCallback.setVisibility(0);
            View view2 = this.ArtificialStackFrames;
            view2.setBackgroundColor(ContextCompat.getColor(view2.getContext(), android.R.color.transparent));
            if (this.Messages_gKt) {
                this._BOUNDARY.setVisibility(4);
            }
            this.ColorUtils.setVisibility(8);
            this.IsEnabledMessage.setVisibility(8);
        }
        if (p1 == PlayerConstants.PlayerState.UNSTARTED) {
            this.ICustomTabsCallback.setVisibility(8);
            if (this.Messages_gKt) {
                this._BOUNDARY.setVisibility(0);
            }
        }
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.PlayerUiController
    public final PlayerUiController IsEnabledMessage(boolean p0) {
        this.ICustomTabsCallbackStub.IsEnabledMessage.setVisibility(p0 ? 0 : 8);
        return this;
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.PlayerUiController
    public final PlayerUiController IsEnabledMessageCompanion(boolean p0) {
        this.ICustomTabsCallbackStub.ToggleMessageCompanion.setVisibility(p0 ? 0 : 8);
        return this;
    }

    @Override // com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.PlayerUiController
    public final PlayerUiController FlutterError(boolean p0) {
        this.ICustomTabsCallbackStub.ColorUtils.setVisibility(p0 ? 0 : 4);
        return this;
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {2, 2, 0})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlayerConstants.PlayerState.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[PlayerConstants.PlayerState.ENDED.ordinal()] = 1;
            iArr[PlayerConstants.PlayerState.PAUSED.ordinal()] = 2;
            iArr[PlayerConstants.PlayerState.PLAYING.ordinal()] = 3;
        }
    }
}
