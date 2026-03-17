package br.com.xpinc.finance.financecomponents.bottomsheet.selectaccount;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.finance.financecomponents.bottomsheet.R;
import br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetSelectAccountBinding;
import br.com.xpinc.finance.financecomponents.bottomsheet.selectaccount.model.AccountVO;
import br.com.xpinc.finance.financecomponents.bottomsheet.selectaccount.model.SelectAccountBottomSheetContentVO;
import br.com.xpinc.finance.financecomponents.components.radio.FinanceRadioListTileView;
import br.com.xpinc.finance.financecomponents.components.radio.model.RadioListTileVO;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.view.StateComponent;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 -2\u00020\u0001:\u0001-J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0016\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u0016\u0010\u001aJ\u001f\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0016\u0010\u001cJ:\u0010!\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u001d2\u0019\u0010\f\u001a\u0015\u0012\t\u0012\u00070\u001f¢\u0006\u0002\b \u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001e2\u0006\u0010\r\u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"R'\u0010\u0016\u001a\u0015\u0012\t\u0012\u00070\u001f¢\u0006\u0002\b \u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010!\u001a\u00020%8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010)R\u001d\u0010&\u001a\u0004\u0018\u00010\u00158CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010*\u001a\u0004\b!\u0010+R\u0016\u0010#\u001a\u00020\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010,"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/selectaccount/SelectAccountBottomSheetDialogFragment;", "Lbr/com/xpinc/financecomponenents/bottomsheet/roundedbottomsheet/RoundedBottomSheetDialogFragment;", "Landroid/os/Bundle;", "p0", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "()V", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/selectaccount/model/SelectAccountBottomSheetContentVO;", "FlutterError", "(Lbr/com/xpinc/finance/financecomponents/bottomsheet/selectaccount/model/SelectAccountBottomSheetContentVO;)V", "", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/selectaccount/model/AccountVO;", "(Ljava/util/List;)V", "", "(II)V", "Lcom/xpinc/soma/buttons/SomaButton;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "IsEnabledMessageCompanion", "(Lcom/xpinc/soma/buttons/SomaButton;Lkotlin/jvm/functions/Function1;I)V", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function1;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/databinding/BottomSheetSelectAccountBinding;", "IsEnabledMessage", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/databinding/BottomSheetSelectAccountBinding;", "ColorUtils", "()Lbr/com/xpinc/finance/financecomponents/bottomsheet/databinding/BottomSheetSelectAccountBinding;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/financecomponents/bottomsheet/selectaccount/model/SelectAccountBottomSheetContentVO;", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectAccountBottomSheetDialogFragment extends RoundedBottomSheetDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private String ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<String, Unit> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private BottomSheetSelectAccountBinding ColorUtils;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        WindowManager.LayoutParams attributes;
        int i7 = ~i2;
        int i8 = ~(i7 | i4);
        int i9 = ~i3;
        int i10 = ~i4;
        int i11 = (~(i10 | i7)) | i9;
        int i12 = (~(i2 | i4)) | (~(i7 | i9 | i10));
        int i13 = i3 + i4 + i5 + ((-1136091917) * i) + (376669458 * i6);
        int i14 = i13 * i13;
        int i15 = ((-905468225) * i3) + 1718550528 + ((-1748215485) * i4) + (i8 * (-421373630)) + (421373630 * i11) + ((-421373630) * i12) + ((-1326841856) * i5) + ((-2044854272) * i) + (41156608 * i6) + (1721171968 * i14);
        int i16 = ((i3 * (-924404593)) - 1636593565) + (i4 * (-924403757)) + (i8 * 418) + (i11 * (-418)) + (i12 * 418) + (i5 * (-924404175)) + (i * (-2083730301)) + (i6 * 182666354) + (i14 * (-51970048));
        int i17 = i15 + (i16 * i16 * (-653721600));
        if (i17 == 1) {
            return IsEnabledMessageCompanion(objArr);
        }
        if (i17 == 2) {
            DialogInterface dialogInterface = (DialogInterface) objArr[0];
            int i18 = 2 % 2;
            int i19 = IsEnabledMessageCompanion + 103;
            ToggleMessageCompanion = i19 % 128;
            int i20 = i19 % 2;
            IsEnabledMessageCompanion(dialogInterface);
            int i21 = ToggleMessageCompanion + 121;
            IsEnabledMessageCompanion = i21 % 128;
            int i22 = i21 % 2;
            return null;
        }
        if (i17 == 3) {
            return FlutterError(objArr);
        }
        SelectAccountBottomSheetDialogFragment selectAccountBottomSheetDialogFragment = (SelectAccountBottomSheetDialogFragment) objArr[0];
        int i23 = 2 % 2;
        super.onActivityCreated((Bundle) objArr[1]);
        Dialog dialog = selectAccountBottomSheetDialogFragment.getDialog();
        if (dialog == null) {
            return null;
        }
        int i24 = IsEnabledMessageCompanion + 31;
        ToggleMessageCompanion = i24 % 128;
        int i25 = i24 % 2;
        Window window = dialog.getWindow();
        if (window == null || (attributes = window.getAttributes()) == null) {
            return null;
        }
        int i26 = IsEnabledMessageCompanion + 23;
        ToggleMessageCompanion = i26 % 128;
        int i27 = i26 % 2;
        attributes.windowAnimations = R.style.IsEnabledMessage;
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/selectaccount/SelectAccountBottomSheetDialogFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final BottomSheetSelectAccountBinding FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNull(this.ColorUtils);
            obj.hashCode();
            throw null;
        }
        BottomSheetSelectAccountBinding bottomSheetSelectAccountBinding = this.ColorUtils;
        Intrinsics.checkNotNull(bottomSheetSelectAccountBinding);
        int i3 = ToggleMessageCompanion + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return bottomSheetSelectAccountBinding;
        }
        obj.hashCode();
        throw null;
    }

    private final SelectAccountBottomSheetContentVO IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (SelectAccountBottomSheetContentVO) this.IsEnabledMessage.getValue();
        }
        throw null;
    }

    private static final SelectAccountBottomSheetContentVO IsEnabledMessageCompanion(SelectAccountBottomSheetDialogFragment selectAccountBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectAccountBottomSheetDialogFragment, "");
        SelectAccountBottomSheetContentVO selectAccountBottomSheetContentVO = (SelectAccountBottomSheetContentVO) selectAccountBottomSheetDialogFragment.requireArguments().getParcelable("bundle_select_account_vo");
        int i4 = IsEnabledMessageCompanion + 39;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return selectAccountBottomSheetContentVO;
    }

    private static final void IsEnabledMessageCompanion(DialogInterface dialogInterface) {
        BottomSheetBehavior bottomSheetBehaviorFrom;
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNull(dialogInterface, "");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(com.google.android.material.R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            int i4 = ToggleMessageCompanion + 49;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "");
                bottomSheetBehaviorFrom.setState(2);
                z = false;
            } else {
                bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "");
                bottomSheetBehaviorFrom.setState(3);
                z = true;
            }
            bottomSheetBehaviorFrom.setSkipCollapsed(z);
        }
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        Dialog dialogOnCreateDialog = super.onCreateDialog(p0);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: br.com.xpinc.finance.financecomponents.bottomsheet.selectaccount.SelectAccountBottomSheetDialogFragment$$ExternalSyntheticLambda4
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                SelectAccountBottomSheetDialogFragment.FlutterError(FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), 605692670, -605692668, FinanceStringExtKt.IsEnabledMessage(), new Object[]{dialogInterface}, FinanceStringExtKt.IsEnabledMessage());
                int i5 = IsEnabledMessageCompanion + 19;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
        int i2 = ToggleMessageCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 40 / 0;
        }
        return bottomSheetDialog2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = BottomSheetSelectAccountBinding.ColorUtils(p0, p1);
        LinearLayout linearLayoutColorUtilsCompanion = FlutterError().ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(linearLayoutColorUtilsCompanion, "");
        LinearLayout linearLayout = linearLayoutColorUtilsCompanion;
        int i4 = ToggleMessageCompanion + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        SelectAccountBottomSheetContentVO selectAccountBottomSheetContentVOIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (selectAccountBottomSheetContentVOIsEnabledMessageCompanion == null) {
            dismiss();
            return;
        }
        int i4 = ToggleMessageCompanion + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            FlutterError(selectAccountBottomSheetContentVOIsEnabledMessageCompanion);
        } else {
            FlutterError(selectAccountBottomSheetContentVOIsEnabledMessageCompanion);
            int i5 = 4 / 0;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.ColorUtils = null;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        int i5 = ToggleMessageCompanion + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void FlutterError(SelectAccountBottomSheetContentVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaLoadingButton somaLoadingButton = FlutterError().FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        IsEnabledMessageCompanion(somaLoadingButton, this.FlutterError, p0.getButtonRes());
        FlutterError(FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -824956114, 824956117, FinanceStringExtKt.IsEnabledMessage(), new Object[]{this, Integer.valueOf(p0.getTitleRes()), Integer.valueOf(p0.getDescriptionRes())}, FinanceStringExtKt.IsEnabledMessage());
        FlutterError(p0.getAccountsVO());
        int i4 = IsEnabledMessageCompanion + 73;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SelectAccountBottomSheetDialogFragment selectAccountBottomSheetDialogFragment = (SelectAccountBottomSheetDialogFragment) objArr[0];
        List list = (List) objArr[1];
        CompoundButton compoundButton = (CompoundButton) objArr[2];
        boolean zBooleanValue = ((Boolean) objArr[3]).booleanValue();
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String name = "";
        Intrinsics.checkNotNullParameter(selectAccountBottomSheetDialogFragment, "");
        Intrinsics.checkNotNullParameter(list, "");
        if (zBooleanValue) {
            int id = compoundButton.getId();
            if (id == selectAccountBottomSheetDialogFragment.FlutterError().ColorUtils.getId()) {
                int i4 = ToggleMessageCompanion + 123;
                IsEnabledMessageCompanion = i4 % 128;
                name = i4 % 2 != 0 ? ((AccountVO) list.get(1)).getName() : ((AccountVO) list.get(0)).getName();
            } else if (id == selectAccountBottomSheetDialogFragment.FlutterError().WakelockPlusApiCompanion.getId()) {
                name = ((AccountVO) list.get(1)).getName();
            }
            selectAccountBottomSheetDialogFragment.ColorUtilsCompanion = name;
        }
        int i5 = IsEnabledMessageCompanion + 29;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private final void FlutterError(final List<AccountVO> p0) {
        int i = 2 % 2;
        FlutterError().ToggleMessage.setCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.finance.financecomponents.bottomsheet.selectaccount.SelectAccountBottomSheetDialogFragment$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 7;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    SelectAccountBottomSheetDialogFragment.IsEnabledMessage(this.ColorUtilsCompanion, p0, compoundButton, z);
                    throw null;
                }
                SelectAccountBottomSheetDialogFragment.IsEnabledMessage(this.ColorUtilsCompanion, p0, compoundButton, z);
                int i4 = IsEnabledMessage + 29;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        FlutterError().ColorUtils.setChecked(true);
        FinanceRadioListTileView financeRadioListTileView = FlutterError().ColorUtilsCompanion;
        financeRadioListTileView.setListTileVO(new RadioListTileVO.Text(p0.get(0).getName(), p0.get(0).getBalance(), p0.get(0).getIconRes()));
        financeRadioListTileView.setCurrentState(StateComponent.State.ColorUtilsCompanion);
        FinanceRadioListTileView financeRadioListTileView2 = FlutterError().IsEnabledMessage;
        financeRadioListTileView2.setListTileVO(new RadioListTileVO.Text(p0.get(1).getName(), p0.get(1).getBalance(), p0.get(1).getIconRes()));
        financeRadioListTileView2.setCurrentState(StateComponent.State.ColorUtilsCompanion);
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        ImageView imageView = FlutterError().IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(imageView, "");
        DebounceClickListener.Companion.IsEnabledMessage(imageView, new Function0() { // from class: br.com.xpinc.finance.financecomponents.bottomsheet.selectaccount.SelectAccountBottomSheetDialogFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 65;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    SelectAccountBottomSheetDialogFragment.FlutterError(this.IsEnabledMessage);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Unit unitFlutterError = SelectAccountBottomSheetDialogFragment.FlutterError(this.IsEnabledMessage);
                int i4 = IsEnabledMessageCompanion + 5;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        });
        int i2 = IsEnabledMessageCompanion + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(SelectAccountBottomSheetDialogFragment selectAccountBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(selectAccountBottomSheetDialogFragment, "");
            selectAccountBottomSheetDialogFragment.dismiss();
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(selectAccountBottomSheetDialogFragment, "");
        selectAccountBottomSheetDialogFragment.dismiss();
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 35;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        SelectAccountBottomSheetDialogFragment selectAccountBottomSheetDialogFragment = (SelectAccountBottomSheetDialogFragment) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int iIntValue2 = ((Number) objArr[2]).intValue();
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            BottomSheetSelectAccountBinding bottomSheetSelectAccountBindingFlutterError = selectAccountBottomSheetDialogFragment.FlutterError();
            bottomSheetSelectAccountBindingFlutterError.WakelockPlusApi.setText(selectAccountBottomSheetDialogFragment.getString(iIntValue));
            bottomSheetSelectAccountBindingFlutterError.Messages_gKt.setText(selectAccountBottomSheetDialogFragment.getString(iIntValue2));
            int i3 = 45 / 0;
            return null;
        }
        BottomSheetSelectAccountBinding bottomSheetSelectAccountBindingFlutterError2 = selectAccountBottomSheetDialogFragment.FlutterError();
        bottomSheetSelectAccountBindingFlutterError2.WakelockPlusApi.setText(selectAccountBottomSheetDialogFragment.getString(iIntValue));
        bottomSheetSelectAccountBindingFlutterError2.Messages_gKt.setText(selectAccountBottomSheetDialogFragment.getString(iIntValue2));
        return null;
    }

    private static final Unit FlutterError(Function1 function1, SelectAccountBottomSheetDialogFragment selectAccountBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(selectAccountBottomSheetDialogFragment, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(selectAccountBottomSheetDialogFragment, "");
        if (function1 != null) {
            function1.invoke(selectAccountBottomSheetDialogFragment.ColorUtilsCompanion);
        }
        selectAccountBottomSheetDialogFragment.dismiss();
        Unit unit = Unit.INSTANCE;
        int i3 = ToggleMessageCompanion + 63;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 11 / 0;
        }
        return unit;
    }

    private final void IsEnabledMessageCompanion(SomaButton p0, final Function1<? super String, Unit> p1, int p2) {
        int i = 2 % 2;
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        DebounceClickListener.Companion.IsEnabledMessage(p0, new Function0() { // from class: br.com.xpinc.finance.financecomponents.bottomsheet.selectaccount.SelectAccountBottomSheetDialogFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Function1 function1 = p1;
                if (i4 != 0) {
                    return SelectAccountBottomSheetDialogFragment.ColorUtils(function1, this);
                }
                SelectAccountBottomSheetDialogFragment.ColorUtils(function1, this);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        p0.setText(requireContext().getString(p2));
        int i2 = ToggleMessageCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle p0) {
        FlutterError(FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -1256569606, 1256569606, FinanceStringExtKt.IsEnabledMessage(), new Object[]{this, p0}, FinanceStringExtKt.IsEnabledMessage());
    }

    private final void FlutterError(int p0, int p1) {
        FlutterError(FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -824956114, 824956117, FinanceStringExtKt.IsEnabledMessage(), new Object[]{this, Integer.valueOf(p0), Integer.valueOf(p1)}, FinanceStringExtKt.IsEnabledMessage());
    }

    private static final void ColorUtils(SelectAccountBottomSheetDialogFragment selectAccountBottomSheetDialogFragment, List list, CompoundButton compoundButton, boolean z) {
        FlutterError(FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -2132293126, 2132293127, FinanceStringExtKt.IsEnabledMessage(), new Object[]{selectAccountBottomSheetDialogFragment, list, compoundButton, Boolean.valueOf(z)}, FinanceStringExtKt.IsEnabledMessage());
    }

    static {
        int i = ToggleMessage + 89;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ SelectAccountBottomSheetContentVO ColorUtils(SelectAccountBottomSheetDialogFragment selectAccountBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SelectAccountBottomSheetContentVO selectAccountBottomSheetContentVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(selectAccountBottomSheetDialogFragment);
        int i4 = ToggleMessageCompanion + 99;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return selectAccountBottomSheetContentVOIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(SelectAccountBottomSheetDialogFragment selectAccountBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(selectAccountBottomSheetDialogFragment);
        int i4 = IsEnabledMessageCompanion + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ void IsEnabledMessage(SelectAccountBottomSheetDialogFragment selectAccountBottomSheetDialogFragment, List list, CompoundButton compoundButton, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), -2132293126, 2132293127, FinanceStringExtKt.IsEnabledMessage(), new Object[]{selectAccountBottomSheetDialogFragment, list, compoundButton, Boolean.valueOf(z)}, FinanceStringExtKt.IsEnabledMessage());
        int i4 = IsEnabledMessageCompanion + 93;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtils(Function1 function1, SelectAccountBottomSheetDialogFragment selectAccountBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(function1, selectAccountBottomSheetDialogFragment);
        }
        FlutterError(function1, selectAccountBottomSheetDialogFragment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
