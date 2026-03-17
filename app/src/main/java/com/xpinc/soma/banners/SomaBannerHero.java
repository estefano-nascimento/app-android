package com.xpinc.soma.banners;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.xpinc.soma.banners.databinding.SomaBannerHeroBinding;
import com.xpinc.soma.banners.databinding.SomaBannerHeroErrorBinding;
import com.xpinc.soma.banners.databinding.SomaBannerHeroSkeletonBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b/\u0018\u0000 }2\u00020\u00012\u00020\u0002:\u0001}B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b*\u0010&R\u0018\u0010-\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b,\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b.\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b'\u0010&R\u0016\u0010\"\u001a\u00020/8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b+\u00100R\u0018\u0010.\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b-\u0010&R\u0018\u00101\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b)\u0010&R\"\u00103\u001a\u0002028\u0017@\u0017X\u0097.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u0010;\u001a\u0002092\u0006\u0010:\u001a\u0002098\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R*\u0010A\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR.\u0010H\u001a\u0004\u0018\u00010G2\b\u0010:\u001a\u0004\u0018\u00010G8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR.\u0010O\u001a\u0004\u0018\u00010N2\b\u0010:\u001a\u0004\u0018\u00010N8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR.\u0010U\u001a\u0004\u0018\u00010!2\b\u0010:\u001a\u0004\u0018\u00010!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010#\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR*\u0010Z\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u0010B\u001a\u0004\b[\u0010D\"\u0004\b\\\u0010FR*\u0010]\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b]\u0010B\u001a\u0004\b^\u0010D\"\u0004\b_\u0010FR*\u0010`\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010B\u001a\u0004\ba\u0010D\"\u0004\bb\u0010FR*\u0010c\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bc\u0010B\u001a\u0004\bd\u0010D\"\u0004\be\u0010FR*\u0010f\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bf\u0010B\u001a\u0004\bg\u0010D\"\u0004\bh\u0010FR*\u0010i\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bi\u0010B\u001a\u0004\bj\u0010D\"\u0004\bk\u0010FR.\u0010l\u001a\u0004\u0018\u00010!2\b\u0010:\u001a\u0004\u0018\u00010!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bl\u0010#\u001a\u0004\bm\u0010W\"\u0004\bn\u0010YR*\u0010o\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010B\u001a\u0004\bp\u0010D\"\u0004\bq\u0010FR*\u0010r\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\br\u0010B\u001a\u0004\bs\u0010D\"\u0004\bt\u0010FR*\u0010u\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bu\u0010B\u001a\u0004\bv\u0010D\"\u0004\bw\u0010FR*\u0010x\u001a\u00020/2\u0006\u0010:\u001a\u00020/8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bx\u00100\u001a\u0004\by\u0010z\"\u0004\b{\u0010|"}, d2 = {"Lcom/xpinc/soma/banners/SomaBannerHero;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/banners/databinding/SomaBannerHeroBinding;", "normalLayoutRes", "Lcom/xpinc/soma/banners/databinding/SomaBannerHeroBinding;", "getNormalLayoutRes", "()Lcom/xpinc/soma/banners/databinding/SomaBannerHeroBinding;", "setNormalLayoutRes", "(Lcom/xpinc/soma/banners/databinding/SomaBannerHeroBinding;)V", "Lcom/xpinc/soma/banners/databinding/SomaBannerHeroSkeletonBinding;", "skeletonLayoutRes", "Lcom/xpinc/soma/banners/databinding/SomaBannerHeroSkeletonBinding;", "getSkeletonLayoutRes", "()Lcom/xpinc/soma/banners/databinding/SomaBannerHeroSkeletonBinding;", "setSkeletonLayoutRes", "(Lcom/xpinc/soma/banners/databinding/SomaBannerHeroSkeletonBinding;)V", "Lcom/xpinc/soma/banners/databinding/SomaBannerHeroErrorBinding;", "errorLayoutRes", "Lcom/xpinc/soma/banners/databinding/SomaBannerHeroErrorBinding;", "getErrorLayoutRes", "()Lcom/xpinc/soma/banners/databinding/SomaBannerHeroErrorBinding;", "setErrorLayoutRes", "(Lcom/xpinc/soma/banners/databinding/SomaBannerHeroErrorBinding;)V", "", "Messages_gKt", "Ljava/lang/String;", "ColorUtils", "WakelockPlusApiCompanion", "Ljava/lang/Integer;", "IsEnabledMessage", "WakelockPlusApi", "FlutterError", "ToggleMessage", "ColorUtilsCompanion", "WakelockPlusApiCompanioncodec2", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "", "Z", "WakelockPlusApiCodec", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "imageResource", "I", "getImageResource", "()I", "setImageResource", "(I)V", "Landroid/graphics/drawable/Drawable;", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "imageBitmap", "Landroid/graphics/Bitmap;", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "title", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "titleResource", "getTitleResource", "setTitleResource", "titleColor", "getTitleColor", "setTitleColor", "titleAlignment", "getTitleAlignment", "setTitleAlignment", "titleMaxLines", "getTitleMaxLines", "setTitleMaxLines", "titleTextStyle", "getTitleTextStyle", "setTitleTextStyle", "titleStyle", "getTitleStyle", "setTitleStyle", "errorMessage", "getErrorMessage", "setErrorMessage", "errorMsgColor", "getErrorMsgColor", "setErrorMsgColor", "errorBackground", "getErrorBackground", "setErrorBackground", "errorMessageResource", "getErrorMessageResource", "setErrorMessageResource", "applyGradient", "getApplyGradient", "()Z", "setApplyGradient", "(Z)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBannerHero extends LinearLayout implements StateComponent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private String ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Integer WakelockPlusApiCodec;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Integer WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Integer WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private String ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private Integer ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Integer ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Integer FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Integer IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private Integer IsEnabledMessageCompanion;
    private boolean applyGradient;
    private StateComponent.State currentState;
    public View currentView;
    private int errorBackground;
    private SomaBannerHeroErrorBinding errorLayoutRes;
    private String errorMessage;
    private int errorMessageResource;
    private int errorMsgColor;
    private Bitmap imageBitmap;
    private Drawable imageDrawable;
    private int imageResource;
    private SomaBannerHeroBinding normalLayoutRes;
    private SomaBannerHeroSkeletonBinding skeletonLayoutRes;
    private String title;
    private int titleAlignment;
    private int titleColor;
    private int titleMaxLines;
    private int titleResource;
    private int titleStyle;
    private int titleTextStyle;

    public /* synthetic */ SomaBannerHero(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.FlutterError : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaBannerHero(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaBannerHero somaBannerHero = this;
        SomaBannerHeroBinding somaBannerHeroBindingColorUtilsCompanion = SomaBannerHeroBinding.ColorUtilsCompanion(LayoutInflater.from(context), somaBannerHero);
        Intrinsics.checkNotNullExpressionValue(somaBannerHeroBindingColorUtilsCompanion, "");
        this.normalLayoutRes = somaBannerHeroBindingColorUtilsCompanion;
        SomaBannerHeroSkeletonBinding somaBannerHeroSkeletonBindingColorUtils = SomaBannerHeroSkeletonBinding.ColorUtils(LayoutInflater.from(context), somaBannerHero);
        Intrinsics.checkNotNullExpressionValue(somaBannerHeroSkeletonBindingColorUtils, "");
        this.skeletonLayoutRes = somaBannerHeroSkeletonBindingColorUtils;
        SomaBannerHeroErrorBinding somaBannerHeroErrorBindingFlutterError = SomaBannerHeroErrorBinding.FlutterError(LayoutInflater.from(context), somaBannerHero);
        Intrinsics.checkNotNullExpressionValue(somaBannerHeroErrorBindingFlutterError, "");
        this.errorLayoutRes = somaBannerHeroErrorBindingFlutterError;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.titleMaxLines = 2;
        this.titleTextStyle = R.style.FlutterError;
        this.titleStyle = 1;
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaControllerCompatMediaControllerImpl, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompat1));
        this.ColorUtils = this.title;
        setTitleColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, 0));
        this.IsEnabledMessage = Integer.valueOf(this.titleColor);
        setTitleAlignment(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaSessionCompatMediaSessionImpl, 0));
        this.FlutterError = Integer.valueOf(this.titleAlignment);
        setTitleMaxLines(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaSessionCompatMediaSessionImplApi191, 2));
        this.ColorUtilsCompanion = Integer.valueOf(this.titleMaxLines);
        setTitleTextStyle(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompatMediaSessionImplApi18, R.style.FlutterError));
        this.IsEnabledMessageCompanion = Integer.valueOf(this.titleTextStyle);
        setTitleStyle(typedArrayObtainStyledAttributes.getInt(R.styleable.MediaSessionCompatMediaSessionImplApi181, 1));
        this.ToggleMessage = Integer.valueOf(this.titleStyle);
        setImageResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompat, 0));
        this.WakelockPlusApi = Integer.valueOf(this.imageResource);
        setApplyGradient(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MediaControllerCompatTransportControlsApi24, false));
        this.Messages_gKt = this.applyGradient;
        setErrorMessage(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatTransportControlsApi21));
        this.ToggleMessageCompanion = this.errorMessage;
        this.WakelockPlusApiCompanion = Integer.valueOf(this.errorMsgColor);
        setErrorBackground(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0));
        this.skeletonLayoutRes.FlutterError.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallback, 0));
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControlsApi29, 0.0f);
        this.normalLayoutRes.IsEnabledMessage.getLayoutParams().height = dimension;
        this.errorLayoutRes.IsEnabledMessageCompanion.getLayoutParams().height = dimension;
        this.skeletonLayoutRes.FlutterError.getLayoutParams().height = dimension;
        this.errorLayoutRes.IsEnabledMessageCompanion.setRadius(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatPlaybackInfo, 0.0f));
        ImageView imageView = this.errorLayoutRes.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(imageView, typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplBase, 0));
        this.errorLayoutRes.ColorUtils.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaControllerCompatMediaControllerImplApi29));
        this.errorLayoutRes.IsEnabledMessage.setTextAppearance(getContext(), typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatTransportControlsBase, 0));
        setErrorMsgColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi23, 0));
        ViewGroup.LayoutParams layoutParams = this.errorLayoutRes.ColorUtils.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).bottomMargin = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatTransportControls, 0.0f);
        this.normalLayoutRes.ColorUtils.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 0), typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatCallbackStubCompat, 0)}));
        ViewGroup.LayoutParams layoutParams2 = this.normalLayoutRes.FlutterError.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "");
        ((FrameLayout.LayoutParams) layoutParams2).setMarginStart((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi19, 0.0f));
        ViewGroup.LayoutParams layoutParams3 = this.normalLayoutRes.FlutterError.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "");
        ((FrameLayout.LayoutParams) layoutParams3).setMarginEnd((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi21, 0.0f));
        ViewGroup.LayoutParams layoutParams4 = this.normalLayoutRes.FlutterError.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "");
        ((FrameLayout.LayoutParams) layoutParams4).bottomMargin = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatCallbackCallbackHandler, 0.0f);
        this.WakelockPlusApiCodec = Integer.valueOf(this.errorBackground);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final View getCurrentView() {
        View view = this.currentView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void setImageResource(int i) {
        this.imageResource = i;
        FrameLayout frameLayout = this.normalLayoutRes.IsEnabledMessage;
        if (frameLayout != null) {
            frameLayout.setBackgroundResource(i);
        }
    }

    public final void setImageDrawable(Drawable drawable) {
        this.imageDrawable = drawable;
        FrameLayout frameLayout = this.normalLayoutRes.IsEnabledMessage;
        if (frameLayout != null) {
            frameLayout.setBackground(drawable);
        }
    }

    public final void setImageBitmap(Bitmap bitmap) {
        this.imageBitmap = bitmap;
        FrameLayout frameLayout = this.normalLayoutRes.IsEnabledMessage;
        if (frameLayout != null) {
            frameLayout.setBackground(new BitmapDrawable(getContext().getResources(), bitmap));
        }
    }

    public final void setTitle(String str) {
        this.title = str;
        SomaTextView somaTextView = this.normalLayoutRes.FlutterError;
        if (somaTextView != null) {
            somaTextView.setText(str);
        }
    }

    public final void setTitleResource(int i) {
        this.titleResource = i;
        SomaTextView somaTextView = this.normalLayoutRes.FlutterError;
        if (somaTextView != null) {
            somaTextView.setText(i);
        }
    }

    public final void setTitleColor(int i) {
        this.titleColor = i;
        SomaTextView somaTextView = this.normalLayoutRes.FlutterError;
        if (somaTextView != null) {
            somaTextView.setTextColor(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTitleAlignment(int r3) {
        /*
            r2 = this;
            r2.titleAlignment = r3
            com.xpinc.soma.banners.databinding.SomaBannerHeroBinding r3 = r2.normalLayoutRes
            com.xpinc.soma.typography.SomaTextView r3 = r3.FlutterError
            if (r3 == 0) goto L2a
            int r0 = r2.titleAlignment
            com.xpinc.soma.banners.TextPosition r1 = com.xpinc.soma.banners.TextPosition.IsEnabledMessageCompanion
            int r1 = r1.ordinal()
            if (r0 == r1) goto L26
            com.xpinc.soma.banners.TextPosition r1 = com.xpinc.soma.banners.TextPosition.FlutterError
            int r1 = r1.ordinal()
            if (r0 != r1) goto L1c
            r0 = 2
            goto L27
        L1c:
            com.xpinc.soma.banners.TextPosition r1 = com.xpinc.soma.banners.TextPosition.ColorUtils
            int r1 = r1.ordinal()
            if (r0 != r1) goto L26
            r0 = 3
            goto L27
        L26:
            r0 = 4
        L27:
            r3.setTextAlignment(r0)
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xpinc.soma.banners.SomaBannerHero.setTitleAlignment(int):void");
    }

    public final void setTitleMaxLines(int i) {
        this.titleMaxLines = i;
        SomaTextView somaTextView = this.normalLayoutRes.FlutterError;
        if (somaTextView != null) {
            somaTextView.setMaxLines(i);
        }
    }

    public final void setTitleTextStyle(int i) {
        this.titleTextStyle = i;
        SomaTextView somaTextView = this.normalLayoutRes.FlutterError;
        if (somaTextView != null) {
            somaTextView.setTextAppearance(somaTextView.getContext(), i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTitleStyle(int r3) {
        /*
            r2 = this;
            r2.titleStyle = r3
            com.xpinc.soma.banners.databinding.SomaBannerHeroBinding r0 = r2.normalLayoutRes
            com.xpinc.soma.typography.SomaTextView r0 = r0.FlutterError
            if (r0 == 0) goto L34
            com.xpinc.soma.banners.TextStyle r1 = com.xpinc.soma.banners.TextStyle.FlutterError
            int r1 = r1.ordinal()
            if (r3 != r1) goto L12
            r3 = 0
            goto L30
        L12:
            com.xpinc.soma.banners.TextStyle r1 = com.xpinc.soma.banners.TextStyle.IsEnabledMessage
            int r1 = r1.ordinal()
            if (r3 != r1) goto L1b
            goto L2f
        L1b:
            com.xpinc.soma.banners.TextStyle r1 = com.xpinc.soma.banners.TextStyle.ColorUtils
            int r1 = r1.ordinal()
            if (r3 != r1) goto L25
            r3 = 2
            goto L30
        L25:
            com.xpinc.soma.banners.TextStyle r1 = com.xpinc.soma.banners.TextStyle.IsEnabledMessageCompanion
            int r1 = r1.ordinal()
            if (r3 != r1) goto L2f
            r3 = 3
            goto L30
        L2f:
            r3 = 1
        L30:
            r1 = 0
            r0.setTypeface(r1, r3)
        L34:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xpinc.soma.banners.SomaBannerHero.setTitleStyle(int):void");
    }

    public final void setErrorMessage(String str) {
        this.errorMessage = str;
        this.ToggleMessageCompanion = str;
        SomaTextView somaTextView = this.errorLayoutRes.IsEnabledMessage;
        if (somaTextView != null) {
            somaTextView.setText(str);
        }
    }

    public final void setErrorMsgColor(int i) {
        this.errorMsgColor = i;
        this.WakelockPlusApiCompanion = Integer.valueOf(i);
        SomaTextView somaTextView = this.errorLayoutRes.IsEnabledMessage;
        if (somaTextView != null) {
            somaTextView.setTextColor(i);
        }
    }

    public final void setErrorBackground(int i) {
        this.errorBackground = i;
        CardView cardView = this.errorLayoutRes.IsEnabledMessageCompanion;
        if (cardView != null) {
            cardView.setCardBackgroundColor(i);
        }
    }

    public final void setErrorMessageResource(int i) {
        this.errorMessageResource = i;
        SomaTextView somaTextView = this.errorLayoutRes.IsEnabledMessage;
        if (somaTextView != null) {
            somaTextView.setText(i);
        }
    }

    public final void setApplyGradient(boolean z) {
        this.applyGradient = z;
        if (z) {
            View view = this.normalLayoutRes.ColorUtils;
            if (view != null) {
                ViewExtentionKt.FlutterError(view);
                return;
            }
            return;
        }
        View view2 = this.normalLayoutRes.ColorUtils;
        if (view2 != null) {
            ViewExtentionKt.IsEnabledMessageCompanion(view2);
        }
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        removeAllViews();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i == 1) {
            setCurrentView(this.normalLayoutRes.ColorUtilsCompanion);
            setTitle(this.ColorUtils);
            Integer num = this.IsEnabledMessage;
            setTitleColor(num != null ? num.intValue() : 0);
            Integer num2 = this.FlutterError;
            setTitleAlignment(num2 != null ? num2.intValue() : 0);
            Integer num3 = this.ColorUtilsCompanion;
            setTitleMaxLines(num3 != null ? num3.intValue() : 2);
            Integer num4 = this.IsEnabledMessageCompanion;
            setTitleTextStyle(num4 != null ? num4.intValue() : R.style.FlutterError);
            Integer num5 = this.ToggleMessage;
            setTitleStyle(num5 != null ? num5.intValue() : 1);
            Integer num6 = this.WakelockPlusApi;
            setImageResource(num6 != null ? num6.intValue() : 0);
            setApplyGradient(this.Messages_gKt);
        } else if (i == 2) {
            setCurrentView(this.skeletonLayoutRes.ColorUtilsCompanion);
        } else if (i == 3) {
            setCurrentView(this.errorLayoutRes.ColorUtilsCompanion);
            setErrorMessage(this.ToggleMessageCompanion);
            Integer num7 = this.WakelockPlusApiCompanion;
            setErrorMsgColor(num7 != null ? num7.intValue() : 0);
            Integer num8 = this.WakelockPlusApiCodec;
            setErrorBackground(num8 != null ? num8.intValue() : 0);
        } else {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        }
        addView(getCurrentView());
    }

    public final void setSkeletonLayoutRes(SomaBannerHeroSkeletonBinding somaBannerHeroSkeletonBinding) {
        Intrinsics.checkNotNullParameter(somaBannerHeroSkeletonBinding, "");
        this.skeletonLayoutRes = somaBannerHeroSkeletonBinding;
    }

    public final void setNormalLayoutRes(SomaBannerHeroBinding somaBannerHeroBinding) {
        Intrinsics.checkNotNullParameter(somaBannerHeroBinding, "");
        this.normalLayoutRes = somaBannerHeroBinding;
    }

    public final void setErrorLayoutRes(SomaBannerHeroErrorBinding somaBannerHeroErrorBinding) {
        Intrinsics.checkNotNullParameter(somaBannerHeroErrorBinding, "");
        this.errorLayoutRes = somaBannerHeroErrorBinding;
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final int getTitleTextStyle() {
        return this.titleTextStyle;
    }

    public final int getTitleStyle() {
        return this.titleStyle;
    }

    public final int getTitleResource() {
        return this.titleResource;
    }

    public final int getTitleMaxLines() {
        return this.titleMaxLines;
    }

    public final int getTitleColor() {
        return this.titleColor;
    }

    public final int getTitleAlignment() {
        return this.titleAlignment;
    }

    public final String getTitle() {
        return this.title;
    }

    public final SomaBannerHeroSkeletonBinding getSkeletonLayoutRes() {
        return this.skeletonLayoutRes;
    }

    public final SomaBannerHeroBinding getNormalLayoutRes() {
        return this.normalLayoutRes;
    }

    public final int getImageResource() {
        return this.imageResource;
    }

    public final Drawable getImageDrawable() {
        return this.imageDrawable;
    }

    public final Bitmap getImageBitmap() {
        return this.imageBitmap;
    }

    public final int getErrorMsgColor() {
        return this.errorMsgColor;
    }

    public final int getErrorMessageResource() {
        return this.errorMessageResource;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final SomaBannerHeroErrorBinding getErrorLayoutRes() {
        return this.errorLayoutRes;
    }

    public final int getErrorBackground() {
        return this.errorBackground;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final boolean getApplyGradient() {
        return this.applyGradient;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerHero(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerHero(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBannerHero(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
