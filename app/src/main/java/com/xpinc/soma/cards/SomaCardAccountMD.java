package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.xpinc.soma.cards.databinding.SomaCardAccountMdBinding;
import com.xpinc.soma.cards.databinding.SomaCardAccountMdSkeletonBinding;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0012\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000fR$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0018\u0010\u0010\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\"R.\u0010%\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010+\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R.\u00101\u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\"\u001a\u0004\b2\u00103\"\u0004\b4\u00105"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardAccountMD;", "Lcom/xpinc/soma/cards/SomaCard;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "FlutterError", "(Landroid/util/AttributeSet;)V", "IsEnabledMessage", "()V", "IsEnabledMessageCompanion", "ColorUtils", "ColorUtilsCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardAccountMdBinding;", "normalBinding", "Lcom/xpinc/soma/cards/databinding/SomaCardAccountMdBinding;", "getNormalBinding", "()Lcom/xpinc/soma/cards/databinding/SomaCardAccountMdBinding;", "setNormalBinding", "(Lcom/xpinc/soma/cards/databinding/SomaCardAccountMdBinding;)V", "Lcom/xpinc/soma/cards/databinding/SomaCardAccountMdSkeletonBinding;", "skeletonMdBinding", "Lcom/xpinc/soma/cards/databinding/SomaCardAccountMdSkeletonBinding;", "getSkeletonMdBinding", "()Lcom/xpinc/soma/cards/databinding/SomaCardAccountMdSkeletonBinding;", "setSkeletonMdBinding", "(Lcom/xpinc/soma/cards/databinding/SomaCardAccountMdSkeletonBinding;)V", "Landroid/graphics/drawable/Drawable;", "Landroid/graphics/drawable/Drawable;", "", "value", "secundaryValue", "Ljava/lang/CharSequence;", "getSecundaryValue", "()Ljava/lang/CharSequence;", "setSecundaryValue", "(Ljava/lang/CharSequence;)V", "actionIconResource", "I", "getActionIconResource", "()I", "setActionIconResource", "(I)V", "actionIcon", "getActionIcon", "()Landroid/graphics/drawable/Drawable;", "setActionIcon", "(Landroid/graphics/drawable/Drawable;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardAccountMD extends SomaCard {
    private Drawable IsEnabledMessageCompanion;
    private Drawable actionIcon;
    private int actionIconResource;
    private SomaCardAccountMdBinding normalBinding;
    private CharSequence secundaryValue;
    private SomaCardAccountMdSkeletonBinding skeletonMdBinding;

    public /* synthetic */ SomaCardAccountMD(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? androidx.cardview.R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardAccountMD(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i2, i, R.layout.FlutterError, R.layout.IsEnabledMessage);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public final void setSecundaryValue(CharSequence charSequence) {
        this.secundaryValue = charSequence;
        SomaCardAccountMdBinding somaCardAccountMdBinding = this.normalBinding;
        ColorUtils(somaCardAccountMdBinding != null ? somaCardAccountMdBinding.IsEnabledMessage : null, charSequence);
        if (getCurrentState() == StateComponent.State.IsEnabledMessageCompanion) {
            ColorUtilsCompanion();
        }
    }

    public final void setActionIconResource(int i) {
        ImageView imageView;
        ImageView imageView2;
        this.actionIconResource = i;
        SomaCardAccountMdBinding somaCardAccountMdBinding = this.normalBinding;
        if (somaCardAccountMdBinding != null && (imageView2 = somaCardAccountMdBinding.IsEnabledMessageCompanion) != null) {
            imageView2.setVisibility(0);
        }
        SomaCardAccountMdBinding somaCardAccountMdBinding2 = this.normalBinding;
        if (somaCardAccountMdBinding2 == null || (imageView = somaCardAccountMdBinding2.IsEnabledMessageCompanion) == null) {
            return;
        }
        imageView.setImageResource(i);
    }

    public final void setActionIcon(Drawable drawable) {
        ImageView imageView;
        ImageView imageView2;
        this.actionIcon = getIcon();
        SomaCardAccountMdBinding somaCardAccountMdBinding = this.normalBinding;
        if (somaCardAccountMdBinding != null && (imageView2 = somaCardAccountMdBinding.IsEnabledMessageCompanion) != null) {
            imageView2.setVisibility(0);
        }
        SomaCardAccountMdBinding somaCardAccountMdBinding2 = this.normalBinding;
        if (somaCardAccountMdBinding2 == null || (imageView = somaCardAccountMdBinding2.IsEnabledMessageCompanion) == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError(AttributeSet p0) {
        super.FlutterError(p0);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.MediaControllerCompat, getDefStyleAttr(), getDefStyleRes());
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setSecundaryValue(typedArrayObtainStyledAttributes.getString(R.styleable.MediaControllerCompatMediaControllerImplApi21ExtraCallback));
        setActionIconResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaControllerCompatCallback, 0));
        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getDrawable(R.styleable.MediaControllerCompatMediaControllerImpl);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessage() {
        super.IsEnabledMessage();
        SomaCardAccountMdSkeletonBinding somaCardAccountMdSkeletonBindingColorUtils = SomaCardAccountMdSkeletonBinding.ColorUtils(LayoutInflater.from(new ContextThemeWrapper(getContext(), R.style.IsEnabledMessageCompanion)));
        this.skeletonMdBinding = somaCardAccountMdSkeletonBindingColorUtils;
        CardView cardView = somaCardAccountMdSkeletonBindingColorUtils.ColorUtilsCompanion;
        if (cardView != null) {
            cardView.setBackground(this.IsEnabledMessageCompanion);
        }
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessageCompanion() {
        View view;
        ImageView imageView;
        super.IsEnabledMessageCompanion();
        SomaCardAccountMdBinding somaCardAccountMdBindingIsEnabledMessageCompanion = SomaCardAccountMdBinding.IsEnabledMessageCompanion(LayoutInflater.from(new ContextThemeWrapper(getContext(), R.style.IsEnabledMessageCompanion)));
        this.normalBinding = somaCardAccountMdBindingIsEnabledMessageCompanion;
        CharSequence charSequence = this.secundaryValue;
        if (charSequence != null) {
            ColorUtils(somaCardAccountMdBindingIsEnabledMessageCompanion.IsEnabledMessage, charSequence);
        }
        SomaCardAccountMdBinding somaCardAccountMdBinding = this.normalBinding;
        if (somaCardAccountMdBinding != null && (imageView = somaCardAccountMdBinding.IsEnabledMessageCompanion) != null) {
            imageView.setVisibility(0);
        }
        SomaCardAccountMdBinding somaCardAccountMdBinding2 = this.normalBinding;
        if (somaCardAccountMdBinding2 != null && (view = somaCardAccountMdBinding2.WakelockPlusApi) != null) {
            view.setVisibility(0);
        }
        Drawable drawable = this.actionIcon;
        if (drawable != null) {
            setActionIcon(drawable);
        }
        Integer numValueOf = Integer.valueOf(this.actionIconResource);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            setActionIconResource(numValueOf.intValue());
        }
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtils() {
        View view;
        ImageView imageView;
        super.ColorUtils();
        SomaCardAccountMdBinding somaCardAccountMdBinding = this.normalBinding;
        if (somaCardAccountMdBinding != null && (imageView = somaCardAccountMdBinding.IsEnabledMessageCompanion) != null) {
            imageView.setVisibility(getCurrentState() != StateComponent.State.ColorUtils ? 0 : 8);
        }
        SomaCardAccountMdBinding somaCardAccountMdBinding2 = this.normalBinding;
        if (somaCardAccountMdBinding2 == null || (view = somaCardAccountMdBinding2.WakelockPlusApi) == null) {
            return;
        }
        view.setVisibility(getCurrentState() == StateComponent.State.ColorUtils ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError() {
        ConstraintLayout constraintLayout;
        super.FlutterError();
        SomaCardAccountMdBinding somaCardAccountMdBinding = this.normalBinding;
        if (somaCardAccountMdBinding == null || (constraintLayout = somaCardAccountMdBinding.ColorUtils) == null) {
            return;
        }
        constraintLayout.setBackground(this.IsEnabledMessageCompanion);
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void ColorUtilsCompanion() {
        SomaHideableTextView somaHideableTextView;
        SomaHideableTextView somaHideableTextView2;
        super.ColorUtilsCompanion();
        SomaCardAccountMdBinding somaCardAccountMdBinding = this.normalBinding;
        if (somaCardAccountMdBinding != null && (somaHideableTextView2 = somaCardAccountMdBinding.IsEnabledMessage) != null) {
            somaHideableTextView2.setHide(true);
        }
        SomaCardAccountMdBinding somaCardAccountMdBinding2 = this.normalBinding;
        if (somaCardAccountMdBinding2 == null || (somaHideableTextView = somaCardAccountMdBinding2.IsEnabledMessage) == null) {
            return;
        }
        String prefix = getPrefix();
        if (prefix == null) {
            prefix = getResources().getString(R.string.WakelockPlusApiCompanion);
            Intrinsics.checkNotNullExpressionValue(prefix, "");
        }
        somaHideableTextView.setPrefix(prefix);
    }

    public final void setSkeletonMdBinding(SomaCardAccountMdSkeletonBinding somaCardAccountMdSkeletonBinding) {
        this.skeletonMdBinding = somaCardAccountMdSkeletonBinding;
    }

    public final void setNormalBinding(SomaCardAccountMdBinding somaCardAccountMdBinding) {
        this.normalBinding = somaCardAccountMdBinding;
    }

    public final SomaCardAccountMdSkeletonBinding getSkeletonMdBinding() {
        return this.skeletonMdBinding;
    }

    public final CharSequence getSecundaryValue() {
        return this.secundaryValue;
    }

    public final SomaCardAccountMdBinding getNormalBinding() {
        return this.normalBinding;
    }

    public final int getActionIconResource() {
        return this.actionIconResource;
    }

    public final Drawable getActionIcon() {
        return this.actionIcon;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountMD(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountMD(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardAccountMD(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
