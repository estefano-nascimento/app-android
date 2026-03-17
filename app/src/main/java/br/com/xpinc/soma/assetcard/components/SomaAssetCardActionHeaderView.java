package br.com.xpinc.soma.assetcard.components;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.soma.assetcard.R;
import br.com.xpinc.soma.assetcard.components.vo.IconType;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardActionHeaderVO;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardHeaderActionIconVO;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardHeaderInfoIconVO;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardTitleStampIconVO;
import br.com.xpinc.soma.assetcard.databinding.SomaAssetCardActionHeaderViewBinding;
import br.com.xpinc.soma.assetcard.databinding.SomaAssetCardHeaderInfoIconStringBinding;
import com.appsamurai.storyly.storylypresenter.storylylayer.x;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.tooltip.SomaTooltip;
import com.xpinc.soma.tooltip.SomaTooltipKt;
import com.xpinc.soma.tooltip.TooltipTextEncoding;
import com.xpinc.soma.typography.SomaBadgeRisk;
import com.xpinc.soma.utils.AccessibilityExtensionsKt;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 e2\u00020\u0001:\u0001eB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u001f\u0010\u0010\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0010\u0010\u0016J3\u0010\f\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00142\b\u0010\b\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\f\u0010\u0018J?\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0013\u0010\u001dJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u001eJ%\u0010\u0010\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0010\u0010 J\u001f\u0010!\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0010\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R*\u0010&\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u00178\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010,\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00102\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010-\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R\"\u00105\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010-\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R*\u00108\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010-\u001a\u0004\b9\u0010/\"\u0004\b:\u00101R\"\u0010<\u001a\u00020;8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR.\u0010C\u001a\u0004\u0018\u00010B2\b\u0010%\u001a\u0004\u0018\u00010B8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HRM\u0010K\u001a-\u0012\t\u0012\u00070\u0017¢\u0006\u0002\bJ\u0012\u000b\u0012\t\u0018\u00010\u0017¢\u0006\u0002\bJ\u0012\t\u0012\u00070\u0006¢\u0006\u0002\bJ\u0012\u0004\u0012\u00020\u000b\u0018\u00010I8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR*\u0010R\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010Q8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR0\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\u000b\u0018\u00010X8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R*\u0010`\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00148\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\b`\u0010b\"\u0004\bc\u0010d"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardActionHeaderView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardHeaderInfoIconVO;", "IsEnabledMessage", "(Ljava/util/List;)V", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardHeaderActionIconVO;", "ColorUtilsCompanion", "", "Landroid/view/View;", "(Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardHeaderInfoIconVO;Z)Landroid/view/View;", "", "(Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;)Landroid/view/View;", "p4", "Landroid/widget/ImageView;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;)Landroid/widget/ImageView;", "(Landroid/view/View;Ljava/lang/String;)V", "(Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardHeaderInfoIconVO;)Ljava/lang/Integer;", "Landroid/graphics/drawable/Drawable;", "(Ljava/lang/String;Ljava/lang/Integer;)Landroid/graphics/drawable/Drawable;", "FlutterError", "(Landroid/view/View;Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardHeaderInfoIconVO;)V", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetCardActionHeaderViewBinding;", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetCardActionHeaderViewBinding;", "value", "label", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "setLabel", "(Ljava/lang/String;)V", "labelTextColor", "I", "getLabelTextColor", "()I", "setLabelTextColor", "(I)V", "headerIconSize", "getHeaderIconSize", "setHeaderIconSize", "headerIconColor", "getHeaderIconColor", "setHeaderIconColor", "headerIconMargin", "getHeaderIconMargin", "setHeaderIconMargin", "Lcom/xpinc/soma/tooltip/TooltipTextEncoding;", "tooltipTextEncoding", "Lcom/xpinc/soma/tooltip/TooltipTextEncoding;", "getTooltipTextEncoding", "()Lcom/xpinc/soma/tooltip/TooltipTextEncoding;", "setTooltipTextEncoding", "(Lcom/xpinc/soma/tooltip/TooltipTextEncoding;)V", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardActionHeaderVO;", "headerVO", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardActionHeaderVO;", "getHeaderVO", "()Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardActionHeaderVO;", "setHeaderVO", "(Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardActionHeaderVO;)V", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "onActionClicked", "Lkotlin/jvm/functions/Function3;", "getOnActionClicked", "()Lkotlin/jvm/functions/Function3;", "setOnActionClicked", "(Lkotlin/jvm/functions/Function3;)V", "Lkotlin/Function0;", "onInfoIconClick", "Lkotlin/jvm/functions/Function0;", "getOnInfoIconClick", "()Lkotlin/jvm/functions/Function0;", "setOnInfoIconClick", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleStampIconVO;", "onStampClick", "Lkotlin/jvm/functions/Function1;", "getOnStampClick", "()Lkotlin/jvm/functions/Function1;", "setOnStampClick", "(Lkotlin/jvm/functions/Function1;)V", "isHeaderActionEnabled", "Z", "()Z", "setHeaderActionEnabled", "(Z)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAssetCardActionHeaderView extends ConstraintLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    private final SomaAssetCardActionHeaderViewBinding IsEnabledMessage;
    private int headerIconColor;
    private int headerIconMargin;
    private int headerIconSize;
    private SomaAssetCardActionHeaderVO headerVO;
    private boolean isHeaderActionEnabled;
    private String label;
    private int labelTextColor;
    private Function3<? super String, ? super String, ? super Integer, Unit> onActionClicked;
    private Function0<Unit> onInfoIconClick;
    private Function1<? super SomaAssetCardTitleStampIconVO, Unit> onStampClick;
    private TooltipTextEncoding tooltipTextEncoding;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i3);
        int i9 = ~(i3 | i5);
        int i10 = i7 | (~i3);
        int i11 = i9 | (~(i10 | i2));
        int i12 = (~i2) | i10;
        int i13 = i3 + i5 + i4 + (1134938392 * i) + ((-1730424158) * i6);
        int i14 = i13 * i13;
        int i15 = (1345404558 * i3) + 1061748736 + ((-382549644) * i5) + (1727954202 * i8) + ((-1283506547) * i11) + (1283506547 * i12) + ((-1666056192) * i4) + (1924136960 * i) + (748945408 * i6) + (912850944 * i14);
        int i16 = (i3 * 1914917686) + 639827133 + (i5 * 1914918628) + (i8 * (-942)) + (i11 * (-471)) + (i12 * 471) + (i4 * 1914918157) + (i * (-1451741640)) + (i6 * (-1338016710)) + (i14 * (-1605042176));
        int i17 = i15 + (i16 * i16 * (-230752256));
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetCardActionHeaderView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion;
            int i5 = i4 + 11;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 109;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            attributeSet = null;
        }
        i = (i3 & 4) != 0 ? R.attr.IsEnabledMessageCompanion : i;
        if ((i3 & 8) != 0) {
            int i10 = ColorUtils + 59;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            i2 = R.style.ColorUtils;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaAssetCardActionHeaderView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaAssetCardActionHeaderViewBinding somaAssetCardActionHeaderViewBindingIsEnabledMessageCompanion = SomaAssetCardActionHeaderViewBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaAssetCardActionHeaderViewBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessage = somaAssetCardActionHeaderViewBindingIsEnabledMessageCompanion;
        this.label = "";
        this.tooltipTextEncoding = TooltipTextEncoding.ColorUtilsCompanion;
        this.isHeaderActionEnabled = true;
        IsEnabledMessageCompanion();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaMetadataCompatBuilder, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.IMediaControllerCallback);
        if (string == null) {
            string = this.label;
            int i3 = IsEnabledMessageCompanion + 93;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 4 / 5;
            } else {
                int i5 = 2 % 2;
            }
        }
        setLabel(string);
        setLabelTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallbackDefault, this.labelTextColor));
        this.headerIconColor = typedArrayObtainStyledAttributes.getColor(R.styleable.RatingCompatStarStyle, this.headerIconColor);
        setHeaderIconSize((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallbackStubProxy, 0.0f));
        setHeaderIconMargin((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.IMediaControllerCallbackStub, 0.0f));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
        int i6 = ColorUtils + 15;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setLabel(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.label = str;
        this.IsEnabledMessage.ColorUtilsCompanion.setText(str);
        int i4 = ColorUtils + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setLabelTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 5;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.labelTextColor = i;
        this.IsEnabledMessage.ColorUtilsCompanion.setTextColor(i);
        int i5 = IsEnabledMessageCompanion + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setHeaderIconSize(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 115;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.headerIconSize = i;
            this.IsEnabledMessage.IsEnabledMessageCompanion.setHeaderIconSize(i);
            throw null;
        }
        this.headerIconSize = i;
        this.IsEnabledMessage.IsEnabledMessageCompanion.setHeaderIconSize(i);
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setHeaderIconMargin(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.headerIconMargin = i;
        this.IsEnabledMessage.IsEnabledMessageCompanion.setHeaderIconMargin(i);
        int i5 = ColorUtils + 15;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(SomaAssetCardActionHeaderView somaAssetCardActionHeaderView, SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaAssetCardActionHeaderView, "");
        Intrinsics.checkNotNullParameter(somaAssetCardTitleStampIconVO, "");
        Function1<? super SomaAssetCardTitleStampIconVO, Unit> function1 = somaAssetCardActionHeaderView.onStampClick;
        if (function1 != null) {
            function1.invoke(somaAssetCardTitleStampIconVO);
            int i4 = ColorUtils + 79;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    public final void setHeaderVO(SomaAssetCardActionHeaderVO somaAssetCardActionHeaderVO) {
        int i = 2 % 2;
        this.headerVO = somaAssetCardActionHeaderVO;
        if (somaAssetCardActionHeaderVO != null) {
            int i2 = IsEnabledMessageCompanion + 3;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String label = somaAssetCardActionHeaderVO.getLabel();
            String str = "";
            if (label == null) {
                label = "";
            }
            setLabel(label);
            Integer labelTextColor = somaAssetCardActionHeaderVO.getLabelTextColor();
            if (labelTextColor != null) {
                setLabelTextColor(labelTextColor.intValue());
            }
            SomaAssetCardTitleView somaAssetCardTitleView = this.IsEnabledMessage.IsEnabledMessageCompanion;
            somaAssetCardTitleView.setTitle(somaAssetCardActionHeaderVO.getTitle().getTitle());
            somaAssetCardTitleView.setSubtitle(somaAssetCardActionHeaderVO.getTitle().getSubtitle());
            String value = somaAssetCardActionHeaderVO.getTitle().getValue();
            if (value == null) {
                int i4 = ColorUtils + 117;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 19 / 0;
                }
            } else {
                str = value;
            }
            somaAssetCardTitleView.setValue(str);
            Integer titleTextColor = somaAssetCardActionHeaderVO.getTitle().getTitleTextColor();
            if (titleTextColor != null) {
                somaAssetCardTitleView.setTitleTextColor(titleTextColor.intValue());
            }
            Integer subtitleTextColor = somaAssetCardActionHeaderVO.getTitle().getSubtitleTextColor();
            if (subtitleTextColor != null) {
                int i6 = IsEnabledMessageCompanion + 33;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    somaAssetCardTitleView.setSubtitleTextColor(subtitleTextColor.intValue());
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                somaAssetCardTitleView.setSubtitleTextColor(subtitleTextColor.intValue());
            }
            Integer valueTextColor = somaAssetCardActionHeaderVO.getTitle().getValueTextColor();
            if (valueTextColor != null) {
                somaAssetCardTitleView.setValueTextColor(valueTextColor.intValue());
            }
            Boolean boolIsSubtitleSingleLine = somaAssetCardActionHeaderVO.getTitle().isSubtitleSingleLine();
            if (boolIsSubtitleSingleLine != null) {
                somaAssetCardTitleView.setSubtitleSingleLine(boolIsSubtitleSingleLine.booleanValue());
            }
            Integer titleMinLine = somaAssetCardActionHeaderVO.getTitle().getTitleMinLine();
            if (titleMinLine != null) {
                somaAssetCardTitleView.setTitleMinLines(titleMinLine.intValue());
            }
            List<SomaAssetCardTitleStampIconVO> stamps = somaAssetCardActionHeaderVO.getTitle().getStamps();
            if (stamps != null) {
                if (Intrinsics.areEqual(somaAssetCardActionHeaderVO.getTitle().getShowFullStamps(), Boolean.TRUE)) {
                    somaAssetCardTitleView.setBodyStamps(stamps);
                } else {
                    somaAssetCardTitleView.setStamps(stamps);
                }
                somaAssetCardTitleView.setOnStampClick(new Function1() { // from class: br.com.xpinc.soma.assetcard.components.SomaAssetCardActionHeaderView$$ExternalSyntheticLambda1
                    private static int ColorUtilsCompanion = 1;
                    private static int FlutterError;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i7 = 2 % 2;
                        int i8 = ColorUtilsCompanion + 85;
                        FlutterError = i8 % 128;
                        int i9 = i8 % 2;
                        Unit unit = (Unit) SomaAssetCardActionHeaderView.IsEnabledMessage(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), 1450806895, x.b.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessageCompanion, (SomaAssetCardTitleStampIconVO) obj2}, -1450806895, x.b.ColorUtilsCompanion());
                        int i10 = ColorUtilsCompanion + 17;
                        FlutterError = i10 % 128;
                        if (i10 % 2 != 0) {
                            int i11 = 90 / 0;
                        }
                        return unit;
                    }
                });
            }
            List<SomaAssetCardHeaderInfoIconVO> infoIcons = somaAssetCardActionHeaderVO.getInfoIcons();
            if (infoIcons != null) {
                IsEnabledMessage(infoIcons);
                int i7 = ColorUtils + 89;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
            List<SomaAssetCardHeaderActionIconVO> headerActions = somaAssetCardActionHeaderVO.getHeaderActions();
            if (headerActions != null) {
                int i9 = IsEnabledMessageCompanion + 95;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                IsEnabledMessage(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -1422329035, x.b.ColorUtilsCompanion(), new Object[]{this, headerActions}, 1422329036, x.b.ColorUtilsCompanion());
            }
        }
    }

    public final void setHeaderActionEnabled(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.isHeaderActionEnabled = z;
            obj.hashCode();
            throw null;
        }
        this.isHeaderActionEnabled = z;
        if (!(!z)) {
            LinearLayout linearLayout = this.IsEnabledMessage.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "");
            ViewExtentionKt.FlutterError(linearLayout);
            int i3 = IsEnabledMessageCompanion + 55;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        LinearLayout linearLayout2 = this.IsEnabledMessage.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "");
        ViewExtentionKt.IsEnabledMessageCompanion(linearLayout2);
        int i5 = IsEnabledMessageCompanion + 35;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        int i2 = ColorUtils + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void IsEnabledMessage(List<SomaAssetCardHeaderInfoIconVO> p0) {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayout = this.IsEnabledMessage.FlutterError;
        if (!p0.isEmpty()) {
            Intrinsics.checkNotNull(linearLayout);
            LinearLayout linearLayout2 = linearLayout;
            ViewGroup.LayoutParams layoutParams = linearLayout2.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.setMargins(0, 0, this.headerIconMargin, 0);
            linearLayout2.setLayoutParams(layoutParams2);
        }
        linearLayout.removeAllViews();
        Intrinsics.checkNotNull(linearLayout);
        ViewExtentionKt.FlutterError(linearLayout);
        int i4 = 0;
        for (Object obj : p0) {
            if (i4 < 0) {
                int i5 = ColorUtils + 25;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                CollectionsKt.throwIndexOverflow();
            }
            SomaAssetCardHeaderInfoIconVO somaAssetCardHeaderInfoIconVO = (SomaAssetCardHeaderInfoIconVO) obj;
            if (i4 == CollectionsKt.getLastIndex(p0)) {
                int i7 = ColorUtils + 15;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                z = true;
            } else {
                int i9 = ColorUtils + 125;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                z = false;
            }
            View viewIsEnabledMessage = IsEnabledMessage(somaAssetCardHeaderInfoIconVO, z);
            FlutterError(viewIsEnabledMessage, somaAssetCardHeaderInfoIconVO);
            linearLayout.addView(viewIsEnabledMessage);
            i4++;
        }
    }

    private static final void IsEnabledMessageCompanion(SomaAssetCardActionHeaderView somaAssetCardActionHeaderView, SomaAssetCardHeaderActionIconVO somaAssetCardHeaderActionIconVO, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaAssetCardActionHeaderView, "");
            Intrinsics.checkNotNullParameter(somaAssetCardHeaderActionIconVO, "");
            Function3<? super String, ? super String, ? super Integer, Unit> function3 = somaAssetCardActionHeaderView.onActionClicked;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaAssetCardActionHeaderView, "");
        Intrinsics.checkNotNullParameter(somaAssetCardHeaderActionIconVO, "");
        Function3<? super String, ? super String, ? super Integer, Unit> function32 = somaAssetCardActionHeaderView.onActionClicked;
        if (function32 != null) {
            function32.invoke(somaAssetCardHeaderActionIconVO.getActionType(), somaAssetCardHeaderActionIconVO.getAction(), Integer.valueOf(i));
            int i4 = ColorUtils + 125;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ImageView imageViewColorUtils;
        final SomaAssetCardActionHeaderView somaAssetCardActionHeaderView = (SomaAssetCardActionHeaderView) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        LinearLayout linearLayout = somaAssetCardActionHeaderView.IsEnabledMessage.IsEnabledMessage;
        linearLayout.removeAllViews();
        Intrinsics.checkNotNull(linearLayout);
        ViewExtentionKt.FlutterError(linearLayout);
        final int i2 = 0;
        for (Object obj : list) {
            int i3 = IsEnabledMessageCompanion + 67;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (i2 < 0) {
                int i5 = IsEnabledMessageCompanion + 65;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                CollectionsKt.throwIndexOverflow();
            }
            final SomaAssetCardHeaderActionIconVO somaAssetCardHeaderActionIconVO = (SomaAssetCardHeaderActionIconVO) obj;
            boolean z = i2 == CollectionsKt.getLastIndex(list);
            if (somaAssetCardHeaderActionIconVO.isSelected()) {
                int i7 = ColorUtils + 9;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    imageViewColorUtils = somaAssetCardActionHeaderView.ColorUtils(somaAssetCardHeaderActionIconVO.getActiveIconRef(), somaAssetCardHeaderActionIconVO.getActiveIconRes(), Integer.valueOf(somaAssetCardActionHeaderView.headerIconColor), z, somaAssetCardHeaderActionIconVO.getContentDescription());
                    int i8 = 7 / 0;
                } else {
                    imageViewColorUtils = somaAssetCardActionHeaderView.ColorUtils(somaAssetCardHeaderActionIconVO.getActiveIconRef(), somaAssetCardHeaderActionIconVO.getActiveIconRes(), Integer.valueOf(somaAssetCardActionHeaderView.headerIconColor), z, somaAssetCardHeaderActionIconVO.getContentDescription());
                }
            } else {
                imageViewColorUtils = somaAssetCardActionHeaderView.ColorUtils(somaAssetCardHeaderActionIconVO.getIdleIconRef(), somaAssetCardHeaderActionIconVO.getIdleIconRes(), Integer.valueOf(somaAssetCardActionHeaderView.headerIconColor), z, somaAssetCardHeaderActionIconVO.getContentDescription());
            }
            imageViewColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.soma.assetcard.components.SomaAssetCardActionHeaderView$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i9 = 2 % 2;
                    int i10 = FlutterError + 67;
                    ColorUtils = i10 % 128;
                    int i11 = i10 % 2;
                    SomaAssetCardActionHeaderView.ColorUtils(this.ColorUtilsCompanion, somaAssetCardHeaderActionIconVO, i2, view);
                    int i12 = ColorUtils + 75;
                    FlutterError = i12 % 128;
                    if (i12 % 2 != 0) {
                        throw null;
                    }
                }
            });
            linearLayout.addView(imageViewColorUtils);
            i2++;
        }
        return null;
    }

    private final View IsEnabledMessage(SomaAssetCardHeaderInfoIconVO p0, boolean p1) {
        ImageView imageViewIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[p0.getType().ordinal()];
        if (i2 == 1) {
            imageViewIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0.getIconRef(), ColorUtilsCompanion(p0), p1, p0.getContentDescription());
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int i3 = IsEnabledMessageCompanion + 121;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            imageViewIsEnabledMessageCompanion = ColorUtils(p0.getIconRef(), null, ColorUtilsCompanion(p0), p1, p0.getContentDescription());
            int i5 = ColorUtils + 3;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        int i7 = IsEnabledMessageCompanion + 41;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 61 / 0;
        }
        return imageViewIsEnabledMessageCompanion;
    }

    private final View IsEnabledMessageCompanion(String p0, Integer p1, boolean p2, String p3) {
        int i = 2 % 2;
        SomaBadgeRisk somaBadgeRiskColorUtilsCompanion = SomaAssetCardHeaderInfoIconStringBinding.ColorUtils(LayoutInflater.from(getContext()), this).ColorUtilsCompanion();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, this.headerIconSize);
        layoutParams.weight = 1.0f;
        if (!p2) {
            int i2 = ColorUtils + 109;
            IsEnabledMessageCompanion = i2 % 128;
            layoutParams.setMargins(0, 0, i2 % 2 != 0 ? this.headerIconMargin : this.headerIconMargin, 0);
        }
        somaBadgeRiskColorUtilsCompanion.setLayoutParams(layoutParams);
        somaBadgeRiskColorUtilsCompanion.setText(p0);
        somaBadgeRiskColorUtilsCompanion.setTintColorInt(p1);
        Intrinsics.checkNotNull(somaBadgeRiskColorUtilsCompanion);
        SomaBadgeRisk somaBadgeRisk = somaBadgeRiskColorUtilsCompanion;
        if (p3 != null) {
            int i3 = IsEnabledMessageCompanion + 63;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            p0 = p3;
        }
        IsEnabledMessage(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -837298193, x.b.ColorUtilsCompanion(), new Object[]{somaBadgeRisk, p0}, 837298196, x.b.ColorUtilsCompanion());
        Intrinsics.checkNotNullExpressionValue(somaBadgeRiskColorUtilsCompanion, "");
        int i5 = IsEnabledMessageCompanion + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return somaBadgeRisk;
    }

    private final ImageView ColorUtils(String p0, Integer p1, Integer p2, boolean p3, String p4) {
        int i = 2 % 2;
        ImageView imageView = new ImageView(getContext());
        int i2 = this.headerIconSize;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
        layoutParams.weight = 1.0f;
        if (!p3) {
            layoutParams.setMargins(0, 0, this.headerIconMargin, 0);
        }
        imageView.setLayoutParams(layoutParams);
        imageView.setImageDrawable(IsEnabledMessage(p0, p1));
        if (p2 != null) {
            ImageViewExtensionsKt.IsEnabledMessage(imageView, p2.intValue());
            int i3 = IsEnabledMessageCompanion + 51;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        ImageView imageView2 = imageView;
        if (p4 == null) {
            int i5 = IsEnabledMessageCompanion + 61;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            p4 = "";
        }
        IsEnabledMessage(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -837298193, x.b.ColorUtilsCompanion(), new Object[]{imageView2, p4}, 837298196, x.b.ColorUtilsCompanion());
        return imageView;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        View view = (View) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        view.setImportantForAccessibility(1);
        AccessibilityExtensionsKt.IsEnabledMessageCompanion(view, false, false, str, 3);
        int i4 = ColorUtils + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 1 / 0;
        }
        return null;
    }

    private final Integer ColorUtilsCompanion(SomaAssetCardHeaderInfoIconVO p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            p0.getColorHex();
            str.hashCode();
            throw null;
        }
        String colorHex = p0.getColorHex();
        if (colorHex != null) {
            int i3 = IsEnabledMessageCompanion + 17;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (!(!StringsKt.isBlank(colorHex))) {
                colorHex = null;
            }
            if (colorHex != null) {
                int i5 = ColorUtils + 1;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return Integer.valueOf(Color.parseColor(colorHex));
                }
                Integer.valueOf(Color.parseColor(colorHex));
                throw null;
            }
        }
        String colorRef = p0.getColorRef();
        if (colorRef != null) {
            str = StringsKt.isBlank(colorRef) ^ true ? colorRef : null;
            if (str != null) {
                int i6 = IsEnabledMessageCompanion + 63;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "");
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "");
                    return Integer.valueOf(ContextExtensionKt.ColorUtilsCompanion(context, ContextExtensionKt.ColorUtilsCompanion(context2, str)));
                }
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "");
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "");
                int i7 = 0 / 0;
                return Integer.valueOf(ContextExtensionKt.ColorUtilsCompanion(context3, ContextExtensionKt.ColorUtilsCompanion(context4, str)));
            }
        }
        Integer colorInt = p0.getColorInt();
        int i8 = ColorUtils + 75;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return colorInt;
    }

    private final Drawable IsEnabledMessage(String p0, Integer p1) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (p0 != null) {
            int i5 = i2 + 85;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            if (!(!StringsKt.isBlank(p0))) {
                p0 = null;
            }
            if (p0 != null) {
                Context context = getContext();
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "");
                Drawable drawable = ContextCompat.getDrawable(context, ContextExtensionKt.IsEnabledMessageCompanion(context2, p0));
                if (drawable != null) {
                    return drawable;
                }
            }
        }
        if (p1 == null) {
            return null;
        }
        return ContextCompat.getDrawable(getContext(), p1.intValue());
    }

    private final void FlutterError(View p0, SomaAssetCardHeaderInfoIconVO p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            p1.getTooltip();
            str.hashCode();
            throw null;
        }
        String tooltip = p1.getTooltip();
        if (tooltip != null) {
            str = StringsKt.isBlank(tooltip) ^ true ? tooltip : null;
            if (str != null) {
                p0.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.soma.assetcard.components.SomaAssetCardActionHeaderView$$ExternalSyntheticLambda2
                    private static int ColorUtils = 0;
                    private static int ColorUtilsCompanion = 1;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3 = 2 % 2;
                        int i4 = ColorUtilsCompanion + 121;
                        ColorUtils = i4 % 128;
                        int i5 = i4 % 2;
                        SomaAssetCardActionHeaderView.ColorUtilsCompanion(this.IsEnabledMessageCompanion, str, view);
                        int i6 = ColorUtilsCompanion + 95;
                        ColorUtils = i6 % 128;
                        if (i6 % 2 != 0) {
                            throw null;
                        }
                    }
                });
            }
        }
        int i3 = IsEnabledMessageCompanion + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtilsCompanion(String str, SomaAssetCardActionHeaderView somaAssetCardActionHeaderView, View view, SomaTooltip somaTooltip) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(somaAssetCardActionHeaderView, "");
        Intrinsics.checkNotNullParameter(somaTooltip, "");
        somaTooltip.IsEnabledMessage(str);
        TooltipTextEncoding tooltipTextEncoding = somaAssetCardActionHeaderView.tooltipTextEncoding;
        Intrinsics.checkNotNullParameter(tooltipTextEncoding, "");
        somaTooltip.ToggleMessageCompanion = tooltipTextEncoding;
        Intrinsics.checkNotNull(view);
        float fCenterX = ViewExtentionKt.ColorUtils(view).centerX();
        float f = ViewExtentionKt.ColorUtils(view).top;
        somaTooltip.ICustomTabsCallbackDefault = Float.valueOf(fCenterX);
        somaTooltip._BOUNDARY = Float.valueOf(f);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
        return unit;
    }

    private static final void FlutterError(final SomaAssetCardActionHeaderView somaAssetCardActionHeaderView, final String str, final View view) {
        FragmentManager supportFragmentManager;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaAssetCardActionHeaderView, "");
        Intrinsics.checkNotNullParameter(str, "");
        Function0<Unit> function0 = somaAssetCardActionHeaderView.onInfoIconClick;
        if (function0 != null) {
            function0.invoke();
        }
        if (!(somaAssetCardActionHeaderView.getContext() instanceof AppCompatActivity)) {
            Context context = somaAssetCardActionHeaderView.getContext();
            Intrinsics.checkNotNull(context, "");
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNull(baseContext, "");
            supportFragmentManager = ((AppCompatActivity) baseContext).getSupportFragmentManager();
            int i4 = ColorUtils + 105;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            Context context2 = somaAssetCardActionHeaderView.getContext();
            Intrinsics.checkNotNull(context2, "");
            supportFragmentManager = ((AppCompatActivity) context2).getSupportFragmentManager();
        }
        Intrinsics.checkNotNull(supportFragmentManager);
        SomaTooltip somaTooltipIsEnabledMessage = SomaTooltipKt.IsEnabledMessage(new Function1() { // from class: br.com.xpinc.soma.assetcard.components.SomaAssetCardActionHeaderView$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 119;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    SomaAssetCardActionHeaderView.ColorUtils(str, somaAssetCardActionHeaderView, view, (SomaTooltip) obj);
                    throw null;
                }
                Unit unitColorUtils = SomaAssetCardActionHeaderView.ColorUtils(str, somaAssetCardActionHeaderView, view, (SomaTooltip) obj);
                int i8 = IsEnabledMessage + 99;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                return unitColorUtils;
            }
        });
        Intrinsics.checkNotNullParameter(supportFragmentManager, "");
        somaTooltipIsEnabledMessage.show(supportFragmentManager, "SomaTooltip");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardActionHeaderView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SomaAssetCardActionHeaderView somaAssetCardActionHeaderView = (SomaAssetCardActionHeaderView) objArr[0];
        SomaAssetCardHeaderActionIconVO somaAssetCardHeaderActionIconVO = (SomaAssetCardHeaderActionIconVO) objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        View view = (View) objArr[3];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(somaAssetCardActionHeaderView, somaAssetCardHeaderActionIconVO, iIntValue);
                Callback.onClick_exit();
                return null;
            }
            IsEnabledMessageCompanion(somaAssetCardActionHeaderView, somaAssetCardHeaderActionIconVO, iIntValue);
            Callback.onClick_exit();
            int i4 = 29 / 0;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaAssetCardActionHeaderView somaAssetCardActionHeaderView = (SomaAssetCardActionHeaderView) objArr[0];
        SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO = (SomaAssetCardTitleStampIconVO) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(somaAssetCardActionHeaderView, somaAssetCardTitleStampIconVO);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(somaAssetCardActionHeaderView, somaAssetCardTitleStampIconVO);
        int i3 = IsEnabledMessageCompanion + 17;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public final void setTooltipTextEncoding(TooltipTextEncoding tooltipTextEncoding) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tooltipTextEncoding, "");
        this.tooltipTextEncoding = tooltipTextEncoding;
        int i4 = ColorUtils + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setOnStampClick(Function1<? super SomaAssetCardTitleStampIconVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.onStampClick = function1;
        if (i4 == 0) {
            int i5 = 1 / 0;
        }
        int i6 = i3 + 81;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setOnInfoIconClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.onInfoIconClick = function0;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setOnActionClicked(Function3<? super String, ? super String, ? super Integer, Unit> function3) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.onActionClicked = function3;
        int i5 = i3 + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setHeaderIconColor(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 57;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        this.headerIconColor = i;
        int i6 = i4 + 51;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    public final boolean isHeaderActionEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isHeaderActionEnabled;
        if (i3 == 0) {
            int i4 = 46 / 0;
        }
        return z;
    }

    public final TooltipTextEncoding getTooltipTextEncoding() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        TooltipTextEncoding tooltipTextEncoding = this.tooltipTextEncoding;
        int i4 = i3 + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 76 / 0;
        }
        return tooltipTextEncoding;
    }

    public final Function1<SomaAssetCardTitleStampIconVO, Unit> getOnStampClick() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 93;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        Function1 function1 = this.onStampClick;
        int i4 = i2 + 21;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return function1;
        }
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getOnInfoIconClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.onInfoIconClick;
        int i5 = i2 + 53;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return function0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function3<String, String, Integer, Unit> getOnActionClicked() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.onActionClicked;
        }
        throw null;
    }

    public final int getLabelTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.labelTextColor;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 50 / 0;
        }
        return i4;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final SomaAssetCardActionHeaderVO getHeaderVO() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        SomaAssetCardActionHeaderVO somaAssetCardActionHeaderVO = this.headerVO;
        int i4 = i2 + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return somaAssetCardActionHeaderVO;
        }
        obj.hashCode();
        throw null;
    }

    public final int getHeaderIconSize() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 115;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.headerIconSize;
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public final int getHeaderIconMargin() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.headerIconMargin;
        if (i3 != 0) {
            int i5 = 13 / 0;
        }
        return i4;
    }

    public final int getHeaderIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.headerIconColor;
        int i6 = i2 + 1;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    private static void ColorUtilsCompanion(View p0, String p1) {
        IsEnabledMessage(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -837298193, x.b.ColorUtilsCompanion(), new Object[]{p0, p1}, 837298196, x.b.ColorUtilsCompanion());
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(SomaAssetCardActionHeaderView somaAssetCardActionHeaderView, String str, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(somaAssetCardActionHeaderView, str, view);
                throw null;
            }
            FlutterError(somaAssetCardActionHeaderView, str, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 55;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private final void ColorUtilsCompanion(List<SomaAssetCardHeaderActionIconVO> p0) {
        IsEnabledMessage(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -1422329035, x.b.ColorUtilsCompanion(), new Object[]{this, p0}, 1422329036, x.b.ColorUtilsCompanion());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardActionHeaderView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardActionHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetCardActionHeaderView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = FlutterError + 93;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit ColorUtils(String str, SomaAssetCardActionHeaderView somaAssetCardActionHeaderView, View view, SomaTooltip somaTooltip) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(str, somaAssetCardActionHeaderView, view, somaTooltip);
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(str, somaAssetCardActionHeaderView, view, somaTooltip);
        int i3 = IsEnabledMessageCompanion + 101;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ void ColorUtils(SomaAssetCardActionHeaderView somaAssetCardActionHeaderView, SomaAssetCardHeaderActionIconVO somaAssetCardHeaderActionIconVO, int i, View view) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 109;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            IsEnabledMessage(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -603214170, x.b.ColorUtilsCompanion(), new Object[]{somaAssetCardActionHeaderView, somaAssetCardHeaderActionIconVO, Integer.valueOf(i), view}, 603214172, x.b.ColorUtilsCompanion());
            throw null;
        }
        IsEnabledMessage(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), -603214170, x.b.ColorUtilsCompanion(), new Object[]{somaAssetCardActionHeaderView, somaAssetCardHeaderActionIconVO, Integer.valueOf(i), view}, 603214172, x.b.ColorUtilsCompanion());
        int i4 = ColorUtils + 21;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[IconType.values().length];
            try {
                iArr[IconType.ColorUtils.ordinal()] = 1;
                int i = ColorUtilsCompanion + 11;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IconType.IsEnabledMessage.ordinal()] = 2;
                int i4 = ColorUtilsCompanion + 1;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaAssetCardActionHeaderView somaAssetCardActionHeaderView, String str, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(somaAssetCardActionHeaderView, str, view);
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
    }

    public static /* synthetic */ Unit FlutterError(SomaAssetCardActionHeaderView somaAssetCardActionHeaderView, SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO) {
        return (Unit) IsEnabledMessage(x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), 1450806895, x.b.ColorUtilsCompanion(), new Object[]{somaAssetCardActionHeaderView, somaAssetCardTitleStampIconVO}, -1450806895, x.b.ColorUtilsCompanion());
    }
}
