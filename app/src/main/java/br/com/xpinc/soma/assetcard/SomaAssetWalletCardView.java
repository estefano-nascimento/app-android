package br.com.xpinc.soma.assetcard;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xpinc.soma.assetcard.components.SomaAssetCardSkeletonView;
import br.com.xpinc.soma.assetcard.components.SomaAssetWalletCardNormalView;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetWalletCardVO;
import com.google.crypto.tink.util.SecretBytes;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0001IB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u001b\u0010\u000f\u001a\u00020\u00108CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\r\u001a\u00020\u00158CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017R0\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\f\u0018\u00010\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR0\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\f\u0018\u00010\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR*\u0010$\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010#8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R.\u0010,\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00102\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R*\u00108\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00103\u001a\u0004\b9\u00105\"\u0004\b:\u00107R*\u0010<\u001a\u00020;2\u0006\u0010+\u001a\u00020;8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010C\u001a\u00020B2\u0006\u0010+\u001a\u00020B8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H"}, d2 = {"Lbr/com/xpinc/soma/assetcard/SomaAssetWalletCardView;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "FlutterError", "Lbr/com/xpinc/soma/assetcard/components/SomaAssetWalletCardNormalView;", "ColorUtils", "Lkotlin/Lazy;", "IsEnabledMessage", "()Lbr/com/xpinc/soma/assetcard/components/SomaAssetWalletCardNormalView;", "Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardSkeletonView;", "ColorUtilsCompanion", "()Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardSkeletonView;", "Lkotlin/Function1;", "", "onCardClick", "Lkotlin/jvm/functions/Function1;", "getOnCardClick", "()Lkotlin/jvm/functions/Function1;", "setOnCardClick", "(Lkotlin/jvm/functions/Function1;)V", "onButtonClick", "getOnButtonClick", "setOnButtonClick", "Lkotlin/Function0;", "onSharedClick", "Lkotlin/jvm/functions/Function0;", "getOnSharedClick", "()Lkotlin/jvm/functions/Function0;", "setOnSharedClick", "(Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetWalletCardVO;", "value", "content", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetWalletCardVO;", "getContent", "()Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetWalletCardVO;", "setContent", "(Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetWalletCardVO;)V", "cardBackgroundColor", "I", "getCardBackgroundColor", "()I", "setCardBackgroundColor", "(I)V", "cardBackground", "getCardBackground", "setCardBackground", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAssetWalletCardView extends LinearLayout implements StateComponent {
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;
    private int cardBackground;
    private int cardBackgroundColor;
    private SomaAssetWalletCardVO content;
    private StateComponent.State currentState;
    private View currentView;
    private Function1<? super String, Unit> onButtonClick;
    private Function1<? super String, Unit> onCardClick;
    private Function0<Unit> onSharedClick;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~(i6 | i2);
        int i8 = i4 | i7;
        int i9 = (~(i2 | (~i4))) | i6;
        int i10 = i6 + i4 + i5 + ((-1932811043) * i3) + (1521317780 * i);
        int i11 = i10 * i10;
        int i12 = ((i6 * (-919556932)) - 154402816) + ((-919556932) * i4) + ((-1121407813) * i7) + (i8 * 1121407813) + (1121407813 * i9) + (201850880 * i5) + ((-2098724864) * i3) + ((-1398800384) * i) + ((-1444151296) * i11);
        int i13 = (i6 * 1794637580) + 2133191799 + (i4 * 1794637580) + (i7 * (-161)) + (i8 * 161) + (i9 * 161) + (i5 * 1794637741) + (i3 * (-1844343719)) + (i * (-1188939004)) + (i11 * (-394526720));
        return i12 + ((i13 * i13) * 821297152) != 1 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetWalletCardView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 3 % 2;
            } else {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i7 = IsEnabledMessage + 73;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = R.attr.FlutterError;
                throw null;
            }
            i = R.attr.FlutterError;
        }
        if ((i3 & 8) != 0) {
            int i9 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 != 0) {
                i2 = R.style.FlutterError;
                int i10 = 56 / 0;
            } else {
                i2 = R.style.FlutterError;
            }
            int i11 = IsEnabledMessage + 89;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 2 % 2;
            }
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaAssetWalletCardView(final Context context, final AttributeSet attributeSet, final int i, final int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.soma.assetcard.SomaAssetWalletCardView$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = WakelockPlusApiCompanion + 17;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                Context context2 = context;
                if (i5 == 0) {
                    return SomaAssetWalletCardView.FlutterError(context2, attributeSet, i, i2);
                }
                int i6 = 1 / 0;
                return SomaAssetWalletCardView.FlutterError(context2, attributeSet, i, i2);
            }
        });
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.soma.assetcard.SomaAssetWalletCardView$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 25;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                SomaAssetCardSkeletonView somaAssetCardSkeletonViewIsEnabledMessageCompanion = SomaAssetWalletCardView.IsEnabledMessageCompanion(context, attributeSet, i, i2);
                int i6 = IsEnabledMessage + 57;
                WakelockPlusApiCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return somaAssetCardSkeletonViewIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        int iColorUtils = SecretBytes.ColorUtils();
        int iColorUtils2 = SecretBytes.ColorUtils();
        this.currentView = (SomaAssetWalletCardNormalView) ColorUtilsCompanion(SecretBytes.ColorUtils(), iColorUtils, SecretBytes.ColorUtils(), -89471737, iColorUtils2, new Object[]{this}, 89471738);
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        int iColorUtils3 = SecretBytes.ColorUtils();
        int iColorUtils4 = SecretBytes.ColorUtils();
        ColorUtilsCompanion(SecretBytes.ColorUtils(), iColorUtils3, SecretBytes.ColorUtils(), 142279660, iColorUtils4, new Object[]{this}, -142279660);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatMediaSessionImplBase, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setCardBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi22, this.cardBackgroundColor));
        setCardBackground(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompatMediaSessionImplApi21ExtraSession, this.cardBackground));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaAssetWalletCardView somaAssetWalletCardView = (SomaAssetWalletCardView) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (SomaAssetWalletCardNormalView) somaAssetWalletCardView.FlutterError.getValue();
        }
        throw null;
    }

    private static final SomaAssetWalletCardNormalView ColorUtilsCompanion(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        SomaAssetWalletCardNormalView somaAssetWalletCardNormalView = new SomaAssetWalletCardNormalView(context, attributeSet, i, i2);
        int i4 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return somaAssetWalletCardNormalView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final SomaAssetCardSkeletonView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaAssetCardSkeletonView somaAssetCardSkeletonView = (SomaAssetCardSkeletonView) this.IsEnabledMessageCompanion.getValue();
        int i4 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaAssetCardSkeletonView;
    }

    private static final SomaAssetCardSkeletonView ColorUtils(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        SomaAssetCardSkeletonView somaAssetCardSkeletonView = new SomaAssetCardSkeletonView(context, attributeSet, i, i2);
        int i4 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaAssetCardSkeletonView;
    }

    public final void setContent(SomaAssetWalletCardVO somaAssetWalletCardVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.content = somaAssetWalletCardVO;
        Object obj = null;
        if (somaAssetWalletCardVO != null) {
            int i5 = i2 + 15;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            setCurrentState(somaAssetWalletCardVO.getState());
            if (i6 == 0) {
                throw null;
            }
        }
        int i7 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setCardBackgroundColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            this.cardBackgroundColor = i;
            setBackgroundColor(i);
            throw null;
        }
        this.cardBackgroundColor = i;
        setBackgroundColor(i);
        int i4 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setCardBackground(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.cardBackground = i;
        setBackgroundResource(i);
        int i5 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        addView(view);
        int i4 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 45 / 0;
        }
    }

    private static final Unit ColorUtils(SomaAssetWalletCardView somaAssetWalletCardView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaAssetWalletCardView, "");
        Function0<Unit> function0 = somaAssetWalletCardView.onSharedClick;
        if (function0 != null) {
            function0.invoke();
            int i4 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    private void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            removeAllViews();
            switch (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()]) {
                case 1:
                    int iColorUtils = SecretBytes.ColorUtils();
                    int iColorUtils2 = SecretBytes.ColorUtils();
                    SomaAssetWalletCardNormalView somaAssetWalletCardNormalView = (SomaAssetWalletCardNormalView) ColorUtilsCompanion(SecretBytes.ColorUtils(), iColorUtils, SecretBytes.ColorUtils(), -89471737, iColorUtils2, new Object[]{this}, 89471738);
                    somaAssetWalletCardNormalView.setOnCardClick(this.onCardClick);
                    somaAssetWalletCardNormalView.setOnButtonClick(this.onButtonClick);
                    somaAssetWalletCardNormalView.setOnSharedClick(new Function0() { // from class: br.com.xpinc.soma.assetcard.SomaAssetWalletCardView$$ExternalSyntheticLambda2
                        private static int ColorUtils = 0;
                        private static int IsEnabledMessage = 1;

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i3 = 2 % 2;
                            int i4 = IsEnabledMessage + 19;
                            ColorUtils = i4 % 128;
                            int i5 = i4 % 2;
                            SomaAssetWalletCardView somaAssetWalletCardView = this.FlutterError;
                            if (i5 == 0) {
                                return SomaAssetWalletCardView.ColorUtilsCompanion(somaAssetWalletCardView);
                            }
                            SomaAssetWalletCardView.ColorUtilsCompanion(somaAssetWalletCardView);
                            throw null;
                        }
                    });
                    somaAssetWalletCardNormalView.setContent(this.content);
                    setCurrentView(somaAssetWalletCardNormalView);
                    ViewExtentionKt.FlutterError(this);
                    return;
                case 2:
                    setCurrentView(ColorUtilsCompanion());
                    ViewExtentionKt.FlutterError(this);
                    return;
                case 3:
                case 4:
                case 5:
                case 6:
                    ViewExtentionKt.IsEnabledMessageCompanion(this);
                    int i3 = IsEnabledMessage + 23;
                    IsEnabledMessageCompanion = i3 % 128;
                    if (i3 % 2 == 0) {
                        throw null;
                    }
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        removeAllViews();
        int i4 = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaAssetWalletCardView somaAssetWalletCardView = (SomaAssetWalletCardView) objArr[0];
        int i = 2 % 2;
        somaAssetWalletCardView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        somaAssetWalletCardView.setOrientation(1);
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/assetcard/SomaAssetWalletCardView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setOnSharedClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.onSharedClick = function0;
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOnCardClick(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Object obj = null;
        this.onCardClick = function1;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setOnButtonClick(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.onButtonClick = function1;
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final Function0<Unit> getOnSharedClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.onSharedClick;
        int i5 = i2 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return function0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Function1<String, Unit> getOnCardClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.onCardClick;
        }
        throw null;
    }

    public final Function1<String, Unit> getOnButtonClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Function1 function1 = this.onButtonClick;
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return function1;
        }
        throw null;
    }

    public final View getCurrentView() {
        View view;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            view = this.currentView;
            int i4 = 73 / 0;
        } else {
            view = this.currentView;
        }
        int i5 = i3 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 51 / 0;
        }
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    public final SomaAssetWalletCardVO getContent() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaAssetWalletCardVO somaAssetWalletCardVO = this.content;
        int i5 = i2 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return somaAssetWalletCardVO;
    }

    public final int getCardBackgroundColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.cardBackgroundColor;
        int i6 = i3 + 55;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getCardBackground() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.cardBackground;
        if (i3 != 0) {
            int i5 = 41 / 0;
        }
        return i4;
    }

    private final void FlutterError() {
        int iColorUtils = SecretBytes.ColorUtils();
        int iColorUtils2 = SecretBytes.ColorUtils();
        ColorUtilsCompanion(SecretBytes.ColorUtils(), iColorUtils, SecretBytes.ColorUtils(), 142279660, iColorUtils2, new Object[]{this}, -142279660);
    }

    private final SomaAssetWalletCardNormalView IsEnabledMessage() {
        Object[] objArr = {this};
        return (SomaAssetWalletCardNormalView) ColorUtilsCompanion(SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), SecretBytes.ColorUtils(), -89471737, SecretBytes.ColorUtils(), objArr, 89471738);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetWalletCardView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetWalletCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetWalletCardView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = ToggleMessage + 3;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaAssetWalletCardView somaAssetWalletCardView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(somaAssetWalletCardView);
        int i4 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.FlutterError.ordinal()] = 4;
                int i = IsEnabledMessageCompanion + 111;
                IsEnabledMessage = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 5;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessage.ordinal()] = 6;
                int i4 = IsEnabledMessage + 119;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ SomaAssetWalletCardNormalView FlutterError(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        SomaAssetWalletCardNormalView somaAssetWalletCardNormalViewColorUtilsCompanion = ColorUtilsCompanion(context, attributeSet, i, i2);
        int i6 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return somaAssetWalletCardNormalViewColorUtilsCompanion;
    }

    public static /* synthetic */ SomaAssetCardSkeletonView IsEnabledMessageCompanion(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        SomaAssetCardSkeletonView somaAssetCardSkeletonViewColorUtils = ColorUtils(context, attributeSet, i, i2);
        int i6 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 60 / 0;
        }
        return somaAssetCardSkeletonViewColorUtils;
    }
}
