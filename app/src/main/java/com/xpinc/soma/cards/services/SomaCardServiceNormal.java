package com.xpinc.soma.cards.services;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.cards.databinding.SomaCardServiceNormalBinding;
import com.xpinc.soma.cards.services.vo.SomaCardServiceVO;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001;B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR:\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00102\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00108\u0001@AX\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00188\u0001@AX\u0081\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR.\u0010\u001f\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0001@AX\u0081\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010%\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0001@AX\u0081\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R.\u0010(\u001a\u0004\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u00188\u0001@AX\u0081\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001a\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR.\u0010,\u001a\u0004\u0018\u00010+2\b\u0010\u0011\u001a\u0004\u0018\u00010+8\u0001@AX\u0081\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R.\u00102\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0001@AX\u0081\u000e¢\u0006\u0012\n\u0004\b2\u0010 \u001a\u0004\b3\u0010\"\"\u0004\b4\u0010$R.\u00105\u001a\u0004\u0018\u00010\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0001@AX\u0081\u000e¢\u0006\u0012\n\u0004\b5\u0010 \u001a\u0004\b6\u0010\"\"\u0004\b7\u0010$R\u0014\u00109\u001a\u0002088\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b9\u0010:"}, d2 = {"Lcom/xpinc/soma/cards/services/SomaCardServiceNormal;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/cards/services/vo/SomaCardServiceVO;", "content", "", "setContent$cards_release", "(Lcom/xpinc/soma/cards/services/vo/SomaCardServiceVO;)V", "Lkotlin/Function0;", "value", "clickListener", "Lkotlin/jvm/functions/Function0;", "getClickListener$cards_release", "()Lkotlin/jvm/functions/Function0;", "setClickListener$cards_release", "(Lkotlin/jvm/functions/Function0;)V", "", "label", "Ljava/lang/String;", "getLabel$cards_release", "()Ljava/lang/String;", "setLabel$cards_release", "(Ljava/lang/String;)V", "labelTextColor", "Ljava/lang/Integer;", "getLabelTextColor$cards_release", "()Ljava/lang/Integer;", "setLabelTextColor$cards_release", "(Ljava/lang/Integer;)V", "descriptionMaxLines", "getDescriptionMaxLines$cards_release", "setDescriptionMaxLines$cards_release", "title", "getTitle$cards_release", "setTitle$cards_release", "", "description", "Ljava/lang/CharSequence;", "getDescription$cards_release", "()Ljava/lang/CharSequence;", "setDescription$cards_release", "(Ljava/lang/CharSequence;)V", "icon", "getIcon$cards_release", "setIcon$cards_release", "iconColor", "getIconColor$cards_release", "setIconColor$cards_release", "Lcom/xpinc/soma/cards/databinding/SomaCardServiceNormalBinding;", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardServiceNormalBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardServiceNormal extends ConstraintLayout {
    private static final Companion Companion = new Companion(null);
    private final SomaCardServiceNormalBinding IsEnabledMessageCompanion;
    private Function0<Unit> clickListener;
    private CharSequence description;
    private Integer descriptionMaxLines;
    private Integer icon;
    private Integer iconColor;
    private String label;
    private Integer labelTextColor;
    private String title;

    public /* synthetic */ SomaCardServiceNormal(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtils : i, (i3 & 8) != 0 ? R.style.WakelockPlusApiCompanionExternalSyntheticLambda0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCardServiceNormal(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, null, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaCardServiceNormalBinding somaCardServiceNormalBindingColorUtils = SomaCardServiceNormalBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaCardServiceNormalBindingColorUtils, "");
        this.IsEnabledMessageCompanion = somaCardServiceNormalBindingColorUtils;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.getDefaultViewModelCreationExtras, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setLabel$cards_release(typedArrayObtainStyledAttributes.getString(R.styleable.getOnBackPressedDispatcher));
        setLabelTextColor$cards_release(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.getViewModelStore, 0)));
        setTitle$cards_release(typedArrayObtainStyledAttributes.getString(R.styleable.onActivityResult));
        setDescription$cards_release(typedArrayObtainStyledAttributes.getString(R.styleable.getDefaultViewModelProviderFactory));
        setIcon$cards_release(Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(R.styleable.getSavedStateRegistry, 0)));
        setIconColor$cards_release(Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.getFullyDrawnReporter, 0)));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setClickListener$cards_release(final Function0<Unit> function0) {
        this.clickListener = function0;
        if (function0 != null) {
            setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.services.SomaCardServiceNormal$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SomaCardServiceNormal.IsEnabledMessage(function0, view);
                }
            });
        }
    }

    public final void setLabel$cards_release(String str) {
        this.label = str;
        SomaBadgeNotification somaBadgeNotification = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            Intrinsics.checkNotNull(somaBadgeNotification);
            ViewExtentionKt.IsEnabledMessageCompanion(somaBadgeNotification);
        } else {
            Intrinsics.checkNotNull(somaBadgeNotification);
            ViewExtentionKt.FlutterError(somaBadgeNotification);
        }
        somaBadgeNotification.setText(str2);
    }

    public final void setLabelTextColor$cards_release(Integer num) {
        this.labelTextColor = num;
        if (num != null) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setTextColor(num.intValue());
        }
    }

    public final void setDescriptionMaxLines$cards_release(Integer num) {
        this.descriptionMaxLines = num;
        if (num != null) {
            this.IsEnabledMessageCompanion.FlutterError.setMaxLines(num.intValue());
        }
    }

    public final void setTitle$cards_release(String str) {
        this.title = str;
        this.IsEnabledMessageCompanion.IsEnabledMessage.setText(str);
    }

    public final void setDescription$cards_release(CharSequence charSequence) {
        this.description = charSequence;
        this.IsEnabledMessageCompanion.FlutterError.setText(charSequence);
    }

    public final void setIcon$cards_release(Integer num) {
        this.icon = num;
        if (num != null) {
            this.IsEnabledMessageCompanion.ColorUtils.setImageResource(num.intValue());
        }
    }

    public final void setIconColor$cards_release(Integer num) {
        this.iconColor = num;
        if (num != null) {
            int iIntValue = num.intValue();
            AppCompatImageView appCompatImageView = this.IsEnabledMessageCompanion.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ImageViewExtensionsKt.IsEnabledMessage(appCompatImageView, iIntValue);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/cards/services/SomaCardServiceNormal$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setContent$cards_release(SomaCardServiceVO content) {
        String string;
        Intrinsics.checkNotNullParameter(content, "");
        setLabel$cards_release(content.IsEnabledMessage);
        setTitle$cards_release(content.IsEnabledMessageCompanion);
        setDescription$cards_release(content.ColorUtilsCompanion);
        Integer numValueOf = content.WakelockPlusApiCompanion;
        if (numValueOf == null) {
            String str = content.FlutterError;
            if (str != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                numValueOf = Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(context, str));
            } else {
                numValueOf = null;
            }
        }
        setIcon$cards_release(numValueOf);
        String str2 = this.label;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            String str3 = this.label;
            String str4 = this.title;
            CharSequence charSequence = this.description;
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            sb.append(". ");
            sb.append(str4);
            sb.append(", ");
            sb.append((Object) charSequence);
            sb.append(".");
            string = sb.toString();
        } else {
            String str5 = this.title;
            CharSequence charSequence2 = this.description;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str5);
            sb2.append(", ");
            sb2.append((Object) charSequence2);
            sb2.append(".");
            string = sb2.toString();
        }
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(this, false, true, string, 1);
    }

    /* JADX INFO: renamed from: getTitle$cards_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: getLabelTextColor$cards_release, reason: from getter */
    public final Integer getLabelTextColor() {
        return this.labelTextColor;
    }

    /* JADX INFO: renamed from: getLabel$cards_release, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: getIconColor$cards_release, reason: from getter */
    public final Integer getIconColor() {
        return this.iconColor;
    }

    /* JADX INFO: renamed from: getIcon$cards_release, reason: from getter */
    public final Integer getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: getDescriptionMaxLines$cards_release, reason: from getter */
    public final Integer getDescriptionMaxLines() {
        return this.descriptionMaxLines;
    }

    /* JADX INFO: renamed from: getDescription$cards_release, reason: from getter */
    public final CharSequence getDescription() {
        return this.description;
    }

    public final Function0<Unit> getClickListener$cards_release() {
        return this.clickListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardServiceNormal(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardServiceNormal(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardServiceNormal(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
