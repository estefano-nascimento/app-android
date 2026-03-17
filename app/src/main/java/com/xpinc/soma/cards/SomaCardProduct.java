package com.xpinc.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.analytics.SomaAnalyticsAction;
import com.xpinc.soma.analytics.SomaAnalyticsManager;
import com.xpinc.soma.cards.databinding.SomaCardProductMdBinding;
import com.xpinc.soma.cards.databinding.SomaCardProductSkeletonMdBinding;
import com.xpinc.soma.cards.databinding.SomaCardProductSkeletonSmBinding;
import com.xpinc.soma.cards.databinding.SomaCardProductSmBinding;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u0012J+\u0010 \u001a\u00020\u0010*\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u001e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00100\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010\u0012R\u0018\u0010\u0011\u001a\u0006*\u00020#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010$R\u0018\u0010\u0016\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010&R\u0018\u0010\u0014\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0018\u0010 \u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010*R\u0018\u0010\u000e\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u001d\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010.R\u0018\u0010,\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010/R*\u00103\u001a\u0002012\u0006\u00102\u001a\u0002018\u0017@WX\u0096\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u00109\u001a\u00020\r8\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R*\u0010?\u001a\u00020\f2\u0006\u00102\u001a\u00020\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0016\u0010G\u001a\u0004\u0018\u00010E8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010FR\u0016\u0010\"\u001a\u0004\u0018\u00010H8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010IR\u0016\u0010J\u001a\u0004\u0018\u00010H8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u0010IR\u0016\u0010K\u001a\u0004\u0018\u00010H8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010IR\u0016\u0010N\u001a\u0004\u0018\u00010L8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010MR\u0016\u0010O\u001a\u0004\u0018\u00010H8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010IR\u0016\u0010P\u001a\u0004\u0018\u00010E8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010FR*\u0010Q\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR.\u0010X\u001a\u0004\u0018\u00010W2\b\u00102\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R*\u0010^\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b^\u0010R\u001a\u0004\b_\u0010T\"\u0004\b`\u0010VR.\u0010a\u001a\u0004\u0018\u00010W2\b\u00102\u001a\u0004\u0018\u00010W8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\ba\u0010Y\u001a\u0004\bb\u0010[\"\u0004\bc\u0010]R.\u0010d\u001a\u0004\u0018\u00010\u001e2\b\u00102\u001a\u0004\u0018\u00010\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR.\u0010j\u001a\u0004\u0018\u00010\u001e2\b\u00102\u001a\u0004\u0018\u00010\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bj\u0010e\u001a\u0004\bk\u0010g\"\u0004\bl\u0010iR.\u0010m\u001a\u0004\u0018\u00010\u001e2\b\u00102\u001a\u0004\u0018\u00010\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bm\u0010e\u001a\u0004\bn\u0010g\"\u0004\bo\u0010iR.\u0010q\u001a\u0004\u0018\u00010p2\b\u00102\u001a\u0004\u0018\u00010p8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR.\u0010w\u001a\u0004\u0018\u00010\u001e2\b\u00102\u001a\u0004\u0018\u00010\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bw\u0010e\u001a\u0004\bx\u0010g\"\u0004\by\u0010iR*\u0010z\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bz\u0010e\u001a\u0004\b{\u0010g\"\u0004\b|\u0010iR*\u0010}\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b}\u0010R\u001a\u0004\b~\u0010T\"\u0004\b\u007f\u0010V"}, d2 = {"Lcom/xpinc/soma/cards/SomaCardProduct;", "Landroidx/cardview/widget/CardView;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/xpinc/soma/cards/CardSize;", "Landroid/view/View;", "ColorUtilsCompanion", "(Lcom/xpinc/soma/cards/CardSize;)Landroid/view/View;", "", "IsEnabledMessage", "()V", "", "IsEnabledMessageCompanion", "(Z)V", "FlutterError", "Landroid/view/View$OnClickListener;", "onClick", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "onclick", "setRefreshClickListener", "ToggleMessage", "", "Lkotlin/Function0;", "ColorUtils", "(Landroid/view/View;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "WakelockPlusApi", "Landroid/view/LayoutInflater;", "Landroid/view/LayoutInflater;", "Lcom/xpinc/soma/cards/databinding/SomaCardProductMdBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardProductMdBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardProductSmBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardProductSmBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardProductSkeletonMdBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardProductSkeletonMdBinding;", "Lcom/xpinc/soma/cards/databinding/SomaCardProductSkeletonSmBinding;", "WakelockPlusApiCompanion", "Lcom/xpinc/soma/cards/databinding/SomaCardProductSkeletonSmBinding;", "Z", "Landroid/view/View$OnClickListener;", "Messages_gKt", "Lcom/xpinc/soma/view/StateComponent$State;", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "cardSize", "Lcom/xpinc/soma/cards/CardSize;", "getCardSize", "()Lcom/xpinc/soma/cards/CardSize;", "setCardSize", "(Lcom/xpinc/soma/cards/CardSize;)V", "Landroid/widget/ImageView;", "()Landroid/widget/ImageView;", "ToggleMessageCompanion", "Lcom/xpinc/soma/typography/SomaTextView;", "()Lcom/xpinc/soma/typography/SomaTextView;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "Lcom/xpinc/soma/typography/LinkText;", "()Lcom/xpinc/soma/typography/LinkText;", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanioncodec2", "iconResource", "I", "getIconResource", "()I", "setIconResource", "(I)V", "Landroid/graphics/drawable/Drawable;", "icon", "Landroid/graphics/drawable/Drawable;", "getIcon", "()Landroid/graphics/drawable/Drawable;", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "errorIconResource", "getErrorIconResource", "setErrorIconResource", "errorIcon", "getErrorIcon", "setErrorIcon", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subtitle", "getSubtitle", "setSubtitle", "description", "getDescription", "setDescription", "Landroid/text/SpannableStringBuilder;", "spannableDescription", "Landroid/text/SpannableStringBuilder;", "getSpannableDescription", "()Landroid/text/SpannableStringBuilder;", "setSpannableDescription", "(Landroid/text/SpannableStringBuilder;)V", "linkText", "getLinkText", "setLinkText", "errorMessage", "getErrorMessage", "setErrorMessage", "iconColorTint", "getIconColorTint", "setIconColorTint"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardProduct extends CardView implements StateComponent {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LayoutInflater IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private View.OnClickListener WakelockPlusApiCompanion;
    private SomaCardProductMdBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private View.OnClickListener Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private SomaCardProductSmBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private SomaCardProductSkeletonMdBinding ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private SomaCardProductSkeletonSmBinding ColorUtilsCompanion;
    private CardSize cardSize;
    private StateComponent.State currentState;
    private View currentView;
    private String description;
    private Drawable errorIcon;
    private int errorIconResource;
    private String errorMessage;
    private Drawable icon;
    private int iconColorTint;
    private int iconResource;
    private String linkText;
    private SpannableStringBuilder spannableDescription;
    private String subtitle;
    private String title;

    public /* synthetic */ SomaCardProduct(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.WakelockPlusApiCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessageCompanion : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaCardProduct(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = LayoutInflater.from(context);
        this.ToggleMessage = true;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.currentView = this;
        this.cardSize = CardSize.IsEnabledMessage;
        String string = context.getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string, "");
        this.errorMessage = string;
        this.iconColorTint = ContextCompat.getColor(context, R.color.ColorUtils);
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, R.styleable.BackEventCompatCompanion, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        CardSize cardSize = CardSize.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.Cancellable, 0)];
        setCurrentView(ColorUtilsCompanion(cardSize));
        setCardSize(cardSize);
        setIcon(typedArrayObtainStyledAttributes.getDrawable(R.styleable.ComponentActivity));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.r8lambda2cjYUgBL_h3GYXosVpuLYmdKjEI);
        setErrorIcon(drawable == null ? ContextCompat.getDrawable(getContext(), R.drawable.ColorUtils) : drawable);
        setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.r8lambdarJQNM1M7Vkmb7bGfu3UBP50ggDI));
        setSubtitle(typedArrayObtainStyledAttributes.getString(R.styleable._init_lambda3));
        setDescription(typedArrayObtainStyledAttributes.getString(R.styleable.r8lambdaDTZRGZitIBXEcu3Rq13U4SdaQt0));
        setLinkText(typedArrayObtainStyledAttributes.getString(R.styleable.r8lambdaO2bz0ZEuUtwXm7DlWI3o8br_Srs));
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.r8lambda7aKmqYuIF_m7fi95T1aOJxSNE);
        String str = string2;
        string2 = (str == null || str.length() == 0) ? null : string2;
        if (string2 == null) {
            string2 = getContext().getString(R.string.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(string2, "");
        }
        setErrorMessage(string2);
        this.ToggleMessage = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BackEventCompat, true);
        setIconColorTint(typedArrayObtainStyledAttributes.getColor(R.styleable.r8lambdaTBM3L3VS_9NHmoEBNDr8MKJejY8, ContextCompat.getColor(getContext(), R.color.ColorUtils)));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        setBackgroundColor(ContextCompat.getColor(getContext(), android.R.color.transparent));
    }

    public final void setCurrentState(StateComponent.State state) {
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        IsEnabledMessage();
    }

    public final void setCardSize(CardSize cardSize) {
        Intrinsics.checkNotNullParameter(cardSize, "");
        this.cardSize = cardSize;
        IsEnabledMessage();
    }

    private final ImageView FlutterError() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.cardSize.ordinal()];
        if (i == 1) {
            SomaCardProductSmBinding somaCardProductSmBinding = this.IsEnabledMessageCompanion;
            return somaCardProductSmBinding != null ? somaCardProductSmBinding.IsEnabledMessageCompanion : null;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        SomaCardProductMdBinding somaCardProductMdBinding = this.FlutterError;
        return somaCardProductMdBinding != null ? somaCardProductMdBinding.ColorUtils : null;
    }

    private final SomaTextView WakelockPlusApiCompanion() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.cardSize.ordinal()];
        if (i == 1) {
            SomaCardProductSmBinding somaCardProductSmBinding = this.IsEnabledMessageCompanion;
            if (somaCardProductSmBinding != null) {
                return somaCardProductSmBinding.WakelockPlusApiCompanion;
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            SomaCardProductMdBinding somaCardProductMdBinding = this.FlutterError;
            if (somaCardProductMdBinding != null) {
                return somaCardProductMdBinding.ToggleMessageCompanion;
            }
        }
        return null;
    }

    private final SomaTextView Messages_gKt() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.cardSize.ordinal()];
        if (i == 1) {
            return null;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        SomaCardProductMdBinding somaCardProductMdBinding = this.FlutterError;
        if (somaCardProductMdBinding != null) {
            return somaCardProductMdBinding.WakelockPlusApi;
        }
        return null;
    }

    private final SomaTextView ColorUtils() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.cardSize.ordinal()];
        if (i == 1) {
            SomaCardProductSmBinding somaCardProductSmBinding = this.IsEnabledMessageCompanion;
            if (somaCardProductSmBinding != null) {
                return somaCardProductSmBinding.ColorUtils;
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            SomaCardProductMdBinding somaCardProductMdBinding = this.FlutterError;
            if (somaCardProductMdBinding != null) {
                return somaCardProductMdBinding.IsEnabledMessageCompanion;
            }
        }
        return null;
    }

    private final LinkText ToggleMessageCompanion() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.cardSize.ordinal()];
        if (i == 1) {
            return null;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        SomaCardProductMdBinding somaCardProductMdBinding = this.FlutterError;
        if (somaCardProductMdBinding != null) {
            return somaCardProductMdBinding.WakelockPlusApiCompanion;
        }
        return null;
    }

    private final SomaTextView IsEnabledMessageCompanion() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.cardSize.ordinal()];
        if (i == 1) {
            SomaCardProductSmBinding somaCardProductSmBinding = this.IsEnabledMessageCompanion;
            if (somaCardProductSmBinding != null) {
                return somaCardProductSmBinding.IsEnabledMessage;
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            SomaCardProductMdBinding somaCardProductMdBinding = this.FlutterError;
            if (somaCardProductMdBinding != null) {
                return somaCardProductMdBinding.FlutterError;
            }
        }
        return null;
    }

    private final ImageView ColorUtilsCompanion() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.cardSize.ordinal()];
        if (i == 1) {
            SomaCardProductSmBinding somaCardProductSmBinding = this.IsEnabledMessageCompanion;
            if (somaCardProductSmBinding != null) {
                return somaCardProductSmBinding.ColorUtilsCompanion;
            }
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            SomaCardProductMdBinding somaCardProductMdBinding = this.FlutterError;
            if (somaCardProductMdBinding != null) {
                return somaCardProductMdBinding.ColorUtilsCompanion;
            }
        }
        return null;
    }

    public final void setIconResource(int i) {
        this.iconResource = i;
        setIcon(ContextCompat.getDrawable(getContext(), this.iconResource));
    }

    public final void setIcon(Drawable drawable) {
        this.icon = drawable;
        ImageView imageViewFlutterError = FlutterError();
        if (imageViewFlutterError != null) {
            imageViewFlutterError.setImageDrawable(this.icon);
        }
    }

    public final void setErrorIconResource(int i) {
        this.errorIconResource = i;
        setErrorIcon(ContextCompat.getDrawable(getContext(), this.errorIconResource));
    }

    public final void setErrorIcon(Drawable drawable) {
        this.errorIcon = drawable;
        ImageView imageViewColorUtilsCompanion = ColorUtilsCompanion();
        if (imageViewColorUtilsCompanion != null) {
            imageViewColorUtilsCompanion.setImageDrawable(this.errorIcon);
        }
    }

    public final void setTitle(String str) {
        this.title = str;
        final SomaTextView somaTextViewWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        if (somaTextViewWakelockPlusApiCompanion != null) {
            ColorUtils(somaTextViewWakelockPlusApiCompanion, this.title, new Function0() { // from class: com.xpinc.soma.cards.SomaCardProduct$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SomaCardProduct.ColorUtils(somaTextViewWakelockPlusApiCompanion, this);
                }
            });
        }
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
        SomaTextView somaTextViewMessages_gKt = Messages_gKt();
        if (somaTextViewMessages_gKt != null) {
            somaTextViewMessages_gKt.setText(this.subtitle);
        }
    }

    public final void setDescription(String str) {
        this.description = str;
        SomaTextView somaTextViewColorUtils = ColorUtils();
        if (somaTextViewColorUtils != null) {
            somaTextViewColorUtils.setText(this.description);
        }
    }

    public final void setSpannableDescription(SpannableStringBuilder spannableStringBuilder) {
        SomaTextView somaTextViewColorUtils;
        this.spannableDescription = spannableStringBuilder;
        if (spannableStringBuilder == null || (somaTextViewColorUtils = ColorUtils()) == null) {
            return;
        }
        somaTextViewColorUtils.setText(this.spannableDescription);
    }

    public final void setLinkText(String str) {
        this.linkText = str;
        final LinkText linkTextToggleMessageCompanion = ToggleMessageCompanion();
        if (linkTextToggleMessageCompanion != null) {
            ColorUtils(linkTextToggleMessageCompanion, this.linkText, new Function0() { // from class: com.xpinc.soma.cards.SomaCardProduct$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SomaCardProduct.FlutterError(linkTextToggleMessageCompanion, this);
                }
            });
        }
    }

    public final void setErrorMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.errorMessage = str;
        SomaTextView somaTextViewIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (somaTextViewIsEnabledMessageCompanion != null) {
            somaTextViewIsEnabledMessageCompanion.setText(this.errorMessage);
        }
    }

    public final void setIconColorTint(int i) {
        this.iconColorTint = i;
        ImageView imageViewFlutterError = FlutterError();
        if (imageViewFlutterError != null) {
            ImageViewExtensionsKt.IsEnabledMessage(imageViewFlutterError, this.iconColorTint);
        }
        ImageView imageViewColorUtilsCompanion = ColorUtilsCompanion();
        if (imageViewColorUtilsCompanion != null) {
            ImageViewExtensionsKt.IsEnabledMessage(imageViewColorUtilsCompanion, this.iconColorTint);
        }
    }

    private final View ColorUtilsCompanion(CardSize p0) {
        SomaCardProductSmBinding somaCardProductSmBinding;
        int i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i == 1) {
            SomaCardProductSmBinding somaCardProductSmBindingColorUtilsCompanion = SomaCardProductSmBinding.ColorUtilsCompanion(this.IsEnabledMessage, this);
            this.IsEnabledMessageCompanion = somaCardProductSmBindingColorUtilsCompanion;
            somaCardProductSmBinding = somaCardProductSmBindingColorUtilsCompanion;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            SomaCardProductMdBinding somaCardProductMdBindingColorUtilsCompanion = SomaCardProductMdBinding.ColorUtilsCompanion(this.IsEnabledMessage, this);
            this.FlutterError = somaCardProductMdBindingColorUtilsCompanion;
            somaCardProductSmBinding = somaCardProductMdBindingColorUtilsCompanion;
        }
        View root = somaCardProductSmBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        return root;
    }

    public final void IsEnabledMessage() {
        SomaCardProductSkeletonSmBinding somaCardProductSkeletonSmBinding;
        this.FlutterError = null;
        this.IsEnabledMessageCompanion = null;
        this.ColorUtils = null;
        this.ColorUtilsCompanion = null;
        int i = WhenMappings.$EnumSwitchMapping$1[getCurrentState().ordinal()];
        if (i == 1 || i == 2) {
            removeAllViews();
            setCurrentView(ColorUtilsCompanion(this.cardSize));
            IsEnabledMessageCompanion(getCurrentState() == StateComponent.State.ColorUtilsCompanion);
            FlutterError(getCurrentState() == StateComponent.State.ColorUtils);
            setIcon(this.icon);
            setTitle(this.title);
            setSubtitle(this.subtitle);
            setDescription(this.description);
            setSpannableDescription(this.spannableDescription);
            setLinkText(this.linkText);
            setErrorIcon(this.errorIcon);
            setErrorMessage(this.errorMessage);
            setIconColorTint(this.iconColorTint);
            return;
        }
        if (i == 3) {
            removeAllViews();
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.cardSize.ordinal()];
            if (i2 == 1) {
                SomaCardProductSkeletonSmBinding somaCardProductSkeletonSmBindingFlutterError = SomaCardProductSkeletonSmBinding.FlutterError(this.IsEnabledMessage, this);
                this.ColorUtilsCompanion = somaCardProductSkeletonSmBindingFlutterError;
                somaCardProductSkeletonSmBinding = somaCardProductSkeletonSmBindingFlutterError;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                SomaCardProductSkeletonMdBinding somaCardProductSkeletonMdBindingFlutterError = SomaCardProductSkeletonMdBinding.FlutterError(this.IsEnabledMessage, this);
                this.ColorUtils = somaCardProductSkeletonMdBindingFlutterError;
                somaCardProductSkeletonSmBinding = somaCardProductSkeletonMdBindingFlutterError;
            }
            setCurrentView(somaCardProductSkeletonSmBinding.getRoot());
            return;
        }
        Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
    }

    private final void IsEnabledMessageCompanion(boolean p0) {
        if (p0) {
            ImageView imageViewFlutterError = FlutterError();
            if (imageViewFlutterError != null) {
                ViewExtentionKt.FlutterError(imageViewFlutterError);
            }
            SomaTextView somaTextViewWakelockPlusApiCompanion = WakelockPlusApiCompanion();
            if (somaTextViewWakelockPlusApiCompanion != null) {
                ViewExtentionKt.FlutterError(somaTextViewWakelockPlusApiCompanion);
            }
            SomaTextView somaTextViewMessages_gKt = Messages_gKt();
            if (somaTextViewMessages_gKt != null) {
                ViewExtentionKt.FlutterError(somaTextViewMessages_gKt);
            }
            SomaTextView somaTextViewColorUtils = ColorUtils();
            if (somaTextViewColorUtils != null) {
                ViewExtentionKt.FlutterError(somaTextViewColorUtils);
            }
            LinkText linkTextToggleMessageCompanion = ToggleMessageCompanion();
            if (linkTextToggleMessageCompanion != null) {
                ViewExtentionKt.FlutterError(linkTextToggleMessageCompanion);
                return;
            }
            return;
        }
        ImageView imageViewFlutterError2 = FlutterError();
        if (imageViewFlutterError2 != null) {
            ViewExtentionKt.ColorUtilsCompanion(imageViewFlutterError2);
        }
        SomaTextView somaTextViewWakelockPlusApiCompanion2 = WakelockPlusApiCompanion();
        if (somaTextViewWakelockPlusApiCompanion2 != null) {
            ViewExtentionKt.ColorUtilsCompanion(somaTextViewWakelockPlusApiCompanion2);
        }
        SomaTextView somaTextViewMessages_gKt2 = Messages_gKt();
        if (somaTextViewMessages_gKt2 != null) {
            ViewExtentionKt.ColorUtilsCompanion(somaTextViewMessages_gKt2);
        }
        SomaTextView somaTextViewColorUtils2 = ColorUtils();
        if (somaTextViewColorUtils2 != null) {
            ViewExtentionKt.ColorUtilsCompanion(somaTextViewColorUtils2);
        }
        LinkText linkTextToggleMessageCompanion2 = ToggleMessageCompanion();
        if (linkTextToggleMessageCompanion2 != null) {
            ViewExtentionKt.ColorUtilsCompanion(linkTextToggleMessageCompanion2);
        }
    }

    private final void FlutterError(boolean p0) {
        if (p0) {
            ImageView imageViewColorUtilsCompanion = ColorUtilsCompanion();
            if (imageViewColorUtilsCompanion != null) {
                ViewExtentionKt.FlutterError(imageViewColorUtilsCompanion);
            }
            SomaTextView somaTextViewIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            if (somaTextViewIsEnabledMessageCompanion != null) {
                ViewExtentionKt.FlutterError(somaTextViewIsEnabledMessageCompanion);
                return;
            }
            return;
        }
        ImageView imageViewColorUtilsCompanion2 = ColorUtilsCompanion();
        if (imageViewColorUtilsCompanion2 != null) {
            ViewExtentionKt.IsEnabledMessageCompanion(imageViewColorUtilsCompanion2);
        }
        SomaTextView somaTextViewIsEnabledMessageCompanion2 = IsEnabledMessageCompanion();
        if (somaTextViewIsEnabledMessageCompanion2 != null) {
            ViewExtentionKt.IsEnabledMessageCompanion(somaTextViewIsEnabledMessageCompanion2);
        }
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClick) {
        this.Messages_gKt = onClick;
        super.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardProduct$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardProduct.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
            }
        });
    }

    public final void setRefreshClickListener(View.OnClickListener onclick) {
        this.WakelockPlusApiCompanion = onclick;
        super.setOnClickListener(new View.OnClickListener() { // from class: com.xpinc.soma.cards.SomaCardProduct$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SomaCardProduct.ColorUtilsCompanion(this.IsEnabledMessageCompanion, view);
            }
        });
    }

    private final void ToggleMessage() {
        if (WhenMappings.$EnumSwitchMapping$1[getCurrentState().ordinal()] == 2) {
            View.OnClickListener onClickListener = this.WakelockPlusApiCompanion;
            if (onClickListener != null) {
                onClickListener.onClick(this);
                return;
            }
            return;
        }
        View.OnClickListener onClickListener2 = this.Messages_gKt;
        if (onClickListener2 != null) {
            onClickListener2.onClick(this);
        }
    }

    private static void ColorUtils(View view, String str, Function0<Unit> function0) {
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            ViewExtentionKt.IsEnabledMessageCompanion(view);
        } else {
            ViewExtentionKt.FlutterError(view);
            function0.invoke();
        }
    }

    private final void WakelockPlusApi() {
        if (this.ToggleMessage) {
            SomaAnalyticsManager.Companion companion = SomaAnalyticsManager.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            SomaAnalyticsAction somaAnalyticsAction = SomaAnalyticsAction.IsEnabledMessageCompanion;
            String str = this.title;
            SomaAnalyticsManager.Companion.FlutterError(context, "card", TtmlNode.RUBY_BASE, somaAnalyticsAction, (str == null && (str = this.subtitle) == null) ? "" : str);
        }
    }

    public static /* synthetic */ Unit ColorUtils(SomaTextView somaTextView, SomaCardProduct somaCardProduct) {
        Intrinsics.checkNotNullParameter(somaTextView, "");
        Intrinsics.checkNotNullParameter(somaCardProduct, "");
        somaTextView.setText(somaCardProduct.title);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit FlutterError(LinkText linkText, SomaCardProduct somaCardProduct) {
        Intrinsics.checkNotNullParameter(linkText, "");
        Intrinsics.checkNotNullParameter(somaCardProduct, "");
        linkText.setText(somaCardProduct.linkText);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaCardProduct somaCardProduct, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardProduct, "");
            somaCardProduct.WakelockPlusApi();
            somaCardProduct.ToggleMessage();
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaCardProduct somaCardProduct, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(somaCardProduct, "");
            somaCardProduct.WakelockPlusApi();
            somaCardProduct.ToggleMessage();
        } finally {
            Callback.onClick_exit();
        }
    }

    public final void setCurrentView(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final SpannableStringBuilder getSpannableDescription() {
        return this.spannableDescription;
    }

    public final String getLinkText() {
        return this.linkText;
    }

    public final int getIconResource() {
        return this.iconResource;
    }

    public final int getIconColorTint() {
        return this.iconColorTint;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getErrorIconResource() {
        return this.errorIconResource;
    }

    public final Drawable getErrorIcon() {
        return this.errorIcon;
    }

    public final String getDescription() {
        return this.description;
    }

    public final View getCurrentView() {
        return this.currentView;
    }

    public final StateComponent.State getCurrentState() {
        return this.currentState;
    }

    public final CardSize getCardSize() {
        return this.cardSize;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardProduct(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CardSize.values().length];
            try {
                iArr[CardSize.IsEnabledMessage.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardSize.ColorUtilsCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[StateComponent.State.values().length];
            try {
                iArr2[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[StateComponent.State.ColorUtils.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[StateComponent.State.WakelockPlusApi.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardProduct(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaCardProduct(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
