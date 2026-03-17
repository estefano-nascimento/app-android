package com.xpinc.soma.cards.transfer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.cards.databinding.SomaComponentCardTransferNormalBinding;
import com.xpinc.soma.typography.SomaBadgeLabel;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.AttrExtensionKt;
import com.xpinc.soma.utils.TextViewExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR0\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0019\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR*\u0010#\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'R*\u0010(\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R.\u0010.\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001a\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u001eR.\u00101\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001a\u001a\u0004\b2\u0010\u001c\"\u0004\b3\u0010\u001eR.\u00104\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001a\u001a\u0004\b5\u0010\u001c\"\u0004\b6\u0010\u001eR.\u00107\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001a\u001a\u0004\b8\u0010\u001c\"\u0004\b9\u0010\u001eR*\u0010:\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010$\u001a\u0004\b:\u0010%\"\u0004\b;\u0010'R*\u0010<\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\"8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010$\u001a\u0004\b=\u0010%\"\u0004\b>\u0010'"}, d2 = {"Lcom/xpinc/soma/cards/transfer/SomaCardTransferNormal;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/cards/databinding/SomaComponentCardTransferNormalBinding;", "FlutterError", "Lcom/xpinc/soma/cards/databinding/SomaComponentCardTransferNormalBinding;", "ColorUtils", "Lkotlin/Function1;", "", "onChooseAnotherClick", "Lkotlin/jvm/functions/Function1;", "getOnChooseAnotherClick", "()Lkotlin/jvm/functions/Function1;", "setOnChooseAnotherClick", "(Lkotlin/jvm/functions/Function1;)V", "", "value", "title", "Ljava/lang/CharSequence;", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", "badgeText", "getBadgeText", "setBadgeText", "", "isBadgeHighlighted", "Z", "()Z", "setBadgeHighlighted", "(Z)V", "cardIcon", "I", "getCardIcon", "()I", "setCardIcon", "(I)V", "accountName", "getAccountName", "setAccountName", "balanceTitle", "getBalanceTitle", "setBalanceTitle", "balanceValue", "getBalanceValue", "setBalanceValue", "buttonText", "getButtonText", "setButtonText", "isValueHidden", "setValueHidden", "collapsed", "getCollapsed", "setCollapsed"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardTransferNormal extends ConstraintLayout {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SomaComponentCardTransferNormalBinding ColorUtils;
    private CharSequence accountName;
    private CharSequence badgeText;
    private CharSequence balanceTitle;
    private CharSequence balanceValue;
    private CharSequence buttonText;
    private int cardIcon;
    private boolean collapsed;
    private boolean isBadgeHighlighted;
    private boolean isValueHidden;
    private Function1<? super Integer, Unit> onChooseAnotherClick;
    private CharSequence title;

    public /* synthetic */ SomaCardTransferNormal(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.Messages_gKt : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardTransferNormal(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaComponentCardTransferNormalBinding somaComponentCardTransferNormalBindingColorUtils = SomaComponentCardTransferNormalBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaComponentCardTransferNormalBindingColorUtils, "");
        this.ColorUtils = somaComponentCardTransferNormalBindingColorUtils;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.EdgeToEdgeImpl, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        int iIsEnabledMessage = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.ImmLeaksCleaner);
        int iIsEnabledMessage2 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.ImmLeaksCleanerCleaner);
        int iIsEnabledMessage3 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.FullyDrawnReporterKt);
        int iIsEnabledMessage4 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.FullyDrawnReporterKtreportWhenComplete1);
        int iIsEnabledMessage5 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.FullyDrawnReporterOwner);
        int iIsEnabledMessage6 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.ImmLeaksCleanerCompanion);
        int iIsEnabledMessage7 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.ImmLeaksCleanerFailedInitialization);
        int iIsEnabledMessage8 = AttrExtensionKt.IsEnabledMessage(typedArrayObtainStyledAttributes, R.styleable.ImmLeaksCleanerCompanioncleaner2);
        this.ColorUtils.IsEnabledMessageCompanion.setBadgeBackgroundColor(iIsEnabledMessage);
        this.ColorUtils.IsEnabledMessageCompanion.setBadgeBackgroundColorHighlight(iIsEnabledMessage2);
        this.ColorUtils.Messages_gKt.setTextColor(iIsEnabledMessage3);
        this.ColorUtils.FlutterError.setTextColor(iIsEnabledMessage4);
        this.ColorUtils.ColorUtilsCompanion.setColorFilter(iIsEnabledMessage5);
        this.ColorUtils.WakelockPlusApiCompanion.setBackgroundColor(iIsEnabledMessage6);
        this.ColorUtils.IsEnabledMessage.setTextColor(iIsEnabledMessage7);
        this.ColorUtils.IsEnabledMessage.setIconColor(iIsEnabledMessage8);
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        this.ColorUtils.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.transfer.SomaCardTransferNormal$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardTransferNormal.ColorUtils(this.FlutterError, view);
            }
        });
    }

    public final void setTitle(CharSequence charSequence) {
        this.title = charSequence;
        SomaTextView somaTextView = this.ColorUtils.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        TextViewExtensionKt.IsEnabledMessageCompanion(somaTextView, charSequence);
    }

    public final void setBadgeText(CharSequence charSequence) {
        this.badgeText = charSequence;
        SomaBadgeLabel somaBadgeLabel = this.ColorUtils.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaBadgeLabel, "");
        TextViewExtensionKt.IsEnabledMessageCompanion(somaBadgeLabel, charSequence);
    }

    public final void setBadgeHighlighted(boolean z) {
        this.isBadgeHighlighted = z;
        this.ColorUtils.IsEnabledMessageCompanion.setBadgeHighlight(z);
    }

    public final void setCardIcon(int i) {
        this.cardIcon = i;
        this.ColorUtils.ColorUtilsCompanion.setImageResource(i);
    }

    public final void setAccountName(CharSequence charSequence) {
        this.accountName = charSequence;
        SomaTextView somaTextView = this.ColorUtils.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaTextView, "");
        TextViewExtensionKt.IsEnabledMessageCompanion(somaTextView, charSequence);
    }

    public final void setBalanceTitle(CharSequence charSequence) {
        this.balanceTitle = charSequence;
        this.ColorUtils.Messages_gKt.setPrefix(String.valueOf(charSequence));
    }

    public final void setBalanceValue(CharSequence charSequence) {
        this.balanceValue = charSequence;
        this.ColorUtils.Messages_gKt.setCurrentText(String.valueOf(charSequence));
    }

    public final void setButtonText(CharSequence charSequence) {
        this.buttonText = charSequence;
        this.ColorUtils.IsEnabledMessage.setText(String.valueOf(charSequence));
    }

    public final void setValueHidden(boolean z) {
        this.isValueHidden = z;
        this.ColorUtils.Messages_gKt.setHide(z);
    }

    public final void setCollapsed(boolean z) {
        this.collapsed = z;
        Group group = this.ColorUtils.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(group, "");
        group.setVisibility(z ? 0 : 8);
    }

    public static /* synthetic */ void ColorUtils(SomaCardTransferNormal somaCardTransferNormal, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardTransferNormal, "");
            Function1<? super Integer, Unit> function1 = somaCardTransferNormal.onChooseAnotherClick;
            if (function1 != null) {
                Object parent = somaCardTransferNormal.getParent();
                Intrinsics.checkNotNull(parent, "");
                function1.invoke(Integer.valueOf(((View) parent).getId()));
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setOnChooseAnotherClick(Function1<? super Integer, Unit> function1) {
        this.onChooseAnotherClick = function1;
    }

    /* JADX INFO: renamed from: isValueHidden, reason: from getter */
    public final boolean getIsValueHidden() {
        return this.isValueHidden;
    }

    /* JADX INFO: renamed from: isBadgeHighlighted, reason: from getter */
    public final boolean getIsBadgeHighlighted() {
        return this.isBadgeHighlighted;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public final Function1<Integer, Unit> getOnChooseAnotherClick() {
        return this.onChooseAnotherClick;
    }

    public final boolean getCollapsed() {
        return this.collapsed;
    }

    public final int getCardIcon() {
        return this.cardIcon;
    }

    public final CharSequence getButtonText() {
        return this.buttonText;
    }

    public final CharSequence getBalanceValue() {
        return this.balanceValue;
    }

    public final CharSequence getBalanceTitle() {
        return this.balanceTitle;
    }

    public final CharSequence getBadgeText() {
        return this.badgeText;
    }

    public final CharSequence getAccountName() {
        return this.accountName;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardTransferNormal(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardTransferNormal(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardTransferNormal(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
