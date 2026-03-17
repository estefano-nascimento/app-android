package com.xpinc.soma.cards;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.databinding.ViewSomaSuggestionInfoItemBinding;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR.\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardSuggestionInfoItem;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/cards/databinding/ViewSomaSuggestionInfoItemBinding;", "ColorUtils", "Lcom/xpinc/soma/cards/databinding/ViewSomaSuggestionInfoItemBinding;", "FlutterError", "", "value", "message", "Ljava/lang/CharSequence;", "getMessage", "()Ljava/lang/CharSequence;", "setMessage", "(Ljava/lang/CharSequence;)V", "", "tooltipEnabled", "Z", "getTooltipEnabled", "()Z", "setTooltipEnabled", "(Z)V", "Lkotlin/Function0;", "", "tooltipListener", "Lkotlin/jvm/functions/Function0;", "getTooltipListener", "()Lkotlin/jvm/functions/Function0;", "setTooltipListener", "(Lkotlin/jvm/functions/Function0;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardSuggestionInfoItem extends ConstraintLayout {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ViewSomaSuggestionInfoItemBinding FlutterError;
    private CharSequence message;
    private boolean tooltipEnabled;
    private Function0<Unit> tooltipListener;

    public /* synthetic */ SomaCardSuggestionInfoItem(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? R.style.WakelockPlusApi : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardSuggestionInfoItem(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ContextThemeWrapper(context, i2), attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaSuggestionInfoItemBinding viewSomaSuggestionInfoItemBindingIsEnabledMessage = ViewSomaSuggestionInfoItemBinding.IsEnabledMessage(LayoutInflater.from(new ContextThemeWrapper(context, i2)), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaSuggestionInfoItemBindingIsEnabledMessage, "");
        this.FlutterError = viewSomaSuggestionInfoItemBindingIsEnabledMessage;
        this.tooltipListener = new Function0() { // from class: com.xpinc.soma.cards.SomaCardSuggestionInfoItem$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.FlutterError.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardSuggestionInfoItem$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardSuggestionInfoItem.IsEnabledMessage(this.FlutterError, view);
            }
        });
    }

    public final void setMessage(CharSequence charSequence) {
        this.message = charSequence;
        this.FlutterError.IsEnabledMessageCompanion.setText(this.message);
    }

    public final void setTooltipEnabled(boolean z) {
        this.tooltipEnabled = z;
        if (z) {
            AppCompatImageView appCompatImageView = this.FlutterError.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ViewExtentionKt.FlutterError(appCompatImageView);
        }
    }

    public static /* synthetic */ void IsEnabledMessage(SomaCardSuggestionInfoItem somaCardSuggestionInfoItem, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardSuggestionInfoItem, "");
            somaCardSuggestionInfoItem.tooltipListener.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setTooltipListener(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "");
        this.tooltipListener = function0;
    }

    public final Function0<Unit> getTooltipListener() {
        return this.tooltipListener;
    }

    public final boolean getTooltipEnabled() {
        return this.tooltipEnabled;
    }

    public final CharSequence getMessage() {
        return this.message;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardSuggestionInfoItem(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardSuggestionInfoItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardSuggestionInfoItem(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
