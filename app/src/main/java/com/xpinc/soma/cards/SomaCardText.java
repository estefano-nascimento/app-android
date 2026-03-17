package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.callback.Callback;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.cards.databinding.SomaCardTextBinding;
import com.xpinc.soma.cards.databinding.SomaCardTextSkeletonBinding;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\rR\u0014\u0010\f\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR.\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R.\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u0010*\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R*\u0010.\u001a\u00020-2\u0006\u0010\u001c\u001a\u00020-8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R.\u00104\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010%\u001a\u0004\b5\u0010'\"\u0004\b6\u0010)R*\u00107\u001a\u00020-2\u0006\u0010\u001c\u001a\u00020-8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010/\u001a\u0004\b8\u00101\"\u0004\b9\u00103R\"\u0010:\u001a\u00020-8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010/\u001a\u0004\b;\u00101\"\u0004\b<\u00103R.\u0010=\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010%\u001a\u0004\b>\u0010'\"\u0004\b?\u0010)R*\u0010@\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER.\u0010F\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010\u001e\u001a\u0004\bG\u0010 \"\u0004\bH\u0010\"R.\u0010I\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010\u001e\u001a\u0004\bJ\u0010 \"\u0004\bK\u0010\"R.\u0010L\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u0010%\u001a\u0004\bM\u0010'\"\u0004\bN\u0010)R.\u0010O\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u0010\u001e\u001a\u0004\bP\u0010 \"\u0004\bQ\u0010\"R.\u0010R\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010%\u001a\u0004\bS\u0010'\"\u0004\bT\u0010)R.\u0010U\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010\u001e\u001a\u0004\bV\u0010 \"\u0004\bW\u0010\"R.\u0010X\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010%\u001a\u0004\bY\u0010'\"\u0004\bZ\u0010)R(\u0010[\u001a\u0004\u0018\u00010#2\b\u0010\u0003\u001a\u0004\u0018\u00010#8\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u000f\u0010%\"\u0004\b\u000e\u0010)R$\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\\\u0010A\"\u0004\b[\u0010ER\u0016\u0010\u0019\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b\u0011\u0010AR\u0016\u0010\u0011\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b[\u0010AR\u0016\u0010\u0015\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b]\u0010AR$\u0010\\\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068\u0002@CX\u0083\u000e¢\u0006\f\n\u0004\b\u000e\u0010A\"\u0004\b\u000f\u0010ER\u0016\u0010]\u001a\u00020\u00068\u0002@CX\u0083\f¢\u0006\u0006\n\u0004\b\u0017\u0010AR:\u0010_\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010^2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010^8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR:\u0010e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010^2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010^8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\be\u0010`\u001a\u0004\bf\u0010b\"\u0004\bg\u0010dR:\u0010h\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010^2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010^8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bh\u0010`\u001a\u0004\bi\u0010b\"\u0004\bj\u0010dR:\u0010k\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010^2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010^8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bk\u0010`\u001a\u0004\bl\u0010b\"\u0004\bm\u0010dR:\u0010n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010^2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010^8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bn\u0010`\u001a\u0004\bo\u0010b\"\u0004\bp\u0010d"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardText;", "Lcom/xpinc/soma/cards/SomaCard;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtils", "()V", "IsEnabledMessage", "FlutterError", "(Landroid/util/AttributeSet;)V", "Messages_gKt", "Landroid/view/ContextThemeWrapper;", "Landroid/view/ContextThemeWrapper;", "Lcom/xpinc/soma/cards/databinding/SomaCardTextBinding;", "ToggleMessage", "Lcom/xpinc/soma/cards/databinding/SomaCardTextBinding;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardTextSkeletonBinding;", "ToggleMessageCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardTextSkeletonBinding;", "", "value", "description", "Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "subtitleIcon", "Landroid/graphics/drawable/Drawable;", "getSubtitleIcon", "()Landroid/graphics/drawable/Drawable;", "setSubtitleIcon", "(Landroid/graphics/drawable/Drawable;)V", "errorIcon", "getErrorIcon", "setErrorIcon", "", "hasCloseIcon", "Z", "getHasCloseIcon", "()Z", "setHasCloseIcon", "(Z)V", "backgroundIcon", "getBackgroundIcon", "setBackgroundIcon", "hasNewIndicator", "getHasNewIndicator", "setHasNewIndicator", "hasBorder", "getHasBorder", "setHasBorder", "linkIcon", "getLinkIcon", "setLinkIcon", "colorSubtitleCardText", "I", "getColorSubtitleCardText", "()I", "setColorSubtitleCardText", "(I)V", "linkText", "getLinkText", "setLinkText", "buttonSecondaryText", "getButtonSecondaryText", "setButtonSecondaryText", "buttonSecondaryIcon", "getButtonSecondaryIcon", "setButtonSecondaryIcon", "buttonGhostLeftText", "getButtonGhostLeftText", "setButtonGhostLeftText", "buttonGhostLeftIcon", "getButtonGhostLeftIcon", "setButtonGhostLeftIcon", "buttonGhostRightText", "getButtonGhostRightText", "setButtonGhostRightText", "buttonGhostRightIcon", "getButtonGhostRightIcon", "setButtonGhostRightIcon", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "WakelockPlusApi", "Lkotlin/Function0;", "closeIconAction", "Lkotlin/jvm/functions/Function0;", "getCloseIconAction", "()Lkotlin/jvm/functions/Function0;", "setCloseIconAction", "(Lkotlin/jvm/functions/Function0;)V", "linkTextAction", "getLinkTextAction", "setLinkTextAction", "secondaryButtonAction", "getSecondaryButtonAction", "setSecondaryButtonAction", "leftGhostButtonAction", "getLeftGhostButtonAction", "setLeftGhostButtonAction", "rightGhostButtonAction", "getRightGhostButtonAction", "setRightGhostButtonAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardText extends SomaCard {
    private final ContextThemeWrapper ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private Drawable ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private SomaCardTextBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private SomaCardTextSkeletonBinding FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;
    private Drawable backgroundIcon;
    private Drawable buttonGhostLeftIcon;
    private String buttonGhostLeftText;
    private Drawable buttonGhostRightIcon;
    private String buttonGhostRightText;
    private Drawable buttonSecondaryIcon;
    private String buttonSecondaryText;
    private Function0<Unit> closeIconAction;
    private int colorSubtitleCardText;
    private String description;
    private Drawable errorIcon;
    private boolean hasBorder;
    private boolean hasCloseIcon;
    private boolean hasNewIndicator;
    private Function0<Unit> leftGhostButtonAction;
    private Drawable linkIcon;
    private String linkText;
    private Function0<Unit> linkTextAction;
    private Function0<Unit> rightGhostButtonAction;
    private Function0<Unit> secondaryButtonAction;
    private Drawable subtitleIcon;

    public /* synthetic */ SomaCardText(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? androidx.cardview.R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.Messages_gKt : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2, R.layout.INotificationSideChannelDefault, R.layout.ITrustedWebActivityServiceStubProxy);
        Intrinsics.checkNotNullParameter(context, "");
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i2);
        this.ColorUtils = contextThemeWrapper;
        this.IsEnabledMessageCompanion = SomaCardTextBinding.IsEnabledMessageCompanion(LayoutInflater.from(contextThemeWrapper));
        FlutterError(attributeSet);
    }

    public final void setDescription(String str) {
        SomaCardTextBinding somaCardTextBinding;
        SomaTextView somaTextView;
        this.description = str;
        if (str == null || (somaCardTextBinding = this.IsEnabledMessageCompanion) == null || (somaTextView = somaCardTextBinding.IsEnabledMessageCompanion) == null) {
            return;
        }
        somaTextView.setText(str);
    }

    public final void setSubtitleIcon(Drawable drawable) {
        this.subtitleIcon = drawable;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        AppCompatImageView appCompatImageView = somaCardTextBinding != null ? somaCardTextBinding.ICustomTabsCallbackDefault : null;
        if (appCompatImageView != null) {
            if (drawable != null) {
                ViewExtentionKt.FlutterError(appCompatImageView);
                appCompatImageView.setImageDrawable(drawable);
            } else {
                ViewExtentionKt.IsEnabledMessageCompanion(appCompatImageView);
            }
        }
    }

    public final void setErrorIcon(Drawable drawable) {
        ImageView imageView;
        this.errorIcon = drawable;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding == null || (imageView = somaCardTextBinding.WakelockPlusApi) == null) {
            return;
        }
        imageView.setImageDrawable(this.errorIcon);
    }

    public final void setHasCloseIcon(boolean z) {
        AppCompatImageView appCompatImageView;
        this.hasCloseIcon = z;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding == null || (appCompatImageView = somaCardTextBinding.FlutterError) == null) {
            return;
        }
        appCompatImageView.setVisibility(z ? 0 : 8);
    }

    public final void setBackgroundIcon(Drawable drawable) {
        AppCompatImageView appCompatImageView;
        this.backgroundIcon = drawable;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding == null || (appCompatImageView = somaCardTextBinding.WakelockPlusApiCompanionExternalSyntheticLambda0) == null) {
            return;
        }
        appCompatImageView.setBackground(drawable);
    }

    public final void setHasNewIndicator(boolean z) {
        SomaTextView somaTextView;
        this.hasNewIndicator = z;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding == null || (somaTextView = somaCardTextBinding.ArtificialStackFrames) == null) {
            return;
        }
        somaTextView.setVisibility(z ? 0 : 8);
    }

    public final void setLinkIcon(Drawable drawable) {
        SomaCardTextBinding somaCardTextBinding;
        LinkText linkText;
        this.linkIcon = drawable;
        if (drawable == null || (somaCardTextBinding = this.IsEnabledMessageCompanion) == null || (linkText = somaCardTextBinding.WakelockPlusApiCodec) == null) {
            return;
        }
        linkText.setIconDrawable(drawable);
    }

    public final void setColorSubtitleCardText(int i) {
        SomaTextView somaTextView;
        this.colorSubtitleCardText = i;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding == null || (somaTextView = somaCardTextBinding.WakelockPlusApiCompanionExternalSyntheticLambda1) == null) {
            return;
        }
        somaTextView.setTextColor(i);
    }

    public final void setLinkText(String str) {
        this.linkText = str;
        Messages_gKt();
    }

    public final void setButtonSecondaryText(String str) {
        this.buttonSecondaryText = str;
        Messages_gKt();
    }

    public final void setButtonSecondaryIcon(Drawable drawable) {
        SomaCardTextBinding somaCardTextBinding;
        SomaButton somaButton;
        this.buttonSecondaryIcon = drawable;
        if (drawable == null || (somaCardTextBinding = this.IsEnabledMessageCompanion) == null || (somaButton = somaCardTextBinding.WakelockPlusApiCompanioncodec2) == null) {
            return;
        }
        somaButton.setIcon(drawable);
    }

    public final void setButtonGhostLeftText(String str) {
        this.buttonGhostLeftText = str;
        Messages_gKt();
    }

    public final void setButtonGhostLeftIcon(Drawable drawable) {
        SomaCardTextBinding somaCardTextBinding;
        SomaButton somaButton;
        this.buttonGhostLeftIcon = drawable;
        if (drawable == null || (somaCardTextBinding = this.IsEnabledMessageCompanion) == null || (somaButton = somaCardTextBinding.ToggleMessageCompanion) == null) {
            return;
        }
        somaButton.setIcon(drawable);
    }

    public final void setButtonGhostRightText(String str) {
        this.buttonGhostRightText = str;
        Messages_gKt();
    }

    public final void setButtonGhostRightIcon(Drawable drawable) {
        SomaCardTextBinding somaCardTextBinding;
        SomaButton somaButton;
        this.buttonGhostRightIcon = drawable;
        if (drawable == null || (somaCardTextBinding = this.IsEnabledMessageCompanion) == null || (somaButton = somaCardTextBinding.ToggleMessage) == null) {
            return;
        }
        somaButton.setIcon(drawable);
    }

    private final void IsEnabledMessage(Drawable drawable) {
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        ShimmerFrameLayout shimmerFrameLayout;
        this.ColorUtilsCompanion = drawable;
        SomaCardTextSkeletonBinding somaCardTextSkeletonBinding = this.FlutterError;
        if (somaCardTextSkeletonBinding != null && (shimmerFrameLayout = somaCardTextSkeletonBinding.FlutterError) != null) {
            shimmerFrameLayout.setBackground(drawable);
        }
        SomaCardTextSkeletonBinding somaCardTextSkeletonBinding2 = this.FlutterError;
        if (somaCardTextSkeletonBinding2 != null && (constraintLayout2 = somaCardTextSkeletonBinding2.ColorUtilsCompanion) != null) {
            constraintLayout2.setBackground(drawable);
        }
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding == null || (constraintLayout = somaCardTextBinding.ColorUtilsCompanion) == null) {
            return;
        }
        constraintLayout.setBackground(drawable);
    }

    private final void ColorUtilsCompanion(int i) {
        ImageView imageView;
        AppCompatImageView appCompatImageView;
        this.IsEnabledMessage = i;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding != null && (appCompatImageView = somaCardTextBinding.WakelockPlusApiCompanionExternalSyntheticLambda0) != null) {
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, i);
        }
        SomaCardTextBinding somaCardTextBinding2 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding2 == null || (imageView = somaCardTextBinding2.WakelockPlusApi) == null) {
            return;
        }
        ImageViewExtensionsKt.IsEnabledMessage(imageView, i);
    }

    private final void FlutterError(int i) {
        SomaCardTextBinding somaCardTextBinding;
        CardView cardView;
        this.WakelockPlusApiCompanion = i;
        if (!this.hasBorder || (somaCardTextBinding = this.IsEnabledMessageCompanion) == null || (cardView = somaCardTextBinding.ColorUtils) == null) {
            return;
        }
        cardView.setCardBackgroundColor(i);
    }

    public final void setCloseIconAction(final Function0<Unit> function0) {
        AppCompatImageView appCompatImageView;
        this.closeIconAction = function0;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding == null || (appCompatImageView = somaCardTextBinding.FlutterError) == null) {
            return;
        }
        appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardText$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardText.IsEnabledMessageCompanion(function0, view);
            }
        });
    }

    public final void setLinkTextAction(final Function0<Unit> function0) {
        LinkText linkText;
        this.linkTextAction = function0;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding == null || (linkText = somaCardTextBinding.WakelockPlusApiCodec) == null) {
            return;
        }
        linkText.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardText$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardText.FlutterError(function0, view);
            }
        });
    }

    public final void setSecondaryButtonAction(final Function0<Unit> function0) {
        SomaButton somaButton;
        this.secondaryButtonAction = function0;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding == null || (somaButton = somaCardTextBinding.WakelockPlusApiCompanioncodec2) == null) {
            return;
        }
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardText$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardText.ColorUtilsCompanion(function0, view);
            }
        });
    }

    public final void setLeftGhostButtonAction(final Function0<Unit> function0) {
        SomaButton somaButton;
        this.leftGhostButtonAction = function0;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding == null || (somaButton = somaCardTextBinding.ToggleMessageCompanion) == null) {
            return;
        }
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardText$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardText.Messages_gKt(function0, view);
            }
        });
    }

    public final void setRightGhostButtonAction(final Function0<Unit> function0) {
        SomaButton somaButton;
        this.rightGhostButtonAction = function0;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding == null || (somaButton = somaCardTextBinding.ToggleMessage) == null) {
            return;
        }
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardText$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardText.IsEnabledMessage(function0, view);
            }
        });
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtils() {
        AppCompatImageView appCompatImageView;
        SomaButton somaButton;
        SomaButton somaButton2;
        SomaButton somaButton3;
        LinkText linkText;
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        AppCompatImageView appCompatImageView2;
        AppCompatImageView appCompatImageView3;
        SomaTextView somaTextView3;
        SomaTextView somaTextView4;
        SomaTextView somaTextView5;
        AppCompatImageView appCompatImageView4;
        LinkText linkText2;
        AppCompatImageView appCompatImageView5;
        SomaTextView somaTextView6;
        AppCompatImageView appCompatImageView6;
        SomaTextView somaTextView7;
        SomaTextView somaTextView8;
        SomaTextView somaTextView9;
        AppCompatImageView appCompatImageView7;
        super.ColorUtils();
        int i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    this.FlutterError = SomaCardTextSkeletonBinding.FlutterError(LayoutInflater.from(this.ColorUtils));
                    return;
                } else {
                    Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
                    return;
                }
            }
            SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding != null && (appCompatImageView7 = somaCardTextBinding.WakelockPlusApiCompanionExternalSyntheticLambda0) != null) {
                ViewExtentionKt.ColorUtilsCompanion(appCompatImageView7);
            }
            SomaCardTextBinding somaCardTextBinding2 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding2 != null && (somaTextView9 = somaCardTextBinding2._BOUNDARY) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaTextView9);
            }
            SomaCardTextBinding somaCardTextBinding3 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding3 != null && (somaTextView8 = somaCardTextBinding3.WakelockPlusApiCompanionExternalSyntheticLambda1) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaTextView8);
            }
            SomaCardTextBinding somaCardTextBinding4 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding4 != null && (somaTextView7 = somaCardTextBinding4.IsEnabledMessageCompanion) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaTextView7);
            }
            SomaCardTextBinding somaCardTextBinding5 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding5 != null && (appCompatImageView6 = somaCardTextBinding5.ICustomTabsCallbackDefault) != null) {
                ViewExtentionKt.ColorUtilsCompanion(appCompatImageView6);
            }
            SomaCardTextBinding somaCardTextBinding6 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding6 != null && (somaTextView6 = somaCardTextBinding6.ArtificialStackFrames) != null) {
                ViewExtentionKt.ColorUtilsCompanion(somaTextView6);
            }
            SomaCardTextBinding somaCardTextBinding7 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding7 != null && (appCompatImageView5 = somaCardTextBinding7.FlutterError) != null) {
                ViewExtentionKt.ColorUtilsCompanion(appCompatImageView5);
            }
            SomaCardTextBinding somaCardTextBinding8 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding8 != null && (linkText2 = somaCardTextBinding8.WakelockPlusApiCodec) != null) {
                ViewExtentionKt.ColorUtilsCompanion(linkText2);
            }
            SomaCardTextBinding somaCardTextBinding9 = this.IsEnabledMessageCompanion;
            ImageView imageView = somaCardTextBinding9 != null ? somaCardTextBinding9.WakelockPlusApi : null;
            Drawable drawable = this.errorIcon;
            if (imageView != null) {
                if (drawable != null) {
                    ViewExtentionKt.FlutterError(imageView);
                    imageView.setImageDrawable(drawable);
                    return;
                } else {
                    ViewExtentionKt.IsEnabledMessageCompanion(imageView);
                    return;
                }
            }
            return;
        }
        SomaCardTextBinding somaCardTextBinding10 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding10 != null && (appCompatImageView4 = somaCardTextBinding10.WakelockPlusApiCompanionExternalSyntheticLambda0) != null) {
            ViewExtentionKt.FlutterError(appCompatImageView4);
        }
        SomaCardTextBinding somaCardTextBinding11 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding11 != null && (somaTextView5 = somaCardTextBinding11._BOUNDARY) != null) {
            ViewExtentionKt.FlutterError(somaTextView5);
        }
        SomaCardTextBinding somaCardTextBinding12 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding12 != null && (somaTextView4 = somaCardTextBinding12.WakelockPlusApiCompanionExternalSyntheticLambda1) != null) {
            ViewExtentionKt.FlutterError(somaTextView4);
        }
        SomaCardTextBinding somaCardTextBinding13 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding13 != null && (somaTextView3 = somaCardTextBinding13.IsEnabledMessageCompanion) != null) {
            ViewExtentionKt.FlutterError(somaTextView3);
        }
        SomaCardTextBinding somaCardTextBinding14 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding14 != null && (appCompatImageView3 = somaCardTextBinding14.ICustomTabsCallbackDefault) != null) {
            ViewExtentionKt.FlutterError(appCompatImageView3);
        }
        SomaCardTextBinding somaCardTextBinding15 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding15 != null && (appCompatImageView2 = somaCardTextBinding15.FlutterError) != null) {
            appCompatImageView2.setVisibility(this.hasCloseIcon ? 0 : 8);
        }
        SomaCardTextBinding somaCardTextBinding16 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding16 != null && (somaTextView2 = somaCardTextBinding16.ArtificialStackFrames) != null) {
            somaTextView2.setVisibility(this.hasNewIndicator ? 0 : 8);
        }
        SomaCardTextBinding somaCardTextBinding17 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding17 != null && (somaTextView = somaCardTextBinding17.IsEnabledMessageCompanion) != null) {
            somaTextView.setText(this.description);
        }
        SomaCardTextBinding somaCardTextBinding18 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding18 != null && (linkText = somaCardTextBinding18.WakelockPlusApiCodec) != null) {
            linkText.setIconDrawable(this.linkIcon);
        }
        SomaCardTextBinding somaCardTextBinding19 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding19 != null && (somaButton3 = somaCardTextBinding19.WakelockPlusApiCompanioncodec2) != null) {
            somaButton3.setIcon(this.buttonSecondaryIcon);
        }
        SomaCardTextBinding somaCardTextBinding20 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding20 != null && (somaButton2 = somaCardTextBinding20.ToggleMessageCompanion) != null) {
            somaButton2.setIcon(this.buttonGhostLeftIcon);
        }
        SomaCardTextBinding somaCardTextBinding21 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding21 != null && (somaButton = somaCardTextBinding21.ToggleMessage) != null) {
            somaButton.setIcon(this.buttonGhostRightIcon);
        }
        SomaCardTextBinding somaCardTextBinding22 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding22 != null && (appCompatImageView = somaCardTextBinding22.WakelockPlusApiCompanionExternalSyntheticLambda0) != null) {
            appCompatImageView.setBackground(this.backgroundIcon);
        }
        Messages_gKt();
        SomaCardTextBinding somaCardTextBinding23 = this.IsEnabledMessageCompanion;
        ImageView imageView2 = somaCardTextBinding23 != null ? somaCardTextBinding23.ICustomTabsCallbackDefault : null;
        Drawable drawable2 = this.subtitleIcon;
        if (imageView2 != null) {
            if (drawable2 != null) {
                ViewExtentionKt.FlutterError(imageView2);
                imageView2.setImageDrawable(drawable2);
            } else {
                ViewExtentionKt.IsEnabledMessageCompanion(imageView2);
            }
        }
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessage() {
        super.IsEnabledMessage();
        IsEnabledMessage(this.ColorUtilsCompanion);
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError() {
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        super.FlutterError();
        IsEnabledMessage(this.ColorUtilsCompanion);
        ColorUtilsCompanion(this.IsEnabledMessage);
        int i = this.ToggleMessageCompanion;
        this.ToggleMessageCompanion = i;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding != null && (somaTextView2 = somaCardTextBinding._BOUNDARY) != null) {
            somaTextView2.setTextColor(i);
        }
        int i2 = this.Messages_gKt;
        this.Messages_gKt = i2;
        SomaCardTextBinding somaCardTextBinding2 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding2 != null && (somaTextView = somaCardTextBinding2.IsEnabledMessageCompanion) != null) {
            somaTextView.setTextColor(i2);
        }
        int i3 = this.ToggleMessage;
        this.ToggleMessage = i3;
        SomaCardTextBinding somaCardTextBinding3 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding3 != null && (appCompatImageView2 = somaCardTextBinding3.ICustomTabsCallbackDefault) != null) {
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView2, i3);
        }
        FlutterError(this.WakelockPlusApiCompanion);
        setColorSubtitleCardText(this.colorSubtitleCardText);
        int i4 = this.WakelockPlusApi;
        this.WakelockPlusApi = i4;
        SomaCardTextBinding somaCardTextBinding4 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding4 != null && (appCompatImageView = somaCardTextBinding4.FlutterError) != null) {
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, i4);
        }
        setCloseIconAction(this.closeIconAction);
        setLinkTextAction(this.linkTextAction);
        setSecondaryButtonAction(this.secondaryButtonAction);
        setLeftGhostButtonAction(this.leftGhostButtonAction);
        setRightGhostButtonAction(this.rightGhostButtonAction);
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError(AttributeSet p0) {
        AppCompatImageView appCompatImageView;
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        AppCompatImageView appCompatImageView2;
        super.FlutterError(p0);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.ComponentActivityNonConfigurationInstances, getDefStyleAttr(), getDefStyleRes());
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setDescription(typedArrayObtainStyledAttributes.getString(R.styleable.ComponentActivityactivityResultRegistry1));
        setSubtitleIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ComponentDialogExternalSyntheticApiModelOutline0));
        setLinkText(typedArrayObtainStyledAttributes.getString(R.styleable.EdgeToEdgeApi26));
        setLinkIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.EdgeToEdgeApi29));
        setErrorIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ComponentActivityactivityResultRegistry1ExternalSyntheticLambda0));
        setHasCloseIcon(typedArrayObtainStyledAttributes.getBoolean(R.styleable.ComponentActivityonBackPressedDispatcher2ExternalSyntheticLambda0, false));
        setBackgroundIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ComponentActivityReportFullyDrawnExecutorImpl));
        setHasNewIndicator(typedArrayObtainStyledAttributes.getBoolean(R.styleable.ComponentActivityfullyDrawnReporter2, false));
        this.hasBorder = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ComponentActivityReportFullyDrawnExecutorImplExternalSyntheticLambda0, false);
        setColorSubtitleCardText(typedArrayObtainStyledAttributes.getColor(R.styleable.ComponentActivityactivityResultRegistry1ExternalSyntheticLambda1, 0));
        IsEnabledMessage(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ComponentActivityonBackPressedDispatcher2ExternalSyntheticLambda1));
        ColorUtilsCompanion(typedArrayObtainStyledAttributes.getColor(R.styleable.EdgeToEdge, 0));
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.onStop, ContextCompat.getColor(getContext(), R.color.IsEnabledMessageCompanion));
        this.WakelockPlusApi = color;
        SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding != null && (appCompatImageView2 = somaCardTextBinding.FlutterError) != null) {
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView2, color);
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(R.styleable.EdgeToEdgeApi23, 0);
        this.ToggleMessageCompanion = color2;
        SomaCardTextBinding somaCardTextBinding2 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding2 != null && (somaTextView2 = somaCardTextBinding2._BOUNDARY) != null) {
            somaTextView2.setTextColor(color2);
        }
        int color3 = typedArrayObtainStyledAttributes.getColor(R.styleable.onStart, 0);
        this.Messages_gKt = color3;
        SomaCardTextBinding somaCardTextBinding3 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding3 != null && (somaTextView = somaCardTextBinding3.IsEnabledMessageCompanion) != null) {
            somaTextView.setTextColor(color3);
        }
        int color4 = typedArrayObtainStyledAttributes.getColor(R.styleable.ComponentDialogExternalSyntheticLambda1, 0);
        this.ToggleMessage = color4;
        SomaCardTextBinding somaCardTextBinding4 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding4 != null && (appCompatImageView = somaCardTextBinding4.ICustomTabsCallbackDefault) != null) {
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, color4);
        }
        FlutterError(typedArrayObtainStyledAttributes.getColor(R.styleable.ComponentDialog, 0));
        setButtonSecondaryText(typedArrayObtainStyledAttributes.getString(R.styleable.getLifecycleRegistry));
        setButtonSecondaryIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.r8lambdaKrBLxNpMJdSxVU3Lsj65hn0UyA));
        setButtonGhostLeftText(typedArrayObtainStyledAttributes.getString(R.styleable.ComponentActivitydefaultViewModelProviderFactory2));
        setButtonGhostLeftIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ComponentActivityonBackPressedDispatcher2));
        setButtonGhostRightText(typedArrayObtainStyledAttributes.getString(R.styleable.onBackPressedDispatcherlambda1));
        setButtonGhostRightIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ComponentActivityfullyDrawnReporter21));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void Messages_gKt() {
        LinearLayout linearLayout;
        SomaButton somaButton;
        LinkText linkText;
        SomaButton somaButton2;
        SomaButton somaButton3;
        LinearLayout linearLayout2;
        SomaButton somaButton4;
        LinkText linkText2;
        LinearLayout linearLayout3;
        SomaButton somaButton5;
        SomaButton somaButton6;
        LinkText linkText3;
        LinearLayout linearLayout4;
        SomaButton somaButton7;
        LinkText linkText4;
        LinkText linkText5;
        String str = this.linkText;
        if (str != null && !StringsKt.isBlank(str)) {
            SomaCardTextBinding somaCardTextBinding = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding != null && (linkText5 = somaCardTextBinding.WakelockPlusApiCodec) != null) {
                ViewExtentionKt.FlutterError(linkText5);
            }
            SomaCardTextBinding somaCardTextBinding2 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding2 != null && (linkText4 = somaCardTextBinding2.WakelockPlusApiCodec) != null) {
                linkText4.setText(this.linkText);
            }
            SomaCardTextBinding somaCardTextBinding3 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding3 != null && (somaButton7 = somaCardTextBinding3.WakelockPlusApiCompanioncodec2) != null) {
                ViewExtentionKt.IsEnabledMessageCompanion(somaButton7);
            }
            SomaCardTextBinding somaCardTextBinding4 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding4 == null || (linearLayout4 = somaCardTextBinding4.Messages_gKt) == null) {
                return;
            }
            ViewExtentionKt.IsEnabledMessageCompanion(linearLayout4);
            return;
        }
        String str2 = this.buttonSecondaryText;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            SomaCardTextBinding somaCardTextBinding5 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding5 != null && (linkText3 = somaCardTextBinding5.WakelockPlusApiCodec) != null) {
                ViewExtentionKt.IsEnabledMessageCompanion(linkText3);
            }
            SomaCardTextBinding somaCardTextBinding6 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding6 != null && (somaButton6 = somaCardTextBinding6.WakelockPlusApiCompanioncodec2) != null) {
                ViewExtentionKt.FlutterError(somaButton6);
            }
            SomaCardTextBinding somaCardTextBinding7 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding7 != null && (somaButton5 = somaCardTextBinding7.WakelockPlusApiCompanioncodec2) != null) {
                somaButton5.setText(this.buttonSecondaryText);
            }
            SomaCardTextBinding somaCardTextBinding8 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding8 == null || (linearLayout3 = somaCardTextBinding8.Messages_gKt) == null) {
                return;
            }
            ViewExtentionKt.IsEnabledMessageCompanion(linearLayout3);
            return;
        }
        String str3 = this.buttonGhostLeftText;
        boolean z = str3 == null || StringsKt.isBlank(str3);
        String str4 = this.buttonGhostRightText;
        if (!(!z) || !(!(str4 == null || StringsKt.isBlank(str4)))) {
            SomaCardTextBinding somaCardTextBinding9 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding9 != null && (linkText = somaCardTextBinding9.WakelockPlusApiCodec) != null) {
                ViewExtentionKt.IsEnabledMessageCompanion(linkText);
            }
            SomaCardTextBinding somaCardTextBinding10 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding10 != null && (somaButton = somaCardTextBinding10.WakelockPlusApiCompanioncodec2) != null) {
                ViewExtentionKt.IsEnabledMessageCompanion(somaButton);
            }
            SomaCardTextBinding somaCardTextBinding11 = this.IsEnabledMessageCompanion;
            if (somaCardTextBinding11 == null || (linearLayout = somaCardTextBinding11.Messages_gKt) == null) {
                return;
            }
            ViewExtentionKt.IsEnabledMessageCompanion(linearLayout);
            return;
        }
        SomaCardTextBinding somaCardTextBinding12 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding12 != null && (linkText2 = somaCardTextBinding12.WakelockPlusApiCodec) != null) {
            ViewExtentionKt.IsEnabledMessageCompanion(linkText2);
        }
        SomaCardTextBinding somaCardTextBinding13 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding13 != null && (somaButton4 = somaCardTextBinding13.WakelockPlusApiCompanioncodec2) != null) {
            ViewExtentionKt.IsEnabledMessageCompanion(somaButton4);
        }
        SomaCardTextBinding somaCardTextBinding14 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding14 != null && (linearLayout2 = somaCardTextBinding14.Messages_gKt) != null) {
            ViewExtentionKt.FlutterError(linearLayout2);
        }
        SomaCardTextBinding somaCardTextBinding15 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding15 != null && (somaButton3 = somaCardTextBinding15.ToggleMessageCompanion) != null) {
            somaButton3.setText(this.buttonGhostLeftText);
        }
        SomaCardTextBinding somaCardTextBinding16 = this.IsEnabledMessageCompanion;
        if (somaCardTextBinding16 == null || (somaButton2 = somaCardTextBinding16.ToggleMessage) == null) {
            return;
        }
        somaButton2.setText(this.buttonGhostRightText);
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

    public static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        Callback.onClick_enter(view);
        if (function0 != null) {
            try {
                function0.invoke();
            } finally {
                Callback.onClick_exit();
            }
        }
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

    public static /* synthetic */ void Messages_gKt(Function0 function0, View view) {
        Callback.onClick_enter(view);
        if (function0 != null) {
            try {
                function0.invoke();
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public final void setHasBorder(boolean z) {
        this.hasBorder = z;
    }

    public final Drawable getSubtitleIcon() {
        return this.subtitleIcon;
    }

    public final Function0<Unit> getSecondaryButtonAction() {
        return this.secondaryButtonAction;
    }

    public final Function0<Unit> getRightGhostButtonAction() {
        return this.rightGhostButtonAction;
    }

    public final Function0<Unit> getLinkTextAction() {
        return this.linkTextAction;
    }

    public final String getLinkText() {
        return this.linkText;
    }

    public final Drawable getLinkIcon() {
        return this.linkIcon;
    }

    public final Function0<Unit> getLeftGhostButtonAction() {
        return this.leftGhostButtonAction;
    }

    public final boolean getHasNewIndicator() {
        return this.hasNewIndicator;
    }

    public final boolean getHasCloseIcon() {
        return this.hasCloseIcon;
    }

    public final boolean getHasBorder() {
        return this.hasBorder;
    }

    public final Drawable getErrorIcon() {
        return this.errorIcon;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getColorSubtitleCardText() {
        return this.colorSubtitleCardText;
    }

    public final Function0<Unit> getCloseIconAction() {
        return this.closeIconAction;
    }

    public final String getButtonSecondaryText() {
        return this.buttonSecondaryText;
    }

    public final Drawable getButtonSecondaryIcon() {
        return this.buttonSecondaryIcon;
    }

    public final String getButtonGhostRightText() {
        return this.buttonGhostRightText;
    }

    public final Drawable getButtonGhostRightIcon() {
        return this.buttonGhostRightIcon;
    }

    public final String getButtonGhostLeftText() {
        return this.buttonGhostLeftText;
    }

    public final Drawable getButtonGhostLeftIcon() {
        return this.buttonGhostLeftIcon;
    }

    public final Drawable getBackgroundIcon() {
        return this.backgroundIcon;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardText(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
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
    public SomaCardText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardText(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
