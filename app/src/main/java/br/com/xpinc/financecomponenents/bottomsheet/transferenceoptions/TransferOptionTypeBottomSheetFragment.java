package br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment;
import br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.domain.SelectedTransferType;
import br.com.xpinc.financecomponenents.databinding.BottomSheetTransferOptionsBinding;
import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironmentImpl_Factory;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0001&B1\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001f\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0019\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010#R\u0014\u0010\u001d\u001a\u00020\"8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010%"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/transferenceoptions/TransferOptionTypeBottomSheetFragment;", "Lbr/com/xpinc/financecomponenents/bottomsheet/roundedbottomsheet/RoundedBottomSheetDialogFragment;", "Lkotlin/Function1;", "Lbr/com/xpinc/financecomponenents/bottomsheet/transferenceoptions/domain/SelectedTransferType;", "", "p0", "Lkotlin/Function0;", "p1", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "ColorUtilsCompanion", "(Landroidx/fragment/app/FragmentManager;)V", "onDestroyView", "()V", "FlutterError", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/databinding/BottomSheetTransferOptionsBinding;", "Lbr/com/xpinc/financecomponenents/databinding/BottomSheetTransferOptionsBinding;", "ColorUtils", "()Lbr/com/xpinc/financecomponenents/databinding/BottomSheetTransferOptionsBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferOptionTypeBottomSheetFragment extends RoundedBottomSheetDialogFragment {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function0<Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<SelectedTransferType, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private BottomSheetTransferOptionsBinding ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = (~(i6 | i)) | i3;
        int i8 = ~i6;
        int i9 = ~((~i3) | i8 | i);
        int i10 = (~(i | i3)) | (~(i8 | (~i)));
        int i11 = i6 + i3 + i2 + (1616745821 * i4) + (2077170981 * i5);
        int i12 = i11 * i11;
        int i13 = ((-162656556) * i6) + 1587019776 + (806482222 * i3) + ((-484569389) * i7) + (i9 * 484569389) + (484569389 * i10) + (321912832 * i2) + ((-395313152) * i4) + (904921088 * i5) + (345505792 * i12);
        int i14 = (i6 * (-1558553916)) + 318941677 + (i3 * (-1558553002)) + (i7 * (-457)) + (i9 * 457) + (i10 * 457) + (i2 * (-1558553459)) + (i4 * 397062201) + (i5 * 609114465) + (i12 * (-138936320));
        return i13 + ((i14 * i14) * 1630011392) != 1 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TransferOptionTypeBottomSheetFragment(Function1 function1, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 15;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 11;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            function1 = null;
        }
        if ((i & 2) != 0) {
            int i8 = 2 % 2;
            function0 = null;
        }
        this(function1, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private TransferOptionTypeBottomSheetFragment(Function1<? super SelectedTransferType, Unit> function1, Function0<Unit> function0) {
        this.IsEnabledMessageCompanion = function1;
        this.IsEnabledMessage = function0;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/transferenceoptions/TransferOptionTypeBottomSheetFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final BottomSheetTransferOptionsBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetTransferOptionsBinding bottomSheetTransferOptionsBinding = this.ColorUtils;
        Intrinsics.checkNotNull(bottomSheetTransferOptionsBinding);
        int i4 = ColorUtils + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bottomSheetTransferOptionsBinding;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r1
      0x0029: PHI (r1v5 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r1v4 kotlin.jvm.functions.Function0<kotlin.Unit>), (r1v9 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:8:0x0027, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessage(br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.TransferOptionTypeBottomSheetFragment r4, com.google.android.material.bottomsheet.BottomSheetDialog r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.TransferOptionTypeBottomSheetFragment.IsEnabledMessageCompanion
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.TransferOptionTypeBottomSheetFragment.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r4.IsEnabledMessage
            r2 = 20
            int r2 = r2 / 0
            if (r1 == 0) goto L49
            goto L29
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r4.IsEnabledMessage
            if (r1 == 0) goto L49
        L29:
            int r2 = br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.TransferOptionTypeBottomSheetFragment.IsEnabledMessageCompanion
            int r2 = r2 + 93
            int r3 = r2 % 128
            br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.TransferOptionTypeBottomSheetFragment.ColorUtils = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L41
            r1.invoke()
            int r1 = br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.TransferOptionTypeBottomSheetFragment.IsEnabledMessageCompanion
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.TransferOptionTypeBottomSheetFragment.ColorUtils = r2
            int r1 = r1 % r0
            goto L49
        L41:
            r1.invoke()
            r4 = 0
            r4.hashCode()
            throw r4
        L49:
            android.content.DialogInterface r5 = (android.content.DialogInterface) r5
            r4.onDismiss(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.TransferOptionTypeBottomSheetFragment.IsEnabledMessage(br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.TransferOptionTypeBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialog):void");
    }

    private static final void ColorUtilsCompanion(final TransferOptionTypeBottomSheetFragment transferOptionTypeBottomSheetFragment, DialogInterface dialogInterface) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transferOptionTypeBottomSheetFragment, "");
        Intrinsics.checkNotNull(dialogInterface, "");
        final BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        bottomSheetDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.TransferOptionTypeBottomSheetFragment$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface2) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TransferOptionTypeBottomSheetFragment.IsEnabledMessage(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1613017222, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1613017223, new Object[]{this.ColorUtils, bottomSheetDialog});
                int i5 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        View viewFindViewById = bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "");
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            int i2 = ColorUtils + 93;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ColorUtils + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        Dialog dialogOnCreateDialog = super.onCreateDialog(p0);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.TransferOptionTypeBottomSheetFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 43;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    TransferOptionTypeBottomSheetFragment.ColorUtils(this.IsEnabledMessageCompanion, dialogInterface);
                    throw null;
                }
                TransferOptionTypeBottomSheetFragment.ColorUtils(this.IsEnabledMessageCompanion, dialogInterface);
                int i4 = ColorUtils + 25;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    throw null;
                }
            }
        });
        BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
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
            int i2 = IsEnabledMessageCompanion + 111;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Window window = dialog.getWindow();
            if (window != null && (attributes = window.getAttributes()) != null) {
                attributes.windowAnimations = br.com.xpinc.financecomponenents.R.style.FlutterError;
                int i4 = ColorUtils + 121;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        int i6 = IsEnabledMessageCompanion + 47;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtils = BottomSheetTransferOptionsBinding.ColorUtilsCompanion(p0, p1);
        View root = IsEnabledMessage().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 44 / 0;
        }
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        IsEnabledMessage().FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.bottomsheet.transferenceoptions.TransferOptionTypeBottomSheetFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 115;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                TransferOptionTypeBottomSheetFragment.IsEnabledMessage(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 954611267, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -954611267, new Object[]{this.ColorUtilsCompanion, view});
                int i5 = IsEnabledMessage + 29;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 76 / 0;
                }
            }
        });
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final void ColorUtilsCompanion(TransferOptionTypeBottomSheetFragment transferOptionTypeBottomSheetFragment) {
        SelectedTransferType selectedTransferType;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferOptionTypeBottomSheetFragment, "");
        Function1<SelectedTransferType, Unit> function1 = transferOptionTypeBottomSheetFragment.IsEnabledMessageCompanion;
        if (function1 != null) {
            if (transferOptionTypeBottomSheetFragment.IsEnabledMessage().WakelockPlusApi.getCheckedRadioButtonId() == br.com.xpinc.financecomponenents.R.id.IsEnabledMessageCompanion) {
                int i4 = ColorUtils + 95;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    selectedTransferType = SelectedTransferType.IsEnabledMessageCompanion;
                    int i5 = 77 / 0;
                } else {
                    selectedTransferType = SelectedTransferType.IsEnabledMessageCompanion;
                }
            } else {
                selectedTransferType = SelectedTransferType.ColorUtils;
            }
            function1.invoke(selectedTransferType);
        }
        transferOptionTypeBottomSheetFragment.dismiss();
    }

    public final void ColorUtilsCompanion(FragmentManager p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.show(p0, "TransferOptionTypeBottomSheetDialog");
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            super.show(p0, "TransferOptionTypeBottomSheetDialog");
            int i3 = 91 / 0;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.ColorUtils = null;
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TransferOptionTypeBottomSheetFragment transferOptionTypeBottomSheetFragment = (TransferOptionTypeBottomSheetFragment) objArr[0];
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessage(transferOptionTypeBottomSheetFragment, bottomSheetDialog);
        if (i3 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        TransferOptionTypeBottomSheetFragment transferOptionTypeBottomSheetFragment = (TransferOptionTypeBottomSheetFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(transferOptionTypeBottomSheetFragment, view);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(TransferOptionTypeBottomSheetFragment transferOptionTypeBottomSheetFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(transferOptionTypeBottomSheetFragment);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 83;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public TransferOptionTypeBottomSheetFragment() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    static {
        int i = ToggleMessageCompanion + 109;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            int i2 = 22 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(TransferOptionTypeBottomSheetFragment transferOptionTypeBottomSheetFragment, DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(transferOptionTypeBottomSheetFragment, dialogInterface);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
    }
}
