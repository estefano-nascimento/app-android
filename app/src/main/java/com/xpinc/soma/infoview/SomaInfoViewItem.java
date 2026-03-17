package com.xpinc.soma.infoview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.infoview.databinding.ViewSomaInfoviewItemBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use SomaDialog instead")
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0010\u001a\u00020\u00128\u0007¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0016\u0010\u000e\u001a\u00020\u00068\u0002@CX\u0082\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R.\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010\u001e\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR.\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u0017\u001a\u0004\u0018\u00010!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R.\u0010(\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R.\u0010.\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R*\u00101\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0015\u001a\u0004\b2\u00103\"\u0004\b4\u0010\u0011R*\u00105\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010\u0015\u001a\u0004\b6\u00103\"\u0004\b7\u0010\u0011R.\u00108\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010)\u001a\u0004\b9\u0010+\"\u0004\b:\u0010-R*\u0010;\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010\u0015\u001a\u0004\b<\u00103\"\u0004\b=\u0010\u0011R.\u0010?\u001a\u0004\u0018\u00010>2\b\u0010\u0017\u001a\u0004\u0018\u00010>8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D"}, d2 = {"Lcom/xpinc/soma/infoview/SomaInfoViewItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/graphics/drawable/Drawable;", "Lkotlin/Function0;", "", "IsEnabledMessageCompanion", "(Landroid/graphics/drawable/Drawable;ILkotlin/jvm/functions/Function0;)V", "ColorUtils", "(I)V", "Lcom/xpinc/soma/infoview/databinding/ViewSomaInfoviewItemBinding;", "Lcom/xpinc/soma/infoview/databinding/ViewSomaInfoviewItemBinding;", "ColorUtilsCompanion", "I", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "message", "getMessage", "setMessage", "Landroid/text/Spannable;", "spannableMessage", "Landroid/text/Spannable;", "getSpannableMessage", "()Landroid/text/Spannable;", "setSpannableMessage", "(Landroid/text/Spannable;)V", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "actionIcon", "getActionIcon", "setActionIcon", "iconRs", "getIconRs", "()I", "setIconRs", "image", "getImage", "setImage", "imageDrawable", "getImageDrawable", "setImageDrawable", "lineSpacingExtra", "getLineSpacingExtra", "setLineSpacingExtra", "Landroid/view/View;", "contentView", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "setContentView", "(Landroid/view/View;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaInfoViewItem extends ConstraintLayout {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final ViewSomaInfoviewItemBinding ColorUtils;
    private Drawable actionIcon;
    private View contentView;
    private Drawable icon;
    private int iconRs;
    private int image;
    private Drawable imageDrawable;
    private int lineSpacingExtra;
    private String message;
    private Spannable spannableMessage;
    private String title;

    public /* synthetic */ SomaInfoViewItem(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.IsEnabledMessage : i, (i3 & 8) != 0 ? R.style.ColorUtilsCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaInfoViewItem(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaInfoviewItemBinding viewSomaInfoviewItemBindingIsEnabledMessageCompanion = ViewSomaInfoviewItemBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaInfoviewItemBindingIsEnabledMessageCompanion, "");
        this.ColorUtils = viewSomaInfoviewItemBindingIsEnabledMessageCompanion;
        this.title = ContextExtensionKt.IsEnabledMessage(context);
        this.message = ContextExtensionKt.IsEnabledMessage(context);
        ImageView imageView = viewSomaInfoviewItemBindingIsEnabledMessageCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        ViewExtentionKt.IsEnabledMessageCompanion(imageView, getResources().getDimensionPixelSize(R.dimen.ColorUtils));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallback, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        int color = typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession_Parcel, 0);
        this.IsEnabledMessageCompanion = color;
        SomaTextView somaTextView = viewSomaInfoviewItemBindingIsEnabledMessageCompanion.ToggleMessage;
        if (somaTextView != null) {
            somaTextView.setTextColor(color);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setTitle(String str) {
        this.title = str;
        if (str != null && str.length() > 0) {
            SomaTextView somaTextView = this.ColorUtils.ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ViewExtentionKt.FlutterError(somaTextView);
            this.ColorUtils.ToggleMessage.setText(this.title);
            return;
        }
        SomaTextView somaTextView2 = this.ColorUtils.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView2);
    }

    public final void setMessage(String str) {
        this.message = str;
        if (str != null && str.length() > 0) {
            SomaTextView somaTextView = this.ColorUtils.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ViewExtentionKt.FlutterError(somaTextView);
            this.ColorUtils.WakelockPlusApi.setText(this.message);
            return;
        }
        SomaTextView somaTextView2 = this.ColorUtils.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView2);
    }

    public final void setSpannableMessage(Spannable spannable) {
        this.spannableMessage = spannable;
        if (spannable != null && spannable.length() > 0) {
            SomaTextView somaTextView = this.ColorUtils.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ViewExtentionKt.FlutterError(somaTextView);
            this.ColorUtils.WakelockPlusApi.setText(this.spannableMessage);
            return;
        }
        SomaTextView somaTextView2 = this.ColorUtils.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaTextView2);
    }

    public final void setIcon(Drawable drawable) {
        this.icon = drawable;
        this.ColorUtils.ColorUtils.setImageDrawable(this.icon);
    }

    public final void setActionIcon(Drawable drawable) {
        this.actionIcon = drawable;
        this.ColorUtils.FlutterError.setImageDrawable(this.actionIcon);
    }

    public final void setIconRs(int i) {
        this.iconRs = i;
        if (i != 0) {
            this.ColorUtils.ColorUtils.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
        }
    }

    public final void setImage(int i) {
        this.image = i;
        this.ColorUtils.IsEnabledMessageCompanion.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
        AppCompatImageView appCompatImageView = this.ColorUtils.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ViewExtentionKt.FlutterError(appCompatImageView);
    }

    public final void setImageDrawable(Drawable drawable) {
        this.imageDrawable = drawable;
        this.ColorUtils.IsEnabledMessageCompanion.setImageDrawable(drawable);
        AppCompatImageView appCompatImageView = this.ColorUtils.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ViewExtentionKt.FlutterError(appCompatImageView);
    }

    public final void setLineSpacingExtra(int i) {
        this.lineSpacingExtra = i;
        this.ColorUtils.WakelockPlusApi.setLineSpacing(TypedValue.applyDimension(2, i, getResources().getDisplayMetrics()), 1.0f);
    }

    public final void setContentView(View view) {
        this.contentView = view;
        ViewParent parent = view != null ? view.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        FrameLayout frameLayout = this.ColorUtils.ColorUtilsCompanion;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            if (view != null) {
                frameLayout.addView(view);
            }
        }
    }

    public final void IsEnabledMessageCompanion(Drawable p0, int p1, final Function0<Unit> p2) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(p2, "");
        if (p0 != null) {
            this.ColorUtils.FlutterError.setImageDrawable(p0);
            if (p1 != 0 && (drawable = this.ColorUtils.FlutterError.getDrawable()) != null) {
                this.ColorUtils.FlutterError.setImageDrawable(DrawableCompat.WakelockPlusApi(drawable.mutate()));
                DrawableCompat.ColorUtils(this.ColorUtils.FlutterError.getDrawable(), p1);
            }
            this.ColorUtils.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.infoview.SomaInfoViewItem$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SomaInfoViewItem.ColorUtils(p2, view);
                }
            });
            ImageView imageView = this.ColorUtils.FlutterError;
            Intrinsics.checkNotNullExpressionValue(imageView, "");
            ViewExtentionKt.FlutterError(imageView);
            return;
        }
        ImageView imageView2 = this.ColorUtils.FlutterError;
        Intrinsics.checkNotNullExpressionValue(imageView2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(imageView2);
    }

    public final void ColorUtils(int p0) {
        Drawable drawable;
        if (p0 == 0 || (drawable = this.ColorUtils.ColorUtils.getDrawable()) == null) {
            return;
        }
        this.ColorUtils.ColorUtils.setImageDrawable(DrawableCompat.WakelockPlusApi(drawable.mutate()));
        DrawableCompat.ColorUtils(this.ColorUtils.ColorUtils.getDrawable(), p0);
    }

    public static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void FlutterError(Function0 function0, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public final String getTitle() {
        return this.title;
    }

    public final Spannable getSpannableMessage() {
        return this.spannableMessage;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getLineSpacingExtra() {
        return this.lineSpacingExtra;
    }

    public final Drawable getImageDrawable() {
        return this.imageDrawable;
    }

    public final int getImage() {
        return this.image;
    }

    public final int getIconRs() {
        return this.iconRs;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final View getContentView() {
        return this.contentView;
    }

    public final Drawable getActionIcon() {
        return this.actionIcon;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaInfoViewItem(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaInfoViewItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaInfoViewItem(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
