package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.view.ContextThemeWrapper;
import com.xpinc.soma.cards.databinding.SomaCardDashboardBinding;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R*\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00068\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u0014\u001a\u0004\u0018\u00010\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R.\u0010*\u001a\u0004\u0018\u00010)2\b\u0010\u0014\u001a\u0004\u0018\u00010)8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardDashboard;", "Lcom/xpinc/soma/cards/SomaCard;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "FlutterError", "(Landroid/util/AttributeSet;)V", "IsEnabledMessageCompanion", "()V", "Lcom/xpinc/soma/cards/databinding/SomaCardDashboardBinding;", "IsEnabledMessage", "Lcom/xpinc/soma/cards/databinding/SomaCardDashboardBinding;", "ColorUtils", "value", "imageResource", "I", "getImageResource", "()I", "setImageResource", "(I)V", "Landroid/view/View;", "contentView", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V", "Landroid/graphics/drawable/Drawable;", "imageDrawable", "Landroid/graphics/drawable/Drawable;", "getImageDrawable", "()Landroid/graphics/drawable/Drawable;", "setImageDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/Bitmap;", "imageBitmap", "Landroid/graphics/Bitmap;", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardDashboard extends SomaCard {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaCardDashboardBinding ColorUtils;
    private View contentView;
    private Bitmap imageBitmap;
    private Drawable imageDrawable;
    private int imageResource;

    public /* synthetic */ SomaCardDashboard(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? androidx.cardview.R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardDashboard(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2, R.layout.ToggleMessageCompanion, R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtils = SomaCardDashboardBinding.ColorUtils(LayoutInflater.from(new ContextThemeWrapper(context, i2)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xpinc.soma.cards.SomaCard
    public final void FlutterError(AttributeSet p0) {
        ImageView imageView;
        SomaHideableTextView somaHideableTextView;
        SomaHideableTextView somaHideableTextView2;
        SomaTextView somaTextView;
        SomaTextView somaTextView2;
        super.FlutterError(p0);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(p0, R.styleable.MediaControllerCompatCallbackMediaControllerCallbackApi21, getDefStyleAttr(), getDefStyleRes());
        setImageResource(typedArrayObtainStyledAttributes.getResourceId(R.styleable.setEnabledChangedCallbackactivity_release, 0));
        SomaCardDashboardBinding somaCardDashboardBinding = this.ColorUtils;
        if (somaCardDashboardBinding != null && (somaTextView2 = somaCardDashboardBinding.WakelockPlusApiCompanion) != null) {
            somaTextView2.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.OnBackPressedDispatcherOnBackPressedCancellable, 0));
        }
        SomaCardDashboardBinding somaCardDashboardBinding2 = this.ColorUtils;
        if (somaCardDashboardBinding2 != null && (somaTextView = somaCardDashboardBinding2.WakelockPlusApi) != null) {
            somaTextView.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.OnBackPressedDispatcheraddCallback1, 0));
        }
        SomaCardDashboardBinding somaCardDashboardBinding3 = this.ColorUtils;
        if (somaCardDashboardBinding3 != null && (somaHideableTextView2 = somaCardDashboardBinding3.ToggleMessageCompanion) != null) {
            somaHideableTextView2.setTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.OnBackPressedDispatcherLifecycleOnBackPressedCancellable, 0));
        }
        SomaCardDashboardBinding somaCardDashboardBinding4 = this.ColorUtils;
        if (somaCardDashboardBinding4 != null && (somaHideableTextView = somaCardDashboardBinding4.ToggleMessageCompanion) != null) {
            somaHideableTextView.setHideableTextViewHiddenTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.OnBackPressedDispatcher4, 0));
        }
        SomaCardDashboardBinding somaCardDashboardBinding5 = this.ColorUtils;
        if (somaCardDashboardBinding5 == null || (imageView = somaCardDashboardBinding5.ColorUtilsCompanion) == null) {
            return;
        }
        ImageViewExtensionsKt.IsEnabledMessage(imageView, typedArrayObtainStyledAttributes.getColor(R.styleable.OnBackPressedDispatcher5, 0));
    }

    @Override // com.xpinc.soma.cards.SomaCard
    public final void IsEnabledMessageCompanion() {
        super.IsEnabledMessageCompanion();
        int i = this.imageResource;
        if ((i != 0 ? this : null) != null) {
            setImageResource(i);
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
    }

    public final void setImageResource(int i) {
        this.imageResource = i;
        SomaCardDashboardBinding somaCardDashboardBinding = this.ColorUtils;
        if (somaCardDashboardBinding != null) {
            FrameLayout frameLayout = somaCardDashboardBinding.IsEnabledMessage;
        }
        removeAllViews();
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(i);
        addView(imageView);
    }

    public final void setContentView(View view) {
        this.contentView = view;
        SomaCardDashboardBinding somaCardDashboardBinding = this.ColorUtils;
        if (somaCardDashboardBinding != null) {
            FrameLayout frameLayout = somaCardDashboardBinding.IsEnabledMessage;
        }
        removeAllViews();
        addView(view);
    }

    public final void setImageDrawable(Drawable drawable) {
        this.imageDrawable = drawable;
        SomaCardDashboardBinding somaCardDashboardBinding = this.ColorUtils;
        if (somaCardDashboardBinding != null) {
            FrameLayout frameLayout = somaCardDashboardBinding.IsEnabledMessage;
        }
        removeAllViews();
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(drawable);
        addView(imageView);
    }

    public final void setImageBitmap(Bitmap bitmap) {
        this.imageBitmap = bitmap;
        SomaCardDashboardBinding somaCardDashboardBinding = this.ColorUtils;
        if (somaCardDashboardBinding != null) {
            FrameLayout frameLayout = somaCardDashboardBinding.IsEnabledMessage;
        }
        removeAllViews();
        ImageView imageView = new ImageView(getContext());
        imageView.setImageBitmap(bitmap);
        addView(imageView);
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardDashboard(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardDashboard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardDashboard(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
