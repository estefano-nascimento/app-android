package br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation;
import br.com.xpinc.finance.transference.ui.components.databinding.BottomSheetTransferAccountConfirmationBinding;
import br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment;
import br.com.xpinc.financecomponenents.cell.SummaryContainerInfoView;
import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 %2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u001d\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001a8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010!R\u001d\u0010\u001e\u001a\u0004\u0018\u00010\"8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b \u0010$"}, d2 = {"Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/TransferAccountConfirmationBottomSheetFragment;", "Lbr/com/xpinc/financecomponenents/bottomsheet/roundedbottomsheet/RoundedBottomSheetDialogFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Landroidx/fragment/app/FragmentManager;", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/TransferAccountConfirmationActionListener;", "ColorUtilsCompanion", "(Landroidx/fragment/app/FragmentManager;Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/TransferAccountConfirmationActionListener;)V", "Lbr/com/xpinc/finance/transference/ui/components/databinding/BottomSheetTransferAccountConfirmationBinding;", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/ui/components/databinding/BottomSheetTransferAccountConfirmationBinding;", "IsEnabledMessageCompanion", "ColorUtils", "()Lbr/com/xpinc/finance/transference/ui/components/databinding/BottomSheetTransferAccountConfirmationBinding;", "FlutterError", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/TransferAccountConfirmationActionListener;", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferAccountConfirmationBottomSheetFragment extends RoundedBottomSheetDialogFragment {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.TransferAccountConfirmationBottomSheetFragment$$ExternalSyntheticLambda2
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 31;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                TransferAccountConfirmationBottomSheetFragment.ColorUtils(this.IsEnabledMessageCompanion);
                obj.hashCode();
                throw null;
            }
            BeneficiaryInformation beneficiaryInformationColorUtils = TransferAccountConfirmationBottomSheetFragment.ColorUtils(this.IsEnabledMessageCompanion);
            int i3 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return beneficiaryInformationColorUtils;
            }
            throw null;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private BottomSheetTransferAccountConfirmationBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private TransferAccountConfirmationActionListener ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~(i2 | i4);
        int i8 = ~(i4 | i6);
        int i9 = i7 | i8;
        int i10 = ~i2;
        int i11 = ~i4;
        int i12 = (~(i10 | i6)) | (~(i10 | i11)) | (~(i11 | i6));
        int i13 = ~i6;
        int i14 = i12 | (~(i13 | i2 | i4));
        int i15 = (~(i13 | i11)) | i2 | i8;
        int i16 = i2 + i4 + i3 + (1962400304 * i5) + (1167700406 * i);
        int i17 = i16 * i16;
        int i18 = ((i2 * (-1019457937)) - 559939584) + ((-1019457937) * i4) + (2001489518 * i9) + (i14 * (-2001489518)) + ((-2001489518) * i15) + (1274019840 * i3) + ((-1660944384) * i5) + ((-325058560) * i) + (867827712 * i17);
        int i19 = ((i2 * (-1629562239)) - 1134582380) + (i4 * (-1629562239)) + (i9 * (-910)) + (i14 * 910) + (i15 * 910) + (i3 * (-1629561329)) + (i5 * (-1621399344)) + (i * (-873382486)) + (i17 * 1407582208);
        int i20 = i18 + (i19 * i19 * (-1895432192));
        return i20 != 1 ? i20 != 2 ? ColorUtilsCompanion(objArr) : FlutterError(objArr) : ColorUtils(objArr);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/TransferAccountConfirmationBottomSheetFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;", "p0", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/TransferAccountConfirmationBottomSheetFragment;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BeneficiaryInformation;)Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/TransferAccountConfirmationBottomSheetFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static TransferAccountConfirmationBottomSheetFragment ColorUtilsCompanion(BeneficiaryInformation p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            TransferAccountConfirmationBottomSheetFragment transferAccountConfirmationBottomSheetFragment = new TransferAccountConfirmationBottomSheetFragment();
            transferAccountConfirmationBottomSheetFragment.setArguments(BundleKt.ColorUtils(TuplesKt.to("UI_MODEL_EXTRA", p0)));
            int i2 = ColorUtilsCompanion + 123;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return transferAccountConfirmationBottomSheetFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final BottomSheetTransferAccountConfirmationBinding ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            BottomSheetTransferAccountConfirmationBinding bottomSheetTransferAccountConfirmationBinding = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(bottomSheetTransferAccountConfirmationBinding);
            return bottomSheetTransferAccountConfirmationBinding;
        }
        BottomSheetTransferAccountConfirmationBinding bottomSheetTransferAccountConfirmationBinding2 = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(bottomSheetTransferAccountConfirmationBinding2);
        int i3 = 61 / 0;
        return bottomSheetTransferAccountConfirmationBinding2;
    }

    private static final BeneficiaryInformation ColorUtilsCompanion(TransferAccountConfirmationBottomSheetFragment transferAccountConfirmationBottomSheetFragment) {
        BeneficiaryInformation beneficiaryInformation;
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferAccountConfirmationBottomSheetFragment, "");
        Bundle arguments = transferAccountConfirmationBottomSheetFragment.getArguments();
        Object obj = null;
        if (arguments != null) {
            int i4 = ColorUtilsCompanion + 61;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            beneficiaryInformation = (BeneficiaryInformation) arguments.getParcelable("UI_MODEL_EXTRA");
            if (i5 == 0) {
                obj.hashCode();
                throw null;
            }
        } else {
            beneficiaryInformation = null;
        }
        if (!(beneficiaryInformation instanceof BeneficiaryInformation)) {
            return null;
        }
        int i6 = ColorUtilsCompanion + 69;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return beneficiaryInformation;
        }
        obj.hashCode();
        throw null;
    }

    private final BeneficiaryInformation FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BeneficiaryInformation beneficiaryInformation = (BeneficiaryInformation) this.ColorUtils.getValue();
        int i4 = FlutterError + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return beneficiaryInformation;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion = BottomSheetTransferAccountConfirmationBinding.ColorUtils(p0, p1);
            ColorUtils().setLifecycleOwner(getViewLifecycleOwner());
            Intrinsics.checkNotNullExpressionValue(ColorUtils().getRoot(), "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessageCompanion = BottomSheetTransferAccountConfirmationBinding.ColorUtils(p0, p1);
        ColorUtils().setLifecycleOwner(getViewLifecycleOwner());
        View root = ColorUtils().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i3 = FlutterError + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return root;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        DialogInterface dialogInterface = (DialogInterface) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNull(dialogInterface, "");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            int i2 = ColorUtilsCompanion + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
        int i4 = ColorUtilsCompanion + 61;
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
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.TransferAccountConfirmationBottomSheetFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 3;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                TransferAccountConfirmationBottomSheetFragment.ColorUtilsCompanion(dialogInterface);
                int i5 = ColorUtils + 73;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 23 / 0;
        }
        return bottomSheetDialog2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Window window;
        TransferAccountConfirmationBottomSheetFragment transferAccountConfirmationBottomSheetFragment = (TransferAccountConfirmationBottomSheetFragment) objArr[0];
        int i = 2 % 2;
        super.onActivityCreated((Bundle) objArr[1]);
        Dialog dialog = transferAccountConfirmationBottomSheetFragment.getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            int i2 = ColorUtilsCompanion + 85;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                int i4 = ColorUtilsCompanion + 71;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                attributes.windowAnimations = br.com.xpinc.finance.transference.ui.components.R.style.FlutterError;
                if (i5 == 0) {
                    throw null;
                }
            }
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        final BeneficiaryInformation beneficiaryInformationFlutterError = FlutterError();
        if (beneficiaryInformationFlutterError != null) {
            SummaryContainerInfoView summaryContainerInfoView = ColorUtils().ColorUtils;
            summaryContainerInfoView.setValueText(beneficiaryInformationFlutterError.getName());
            summaryContainerInfoView.setDocument(beneficiaryInformationFlutterError.getDocument());
            ColorUtils().ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.TransferAccountConfirmationBottomSheetFragment$$ExternalSyntheticLambda1
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtilsCompanion + 41;
                    IsEnabledMessageCompanion = i5 % 128;
                    Object obj = null;
                    if (i5 % 2 == 0) {
                        TransferAccountConfirmationBottomSheetFragment.ColorUtilsCompanion(this.IsEnabledMessage, beneficiaryInformationFlutterError, view);
                        obj.hashCode();
                        throw null;
                    }
                    TransferAccountConfirmationBottomSheetFragment.ColorUtilsCompanion(this.IsEnabledMessage, beneficiaryInformationFlutterError, view);
                    int i6 = IsEnabledMessageCompanion + 109;
                    ColorUtilsCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        throw null;
                    }
                }
            });
        }
        int i4 = FlutterError + 71;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TransferAccountConfirmationBottomSheetFragment transferAccountConfirmationBottomSheetFragment = (TransferAccountConfirmationBottomSheetFragment) objArr[0];
        BeneficiaryInformation beneficiaryInformation = (BeneficiaryInformation) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferAccountConfirmationBottomSheetFragment, "");
        Intrinsics.checkNotNullParameter(beneficiaryInformation, "");
        TransferAccountConfirmationActionListener transferAccountConfirmationActionListener = transferAccountConfirmationBottomSheetFragment.ColorUtilsCompanion;
        if (transferAccountConfirmationActionListener != null) {
            int i2 = FlutterError + 21;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                transferAccountConfirmationActionListener.IsEnabledMessageCompanion(beneficiaryInformation);
                int i3 = 35 / 0;
            } else {
                transferAccountConfirmationActionListener.IsEnabledMessageCompanion(beneficiaryInformation);
            }
            int i4 = ColorUtilsCompanion + 115;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        transferAccountConfirmationBottomSheetFragment.dismiss();
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessageCompanion = null;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void ColorUtilsCompanion(FragmentManager p0, TransferAccountConfirmationActionListener p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            super.show(p0, "BottomSheetTransferConfirmation");
            this.ColorUtilsCompanion = p1;
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        super.show(p0, "BottomSheetTransferConfirmation");
        this.ColorUtilsCompanion = p1;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle p0) {
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        ColorUtils(LocalStorageInjector.ColorUtilsCompanion(), 1254594751, LocalStorageInjector.ColorUtilsCompanion(), -1254594749, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{this, p0}, iColorUtilsCompanion);
    }

    private static final void ColorUtilsCompanion(TransferAccountConfirmationBottomSheetFragment transferAccountConfirmationBottomSheetFragment, BeneficiaryInformation beneficiaryInformation) {
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        ColorUtils(LocalStorageInjector.ColorUtilsCompanion(), -580926599, LocalStorageInjector.ColorUtilsCompanion(), 580926600, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{transferAccountConfirmationBottomSheetFragment, beneficiaryInformation}, iColorUtilsCompanion);
    }

    private static final void FlutterError(DialogInterface dialogInterface) {
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        ColorUtils(LocalStorageInjector.ColorUtilsCompanion(), 1521506155, LocalStorageInjector.ColorUtilsCompanion(), -1521506155, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{dialogInterface}, iColorUtilsCompanion);
    }

    private static /* synthetic */ void FlutterError(TransferAccountConfirmationBottomSheetFragment transferAccountConfirmationBottomSheetFragment, BeneficiaryInformation beneficiaryInformation, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
                ColorUtils(LocalStorageInjector.ColorUtilsCompanion(), -580926599, LocalStorageInjector.ColorUtilsCompanion(), 580926600, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{transferAccountConfirmationBottomSheetFragment, beneficiaryInformation}, iColorUtilsCompanion);
                Callback.onClick_exit();
                int i4 = 68 / 0;
            } else {
                int iColorUtilsCompanion2 = LocalStorageInjector.ColorUtilsCompanion();
                ColorUtils(LocalStorageInjector.ColorUtilsCompanion(), -580926599, LocalStorageInjector.ColorUtilsCompanion(), 580926600, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{transferAccountConfirmationBottomSheetFragment, beneficiaryInformation}, iColorUtilsCompanion2);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = WakelockPlusApi + 63;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = LocalStorageInjector.ColorUtilsCompanion();
        ColorUtils(LocalStorageInjector.ColorUtilsCompanion(), 1521506155, LocalStorageInjector.ColorUtilsCompanion(), -1521506155, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{dialogInterface}, iColorUtilsCompanion);
        int i4 = ColorUtilsCompanion + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ BeneficiaryInformation ColorUtils(TransferAccountConfirmationBottomSheetFragment transferAccountConfirmationBottomSheetFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(transferAccountConfirmationBottomSheetFragment);
        }
        ColorUtilsCompanion(transferAccountConfirmationBottomSheetFragment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void ColorUtilsCompanion(TransferAccountConfirmationBottomSheetFragment transferAccountConfirmationBottomSheetFragment, BeneficiaryInformation beneficiaryInformation, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(transferAccountConfirmationBottomSheetFragment, beneficiaryInformation, view);
        int i4 = FlutterError + 99;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
