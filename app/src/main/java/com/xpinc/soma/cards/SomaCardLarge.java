package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.databinding.SomaCardLargeBinding;
import com.xpinc.soma.cards.databinding.SomaCardLargeSkeletonBinding;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0017\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000eR$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R.\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\"\u001a\u0004\u0018\u00010)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R.\u00101\u001a\u0004\u0018\u0001002\b\u0010\"\u001a\u0004\u0018\u0001008\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R.\u00108\u001a\u0004\u0018\u0001072\b\u0010\"\u001a\u0004\u0018\u0001078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R.\u0010?\u001a\u0004\u0018\u00010>2\b\u0010\"\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR.\u0010E\u001a\u0004\u0018\u00010>2\b\u0010\"\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010@\u001a\u0004\bF\u0010B\"\u0004\bG\u0010DR.\u0010H\u001a\u0004\u0018\u00010>2\b\u0010\"\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010@\u001a\u0004\bI\u0010B\"\u0004\bJ\u0010DR.\u0010K\u001a\u0004\u0018\u00010>2\b\u0010\"\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010@\u001a\u0004\bL\u0010B\"\u0004\bM\u0010DR.\u0010N\u001a\u0004\u0018\u00010>2\b\u0010\"\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010@\u001a\u0004\bO\u0010B\"\u0004\bP\u0010DR.\u0010Q\u001a\u0004\u0018\u00010>2\b\u0010\"\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010@\u001a\u0004\bR\u0010B\"\u0004\bS\u0010DR$\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\f\u0010$\"\u0004\b\u0013\u0010(R(\u0010\u000f\u001a\u0004\u0018\u0001002\b\u0010\u0003\u001a\u0004\u0018\u0001008\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u000f\u00102\"\u0004\b\u0013\u00106R\u0016\u0010\f\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b\u0012\u0010$R$\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u0013\u0010$\"\u0004\b\u0011\u0010(R$\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\bT\u0010$\"\u0004\b\u000f\u0010(R$\u0010U\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u0011\u0010$\"\u0004\b\f\u0010("}, d2 = {"Lcom/xpinc/soma/cards/SomaCardLarge;", "Lcom/xpinc/soma/cards/SomaCard;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "FlutterError", "(Landroid/util/AttributeSet;)V", "()V", "IsEnabledMessage", "removeAllViews", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "ColorUtils", "Lcom/xpinc/soma/cards/databinding/SomaCardLargeBinding;", "normalBinding", "Lcom/xpinc/soma/cards/databinding/SomaCardLargeBinding;", "getNormalBinding", "()Lcom/xpinc/soma/cards/databinding/SomaCardLargeBinding;", "setNormalBinding", "(Lcom/xpinc/soma/cards/databinding/SomaCardLargeBinding;)V", "Lcom/xpinc/soma/cards/databinding/SomaCardLargeSkeletonBinding;", "skeletonMdBinding", "Lcom/xpinc/soma/cards/databinding/SomaCardLargeSkeletonBinding;", "getSkeletonMdBinding", "()Lcom/xpinc/soma/cards/databinding/SomaCardLargeSkeletonBinding;", "setSkeletonMdBinding", "(Lcom/xpinc/soma/cards/databinding/SomaCardLargeSkeletonBinding;)V", "value", "imageResource", "I", "getImageResource", "()I", "setImageResource", "(I)V", "Landroid/view/View;", "contentView", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "Landroid/graphics/drawable/Drawable;", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "imageBitmap", "Landroid/graphics/Bitmap;", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "", "bottomSubtitle", "Ljava/lang/String;", "getBottomSubtitle", "()Ljava/lang/String;", "setBottomSubtitle", "(Ljava/lang/String;)V", "bottomValue", "getBottomValue", "setBottomValue", "bottomRightSubtitle", "getBottomRightSubtitle", "setBottomRightSubtitle", "bottomRightValue", "getBottomRightValue", "setBottomRightValue", "topRightSubtitle", "getTopRightSubtitle", "setTopRightSubtitle", "topRightValue", "getTopRightValue", "setTopRightValue", "WakelockPlusApiCompanion", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardLarge extends SomaCard {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ColorUtils;
    private Drawable IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;
    private String bottomRightSubtitle;
    private String bottomRightValue;
    private String bottomSubtitle;
    private String bottomValue;
    private View contentView;
    private Bitmap imageBitmap;
    private Drawable imageDrawable;
    private int imageResource;
    private SomaCardLargeBinding normalBinding;
    private SomaCardLargeSkeletonBinding skeletonMdBinding;
    private String topRightSubtitle;
    private String topRightValue;

    public /* synthetic */ SomaCardLarge(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardLarge(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2, R.layout.ICustomTabsService_Parcel, R.layout.ICustomTabsServiceStubProxy);
        Intrinsics.checkNotNullParameter(context, "");
        this.normalBinding = SomaCardLargeBinding.IsEnabledMessage(LayoutInflater.from(new ContextThemeWrapper(context, R.style.IsEnabledMessageCompanion)));
    }

    public final void setImageResource(int i) {
        FrameLayout frameLayout;
        this.imageResource = i;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding == null || (frameLayout = somaCardLargeBinding.WakelockPlusApiCompanion) == null) {
            return;
        }
        frameLayout.removeAllViews();
        ImageView imageView = new ImageView(frameLayout.getContext());
        imageView.setImageResource(i);
        frameLayout.addView(imageView);
    }

    public final void setContentView(View view) {
        FrameLayout frameLayout;
        this.contentView = view;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding == null || (frameLayout = somaCardLargeBinding.WakelockPlusApiCompanion) == null) {
            return;
        }
        frameLayout.removeAllViews();
        frameLayout.addView(view);
    }

    public final void setImageDrawable(Drawable drawable) {
        FrameLayout frameLayout;
        this.imageDrawable = drawable;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding == null || (frameLayout = somaCardLargeBinding.WakelockPlusApiCompanion) == null) {
            return;
        }
        frameLayout.removeAllViews();
        ImageView imageView = new ImageView(frameLayout.getContext());
        imageView.setImageDrawable(drawable);
        frameLayout.addView(imageView);
    }

    public final void setImageBitmap(Bitmap bitmap) {
        FrameLayout frameLayout;
        this.imageBitmap = bitmap;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding == null || (frameLayout = somaCardLargeBinding.WakelockPlusApiCompanion) == null) {
            return;
        }
        frameLayout.removeAllViews();
        ImageView imageView = new ImageView(frameLayout.getContext());
        imageView.setImageBitmap(bitmap);
        frameLayout.addView(imageView);
    }

    public final void setBottomSubtitle(String str) {
        this.bottomSubtitle = str;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        ColorUtils(somaCardLargeBinding != null ? somaCardLargeBinding.IsEnabledMessageCompanion : null, str);
    }

    public final void setBottomValue(String str) {
        this.bottomValue = str;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        ColorUtils(somaCardLargeBinding != null ? somaCardLargeBinding.FlutterError : null, str);
        if (getCurrentState() == StateComponent.State.IsEnabledMessageCompanion) {
            ColorUtilsCompanion();
        }
    }

    public final void setBottomRightSubtitle(String str) {
        this.bottomRightSubtitle = str;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        ColorUtils(somaCardLargeBinding != null ? somaCardLargeBinding.ColorUtilsCompanion : null, str);
    }

    public final void setBottomRightValue(String str) {
        this.bottomRightValue = str;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        ColorUtils(somaCardLargeBinding != null ? somaCardLargeBinding.ColorUtils : null, str);
        if (getCurrentState() == StateComponent.State.IsEnabledMessageCompanion) {
            ColorUtilsCompanion();
        }
    }

    public final void setTopRightSubtitle(String str) {
        this.topRightSubtitle = str;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        ColorUtils(somaCardLargeBinding != null ? somaCardLargeBinding.WakelockPlusApiCompanionExternalSyntheticLambda1 : null, str);
    }

    public final void setTopRightValue(String str) {
        this.topRightValue = str;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        ColorUtils(somaCardLargeBinding != null ? somaCardLargeBinding.ArtificialStackFrames : null, str);
        if (getCurrentState() == StateComponent.State.IsEnabledMessageCompanion) {
            ColorUtilsCompanion();
        }
    }

    private final void ColorUtils(int i) {
        ImageView imageView;
        AppCompatImageView appCompatImageView;
        this.ColorUtils = i;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding != null && (appCompatImageView = somaCardLargeBinding.WakelockPlusApi) != null) {
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, i);
        }
        SomaCardLargeBinding somaCardLargeBinding2 = this.normalBinding;
        if (somaCardLargeBinding2 == null || (imageView = somaCardLargeBinding2.ToggleMessageCompanion) == null) {
            return;
        }
        ImageViewExtensionsKt.IsEnabledMessage(imageView, i);
    }

    private final void ColorUtils(Drawable drawable) {
        ConstraintLayout constraintLayout;
        ShimmerFrameLayout shimmerFrameLayout;
        ConstraintLayout constraintLayout2;
        this.IsEnabledMessage = drawable;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding != null && (constraintLayout2 = somaCardLargeBinding.IsEnabledMessage) != null) {
            constraintLayout2.setBackground(drawable);
        }
        SomaCardLargeSkeletonBinding somaCardLargeSkeletonBinding = this.skeletonMdBinding;
        if (somaCardLargeSkeletonBinding != null && (shimmerFrameLayout = somaCardLargeSkeletonBinding.FlutterError) != null) {
            shimmerFrameLayout.setBackground(drawable);
        }
        SomaCardLargeSkeletonBinding somaCardLargeSkeletonBinding2 = this.skeletonMdBinding;
        if (somaCardLargeSkeletonBinding2 == null || (constraintLayout = somaCardLargeSkeletonBinding2.ToggleMessage) == null) {
            return;
        }
        constraintLayout.setBackground(drawable);
    }

    private final void IsEnabledMessageCompanion(int i) {
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        SomaTextView somaTextView3;
        this.ColorUtilsCompanion = i;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding != null && (somaTextView3 = somaCardLargeBinding.ToggleMessage) != null) {
            somaTextView3.setTextColor(i);
        }
        SomaCardLargeBinding somaCardLargeBinding2 = this.normalBinding;
        if (somaCardLargeBinding2 != null && (somaTextView2 = somaCardLargeBinding2.ColorUtilsCompanion) != null) {
            somaTextView2.setTextColor(i);
        }
        SomaCardLargeBinding somaCardLargeBinding3 = this.normalBinding;
        if (somaCardLargeBinding3 == null || (somaTextView = somaCardLargeBinding3.IsEnabledMessageCompanion) == null) {
            return;
        }
        somaTextView.setTextColor(i);
    }

    private final void IsEnabledMessage(int i) {
        SomaHideableTextView somaHideableTextView;
        SomaHideableTextView somaHideableTextView2;
        SomaHideableTextView somaHideableTextView3;
        this.IsEnabledMessageCompanion = i;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding != null && (somaHideableTextView3 = somaCardLargeBinding.WakelockPlusApiCompanionExternalSyntheticLambda0) != null) {
            somaHideableTextView3.setTextColor(i);
        }
        SomaCardLargeBinding somaCardLargeBinding2 = this.normalBinding;
        if (somaCardLargeBinding2 != null && (somaHideableTextView2 = somaCardLargeBinding2.FlutterError) != null) {
            somaHideableTextView2.setTextColor(i);
        }
        SomaCardLargeBinding somaCardLargeBinding3 = this.normalBinding;
        if (somaCardLargeBinding3 == null || (somaHideableTextView = somaCardLargeBinding3.ColorUtils) == null) {
            return;
        }
        somaHideableTextView.setTextColor(i);
    }

    private final void FlutterError(int i) {
        SomaHideableTextView somaHideableTextView;
        SomaHideableTextView somaHideableTextView2;
        SomaHideableTextView somaHideableTextView3;
        this.WakelockPlusApi = i;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding != null && (somaHideableTextView3 = somaCardLargeBinding.WakelockPlusApiCompanionExternalSyntheticLambda0) != null) {
            somaHideableTextView3.setHideableTextViewHiddenTextColor(i);
        }
        SomaCardLargeBinding somaCardLargeBinding2 = this.normalBinding;
        if (somaCardLargeBinding2 != null && (somaHideableTextView2 = somaCardLargeBinding2.FlutterError) != null) {
            somaHideableTextView2.setHideableTextViewHiddenTextColor(i);
        }
        SomaCardLargeBinding somaCardLargeBinding3 = this.normalBinding;
        if (somaCardLargeBinding3 == null || (somaHideableTextView = somaCardLargeBinding3.ColorUtils) == null) {
            return;
        }
        somaHideableTextView.setHideableTextViewHiddenTextColor(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError(AttributeSet p0) {
        SomaTextView somaTextView;
        super.FlutterError(p0);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.PlaybackStateCompatRepeatMode, getDefStyleAttr(), getDefStyleRes());
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setImageResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.IResultReceiverStubProxy, 0));
        setBottomSubtitle(typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiver2));
        setBottomRightSubtitle(typedArrayObtainStyledAttributes.getString(R.styleable.PlaybackStateCompatShuffleMode));
        setBottomValue(typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiverDefault));
        setBottomRightValue(typedArrayObtainStyledAttributes.getString(R.styleable.IResultReceiver_Parcel));
        setTopRightSubtitle(typedArrayObtainStyledAttributes.getString(R.styleable.ResultReceiverMyResultReceiver));
        setTopRightValue(typedArrayObtainStyledAttributes.getString(R.styleable.ResultReceiverMyRunnable));
        ColorUtils(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2StubProxy, 0));
        ColorUtils(typedArrayObtainStyledAttributes.getDrawable(R.styleable.IResultReceiverStub));
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2Stub, 0);
        this.FlutterError = color;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding != null && (somaTextView = somaCardLargeBinding.WakelockPlusApiCompanioncodec2) != null) {
            somaTextView.setTextColor(color);
        }
        IsEnabledMessageCompanion(typedArrayObtainStyledAttributes.getColor(R.styleable.ResultReceiver, 0));
        IsEnabledMessage(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2_Parcel, 0));
        FlutterError(typedArrayObtainStyledAttributes.getColor(R.styleable.IResultReceiver2Default, 0));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError() {
        SomaTextView somaTextView;
        super.FlutterError();
        ColorUtils(this.ColorUtils);
        ColorUtils(this.IsEnabledMessage);
        int i = this.FlutterError;
        this.FlutterError = i;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding != null && (somaTextView = somaCardLargeBinding.WakelockPlusApiCompanioncodec2) != null) {
            somaTextView.setTextColor(i);
        }
        IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        IsEnabledMessage(this.IsEnabledMessageCompanion);
        FlutterError(this.WakelockPlusApi);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessage() {
        super.IsEnabledMessage();
        ColorUtils(this.IsEnabledMessage);
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        FrameLayout frameLayout;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding != null && (frameLayout = somaCardLargeBinding.WakelockPlusApiCompanion) != null) {
            frameLayout.removeAllViews();
        }
        super.removeAllViews();
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessageCompanion() {
        SomaTextView somaTextView;
        super.IsEnabledMessageCompanion();
        Integer numValueOf = Integer.valueOf(this.imageResource);
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            setImageResource(numValueOf.intValue());
        }
        View view = this.contentView;
        if (view != null) {
            setContentView(view);
        }
        Bitmap bitmap = this.imageBitmap;
        if (bitmap != null) {
            setImageBitmap(bitmap);
        }
        Drawable drawable = this.imageDrawable;
        if (drawable != null) {
            setImageDrawable(drawable);
        }
        String str = this.bottomSubtitle;
        if (str != null) {
            setBottomSubtitle(str);
        }
        String str2 = this.bottomRightSubtitle;
        if (str2 != null) {
            setBottomRightSubtitle(str2);
        }
        setBottomValue(this.bottomValue);
        setBottomRightValue(this.bottomRightValue);
        setTopRightSubtitle(this.topRightSubtitle);
        setTopRightValue(this.topRightValue);
        ColorUtils(this.ColorUtils);
        ColorUtils(this.IsEnabledMessage);
        int i = this.FlutterError;
        this.FlutterError = i;
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding != null && (somaTextView = somaCardLargeBinding.WakelockPlusApiCompanioncodec2) != null) {
            somaTextView.setTextColor(i);
        }
        IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        IsEnabledMessage(this.IsEnabledMessageCompanion);
        FlutterError(this.WakelockPlusApi);
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtilsCompanion() {
        SomaHideableTextView somaHideableTextView;
        SomaHideableTextView somaHideableTextView2;
        SomaHideableTextView somaHideableTextView3;
        super.ColorUtilsCompanion();
        SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
        if (somaCardLargeBinding != null && (somaHideableTextView3 = somaCardLargeBinding.FlutterError) != null) {
            somaHideableTextView3.setHide(true);
            String prefix = somaHideableTextView3.getPrefix();
            if (prefix == null) {
                prefix = somaHideableTextView3.getResources().getString(R.string.WakelockPlusApiCompanion);
                Intrinsics.checkNotNullExpressionValue(prefix, "");
            }
            somaHideableTextView3.setPrefix(prefix);
        }
        SomaCardLargeBinding somaCardLargeBinding2 = this.normalBinding;
        if (somaCardLargeBinding2 != null && (somaHideableTextView2 = somaCardLargeBinding2.ColorUtils) != null) {
            somaHideableTextView2.setHide(true);
            String prefix2 = somaHideableTextView2.getPrefix();
            if (prefix2 == null) {
                prefix2 = somaHideableTextView2.getResources().getString(R.string.WakelockPlusApiCompanion);
                Intrinsics.checkNotNullExpressionValue(prefix2, "");
            }
            somaHideableTextView2.setPrefix(prefix2);
        }
        SomaCardLargeBinding somaCardLargeBinding3 = this.normalBinding;
        if (somaCardLargeBinding3 == null || (somaHideableTextView = somaCardLargeBinding3.ArtificialStackFrames) == null) {
            return;
        }
        somaHideableTextView.setHide(true);
        String prefix3 = somaHideableTextView.getPrefix();
        if (prefix3 == null) {
            prefix3 = somaHideableTextView.getResources().getString(R.string.WakelockPlusApiCompanion);
            Intrinsics.checkNotNullExpressionValue(prefix3, "");
        }
        somaHideableTextView.setPrefix(prefix3);
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtils() {
        SomaHideableTextView somaHideableTextView;
        SomaTextView somaTextView;
        SomaHideableTextView somaHideableTextView2;
        SomaHideableTextView somaHideableTextView3;
        super.ColorUtils();
        if (getCurrentState() == StateComponent.State.ColorUtils) {
            SomaCardLargeBinding somaCardLargeBinding = this.normalBinding;
            if (somaCardLargeBinding != null && (somaHideableTextView3 = somaCardLargeBinding.FlutterError) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaHideableTextView3);
            }
            SomaCardLargeBinding somaCardLargeBinding2 = this.normalBinding;
            if (somaCardLargeBinding2 != null && (somaHideableTextView2 = somaCardLargeBinding2.ColorUtils) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaHideableTextView2);
            }
            SomaCardLargeBinding somaCardLargeBinding3 = this.normalBinding;
            if (somaCardLargeBinding3 != null && (somaTextView = somaCardLargeBinding3.WakelockPlusApiCompanionExternalSyntheticLambda1) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaTextView);
            }
            SomaCardLargeBinding somaCardLargeBinding4 = this.normalBinding;
            if (somaCardLargeBinding4 != null && (somaHideableTextView = somaCardLargeBinding4.ArtificialStackFrames) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaHideableTextView);
            }
        }
        if (getCurrentState() == StateComponent.State.WakelockPlusApi) {
            this.skeletonMdBinding = SomaCardLargeSkeletonBinding.IsEnabledMessageCompanion(LayoutInflater.from(new ContextThemeWrapper(getContext(), R.style.IsEnabledMessageCompanion)));
        }
    }

    public final void setSkeletonMdBinding(SomaCardLargeSkeletonBinding somaCardLargeSkeletonBinding) {
        this.skeletonMdBinding = somaCardLargeSkeletonBinding;
    }

    public final void setNormalBinding(SomaCardLargeBinding somaCardLargeBinding) {
        this.normalBinding = somaCardLargeBinding;
    }

    public final String getTopRightValue() {
        return this.topRightValue;
    }

    public final String getTopRightSubtitle() {
        return this.topRightSubtitle;
    }

    public final SomaCardLargeSkeletonBinding getSkeletonMdBinding() {
        return this.skeletonMdBinding;
    }

    public final SomaCardLargeBinding getNormalBinding() {
        return this.normalBinding;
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

    public final View getContentView() {
        return this.contentView;
    }

    public final String getBottomValue() {
        return this.bottomValue;
    }

    public final String getBottomSubtitle() {
        return this.bottomSubtitle;
    }

    public final String getBottomRightValue() {
        return this.bottomRightValue;
    }

    public final String getBottomRightSubtitle() {
        return this.bottomRightSubtitle;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardLarge(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardLarge(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardLarge(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
