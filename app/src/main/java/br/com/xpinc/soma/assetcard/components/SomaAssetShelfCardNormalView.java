package br.com.xpinc.soma.assetcard.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import br.com.xpinc.soma.assetcard.R;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardBodyItemInfoVO;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardTitleStampIconVO;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO;
import br.com.xpinc.soma.assetcard.databinding.SomaAssetShelfCardViewBinding;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u0000 G2\u00020\u0001:\u0001GB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R0\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00178\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR0\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00178\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR0\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00178\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u001b\"\u0004\b$\u0010\u001dR*\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010%8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R0\u0010-\u001a\u0010\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00178\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0019\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u0010\u001dRM\u00102\u001a-\u0012\t\u0012\u00070\u0011¢\u0006\u0002\b1\u0012\u000b\u0012\t\u0018\u00010\u0011¢\u0006\u0002\b1\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b1\u0012\u0004\u0012\u00020\u000b\u0018\u0001008\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R.\u00109\u001a\u0004\u0018\u00010\u000e2\b\u00108\u001a\u0004\u0018\u00010\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010\u0010R*\u0010>\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR*\u0010D\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010?\u001a\u0004\bE\u0010A\"\u0004\bF\u0010C"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetShelfCardNormalView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "()V", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetShelfCardVO;", "IsEnabledMessage", "(Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetShelfCardVO;)V", "", "FlutterError", "(Ljava/lang/String;)V", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetShelfCardViewBinding;", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetShelfCardViewBinding;", "ColorUtils", "Lkotlin/Function1;", "onCardClick", "Lkotlin/jvm/functions/Function1;", "getOnCardClick", "()Lkotlin/jvm/functions/Function1;", "setOnCardClick", "(Lkotlin/jvm/functions/Function1;)V", "onButtonClick", "getOnButtonClick", "setOnButtonClick", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleStampIconVO;", "onStampClick", "getOnStampClick", "setOnStampClick", "Lkotlin/Function0;", "infoIconClick", "Lkotlin/jvm/functions/Function0;", "getInfoIconClick", "()Lkotlin/jvm/functions/Function0;", "setInfoIconClick", "(Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardBodyItemInfoVO;", "onBodyItemInfoClick", "getOnBodyItemInfoClick", "setOnBodyItemInfoClick", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "actionIconClicked", "Lkotlin/jvm/functions/Function3;", "getActionIconClicked", "()Lkotlin/jvm/functions/Function3;", "setActionIconClicked", "(Lkotlin/jvm/functions/Function3;)V", "value", "content", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetShelfCardVO;", "getContent", "()Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetShelfCardVO;", "setContent", "padding", "I", "getPadding", "()I", "setPadding", "(I)V", "footerInfoTextColor", "getFooterInfoTextColor", "setFooterInfoTextColor", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAssetShelfCardNormalView extends LinearLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaAssetShelfCardViewBinding ColorUtils;
    private Function3<? super String, ? super String, ? super Integer, Unit> actionIconClicked;
    private SomaAssetShelfCardVO content;
    private int footerInfoTextColor;
    private Function0<Unit> infoIconClick;
    private Function1<? super SomaAssetCardBodyItemInfoVO, Unit> onBodyItemInfoClick;
    private Function1<? super String, Unit> onButtonClick;
    private Function1<? super String, Unit> onCardClick;
    private Function1<? super SomaAssetCardTitleStampIconVO, Unit> onStampClick;
    private int padding;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetShelfCardNormalView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtils + 33;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = IsEnabledMessage + 103;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = R.attr.FlutterError;
                throw null;
            }
            i = R.attr.FlutterError;
        }
        if ((i3 & 8) != 0) {
            i2 = R.style.FlutterError;
            int i8 = IsEnabledMessage + 79;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 % 2;
            }
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaAssetShelfCardNormalView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaAssetShelfCardViewBinding somaAssetShelfCardViewBindingColorUtils = SomaAssetShelfCardViewBinding.ColorUtils(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaAssetShelfCardViewBindingColorUtils, "");
        this.ColorUtils = somaAssetShelfCardViewBindingColorUtils;
        ColorUtilsCompanion();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatCallbackCallbackHandler, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setPadding((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatCallbackMediaSessionCallbackApi21, 0.0f));
        setFooterInfoTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatCallback, this.footerInfoTextColor));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setContent(SomaAssetShelfCardVO somaAssetShelfCardVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.content = somaAssetShelfCardVO;
            obj.hashCode();
            throw null;
        }
        this.content = somaAssetShelfCardVO;
        if (somaAssetShelfCardVO != null) {
            IsEnabledMessage(somaAssetShelfCardVO);
        }
        int i3 = ColorUtils + 57;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setFooterInfoTextColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.footerInfoTextColor = i;
        if (i != 0) {
            this.ColorUtils.ColorUtils.setTextColor(i);
            int i5 = IsEnabledMessage + 77;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        setOrientation(1);
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(SomaAssetShelfCardNormalView somaAssetShelfCardNormalView, SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaAssetShelfCardNormalView, "");
        Intrinsics.checkNotNullParameter(somaAssetCardTitleStampIconVO, "");
        Function1<? super SomaAssetCardTitleStampIconVO, Unit> function1 = somaAssetShelfCardNormalView.onStampClick;
        if (function1 != null) {
            int i2 = ColorUtils + 75;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            function1.invoke(somaAssetCardTitleStampIconVO);
            if (i3 == 0) {
                throw null;
            }
        }
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessage(SomaAssetShelfCardVO p0) {
        int i = 2 % 2;
        FlutterError(p0.getAction());
        setFooterInfoTextColor(this.footerInfoTextColor);
        SomaAssetShelfCardViewBinding somaAssetShelfCardViewBinding = this.ColorUtils;
        SomaAssetCardActionHeaderView somaAssetCardActionHeaderView = somaAssetShelfCardViewBinding.IsEnabledMessage;
        somaAssetCardActionHeaderView.setOnActionClicked(this.actionIconClicked);
        somaAssetCardActionHeaderView.setOnInfoIconClick(this.infoIconClick);
        somaAssetCardActionHeaderView.setHeaderVO(p0.getHeader());
        somaAssetCardActionHeaderView.setOnStampClick(new Function1() { // from class: br.com.xpinc.soma.assetcard.components.SomaAssetShelfCardNormalView$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 121;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SomaAssetShelfCardNormalView somaAssetShelfCardNormalView = this.IsEnabledMessageCompanion;
                SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO = (SomaAssetCardTitleStampIconVO) obj;
                if (i4 == 0) {
                    return SomaAssetShelfCardNormalView.IsEnabledMessage(somaAssetShelfCardNormalView, somaAssetCardTitleStampIconVO);
                }
                SomaAssetShelfCardNormalView.IsEnabledMessage(somaAssetShelfCardNormalView, somaAssetCardTitleStampIconVO);
                throw null;
            }
        });
        somaAssetShelfCardViewBinding.IsEnabledMessageCompanion.setInfoIconAction(this.onBodyItemInfoClick);
        somaAssetShelfCardViewBinding.IsEnabledMessageCompanion.setItems(p0.getBodyItems());
        SomaAssetCardButtonsView somaAssetCardButtonsView = somaAssetShelfCardViewBinding.ColorUtilsCompanion;
        somaAssetCardButtonsView.setClickAction(this.onButtonClick);
        somaAssetCardButtonsView.setButtons(p0.getButtons());
        String footerInfo = p0.getFooterInfo();
        if (footerInfo != null) {
            int i2 = ColorUtils + 73;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0 ? !(!StringsKt.isBlank(footerInfo)) : !StringsKt.isBlank(footerInfo)) {
                int i3 = IsEnabledMessage;
                int i4 = i3 + 39;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                int i6 = i3 + 21;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 2 / 4;
                }
                footerInfo = null;
            }
            if (footerInfo != null) {
                int i8 = ColorUtils + 111;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 != 0) {
                    SomaTextView somaTextView = somaAssetShelfCardViewBinding.ColorUtils;
                    Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                    ViewExtentionKt.FlutterError(somaTextView);
                    somaAssetShelfCardViewBinding.ColorUtils.setText(footerInfo);
                    return;
                }
                SomaTextView somaTextView2 = somaAssetShelfCardViewBinding.ColorUtils;
                Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
                ViewExtentionKt.FlutterError(somaTextView2);
                somaAssetShelfCardViewBinding.ColorUtils.setText(footerInfo);
                obj.hashCode();
                throw null;
            }
        }
    }

    private static final void IsEnabledMessage(SomaAssetShelfCardNormalView somaAssetShelfCardNormalView, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaAssetShelfCardNormalView, "");
            Function1<? super String, Unit> function1 = somaAssetShelfCardNormalView.onCardClick;
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaAssetShelfCardNormalView, "");
        Function1<? super String, Unit> function12 = somaAssetShelfCardNormalView.onCardClick;
        if (function12 != null) {
            function12.invoke(str);
        }
        int i3 = IsEnabledMessage + 111;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        r4 = 6 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        setOnClickListener(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0011, code lost:
    
        if (r4 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if (r4 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        setOnClickListener(new br.com.xpinc.soma.assetcard.components.SomaAssetShelfCardNormalView$$ExternalSyntheticLambda0(r3, r4));
        r4 = br.com.xpinc.soma.assetcard.components.SomaAssetShelfCardNormalView.ColorUtils + 69;
        br.com.xpinc.soma.assetcard.components.SomaAssetShelfCardNormalView.IsEnabledMessage = r4 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if ((r4 % 2) != 0) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(final java.lang.String r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.assetcard.components.SomaAssetShelfCardNormalView.IsEnabledMessage
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.components.SomaAssetShelfCardNormalView.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L14
            r1 = 2
            int r1 = r1 / 0
            if (r4 == 0) goto L2d
            goto L16
        L14:
            if (r4 == 0) goto L2d
        L16:
            br.com.xpinc.soma.assetcard.components.SomaAssetShelfCardNormalView$$ExternalSyntheticLambda0 r1 = new br.com.xpinc.soma.assetcard.components.SomaAssetShelfCardNormalView$$ExternalSyntheticLambda0
            r1.<init>()
            r3.setOnClickListener(r1)
            int r4 = br.com.xpinc.soma.assetcard.components.SomaAssetShelfCardNormalView.ColorUtils
            int r4 = r4 + 69
            int r1 = r4 % 128
            br.com.xpinc.soma.assetcard.components.SomaAssetShelfCardNormalView.IsEnabledMessage = r1
            int r4 = r4 % r0
            if (r4 != 0) goto L2c
            r4 = 6
            int r4 = r4 / 0
        L2c:
            return
        L2d:
            r4 = 0
            r3.setOnClickListener(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.assetcard.components.SomaAssetShelfCardNormalView.FlutterError(java.lang.String):void");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetShelfCardNormalView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setPadding(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.padding = i;
        View root = this.ColorUtils.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        if (layoutParams == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int i5 = IsEnabledMessage + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            setPadding(i, i, i, i);
            root.setLayoutParams(layoutParams);
        } else {
            setPadding(i, i, i, i);
            root.setLayoutParams(layoutParams);
            throw null;
        }
    }

    public final void setOnStampClick(Function1<? super SomaAssetCardTitleStampIconVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.onStampClick = function1;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOnCardClick(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.onCardClick = function1;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 21;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setOnButtonClick(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.onButtonClick = function1;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setOnBodyItemInfoClick(Function1<? super SomaAssetCardBodyItemInfoVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.onBodyItemInfoClick = function1;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 21 / 0;
        }
    }

    public final void setInfoIconClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.infoIconClick = function0;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setActionIconClicked(Function3<? super String, ? super String, ? super Integer, Unit> function3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.actionIconClicked = function3;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 92 / 0;
        }
    }

    public final int getPadding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.padding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function1<SomaAssetCardTitleStampIconVO, Unit> getOnStampClick() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.onStampClick;
        }
        throw null;
    }

    public final Function1<String, Unit> getOnCardClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.onCardClick;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function1<String, Unit> getOnButtonClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.onButtonClick;
        int i5 = i3 + 85;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final Function1<SomaAssetCardBodyItemInfoVO, Unit> getOnBodyItemInfoClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.onBodyItemInfoClick;
        }
        throw null;
    }

    public final Function0<Unit> getInfoIconClick() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.infoIconClick;
        int i5 = i2 + 75;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 28 / 0;
        }
        return function0;
    }

    public final int getFooterInfoTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.footerInfoTextColor;
        }
        throw null;
    }

    public final SomaAssetShelfCardVO getContent() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        SomaAssetShelfCardVO somaAssetShelfCardVO = this.content;
        int i4 = i2 + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaAssetShelfCardVO;
    }

    public final Function3<String, String, Integer, Unit> getActionIconClicked() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Function3 function3 = this.actionIconClicked;
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 82 / 0;
        }
        return function3;
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(SomaAssetShelfCardNormalView somaAssetShelfCardNormalView, String str, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(somaAssetShelfCardNormalView, str);
                Callback.onClick_exit();
            } else {
                IsEnabledMessage(somaAssetShelfCardNormalView, str);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetShelfCardNormalView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetShelfCardNormalView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetShelfCardNormalView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void ColorUtils(SomaAssetShelfCardNormalView somaAssetShelfCardNormalView, String str, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(somaAssetShelfCardNormalView, str, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 52 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaAssetShelfCardNormalView somaAssetShelfCardNormalView, SomaAssetCardTitleStampIconVO somaAssetCardTitleStampIconVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(somaAssetShelfCardNormalView, somaAssetCardTitleStampIconVO);
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        return unitFlutterError;
    }
}
