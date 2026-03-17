package com.xpinc.soma.toolbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.drawableutils.UtilsKt;
import com.xpinc.soma.toolbar.databinding.SomaToolbarContentBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0007\n\u0002\b\"\u0018\u00002\u00020\u0001:\u0001tB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u0018\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0019J)\u0010'\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010#2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010%¢\u0006\u0004\b'\u0010(J)\u0010)\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010#2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010%¢\u0006\u0004\b)\u0010(J)\u0010*\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010#2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010%¢\u0006\u0004\b*\u0010(J)\u0010+\u001a\u00020\u00112\b\u0010$\u001a\u0004\u0018\u00010#2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010%¢\u0006\u0004\b+\u0010(J1\u0010-\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010,2\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010%2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J)\u0010/\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010%¢\u0006\u0004\b/\u00100J5\u0010/\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u00101\u001a\u0004\u0018\u00010#2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010%¢\u0006\u0004\b/\u00102J\u0015\u00104\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u0006¢\u0006\u0004\b4\u0010\u0019J\u001f\u00106\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u0002052\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u00107R\u0014\u00106\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010;R\"\u0010=\u001a\u00020\u00068\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010\u0019R$\u0010B\u001a\u0004\u0018\u00010\u000f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010I\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010>\u001a\u0004\bJ\u0010@\"\u0004\bK\u0010\u0019R*\u0010L\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010>\u001a\u0004\bM\u0010@\"\u0004\bN\u0010\u0019R*\u0010O\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010>\u001a\u0004\bP\u0010@\"\u0004\bQ\u0010\u0019R*\u0010S\u001a\u00020R2\u0006\u0010H\u001a\u00020R8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR*\u0010Y\u001a\u00020R2\u0006\u0010H\u001a\u00020R8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010V\"\u0004\b[\u0010XR*\u0010\\\u001a\u00020R2\u0006\u0010H\u001a\u00020R8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\\\u0010T\u001a\u0004\b]\u0010V\"\u0004\b^\u0010XR*\u0010_\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010>\u001a\u0004\b`\u0010@\"\u0004\ba\u0010\u0019R*\u0010b\u001a\u00020R2\u0006\u0010H\u001a\u00020R8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bb\u0010T\u001a\u0004\bc\u0010V\"\u0004\bd\u0010XR*\u0010e\u001a\u00020R2\u0006\u0010H\u001a\u00020R8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\be\u0010T\u001a\u0004\bf\u0010V\"\u0004\bg\u0010XR*\u0010h\u001a\u00020R2\u0006\u0010H\u001a\u00020R8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bh\u0010T\u001a\u0004\bi\u0010V\"\u0004\bj\u0010XR*\u0010k\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010>\u001a\u0004\bl\u0010@\"\u0004\bm\u0010\u0019R\u0018\u0010-\u001a\u0004\u0018\u00010#8\u0006@CX\u0087\f¢\u0006\u0006\n\u0004\b<\u0010nR*\u0010o\u001a\u00020R2\u0006\u0010H\u001a\u00020R8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010T\u001a\u0004\bp\u0010V\"\u0004\bq\u0010XR\u0018\u0010r\u001a\u0004\u0018\u00010#8\u0006@CX\u0087\f¢\u0006\u0006\n\u0004\br\u0010nR\u0018\u00109\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b-\u0010s"}, d2 = {"Lcom/xpinc/soma/toolbar/SomaToolbar;", "Landroidx/appcompat/widget/Toolbar;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "enabled", "Landroid/graphics/drawable/Drawable;", "icon", "", "setBackEnabled", "(Landroidx/appcompat/app/AppCompatActivity;ZLandroid/graphics/drawable/Drawable;)V", "drawable", "setBackDrawable", "(Landroidx/appcompat/app/AppCompatActivity;Landroid/graphics/drawable/Drawable;)V", "resId", "setTitle", "(I)V", "", "title", "(Ljava/lang/CharSequence;)V", "getTitle", "()Ljava/lang/CharSequence;", "Landroid/content/res/ColorStateList;", TtmlNode.ATTR_TTS_COLOR, "setTitleTextColor", "(Landroid/content/res/ColorStateList;)V", "", "label", "Lkotlin/Function0;", "action", "setRightButtonAction", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "setLeftButtonAction", "setRightAction", "setLeftAction", "Lcom/xpinc/soma/toolbar/SomaToolbar$TextButtonAction;", "FlutterError", "(Lcom/xpinc/soma/toolbar/SomaToolbar$TextButtonAction;Lkotlin/jvm/functions/Function0;I)V", "setRightActionIcon", "(Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function0;)V", "contentDescription", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "maxLines", "setTextMaxLines", "Landroid/view/View;", "ColorUtils", "(Landroid/view/View;I)V", "Lcom/xpinc/soma/toolbar/databinding/SomaToolbarContentBinding;", "IsEnabledMessage", "Lcom/xpinc/soma/toolbar/databinding/SomaToolbarContentBinding;", "Landroid/content/res/ColorStateList;", "ColorUtilsCompanion", "backIconColor", "I", "getBackIconColor", "()I", "setBackIconColor", "backIcon", "Landroid/graphics/drawable/Drawable;", "getBackIcon", "()Landroid/graphics/drawable/Drawable;", "setBackIcon", "(Landroid/graphics/drawable/Drawable;)V", "value", "titleTextStyleRes", "getTitleTextStyleRes", "setTitleTextStyleRes", "actionTextStyleRes", "getActionTextStyleRes", "setActionTextStyleRes", "actionTextColor", "getActionTextColor", "setActionTextColor", "", "actionTextMargin", CoreConstants.Wrapper.Type.FLUTTER, "getActionTextMargin", "()F", "setActionTextMargin", "(F)V", "actionSize", "getActionSize", "setActionSize", "actionIconSize", "getActionIconSize", "setActionIconSize", "actionIconColor", "getActionIconColor", "setActionIconColor", "actionBadgeSize", "getActionBadgeSize", "setActionBadgeSize", "actionBadgeMarginEnd", "getActionBadgeMarginEnd", "setActionBadgeMarginEnd", "actionBadgeMarginTop", "getActionBadgeMarginTop", "setActionBadgeMarginTop", "actionBadgeTint", "getActionBadgeTint", "setActionBadgeTint", "Ljava/lang/String;", "actionButtonMargin", "getActionButtonMargin", "setActionButtonMargin", "IsEnabledMessageCompanion", "Ljava/lang/CharSequence;", "TextButtonAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaToolbar extends Toolbar {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ColorStateList ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private CharSequence IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final SomaToolbarContentBinding ColorUtils;
    public String IsEnabledMessageCompanion;
    private float actionBadgeMarginEnd;
    private float actionBadgeMarginTop;
    private float actionBadgeSize;
    private int actionBadgeTint;
    private float actionButtonMargin;
    private int actionIconColor;
    private float actionIconSize;
    private float actionSize;
    private int actionTextColor;
    private float actionTextMargin;
    private int actionTextStyleRes;
    private Drawable backIcon;
    private int backIconColor;
    private int titleTextStyleRes;

    public /* synthetic */ SomaToolbar(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.FlutterError : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaToolbar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaToolbar somaToolbar = this;
        SomaToolbarContentBinding somaToolbarContentBindingColorUtilsCompanion = SomaToolbarContentBinding.ColorUtilsCompanion(LayoutInflater.from(context), somaToolbar);
        Intrinsics.checkNotNullExpressionValue(somaToolbarContentBindingColorUtilsCompanion, "");
        this.ColorUtils = somaToolbarContentBindingColorUtilsCompanion;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(0);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "");
        this.ColorUtilsCompanion = colorStateListValueOf;
        LayoutInflater.from(context).inflate(R.layout.IsEnabledMessageCompanion, somaToolbar);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaSessionStub, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setActionTextStyleRes(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 0));
        setTitleTextStyleRes(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatMediaControllerImplApi29, 0));
        this.backIconColor = typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraBinderRequestResultReceiver, 0);
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatPlaybackInfo, 0));
        this.ColorUtilsCompanion = colorStateListValueOf2;
        setTitleTextColor(colorStateListValueOf2);
        setActionTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession_Parcel, 0));
        setActionIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatMediaControllerImplBase, 0));
        setActionBadgeTint(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaControllerCompatTransportControlsApi21, 0));
        setActionBadgeMarginTop(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, 0.0f));
        setActionBadgeMarginEnd(typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallback_Parcel, 0.0f));
        setActionBadgeSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallbackMessageHandler, 0.0f));
        setActionIconSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatCallback, 0.0f));
        setActionSize(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompat, 0.0f));
        setActionButtonMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImplApi21, 0.0f));
        setActionTextMargin(typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaControllerCompatMediaControllerImpl, 0.0f));
        this.backIcon = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaControllerCompatCallbackStubCompat);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setTitleTextStyleRes(int i) {
        this.titleTextStyleRes = i;
        this.ColorUtils.ToggleMessage.setTextAppearance(getContext(), i);
        setTitleTextColor(this.ColorUtilsCompanion);
    }

    public final void setActionTextStyleRes(int i) {
        this.actionTextStyleRes = i;
        this.ColorUtils.IsEnabledMessage.setTextAppearance(getContext(), i);
        setActionTextColor(this.actionTextColor);
    }

    public final void setActionTextColor(int i) {
        this.actionTextColor = i;
        this.ColorUtils.IsEnabledMessage.setTextColor(i);
    }

    public final void setActionTextMargin(float f) {
        this.actionTextMargin = f;
        SomaTextView somaTextView = this.ColorUtils.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        ColorUtils(somaTextView, (int) f);
    }

    public final void setActionSize(float f) {
        this.actionSize = f;
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.ColorUtils.getLayoutParams();
        int i = (int) f;
        layoutParams.width = i;
        layoutParams.height = i;
        this.ColorUtils.ColorUtils.setLayoutParams(layoutParams);
    }

    public final void setActionIconSize(float f) {
        this.actionIconSize = f;
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.FlutterError.getLayoutParams();
        int i = (int) f;
        layoutParams.width = i;
        layoutParams.height = i;
        this.ColorUtils.FlutterError.setLayoutParams(layoutParams);
    }

    public final void setActionIconColor(int i) {
        this.actionIconColor = i;
        this.ColorUtils.ColorUtilsCompanion.setImageDrawable(UtilsKt.ColorUtilsCompanion((int) this.actionBadgeSize, i, 0, 0));
        ImageView imageView = this.ColorUtils.FlutterError;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(imageView, i);
    }

    public final void setActionBadgeSize(float f) {
        this.actionBadgeSize = f;
        this.ColorUtils.ColorUtilsCompanion.setImageDrawable(UtilsKt.ColorUtilsCompanion((int) f, this.actionBadgeTint, 0, 0));
    }

    public final void setActionBadgeMarginEnd(float f) {
        this.actionBadgeMarginEnd = f;
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.ColorUtilsCompanion.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMarginEnd((int) f);
        }
        this.ColorUtils.ColorUtilsCompanion.setLayoutParams(layoutParams2);
    }

    public final void setActionBadgeMarginTop(float f) {
        this.actionBadgeMarginTop = f;
        ViewGroup.LayoutParams layoutParams = this.ColorUtils.ColorUtilsCompanion.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.topMargin = (int) f;
        }
        this.ColorUtils.ColorUtilsCompanion.setLayoutParams(layoutParams2);
    }

    public final void setActionBadgeTint(int i) {
        this.actionBadgeTint = i;
        ImageView imageView = this.ColorUtils.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        ImageViewExtensionsKt.IsEnabledMessage(imageView, i);
    }

    public final void setActionButtonMargin(float f) {
        this.actionButtonMargin = f;
        SomaButton somaButton = this.ColorUtils.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaButton, "");
        ColorUtils(somaButton, (int) f);
    }

    public static /* synthetic */ void setBackEnabled$default(SomaToolbar somaToolbar, AppCompatActivity appCompatActivity, boolean z, Drawable drawable, int i, Object obj) {
        if ((i & 4) != 0) {
            drawable = somaToolbar.backIcon;
        }
        somaToolbar.setBackEnabled(appCompatActivity, z, drawable);
    }

    public final void setBackEnabled(AppCompatActivity activity, boolean enabled, Drawable icon) {
        Intrinsics.checkNotNullParameter(activity, "");
        ActionBar supportActionBar = activity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.ColorUtilsCompanion(enabled);
        }
        if (enabled) {
            setBackDrawable(activity, icon);
        }
    }

    public final void setBackDrawable(AppCompatActivity activity, Drawable drawable) {
        Intrinsics.checkNotNullParameter(activity, "");
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(this.backIconColor, PorterDuff.Mode.SRC_IN));
        }
        ActionBar supportActionBar = activity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.ColorUtils(drawable);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void setTitle(int resId) {
        this.ColorUtils.ToggleMessage.setText(resId);
        this.IsEnabledMessage = getContext().getString(resId);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void setTitle(CharSequence title) {
        this.ColorUtils.ToggleMessage.setText(title);
        this.IsEnabledMessage = title;
        SomaTextView somaTextView = this.ColorUtils.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, true, false, String.valueOf(title), 2);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void setTitleTextColor(ColorStateList colorStateList) {
        Intrinsics.checkNotNullParameter(colorStateList, "");
        this.ColorUtils.ToggleMessage.setTextColor(colorStateList);
        this.ColorUtilsCompanion = colorStateList;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void setTitleTextColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "");
        setTitleTextColor(colorStateListValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setRightButtonAction$default(SomaToolbar somaToolbar, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        somaToolbar.setRightButtonAction(str, function0);
    }

    public final void setRightButtonAction(String label, Function0<Unit> action) {
        FlutterError(new TextButtonAction.Button(label), action, 8388613);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setLeftButtonAction$default(SomaToolbar somaToolbar, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        somaToolbar.setLeftButtonAction(str, function0);
    }

    public final void setLeftButtonAction(String label, Function0<Unit> action) {
        FlutterError(new TextButtonAction.Button(label), action, 8388611);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setRightAction$default(SomaToolbar somaToolbar, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        somaToolbar.setRightAction(str, function0);
    }

    public final void setRightAction(String label, Function0<Unit> action) {
        FlutterError(new TextButtonAction.Text(label), action, 8388613);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setLeftAction$default(SomaToolbar somaToolbar, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        somaToolbar.setLeftAction(str, function0);
    }

    public final void setLeftAction(String label, Function0<Unit> action) {
        FlutterError(new TextButtonAction.Text(label), action, 8388611);
    }

    private final void FlutterError(TextButtonAction p0, final Function0<Unit> p1, int p2) {
        if (p0 instanceof TextButtonAction.Button) {
            this.FlutterError = ((TextButtonAction.Button) p0).ColorUtilsCompanion;
            this.ColorUtils.IsEnabledMessageCompanion.setText(this.FlutterError);
            this.ColorUtils.IsEnabledMessageCompanion.setVisibility(0);
            this.ColorUtils.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.toolbar.SomaToolbar$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SomaToolbar.IsEnabledMessageCompanion(p1, view);
                }
            });
            ViewGroup.LayoutParams layoutParams = this.ColorUtils.IsEnabledMessageCompanion.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "");
            ((Toolbar.LayoutParams) layoutParams).FlutterError = p2;
            SomaButton somaButton = this.ColorUtils.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaButton, "");
            ColorUtils(somaButton, (int) this.actionButtonMargin);
            return;
        }
        if (!(p0 instanceof TextButtonAction.Text)) {
            Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            return;
        }
        String str = ((TextButtonAction.Text) p0).ColorUtilsCompanion;
        this.IsEnabledMessageCompanion = this.IsEnabledMessageCompanion;
        this.ColorUtils.IsEnabledMessage.setText(str);
        this.ColorUtils.IsEnabledMessage.setVisibility(0);
        SomaTextView somaTextView = this.ColorUtils.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(somaTextView, false, true, str, 1);
        this.ColorUtils.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.toolbar.SomaToolbar$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaToolbar.FlutterError(p1, view);
            }
        });
        ViewGroup.LayoutParams layoutParams2 = this.ColorUtils.IsEnabledMessage.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "");
        ((Toolbar.LayoutParams) layoutParams2).FlutterError = p2;
        SomaTextView somaTextView2 = this.ColorUtils.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ColorUtils(somaTextView2, (int) this.actionTextMargin);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setRightActionIcon$default(SomaToolbar somaToolbar, Drawable drawable, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        somaToolbar.setRightActionIcon(drawable, function0);
    }

    public final void setRightActionIcon(Drawable icon, final Function0<Unit> action) {
        this.ColorUtils.FlutterError.setImageDrawable(icon);
        ViewParent parent = this.ColorUtils.FlutterError.getParent();
        Intrinsics.checkNotNull(parent, "");
        ViewGroup viewGroup = (ViewGroup) parent;
        viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.toolbar.SomaToolbar$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaToolbar.ColorUtilsCompanion(action, view);
            }
        });
        viewGroup.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setRightActionIcon$default(SomaToolbar somaToolbar, Drawable drawable, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        somaToolbar.setRightActionIcon(drawable, str, function0);
    }

    public final void setRightActionIcon(Drawable icon, String contentDescription, Function0<Unit> action) {
        setRightActionIcon(icon, action);
        this.ColorUtils.FlutterError.setContentDescription(contentDescription);
        ImageView imageView = this.ColorUtils.FlutterError;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(imageView, false, true, contentDescription, 1);
    }

    public final void setTextMaxLines(int maxLines) {
        SomaTextView somaTextView = this.ColorUtils.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        if (somaTextView.getVisibility() == 0) {
            this.ColorUtils.ToggleMessage.setMaxLines(maxLines);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b2\u0018\u00002\u00020\u0001:\u0002\t\nB\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u000b\f"}, d2 = {"Lcom/xpinc/soma/toolbar/SomaToolbar$TextButtonAction;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "ColorUtils", "Ljava/lang/String;", "ColorUtilsCompanion", "Button", "Text", "Lcom/xpinc/soma/toolbar/SomaToolbar$TextButtonAction$Button;", "Lcom/xpinc/soma/toolbar/SomaToolbar$TextButtonAction$Text;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static abstract class TextButtonAction {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        final String ColorUtilsCompanion;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/xpinc/soma/toolbar/SomaToolbar$TextButtonAction$Button;", "Lcom/xpinc/soma/toolbar/SomaToolbar$TextButtonAction;", "", "p0", "<init>", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Button extends TextButtonAction {
            public Button(String str) {
                super(str, null);
            }
        }

        private TextButtonAction(String str) {
            this.ColorUtilsCompanion = str;
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/xpinc/soma/toolbar/SomaToolbar$TextButtonAction$Text;", "Lcom/xpinc/soma/toolbar/SomaToolbar$TextButtonAction;", "", "p0", "<init>", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Text extends TextButtonAction {
            public Text(String str) {
                super(str, null);
            }
        }

        public /* synthetic */ TextButtonAction(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }
    }

    private static void ColorUtils(View p0, int p1) {
        ViewGroup.LayoutParams layoutParams = p0.getLayoutParams();
        Toolbar.LayoutParams layoutParams2 = layoutParams instanceof Toolbar.LayoutParams ? (Toolbar.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.setMarginEnd(p1);
        }
        if (layoutParams2 != null) {
            layoutParams2.setMarginStart(p1);
        }
        p0.setLayoutParams(layoutParams2);
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function0 function0, View view) {
        Callback.onClick_enter(view);
        if (function0 != null) {
            try {
                function0.invoke();
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(Function0 function0, View view) {
        Callback.onClick_enter(view);
        if (function0 != null) {
            try {
                function0.invoke();
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public static /* synthetic */ void FlutterError(Function0 function0, View view) {
        Callback.onClick_enter(view);
        if (function0 != null) {
            try {
                function0.invoke();
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public final void setBackIconColor(int i) {
        this.backIconColor = i;
    }

    public final void setBackIcon(Drawable drawable) {
        this.backIcon = drawable;
    }

    public final int getTitleTextStyleRes() {
        return this.titleTextStyleRes;
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* JADX INFO: renamed from: getTitle, reason: from getter */
    public final CharSequence getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public final int getBackIconColor() {
        return this.backIconColor;
    }

    public final Drawable getBackIcon() {
        return this.backIcon;
    }

    public final int getActionTextStyleRes() {
        return this.actionTextStyleRes;
    }

    public final float getActionTextMargin() {
        return this.actionTextMargin;
    }

    public final int getActionTextColor() {
        return this.actionTextColor;
    }

    public final float getActionSize() {
        return this.actionSize;
    }

    public final float getActionIconSize() {
        return this.actionIconSize;
    }

    public final int getActionIconColor() {
        return this.actionIconColor;
    }

    public final float getActionButtonMargin() {
        return this.actionButtonMargin;
    }

    public final int getActionBadgeTint() {
        return this.actionBadgeTint;
    }

    public final float getActionBadgeSize() {
        return this.actionBadgeSize;
    }

    public final float getActionBadgeMarginTop() {
        return this.actionBadgeMarginTop;
    }

    public final float getActionBadgeMarginEnd() {
        return this.actionBadgeMarginEnd;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaToolbar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaToolbar(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
