package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.cards.databinding.SomaCardRecommentationBinding;
import com.xpinc.soma.cards.databinding.SomaCardRecommentationSkeletonBinding;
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
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u0000 `2\u00020\u0001:\u0001`B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\rR\u0014\u0010\f\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010!R.\u0010$\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u0010*\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R.\u0010.\u001a\u0004\u0018\u00010-2\b\u0010#\u001a\u0004\u0018\u00010-8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R.\u00105\u001a\u0004\u0018\u0001042\b\u0010#\u001a\u0004\u0018\u0001048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b5\u00107\"\u0004\b8\u00109R.\u0010:\u001a\u0004\u0018\u0001042\b\u0010#\u001a\u0004\u0018\u0001048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u00106\u001a\u0004\b:\u00107\"\u0004\b;\u00109R*\u0010<\u001a\u0002042\u0006\u0010#\u001a\u0002048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010B\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010H\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR.\u0010K\u001a\u0004\u0018\u00010-2\b\u0010#\u001a\u0004\u0018\u00010-8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010/\u001a\u0004\bL\u00101\"\u0004\bM\u00103R.\u0010N\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bN\u0010%\u001a\u0004\bO\u0010'\"\u0004\bP\u0010)R.\u0010Q\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010%\u001a\u0004\bR\u0010'\"\u0004\bS\u0010)R*\u0010T\u001a\u0002042\u0006\u0010#\u001a\u0002048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010=\u001a\u0004\bU\u0010?\"\u0004\bV\u0010AR*\u0010W\u001a\u0002042\u0006\u0010#\u001a\u0002048\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bW\u0010=\u001a\u0004\bX\u0010?\"\u0004\bY\u0010AR*\u0010Z\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u0010C\u001a\u0004\b[\u0010E\"\u0004\b\\\u0010GR(\u0010\u000f\u001a\u0004\u0018\u00010-2\b\u0010\u0003\u001a\u0004\u0018\u00010-8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b]\u0010/\"\u0004\b\u001e\u00103R$\u0010]\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\f\u0010C\"\u0004\b]\u0010GR$\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u000f\u0010C\"\u0004\b\u000f\u0010GR\u0016\u0010\u0015\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b\u0017\u0010CR\u0016\u0010\u001a\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b\u0013\u0010CR\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010CR\u0016\u0010\u0013\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010CR\u0016\u0010\u0019\u001a\u00020^8\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b\u0014\u0010_"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardRecommendation;", "Lcom/xpinc/soma/cards/SomaCard;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "IsEnabledMessage", "FlutterError", "(Landroid/util/AttributeSet;)V", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "WakelockPlusApi", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Messages_gKt", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ToggleMessage", "Landroid/view/ContextThemeWrapper;", "Landroid/view/ContextThemeWrapper;", "Lcom/xpinc/soma/cards/databinding/SomaCardRecommentationBinding;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardRecommentationBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardRecommentationSkeletonBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardRecommentationSkeletonBinding;", "", "value", "caption", "Ljava/lang/String;", "getCaption", "()Ljava/lang/String;", "setCaption", "(Ljava/lang/String;)V", "description", "getDescription", "setDescription", "Landroid/graphics/drawable/Drawable;", "iconDrawable", "Landroid/graphics/drawable/Drawable;", "getIconDrawable", "()Landroid/graphics/drawable/Drawable;", "setIconDrawable", "(Landroid/graphics/drawable/Drawable;)V", "", "isCompleted", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setCompleted", "(Ljava/lang/Boolean;)V", "isTintIconEnabled", "setTintIconEnabled", "showArrow", "Z", "getShowArrow", "()Z", "setShowArrow", "(Z)V", "captionTextColor", "I", "getCaptionTextColor", "()I", "setCaptionTextColor", "(I)V", "descriptionTextColor", "getDescriptionTextColor", "setDescriptionTextColor", "rightIconDrawable", "getRightIconDrawable", "setRightIconDrawable", "iconTransitionName", "getIconTransitionName", "setIconTransitionName", "containerTransitionName", "getContainerTransitionName", "setContainerTransitionName", "hasNewIndicator", "getHasNewIndicator", "setHasNewIndicator", "hasBorder", "getHasBorder", "setHasBorder", "borderColor", "getBorderColor", "setBorderColor", "ColorUtilsCompanion", "", CoreConstants.Wrapper.Type.FLUTTER, "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardRecommendation extends SomaCard {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Drawable FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ContextThemeWrapper ColorUtils;
    private final SomaCardRecommentationBinding IsEnabledMessageCompanion;
    private int Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private float WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private SomaCardRecommentationSkeletonBinding IsEnabledMessage;
    private int borderColor;
    private String caption;
    private int captionTextColor;
    private String containerTransitionName;
    private String description;
    private int descriptionTextColor;
    private boolean hasBorder;
    private boolean hasNewIndicator;
    private Drawable iconDrawable;
    private String iconTransitionName;
    private Boolean isCompleted;
    private Boolean isTintIconEnabled;
    private Drawable rightIconDrawable;
    private boolean showArrow;

    public /* synthetic */ SomaCardRecommendation(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? androidx.cardview.R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.ToggleMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardRecommendation(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2, R.layout.IEngagementSignalsCallback_Parcel, R.layout.IPostMessageServiceStub);
        Intrinsics.checkNotNullParameter(context, "");
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i2);
        this.ColorUtils = contextThemeWrapper;
        this.IsEnabledMessageCompanion = SomaCardRecommentationBinding.ColorUtils(LayoutInflater.from(contextThemeWrapper));
        this.showArrow = true;
        FlutterError(attributeSet);
    }

    public final void setCaption(String str) {
        this.caption = str;
        if (str != null) {
            WakelockPlusApi();
        }
    }

    public final void setDescription(String str) {
        this.description = str;
        if (str != null) {
            WakelockPlusApiCodec();
        }
    }

    public final void setIconDrawable(Drawable drawable) {
        ConstraintLayout constraintLayout;
        this.iconDrawable = drawable;
        if (drawable != null) {
            SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
            if (somaCardRecommentationBinding != null && (constraintLayout = somaCardRecommentationBinding.WakelockPlusApiCompanionExternalSyntheticLambda1) != null) {
                ViewExtentionKt.FlutterError(constraintLayout);
            }
            WakelockPlusApiCompanioncodec2();
        }
    }

    public final void setCompleted(Boolean bool) {
        this.isCompleted = bool;
        if (bool != null) {
            ToggleMessageCompanion();
        }
    }

    public final void setTintIconEnabled(Boolean bool) {
        this.isTintIconEnabled = bool;
        if (bool != null) {
            WakelockPlusApiCompanioncodec2();
        }
    }

    public final void setShowArrow(boolean z) {
        this.showArrow = z;
        ArtificialStackFrames();
    }

    public final void setCaptionTextColor(int i) {
        this.captionTextColor = i;
        WakelockPlusApiCompanion();
    }

    public final void setDescriptionTextColor(int i) {
        this.descriptionTextColor = i;
        Messages_gKt();
    }

    public final void setRightIconDrawable(Drawable drawable) {
        this.rightIconDrawable = drawable;
        if (drawable != null) {
            WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
    }

    public final void setIconTransitionName(String str) {
        this.iconTransitionName = str;
        if (str != null) {
            WakelockPlusApiCompanionExternalSyntheticLambda1();
        }
    }

    public final void setContainerTransitionName(String str) {
        this.containerTransitionName = str;
        if (str != null) {
            ToggleMessage();
        }
    }

    public final void setHasNewIndicator(boolean z) {
        this.hasNewIndicator = z;
        SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
        SomaTextView somaTextView = somaCardRecommentationBinding != null ? somaCardRecommentationBinding.FlutterError : null;
        if (somaTextView != null) {
            somaTextView.setVisibility(z ? 0 : 8);
        }
    }

    public final void setHasBorder(boolean z) {
        int i;
        this.hasBorder = z;
        SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
        CardView cardView = somaCardRecommentationBinding != null ? somaCardRecommentationBinding.IsEnabledMessageCompanion : null;
        if (cardView != null) {
            if (z && (i = this.borderColor) != 0) {
                cardView.setCardBackgroundColor(i);
            } else {
                cardView.setCardBackgroundColor(0);
            }
        }
    }

    public final void setBorderColor(int i) {
        this.borderColor = i;
        SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
        CardView cardView = somaCardRecommentationBinding != null ? somaCardRecommentationBinding.IsEnabledMessageCompanion : null;
        if (cardView != null) {
            if (this.hasBorder && i != 0) {
                cardView.setCardBackgroundColor(this.borderColor);
            } else {
                cardView.setCardBackgroundColor(0);
            }
        }
    }

    private final void IsEnabledMessageCompanion(Drawable drawable) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        ShimmerFrameLayout shimmerFrameLayout;
        this.FlutterError = drawable;
        SomaCardRecommentationSkeletonBinding somaCardRecommentationSkeletonBinding = this.IsEnabledMessage;
        if (somaCardRecommentationSkeletonBinding != null && (shimmerFrameLayout = somaCardRecommentationSkeletonBinding.IsEnabledMessage) != null) {
            shimmerFrameLayout.setBackground(drawable);
        }
        SomaCardRecommentationSkeletonBinding somaCardRecommentationSkeletonBinding2 = this.IsEnabledMessage;
        if (somaCardRecommentationSkeletonBinding2 != null && (constraintLayout2 = somaCardRecommentationSkeletonBinding2.IsEnabledMessageCompanion) != null) {
            constraintLayout2.setBackground(drawable);
        }
        SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding == null || (constraintLayout = somaCardRecommentationBinding.ToggleMessageCompanion) == null) {
            return;
        }
        constraintLayout.setBackground(drawable);
    }

    private final void ColorUtilsCompanion(int i) {
        AppCompatImageView appCompatImageView;
        this.ColorUtilsCompanion = i;
        SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
        Drawable background = (somaCardRecommentationBinding == null || (appCompatImageView = somaCardRecommentationBinding.WakelockPlusApiCodec) == null) ? null : appCompatImageView.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i);
        }
    }

    private final void FlutterError(int i) {
        AppCompatImageView appCompatImageView;
        this.ToggleMessageCompanion = i;
        SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
        Drawable background = (somaCardRecommentationBinding == null || (appCompatImageView = somaCardRecommentationBinding.WakelockPlusApiCompanion) == null) ? null : appCompatImageView.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i);
        }
        WakelockPlusApiCompanioncodec2();
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtils() {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        SomaTextView somaTextView3;
        SomaTextView somaTextView4;
        ImageView imageView;
        AppCompatImageView appCompatImageView;
        SomaTextView somaTextView5;
        SomaTextView somaTextView6;
        SomaTextView somaTextView7;
        ConstraintLayout constraintLayout3;
        ConstraintLayout constraintLayout4;
        super.ColorUtils();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    this.IsEnabledMessage = SomaCardRecommentationSkeletonBinding.FlutterError(LayoutInflater.from(this.ColorUtils));
                    return;
                } else {
                    Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
                    return;
                }
            }
            SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
            if (somaCardRecommentationBinding != null && (constraintLayout4 = somaCardRecommentationBinding.ToggleMessageCompanion) != null) {
                constraintLayout4.setContentDescription(getContext().getString(R.string.ColorUtilsCompanion));
            }
            SomaCardRecommentationBinding somaCardRecommentationBinding2 = this.IsEnabledMessageCompanion;
            if (somaCardRecommentationBinding2 != null && (constraintLayout3 = somaCardRecommentationBinding2.WakelockPlusApiCompanionExternalSyntheticLambda1) != null) {
                ViewExtentionKt.ColorUtilsCompanion(constraintLayout3);
            }
            SomaCardRecommentationBinding somaCardRecommentationBinding3 = this.IsEnabledMessageCompanion;
            if (somaCardRecommentationBinding3 != null && (somaTextView7 = somaCardRecommentationBinding3.ColorUtilsCompanion) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaTextView7);
            }
            SomaCardRecommentationBinding somaCardRecommentationBinding4 = this.IsEnabledMessageCompanion;
            if (somaCardRecommentationBinding4 != null && (somaTextView6 = somaCardRecommentationBinding4.ArtificialStackFrames) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaTextView6);
            }
            SomaCardRecommentationBinding somaCardRecommentationBinding5 = this.IsEnabledMessageCompanion;
            if (somaCardRecommentationBinding5 != null && (somaTextView5 = somaCardRecommentationBinding5.ToggleMessage) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaTextView5);
            }
            SomaCardRecommentationBinding somaCardRecommentationBinding6 = this.IsEnabledMessageCompanion;
            if (somaCardRecommentationBinding6 != null && (appCompatImageView = somaCardRecommentationBinding6.WakelockPlusApiCompanioncodec2) != null) {
                ViewExtentionKt.ColorUtilsCompanion(appCompatImageView);
            }
            SomaCardRecommentationBinding somaCardRecommentationBinding7 = this.IsEnabledMessageCompanion;
            if (somaCardRecommentationBinding7 != null && (imageView = somaCardRecommentationBinding7.WakelockPlusApiCompanionExternalSyntheticLambda0) != null) {
                ViewExtentionKt.FlutterError(imageView);
            }
            SomaCardRecommentationBinding somaCardRecommentationBinding8 = this.IsEnabledMessageCompanion;
            if (somaCardRecommentationBinding8 == null || (somaTextView4 = somaCardRecommentationBinding8.Messages_gKt) == null) {
                return;
            }
            ViewExtentionKt.FlutterError(somaTextView4);
            return;
        }
        if (getTitle() != null) {
            String title = getTitle();
            if (title == null || title.length() == 0) {
                SomaCardRecommentationBinding somaCardRecommentationBinding9 = this.IsEnabledMessageCompanion;
                if (somaCardRecommentationBinding9 != null && (somaTextView = somaCardRecommentationBinding9.ArtificialStackFrames) != null) {
                    ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
                }
            } else {
                SomaCardRecommentationBinding somaCardRecommentationBinding10 = this.IsEnabledMessageCompanion;
                if (somaCardRecommentationBinding10 != null && (somaTextView3 = somaCardRecommentationBinding10.ArtificialStackFrames) != null) {
                    ViewExtentionKt.FlutterError(somaTextView3);
                }
                SomaCardRecommentationBinding somaCardRecommentationBinding11 = this.IsEnabledMessageCompanion;
                if (somaCardRecommentationBinding11 != null && (somaTextView2 = somaCardRecommentationBinding11.ArtificialStackFrames) != null) {
                    somaTextView2.setText(getTitle());
                }
            }
        }
        if (this.caption != null) {
            WakelockPlusApi();
        }
        if (this.description != null) {
            WakelockPlusApiCodec();
        }
        if (this.iconDrawable != null) {
            SomaCardRecommentationBinding somaCardRecommentationBinding12 = this.IsEnabledMessageCompanion;
            if (somaCardRecommentationBinding12 != null && (constraintLayout2 = somaCardRecommentationBinding12.WakelockPlusApiCompanionExternalSyntheticLambda1) != null) {
                ViewExtentionKt.FlutterError(constraintLayout2);
            }
            WakelockPlusApiCompanioncodec2();
        }
        if (this.isCompleted != null) {
            ToggleMessageCompanion();
        }
        if (this.rightIconDrawable != null) {
            WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
        if (this.iconTransitionName != null) {
            WakelockPlusApiCompanionExternalSyntheticLambda1();
        }
        if (this.containerTransitionName != null) {
            ToggleMessage();
        }
        if (this.isTintIconEnabled != null) {
            WakelockPlusApiCompanioncodec2();
        }
        ArtificialStackFrames();
        WakelockPlusApiCompanion();
        Messages_gKt();
        int i2 = (int) this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        SomaCardRecommentationBinding somaCardRecommentationBinding13 = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding13 == null || (constraintLayout = somaCardRecommentationBinding13.ToggleMessageCompanion) == null) {
            return;
        }
        constraintLayout.setPadding(0, i2, 0, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessage() {
        super.IsEnabledMessage();
        IsEnabledMessageCompanion(this.FlutterError);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError() {
        int i;
        SomaTextView somaTextView;
        super.FlutterError();
        IsEnabledMessageCompanion(this.FlutterError);
        ColorUtilsCompanion(this.ColorUtilsCompanion);
        FlutterError(this.ToggleMessageCompanion);
        WakelockPlusApiCompanion();
        int i2 = this.WakelockPlusApiCompanion;
        this.WakelockPlusApiCompanion = i2;
        SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding != null && (somaTextView = somaCardRecommentationBinding.ArtificialStackFrames) != null) {
            somaTextView.setTextColor(i2);
        }
        SomaCardRecommentationBinding somaCardRecommentationBinding2 = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding2 != null) {
            CardView cardView = somaCardRecommentationBinding2.IsEnabledMessageCompanion;
        }
        if (this.hasBorder && (i = this.borderColor) != 0) {
            setCardBackgroundColor(i);
        }
        Messages_gKt();
        ArtificialStackFrames();
        WakelockPlusApiCompanionExternalSyntheticLambda0();
        WakelockPlusApiCompanionExternalSyntheticLambda1();
        ToggleMessage();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError(AttributeSet p0) {
        ConstraintLayout constraintLayout;
        AppCompatImageView appCompatImageView;
        SomaTextView somaTextView;
        super.FlutterError(p0);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable._init_lambda2, getDefStyleAttr(), getDefStyleRes());
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.getActivityResultRegistry));
        setDescription(typedArrayObtainStyledAttributes.getString(R.styleable._init_lambda5));
        setCaption(typedArrayObtainStyledAttributes.getString(R.styleable.accessensureViewModelStore));
        setIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.addObserverForBackInvokerlambda7));
        this.Messages_gKt = typedArrayObtainStyledAttributes.getColor(R.styleable.addMenuProvider, 0);
        this.WakelockPlusApi = typedArrayObtainStyledAttributes.getColor(R.styleable.addOnNewIntentListener, 0);
        setCompleted(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R.styleable.accessonBackPresseds1027565324, false)));
        setTintIconEnabled(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(R.styleable.addObserverForBackInvoker, true)));
        setShowArrow(typedArrayObtainStyledAttributes.getBoolean(R.styleable.addOnConfigurationChangedListener, true));
        setRightIconDrawable(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ensureViewModelStore));
        setIconTransitionName(typedArrayObtainStyledAttributes.getString(R.styleable.createFullyDrawnExecutor));
        setContainerTransitionName(typedArrayObtainStyledAttributes.getString(R.styleable._init_lambda4));
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.accessaddObserverForBackInvoker, 0));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            setCaptionTextColor(numValueOf.intValue());
        }
        Integer numValueOf2 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.accessgetReportFullyDrawnExecutorp, 0));
        if (numValueOf2.intValue() == 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            setDescriptionTextColor(numValueOf2.intValue());
        }
        Integer numValueOf3 = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.menuHostHelperlambda0, 0));
        if (numValueOf3.intValue() == 0) {
            numValueOf3 = null;
        }
        if (numValueOf3 != null) {
            setBorderColor(numValueOf3.intValue());
        }
        IsEnabledMessageCompanion(typedArrayObtainStyledAttributes.getDrawable(R.styleable.getSavedStateRegistryControllerannotations));
        ColorUtilsCompanion(typedArrayObtainStyledAttributes.getColor(R.styleable.addMenuProvider, 0));
        FlutterError(typedArrayObtainStyledAttributes.getColor(R.styleable.addOnNewIntentListener, 0));
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.addOnPictureInPictureModeChangedListener, 0);
        this.WakelockPlusApiCompanion = color;
        SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding != null && (somaTextView = somaCardRecommentationBinding.ArtificialStackFrames) != null) {
            somaTextView.setTextColor(color);
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.addOnMultiWindowModeChangedListener, 0);
        this.ToggleMessage = color2;
        SomaCardRecommentationBinding somaCardRecommentationBinding2 = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding2 != null && (appCompatImageView = somaCardRecommentationBinding2.WakelockPlusApiCompanioncodec2) != null) {
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, color2);
        }
        setCaptionTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.getOnBackPressedDispatcherannotations, 0));
        setDescriptionTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.addContentView, 0));
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.addOnContextAvailableListener, 0.0f);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = dimension;
        SomaCardRecommentationBinding somaCardRecommentationBinding3 = this.IsEnabledMessageCompanion;
        if ((somaCardRecommentationBinding3 != null ? somaCardRecommentationBinding3.ToggleMessageCompanion : null) != null) {
            int i = (int) dimension;
            SomaCardRecommentationBinding somaCardRecommentationBinding4 = this.IsEnabledMessageCompanion;
            if (somaCardRecommentationBinding4 != null && (constraintLayout = somaCardRecommentationBinding4.ToggleMessageCompanion) != null) {
                constraintLayout.setPadding(0, i, 0, i);
            }
        }
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void WakelockPlusApiCompanioncodec2() {
        SomaCardRecommentationBinding somaCardRecommentationBinding;
        AppCompatImageView appCompatImageView;
        Drawable drawable = this.iconDrawable;
        if (drawable == null || (somaCardRecommentationBinding = this.IsEnabledMessageCompanion) == null || (appCompatImageView = somaCardRecommentationBinding.ColorUtils) == null) {
            return;
        }
        if (Intrinsics.areEqual(this.isTintIconEnabled, Boolean.FALSE)) {
            appCompatImageView.clearColorFilter();
        } else {
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, this.ToggleMessageCompanion);
        }
        appCompatImageView.setImageDrawable(drawable);
    }

    private final void WakelockPlusApiCodec() {
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        SomaTextView somaTextView3;
        String str = this.description;
        if (str == null || str.length() == 0) {
            SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
            if (somaCardRecommentationBinding == null || (somaTextView = somaCardRecommentationBinding.ToggleMessage) == null) {
                return;
            }
            ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
            return;
        }
        SomaCardRecommentationBinding somaCardRecommentationBinding2 = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding2 != null && (somaTextView3 = somaCardRecommentationBinding2.ToggleMessage) != null) {
            ViewExtentionKt.FlutterError(somaTextView3);
        }
        SomaCardRecommentationBinding somaCardRecommentationBinding3 = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding3 == null || (somaTextView2 = somaCardRecommentationBinding3.ToggleMessage) == null) {
            return;
        }
        somaTextView2.setText(this.description);
    }

    private final void WakelockPlusApi() {
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        SomaTextView somaTextView3;
        String str = this.caption;
        if (str == null || str.length() == 0) {
            SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
            if (somaCardRecommentationBinding == null || (somaTextView = somaCardRecommentationBinding.ColorUtilsCompanion) == null) {
                return;
            }
            ViewExtentionKt.IsEnabledMessageCompanion(somaTextView);
            return;
        }
        SomaCardRecommentationBinding somaCardRecommentationBinding2 = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding2 != null && (somaTextView3 = somaCardRecommentationBinding2.ColorUtilsCompanion) != null) {
            ViewExtentionKt.FlutterError(somaTextView3);
        }
        SomaCardRecommentationBinding somaCardRecommentationBinding3 = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding3 == null || (somaTextView2 = somaCardRecommentationBinding3.ColorUtilsCompanion) == null) {
            return;
        }
        somaTextView2.setText(this.caption);
    }

    private final void ToggleMessageCompanion() {
        SomaCardRecommentationBinding somaCardRecommentationBinding;
        AppCompatImageView appCompatImageView;
        if (!Intrinsics.areEqual(this.isCompleted, Boolean.TRUE) || (somaCardRecommentationBinding = this.IsEnabledMessageCompanion) == null || (appCompatImageView = somaCardRecommentationBinding.WakelockPlusApiCompanion) == null) {
            return;
        }
        ViewExtentionKt.FlutterError(appCompatImageView);
    }

    private final void WakelockPlusApiCompanion() {
        SomaCardRecommentationBinding somaCardRecommentationBinding;
        SomaTextView somaTextView;
        if (this.captionTextColor == 0 || (somaCardRecommentationBinding = this.IsEnabledMessageCompanion) == null || (somaTextView = somaCardRecommentationBinding.ColorUtilsCompanion) == null) {
            return;
        }
        somaTextView.setTextColor(this.captionTextColor);
    }

    private final void Messages_gKt() {
        SomaCardRecommentationBinding somaCardRecommentationBinding;
        SomaTextView somaTextView;
        if (this.descriptionTextColor == 0 || (somaCardRecommentationBinding = this.IsEnabledMessageCompanion) == null || (somaTextView = somaCardRecommentationBinding.ToggleMessage) == null) {
            return;
        }
        somaTextView.setTextColor(this.descriptionTextColor);
    }

    private final void ArtificialStackFrames() {
        AppCompatImageView appCompatImageView;
        int i = this.ToggleMessage;
        this.ToggleMessage = i;
        SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding != null && (appCompatImageView = somaCardRecommentationBinding.WakelockPlusApiCompanioncodec2) != null) {
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, i);
        }
        SomaCardRecommentationBinding somaCardRecommentationBinding2 = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding2 != null) {
            AppCompatImageView appCompatImageView2 = somaCardRecommentationBinding2.WakelockPlusApiCompanioncodec2;
        }
        setVisibility(this.showArrow ? 0 : 4);
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        AppCompatImageView appCompatImageView;
        Drawable drawable;
        SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding == null || (appCompatImageView = somaCardRecommentationBinding.WakelockPlusApiCompanioncodec2) == null || (drawable = this.rightIconDrawable) == null) {
            return;
        }
        appCompatImageView.setImageDrawable(drawable);
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        ConstraintLayout constraintLayout;
        String str;
        SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding == null || (constraintLayout = somaCardRecommentationBinding.WakelockPlusApiCompanionExternalSyntheticLambda1) == null || (str = this.iconTransitionName) == null) {
            return;
        }
        constraintLayout.setTransitionName(str);
    }

    private final void ToggleMessage() {
        ConstraintLayout constraintLayout;
        String str;
        SomaCardRecommentationBinding somaCardRecommentationBinding = this.IsEnabledMessageCompanion;
        if (somaCardRecommentationBinding == null || (constraintLayout = somaCardRecommentationBinding.ToggleMessageCompanion) == null || (str = this.containerTransitionName) == null) {
            return;
        }
        constraintLayout.setTransitionName(str);
    }

    /* JADX INFO: renamed from: isTintIconEnabled, reason: from getter */
    public final Boolean getIsTintIconEnabled() {
        return this.isTintIconEnabled;
    }

    /* JADX INFO: renamed from: isCompleted, reason: from getter */
    public final Boolean getIsCompleted() {
        return this.isCompleted;
    }

    public final boolean getShowArrow() {
        return this.showArrow;
    }

    public final Drawable getRightIconDrawable() {
        return this.rightIconDrawable;
    }

    public final String getIconTransitionName() {
        return this.iconTransitionName;
    }

    public final Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    public final boolean getHasNewIndicator() {
        return this.hasNewIndicator;
    }

    public final boolean getHasBorder() {
        return this.hasBorder;
    }

    public final int getDescriptionTextColor() {
        return this.descriptionTextColor;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getContainerTransitionName() {
        return this.containerTransitionName;
    }

    public final int getCaptionTextColor() {
        return this.captionTextColor;
    }

    public final String getCaption() {
        return this.caption;
    }

    public final int getBorderColor() {
        return this.borderColor;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardRecommendation(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardRecommendation(Context context, AttributeSet attributeSet) {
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
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardRecommendation(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
