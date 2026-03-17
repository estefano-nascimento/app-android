package br.com.xpinc.financecomponenents.bottomsheet.futureinformation;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment;
import br.com.xpinc.financecomponenents.databinding.BottomSheetFutureInformationBinding;
import br.com.xpinc.financecomponenents.databinding.FinanceViewTitleAndDescriptionBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0003R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00178CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/futureinformation/FutureInformationBottomSheetDialogFragment;", "Lbr/com/xpinc/financecomponenents/bottomsheet/roundedbottomsheet/RoundedBottomSheetDialogFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onActivityCreated", "(Landroid/os/Bundle;)V", "FlutterError", "Lbr/com/xpinc/financecomponenents/databinding/BottomSheetFutureInformationBinding;", "Lbr/com/xpinc/financecomponenents/databinding/BottomSheetFutureInformationBinding;", "ColorUtils", "ColorUtilsCompanion", "()Lbr/com/xpinc/financecomponenents/databinding/BottomSheetFutureInformationBinding;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FutureInformationBottomSheetDialogFragment extends RoundedBottomSheetDialogFragment {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private BottomSheetFutureInformationBinding ColorUtils;

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = (~((~i4) | i7)) | i9;
        int i11 = (~(i4 | i7)) | i9;
        int i12 = ~(i8 | i);
        int i13 = i + i6 + i5 + (104229478 * i2) + ((-1414784667) * i3);
        int i14 = i13 * i13;
        int i15 = ((i * (-393484327)) - 513802240) + ((-393484327) * i6) + (i10 * 23337000) + (i11 * 23337000) + (23337000 * i12) + ((-370147328) * i5) + ((-1784676352) * i2) + ((-1146093568) * i3) + ((-1043988480) * i14);
        int i16 = ((i * 256725217) - 1927268364) + (i6 * 256725217) + (i10 * 872) + (i11 * 872) + (i12 * 872) + (i5 * 256726089) + (i2 * (-1692676330)) + (i3 * (-87465523)) + (i14 * 964034560);
        return i15 + ((i16 * i16) * (-1055260672)) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/futureinformation/FutureInformationBottomSheetDialogFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final BottomSheetFutureInformationBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetFutureInformationBinding bottomSheetFutureInformationBinding = this.ColorUtils;
        Intrinsics.checkNotNull(bottomSheetFutureInformationBinding);
        int i4 = IsEnabledMessage + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return bottomSheetFutureInformationBinding;
    }

    private static final void IsEnabledMessage(FutureInformationBottomSheetDialogFragment futureInformationBottomSheetDialogFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(futureInformationBottomSheetDialogFragment, "");
            futureInformationBottomSheetDialogFragment.dismiss();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(futureInformationBottomSheetDialogFragment, "");
        futureInformationBottomSheetDialogFragment.dismiss();
        int i3 = IsEnabledMessage + 79;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final FutureInformationBottomSheetDialogFragment futureInformationBottomSheetDialogFragment = (FutureInformationBottomSheetDialogFragment) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        ViewGroup viewGroup = (ViewGroup) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        futureInformationBottomSheetDialogFragment.ColorUtils = BottomSheetFutureInformationBinding.ColorUtilsCompanion(layoutInflater, viewGroup);
        futureInformationBottomSheetDialogFragment.ColorUtilsCompanion().ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.bottomsheet.futureinformation.FutureInformationBottomSheetDialogFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 119;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                FutureInformationBottomSheetDialogFragment.IsEnabledMessageCompanion(this.ColorUtils, view);
                int i5 = ColorUtilsCompanion + 29;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        View root = futureInformationBottomSheetDialogFragment.ColorUtilsCompanion().getRoot();
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return root;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            FlutterError();
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            FlutterError();
            int i3 = 12 / 0;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.ColorUtils = null;
        int i4 = ColorUtils + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtilsCompanion(DialogInterface dialogInterface) {
        BottomSheetBehavior bottomSheetBehaviorFrom;
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNull(dialogInterface, "");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            int i5 = ColorUtils + 77;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "");
                i = 4;
            } else {
                bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "");
                i = 3;
            }
            bottomSheetBehaviorFrom.setState(i);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet.RoundedBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        Dialog dialogOnCreateDialog = super.onCreateDialog(p0);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: br.com.xpinc.financecomponenents.bottomsheet.futureinformation.FutureInformationBottomSheetDialogFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 121;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                FutureInformationBottomSheetDialogFragment.IsEnabledMessage(new Object[]{dialogInterface}, -106208781, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 106208782);
                int i5 = ColorUtils + 35;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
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
            int i2 = ColorUtils + 105;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Window window = dialog.getWindow();
            if (window != null && (attributes = window.getAttributes()) != null) {
                int i4 = IsEnabledMessage + 53;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    attributes.windowAnimations = br.com.xpinc.financecomponenents.R.style.FlutterError;
                    throw null;
                }
                attributes.windowAnimations = br.com.xpinc.financecomponenents.R.style.FlutterError;
            }
        }
        int i5 = IsEnabledMessage + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String[] stringArray = getResources().getStringArray(br.com.xpinc.financecomponenents.R.array.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(stringArray, "");
        FinanceViewTitleAndDescriptionBinding financeViewTitleAndDescriptionBinding = ColorUtilsCompanion().FlutterError;
        financeViewTitleAndDescriptionBinding.ColorUtilsCompanion(stringArray[1]);
        financeViewTitleAndDescriptionBinding.IsEnabledMessageCompanion(stringArray[0]);
        FinanceViewTitleAndDescriptionBinding financeViewTitleAndDescriptionBinding2 = ColorUtilsCompanion().ColorUtils;
        financeViewTitleAndDescriptionBinding2.ColorUtilsCompanion(stringArray[3]);
        financeViewTitleAndDescriptionBinding2.IsEnabledMessageCompanion(stringArray[2]);
        FinanceViewTitleAndDescriptionBinding financeViewTitleAndDescriptionBinding3 = ColorUtilsCompanion().IsEnabledMessage;
        financeViewTitleAndDescriptionBinding3.ColorUtilsCompanion(stringArray[5]);
        financeViewTitleAndDescriptionBinding3.IsEnabledMessageCompanion(stringArray[4]);
        FinanceViewTitleAndDescriptionBinding financeViewTitleAndDescriptionBinding4 = ColorUtilsCompanion().IsEnabledMessageCompanion;
        financeViewTitleAndDescriptionBinding4.ColorUtilsCompanion(stringArray[7]);
        financeViewTitleAndDescriptionBinding4.IsEnabledMessageCompanion(stringArray[6]);
        ColorUtilsCompanion().WakelockPlusApiCompanion.setText(stringArray[8]);
        int i4 = IsEnabledMessage + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        DialogInterface dialogInterface = (DialogInterface) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtilsCompanion(dialogInterface);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) IsEnabledMessage(new Object[]{this, p0, p1, p2}, 691894560, QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -691894560);
    }

    private static /* synthetic */ void ColorUtilsCompanion(FutureInformationBottomSheetDialogFragment futureInformationBottomSheetDialogFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(futureInformationBottomSheetDialogFragment);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 87;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(FutureInformationBottomSheetDialogFragment futureInformationBottomSheetDialogFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(futureInformationBottomSheetDialogFragment, view);
        if (i3 != 0) {
            throw null;
        }
    }
}
