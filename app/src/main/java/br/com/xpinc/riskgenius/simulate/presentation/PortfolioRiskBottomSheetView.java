package br.com.xpinc.riskgenius.simulate.presentation;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.CompoundButton;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.view.MutableLiveData;
import br.com.topaz.g0.f;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import br.com.xpinc.riskgenius.core.databind.BindingAdapter;
import br.com.xpinc.riskgenius.riskgenius.R;
import br.com.xpinc.riskgenius.riskgenius.databinding.PortfolioRiskBottomSheetBinding;
import br.com.xpinc.riskgenius.simulate.domain.model.CardRiskContent;
import br.com.xpinc.riskgenius.simulate.domain.model.SimulateTextContent;
import br.com.xpinc.riskgenius.simulate.presentation.SimulateBottomSheetState;
import br.com.xpinc.soma.riskgenius.SomaCardRisk;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.xpinc.soma.bottomnavigation.SomaBottomSheet;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import com.xpinc.soma.view.StateComponent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.androidx.viewmodel.ext.android.ViewModelStoreOwnerExtKt;
import org.koin.core.Koin;
import org.koin.core.KoinComponent;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0001TB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0010J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0010J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0010J\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J!\u0010\u0012\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0006\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u0012\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u0010J\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u0010J\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u0010J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u0010J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u0010J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u0010J\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u0010J\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u0010J\u0017\u0010(\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010)R\u0016\u0010+\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010*R\u0014\u0010-\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b(\u0010,R\u0014\u0010.\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u0010,R\u0016\u0010\u0012\u001a\u00020/8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b0\u00101R0\u00103\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\f\u0018\u0001028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R0\u00109\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\f\u0018\u0001028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b9\u00104\u001a\u0004\b:\u00106\"\u0004\b;\u00108R*\u0010=\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010<8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR(\u0010(\u001a\u0004\u0018\u00010J2\b\u0010\u0004\u001a\u0004\u0018\u00010J8\u0007@BX\u0087\u000e¢\u0006\f\n\u0004\b.\u0010K\u001a\u0004\b.\u0010LR\u001b\u00100\u001a\u00020M8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b+\u0010N\u001a\u0004\b0\u0010OR\u001b\u0010\u0016\u001a\u00020P8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010N\u001a\u0004\bQ\u0010RR\u0014\u0010S\u001a\u00020M8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010O"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/presentation/PortfolioRiskBottomSheetView;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheet;", "Lorg/koin/core/KoinComponent;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "onMeasure", "(II)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "ColorUtilsCompanion", "WakelockPlusApiCompanioncodec2", "_CREATION", "_BOUNDARY", "Messages_gKt", "ICustomTabsService", "ICustomTabsCallbackDefault", "ICustomTabsCallbackStub", "ICustomTabsCallbackStubProxy", "ICustomTabsCallback", "ICustomTabsCallback_Parcel", "Lcom/xpinc/soma/dialog/SomaDialog;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;", "(Lcom/xpinc/soma/dialog/SomaDialog;Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;)V", "WakelockPlusApi", "ICustomTabsServiceDefault", "WakelockPlusApiCodec", "ICustomTabsService_Parcel", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "CoroutineDebuggingKt", "IsEnabledMessage", "(I)V", "Landroid/util/AttributeSet;", "FlutterError", "I", "IsEnabledMessageCompanion", "ColorUtils", "", "WakelockPlusApiCompanion", "Z", "Lkotlin/Function1;", "canOperateListener", "Lkotlin/jvm/functions/Function1;", "getCanOperateListener", "()Lkotlin/jvm/functions/Function1;", "setCanOperateListener", "(Lkotlin/jvm/functions/Function1;)V", "hasStatusOkListener", "getHasStatusOkListener", "setHasStatusOkListener", "Lkotlin/Function0;", "expandingListener", "Lkotlin/jvm/functions/Function0;", "getExpandingListener", "()Lkotlin/jvm/functions/Function0;", "setExpandingListener", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "bottomSheetCallBack", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "getBottomSheetCallBack", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "setBottomSheetCallBack", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;)V", "Lbr/com/xpinc/riskgenius/riskgenius/databinding/PortfolioRiskBottomSheetBinding;", "Lbr/com/xpinc/riskgenius/riskgenius/databinding/PortfolioRiskBottomSheetBinding;", "()Lbr/com/xpinc/riskgenius/riskgenius/databinding/PortfolioRiskBottomSheetBinding;", "Landroidx/fragment/app/FragmentActivity;", "Lkotlin/Lazy;", "()Landroidx/fragment/app/FragmentActivity;", "Lbr/com/xpinc/riskgenius/simulate/presentation/PortfolioRiskViewModel;", "ToggleMessage", "()Lbr/com/xpinc/riskgenius/simulate/presentation/PortfolioRiskViewModel;", "ToggleMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioRiskBottomSheetView extends SomaBottomSheet implements KoinComponent {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private PortfolioRiskBottomSheetBinding IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AttributeSet FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;
    private final Lazy Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;
    private BottomSheetBehavior.BottomSheetCallback bottomSheetCallBack;
    private Function1<? super Boolean, Unit> canOperateListener;
    private Function0<Unit> expandingListener;
    private Function1<? super Boolean, Unit> hasStatusOkListener;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        SomaCardRisk somaCardRisk;
        NestedScrollView nestedScrollView;
        int i7 = ~i6;
        int i8 = ~i5;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i4);
        int i11 = i9 | i10 | (~(i8 | i4));
        int i12 = i10 | i5;
        int i13 = ~i4;
        int i14 = (~(i5 | i13 | i6)) | (~(i7 | i13 | i8)) | (~(i8 | i6 | i4));
        int i15 = i6 + i4 + i + ((-1329026341) * i2) + ((-1277752516) * i3);
        int i16 = i15 * i15;
        int i17 = ((1212708917 * i6) - 1912602624) + ((-659060787) * i4) + ((-1871769704) * i11) + (i12 * 935884852) + (935884852 * i14) + (276824064 * i) + (494927872 * i2) + (1577058304 * i3) + ((-1783103488) * i16);
        int i18 = (i6 * 595972471) + 129777640 + (i4 * 595971967) + (i11 * (-504)) + (i12 * 252) + (i14 * 252) + (i * 595972219) + (i2 * (-1341978823)) + (i3 * 731850196) + (i16 * 1869086720);
        switch (i17 + (i18 * i18 * (-846725120))) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return ToggleMessage(objArr);
            case 6:
                PortfolioRiskBottomSheetView portfolioRiskBottomSheetView = (PortfolioRiskBottomSheetView) objArr[0];
                int i19 = 2 % 2;
                PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = portfolioRiskBottomSheetView.IsEnabledMessage;
                if (portfolioRiskBottomSheetBinding != null && (nestedScrollView = portfolioRiskBottomSheetBinding.ColorUtilsCompanion) != null) {
                    nestedScrollView.scrollTo(0, 0);
                    int i20 = ToggleMessage + 121;
                    ToggleMessageCompanion = i20 % 128;
                    int i21 = i20 % 2;
                }
                PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding2 = portfolioRiskBottomSheetView.IsEnabledMessage;
                if (portfolioRiskBottomSheetBinding2 == null || (somaCardRisk = portfolioRiskBottomSheetBinding2.IsEnabledMessage) == null) {
                    return null;
                }
                somaCardRisk.setTitleGravity(17);
                int i22 = ToggleMessage + 107;
                ToggleMessageCompanion = i22 % 128;
                int i23 = i22 % 2;
                return null;
            case 7:
                return Messages_gKt(objArr);
            case 8:
                return ToggleMessageCompanion(objArr);
            case 9:
                final PortfolioRiskBottomSheetView portfolioRiskBottomSheetView2 = (PortfolioRiskBottomSheetView) objArr[0];
                int i24 = 2 % 2;
                portfolioRiskBottomSheetView2.ToggleMessage().FlutterError().observe(portfolioRiskBottomSheetView2.ToggleMessageCompanion(), new SafeObserver(new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda9
                    private static int ColorUtilsCompanion = 0;
                    private static int FlutterError = 1;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i25 = 2 % 2;
                        int i26 = FlutterError + 55;
                        ColorUtilsCompanion = i26 % 128;
                        int i27 = i26 % 2;
                        PortfolioRiskBottomSheetView portfolioRiskBottomSheetView3 = this.IsEnabledMessage;
                        SimulateBottomSheetState simulateBottomSheetState = (SimulateBottomSheetState) obj;
                        if (i27 == 0) {
                            return PortfolioRiskBottomSheetView.ColorUtils(portfolioRiskBottomSheetView3, simulateBottomSheetState);
                        }
                        PortfolioRiskBottomSheetView.ColorUtils(portfolioRiskBottomSheetView3, simulateBottomSheetState);
                        throw null;
                    }
                }));
                int i25 = ToggleMessageCompanion + 71;
                ToggleMessage = i25 % 128;
                int i26 = i25 % 2;
                return null;
            case 10:
                return WakelockPlusApi(objArr);
            default:
                return FlutterError(objArr);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PortfolioRiskBottomSheetView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = ToggleMessageCompanion + 27;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 % 4;
            } else {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i7 = ToggleMessageCompanion + 51;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            i = R.attr.FlutterError;
            int i9 = ToggleMessageCompanion + 111;
            ToggleMessage = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
        }
        this(context, attributeSet, i, (i3 & 8) != 0 ? R.style.FlutterError : i2);
    }

    public static final /* synthetic */ PortfolioRiskViewModel FlutterError(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 21;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return portfolioRiskBottomSheetView.ToggleMessage();
        }
        portfolioRiskBottomSheetView.ToggleMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void FlutterError(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 125;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        portfolioRiskBottomSheetView.IsEnabledMessage(i);
        if (i4 != 0) {
            throw null;
        }
        int i5 = ToggleMessage + 29;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        portfolioRiskBottomSheetView.CoroutineDebuggingKt();
        if (i3 == 0) {
            int i4 = 32 / 0;
        }
        int i5 = ToggleMessage + 115;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        PortfolioRiskBottomSheetView portfolioRiskBottomSheetView = (PortfolioRiskBottomSheetView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{portfolioRiskBottomSheetView}, 916480165, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -916480159);
        int i4 = ToggleMessage + 109;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return null;
    }

    @Override // org.koin.core.KoinComponent
    public final Koin FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Koin koinIsEnabledMessageCompanion = KoinComponent.DefaultImpls.IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 83;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return koinIsEnabledMessageCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PortfolioRiskBottomSheetView(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = attributeSet;
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = i2;
        this.ColorUtilsCompanion = true;
        this.bottomSheetCallBack = new BottomSheetBehavior.BottomSheetCallback() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$bottomSheetCallBack$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onStateChanged(android.view.View r11, int r12) {
                /*
                    r10 = this;
                    r0 = 2
                    int r1 = r0 % r0
                    int r1 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$bottomSheetCallBack$1.IsEnabledMessage
                    int r1 = r1 + 107
                    int r2 = r1 % 128
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$bottomSheetCallBack$1.ColorUtilsCompanion = r2
                    int r1 = r1 % r0
                    r2 = 1
                    java.lang.String r3 = ""
                    if (r1 != 0) goto L17
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
                    if (r12 == 0) goto L6b
                    goto L1c
                L17:
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
                    if (r12 == r2) goto L6b
                L1c:
                    int r11 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$bottomSheetCallBack$1.IsEnabledMessage
                    int r1 = r11 + 111
                    int r3 = r1 % 128
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$bottomSheetCallBack$1.ColorUtilsCompanion = r3
                    int r1 = r1 % r0
                    r1 = 3
                    if (r12 == r1) goto L5c
                    int r11 = r11 + 51
                    int r1 = r11 % 128
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$bottomSheetCallBack$1.ColorUtilsCompanion = r1
                    int r11 = r11 % r0
                    r11 = 4
                    if (r12 != r11) goto L70
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView r11 = r10.ColorUtils
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel r11 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.FlutterError(r11)
                    r11.WakelockPlusApiCompanion()
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView r11 = r10.ColorUtils
                    java.lang.Object[] r6 = new java.lang.Object[r2]
                    r12 = 0
                    r6[r12] = r11
                    int r8 = br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion()
                    int r3 = br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion()
                    int r4 = br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion()
                    int r5 = br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion()
                    r9 = 1654547068(0x629e627c, float:1.460841E21)
                    r7 = -1654547058(0xffffffff9d619d8e, float:-2.9859956E-21)
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.IsEnabledMessageCompanion(r3, r4, r5, r6, r7, r8, r9)
                    return
                L5c:
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView r11 = r10.ColorUtils
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel r11 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.FlutterError(r11)
                    r11.WakelockPlusApiCompanionExternalSyntheticLambda0()
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView r11 = r10.ColorUtils
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.IsEnabledMessageCompanion(r11)
                    return
                L6b:
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView r11 = r10.ColorUtils
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.FlutterError(r11, r12)
                L70:
                    int r11 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$bottomSheetCallBack$1.IsEnabledMessage
                    int r11 = r11 + 45
                    int r12 = r11 % 128
                    br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$bottomSheetCallBack$1.ColorUtilsCompanion = r12
                    int r11 = r11 % r0
                    if (r11 == 0) goto L7c
                    return
                L7c:
                    r11 = 0
                    throw r11
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$bottomSheetCallBack$1.onStateChanged(android.view.View, int):void");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View p0, float p1) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 17;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                int i6 = IsEnabledMessage + 53;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    throw null;
                }
            }
        };
        this.WakelockPlusApiCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 109;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    PortfolioRiskBottomSheetView.IsEnabledMessage(context);
                    throw null;
                }
                FragmentActivity fragmentActivityIsEnabledMessage = PortfolioRiskBottomSheetView.IsEnabledMessage(context);
                int i5 = ColorUtils + 31;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return fragmentActivityIsEnabledMessage;
            }
        });
        final FragmentActivity fragmentActivity = (FragmentActivity) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, 1632634141, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1632634140);
        this.Messages_gKt = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PortfolioRiskViewModel>() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$special$$inlined$viewModel$default$1
            private static int $ColorUtils = 1;
            private static int $IsEnabledMessage;
            final /* synthetic */ Qualifier $IsEnabledMessageCompanion = null;
            final /* synthetic */ Function0 $FlutterError = null;

            /* JADX WARN: Type inference failed for: r1v7, types: [androidx.lifecycle.ViewModel, br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel] */
            public final PortfolioRiskViewModel ColorUtils() {
                int i3 = 2 % 2;
                int i4 = $ColorUtils + 87;
                $IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    ViewModelStoreOwnerExtKt.ColorUtils(fragmentActivity, Reflection.getOrCreateKotlinClass(PortfolioRiskViewModel.class), this.$IsEnabledMessageCompanion, this.$FlutterError);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ?? ColorUtils = ViewModelStoreOwnerExtKt.ColorUtils(fragmentActivity, Reflection.getOrCreateKotlinClass(PortfolioRiskViewModel.class), this.$IsEnabledMessageCompanion, this.$FlutterError);
                int i5 = $ColorUtils + 1;
                $IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return ColorUtils;
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.ViewModel, br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ PortfolioRiskViewModel invoke() {
                int i3 = 2 % 2;
                int i4 = $IsEnabledMessage + 27;
                $ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return ColorUtils();
                }
                ColorUtils();
                throw null;
            }

            {
                super(0);
            }
        });
        WakelockPlusApiCompanioncodec2();
        IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, -1552849674, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1552849678);
        ArtificialStackFrames();
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PortfolioRiskBottomSheetView portfolioRiskBottomSheetView = (PortfolioRiskBottomSheetView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (FragmentActivity) portfolioRiskBottomSheetView.WakelockPlusApiCompanion.getValue();
        }
        int i3 = 13 / 0;
        return (FragmentActivity) portfolioRiskBottomSheetView.WakelockPlusApiCompanion.getValue();
    }

    private static final FragmentActivity FlutterError(Context context) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(context, "");
            boolean z = context instanceof FragmentActivity;
            throw null;
        }
        Intrinsics.checkNotNullParameter(context, "");
        if (context instanceof FragmentActivity) {
            int i3 = ToggleMessage + 45;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return (FragmentActivity) context;
            }
            int i4 = 93 / 0;
            return (FragmentActivity) context;
        }
        Context baseContext = ((ContextThemeWrapper) context).getBaseContext();
        Intrinsics.checkNotNull(baseContext, "");
        FragmentActivity fragmentActivity = (FragmentActivity) baseContext;
        int i5 = ToggleMessage + 85;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return fragmentActivity;
        }
        int i6 = 2 / 3;
        return fragmentActivity;
    }

    private final PortfolioRiskViewModel ToggleMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (PortfolioRiskViewModel) this.Messages_gKt.getValue();
        }
        int i3 = 69 / 0;
        return (PortfolioRiskViewModel) this.Messages_gKt.getValue();
    }

    private final FragmentActivity ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FragmentActivity fragmentActivity = (FragmentActivity) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, 1632634141, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1632634140);
        int i4 = ToggleMessageCompanion + 9;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
        return fragmentActivity;
    }

    @Override // com.xpinc.soma.bottomnavigation.SomaBottomSheet, android.widget.LinearLayout, android.view.View
    public final void onMeasure(int p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onMeasure(p0, p1);
        IsEnabledMessage();
        int i4 = ToggleMessage + 99;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onAttachedToWindow();
        ToggleMessage().Messages_gKt();
        int i4 = ToggleMessage + 15;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x001f A[PHI: r1
      0x001f: PHI (r1v5 com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View>) = 
      (r1v4 com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View>)
      (r1v7 com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View>)
     binds: [B:23:0x001d, B:20:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void onDetachedFromWindow() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessageCompanion
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L19
            com.google.android.material.bottomsheet.BottomSheetBehavior r1 = r4.getBottomDrawerBehavior()
            r2 = 50
            int r2 = r2 / 0
            if (r1 == 0) goto L24
            goto L1f
        L19:
            com.google.android.material.bottomsheet.BottomSheetBehavior r1 = r4.getBottomDrawerBehavior()
            if (r1 == 0) goto L24
        L1f:
            com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback r2 = r4.bottomSheetCallBack
            r1.removeBottomSheetCallback(r2)
        L24:
            super.onDetachedFromWindow()
            r1 = 0
            r4.IsEnabledMessage = r1
            int r2 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessageCompanion
            int r2 = r2 + 103
            int r3 = r2 % 128
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessage = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L36
            return
        L36:
            r1.hashCode()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.onDetachedFromWindow():void");
    }

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage().WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (i3 == 0) {
            int i4 = 64 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0048 A[PHI: r2
      0x0048: PHI (r2v7 androidx.lifecycle.LifecycleOwner) = (r2v6 androidx.lifecycle.LifecycleOwner), (r2v10 androidx.lifecycle.LifecycleOwner) binds: [B:29:0x0046, B:26:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void WakelockPlusApiCompanioncodec2() {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.WakelockPlusApiCompanioncodec2():void");
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        SomaDialog somaDialog;
        SomaDialog somaDialog2;
        SomaDialog somaDialog3;
        PortfolioRiskBottomSheetView portfolioRiskBottomSheetView = (PortfolioRiskBottomSheetView) objArr[0];
        int i = 2 % 2;
        TypedArray typedArrayObtainStyledAttributes = portfolioRiskBottomSheetView.getContext().getTheme().obtainStyledAttributes(portfolioRiskBottomSheetView.FlutterError, R.styleable.MediaMetadataCompat1, portfolioRiskBottomSheetView.IsEnabledMessageCompanion, portfolioRiskBottomSheetView.ColorUtils);
        int i2 = R.styleable.RatingCompatApi19Impl;
        Context context = portfolioRiskBottomSheetView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        int color = typedArrayObtainStyledAttributes.getColor(i2, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtils));
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = portfolioRiskBottomSheetView.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding != null && (somaDialog3 = portfolioRiskBottomSheetBinding.IsEnabledMessageCompanion) != null) {
            somaDialog3.setInfoIconColor(color);
            int i3 = ToggleMessage + 53;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        int i5 = R.styleable.MediaDescriptionCompatApi21Impl;
        Context context2 = portfolioRiskBottomSheetView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        int color2 = typedArrayObtainStyledAttributes.getColor(i5, ContextExtensionKt.IsEnabledMessageCompanion(context2, R.attr.ColorUtilsCompanion));
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding2 = portfolioRiskBottomSheetView.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding2 != null && (somaDialog2 = portfolioRiskBottomSheetBinding2.ColorUtils) != null) {
            somaDialog2.setInfoIconColor(color2);
            int i6 = ToggleMessageCompanion + 1;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        int i8 = R.styleable.RatingCompat;
        Context context3 = portfolioRiskBottomSheetView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "");
        int color3 = typedArrayObtainStyledAttributes.getColor(i8, ContextExtensionKt.IsEnabledMessageCompanion(context3, R.attr.IsEnabledMessage));
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding3 = portfolioRiskBottomSheetView.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding3 != null && (somaDialog = portfolioRiskBottomSheetBinding3.FlutterError) != null) {
            somaDialog.setInfoIconColor(color3);
        }
        typedArrayObtainStyledAttributes.recycle();
        return null;
    }

    private final void _BOUNDARY() {
        SomaCardRisk somaCardRisk;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = this.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding != null && (somaCardRisk = portfolioRiskBottomSheetBinding.IsEnabledMessage) != null) {
            int i4 = ToggleMessageCompanion + 13;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            somaCardRisk.setCurrentState(StateComponent.State.ColorUtilsCompanion);
            somaCardRisk.FlutterError(false);
            somaCardRisk.setTitleGravity(17);
            somaCardRisk.setBeforeLabel(somaCardRisk.getContext().getString(R.string.FlutterError));
            somaCardRisk.setAfterLabel(somaCardRisk.getContext().getString(R.string.IsEnabledMessageCompanion));
            somaCardRisk.setPolicyLimitLabel(somaCardRisk.getContext().getString(R.string.ColorUtilsCompanion));
            somaCardRisk.setProfileLimitLabel(somaCardRisk.getContext().getString(R.string.WakelockPlusApi));
        }
        int i6 = ToggleMessage + 73;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PortfolioRiskBottomSheetView portfolioRiskBottomSheetView = (PortfolioRiskBottomSheetView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = portfolioRiskBottomSheetView.IsEnabledMessage;
            throw null;
        }
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding2 = portfolioRiskBottomSheetView.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding2 != null) {
            SomaDialog somaDialog = portfolioRiskBottomSheetBinding2.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaDialog, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaDialog);
            SomaDialog somaDialog2 = portfolioRiskBottomSheetBinding2.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaDialog2, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaDialog2);
            SomaDialog somaDialog3 = portfolioRiskBottomSheetBinding2.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaDialog3, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaDialog3);
        }
        int i3 = ToggleMessageCompanion + 7;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private final void ICustomTabsService() {
        int i = 2 % 2;
        ToggleMessage().ToggleMessageCompanion().observe(ToggleMessageCompanion(), new SafeObserver(new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 47;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                PortfolioRiskBottomSheetView portfolioRiskBottomSheetView = this.ColorUtils;
                Boolean bool = (Boolean) obj;
                if (i4 != 0) {
                    return PortfolioRiskBottomSheetView.IsEnabledMessageCompanion(portfolioRiskBottomSheetView, bool);
                }
                Unit unitIsEnabledMessageCompanion = PortfolioRiskBottomSheetView.IsEnabledMessageCompanion(portfolioRiskBottomSheetView, bool);
                int i5 = 90 / 0;
                return unitIsEnabledMessageCompanion;
            }
        }));
        int i2 = ToggleMessage + 25;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 39 / 0;
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        PortfolioRiskBottomSheetView portfolioRiskBottomSheetView = (PortfolioRiskBottomSheetView) objArr[0];
        Boolean bool = (Boolean) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(portfolioRiskBottomSheetView, "");
        Function1<? super Boolean, Unit> function1 = portfolioRiskBottomSheetView.hasStatusOkListener;
        if (function1 != null) {
            int i2 = ToggleMessage + 61;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNull(bool);
            function1.invoke(bool);
            int i4 = ToggleMessage + 97;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i6 = ToggleMessageCompanion + 77;
        ToggleMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 36 / 0;
        }
        return unit;
    }

    private static final void WakelockPlusApi(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskBottomSheetView, "");
            portfolioRiskBottomSheetView.IsEnabledMessageCompanion();
        } else {
            Intrinsics.checkNotNullParameter(portfolioRiskBottomSheetView, "");
            portfolioRiskBottomSheetView.IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(final PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, SimulateBottomSheetState simulateBottomSheetState) {
        SomaCheckBox somaCheckBox;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(portfolioRiskBottomSheetView, "");
        Object obj = null;
        if (Intrinsics.areEqual(simulateBottomSheetState, SimulateBottomSheetState.Expanded.INSTANCE)) {
            portfolioRiskBottomSheetView.postDelayed(new Runnable() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 89;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    PortfolioRiskBottomSheetView.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                    int i5 = IsEnabledMessage + 83;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                }
            }, 500L);
            Function0<Unit> function0 = portfolioRiskBottomSheetView.expandingListener;
            if (function0 != null) {
                int i2 = ToggleMessageCompanion + 89;
                ToggleMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    function0.invoke();
                    throw null;
                }
                function0.invoke();
            }
        } else if (Intrinsics.areEqual(simulateBottomSheetState, SimulateBottomSheetState.Collapsed.INSTANCE)) {
            int i3 = ToggleMessage + 25;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                portfolioRiskBottomSheetView.IsEnabledMessage();
                obj.hashCode();
                throw null;
            }
            portfolioRiskBottomSheetView.IsEnabledMessage();
        } else if (Intrinsics.areEqual(simulateBottomSheetState, SimulateBottomSheetState.Loading.INSTANCE)) {
            int i4 = ToggleMessageCompanion + 9;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{portfolioRiskBottomSheetView}, 1664217518, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1664217510);
            portfolioRiskBottomSheetView.ICustomTabsService_Parcel();
        } else if (Intrinsics.areEqual(simulateBottomSheetState, SimulateBottomSheetState.TermRequired.INSTANCE)) {
            Function1<? super Boolean, Unit> function1 = portfolioRiskBottomSheetView.canOperateListener;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        } else if (Intrinsics.areEqual(simulateBottomSheetState, SimulateBottomSheetState.TermNotRequired.INSTANCE)) {
            int i6 = ToggleMessageCompanion + 123;
            ToggleMessage = i6 % 128;
            if (i6 % 2 != 0) {
                PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = portfolioRiskBottomSheetView.IsEnabledMessage;
                obj.hashCode();
                throw null;
            }
            PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding2 = portfolioRiskBottomSheetView.IsEnabledMessage;
            if (portfolioRiskBottomSheetBinding2 != null && (somaCheckBox = portfolioRiskBottomSheetBinding2.ToggleMessage) != null) {
                ViewExtentionKt.IsEnabledMessageCompanion(somaCheckBox);
                int i7 = ToggleMessageCompanion + 53;
                ToggleMessage = i7 % 128;
                int i8 = i7 % 2;
            }
            Function1<? super Boolean, Unit> function12 = portfolioRiskBottomSheetView.canOperateListener;
            if (function12 != null) {
                function12.invoke(Boolean.TRUE);
            }
        } else if (!(!Intrinsics.areEqual(simulateBottomSheetState, SimulateBottomSheetState.SessionExpired.INSTANCE))) {
            int i9 = ToggleMessageCompanion + 41;
            ToggleMessage = i9 % 128;
            if (i9 % 2 != 0) {
                portfolioRiskBottomSheetView.WakelockPlusApiCodec();
                int i10 = 72 / 0;
            } else {
                portfolioRiskBottomSheetView.WakelockPlusApiCodec();
            }
        } else {
            portfolioRiskBottomSheetView.WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
        portfolioRiskBottomSheetView.IsEnabledMessage();
        return Unit.INSTANCE;
    }

    private final void ICustomTabsCallbackStub() {
        int i = 2 % 2;
        ((MutableLiveData) PortfolioRiskViewModel.ColorUtils(2067751595, new Object[]{ToggleMessage()}, -2067751588, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils())).observe(ToggleMessageCompanion(), new SafeObserver(new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = PortfolioRiskBottomSheetView.FlutterError(this.ColorUtilsCompanion, (CardRiskContent) obj);
                int i5 = IsEnabledMessageCompanion + 1;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ToggleMessage + 79;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtilsCompanion(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, CardRiskContent cardRiskContent) {
        SomaCardRisk somaCardRisk;
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioRiskBottomSheetView, "");
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = portfolioRiskBottomSheetView.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding != null && (somaCardRisk = portfolioRiskBottomSheetBinding.IsEnabledMessage) != null) {
            BindingAdapter bindingAdapter = BindingAdapter.INSTANCE;
            Intrinsics.checkNotNull(cardRiskContent);
            BindingAdapter.ColorUtilsCompanion(somaCardRisk, cardRiskContent);
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessageCompanion + 9;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        ToggleMessage().ToggleMessage().observe(ToggleMessageCompanion(), new SafeObserver(new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                IsEnabledMessage = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    PortfolioRiskBottomSheetView.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (SimulateTextContent) obj);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = PortfolioRiskBottomSheetView.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (SimulateTextContent) obj);
                int i4 = ColorUtils + 63;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ToggleMessageCompanion + 125;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ToggleMessage(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, SimulateTextContent simulateTextContent) {
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 81;
        ToggleMessageCompanion = i3 % 128;
        SomaDialog somaDialog = null;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskBottomSheetView, "");
            PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = portfolioRiskBottomSheetView.IsEnabledMessage;
            throw null;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskBottomSheetView, "");
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding2 = portfolioRiskBottomSheetView.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding2 != null) {
            somaDialog = portfolioRiskBottomSheetBinding2.IsEnabledMessageCompanion;
            i = ToggleMessage + 119;
            ToggleMessageCompanion = i % 128;
        } else {
            i = ToggleMessageCompanion + 117;
            ToggleMessage = i % 128;
        }
        int i4 = i % 2;
        Intrinsics.checkNotNull(simulateTextContent);
        IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{portfolioRiskBottomSheetView, somaDialog, simulateTextContent}, 1233410286, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1233410281);
        return Unit.INSTANCE;
    }

    private final void ICustomTabsCallback() {
        int i = 2 % 2;
        ((MutableLiveData) PortfolioRiskViewModel.ColorUtils(-1332070554, new Object[]{ToggleMessage()}, 1332070558, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils())).observe(ToggleMessageCompanion(), new SafeObserver(new PortfolioRiskBottomSheetView$$ExternalSyntheticLambda1(this)));
        int i2 = ToggleMessage + 103;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 30 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PortfolioRiskBottomSheetView portfolioRiskBottomSheetView = (PortfolioRiskBottomSheetView) objArr[0];
        SimulateTextContent simulateTextContent = (SimulateTextContent) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        ToggleMessage = i2 % 128;
        SomaDialog somaDialog = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskBottomSheetView, "");
            PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = portfolioRiskBottomSheetView.IsEnabledMessage;
            somaDialog.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskBottomSheetView, "");
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding2 = portfolioRiskBottomSheetView.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding2 != null) {
            somaDialog = portfolioRiskBottomSheetBinding2.ColorUtils;
            int i3 = ToggleMessage + 87;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 4 / 3;
            }
        }
        Intrinsics.checkNotNull(simulateTextContent);
        IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{portfolioRiskBottomSheetView, somaDialog, simulateTextContent}, 1233410286, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1233410281);
        return Unit.INSTANCE;
    }

    private final void ICustomTabsCallback_Parcel() {
        int i = 2 % 2;
        ToggleMessage().IsEnabledMessage().observe(ToggleMessageCompanion(), new SafeObserver(new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 3;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    PortfolioRiskBottomSheetView.ColorUtils(this.IsEnabledMessage, (SimulateTextContent) obj);
                    throw null;
                }
                Unit unitColorUtils = PortfolioRiskBottomSheetView.ColorUtils(this.IsEnabledMessage, (SimulateTextContent) obj);
                int i4 = ColorUtils + 5;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        }));
        int i2 = ToggleMessageCompanion + 33;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, SimulateTextContent simulateTextContent) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioRiskBottomSheetView, "");
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = portfolioRiskBottomSheetView.IsEnabledMessage;
        SomaDialog somaDialog = portfolioRiskBottomSheetBinding != null ? portfolioRiskBottomSheetBinding.FlutterError : null;
        Intrinsics.checkNotNull(simulateTextContent);
        IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{portfolioRiskBottomSheetView, somaDialog, simulateTextContent}, 1233410286, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1233410281);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 109;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        PortfolioRiskBottomSheetView portfolioRiskBottomSheetView = (PortfolioRiskBottomSheetView) objArr[0];
        SomaDialog somaDialog = (SomaDialog) objArr[1];
        SimulateTextContent simulateTextContent = (SimulateTextContent) objArr[2];
        int i = 2 % 2;
        if (Intrinsics.areEqual(simulateTextContent, SimulateTextContent.Empty.INSTANCE)) {
            int i2 = ToggleMessage + 17;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (somaDialog != null) {
                ViewExtentionKt.IsEnabledMessageCompanion(somaDialog);
                return null;
            }
        } else {
            if (!(simulateTextContent instanceof SimulateTextContent.Full)) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = ToggleMessageCompanion;
            int i5 = i4 + 37;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            if (somaDialog != null) {
                int i7 = i4 + 35;
                ToggleMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    Context context = portfolioRiskBottomSheetView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "");
                    somaDialog.setInfoIcon(ContextExtensionKt.IsEnabledMessageCompanion(context, ((SimulateTextContent.Full) simulateTextContent).getContent().getIcon()));
                    int i8 = 13 / 0;
                } else {
                    Context context2 = portfolioRiskBottomSheetView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "");
                    somaDialog.setInfoIcon(ContextExtensionKt.IsEnabledMessageCompanion(context2, ((SimulateTextContent.Full) simulateTextContent).getContent().getIcon()));
                }
            }
            if (somaDialog != null) {
                somaDialog.setTitle(((SimulateTextContent.Full) simulateTextContent).getContent().getTitle());
            }
            if (somaDialog != null) {
                int i9 = ToggleMessage + 23;
                ToggleMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    somaDialog.setMessage(((SimulateTextContent.Full) simulateTextContent).getContent().getContent());
                    throw null;
                }
                somaDialog.setMessage(((SimulateTextContent.Full) simulateTextContent).getContent().getContent());
            }
            if (somaDialog != null) {
                int i10 = ToggleMessageCompanion + 31;
                ToggleMessage = i10 % 128;
                int i11 = i10 % 2;
                ViewExtentionKt.FlutterError(somaDialog);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0021 A[PHI: r5
      0x0021: PHI (r5v4 br.com.xpinc.riskgenius.riskgenius.databinding.PortfolioRiskBottomSheetBinding) = 
      (r5v3 br.com.xpinc.riskgenius.riskgenius.databinding.PortfolioRiskBottomSheetBinding)
      (r5v11 br.com.xpinc.riskgenius.riskgenius.databinding.PortfolioRiskBottomSheetBinding)
     binds: [B:20:0x001f, B:17:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ToggleMessageCompanion(java.lang.Object[] r5) {
        /*
            java.lang.String r0 = ""
            r1 = 0
            r5 = r5[r1]
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView r5 = (br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView) r5
            r2 = 2
            int r3 = r2 % r2
            int r3 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessageCompanion
            int r3 = r3 + 105
            int r4 = r3 % 128
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessage = r4
            int r3 = r3 % r2
            if (r3 == 0) goto L1d
            br.com.xpinc.riskgenius.riskgenius.databinding.PortfolioRiskBottomSheetBinding r5 = r5.IsEnabledMessage
            r3 = 92
            int r3 = r3 / r1
            if (r5 == 0) goto L49
            goto L21
        L1d:
            br.com.xpinc.riskgenius.riskgenius.databinding.PortfolioRiskBottomSheetBinding r5 = r5.IsEnabledMessage
            if (r5 == 0) goto L49
        L21:
            com.xpinc.soma.dialog.SomaDialog r1 = r5.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.view.View r1 = (android.view.View) r1
            com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r1)
            com.xpinc.soma.dialog.SomaDialog r1 = r5.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.view.View r1 = (android.view.View) r1
            com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r1)
            com.xpinc.soma.dialog.SomaDialog r1 = r5.ColorUtils
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.view.View r1 = (android.view.View) r1
            com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r1)
            com.xpinc.soma.toggles.SomaCheckBox r5 = r5.ToggleMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            android.view.View r5 = (android.view.View) r5
            com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r5)
        L49:
            int r5 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessageCompanion
            int r5 = r5 + 49
            int r0 = r5 % 128
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessage = r0
            int r5 = r5 % r2
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessageCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final void ICustomTabsServiceDefault() {
        int i = 2 % 2;
        ((MutableLiveData) PortfolioRiskViewModel.ColorUtils(1489809222, new Object[]{ToggleMessage()}, -1489809213, f.ColorUtils(), f.ColorUtils(), f.ColorUtils(), f.ColorUtils())).observe(ToggleMessageCompanion(), new SafeObserver(new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = PortfolioRiskBottomSheetView.FlutterError(this.IsEnabledMessage, (String) obj);
                int i5 = IsEnabledMessageCompanion + 39;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }));
        int i2 = ToggleMessageCompanion + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0023 A[PHI: r1
      0x0023: PHI (r1v5 kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>) = 
      (r1v4 kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>)
      (r1v9 kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>)
     binds: [B:20:0x0021, B:17:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessage(br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView r3, boolean r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessageCompanion
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r1 = r3.canOperateListener
            r2 = 11
            int r2 = r2 / 0
            if (r1 == 0) goto L33
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r1 = r3.canOperateListener
            if (r1 == 0) goto L33
        L23:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)
            r1.invoke(r2)
            int r1 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessage
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessageCompanion = r2
            int r1 = r1 % r0
        L33:
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskViewModel r3 = r3.ToggleMessage()
            r3.IsEnabledMessage(r4)
            int r3 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessage
            int r3 = r3 + 87
            int r4 = r3 % 128
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessageCompanion = r4
            int r3 = r3 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.IsEnabledMessage(br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView, boolean):void");
    }

    private static final Unit ColorUtils(final PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, String str) {
        Function1<? super Boolean, Unit> function1;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(portfolioRiskBottomSheetView, "");
            portfolioRiskBottomSheetView.ToggleMessage().IsEnabledMessageCompanion();
            throw null;
        }
        Intrinsics.checkNotNullParameter(portfolioRiskBottomSheetView, "");
        if (portfolioRiskBottomSheetView.ToggleMessage().IsEnabledMessageCompanion() && (function1 = portfolioRiskBottomSheetView.canOperateListener) != null) {
            function1.invoke(Boolean.valueOf(portfolioRiskBottomSheetView.ToggleMessage().IsEnabledMessageCompanion()));
            int i3 = ToggleMessage + 73;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = portfolioRiskBottomSheetView.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding != null) {
            int i5 = ToggleMessage + 57;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            SomaCheckBox somaCheckBox = portfolioRiskBottomSheetBinding.ToggleMessage;
            if (somaCheckBox != null) {
                somaCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda4
                    private static int ColorUtils = 0;
                    private static int FlutterError = 1;

                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        int i7 = 2 % 2;
                        int i8 = FlutterError + 25;
                        ColorUtils = i8 % 128;
                        int i9 = i8 % 2;
                        PortfolioRiskBottomSheetView.ColorUtils(this.ColorUtilsCompanion, z);
                        int i10 = ColorUtils + 9;
                        FlutterError = i10 % 128;
                        if (i10 % 2 == 0) {
                            int i11 = 2 / 0;
                        }
                    }
                });
                somaCheckBox.setChecked(portfolioRiskBottomSheetView.ToggleMessage().IsEnabledMessageCompanion());
                somaCheckBox.setText(str);
                ViewExtentionKt.FlutterError(somaCheckBox);
            }
        }
        return Unit.INSTANCE;
    }

    private final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        String string = getContext().getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        String string2 = getContext().getString(R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        StringBuilder sb = new StringBuilder();
        sb.append(string);
        sb.append("://");
        sb.append(string2);
        Intent intentFlutterError = DeeplinkExtensionsKt.FlutterError(DeeplinkExtensionsKt.IsEnabledMessageCompanion(sb.toString()), (Function1<? super Intent, Unit>) new Function1() { // from class: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 9;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = PortfolioRiskBottomSheetView.ColorUtilsCompanion((Intent) obj);
                int i5 = FlutterError + 11;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        DeeplinkExtensionsKt.IsEnabledMessage(intentFlutterError, context);
        int i2 = ToggleMessage + 83;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(Intent intent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(intent, "");
        intent.setFlags(268468224);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 59;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ICustomTabsService_Parcel() {
        int i = 2 % 2;
        Function1<? super Boolean, Unit> function1 = this.canOperateListener;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = this.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding != null) {
            int i2 = ToggleMessageCompanion + 121;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            SomaCardRisk somaCardRisk = portfolioRiskBottomSheetBinding.IsEnabledMessage;
            if (somaCardRisk != null) {
                somaCardRisk.IsEnabledMessageCompanion(true);
            }
        }
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding2 = this.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding2 != null) {
            int i4 = ToggleMessageCompanion + 99;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            SomaCardRisk somaCardRisk2 = portfolioRiskBottomSheetBinding2.IsEnabledMessage;
            if (somaCardRisk2 != null) {
                somaCardRisk2.FlutterError(false);
                int i6 = ToggleMessageCompanion + 119;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
            }
        }
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = this.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding != null) {
            int i2 = ToggleMessageCompanion + 77;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            SomaCardRisk somaCardRisk = portfolioRiskBottomSheetBinding.IsEnabledMessage;
            if (somaCardRisk != null) {
                int i4 = ToggleMessageCompanion + 5;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                somaCardRisk.IsEnabledMessageCompanion(false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ArtificialStackFrames() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessage
            int r1 = r1 + 123
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L49
            br.com.xpinc.riskgenius.riskgenius.databinding.PortfolioRiskBottomSheetBinding r1 = r4.IsEnabledMessage
            if (r1 == 0) goto L3f
            androidx.core.widget.NestedScrollView r1 = r1.ColorUtilsCompanion
            if (r1 == 0) goto L3f
            int r2 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessageCompanion
            int r2 = r2 + 87
            int r3 = r2 % 128
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessage = r3
            int r2 = r2 % r0
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            if (r2 == 0) goto L2c
            r2 = 33
            int r2 = r2 / 0
            if (r1 == 0) goto L3f
            goto L2e
        L2c:
            if (r1 == 0) goto L3f
        L2e:
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda6 r2 = new br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView$$ExternalSyntheticLambda6
            r2.<init>()
            r1.addOnScrollChangedListener(r2)
            int r1 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessageCompanion
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessage = r2
            int r1 = r1 % r0
        L3f:
            int r1 = br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessageCompanion
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ToggleMessage = r2
            int r1 = r1 % r0
            return
        L49:
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView.ArtificialStackFrames():void");
    }

    private static final void WakelockPlusApiCompanion(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView) {
        boolean z;
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portfolioRiskBottomSheetView, "");
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = portfolioRiskBottomSheetView.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding != null) {
            int i4 = ToggleMessageCompanion + 7;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            if (portfolioRiskBottomSheetBinding.ColorUtilsCompanion.getScrollY() <= ((int) (portfolioRiskBottomSheetBinding.ColorUtilsCompanion.getMeasuredHeight() * 0.03f))) {
                int i6 = ToggleMessageCompanion + 83;
                ToggleMessage = i6 % 128;
                int i7 = i6 % 2;
                z = true;
            } else {
                z = false;
            }
            portfolioRiskBottomSheetView.ColorUtilsCompanion = z;
        }
    }

    private final void CoroutineDebuggingKt() {
        SomaCardRisk somaCardRisk;
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = this.IsEnabledMessage;
        if (portfolioRiskBottomSheetBinding != null && (somaCardRisk = portfolioRiskBottomSheetBinding.IsEnabledMessage) != null) {
            int i4 = ToggleMessageCompanion + 125;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            somaCardRisk.setTitleGravity(8388611);
            if (i5 != 0) {
                throw null;
            }
            int i6 = ToggleMessage + 9;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        int i8 = ToggleMessageCompanion + 7;
        ToggleMessage = i8 % 128;
        if (i8 % 2 != 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(int p0) {
        int i = 2 % 2;
        if (!this.ColorUtilsCompanion) {
            BottomSheetBehavior<View> bottomDrawerBehavior = getBottomDrawerBehavior();
            if (bottomDrawerBehavior != null) {
                bottomDrawerBehavior.setState(3);
                int i2 = ToggleMessage + 29;
                ToggleMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return;
            }
            return;
        }
        int i4 = ToggleMessageCompanion + 103;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        BottomSheetBehavior<View> bottomDrawerBehavior2 = getBottomDrawerBehavior();
        if (bottomDrawerBehavior2 != null) {
            int i6 = ToggleMessageCompanion + 35;
            ToggleMessage = i6 % 128;
            if (i6 % 2 == 0) {
                bottomDrawerBehavior2.setState(p0);
            } else {
                bottomDrawerBehavior2.setState(p0);
                int i7 = 57 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/presentation/PortfolioRiskBottomSheetView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PortfolioRiskBottomSheetView portfolioRiskBottomSheetView = (PortfolioRiskBottomSheetView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 27;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = portfolioRiskBottomSheetView.IsEnabledMessage;
        int i5 = i3 + 57;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return portfolioRiskBottomSheetBinding;
    }

    public final void setHasStatusOkListener(Function1<? super Boolean, Unit> function1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 99;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        this.hasStatusOkListener = function1;
        int i5 = i2 + 13;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setExpandingListener(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 57;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.expandingListener = function0;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 99;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCanOperateListener(Function1<? super Boolean, Unit> function1) {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 81;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.canOperateListener = function1;
        if (i4 == 0) {
            int i5 = 0 / 0;
        }
        int i6 = i2 + 35;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setBottomSheetCallBack(BottomSheetBehavior.BottomSheetCallback bottomSheetCallback) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bottomSheetCallback, "");
        this.bottomSheetCallBack = bottomSheetCallback;
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        int i5 = ToggleMessage + 71;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final Function1<Boolean, Unit> getHasStatusOkListener() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 121;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Function1 function1 = this.hasStatusOkListener;
        int i5 = i2 + 57;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return function1;
        }
        throw null;
    }

    public final Function0<Unit> getExpandingListener() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Function0<Unit> function0 = this.expandingListener;
        int i4 = i3 + 9;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return function0;
    }

    public final Function1<Boolean, Unit> getCanOperateListener() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 109;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Function1 function1 = this.canOperateListener;
        int i5 = i2 + 51;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return function1;
        }
        throw null;
    }

    public final BottomSheetBehavior.BottomSheetCallback getBottomSheetCallBack() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        BottomSheetBehavior.BottomSheetCallback bottomSheetCallback = this.bottomSheetCallBack;
        int i4 = i3 + 83;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bottomSheetCallback;
    }

    public final PortfolioRiskBottomSheetBinding ColorUtils() {
        return (PortfolioRiskBottomSheetBinding) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, -1590307019, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1590307021);
    }

    private static final Unit ColorUtilsCompanion(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, Boolean bool) {
        return (Unit) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{portfolioRiskBottomSheetView, bool}, 1298194885, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1298194878);
    }

    private final void ICustomTabsCallbackDefault() {
        IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, 1829408829, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1829408820);
    }

    private static final Unit FlutterError(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, SimulateTextContent simulateTextContent) {
        return (Unit) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{portfolioRiskBottomSheetView, simulateTextContent}, 440243195, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -440243195);
    }

    private final void _CREATION() {
        IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, -1552849674, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1552849678);
    }

    private final void ColorUtilsCompanion(SomaDialog p0, SimulateTextContent p1) {
        IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this, p0, p1}, 1233410286, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1233410281);
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, 916480165, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -916480159);
    }

    private final void WakelockPlusApi() {
        IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, 1664217518, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1664217510);
    }

    private final void Messages_gKt() {
        IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, 1744352984, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1744352981);
    }

    private final FragmentActivity WakelockPlusApiCompanion() {
        return (FragmentActivity) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, 1632634141, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1632634140);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PortfolioRiskBottomSheetView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PortfolioRiskBottomSheetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PortfolioRiskBottomSheetView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = WakelockPlusApi + 125;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit FlutterError(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(portfolioRiskBottomSheetView, str);
        if (i3 == 0) {
            int i4 = 7 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ Unit FlutterError(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, CardRiskContent cardRiskContent) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 81;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(portfolioRiskBottomSheetView, cardRiskContent);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(portfolioRiskBottomSheetView, cardRiskContent);
        int i3 = ToggleMessage + 37;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 125;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return (Unit) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{portfolioRiskBottomSheetView, bool}, 1298194885, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -1298194878);
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Intent intent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(intent);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(intent);
        int i3 = ToggleMessageCompanion + 105;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, SimulateTextContent simulateTextContent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(portfolioRiskBottomSheetView, simulateTextContent);
        int i4 = ToggleMessage + 17;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessage;
    }

    public static /* synthetic */ Unit ColorUtils(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, SimulateBottomSheetState simulateBottomSheetState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(portfolioRiskBottomSheetView, simulateBottomSheetState);
        int i4 = ToggleMessageCompanion + 35;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void ColorUtilsCompanion(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(portfolioRiskBottomSheetView);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApiCompanion(portfolioRiskBottomSheetView);
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
        int i5 = ToggleMessageCompanion + 107;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ FragmentActivity IsEnabledMessage(Context context) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError(context);
        }
        FlutterError(context);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, SimulateTextContent simulateTextContent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{portfolioRiskBottomSheetView, simulateTextContent}, 440243195, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), -440243195);
        int i4 = ToggleMessageCompanion + 49;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, SimulateTextContent simulateTextContent) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(portfolioRiskBottomSheetView, simulateTextContent);
        int i4 = ToggleMessageCompanion + 1;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ void ColorUtils(PortfolioRiskBottomSheetView portfolioRiskBottomSheetView, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(portfolioRiskBottomSheetView, z);
        if (i3 != 0) {
            throw null;
        }
    }
}
