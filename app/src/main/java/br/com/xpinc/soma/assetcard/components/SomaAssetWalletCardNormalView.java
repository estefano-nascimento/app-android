package br.com.xpinc.soma.assetcard.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xpinc.soma.assetcard.R;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetWalletCardVO;
import br.com.xpinc.soma.assetcard.databinding.SomaAssetWalletCardViewBinding;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u0000 72\u00020\u0001:\u00017B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R0\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00178\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR0\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00178\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR:\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010!2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010!8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R.\u0010)\u001a\u0004\u0018\u00010\u000e2\b\u0010\"\u001a\u0004\u0018\u00010\u000e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\u0010R*\u0010.\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u00104\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010/\u001a\u0004\b5\u00101\"\u0004\b6\u00103"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetWalletCardNormalView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "ColorUtilsCompanion", "()V", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetWalletCardVO;", "IsEnabledMessage", "(Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetWalletCardVO;)V", "", "FlutterError", "(Ljava/lang/String;)V", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetWalletCardViewBinding;", "Lbr/com/xpinc/soma/assetcard/databinding/SomaAssetWalletCardViewBinding;", "ColorUtils", "Lkotlin/Function1;", "onCardClick", "Lkotlin/jvm/functions/Function1;", "getOnCardClick", "()Lkotlin/jvm/functions/Function1;", "setOnCardClick", "(Lkotlin/jvm/functions/Function1;)V", "onButtonClick", "getOnButtonClick", "setOnButtonClick", "Lkotlin/Function0;", "value", "onSharedClick", "Lkotlin/jvm/functions/Function0;", "getOnSharedClick", "()Lkotlin/jvm/functions/Function0;", "setOnSharedClick", "(Lkotlin/jvm/functions/Function0;)V", "content", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetWalletCardVO;", "getContent", "()Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetWalletCardVO;", "setContent", "padding", "I", "getPadding", "()I", "setPadding", "(I)V", "footerInfoTextColor", "getFooterInfoTextColor", "setFooterInfoTextColor", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAssetWalletCardNormalView extends LinearLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static final Companion Companion = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaAssetWalletCardViewBinding ColorUtils;
    private SomaAssetWalletCardVO content;
    private int footerInfoTextColor;
    private Function1<? super String, Unit> onButtonClick;
    private Function1<? super String, Unit> onCardClick;
    private Function0<Unit> onSharedClick;
    private int padding;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetWalletCardNormalView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 83;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = ColorUtils + 109;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            i = R.attr.FlutterError;
            int i8 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            i2 = R.style.FlutterError;
            int i9 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaAssetWalletCardNormalView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaAssetWalletCardViewBinding somaAssetWalletCardViewBindingColorUtilsCompanion = SomaAssetWalletCardViewBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(somaAssetWalletCardViewBindingColorUtilsCompanion, "");
        this.ColorUtils = somaAssetWalletCardViewBindingColorUtilsCompanion;
        ColorUtilsCompanion();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatMediaSessionImplApi191, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setPadding((int) typedArrayObtainStyledAttributes.getDimension(R.styleable.MediaSessionCompatMediaSessionImplApi18, 0.0f));
        setFooterInfoTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi19, this.footerInfoTextColor));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setOnSharedClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.onSharedClick = function0;
            this.ColorUtils.IsEnabledMessage.setOnSharedClick(function0);
            throw null;
        }
        this.onSharedClick = function0;
        this.ColorUtils.IsEnabledMessage.setOnSharedClick(function0);
        int i3 = IsEnabledMessageCompanion + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setContent(SomaAssetWalletCardVO somaAssetWalletCardVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.content = somaAssetWalletCardVO;
        if (somaAssetWalletCardVO != null) {
            int i5 = i3 + 45;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            IsEnabledMessage(somaAssetWalletCardVO);
            int i7 = IsEnabledMessageCompanion + 123;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setFooterInfoTextColor(int r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView.ColorUtils
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            r3.footerInfoTextColor = r4
            r1 = 47
            int r1 = r1 / 0
            if (r4 == 0) goto L22
            goto L1b
        L17:
            r3.footerInfoTextColor = r4
            if (r4 == 0) goto L22
        L1b:
            br.com.xpinc.soma.assetcard.databinding.SomaAssetWalletCardViewBinding r1 = r3.ColorUtils
            com.xpinc.soma.typography.SomaTextView r1 = r1.ColorUtils
            r1.setTextColor(r4)
        L22:
            int r4 = br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView.IsEnabledMessageCompanion
            int r4 = r4 + 79
            int r1 = r4 % 128
            br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView.ColorUtils = r1
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView.setFooterInfoTextColor(int):void");
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        setOrientation(1);
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(SomaAssetWalletCardVO p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(p0.getAction());
        setFooterInfoTextColor(this.footerInfoTextColor);
        SomaAssetWalletCardViewBinding somaAssetWalletCardViewBinding = this.ColorUtils;
        somaAssetWalletCardViewBinding.IsEnabledMessage.setHeaderVO(p0.getHeader());
        somaAssetWalletCardViewBinding.ColorUtilsCompanion.setItems(p0.getBodyItems());
        SomaAssetCardButtonsView somaAssetCardButtonsView = somaAssetWalletCardViewBinding.FlutterError;
        somaAssetCardButtonsView.setClickAction(this.onButtonClick);
        somaAssetCardButtonsView.setButtons(p0.getButtons());
        String footerInfo = p0.getFooterInfo();
        Object obj = null;
        if (footerInfo != null) {
            int i4 = IsEnabledMessageCompanion + 111;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            if (!(!StringsKt.isBlank(footerInfo))) {
                int i6 = ColorUtils + 101;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                footerInfo = null;
            }
            if (footerInfo != null) {
                int i8 = IsEnabledMessageCompanion + 59;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                SomaTextView somaTextView = somaAssetWalletCardViewBinding.ColorUtils;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ViewExtentionKt.FlutterError(somaTextView);
                somaAssetWalletCardViewBinding.ColorUtils.setText(footerInfo);
            }
        }
        int i10 = ColorUtils + 125;
        IsEnabledMessageCompanion = i10 % 128;
        if (i10 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(SomaAssetWalletCardNormalView somaAssetWalletCardNormalView, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaAssetWalletCardNormalView, "");
        Function1<? super String, Unit> function1 = somaAssetWalletCardNormalView.onCardClick;
        if (function1 != null) {
            int i4 = ColorUtils + 125;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(str);
            if (i5 == 0) {
                int i6 = 98 / 0;
            }
        }
        int i7 = ColorUtils + 25;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            throw null;
        }
    }

    private final void FlutterError(final String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (p0 == null) {
            setOnClickListener(null);
            return;
        }
        setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 51;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    SomaAssetWalletCardNormalView.IsEnabledMessage(this.ColorUtilsCompanion, p0, view);
                    int i5 = 64 / 0;
                } else {
                    SomaAssetWalletCardNormalView.IsEnabledMessage(this.ColorUtilsCompanion, p0, view);
                }
                int i6 = IsEnabledMessage + 27;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 29 / 0;
                }
            }
        });
        int i3 = IsEnabledMessageCompanion + 51;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/SomaAssetWalletCardNormalView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0046, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004e, code lost:
    
        throw new kotlin.TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0023, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0035, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        setPadding(r5, r5, r5, r5);
        r1.setLayoutParams(r2);
        r5 = br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView.IsEnabledMessageCompanion + 37;
        br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView.ColorUtils = r5 % 128;
        r5 = r5 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setPadding(int r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView.ColorUtils
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L26
            r4.padding = r5
            br.com.xpinc.soma.assetcard.databinding.SomaAssetWalletCardViewBinding r1 = r4.ColorUtils
            android.view.View r1 = r1.getRoot()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            r3 = 70
            int r3 = r3 / 0
            if (r2 == 0) goto L47
            goto L37
        L26:
            r4.padding = r5
            br.com.xpinc.soma.assetcard.databinding.SomaAssetWalletCardViewBinding r1 = r4.ColorUtils
            android.view.View r1 = r1.getRoot()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            if (r2 == 0) goto L47
        L37:
            r4.setPadding(r5, r5, r5, r5)
            r1.setLayoutParams(r2)
            int r5 = br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView.IsEnabledMessageCompanion
            int r5 = r5 + 37
            int r1 = r5 % 128
            br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView.ColorUtils = r1
            int r5 = r5 % r0
            return
        L47:
            kotlin.TypeCastException r5 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView.setPadding(int):void");
    }

    public final void setOnCardClick(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.onCardClick = function1;
        int i5 = i2 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOnButtonClick(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.onButtonClick = function1;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int getPadding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.padding;
        }
        throw null;
    }

    public final Function0<Unit> getOnSharedClick() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.onSharedClick;
        int i5 = i2 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final Function1<String, Unit> getOnCardClick() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.onCardClick;
        int i5 = i3 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 22 / 0;
        }
        return function1;
    }

    public final Function1<String, Unit> getOnButtonClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.onButtonClick;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return function1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getFooterInfoTextColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.footerInfoTextColor;
        if (i3 == 0) {
            int i5 = 30 / 0;
        }
        return i4;
    }

    public final SomaAssetWalletCardVO getContent() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaAssetWalletCardVO somaAssetWalletCardVO = this.content;
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return somaAssetWalletCardVO;
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(SomaAssetWalletCardNormalView somaAssetWalletCardNormalView, String str, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(somaAssetWalletCardNormalView, str);
            Callback.onClick_exit();
            int i4 = ColorUtils + 51;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetWalletCardNormalView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetWalletCardNormalView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetWalletCardNormalView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = IsEnabledMessage + 57;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(SomaAssetWalletCardNormalView somaAssetWalletCardNormalView, String str, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(somaAssetWalletCardNormalView, str, view);
        int i4 = IsEnabledMessageCompanion + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
    }
}
