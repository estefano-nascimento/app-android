package br.com.xpinc.finance.financecomponents.components.cards;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import br.com.xpinc.finance.financecomponents.components.R;
import br.com.xpinc.finance.financecomponents.components.cards.model.FinanceBetweenAccountsCardVO;
import br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding;
import br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewErrorBinding;
import br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewSkeletonBinding;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.SomaBadgeNotification;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import x.u;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b'\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u000f\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ-\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00132\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\f0\u0014H\u0002¢\u0006\u0004\b\r\u0010\u0015R\u001f\u0010\u0018\u001a\u0006*\u00020\u00160\u00168CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\r\u001a\u00020\u001a8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0016\u0010\u0011\u001a\u00020\u001c8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001d\u001a\u00020\u001f8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\r\u0010 R\"\u0010\"\u001a\u00020!8\u0017@\u0017X\u0097.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010)\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R.\u00100\u001a\u0004\u0018\u00010/2\b\u0010(\u001a\u0004\u0018\u00010/8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R.\u00107\u001a\u0004\u0018\u0001062\b\u0010(\u001a\u0004\u0018\u0001068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R.\u0010=\u001a\u0004\u0018\u00010\u00072\b\u0010(\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR.\u0010C\u001a\u0004\u0018\u00010\u00072\b\u0010(\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010>\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR.\u0010F\u001a\u0004\u0018\u0001062\b\u0010(\u001a\u0004\u0018\u0001068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bF\u00108\u001a\u0004\bG\u0010:\"\u0004\bH\u0010<R.\u0010I\u001a\u0004\u0018\u00010\u00072\b\u0010(\u001a\u0004\u0018\u00010\u00078\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bI\u0010>\u001a\u0004\bJ\u0010@\"\u0004\bK\u0010BR.\u0010L\u001a\u0004\u0018\u0001062\b\u0010(\u001a\u0004\u0018\u0001068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bL\u00108\u001a\u0004\bM\u0010:\"\u0004\bN\u0010<R.\u0010O\u001a\u0004\u0018\u0001062\b\u0010(\u001a\u0004\u0018\u0001068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bO\u00108\u001a\u0004\bP\u0010:\"\u0004\bQ\u0010<R.\u0010R\u001a\u0004\u0018\u0001062\b\u0010(\u001a\u0004\u0018\u0001068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bR\u00108\u001a\u0004\bS\u0010:\"\u0004\bT\u0010<R:\u0010U\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00142\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00148\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR:\u0010[\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00142\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00148\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b[\u0010V\u001a\u0004\b\\\u0010X\"\u0004\b]\u0010Z"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/components/cards/FinanceBetweenAccountsCardView;", "Landroidx/cardview/widget/CardView;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "IsEnabledMessageCompanion", "()V", "IsEnabledMessage", "(Landroid/util/AttributeSet;II)V", "FlutterError", "Lcom/xpinc/soma/view/StateComponent$State;", "", "Lkotlin/Function0;", "(Lcom/xpinc/soma/view/StateComponent$State;ZLkotlin/jvm/functions/Function0;)V", "Landroid/view/LayoutInflater;", "Lkotlin/Lazy;", "ColorUtilsCompanion", "()Landroid/view/LayoutInflater;", "Lbr/com/xpinc/finance/financecomponents/components/databinding/FinanceBetweenAccountsCardViewBinding;", "Lbr/com/xpinc/finance/financecomponents/components/databinding/FinanceBetweenAccountsCardViewBinding;", "Lbr/com/xpinc/finance/financecomponents/components/databinding/FinanceBetweenAccountsCardViewSkeletonBinding;", "ColorUtils", "Lbr/com/xpinc/finance/financecomponents/components/databinding/FinanceBetweenAccountsCardViewSkeletonBinding;", "Lbr/com/xpinc/finance/financecomponents/components/databinding/FinanceBetweenAccountsCardViewErrorBinding;", "Lbr/com/xpinc/finance/financecomponents/components/databinding/FinanceBetweenAccountsCardViewErrorBinding;", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "value", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V", "Lbr/com/xpinc/finance/financecomponents/components/cards/model/FinanceBetweenAccountsCardVO;", "vo", "Lbr/com/xpinc/finance/financecomponents/components/cards/model/FinanceBetweenAccountsCardVO;", "getVo", "()Lbr/com/xpinc/finance/financecomponents/components/cards/model/FinanceBetweenAccountsCardVO;", "setVo", "(Lbr/com/xpinc/finance/financecomponents/components/cards/model/FinanceBetweenAccountsCardVO;)V", "", "heading", "Ljava/lang/String;", "getHeading", "()Ljava/lang/String;", "setHeading", "(Ljava/lang/String;)V", "iconColor", "Ljava/lang/Integer;", "getIconColor", "()Ljava/lang/Integer;", "setIconColor", "(Ljava/lang/Integer;)V", "icon", "getIcon", "setIcon", "account", "getAccount", "setAccount", "badgeColor", "getBadgeColor", "setBadgeColor", "badgeText", "getBadgeText", "setBadgeText", "balance", "getBalance", "setBalance", "linkText", "getLinkText", "setLinkText", "linkTextAction", "Lkotlin/jvm/functions/Function0;", "getLinkTextAction", "()Lkotlin/jvm/functions/Function0;", "setLinkTextAction", "(Lkotlin/jvm/functions/Function0;)V", "onErrorAction", "getOnErrorAction", "setOnErrorAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceBetweenAccountsCardView extends CardView implements StateComponent {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FinanceBetweenAccountsCardViewSkeletonBinding FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private FinanceBetweenAccountsCardViewBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FinanceBetweenAccountsCardViewErrorBinding ColorUtils;
    private String account;
    private Integer badgeColor;
    private String badgeText;
    private String balance;
    private StateComponent.State currentState;
    public View currentView;
    private String heading;
    private Integer icon;
    private Integer iconColor;
    private String linkText;
    private Function0<Unit> linkTextAction;
    private Function0<Unit> onErrorAction;
    private FinanceBetweenAccountsCardVO vo;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~(i2 | i5);
        int i8 = ~i2;
        int i9 = ~i5;
        int i10 = i8 | i9;
        int i11 = i7 | (~(i10 | i3));
        int i12 = i9 | i2;
        int i13 = (~i10) | i3;
        int i14 = i3 + i2 + i6 + ((-1587644119) * i) + (1302866265 * i4);
        int i15 = i14 * i14;
        int i16 = (i3 * (-1579585154)) + 1163788288 + ((-1579585154) * i2) + ((-914001539) * i11) + (i12 * 914001539) + (914001539 * i13) + ((-665583616) * i6) + (1500774400 * i) + ((-1456209920) * i4) + ((-2144468992) * i15);
        int i17 = ((i3 * (-855313886)) - 1253577507) + (i2 * (-855313886)) + (i11 * (-13)) + (i12 * 13) + (i13 * 13) + (i6 * (-855313873)) + (i * (-1467678585)) + (i4 * 593082711) + (i15 * 74579968);
        switch (i16 + (i17 * i17 * (-1668153344))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return WakelockPlusApiCompanion(objArr);
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return ToggleMessage(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceBetweenAccountsCardView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i3 & 2) != 0) {
            int i4 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i5 = ToggleMessage + 61;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                i = R.attr.ColorUtilsCompanion;
                int i6 = IsEnabledMessage + 115;
                ToggleMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 5 / 5;
                } else {
                    int i8 = 2 % 2;
                }
            } else {
                int i9 = R.attr.ColorUtilsCompanion;
                obj.hashCode();
                throw null;
            }
        }
        if ((i3 & 8) != 0) {
            i2 = R.style.ColorUtils;
            int i10 = 2 % 2;
        }
        this(context, attributeSet, i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private FinanceBetweenAccountsCardView(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda10
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 105;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    FinanceBetweenAccountsCardView.IsEnabledMessageCompanion(context);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                LayoutInflater layoutInflaterIsEnabledMessageCompanion = FinanceBetweenAccountsCardView.IsEnabledMessageCompanion(context);
                int i5 = IsEnabledMessageCompanion + 7;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return layoutInflaterIsEnabledMessageCompanion;
            }
        });
        this.currentState = StateComponent.State.IsEnabledMessageCompanion;
        FlutterError(u.IsEnabledMessageCompanion(), 67278741, -67278733, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)}, u.IsEnabledMessageCompanion());
    }

    private final LayoutInflater ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LayoutInflater layoutInflater = (LayoutInflater) this.ColorUtilsCompanion.getValue();
        int i4 = ToggleMessage + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return layoutInflater;
    }

    private static final LayoutInflater FlutterError(Context context) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i4 = ToggleMessage + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return layoutInflaterFrom;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        ToggleMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        View view = this.currentView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 71;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return view;
        }
        obj.hashCode();
        throw null;
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            FlutterError(u.IsEnabledMessageCompanion(), -2108976229, 2108976232, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this}, u.IsEnabledMessageCompanion());
            int i3 = 95 / 0;
        } else {
            Intrinsics.checkNotNullParameter(state, "");
            this.currentState = state;
            FlutterError(u.IsEnabledMessageCompanion(), -2108976229, 2108976232, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this}, u.IsEnabledMessageCompanion());
        }
        int i4 = ToggleMessage + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setVo(FinanceBetweenAccountsCardVO financeBetweenAccountsCardVO) {
        int i = 2 % 2;
        this.vo = financeBetweenAccountsCardVO;
        Object obj = null;
        if (financeBetweenAccountsCardVO != null) {
            int i2 = IsEnabledMessage + 111;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                boolean z = financeBetweenAccountsCardVO instanceof FinanceBetweenAccountsCardVO.Normal;
                obj.hashCode();
                throw null;
            }
            if (financeBetweenAccountsCardVO instanceof FinanceBetweenAccountsCardVO.Normal) {
                FinanceBetweenAccountsCardVO.Normal normal = (FinanceBetweenAccountsCardVO.Normal) financeBetweenAccountsCardVO;
                setHeading(getResources().getString(normal.getHeadingRes()));
                setIconColor(Integer.valueOf(normal.getIconColorRes()));
                setIcon(Integer.valueOf(normal.getIconRes()));
                setAccount(normal.getAccount());
                setBadgeColor(Integer.valueOf(normal.getBadgeColorRes()));
                setBadgeText(getResources().getString(normal.getBadgeText()));
                setBalance(normal.getBalance());
                setLinkText(getResources().getString(normal.getLinkText()));
                return;
            }
        }
        if (financeBetweenAccountsCardVO != null) {
            int i3 = IsEnabledMessage + 39;
            ToggleMessage = i3 % 128;
            if (i3 % 2 == 0) {
                boolean z2 = financeBetweenAccountsCardVO instanceof FinanceBetweenAccountsCardVO.Loading;
                throw null;
            }
            if (financeBetweenAccountsCardVO instanceof FinanceBetweenAccountsCardVO.Loading) {
                FinanceBetweenAccountsCardVO.Loading loading = (FinanceBetweenAccountsCardVO.Loading) financeBetweenAccountsCardVO;
                setHeading(getResources().getString(loading.getHeadingRes()));
                setBadgeColor(Integer.valueOf(loading.getBadgeColorRes()));
                setBadgeText(getResources().getString(loading.getBadgeText()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit WakelockPlusApiCompanionExternalSyntheticLambda1(br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView r3, java.lang.String r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding r3 = r3.IsEnabledMessageCompanion
            r1 = 68
            int r1 = r1 / 0
            if (r3 != 0) goto L38
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding r3 = r3.IsEnabledMessageCompanion
            if (r3 != 0) goto L38
        L23:
            int r3 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r3 = r3 + 17
            int r1 = r3 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r1
            int r3 = r3 % r0
            r0 = 0
            if (r3 != 0) goto L34
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r3 = r0
            goto L38
        L34:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            throw r0
        L38:
            com.xpinc.soma.typography.SomaTextView r3 = r3.ToggleMessage
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r3.setText(r4)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.WakelockPlusApiCompanionExternalSyntheticLambda1(br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView, java.lang.String):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit _CREATION(br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView r4, java.lang.String r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage
            int r1 = r1 + 123
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L1b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewSkeletonBinding r4 = r4.FlutterError
            int r1 = r0 / 0
            if (r4 != 0) goto L26
            goto L22
        L1b:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewSkeletonBinding r4 = r4.FlutterError
            if (r4 != 0) goto L26
        L22:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r4 = r2
        L26:
            com.xpinc.soma.typography.SomaTextView r4 = r4.IsEnabledMessageCompanion
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r4.setText(r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            int r5 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r5 = r5 + 117
            int r1 = r5 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L3b
            return r4
        L3b:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView._CREATION(br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView, java.lang.String):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setHeading(final java.lang.String r25) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.setHeading(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object Messages_gKt(java.lang.Object[] r5) {
        /*
            r0 = 0
            r1 = r5[r0]
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView r1 = (br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView) r1
            r2 = 1
            r5 = r5[r2]
            java.lang.String r5 = (java.lang.String) r5
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage
            int r3 = r3 + 49
            int r4 = r3 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage = r4
            int r3 = r3 % r2
            java.lang.String r4 = ""
            if (r3 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewErrorBinding r1 = r1.ColorUtils
            r3 = 24
            int r3 = r3 / r0
            if (r1 != 0) goto L3d
            goto L2c
        L25:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewErrorBinding r1 = r1.ColorUtils
            if (r1 != 0) goto L3d
        L2c:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            int r0 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage
            int r0 = r0 + 67
            int r1 = r0 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage = r1
            int r0 = r0 % r2
            if (r0 != 0) goto L3c
            int r2 = r2 / 3
        L3c:
            r1 = 0
        L3d:
            com.xpinc.soma.typography.SomaTextView r0 = r1.ColorUtils
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r0.setText(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.Messages_gKt(java.lang.Object[]):java.lang.Object");
    }

    public final void setIconColor(final Integer num) {
        boolean z;
        int i = 2 % 2;
        int i2 = ToggleMessage + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.iconColor = num;
        if (num != null) {
            int i4 = IsEnabledMessage + 75;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        } else {
            int i6 = ToggleMessage + 33;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            z = false;
        }
        FlutterError(u.IsEnabledMessageCompanion(), -1002786134, 1002786140, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this, StateComponent.State.ColorUtilsCompanion, Boolean.valueOf(z), new Function0() { // from class: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = 2 % 2;
                int i9 = FlutterError + 113;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                FinanceBetweenAccountsCardView financeBetweenAccountsCardView = this.IsEnabledMessage;
                if (i10 == 0) {
                    return FinanceBetweenAccountsCardView.ColorUtilsCompanion(financeBetweenAccountsCardView, num);
                }
                FinanceBetweenAccountsCardView.ColorUtilsCompanion(financeBetweenAccountsCardView, num);
                throw null;
            }
        }}, u.IsEnabledMessageCompanion());
    }

    private static final Unit Messages_gKt(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, Integer num) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
        Context context = financeBetweenAccountsCardView.getContext();
        if (num == null) {
            return Unit.INSTANCE;
        }
        int color = ContextCompat.getColor(context, num.intValue());
        FinanceBetweenAccountsCardViewBinding financeBetweenAccountsCardViewBinding = financeBetweenAccountsCardView.IsEnabledMessageCompanion;
        if (financeBetweenAccountsCardViewBinding == null) {
            int i4 = ToggleMessage + 53;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = IsEnabledMessage + 93;
            ToggleMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 3 % 5;
            }
            financeBetweenAccountsCardViewBinding = null;
        }
        financeBetweenAccountsCardViewBinding.ColorUtilsCompanion.setColorFilter(color, PorterDuff.Mode.SRC_IN);
        return Unit.INSTANCE;
    }

    public final void setIcon(final Integer num) {
        boolean z;
        int i = 2 % 2;
        int i2 = ToggleMessage + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.icon = num;
            StateComponent.State state = StateComponent.State.ColorUtilsCompanion;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.icon = num;
        if (num != null) {
            z = true;
        } else {
            int i3 = IsEnabledMessage + 77;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            z = false;
        }
        FlutterError(u.IsEnabledMessageCompanion(), -1002786134, 1002786140, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this, StateComponent.State.ColorUtilsCompanion, Boolean.valueOf(z), new Function0() { // from class: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 117;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                Unit unitFlutterError = FinanceBetweenAccountsCardView.FlutterError(this.ColorUtils, num);
                int i8 = FlutterError + 57;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 20 / 0;
                }
                return unitFlutterError;
            }
        }}, u.IsEnabledMessageCompanion());
        int i5 = IsEnabledMessage + 95;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 1 / 0;
        }
    }

    private static final Unit ToggleMessage(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ToggleMessage = i2 % 128;
        FinanceBetweenAccountsCardViewBinding financeBetweenAccountsCardViewBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
            financeBetweenAccountsCardView.getContext();
            financeBetweenAccountsCardViewBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
        Context context = financeBetweenAccountsCardView.getContext();
        if (num == null) {
            Unit unit = Unit.INSTANCE;
            int i3 = ToggleMessage + 43;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return unit;
        }
        Drawable drawable = ContextCompat.getDrawable(context, num.intValue());
        FinanceBetweenAccountsCardViewBinding financeBetweenAccountsCardViewBinding2 = financeBetweenAccountsCardView.IsEnabledMessageCompanion;
        if (financeBetweenAccountsCardViewBinding2 == null) {
            int i5 = IsEnabledMessage + 93;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            financeBetweenAccountsCardViewBinding = financeBetweenAccountsCardViewBinding2;
        }
        financeBetweenAccountsCardViewBinding.ColorUtilsCompanion.setImageDrawable(drawable);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setAccount(final java.lang.String r13) {
        /*
            r12 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r1 = r1 + 31
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r2
            int r1 = r1 % r0
            r12.account = r13
            r1 = r13
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L26
            int r4 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r4 = r4 + 111
            int r5 = r4 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r5
            int r4 = r4 % r0
            int r1 = r1.length()
            if (r1 == 0) goto L26
            r1 = r2
            goto L30
        L26:
            int r1 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage
            int r1 = r1 + 91
            int r4 = r1 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage = r4
            int r1 = r1 % r0
            r1 = r3
        L30:
            r1 = r1 ^ r3
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda4 r4 = new br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda4
            r4.<init>()
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r1)
            r1 = 4
            java.lang.Object[] r10 = new java.lang.Object[r1]
            r10[r2] = r12
            com.xpinc.soma.view.StateComponent$State r1 = com.xpinc.soma.view.StateComponent.State.ColorUtilsCompanion
            r10[r3] = r1
            r10[r0] = r13
            r13 = 3
            r10[r13] = r4
            int r9 = x.u.IsEnabledMessageCompanion()
            int r11 = x.u.IsEnabledMessageCompanion()
            int r5 = x.u.IsEnabledMessageCompanion()
            int r8 = x.u.IsEnabledMessageCompanion()
            r7 = 1002786140(0x3bc54d5c, float:0.006021185)
            r6 = -1002786134(0xffffffffc43ab2aa, float:-746.7916)
            FlutterError(r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.setAccount(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r5) {
        /*
            r0 = 0
            r1 = r5[r0]
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView r1 = (br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView) r1
            r2 = 1
            r5 = r5[r2]
            java.lang.String r5 = (java.lang.String) r5
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage
            int r3 = r3 + 9
            int r4 = r3 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage = r4
            int r3 = r3 % r2
            java.lang.String r4 = ""
            if (r3 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding r1 = r1.IsEnabledMessageCompanion
            r3 = 63
            int r3 = r3 / r0
            if (r1 != 0) goto L30
            goto L2c
        L25:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding r1 = r1.IsEnabledMessageCompanion
            if (r1 != 0) goto L30
        L2c:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r1 = 0
        L30:
            com.xpinc.soma.typography.SomaTextView r0 = r1.ColorUtils
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r0.setText(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            int r0 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r0 = r0 + 97
            int r1 = r0 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r1
            int r0 = r0 % r2
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    private static final Unit WakelockPlusApi(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, Integer num) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
        Context context = financeBetweenAccountsCardView.getContext();
        if (num == null) {
            Unit unit = Unit.INSTANCE;
            int i2 = IsEnabledMessage + 57;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            return unit;
        }
        int i4 = ToggleMessage + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        FinanceBetweenAccountsCardViewBinding financeBetweenAccountsCardViewBinding = null;
        int iIntValue = num.intValue();
        if (i5 != 0) {
            ContextCompat.getColor(context, iIntValue);
            FinanceBetweenAccountsCardViewBinding financeBetweenAccountsCardViewBinding2 = financeBetweenAccountsCardView.IsEnabledMessageCompanion;
            throw null;
        }
        int color = ContextCompat.getColor(context, iIntValue);
        FinanceBetweenAccountsCardViewBinding financeBetweenAccountsCardViewBinding3 = financeBetweenAccountsCardView.IsEnabledMessageCompanion;
        if (financeBetweenAccountsCardViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            financeBetweenAccountsCardViewBinding = financeBetweenAccountsCardViewBinding3;
        }
        financeBetweenAccountsCardViewBinding.IsEnabledMessage.setBadgeBackgroundColor(color);
        return Unit.INSTANCE;
    }

    private static final Unit WakelockPlusApiCompanion(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, Integer num) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
        FinanceBetweenAccountsCardViewSkeletonBinding financeBetweenAccountsCardViewSkeletonBinding = financeBetweenAccountsCardView.FlutterError;
        if (financeBetweenAccountsCardViewSkeletonBinding == null) {
            int i4 = ToggleMessage + 87;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 90 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            financeBetweenAccountsCardViewSkeletonBinding = null;
        }
        SomaBadgeNotification somaBadgeNotification = financeBetweenAccountsCardViewSkeletonBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNull(num);
        somaBadgeNotification.setBadgeBackgroundColor(num.intValue());
        Unit unit = Unit.INSTANCE;
        int i6 = ToggleMessage + 117;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 21 / 0;
        }
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setBadgeColor(final java.lang.Integer r24) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = 2
            int r3 = r2 % r2
            r0.badgeColor = r1
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L18
            int r5 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r5 = r5 + 83
            int r6 = r5 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r6
            int r5 = r5 % r2
            r5 = r3
            goto L19
        L18:
            r5 = r4
        L19:
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda6 r6 = new br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda6
            r6.<init>()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r7 = 4
            java.lang.Object[] r13 = new java.lang.Object[r7]
            r13[r4] = r0
            com.xpinc.soma.view.StateComponent$State r8 = com.xpinc.soma.view.StateComponent.State.ColorUtilsCompanion
            r13[r3] = r8
            r13[r2] = r5
            r5 = 3
            r13[r5] = r6
            int r12 = x.u.IsEnabledMessageCompanion()
            int r14 = x.u.IsEnabledMessageCompanion()
            int r8 = x.u.IsEnabledMessageCompanion()
            int r11 = x.u.IsEnabledMessageCompanion()
            r6 = 1002786140(0x3bc54d5c, float:0.006021185)
            r22 = -1002786134(0xffffffffc43ab2aa, float:-746.7916)
            r9 = r22
            r10 = r6
            FlutterError(r8, r9, r10, r11, r12, r13, r14)
            if (r1 == 0) goto L5c
            int r8 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r8 = r8 + 71
            int r9 = r8 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r9
            int r8 = r8 % r2
            if (r8 == 0) goto L5a
            goto L5c
        L5a:
            r8 = r3
            goto L5d
        L5c:
            r8 = r4
        L5d:
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda7 r9 = new br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda7
            r9.<init>()
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            java.lang.Object[] r10 = new java.lang.Object[r7]
            r10[r4] = r0
            com.xpinc.soma.view.StateComponent$State r11 = com.xpinc.soma.view.StateComponent.State.WakelockPlusApi
            r10[r3] = r11
            r10[r2] = r8
            r10[r5] = r9
            int r19 = x.u.IsEnabledMessageCompanion()
            int r21 = x.u.IsEnabledMessageCompanion()
            int r15 = x.u.IsEnabledMessageCompanion()
            int r18 = x.u.IsEnabledMessageCompanion()
            r16 = r22
            r17 = r6
            r20 = r10
            FlutterError(r15, r16, r17, r18, r19, r20, r21)
            if (r1 == 0) goto L8f
            r8 = r3
            goto L90
        L8f:
            r8 = r4
        L90:
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda8 r9 = new br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda8
            r9.<init>()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r8)
            java.lang.Object[] r7 = new java.lang.Object[r7]
            r7[r4] = r0
            com.xpinc.soma.view.StateComponent$State r4 = com.xpinc.soma.view.StateComponent.State.ColorUtils
            r7[r3] = r4
            r7[r2] = r1
            r7[r5] = r9
            int r19 = x.u.IsEnabledMessageCompanion()
            int r21 = x.u.IsEnabledMessageCompanion()
            int r15 = x.u.IsEnabledMessageCompanion()
            int r18 = x.u.IsEnabledMessageCompanion()
            r16 = r22
            r17 = r6
            r20 = r7
            FlutterError(r15, r16, r17, r18, r19, r20, r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.setBadgeColor(java.lang.Integer):void");
    }

    private static final Unit ToggleMessageCompanion(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, Integer num) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 7;
        IsEnabledMessage = i2 % 128;
        FinanceBetweenAccountsCardViewErrorBinding financeBetweenAccountsCardViewErrorBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
            FinanceBetweenAccountsCardViewErrorBinding financeBetweenAccountsCardViewErrorBinding2 = financeBetweenAccountsCardView.ColorUtils;
            financeBetweenAccountsCardViewErrorBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
        FinanceBetweenAccountsCardViewErrorBinding financeBetweenAccountsCardViewErrorBinding3 = financeBetweenAccountsCardView.ColorUtils;
        if (financeBetweenAccountsCardViewErrorBinding3 == null) {
            int i3 = IsEnabledMessage + 41;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            financeBetweenAccountsCardViewErrorBinding = financeBetweenAccountsCardViewErrorBinding3;
        }
        SomaBadgeNotification somaBadgeNotification = financeBetweenAccountsCardViewErrorBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(num);
        somaBadgeNotification.setBadgeBackgroundColor(num.intValue());
        return Unit.INSTANCE;
    }

    private static final Unit WakelockPlusApiCodec(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
        FinanceBetweenAccountsCardViewBinding financeBetweenAccountsCardViewBinding = financeBetweenAccountsCardView.IsEnabledMessageCompanion;
        if (financeBetweenAccountsCardViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 47;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            financeBetweenAccountsCardViewBinding = null;
        }
        financeBetweenAccountsCardViewBinding.IsEnabledMessage.setText(str);
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FinanceBetweenAccountsCardView financeBetweenAccountsCardView = (FinanceBetweenAccountsCardView) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        IsEnabledMessage = i2 % 128;
        FinanceBetweenAccountsCardViewSkeletonBinding financeBetweenAccountsCardViewSkeletonBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
            FinanceBetweenAccountsCardViewSkeletonBinding financeBetweenAccountsCardViewSkeletonBinding2 = financeBetweenAccountsCardView.FlutterError;
            financeBetweenAccountsCardViewSkeletonBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
        FinanceBetweenAccountsCardViewSkeletonBinding financeBetweenAccountsCardViewSkeletonBinding3 = financeBetweenAccountsCardView.FlutterError;
        if (financeBetweenAccountsCardViewSkeletonBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            financeBetweenAccountsCardViewSkeletonBinding = financeBetweenAccountsCardViewSkeletonBinding3;
        }
        financeBetweenAccountsCardViewSkeletonBinding.ColorUtilsCompanion.setText(str);
        Unit unit = Unit.INSTANCE;
        int i3 = ToggleMessage + 79;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setBadgeText(final java.lang.String r25) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.setBadgeText(java.lang.String):void");
    }

    private static final Unit ArtificialStackFrames(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
        FinanceBetweenAccountsCardViewErrorBinding financeBetweenAccountsCardViewErrorBinding = financeBetweenAccountsCardView.ColorUtils;
        Object obj = null;
        if (financeBetweenAccountsCardViewErrorBinding == null) {
            int i2 = IsEnabledMessage + 65;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            financeBetweenAccountsCardViewErrorBinding = null;
        }
        financeBetweenAccountsCardViewErrorBinding.IsEnabledMessageCompanion.setText(str);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 53;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setBalance(final java.lang.String r13) {
        /*
            r12 = this;
            r0 = 2
            int r1 = r0 % r0
            r12.balance = r13
            r1 = r13
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L26
            int r4 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage
            int r4 = r4 + 17
            int r5 = r4 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage = r5
            int r4 = r4 % r0
            int r1 = r1.length()
            if (r1 == 0) goto L26
            int r1 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r1 = r1 + 71
            int r4 = r1 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r4
            int r1 = r1 % r0
            r1 = r2
            goto L27
        L26:
            r1 = r3
        L27:
            r1 = r1 ^ r3
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda0 r4 = new br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda0
            r4.<init>()
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r1)
            r1 = 4
            java.lang.Object[] r10 = new java.lang.Object[r1]
            r10[r2] = r12
            com.xpinc.soma.view.StateComponent$State r1 = com.xpinc.soma.view.StateComponent.State.ColorUtilsCompanion
            r10[r3] = r1
            r10[r0] = r13
            r13 = 3
            r10[r13] = r4
            int r9 = x.u.IsEnabledMessageCompanion()
            int r11 = x.u.IsEnabledMessageCompanion()
            int r5 = x.u.IsEnabledMessageCompanion()
            int r8 = x.u.IsEnabledMessageCompanion()
            r7 = 1002786140(0x3bc54d5c, float:0.006021185)
            r6 = -1002786134(0xffffffffc43ab2aa, float:-746.7916)
            FlutterError(r5, r6, r7, r8, r9, r10, r11)
            int r13 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r13 = r13 + 105
            int r1 = r13 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r1
            int r13 = r13 % r0
            if (r13 != 0) goto L64
            return
        L64:
            r13 = 0
            r13.hashCode()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.setBalance(java.lang.String):void");
    }

    private static final Unit WakelockPlusApiCompanioncodec2(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
        FinanceBetweenAccountsCardViewBinding financeBetweenAccountsCardViewBinding = financeBetweenAccountsCardView.IsEnabledMessageCompanion;
        if (financeBetweenAccountsCardViewBinding == null) {
            int i2 = IsEnabledMessage + 81;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            financeBetweenAccountsCardViewBinding = null;
        }
        financeBetweenAccountsCardViewBinding.FlutterError.setText(str);
        Unit unit = Unit.INSTANCE;
        int i3 = ToggleMessage + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public final void setLinkText(final String str) {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.linkText = str;
            StateComponent.State state = StateComponent.State.ColorUtilsCompanion;
            throw null;
        }
        this.linkText = str;
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            int i3 = ToggleMessage + 93;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            z = true;
        } else {
            z = false;
        }
        FlutterError(u.IsEnabledMessageCompanion(), -1002786134, 1002786140, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this, StateComponent.State.ColorUtilsCompanion, Boolean.valueOf(!z), new Function0() { // from class: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 51;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                Unit unit = (Unit) FinanceBetweenAccountsCardView.FlutterError(u.IsEnabledMessageCompanion(), -317966012, 317966013, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this.FlutterError, str}, u.IsEnabledMessageCompanion());
                int i8 = IsEnabledMessageCompanion + 3;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 85 / 0;
                }
                return unit;
            }
        }}, u.IsEnabledMessageCompanion());
    }

    private static final Unit _BOUNDARY(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        IsEnabledMessage = i2 % 128;
        FinanceBetweenAccountsCardViewBinding financeBetweenAccountsCardViewBinding = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
            FinanceBetweenAccountsCardViewBinding financeBetweenAccountsCardViewBinding2 = financeBetweenAccountsCardView.IsEnabledMessageCompanion;
            financeBetweenAccountsCardViewBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
        FinanceBetweenAccountsCardViewBinding financeBetweenAccountsCardViewBinding3 = financeBetweenAccountsCardView.IsEnabledMessageCompanion;
        if (financeBetweenAccountsCardViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = IsEnabledMessage + 3;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        } else {
            financeBetweenAccountsCardViewBinding = financeBetweenAccountsCardViewBinding3;
        }
        financeBetweenAccountsCardViewBinding.IsEnabledMessageCompanion.setText(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[PHI: r1
      0x0022: PHI (r1v7 com.xpinc.soma.view.StateComponent$State) = (r1v4 com.xpinc.soma.view.StateComponent$State), (r1v8 com.xpinc.soma.view.StateComponent$State) binds: [B:8:0x001e, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020 A[PHI: r1
      0x0020: PHI (r1v5 com.xpinc.soma.view.StateComponent$State) = (r1v4 com.xpinc.soma.view.StateComponent$State), (r1v8 com.xpinc.soma.view.StateComponent$State) binds: [B:8:0x001e, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setLinkTextAction(final kotlin.jvm.functions.Function0<kotlin.Unit> r14) {
        /*
            r13 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L1a
            r13.linkTextAction = r14
            com.xpinc.soma.view.StateComponent$State r1 = com.xpinc.soma.view.StateComponent.State.ColorUtilsCompanion
            r4 = 95
            int r4 = r4 / r3
            if (r14 == 0) goto L22
            goto L20
        L1a:
            r13.linkTextAction = r14
            com.xpinc.soma.view.StateComponent$State r1 = com.xpinc.soma.view.StateComponent.State.ColorUtilsCompanion
            if (r14 == 0) goto L22
        L20:
            r4 = r2
            goto L2c
        L22:
            int r4 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r4 = r4 + 55
            int r5 = r4 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r5
            int r4 = r4 % r0
            r4 = r3
        L2c:
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda12 r5 = new br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda12
            r5.<init>()
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r4)
            r4 = 4
            java.lang.Object[] r11 = new java.lang.Object[r4]
            r11[r3] = r13
            r11[r2] = r1
            r11[r0] = r14
            r14 = 3
            r11[r14] = r5
            int r10 = x.u.IsEnabledMessageCompanion()
            int r12 = x.u.IsEnabledMessageCompanion()
            int r6 = x.u.IsEnabledMessageCompanion()
            int r9 = x.u.IsEnabledMessageCompanion()
            r8 = 1002786140(0x3bc54d5c, float:0.006021185)
            r7 = -1002786134(0xffffffffc43ab2aa, float:-746.7916)
            FlutterError(r6, r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.setLinkTextAction(kotlin.jvm.functions.Function0):void");
    }

    private static final void IsEnabledMessageCompanion(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (function0 != null) {
            function0.invoke();
        }
        int i3 = ToggleMessage + 25;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 30 / 0;
        }
    }

    private static final Unit FlutterError(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, final Function0 function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
        FinanceBetweenAccountsCardViewBinding financeBetweenAccountsCardViewBinding = financeBetweenAccountsCardView.IsEnabledMessageCompanion;
        if (financeBetweenAccountsCardViewBinding == null) {
            int i4 = IsEnabledMessage + 85;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            financeBetweenAccountsCardViewBinding = null;
        }
        financeBetweenAccountsCardViewBinding.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 21;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                FinanceBetweenAccountsCardView.IsEnabledMessage(function0, view);
                if (i8 != 0) {
                    int i9 = 63 / 0;
                }
            }
        });
        return Unit.INSTANCE;
    }

    public final void setOnErrorAction(final Function0<Unit> function0) {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.onErrorAction = function0;
        if (function0 != null) {
            int i4 = ToggleMessage + 109;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        } else {
            int i6 = IsEnabledMessage + 17;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
            z = false;
        }
        FlutterError(u.IsEnabledMessageCompanion(), -1002786134, 1002786140, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this, StateComponent.State.ColorUtils, Boolean.valueOf(z), new Function0() { // from class: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda16
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 119;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                Unit unitIsEnabledMessageCompanion = FinanceBetweenAccountsCardView.IsEnabledMessageCompanion(this.FlutterError, function0);
                int i11 = IsEnabledMessageCompanion + 73;
                IsEnabledMessage = i11 % 128;
                if (i11 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }}, u.IsEnabledMessageCompanion());
        int i8 = ToggleMessage + 5;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessage(kotlin.jvm.functions.Function0 r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r1 = r1 + 77
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L15
            r1 = 23
            int r1 = r1 / 0
            if (r3 == 0) goto L1a
            goto L17
        L15:
            if (r3 == 0) goto L1a
        L17:
            r3.invoke()
        L1a:
            int r3 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage
            int r3 = r3 + 11
            int r1 = r3 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage = r1
            int r3 = r3 % r0
            if (r3 == 0) goto L26
            return
        L26:
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage(kotlin.jvm.functions.Function0):void");
    }

    private static final Unit IsEnabledMessage(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, final Function0 function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(financeBetweenAccountsCardView, "");
        FinanceBetweenAccountsCardViewErrorBinding financeBetweenAccountsCardViewErrorBinding = financeBetweenAccountsCardView.ColorUtils;
        if (financeBetweenAccountsCardViewErrorBinding == null) {
            int i4 = IsEnabledMessage + 19;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            financeBetweenAccountsCardViewErrorBinding = null;
        }
        financeBetweenAccountsCardViewErrorBinding.ColorUtils().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 73;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                FinanceBetweenAccountsCardView.FlutterError(function0, view);
                if (i7 != 0) {
                    throw null;
                }
            }
        });
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FinanceBetweenAccountsCardView financeBetweenAccountsCardView = (FinanceBetweenAccountsCardView) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        financeBetweenAccountsCardView.removeAllViews();
        int i4 = WhenMappings.$EnumSwitchMapping$0[financeBetweenAccountsCardView.getCurrentState().ordinal()];
        Object obj = null;
        if (i4 == 1) {
            financeBetweenAccountsCardView.FlutterError = FinanceBetweenAccountsCardViewSkeletonBinding.FlutterError(financeBetweenAccountsCardView.ColorUtilsCompanion(), financeBetweenAccountsCardView);
            financeBetweenAccountsCardView.FlutterError();
            FinanceBetweenAccountsCardViewSkeletonBinding financeBetweenAccountsCardViewSkeletonBinding = financeBetweenAccountsCardView.FlutterError;
            if (financeBetweenAccountsCardViewSkeletonBinding == null) {
                int i5 = ToggleMessage + 11;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                financeBetweenAccountsCardViewSkeletonBinding = null;
            } else {
                int i7 = ToggleMessage + 97;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
            }
            financeBetweenAccountsCardView.setCurrentView(financeBetweenAccountsCardViewSkeletonBinding.ColorUtils());
            ViewExtentionKt.FlutterError(financeBetweenAccountsCardView);
            return null;
        }
        int i9 = IsEnabledMessage;
        int i10 = i9 + 25;
        ToggleMessage = i10 % 128;
        if (i10 % 2 != 0 ? i4 == 2 : i4 == 4) {
            financeBetweenAccountsCardView.IsEnabledMessageCompanion = FinanceBetweenAccountsCardViewBinding.ColorUtilsCompanion(financeBetweenAccountsCardView.ColorUtilsCompanion(), financeBetweenAccountsCardView);
            financeBetweenAccountsCardView.FlutterError();
            FinanceBetweenAccountsCardViewBinding financeBetweenAccountsCardViewBinding = financeBetweenAccountsCardView.IsEnabledMessageCompanion;
            if (financeBetweenAccountsCardViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                financeBetweenAccountsCardViewBinding = null;
            }
            financeBetweenAccountsCardView.setCurrentView(financeBetweenAccountsCardViewBinding.IsEnabledMessage());
            ViewExtentionKt.FlutterError(financeBetweenAccountsCardView);
            int i11 = ToggleMessage + 87;
            IsEnabledMessage = i11 % 128;
            if (i11 % 2 == 0) {
                return null;
            }
            throw null;
        }
        if (i4 != 3) {
            int i12 = i9 + 33;
            ToggleMessage = i12 % 128;
            if (i12 % 2 == 0) {
                ViewExtentionKt.IsEnabledMessageCompanion(financeBetweenAccountsCardView);
                throw null;
            }
            ViewExtentionKt.IsEnabledMessageCompanion(financeBetweenAccountsCardView);
            int i13 = ToggleMessage + 9;
            IsEnabledMessage = i13 % 128;
            if (i13 % 2 != 0) {
                int i14 = 26 / 0;
            }
            return null;
        }
        financeBetweenAccountsCardView.ColorUtils = FinanceBetweenAccountsCardViewErrorBinding.FlutterError(financeBetweenAccountsCardView.ColorUtilsCompanion(), financeBetweenAccountsCardView);
        financeBetweenAccountsCardView.FlutterError();
        FinanceBetweenAccountsCardViewErrorBinding financeBetweenAccountsCardViewErrorBinding = financeBetweenAccountsCardView.ColorUtils;
        if (financeBetweenAccountsCardViewErrorBinding == null) {
            int i15 = ToggleMessage + 77;
            IsEnabledMessage = i15 % 128;
            if (i15 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            financeBetweenAccountsCardViewErrorBinding = null;
        }
        financeBetweenAccountsCardView.setCurrentView(financeBetweenAccountsCardViewErrorBinding.ColorUtils());
        ViewExtentionKt.FlutterError(financeBetweenAccountsCardView);
        return null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        String str = this.heading;
        if (str != null) {
            setHeading(str);
        }
        Integer num = this.iconColor;
        Object obj = null;
        if (num != null) {
            int i2 = IsEnabledMessage + 99;
            ToggleMessage = i2 % 128;
            if (i2 % 2 == 0) {
                setIconColor(Integer.valueOf(num.intValue()));
                obj.hashCode();
                throw null;
            }
            setIconColor(Integer.valueOf(num.intValue()));
        }
        Integer num2 = this.icon;
        if (num2 != null) {
            setIcon(Integer.valueOf(num2.intValue()));
        }
        String str2 = this.account;
        if (str2 != null) {
            setAccount(str2);
        }
        String str3 = this.badgeText;
        if (str3 != null) {
            setBadgeText(str3);
        }
        Integer num3 = this.badgeColor;
        if (num3 != null) {
            setBadgeColor(Integer.valueOf(num3.intValue()));
            int i3 = IsEnabledMessage + 41;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        String str4 = this.balance;
        if (str4 != null) {
            setBalance(str4);
        }
        String str5 = this.linkText;
        if (str5 != null) {
            setLinkText(str5);
            int i5 = IsEnabledMessage + 75;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        Function0<Unit> function0 = this.linkTextAction;
        if (function0 != null) {
            setLinkTextAction(function0);
        }
        Function0<Unit> function02 = this.onErrorAction;
        if (function02 != null) {
            int i7 = ToggleMessage + 1;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                setOnErrorAction(function02);
                obj.hashCode();
                throw null;
            }
            setOnErrorAction(function02);
            int i8 = ToggleMessage + 79;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object WakelockPlusApiCompanion(java.lang.Object[] r11) {
        /*
            r0 = 0
            r1 = r11[r0]
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView r1 = (br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView) r1
            r2 = 1
            r3 = r11[r2]
            com.xpinc.soma.view.StateComponent$State r3 = (com.xpinc.soma.view.StateComponent.State) r3
            r4 = 2
            r5 = r11[r4]
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r6 = 3
            r11 = r11[r6]
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            int r7 = r4 % r4
            int[] r7 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.WhenMappings.$EnumSwitchMapping$0
            int r8 = r3.ordinal()
            r7 = r7[r8]
            r8 = 0
            if (r7 == r2) goto L3d
            if (r7 == r4) goto L38
            int r9 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage
            int r9 = r9 + 19
            int r10 = r9 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage = r10
            int r9 = r9 % r4
            if (r7 == r6) goto L33
            return r8
        L33:
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewErrorBinding r6 = r1.ColorUtils
            if (r6 == 0) goto L42
            goto L41
        L38:
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewBinding r6 = r1.IsEnabledMessageCompanion
            if (r6 == 0) goto L42
            goto L41
        L3d:
            br.com.xpinc.finance.financecomponents.components.databinding.FinanceBetweenAccountsCardViewSkeletonBinding r6 = r1.FlutterError
            if (r6 == 0) goto L42
        L41:
            r0 = r2
        L42:
            com.xpinc.soma.view.StateComponent$State r1 = r1.getCurrentState()
            if (r1 != r3) goto L68
            int r1 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage
            int r2 = r1 + 111
            int r3 = r2 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage = r3
            int r2 = r2 % r4
            if (r0 == 0) goto L68
            if (r5 == 0) goto L68
            int r1 = r1 + 111
            int r0 = r1 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage = r0
            int r1 = r1 % r4
            r11.invoke()
            int r11 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r11 = r11 + 11
            int r0 = r11 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r0
            int r11 = r11 % r4
        L68:
            int r11 = br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage
            int r11 = r11 + 115
            int r0 = r11 % 128
            br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.IsEnabledMessage = r0
            int r11 = r11 % r4
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.WakelockPlusApiCompanion(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessage(java.lang.Object[] r8) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.components.cards.FinanceBetweenAccountsCardView.ToggleMessage(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        FinanceBetweenAccountsCardView financeBetweenAccountsCardView = (FinanceBetweenAccountsCardView) objArr[0];
        Integer num = (Integer) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApi(financeBetweenAccountsCardView, num);
        }
        WakelockPlusApi(financeBetweenAccountsCardView, num);
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        FinanceBetweenAccountsCardView financeBetweenAccountsCardView = (FinanceBetweenAccountsCardView) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            _CREATION(financeBetweenAccountsCardView, str);
            obj.hashCode();
            throw null;
        }
        Unit unit_CREATION = _CREATION(financeBetweenAccountsCardView, str);
        int i3 = ToggleMessage + 89;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unit_CREATION;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FinanceBetweenAccountsCardView financeBetweenAccountsCardView = (FinanceBetweenAccountsCardView) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_BOUNDARY = _BOUNDARY(financeBetweenAccountsCardView, str);
        int i4 = IsEnabledMessage + 111;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit_BOUNDARY;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        int i4 = IsEnabledMessage + 119;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final FinanceBetweenAccountsCardVO getVo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        FinanceBetweenAccountsCardVO financeBetweenAccountsCardVO = this.vo;
        int i5 = i3 + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return financeBetweenAccountsCardVO;
    }

    public final Function0<Unit> getOnErrorAction() {
        Function0<Unit> function0;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            function0 = this.onErrorAction;
            int i4 = 65 / 0;
        } else {
            function0 = this.onErrorAction;
        }
        int i5 = i2 + 73;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final Function0<Unit> getLinkTextAction() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.linkTextAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLinkText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 37;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.linkText;
        int i5 = i2 + 43;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Integer getIconColor() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.iconColor;
        int i4 = i2 + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final Integer getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.icon;
        int i5 = i2 + 123;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getHeading() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.heading;
        if (i3 != 0) {
            int i4 = 17 / 0;
        }
        return str;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i3 + 5;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    public final String getBalance() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.balance;
        int i5 = i3 + 37;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBadgeText() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.badgeText;
        int i4 = i3 + 39;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return str;
    }

    public final Integer getBadgeColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.badgeColor;
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.account;
        int i5 = i3 + 93;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    private void IsEnabledMessageCompanion() {
        FlutterError(u.IsEnabledMessageCompanion(), -2108976229, 2108976232, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this}, u.IsEnabledMessageCompanion());
    }

    private final void IsEnabledMessage(AttributeSet p0, int p1, int p2) {
        FlutterError(u.IsEnabledMessageCompanion(), 67278741, -67278733, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this, p0, Integer.valueOf(p1), Integer.valueOf(p2)}, u.IsEnabledMessageCompanion());
    }

    private final void IsEnabledMessageCompanion(StateComponent.State p0, boolean p1, Function0<Unit> p2) {
        FlutterError(u.IsEnabledMessageCompanion(), -1002786134, 1002786140, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{this, p0, Boolean.valueOf(p1), p2}, u.IsEnabledMessageCompanion());
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtilsCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessage(function0);
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            IsEnabledMessage(function0);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 89;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(function0);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 47;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 82 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final Unit ICustomTabsCallbackDefault(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        return (Unit) FlutterError(u.IsEnabledMessageCompanion(), -443412897, 443412904, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{financeBetweenAccountsCardView, str}, u.IsEnabledMessageCompanion());
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        return (Unit) FlutterError(u.IsEnabledMessageCompanion(), 309573241, -309573241, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{financeBetweenAccountsCardView, str}, u.IsEnabledMessageCompanion());
    }

    private static final Unit ToggleMessageCompanion(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        return (Unit) FlutterError(u.IsEnabledMessageCompanion(), 546025814, -546025810, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{financeBetweenAccountsCardView, str}, u.IsEnabledMessageCompanion());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceBetweenAccountsCardView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceBetweenAccountsCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceBetweenAccountsCardView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(u.IsEnabledMessageCompanion(), 309573241, -309573241, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{financeBetweenAccountsCardView, str}, u.IsEnabledMessageCompanion());
        int i4 = IsEnabledMessage + 37;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(financeBetweenAccountsCardView, function0);
        int i4 = IsEnabledMessage + 39;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit WakelockPlusApi(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        return (Unit) FlutterError(u.IsEnabledMessageCompanion(), -840773023, 840773025, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{financeBetweenAccountsCardView, str}, u.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit Messages_gKt(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) FlutterError(u.IsEnabledMessageCompanion(), -443412897, 443412904, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{financeBetweenAccountsCardView, str}, u.IsEnabledMessageCompanion());
        int i3 = IsEnabledMessage + 61;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public static /* synthetic */ Unit ToggleMessage(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitArtificialStackFrames = ArtificialStackFrames(financeBetweenAccountsCardView, str);
        int i4 = ToggleMessage + 85;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
        return unitArtificialStackFrames;
    }

    public static /* synthetic */ Unit ColorUtils(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        return (Unit) FlutterError(u.IsEnabledMessageCompanion(), -317966012, 317966013, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{financeBetweenAccountsCardView, str}, u.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit IsEnabledMessage(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, Integer num) {
        return (Unit) FlutterError(u.IsEnabledMessageCompanion(), 165909794, -165909789, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{financeBetweenAccountsCardView, num}, u.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(financeBetweenAccountsCardView, num);
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        int i5 = IsEnabledMessage + 103;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, Function0 function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(financeBetweenAccountsCardView, function0);
        int i4 = IsEnabledMessage + 39;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unitFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(financeBetweenAccountsCardView, str);
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
        return unitWakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static /* synthetic */ Unit FlutterError(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(financeBetweenAccountsCardView, str);
        int i4 = ToggleMessage + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApiCompanioncodec2;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, Integer num) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(financeBetweenAccountsCardView, num);
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        return unitToggleMessageCompanion;
    }

    public static /* synthetic */ LayoutInflater IsEnabledMessageCompanion(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        LayoutInflater layoutInflaterFlutterError = FlutterError(context);
        int i4 = ToggleMessage + 47;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return layoutInflaterFlutterError;
    }

    public static /* synthetic */ Unit ColorUtils(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, Integer num) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(financeBetweenAccountsCardView, num);
        int i4 = ToggleMessage + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApiCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            WakelockPlusApiCodec(financeBetweenAccountsCardView, str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitWakelockPlusApiCodec = WakelockPlusApiCodec(financeBetweenAccountsCardView, str);
        int i3 = IsEnabledMessage + 101;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 26 / 0;
        }
        return unitWakelockPlusApiCodec;
    }

    public static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function0, view);
        int i4 = IsEnabledMessage + 21;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(function0, view);
        int i4 = IsEnabledMessage + 125;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
                int i = ColorUtils + 83;
                IsEnabledMessage = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
                int i3 = IsEnabledMessage + 19;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateComponent.State.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit FlutterError(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, Integer num) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(financeBetweenAccountsCardView, num);
        int i4 = ToggleMessage + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(FinanceBetweenAccountsCardView financeBetweenAccountsCardView, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) FlutterError(u.IsEnabledMessageCompanion(), 546025814, -546025810, u.IsEnabledMessageCompanion(), u.IsEnabledMessageCompanion(), new Object[]{financeBetweenAccountsCardView, str}, u.IsEnabledMessageCompanion());
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
