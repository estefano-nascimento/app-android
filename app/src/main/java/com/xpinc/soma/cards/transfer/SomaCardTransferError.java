package com.xpinc.soma.cards.transfer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.cards.databinding.SomaComponentCardTransferErrorBinding;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AttrExtensionKt;
import com.xpinc.soma.utils.TextViewExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R0\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00128\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\f\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001aR.\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)"}, d2 = {"Lcom/xpinc/soma/cards/transfer/SomaCardTransferError;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "(I)V", "Lcom/xpinc/soma/cards/databinding/SomaComponentCardTransferErrorBinding;", "IsEnabledMessage", "Lcom/xpinc/soma/cards/databinding/SomaComponentCardTransferErrorBinding;", "FlutterError", "Lkotlin/Function1;", "onErrorRefresh", "Lkotlin/jvm/functions/Function1;", "getOnErrorRefresh", "()Lkotlin/jvm/functions/Function1;", "setOnErrorRefresh", "(Lkotlin/jvm/functions/Function1;)V", "ColorUtils", "I", "", "value", "errorMessage", "Ljava/lang/CharSequence;", "getErrorMessage", "()Ljava/lang/CharSequence;", "setErrorMessage", "(Ljava/lang/CharSequence;)V", "", "collapsed", "Z", "getCollapsed", "()Z", "setCollapsed", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardTransferError extends ConstraintLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private SomaComponentCardTransferErrorBinding FlutterError;
    private boolean collapsed;
    private CharSequence errorMessage;
    private Function1<? super Integer, Unit> onErrorRefresh;

    public /* synthetic */ SomaCardTransferError(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.Messages_gKt : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardTransferError(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaComponentCardTransferErrorBinding somaComponentCardTransferErrorBindingIsEnabledMessageCompanion = SomaComponentCardTransferErrorBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaComponentCardTransferErrorBindingIsEnabledMessageCompanion, "");
        this.FlutterError = somaComponentCardTransferErrorBindingIsEnabledMessageCompanion;
        this.collapsed = true;
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.EdgeToEdgeApi28, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.ColorUtilsCompanion = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.EdgeToEdgeBase);
        this.IsEnabledMessage = AttrExtensionKt.ColorUtilsCompanion(typedArrayObtainStyledAttributes, R.styleable.FullyDrawnReporter);
        int iIsEnabledMessage = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.FullyDrawnReporterExternalSyntheticLambda0);
        int iIsEnabledMessage2 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.EdgeToEdgeApi30);
        this.FlutterError.ColorUtilsCompanion.setColorFilter(iIsEnabledMessage);
        this.FlutterError.FlutterError.setTextColor(iIsEnabledMessage2);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        this.FlutterError.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.transfer.SomaCardTransferError$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardTransferError.ColorUtils(this.ColorUtilsCompanion, view);
            }
        });
    }

    public final void setErrorMessage(CharSequence charSequence) {
        this.errorMessage = charSequence;
        SomaTextView somaTextView = this.FlutterError.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        TextViewExtensionKt.IsEnabledMessageCompanion(somaTextView, charSequence);
    }

    public final void setCollapsed(boolean z) {
        this.collapsed = z;
        if (z) {
            ColorUtilsCompanion(this.ColorUtilsCompanion);
        } else {
            ColorUtilsCompanion(this.IsEnabledMessage);
        }
    }

    private final void ColorUtilsCompanion(int p0) {
        ViewGroup.LayoutParams layoutParams = this.FlutterError.ColorUtilsCompanion.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = p0;
        ViewGroup.LayoutParams layoutParams2 = this.FlutterError.FlutterError.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "");
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = p0;
    }

    public static /* synthetic */ void ColorUtils(SomaCardTransferError somaCardTransferError, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardTransferError, "");
            Function1<? super Integer, Unit> function1 = somaCardTransferError.onErrorRefresh;
            if (function1 != null) {
                Object parent = somaCardTransferError.getParent();
                Intrinsics.checkNotNull(parent, "");
                function1.invoke(Integer.valueOf(((View) parent).getId()));
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setOnErrorRefresh(Function1<? super Integer, Unit> function1) {
        this.onErrorRefresh = function1;
    }

    public final Function1<Integer, Unit> getOnErrorRefresh() {
        return this.onErrorRefresh;
    }

    public final CharSequence getErrorMessage() {
        return this.errorMessage;
    }

    public final boolean getCollapsed() {
        return this.collapsed;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardTransferError(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardTransferError(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardTransferError(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
