package br.com.xpinc.finance.financecomponents.bottomsheet.portabilitycontest;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetPortabilityContestWarningBinding;
import br.com.xpinc.finance.financecomponents.bottomsheet.portabilitycontest.model.PortabilityContestBottomSheetVO;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.qualtrics.digital.u;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 )2\u00020\u0001:\u0001)J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u001e2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001f2\u0006\u0010\r\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0019\u0010 R\u001c\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u001c\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0018\u0010\u0019\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010$R\u0014\u0010&\u001a\u00020#8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010%R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00158CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b\"\u0010("}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/PortabilityContestBottomSheetDialogFragment;", "Lbr/com/xpinc/financecomponenents/bottomsheet/roundedbottomsheet/RoundedBottomSheetDialogFragment;", "Landroid/os/Bundle;", "p0", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "()V", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/model/PortabilityContestBottomSheetVO;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/model/PortabilityContestBottomSheetVO;)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)V", "", "FlutterError", "(II)V", "Lcom/xpinc/soma/buttons/SomaButton;", "Lkotlin/Function0;", "(Lcom/xpinc/soma/buttons/SomaButton;Lkotlin/jvm/functions/Function0;I)V", "Lkotlin/jvm/functions/Function0;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/databinding/BottomSheetPortabilityContestWarningBinding;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/databinding/BottomSheetPortabilityContestWarningBinding;", "()Lbr/com/xpinc/finance/financecomponents/bottomsheet/databinding/BottomSheetPortabilityContestWarningBinding;", "ColorUtils", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/model/PortabilityContestBottomSheetVO;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortabilityContestBottomSheetDialogFragment extends RoundedBottomSheetDialogFragment {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private BottomSheetPortabilityContestWarningBinding IsEnabledMessageCompanion;
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function0<Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function0<Unit> IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~(i | i3);
        int i8 = ~i;
        int i9 = ~i3;
        int i10 = i8 | i9;
        int i11 = i7 | (~(i10 | i5));
        int i12 = i9 | i;
        int i13 = (~i10) | i5;
        int i14 = i5 + i + i6 + ((-1587644119) * i2) + (1302866265 * i4);
        int i15 = i14 * i14;
        int i16 = (i5 * (-1579585154)) + 1163788288 + ((-1579585154) * i) + ((-914001539) * i11) + (i12 * 914001539) + (914001539 * i13) + ((-665583616) * i6) + (1500774400 * i2) + ((-1456209920) * i4) + ((-2144468992) * i15);
        int i17 = ((i5 * (-855313886)) - 1253577507) + (i * (-855313886)) + (i11 * (-13)) + (i12 * 13) + (i13 * 13) + (i6 * (-855313873)) + (i2 * (-1467678585)) + (i4 * 593082711) + (i15 * 74579968);
        int i18 = i16 + (i17 * i17 * (-1668153344));
        if (i18 == 1) {
            return ColorUtils(objArr);
        }
        if (i18 == 2) {
            return FlutterError(objArr);
        }
        PortabilityContestBottomSheetDialogFragment portabilityContestBottomSheetDialogFragment = (PortabilityContestBottomSheetDialogFragment) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        ViewGroup viewGroup = (ViewGroup) objArr[2];
        int i19 = 2 % 2;
        int i20 = ColorUtils + 45;
        Messages_gKt = i20 % 128;
        int i21 = i20 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        portabilityContestBottomSheetDialogFragment.IsEnabledMessageCompanion = BottomSheetPortabilityContestWarningBinding.FlutterError(layoutInflater, viewGroup);
        View root = portabilityContestBottomSheetDialogFragment.FlutterError().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i22 = Messages_gKt + 51;
        ColorUtils = i22 % 128;
        int i23 = i22 % 2;
        return root;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/PortabilityContestBottomSheetDialogFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final BottomSheetPortabilityContestWarningBinding FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetPortabilityContestWarningBinding bottomSheetPortabilityContestWarningBinding = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(bottomSheetPortabilityContestWarningBinding);
        int i4 = ColorUtils + 49;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return bottomSheetPortabilityContestWarningBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final PortabilityContestBottomSheetVO ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PortabilityContestBottomSheetVO portabilityContestBottomSheetVO = (PortabilityContestBottomSheetVO) this.FlutterError.getValue();
        int i4 = Messages_gKt + 35;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return portabilityContestBottomSheetVO;
    }

    private static final PortabilityContestBottomSheetVO IsEnabledMessage(PortabilityContestBottomSheetDialogFragment portabilityContestBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(portabilityContestBottomSheetDialogFragment, "");
            return (PortabilityContestBottomSheetVO) portabilityContestBottomSheetDialogFragment.requireArguments().getParcelable("BUNDLE_PORTABILITY_CONTEST_VO");
        }
        Intrinsics.checkNotNullParameter(portabilityContestBottomSheetDialogFragment, "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(DialogInterface dialogInterface) {
        BottomSheetBehavior bottomSheetBehaviorFrom;
        boolean z;
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNull(dialogInterface, "");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            int i4 = ColorUtils + 73;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "");
                bottomSheetBehaviorFrom.setState(5);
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
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: br.com.xpinc.finance.financecomponents.bottomsheet.portabilitycontest.PortabilityContestBottomSheetDialogFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 5;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                PortabilityContestBottomSheetDialogFragment.IsEnabledMessage(dialogInterface);
                if (i4 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i5 = FlutterError + 105;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
        int i2 = ColorUtils + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return bottomSheetDialog2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle p0) {
        WindowManager.LayoutParams attributes;
        int i = 2 % 2;
        super.onActivityCreated(p0);
        Dialog dialog = getDialog();
        if (dialog != null) {
            int i2 = ColorUtils + 103;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Window window = dialog.getWindow();
            if (window != null && (attributes = window.getAttributes()) != null) {
                int i4 = Messages_gKt + 3;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                attributes.windowAnimations = br.com.xpinc.finance.financecomponents.bottomsheet.R.style.IsEnabledMessage;
            }
        }
        int i6 = Messages_gKt + 93;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PortabilityContestBottomSheetDialogFragment portabilityContestBottomSheetDialogFragment = (PortabilityContestBottomSheetDialogFragment) objArr[0];
        View view = (View) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        super.onViewCreated(view, bundle);
        PortabilityContestBottomSheetVO portabilityContestBottomSheetVOColorUtilsCompanion = portabilityContestBottomSheetDialogFragment.ColorUtilsCompanion();
        Object obj = null;
        if (portabilityContestBottomSheetVOColorUtilsCompanion == null) {
            portabilityContestBottomSheetDialogFragment.dismiss();
            int i2 = Messages_gKt + 17;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 51 / 0;
            }
            return null;
        }
        int i4 = Messages_gKt + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            FlutterError(new Object[]{portabilityContestBottomSheetDialogFragment, portabilityContestBottomSheetVOColorUtilsCompanion}, -341146525, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 341146526, u.b.ColorUtilsCompanion());
            obj.hashCode();
            throw null;
        }
        FlutterError(new Object[]{portabilityContestBottomSheetDialogFragment, portabilityContestBottomSheetVOColorUtilsCompanion}, -341146525, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 341146526, u.b.ColorUtilsCompanion());
        int i5 = Messages_gKt + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessageCompanion = null;
        if (i3 == 0) {
            int i4 = 61 / 0;
        }
        int i5 = ColorUtils + 63;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Pair pair;
        PortabilityContestBottomSheetDialogFragment portabilityContestBottomSheetDialogFragment = (PortabilityContestBottomSheetDialogFragment) objArr[0];
        PortabilityContestBottomSheetVO portabilityContestBottomSheetVO = (PortabilityContestBottomSheetVO) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        portabilityContestBottomSheetDialogFragment.FlutterError(portabilityContestBottomSheetVO.getBottomButtonMessageRes(), portabilityContestBottomSheetVO.getTopButtonMessageRes());
        if (portabilityContestBottomSheetVO instanceof PortabilityContestBottomSheetVO.Res) {
            PortabilityContestBottomSheetVO.Res res = (PortabilityContestBottomSheetVO.Res) portabilityContestBottomSheetVO;
            pair = TuplesKt.to(portabilityContestBottomSheetDialogFragment.getResources().getString(res.getTitleRes()), portabilityContestBottomSheetDialogFragment.getResources().getString(res.getDescriptionRes()));
        } else {
            if (true ^ (portabilityContestBottomSheetVO instanceof PortabilityContestBottomSheetVO.Text)) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = Messages_gKt + 35;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            PortabilityContestBottomSheetVO.Text text = (PortabilityContestBottomSheetVO.Text) portabilityContestBottomSheetVO;
            pair = TuplesKt.to(text.getTitle(), text.getDescription());
        }
        Object objComponent1 = pair.component1();
        Intrinsics.checkNotNullExpressionValue(objComponent1, "");
        Object objComponent2 = pair.component2();
        Intrinsics.checkNotNullExpressionValue(objComponent2, "");
        portabilityContestBottomSheetDialogFragment.IsEnabledMessageCompanion((String) objComponent1, (String) objComponent2);
        return null;
    }

    private final void IsEnabledMessageCompanion(String p0, String p1) {
        SomaTextView somaTextView;
        SpannableStringBuilder spannableStringBuilderIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            BottomSheetPortabilityContestWarningBinding bottomSheetPortabilityContestWarningBindingFlutterError = FlutterError();
            bottomSheetPortabilityContestWarningBindingFlutterError.IsEnabledMessage.setText(p0);
            somaTextView = bottomSheetPortabilityContestWarningBindingFlutterError.FlutterError;
            Style[] styleArr = new Style[0];
            styleArr[1] = Style.FlutterError;
            spannableStringBuilderIsEnabledMessage = StyleTextExtensionKt.IsEnabledMessage(p1, styleArr);
        } else {
            BottomSheetPortabilityContestWarningBinding bottomSheetPortabilityContestWarningBindingFlutterError2 = FlutterError();
            bottomSheetPortabilityContestWarningBindingFlutterError2.IsEnabledMessage.setText(p0);
            somaTextView = bottomSheetPortabilityContestWarningBindingFlutterError2.FlutterError;
            spannableStringBuilderIsEnabledMessage = StyleTextExtensionKt.IsEnabledMessage(p1, Style.FlutterError);
        }
        somaTextView.setText(spannableStringBuilderIsEnabledMessage);
        int i3 = ColorUtils + 55;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 29 / 0;
        }
    }

    private final void FlutterError(int p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaLoadingButton somaLoadingButton = FlutterError().ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        IsEnabledMessageCompanion(somaLoadingButton, this.ColorUtilsCompanion, p0);
        SomaLoadingButton somaLoadingButton2 = FlutterError().WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton2, "");
        IsEnabledMessageCompanion(somaLoadingButton2, this.IsEnabledMessage, p1);
        int i4 = ColorUtils + 15;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(Function0 function0, PortabilityContestBottomSheetDialogFragment portabilityContestBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(portabilityContestBottomSheetDialogFragment, "");
        if (function0 != null) {
            int i4 = Messages_gKt + 65;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            function0.invoke();
        }
        portabilityContestBottomSheetDialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion(SomaButton p0, final Function0<Unit> p1, int p2) {
        int i = 2 % 2;
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        DebounceClickListener.Companion.IsEnabledMessage(p0, new Function0() { // from class: br.com.xpinc.finance.financecomponents.bottomsheet.portabilitycontest.PortabilityContestBottomSheetDialogFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = PortabilityContestBottomSheetDialogFragment.ColorUtils(p1, this);
                int i5 = IsEnabledMessage + 59;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        p0.setText(requireContext().getString(p2));
        int i2 = Messages_gKt + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        FlutterError(new Object[]{this, p0, p1}, -1062018979, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1062018981, u.b.ColorUtilsCompanion());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) FlutterError(new Object[]{this, p0, p1, p2}, -1592600674, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 1592600674, u.b.ColorUtilsCompanion());
    }

    private final void IsEnabledMessage(PortabilityContestBottomSheetVO p0) {
        FlutterError(new Object[]{this, p0}, -341146525, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 341146526, u.b.ColorUtilsCompanion());
    }

    static {
        int i = ToggleMessage + 35;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 24 / 0;
        }
    }

    public static /* synthetic */ Unit ColorUtils(Function0 function0, PortabilityContestBottomSheetDialogFragment portabilityContestBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(function0, portabilityContestBottomSheetDialogFragment);
        int i4 = ColorUtils + 99;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ PortabilityContestBottomSheetVO FlutterError(PortabilityContestBottomSheetDialogFragment portabilityContestBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PortabilityContestBottomSheetVO portabilityContestBottomSheetVOIsEnabledMessage = IsEnabledMessage(portabilityContestBottomSheetDialogFragment);
        int i4 = ColorUtils + 45;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return portabilityContestBottomSheetVOIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(dialogInterface);
        int i4 = Messages_gKt + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
    }
}
