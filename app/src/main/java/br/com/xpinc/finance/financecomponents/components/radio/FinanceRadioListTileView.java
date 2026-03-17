package br.com.xpinc.finance.financecomponents.components.radio;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import br.com.xpinc.finance.financecomponents.components.R;
import br.com.xpinc.finance.financecomponents.components.databinding.FinanceRadioListTileViewBinding;
import br.com.xpinc.finance.financecomponents.components.databinding.FinanceRadioListTileViewSkeletonBinding;
import br.com.xpinc.finance.financecomponents.components.radio.model.RadioListTileVO;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ-\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00112\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\f0\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0019\u001a\u0006*\u00020\u00150\u00158CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0016\u0010\u0013\u001a\u00020\u001a8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0016\u0010\u0016\u001a\u00020\u001c8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0017@\u0017X\u0097.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010'\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u0010-\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u00108\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/components/radio/FinanceRadioListTileView;", "Landroid/widget/LinearLayout;", "Lcom/xpinc/soma/view/StateComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IB)V", "", "ColorUtils", "()V", "IsEnabledMessage", "Lcom/xpinc/soma/view/StateComponent$State;", "", "Lkotlin/Function0;", "IsEnabledMessageCompanion", "(Lcom/xpinc/soma/view/StateComponent$State;ZLkotlin/jvm/functions/Function0;)V", "Landroid/view/LayoutInflater;", "FlutterError", "Lkotlin/Lazy;", "()Landroid/view/LayoutInflater;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/financecomponents/components/databinding/FinanceRadioListTileViewBinding;", "Lbr/com/xpinc/finance/financecomponents/components/databinding/FinanceRadioListTileViewBinding;", "Lbr/com/xpinc/finance/financecomponents/components/databinding/FinanceRadioListTileViewSkeletonBinding;", "Lbr/com/xpinc/finance/financecomponents/components/databinding/FinanceRadioListTileViewSkeletonBinding;", "Landroid/view/View;", "currentView", "Landroid/view/View;", "getCurrentView", "()Landroid/view/View;", "setCurrentView", "(Landroid/view/View;)V", "Lbr/com/xpinc/finance/financecomponents/components/radio/model/RadioListTileVO;", "value", "listTileVO", "Lbr/com/xpinc/finance/financecomponents/components/radio/model/RadioListTileVO;", "getListTileVO", "()Lbr/com/xpinc/finance/financecomponents/components/radio/model/RadioListTileVO;", "setListTileVO", "(Lbr/com/xpinc/finance/financecomponents/components/radio/model/RadioListTileVO;)V", "currentState", "Lcom/xpinc/soma/view/StateComponent$State;", "getCurrentState", "()Lcom/xpinc/soma/view/StateComponent$State;", "setCurrentState", "(Lcom/xpinc/soma/view/StateComponent$State;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinanceRadioListTileView extends LinearLayout implements StateComponent {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FinanceRadioListTileViewBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private FinanceRadioListTileViewSkeletonBinding FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;
    private StateComponent.State currentState;
    public View currentView;
    private RadioListTileVO listTileVO;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = (~((~i2) | i3)) | (~(i2 | i));
        int i8 = ~i3;
        int i9 = (~(i8 | i)) | i2;
        int i10 = (~(i | i3)) | (~(i8 | (~i))) | i2;
        int i11 = i3 + i2 + i4 + ((-737137436) * i6) + ((-1840598144) * i5);
        int i12 = i11 * i11;
        int i13 = (((-699670985) * i3) - 818937856) + (24099949 * i2) + (723770934 * i7) + ((-1447541868) * i9) + ((-723770934) * i10) + ((-1423441920) * i4) + (1335885824 * i6) + ((-1946157056) * i5) + ((-1593638912) * i12);
        int i14 = (i3 * 1252406331) + 1981669868 + (i2 * 1252405337) + (i7 * (-994)) + (i9 * 1988) + (i10 * 994) + (i4 * 1252407325) + (i6 * (-1820396076)) + (i5 * 1320834432) + (i12 * (-447283200));
        return i13 + ((i14 * i14) * 1511325696) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FinanceRadioListTileView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = IsEnabledMessage + 67;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            if (i4 % 2 == 0) {
                int i6 = 41 / 0;
            }
            int i7 = i5 + 23;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i9 = IsEnabledMessageCompanion + 95;
            IsEnabledMessage = i9 % 128;
            i = i9 % 2 != 0 ? 1 : 0;
        }
        this(context, attributeSet, i, (byte) 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private FinanceRadioListTileView(final Context context, AttributeSet attributeSet, int i, byte b) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 123;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                LayoutInflater layoutInflaterFlutterError = FinanceRadioListTileView.FlutterError(context);
                int i5 = IsEnabledMessage + 49;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return layoutInflaterFlutterError;
            }
        });
        this.currentState = StateComponent.State.ColorUtilsCompanion;
    }

    private static final LayoutInflater ColorUtils(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i4 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return layoutInflaterFrom;
        }
        throw null;
    }

    private final LayoutInflater IsEnabledMessageCompanion() {
        LayoutInflater layoutInflater;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            layoutInflater = (LayoutInflater) this.ColorUtilsCompanion.getValue();
            int i3 = 91 / 0;
        } else {
            layoutInflater = (LayoutInflater) this.ColorUtilsCompanion.getValue();
        }
        int i4 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return layoutInflater;
    }

    public final View getCurrentView() {
        int i = 2 % 2;
        View view = this.currentView;
        Object obj = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = IsEnabledMessageCompanion + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return null;
        }
        int i4 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return view;
        }
        obj.hashCode();
        throw null;
    }

    public final void setListTileVO(final RadioListTileVO radioListTileVO) {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.listTileVO = radioListTileVO;
        StateComponent.State state = StateComponent.State.ColorUtilsCompanion;
        int i4 = IsEnabledMessageCompanion;
        if (radioListTileVO != null) {
            int i5 = i4 + 3;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            z = true;
        } else {
            int i7 = i4 + 89;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            z = false;
        }
        IsEnabledMessageCompanion(state, z, new Function0() { // from class: br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = 2 % 2;
                int i10 = ColorUtils + 13;
                IsEnabledMessage = i10 % 128;
                int i11 = i10 % 2;
                FinanceRadioListTileView financeRadioListTileView = this.IsEnabledMessageCompanion;
                if (i11 != 0) {
                    return FinanceRadioListTileView.ColorUtilsCompanion(financeRadioListTileView, radioListTileVO);
                }
                FinanceRadioListTileView.ColorUtilsCompanion(financeRadioListTileView, radioListTileVO);
                throw null;
            }
        });
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        FinanceRadioListTileView financeRadioListTileView = (FinanceRadioListTileView) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(financeRadioListTileView, "");
        String string = financeRadioListTileView.getResources().getString(iIntValue);
        Intrinsics.checkNotNullExpressionValue(string, "");
        int i4 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final String FlutterError(FinanceRadioListTileView financeRadioListTileView, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(financeRadioListTileView, "");
            String string = financeRadioListTileView.getResources().getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }
        Intrinsics.checkNotNullParameter(financeRadioListTileView, "");
        String string2 = financeRadioListTileView.getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        int i4 = 11 / 0;
        return string2;
    }

    private static final Unit ColorUtils(final FinanceRadioListTileView financeRadioListTileView, RadioListTileVO radioListTileVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i2 % 128;
        FinanceRadioListTileViewBinding financeRadioListTileViewBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(financeRadioListTileView, "");
            Context context = financeRadioListTileView.getContext();
            Intrinsics.checkNotNull(radioListTileVO);
            ContextCompat.getDrawable(context, radioListTileVO.getIconRes());
            ContextCompat.getColor(financeRadioListTileView.getContext(), R.color.IsEnabledMessage);
            FinanceRadioListTileViewBinding financeRadioListTileViewBinding2 = financeRadioListTileView.IsEnabledMessageCompanion;
            throw null;
        }
        Intrinsics.checkNotNullParameter(financeRadioListTileView, "");
        Context context2 = financeRadioListTileView.getContext();
        Intrinsics.checkNotNull(radioListTileVO);
        Drawable drawable = ContextCompat.getDrawable(context2, radioListTileVO.getIconRes());
        int color = ContextCompat.getColor(financeRadioListTileView.getContext(), R.color.IsEnabledMessage);
        FinanceRadioListTileViewBinding financeRadioListTileViewBinding3 = financeRadioListTileView.IsEnabledMessageCompanion;
        if (financeRadioListTileViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            financeRadioListTileViewBinding = financeRadioListTileViewBinding3;
        }
        financeRadioListTileViewBinding.IsEnabledMessage.setImageDrawable(drawable);
        financeRadioListTileViewBinding.IsEnabledMessage.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        financeRadioListTileViewBinding.ColorUtils.setText(radioListTileVO.getHeading(new Function1() { // from class: br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessage + 79;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                String str = (String) FinanceRadioListTileView.ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 922578192, -922578191, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessageCompanion, Integer.valueOf(((Integer) obj).intValue())}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
                int i6 = IsEnabledMessage + 61;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return str;
            }
        }));
        financeRadioListTileViewBinding.ColorUtilsCompanion.setText(radioListTileVO.getDescription(new Function1() { // from class: br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 27;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                String strColorUtilsCompanion = FinanceRadioListTileView.ColorUtilsCompanion(this.IsEnabledMessageCompanion, ((Integer) obj).intValue());
                int i6 = FlutterError + 51;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 5 / 0;
                }
                return strColorUtilsCompanion;
            }
        }));
        Unit unit = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    public final void setCurrentState(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        this.currentState = state;
        ColorUtils();
        int i4 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtils() {
        int i = 2 % 2;
        removeAllViews();
        int i2 = WhenMappings.$EnumSwitchMapping$0[getCurrentState().ordinal()];
        FinanceRadioListTileViewSkeletonBinding financeRadioListTileViewSkeletonBinding = null;
        FinanceRadioListTileViewBinding financeRadioListTileViewBinding = null;
        if (i2 == 1) {
            this.FlutterError = FinanceRadioListTileViewSkeletonBinding.ColorUtils(IsEnabledMessageCompanion(), this);
            IsEnabledMessage();
            FinanceRadioListTileViewSkeletonBinding financeRadioListTileViewSkeletonBinding2 = this.FlutterError;
            if (financeRadioListTileViewSkeletonBinding2 == null) {
                int i3 = IsEnabledMessage + 29;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                financeRadioListTileViewSkeletonBinding = financeRadioListTileViewSkeletonBinding2;
            }
            setCurrentView(financeRadioListTileViewSkeletonBinding.IsEnabledMessageCompanion());
            return;
        }
        if (i2 != 2) {
            int i4 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                ViewExtentionKt.IsEnabledMessageCompanion(this);
                return;
            } else {
                ViewExtentionKt.IsEnabledMessageCompanion(this);
                financeRadioListTileViewSkeletonBinding.hashCode();
                throw null;
            }
        }
        this.IsEnabledMessageCompanion = FinanceRadioListTileViewBinding.IsEnabledMessageCompanion(IsEnabledMessageCompanion(), this);
        IsEnabledMessage();
        FinanceRadioListTileViewBinding financeRadioListTileViewBinding2 = this.IsEnabledMessageCompanion;
        if (financeRadioListTileViewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            financeRadioListTileViewBinding = financeRadioListTileViewBinding2;
        }
        setCurrentView(financeRadioListTileViewBinding.ColorUtils());
    }

    private final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            setListTileVO(this.listTileVO);
        } else {
            setListTileVO(this.listTileVO);
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(StateComponent.State p0, boolean p1, Function0<Unit> p2) {
        int i = 2 % 2;
        if (getCurrentState() == p0) {
            int i2 = IsEnabledMessage + 39;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (this.IsEnabledMessageCompanion != null && p1) {
                p2.invoke();
            }
        }
        int i4 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FinanceRadioListTileView financeRadioListTileView = (FinanceRadioListTileView) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Object[] objArr2 = new Object[2];
        if (i3 == 0) {
            objArr2[0] = financeRadioListTileView;
            objArr2[1] = numValueOf;
            return (String) ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1014376249, 1014376249, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), objArr2, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
        }
        objArr2[0] = financeRadioListTileView;
        objArr2[1] = numValueOf;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setCurrentView(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        this.currentView = view;
        int i4 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final RadioListTileVO getListTileVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RadioListTileVO radioListTileVO = this.listTileVO;
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return radioListTileVO;
    }

    public final StateComponent.State getCurrentState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StateComponent.State state = this.currentState;
        int i5 = i3 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    private static final String IsEnabledMessage(FinanceRadioListTileView financeRadioListTileView, int i) {
        return (String) ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1014376249, 1014376249, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{financeRadioListTileView, Integer.valueOf(i)}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceRadioListTileView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceRadioListTileView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinanceRadioListTileView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ String ColorUtils(FinanceRadioListTileView financeRadioListTileView, int i) {
        return (String) ColorUtilsCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 922578192, -922578191, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{financeRadioListTileView, Integer.valueOf(i)}, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ LayoutInflater FlutterError(Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LayoutInflater layoutInflaterColorUtils = ColorUtils(context);
        int i4 = IsEnabledMessage + 45;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return layoutInflaterColorUtils;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[StateComponent.State.values().length];
            try {
                iArr[StateComponent.State.WakelockPlusApi.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateComponent.State.ColorUtilsCompanion.ordinal()] = 2;
                int i = IsEnabledMessageCompanion + 95;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = ColorUtils + 85;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public static /* synthetic */ String ColorUtilsCompanion(FinanceRadioListTileView financeRadioListTileView, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String strFlutterError = FlutterError(financeRadioListTileView, i);
        if (i4 != 0) {
            int i5 = 58 / 0;
        }
        int i6 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return strFlutterError;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(FinanceRadioListTileView financeRadioListTileView, RadioListTileVO radioListTileVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(financeRadioListTileView, radioListTileVO);
        if (i3 != 0) {
            int i4 = 87 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitColorUtils;
    }
}
