package br.com.xpinc.soma.assetcard;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xpinc.soma.assetcard.components.SomaAssetCardSkeletonView;
import br.com.xpinc.soma.assetcard.components.SomaAssetShelfCardNormalView;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardBodyItemInfoVO;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetCardTitleStampIconVO;
import br.com.xpinc.soma.assetcard.components.vo.SomaAssetShelfCardVO;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 Y2\u00020\u00012\u00020\u0002:\u0001YB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0011\u001a\u00020\u00148CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R0\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\f\u0018\u00010\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR0\u0010!\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\f\u0018\u00010\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR0\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\f\u0018\u00010\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001b\u001a\u0004\b%\u0010\u001d\"\u0004\b&\u0010\u001fR*\u0010(\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010'8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R0\u0010/\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\f\u0018\u00010\u00188\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001b\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fRM\u00104\u001a-\u0012\t\u0012\u00070\u0019¢\u0006\u0002\b3\u0012\u000b\u0012\t\u0018\u00010\u0019¢\u0006\u0002\b3\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b3\u0012\u0004\u0012\u00020\f\u0018\u0001028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R.\u0010<\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010:8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010B\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010H\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bH\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR*\u0010L\u001a\u00020K2\u0006\u0010;\u001a\u00020K8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR*\u0010S\u001a\u00020R2\u0006\u0010;\u001a\u00020R8\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010X"}, d2 = {"Lbr/com/xpinc/soma/assetcard/SomaAssetShelfCardView;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "FlutterError", "()V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/soma/assetcard/components/SomaAssetShelfCardNormalView;", "ColorUtilsCompanion", "Lbr/com/xpinc/soma/assetcard/components/SomaAssetShelfCardNormalView;", "ColorUtils", "Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardSkeletonView;", "Lkotlin/Lazy;", "IsEnabledMessage", "()Lbr/com/xpinc/soma/assetcard/components/SomaAssetCardSkeletonView;", "Lkotlin/Function1;", "", "onCardClick", "Lkotlin/jvm/functions/Function1;", "getOnCardClick", "()Lkotlin/jvm/functions/Function1;", "setOnCardClick", "(Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleStampIconVO;", "onStampClick", "getOnStampClick", "setOnStampClick", "onButtonClick", "getOnButtonClick", "setOnButtonClick", "Lkotlin/Function0;", "infoIconClick", "Lkotlin/jvm/functions/Function0;", "getInfoIconClick", "()Lkotlin/jvm/functions/Function0;", "setInfoIconClick", "(Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardBodyItemInfoVO;", "onBodyItemInfoClick", "getOnBodyItemInfoClick", "setOnBodyItemInfoClick", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "actionIconClicked", "Lkotlin/jvm/functions/Function3;", "getActionIconClicked", "()Lkotlin/jvm/functions/Function3;", "setActionIconClicked", "(Lkotlin/jvm/functions/Function3;)V", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetShelfCardVO;", "value", "content", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetShelfCardVO;", "getContent", "()Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetShelfCardVO;", "setContent", "(Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetShelfCardVO;)V", "cardBackgroundColor", "I", "getCardBackgroundColor", "()I", "setCardBackgroundColor", "(I)V", "cardBackground", "getCardBackground", "setCardBackground", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaAssetShelfCardView extends LinearLayout implements StateComponent {
    private static int ColorUtils = 1;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaAssetShelfCardNormalView ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;
    private Function3<? super String, ? super String, ? super Integer, Unit> actionIconClicked;
    private int cardBackground;
    private int cardBackgroundColor;
    private SomaAssetShelfCardVO content;
    private StateComponent.State currentState;
    private View currentView;
    private Function0<Unit> infoIconClick;
    private Function1<? super SomaAssetCardBodyItemInfoVO, Unit> onBodyItemInfoClick;
    private Function1<? super String, Unit> onButtonClick;
    private Function1<? super String, Unit> onCardClick;
    private Function1<? super SomaAssetCardTitleStampIconVO, Unit> onStampClick;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetShelfCardView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ColorUtils + 11;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 / 2;
            } else {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i7 = ColorUtils + 39;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            i = R.attr.FlutterError;
            int i9 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i10 = ColorUtils + 59;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            i2 = R.style.FlutterError;
            int i12 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaAssetShelfCardView(final Context context, final AttributeSet attributeSet, final int i, final int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaAssetShelfCardNormalView somaAssetShelfCardNormalView = new SomaAssetShelfCardNormalView(context, attributeSet, i, i2);
        this.ColorUtils = somaAssetShelfCardNormalView;
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.soma.assetcard.SomaAssetShelfCardView$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int ToggleMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ToggleMessage + 83;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                SomaAssetCardSkeletonView somaAssetCardSkeletonViewIsEnabledMessage = SomaAssetShelfCardView.IsEnabledMessage(context, attributeSet, i, i2);
                int i6 = FlutterError + 19;
                ToggleMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    return somaAssetCardSkeletonViewIsEnabledMessage;
                }
                throw null;
            }
        });
        this.currentView = somaAssetShelfCardNormalView;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        IsEnabledMessageCompanion();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatMediaSessionImpl, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setCardBackgroundColor(typedArrayObtainStyledAttributes.getColor(R.styleable.MediaSessionCompatMediaSessionImplApi181, this.cardBackgroundColor));
        setCardBackground(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MediaSessionCompatMediaSessionImplApi21, this.cardBackground));
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    private final SomaAssetCardSkeletonView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        SomaAssetCardSkeletonView somaAssetCardSkeletonView = (SomaAssetCardSkeletonView) this.ColorUtilsCompanion.getValue();
        int i3 = IsEnabledMessage + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return somaAssetCardSkeletonView;
    }

    private static final SomaAssetCardSkeletonView FlutterError(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3 = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        SomaAssetCardSkeletonView somaAssetCardSkeletonView = new SomaAssetCardSkeletonView(context, attributeSet, i, i2);
        somaAssetCardSkeletonView.setShouldShowIcons(true);
        int i4 = ColorUtils + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaAssetCardSkeletonView;
    }

    public final void setContent(SomaAssetShelfCardVO somaAssetShelfCardVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.content = somaAssetShelfCardVO;
        if (somaAssetShelfCardVO != null) {
            int i5 = i3 + 95;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            setCurrentState(somaAssetShelfCardVO.getState());
        }
    }

    public final void setCardBackgroundColor(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 13;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            this.cardBackgroundColor = i;
            setBackgroundColor(i);
        } else {
            this.cardBackgroundColor = i;
            setBackgroundColor(i);
            throw null;
        }
    }

    public final void setCardBackground(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.cardBackground = i;
        setBackgroundResource(i);
        int i5 = ColorUtils + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            this.currentView = view;
            addView(view);
            throw null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        addView(view);
        int i3 = ColorUtils + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        FlutterError();
        int i4 = IsEnabledMessage + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        removeAllViews();
        setOnClickListener(null);
        switch (WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()]) {
            case 1:
                SomaAssetShelfCardNormalView somaAssetShelfCardNormalView = this.ColorUtils;
                somaAssetShelfCardNormalView.setOnButtonClick(this.onButtonClick);
                somaAssetShelfCardNormalView.setOnCardClick(this.onCardClick);
                somaAssetShelfCardNormalView.setInfoIconClick(this.infoIconClick);
                somaAssetShelfCardNormalView.setOnBodyItemInfoClick(this.onBodyItemInfoClick);
                somaAssetShelfCardNormalView.setActionIconClicked(this.actionIconClicked);
                somaAssetShelfCardNormalView.setContent(this.content);
                somaAssetShelfCardNormalView.setOnStampClick(this.onStampClick);
                setCurrentView(somaAssetShelfCardNormalView);
                ViewExtentionKt.FlutterError(this);
                return;
            case 2:
                setCurrentView(IsEnabledMessage());
                ViewExtentionKt.FlutterError(this);
                int i4 = IsEnabledMessage + 107;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return;
            case 3:
            case 4:
            case 5:
            case 6:
                ViewExtentionKt.IsEnabledMessageCompanion(this);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        setOrientation(1);
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/assetcard/SomaAssetShelfCardView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setOnStampClick(Function1<? super SomaAssetCardTitleStampIconVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.onStampClick = function1;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 15;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setOnCardClick(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.onCardClick = function1;
        int i5 = i3 + 63;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOnButtonClick(Function1<? super String, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.onButtonClick = function1;
        int i5 = i2 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
    }

    public final void setOnBodyItemInfoClick(Function1<? super SomaAssetCardBodyItemInfoVO, Unit> function1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.onBodyItemInfoClick = function1;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setInfoIconClick(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.infoIconClick = function0;
        if (i3 != 0) {
            int i4 = 56 / 0;
        }
    }

    public final void setActionIconClicked(Function3<? super String, ? super String, ? super Integer, Unit> function3) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.actionIconClicked = function3;
        if (i4 == 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final Function1<SomaAssetCardTitleStampIconVO, Unit> getOnStampClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 75;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Function1 function1 = this.onStampClick;
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final Function1<String, Unit> getOnCardClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.onCardClick;
        if (i3 == 0) {
            int i4 = 13 / 0;
        }
        return function1;
    }

    public final Function1<String, Unit> getOnButtonClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.onButtonClick;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return function1;
    }

    public final Function1<SomaAssetCardBodyItemInfoVO, Unit> getOnBodyItemInfoClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Function1 function1 = this.onBodyItemInfoClick;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return function1;
    }

    public final Function0<Unit> getInfoIconClick() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.infoIconClick;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.currentView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return state;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaAssetShelfCardVO getContent() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        SomaAssetShelfCardVO somaAssetShelfCardVO = this.content;
        int i5 = i3 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return somaAssetShelfCardVO;
    }

    public final int getCardBackgroundColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.cardBackgroundColor;
        int i6 = i3 + 107;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int getCardBackground() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.cardBackground;
        int i6 = i3 + 19;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final Function3<String, String, Integer, Unit> getActionIconClicked() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Function3 function3 = this.actionIconClicked;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 29 / 0;
        }
        return function3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetShelfCardView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetShelfCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaAssetShelfCardView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 1;
                int i = 2 % 2;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 2;
                int i2 = ColorUtils + 1;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateComponent.State.FlutterError.ordinal()] = 4;
                int i5 = FlutterError + 1;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 3 % 2;
                } else {
                    int i7 = 2 % 2;
                }
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessageCompanion.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StateComponent.State.IsEnabledMessage.ordinal()] = 6;
                int i8 = 2 % 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i9 = ColorUtils + 67;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        }
    }

    static {
        int i = FlutterError + 1;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ SomaAssetCardSkeletonView IsEnabledMessage(Context context, AttributeSet attributeSet, int i, int i2) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 115;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            FlutterError(context, attributeSet, i, i2);
            throw null;
        }
        SomaAssetCardSkeletonView somaAssetCardSkeletonViewFlutterError = FlutterError(context, attributeSet, i, i2);
        int i5 = ColorUtils + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return somaAssetCardSkeletonViewFlutterError;
    }
}
