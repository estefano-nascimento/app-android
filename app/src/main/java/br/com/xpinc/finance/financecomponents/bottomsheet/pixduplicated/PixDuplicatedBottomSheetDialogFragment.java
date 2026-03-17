package br.com.xpinc.finance.financecomponents.bottomsheet.pixduplicated;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.content.ContextCompat;
import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.finance.financecomponents.bottomsheet.R;
import br.com.xpinc.finance.financecomponents.bottomsheet.databinding.BottomSheetPixDuplicatedWarningBinding;
import br.com.xpinc.finance.financecomponents.bottomsheet.pixduplicated.model.PixDuplicatedBottomSheetVO;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.xpinc.soma.buttons.SomaLoadingButton;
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
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u001b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001c2\u0006\u0010\r\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u0017J\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\u001e\u0010 R\u001c\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u001c\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0014\u0010$\u001a\u00020\"8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u001d\u0010'\u001a\u0004\u0018\u00010\u00158CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b'\u0010("}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/PixDuplicatedBottomSheetDialogFragment;", "Lbr/com/xpinc/financecomponenents/bottomsheet/roundedbottomsheet/RoundedBottomSheetDialogFragment;", "Landroid/os/Bundle;", "p0", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "()V", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/model/PixDuplicatedBottomSheetVO;", "ColorUtils", "(Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/model/PixDuplicatedBottomSheetVO;)V", "", "IsEnabledMessageCompanion", "(II)V", "Lcom/xpinc/soma/buttons/SomaLoadingButton;", "Lkotlin/Function0;", "(Lcom/xpinc/soma/buttons/SomaLoadingButton;Lkotlin/jvm/functions/Function0;I)V", "IsEnabledMessage", "", "(Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/jvm/functions/Function0;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/databinding/BottomSheetPixDuplicatedWarningBinding;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/databinding/BottomSheetPixDuplicatedWarningBinding;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/financecomponents/bottomsheet/databinding/BottomSheetPixDuplicatedWarningBinding;", "Lkotlin/Lazy;", "FlutterError", "()Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/model/PixDuplicatedBottomSheetVO;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixDuplicatedBottomSheetDialogFragment extends RoundedBottomSheetDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private BottomSheetPixDuplicatedWarningBinding ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function0<Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function0<Unit> IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = (~(i7 | i8)) | i4;
        int i10 = i6 | i7;
        int i11 = (~(i6 | i4)) | (~(i7 | (~i4) | i8)) | (~(i4 | i));
        int i12 = i4 + i + i3 + (764943627 * i5) + (189947931 * i2);
        int i13 = i12 * i12;
        int i14 = ((i4 * (-973936384)) - 801505280) + ((-973936384) * i) + (1838296578 * i9) + (1228335359 * i10) + ((-1228335359) * i11) + (2092695552 * i3) + ((-1475084288) * i5) + ((-1479278592) * i2) + ((-626393088) * i13);
        int i15 = (i4 * 1860537600) + 224780607 + (i * 1860537600) + (i9 * 1034) + (i10 * AppToAppConstants.ERROR_AUTH_CODE_INVALID) + (i11 * 517) + (i3 * 1860538117) + (i5 * (-1861700041)) + (i2 * (-831392377)) + (i13 * 995229696);
        int i16 = i14 + (i15 * i15 * 1053163520);
        return i16 != 1 ? i16 != 2 ? IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtils(objArr);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/PixDuplicatedBottomSheetDialogFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final BottomSheetPixDuplicatedWarningBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNull(this.ColorUtils);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        BottomSheetPixDuplicatedWarningBinding bottomSheetPixDuplicatedWarningBinding = this.ColorUtils;
        Intrinsics.checkNotNull(bottomSheetPixDuplicatedWarningBinding);
        int i3 = FlutterError + 115;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return bottomSheetPixDuplicatedWarningBinding;
    }

    private final PixDuplicatedBottomSheetVO FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixDuplicatedBottomSheetVO pixDuplicatedBottomSheetVO = (PixDuplicatedBottomSheetVO) this.FlutterError.getValue();
        int i4 = FlutterError + 121;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return pixDuplicatedBottomSheetVO;
    }

    private static final PixDuplicatedBottomSheetVO ColorUtilsCompanion(PixDuplicatedBottomSheetDialogFragment pixDuplicatedBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pixDuplicatedBottomSheetDialogFragment, "");
            return (PixDuplicatedBottomSheetVO) pixDuplicatedBottomSheetDialogFragment.requireArguments().getParcelable("pix_duplicated_vo");
        }
        Intrinsics.checkNotNullParameter(pixDuplicatedBottomSheetDialogFragment, "");
        int i3 = 75 / 0;
        return (PixDuplicatedBottomSheetVO) pixDuplicatedBottomSheetDialogFragment.requireArguments().getParcelable("pix_duplicated_vo");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        DialogInterface dialogInterface = (DialogInterface) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNull(dialogInterface, "");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.ColorUtils);
        if (viewFindViewById != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "");
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
        int i4 = WakelockPlusApi + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        Dialog dialogOnCreateDialog = super.onCreateDialog(p0);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: br.com.xpinc.finance.financecomponents.bottomsheet.pixduplicated.PixDuplicatedBottomSheetDialogFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 33;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                PixDuplicatedBottomSheetDialogFragment.FlutterError(dialogInterface);
                if (i4 != 0) {
                    int i5 = 34 / 0;
                }
                int i6 = FlutterError + 27;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 44 / 0;
                }
            }
        });
        BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
        int i2 = FlutterError + 91;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return bottomSheetDialog2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Window window;
        PixDuplicatedBottomSheetDialogFragment pixDuplicatedBottomSheetDialogFragment = (PixDuplicatedBottomSheetDialogFragment) objArr[0];
        Bundle bundle = (Bundle) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onActivityCreated(bundle);
        Dialog dialog = pixDuplicatedBottomSheetDialogFragment.getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            int i4 = WakelockPlusApi + 55;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.windowAnimations = R.style.IsEnabledMessage;
            }
        }
        int i6 = WakelockPlusApi + 109;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = BottomSheetPixDuplicatedWarningBinding.ColorUtils(p0, p1);
        View root = ColorUtilsCompanion().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = WakelockPlusApi + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        PixDuplicatedBottomSheetVO pixDuplicatedBottomSheetVOFlutterError = FlutterError();
        if (pixDuplicatedBottomSheetVOFlutterError == null) {
            dismiss();
            int i2 = WakelockPlusApi + 111;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = WakelockPlusApi + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            ColorUtils(pixDuplicatedBottomSheetVOFlutterError);
        } else {
            ColorUtils(pixDuplicatedBottomSheetVOFlutterError);
            int i5 = 25 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        this.ColorUtils = null;
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApi + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
    }

    private final void ColorUtils(PixDuplicatedBottomSheetVO p0) {
        Pair pair;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(p0.getLeftButtonTextRes(), p0.getRightButtonTextRes());
            IsEnabledMessage(p0);
            boolean z = p0 instanceof PixDuplicatedBottomSheetVO.Res;
            throw null;
        }
        IsEnabledMessageCompanion(p0.getLeftButtonTextRes(), p0.getRightButtonTextRes());
        IsEnabledMessage(p0);
        if (p0 instanceof PixDuplicatedBottomSheetVO.Res) {
            int i3 = FlutterError + 39;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 == 0) {
                PixDuplicatedBottomSheetVO.Res res = (PixDuplicatedBottomSheetVO.Res) p0;
                pair = TuplesKt.to(getResources().getString(res.getTitleRes()), getResources().getString(res.getDescriptionRes()));
                int i4 = 29 / 0;
            } else {
                PixDuplicatedBottomSheetVO.Res res2 = (PixDuplicatedBottomSheetVO.Res) p0;
                pair = TuplesKt.to(getResources().getString(res2.getTitleRes()), getResources().getString(res2.getDescriptionRes()));
            }
        } else {
            if (!(p0 instanceof PixDuplicatedBottomSheetVO.Text)) {
                throw new NoWhenBranchMatchedException();
            }
            PixDuplicatedBottomSheetVO.Text text = (PixDuplicatedBottomSheetVO.Text) p0;
            pair = TuplesKt.to(text.getTitle(), text.getDescription());
        }
        Object objComponent1 = pair.component1();
        Intrinsics.checkNotNullExpressionValue(objComponent1, "");
        Object objComponent2 = pair.component2();
        Intrinsics.checkNotNullExpressionValue(objComponent2, "");
        ColorUtilsCompanion(1122312561, a.IsEnabledMessageCompanion(), new Object[]{this, (String) objComponent1, (String) objComponent2}, a.IsEnabledMessageCompanion(), -1122312559, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    private final void IsEnabledMessageCompanion(int p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SomaLoadingButton somaLoadingButton = ColorUtilsCompanion().ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        IsEnabledMessageCompanion(somaLoadingButton, this.IsEnabledMessage, p0);
        SomaLoadingButton somaLoadingButton2 = ColorUtilsCompanion().IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton2, "");
        IsEnabledMessageCompanion(somaLoadingButton2, this.IsEnabledMessageCompanion, p1);
        int i4 = WakelockPlusApi + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(Function0 function0, PixDuplicatedBottomSheetDialogFragment pixDuplicatedBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pixDuplicatedBottomSheetDialogFragment, "");
        if (function0 != null) {
            function0.invoke();
            int i4 = WakelockPlusApi + 17;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        pixDuplicatedBottomSheetDialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion(SomaLoadingButton p0, final Function0<Unit> p1, int p2) {
        int i = 2 % 2;
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        DebounceClickListener.Companion.IsEnabledMessage(p0, new Function0() { // from class: br.com.xpinc.finance.financecomponents.bottomsheet.pixduplicated.PixDuplicatedBottomSheetDialogFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 97;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = PixDuplicatedBottomSheetDialogFragment.ColorUtilsCompanion(p1, this);
                int i5 = IsEnabledMessage + 115;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        });
        p0.setText(requireContext().getString(p2));
        int i2 = FlutterError + 57;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessage(PixDuplicatedBottomSheetVO p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion().ColorUtils.setBackground(ContextCompat.getDrawable(requireContext(), p0.getIconRes()));
        int i4 = FlutterError + 59;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PixDuplicatedBottomSheetDialogFragment pixDuplicatedBottomSheetDialogFragment = (PixDuplicatedBottomSheetDialogFragment) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetPixDuplicatedWarningBinding bottomSheetPixDuplicatedWarningBindingColorUtilsCompanion = pixDuplicatedBottomSheetDialogFragment.ColorUtilsCompanion();
        bottomSheetPixDuplicatedWarningBindingColorUtilsCompanion.Messages_gKt.setText(str);
        bottomSheetPixDuplicatedWarningBindingColorUtilsCompanion.WakelockPlusApiCompanion.setText(str2);
        int i4 = FlutterError + 89;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle p0) {
        ColorUtilsCompanion(2037839342, a.IsEnabledMessageCompanion(), new Object[]{this, p0}, a.IsEnabledMessageCompanion(), -2037839341, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    private final void IsEnabledMessage(String p0, String p1) {
        ColorUtilsCompanion(1122312561, a.IsEnabledMessageCompanion(), new Object[]{this, p0, p1}, a.IsEnabledMessageCompanion(), -1122312559, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    private static final void ColorUtils(DialogInterface dialogInterface) {
        ColorUtilsCompanion(372059059, a.IsEnabledMessageCompanion(), new Object[]{dialogInterface}, a.IsEnabledMessageCompanion(), -372059059, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
    }

    static {
        int i = ToggleMessage + 7;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Function0 function0, PixDuplicatedBottomSheetDialogFragment pixDuplicatedBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(function0, pixDuplicatedBottomSheetDialogFragment);
        int i4 = FlutterError + 51;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ PixDuplicatedBottomSheetVO IsEnabledMessage(PixDuplicatedBottomSheetDialogFragment pixDuplicatedBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixDuplicatedBottomSheetVO pixDuplicatedBottomSheetVOColorUtilsCompanion = ColorUtilsCompanion(pixDuplicatedBottomSheetDialogFragment);
        if (i3 != 0) {
            int i4 = 67 / 0;
        }
        int i5 = FlutterError + 89;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return pixDuplicatedBottomSheetVOColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(372059059, a.IsEnabledMessageCompanion(), new Object[]{dialogInterface}, a.IsEnabledMessageCompanion(), -372059059, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion());
        int i4 = FlutterError + 109;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
