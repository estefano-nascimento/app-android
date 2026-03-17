package br.com.xpinc.mobile.soma.cards;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.cards.databinding.SomaXpCardWithIconBinding;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.wallet.LineItem;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b!\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0001WB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\"\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\b2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"H\u0002J\b\u0010#\u001a\u00020\u001eH\u0002J\b\u0010$\u001a\u00020\u001eH\u0002J\b\u0010%\u001a\u00020\u001eH\u0002J\b\u0010I\u001a\u00020\u001eH\u0002J\b\u0010M\u001a\u00020\u001eH\u0002J\u0014\u0010U\u001a\u00020\u001e2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001e0\"R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0017@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010&\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010+\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R$\u0010.\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R$\u00101\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010(\"\u0004\b3\u0010*R$\u00104\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010(\"\u0004\b6\u0010*R(\u00108\u001a\u0004\u0018\u0001072\b\u0010\u0016\u001a\u0004\u0018\u000107@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010=\u001a\u0004\u0018\u0001072\b\u0010\u0016\u001a\u0004\u0018\u000107@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R(\u0010@\u001a\u0004\u0018\u0001072\b\u0010\u0016\u001a\u0004\u0018\u000107@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010:\"\u0004\bB\u0010<R$\u0010C\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010(\"\u0004\bE\u0010*R$\u0010F\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010(\"\u0004\bH\u0010*R$\u0010J\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010(\"\u0004\bL\u0010*R$\u0010N\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010(\"\u0004\bP\u0010*R$\u0010Q\u001a\u0002072\u0006\u0010\u0016\u001a\u000207@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010:\"\u0004\bS\u0010<R\u0014\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001e0\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/SomaXpCardWithIcon;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "binding", "Lbr/com/xpinc/mobile/soma/cards/databinding/SomaXpCardWithIconBinding;", "normalLayout", "skeletonLayout", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "value", "Lcom/xpinc/soma/view/StateComponent$State;", "currentState", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "changeViewState", "", "setLayout", TtmlNode.TAG_LAYOUT, "action", "Lkotlin/Function0;", "restoreNormalLayout", "setErrorLayout", "setData", "backgroundCardColor", "getBackgroundCardColor", "()I", "setBackgroundCardColor", "(I)V", "backgroundContainerColor", "getBackgroundContainerColor", "setBackgroundContainerColor", "titleCardColor", "getTitleCardColor", "setTitleCardColor", "titleColor", "getTitleColor", "setTitleColor", "subtitleCardColor", "getSubtitleCardColor", "setSubtitleCardColor", "", "textTitle", "getTextTitle", "()Ljava/lang/String;", "setTextTitle", "(Ljava/lang/String;)V", "cardTextSubtitle", "getCardTextSubtitle", "setCardTextSubtitle", "cardTextTitle", "getCardTextTitle", "setCardTextTitle", "mainIconSrc", "getMainIconSrc", "setMainIconSrc", "arrowIconSrc", "getArrowIconSrc", "setArrowIconSrc", "setErrorIcon", "iconsColor", "getIconsColor", "setIconsColor", "paintIcons", "badgeNumber", "getBadgeNumber", "setBadgeNumber", "badgeText", "getBadgeText", "setBadgeText", "onCardClickCallback", "setOnCardClickListener", "onCLick", "Companion", "cards_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpCardWithIcon extends LinearLayout implements StateComponent {
    public static final Companion IsEnabledMessage;
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;
    private Function0<Unit> ColorUtils;
    private SomaXpCardWithIconBinding ColorUtilsCompanion;
    private final int FlutterError;
    private final int IsEnabledMessageCompanion;
    private int arrowIconSrc;
    private int backgroundCardColor;
    private int backgroundContainerColor;
    private int badgeNumber;
    private String badgeText;
    private String cardTextSubtitle;
    private String cardTextTitle;
    private StateComponent.State currentState;
    private View currentView;
    private int iconsColor;
    private int mainIconSrc;
    private int subtitleCardColor;
    private String textTitle;
    private int titleCardColor;
    private int titleColor;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = (~((~i6) | i)) | (~(i6 | i2));
        int i8 = ~i;
        int i9 = (~(i8 | i2)) | i6;
        int i10 = (~(i2 | i)) | (~(i8 | (~i2))) | i6;
        int i11 = i + i6 + i5 + ((-737137436) * i3) + ((-1840598144) * i4);
        int i12 = i11 * i11;
        int i13 = (((-699670985) * i) - 818937856) + (24099949 * i6) + (723770934 * i7) + ((-1447541868) * i9) + ((-723770934) * i10) + ((-1423441920) * i5) + (1335885824 * i3) + ((-1946157056) * i4) + ((-1593638912) * i12);
        int i14 = (i * 1252406331) + 1981669868 + (i6 * 1252405337) + (i7 * (-994)) + (i9 * 1988) + (i10 * 994) + (i5 * 1252407325) + (i3 * (-1820396076)) + (i4 * 1320834432) + (i12 * (-447283200));
        int i15 = i13 + (i14 * i14 * 1511325696);
        if (i15 != 1) {
            return i15 != 2 ? ColorUtilsCompanion(objArr) : FlutterError(objArr);
        }
        SomaXpCardWithIcon somaXpCardWithIcon = (SomaXpCardWithIcon) objArr[0];
        int i16 = 2 % 2;
        int i17 = ToggleMessage + 79;
        WakelockPlusApiCompanion = i17 % 128;
        int i18 = i17 % 2;
        Intrinsics.checkNotNullParameter(somaXpCardWithIcon, "");
        IsEnabledMessage(66782707, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -66782705, new Object[]{somaXpCardWithIcon});
        Unit unit = Unit.INSTANCE;
        int i19 = ToggleMessage + 59;
        WakelockPlusApiCompanion = i19 % 128;
        int i20 = i19 % 2;
        return unit;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpCardWithIcon(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ToggleMessage + 27;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i6 = WakelockPlusApiCompanion + 79;
            ToggleMessage = i6 % 128;
            if (i6 % 2 != 0) {
                i = R.attr.Messages_gKt;
                int i7 = 13 / 0;
            } else {
                i = R.attr.Messages_gKt;
            }
            int i8 = 2 % 2;
        }
        if ((i3 & 8) != 0) {
            int i9 = WakelockPlusApiCompanion + 23;
            ToggleMessage = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = R.style.FlutterError;
                throw null;
            }
            i2 = R.style.FlutterError;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaXpCardWithIcon(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        SomaXpCardWithIcon somaXpCardWithIcon = this;
        SomaXpCardWithIconBinding somaXpCardWithIconBindingFlutterError = SomaXpCardWithIconBinding.FlutterError(LayoutInflater.from(context), somaXpCardWithIcon);
        Intrinsics.checkNotNullExpressionValue(somaXpCardWithIconBindingFlutterError, "");
        this.ColorUtilsCompanion = somaXpCardWithIconBindingFlutterError;
        int i3 = R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.FlutterError = i3;
        this.IsEnabledMessageCompanion = R.layout.WakelockPlusApiCodec;
        View viewInflate = LayoutInflater.from(context).inflate(i3, somaXpCardWithIcon);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "");
        this.currentView = viewInflate;
        this.currentState = StateComponent.State.ColorUtilsCompanion;
        this.textTitle = "";
        this.cardTextSubtitle = "";
        this.cardTextTitle = "";
        this.badgeText = (String) ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{context}, 1738735734, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), -1738735734);
        this.ColorUtils = new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCardWithIcon$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 67;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                Unit unitIsEnabledMessage = SomaXpCardWithIcon.IsEnabledMessage();
                int i7 = FlutterError + 1;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return unitIsEnabledMessage;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.Api26Impl, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setBackgroundCardColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.ComponentActivity, R.color.FlutterError));
        setBackgroundContainerColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.r8lambda7aKmqYuIF_m7fi95T1aOJxSNE, R.color.ColorUtils));
        setTitleCardColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable._init_lambda2, R.color.IsEnabledMessageCompanion));
        setTitleColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.r8lambdaTBM3L3VS_9NHmoEBNDr8MKJejY8, R.color.FlutterError));
        setSubtitleCardColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.r8lambdaO2bz0ZEuUtwXm7DlWI3o8br_Srs, R.color.ColorUtilsCompanion));
        setTextTitle(typedArrayObtainStyledAttributes.getString(R.styleable._init_lambda3));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.Api34Impl);
        if (string != null) {
            setCardTextSubtitle(string);
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.BackEventCompatSwipeEdge);
        if (string2 != null) {
            setCardTextTitle(string2);
        }
        setMainIconSrc(typedArrayObtainStyledAttributes.getResourceId(R.styleable.r8lambda2cjYUgBL_h3GYXosVpuLYmdKjEI, 0));
        setArrowIconSrc(typedArrayObtainStyledAttributes.getResourceId(R.styleable.r8lambdaDTZRGZitIBXEcu3Rq13U4SdaQt0, 0));
        setIconsColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.Cancellable, R.color.IsEnabledMessage));
        setBadgeNumber(typedArrayObtainStyledAttributes.getInt(R.styleable.BackEventCompatCompanion, 0));
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.BackEventCompat);
        if (string3 != null) {
            int i4 = ToggleMessage + 91;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                setBadgeText(string3);
                int i5 = 51 / 0;
            } else {
                setBadgeText(string3);
            }
            int i6 = 2 % 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        int i7 = WakelockPlusApiCompanion + 51;
        ToggleMessage = i7 % 128;
        int i8 = i7 % 2;
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        WakelockPlusApiCompanion();
        int i4 = ToggleMessage + 53;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void WakelockPlusApiCompanion() {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 67;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0 ? (i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()]) == 1 : (i = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()]) == 0) {
            IsEnabledMessage(1127282710, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -1127282710, new Object[]{this, Integer.valueOf(this.IsEnabledMessageCompanion)});
            int i4 = WakelockPlusApiCompanion + 25;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (i == 2) {
            IsEnabledMessage(this.FlutterError, new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCardWithIcon$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 57;
                    IsEnabledMessageCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        SomaXpCardWithIcon.IsEnabledMessage(this.FlutterError);
                        throw null;
                    }
                    Unit unitIsEnabledMessage = SomaXpCardWithIcon.IsEnabledMessage(this.FlutterError);
                    int i7 = IsEnabledMessageCompanion + 117;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    return unitIsEnabledMessage;
                }
            });
            return;
        }
        if (i != 3) {
            int i5 = ToggleMessage + 61;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            ViewExtentionKt.IsEnabledMessageCompanion(this);
            return;
        }
        IsEnabledMessage(this.FlutterError, new Function0() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCardWithIcon$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitFlutterError;
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 91;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    unitFlutterError = SomaXpCardWithIcon.FlutterError(this.ColorUtilsCompanion);
                    int i9 = 35 / 0;
                } else {
                    unitFlutterError = SomaXpCardWithIcon.FlutterError(this.ColorUtilsCompanion);
                }
                int i10 = IsEnabledMessage + 99;
                FlutterError = i10 % 128;
                if (i10 % 2 == 0) {
                    return unitFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
    }

    private static final Unit IsEnabledMessageCompanion(SomaXpCardWithIcon somaXpCardWithIcon) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaXpCardWithIcon, "");
            somaXpCardWithIcon.ToggleMessage();
            unit = Unit.INSTANCE;
            int i3 = 30 / 0;
        } else {
            Intrinsics.checkNotNullParameter(somaXpCardWithIcon, "");
            somaXpCardWithIcon.ToggleMessage();
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessage + 35;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaXpCardWithIcon somaXpCardWithIcon = (SomaXpCardWithIcon) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        somaXpCardWithIcon.IsEnabledMessage(iIntValue, (Function0<Unit>) null);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private final void IsEnabledMessage(int i, Function0<Unit> function0) {
        int i2 = 2 % 2;
        removeAllViews();
        setCurrentView(LayoutInflater.from(getContext()).inflate(i, this));
        if (i == this.FlutterError) {
            int i3 = WakelockPlusApiCompanion + 115;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            this.ColorUtilsCompanion = SomaXpCardWithIconBinding.IsEnabledMessage(this);
        }
        if (function0 != null) {
            int i5 = ToggleMessage + 67;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            function0.invoke();
            int i7 = ToggleMessage + 109;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SomaXpCardWithIcon somaXpCardWithIcon = (SomaXpCardWithIcon) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            somaXpCardWithIcon.setArrowIconSrc(somaXpCardWithIcon.arrowIconSrc);
            somaXpCardWithIcon.ColorUtilsCompanion();
            throw null;
        }
        somaXpCardWithIcon.setArrowIconSrc(somaXpCardWithIcon.arrowIconSrc);
        somaXpCardWithIcon.ColorUtilsCompanion();
        int i3 = WakelockPlusApiCompanion + 81;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi();
        ColorUtilsCompanion();
        int i4 = ToggleMessage + 117;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        setBackgroundCardColor(this.backgroundCardColor);
        setBackgroundContainerColor(this.backgroundContainerColor);
        setTitleCardColor(this.titleCardColor);
        setTitleColor(this.titleColor);
        setSubtitleCardColor(this.subtitleCardColor);
        setTextTitle(this.textTitle);
        setCardTextSubtitle(this.cardTextSubtitle);
        setCardTextTitle(this.cardTextTitle);
        setIconsColor(this.iconsColor);
        setMainIconSrc(this.mainIconSrc);
        setOnCardClickListener(this.ColorUtils);
        int i4 = WakelockPlusApiCompanion + 91;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setBackgroundCardColor(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 103;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.backgroundCardColor = i;
        this.ColorUtilsCompanion.IsEnabledMessage.setCardBackgroundColor(ContextCompat.getColor(getContext(), i));
        int i5 = ToggleMessage + 99;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setBackgroundContainerColor(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 51;
        WakelockPlusApiCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            this.backgroundContainerColor = i;
            this.ColorUtilsCompanion.Messages_gKt.setBackgroundColor(ContextCompat.getColor(getContext(), i));
            throw null;
        }
        this.backgroundContainerColor = i;
        this.ColorUtilsCompanion.Messages_gKt.setBackgroundColor(ContextCompat.getColor(getContext(), i));
        int i4 = WakelockPlusApiCompanion + 35;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setTitleCardColor(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 9;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            this.titleCardColor = i;
            this.ColorUtilsCompanion.ColorUtils.setTextColor(ContextCompat.getColor(getContext(), i));
            throw null;
        }
        this.titleCardColor = i;
        this.ColorUtilsCompanion.ColorUtils.setTextColor(ContextCompat.getColor(getContext(), i));
        int i4 = WakelockPlusApiCompanion + 89;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTitleColor(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 39;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.titleColor = i;
        this.ColorUtilsCompanion.ToggleMessageCompanion.setTextColor(ContextCompat.getColor(getContext(), i));
        int i5 = WakelockPlusApiCompanion + 3;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 36 / 0;
        }
    }

    public final void setSubtitleCardColor(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 29;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            this.subtitleCardColor = i;
            this.ColorUtilsCompanion.ColorUtilsCompanion.setTextColor(ContextCompat.getColor(getContext(), i));
        } else {
            this.subtitleCardColor = i;
            this.ColorUtilsCompanion.ColorUtilsCompanion.setTextColor(ContextCompat.getColor(getContext(), i));
            throw null;
        }
    }

    public final void setTextTitle(String str) {
        int i = 2 % 2;
        this.textTitle = str;
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            SomaTextView somaTextView = this.ColorUtilsCompanion.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            int i2 = WakelockPlusApiCompanion + 45;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = WakelockPlusApiCompanion + 19;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        SomaTextView somaTextView2 = this.ColorUtilsCompanion.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.ColorUtilsCompanion.ToggleMessageCompanion.setText(str2);
    }

    public final void setCardTextSubtitle(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.cardTextSubtitle = str;
            this.ColorUtilsCompanion.ColorUtilsCompanion.setText(str);
            throw null;
        }
        this.cardTextSubtitle = str;
        this.ColorUtilsCompanion.ColorUtilsCompanion.setText(str);
        int i3 = WakelockPlusApiCompanion + 35;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 79 / 0;
        }
    }

    public final void setCardTextTitle(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.cardTextTitle = str;
        this.ColorUtilsCompanion.ColorUtils.setText(str);
        int i4 = ToggleMessage + 87;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setMainIconSrc(int i) {
        int i2 = 2 % 2;
        this.mainIconSrc = i;
        if (i == 0) {
            int i3 = ToggleMessage + 59;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ExtentionsKt.FlutterError(appCompatImageView);
            return;
        }
        AppCompatImageView appCompatImageView2 = this.ColorUtilsCompanion.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{appCompatImageView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.ColorUtilsCompanion.ToggleMessage.setImageResource(i);
        ColorUtils();
        int i5 = WakelockPlusApiCompanion + 1;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 39 / 0;
        }
    }

    public final void setArrowIconSrc(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 113;
        int i4 = i3 % 128;
        ToggleMessage = i4;
        int i5 = i3 % 2;
        this.arrowIconSrc = i;
        if (i != 0) {
            AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{appCompatImageView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.ColorUtilsCompanion.FlutterError.setImageResource(i);
            ColorUtils();
            return;
        }
        int i6 = i4 + 59;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            AppCompatImageView appCompatImageView2 = this.ColorUtilsCompanion.FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
            ExtentionsKt.FlutterError(appCompatImageView2);
        } else {
            AppCompatImageView appCompatImageView3 = this.ColorUtilsCompanion.FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "");
            ExtentionsKt.FlutterError(appCompatImageView3);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{appCompatImageView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.ColorUtilsCompanion.FlutterError.setImageResource(R.drawable.Messages_gKt);
            ColorUtils();
            return;
        }
        AppCompatImageView appCompatImageView2 = this.ColorUtilsCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{appCompatImageView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.ColorUtilsCompanion.FlutterError.setImageResource(R.drawable.Messages_gKt);
        ColorUtils();
        int i3 = 40 / 0;
    }

    public final void setIconsColor(int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 51;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.iconsColor = i;
            ColorUtils();
        } else {
            this.iconsColor = i;
            ColorUtils();
            int i4 = 74 / 0;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this.iconsColor == 0) {
            int i4 = i3 + 35;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        int color = ContextCompat.getColor(getContext(), this.iconsColor);
        AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
        ExtentionsKt.ColorUtils(appCompatImageView, color);
        AppCompatImageView appCompatImageView2 = this.ColorUtilsCompanion.FlutterError;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ExtentionsKt.ColorUtils(appCompatImageView2, color);
    }

    public final void setBadgeNumber(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 21;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.badgeNumber = i;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setNumberBadge(i);
        int i5 = ToggleMessage + 45;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setBadgeText(String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 97;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.badgeText = str;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setTextBadge(str);
        int i4 = ToggleMessage + 105;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
    }

    private static final Unit FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setOnCardClickListener(final Function0<Unit> onCLick) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(onCLick, "");
        this.ColorUtils = onCLick;
        this.ColorUtilsCompanion.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.cards.SomaXpCardWithIcon$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 11;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SomaXpCardWithIcon.ColorUtils(onCLick, view);
                if (i4 != 0) {
                    throw null;
                }
            }
        });
        int i2 = WakelockPlusApiCompanion + 29;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessageCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function0, "");
            function0.invoke();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function0, "");
        function0.invoke();
        int i3 = WakelockPlusApiCompanion + 79;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/SomaXpCardWithIcon$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        int i4 = WakelockPlusApiCompanion + 83;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final int getTitleColor() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 41;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.titleColor;
        int i5 = i2 + 111;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getTitleCardColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.titleCardColor;
        }
        throw null;
    }

    public final String getTextTitle() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.textTitle;
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        return str;
    }

    public final int getSubtitleCardColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.subtitleCardColor;
        int i5 = i3 + 15;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    public final int getMainIconSrc() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 27;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.mainIconSrc;
        int i6 = i2 + 47;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIconsColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.iconsColor;
        }
        throw null;
    }

    public final View getCurrentView() {
        View view;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 31;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            view = this.currentView;
            int i4 = 35 / 0;
        } else {
            view = this.currentView;
        }
        int i5 = i2 + 1;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return view;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 111;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i2 + 21;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return state;
        }
        throw null;
    }

    public final String getCardTextTitle() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.cardTextTitle;
        }
        throw null;
    }

    public final String getCardTextSubtitle() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.cardTextSubtitle;
        }
        throw null;
    }

    public final String getBadgeText() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.badgeText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getBadgeNumber() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.badgeNumber;
        }
        throw null;
    }

    public final int getBackgroundContainerColor() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.backgroundContainerColor;
        }
        throw null;
    }

    public final int getBackgroundCardColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 21;
        int i4 = i3 % 128;
        ToggleMessage = i4;
        if (i3 % 2 != 0) {
            i = this.backgroundCardColor;
            int i5 = 5 / 0;
        } else {
            i = this.backgroundCardColor;
        }
        int i6 = i4 + 101;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 57 / 0;
        }
        return i;
    }

    public final int getArrowIconSrc() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.arrowIconSrc;
        int i6 = i3 + 39;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    private final void IsEnabledMessageCompanion() {
        IsEnabledMessage(66782707, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -66782705, new Object[]{this});
    }

    private static /* synthetic */ void FlutterError(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(function0);
                return;
            }
            IsEnabledMessageCompanion(function0);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private static final Unit ColorUtils(SomaXpCardWithIcon somaXpCardWithIcon) {
        return (Unit) IsEnabledMessage(-663568387, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 663568388, new Object[]{somaXpCardWithIcon});
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardWithIcon(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardWithIcon(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpCardWithIcon(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        IsEnabledMessage = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApi + 1;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaXpCardWithIcon somaXpCardWithIcon) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(-663568387, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 663568388, new Object[]{somaXpCardWithIcon});
        int i4 = ToggleMessage + 15;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return unit;
    }

    public static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(function0, view);
        if (i3 != 0) {
            int i4 = 82 / 0;
        }
        int i5 = ToggleMessage + 49;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
                int i = ColorUtilsCompanion + 49;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
                int i3 = ColorUtils + 101;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit FlutterError(SomaXpCardWithIcon somaXpCardWithIcon) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(somaXpCardWithIcon);
        int i4 = WakelockPlusApiCompanion + 29;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }
}
