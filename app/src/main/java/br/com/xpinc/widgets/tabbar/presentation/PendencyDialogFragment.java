package br.com.xpinc.widgets.tabbar.presentation;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.view.result.ActivityResultCaller;
import br.com.xpinc.widgets.tabbar.data.model.ModalPendency;
import br.com.xpinc.widgets.tabbar.databinding.ViewDependencyBottomSheetBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.jakewharton.rxbinding2.widget.RxToolbar$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u001a\u001a\u00020\u001d8\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010 \"\u0004\b!\u0010\""}, d2 = {"Lbr/com/xpinc/widgets/tabbar/presentation/PendencyDialogFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lbr/com/xpinc/widgets/tabbar/data/model/ModalPendency;", "p0", "<init>", "(Lbr/com/xpinc/widgets/tabbar/data/model/ModalPendency;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "onDismiss", "(Landroid/content/DialogInterface;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "getTheme", "()I", "ColorUtils", "Lbr/com/xpinc/widgets/tabbar/data/model/ModalPendency;", "FlutterError", "Lbr/com/xpinc/widgets/tabbar/databinding/ViewDependencyBottomSheetBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/widgets/tabbar/databinding/ViewDependencyBottomSheetBinding;", "()Lbr/com/xpinc/widgets/tabbar/databinding/ViewDependencyBottomSheetBinding;", "IsEnabledMessage", "(Lbr/com/xpinc/widgets/tabbar/databinding/ViewDependencyBottomSheetBinding;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PendencyDialogFragment extends BottomSheetDialogFragment {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ModalPendency FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public ViewDependencyBottomSheetBinding ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = i2 | i6;
        int i8 = ~((~i6) | i2);
        int i9 = ~i2;
        int i10 = i8 | (~(i9 | i3 | i6));
        int i11 = (~(i6 | i9)) | i3;
        int i12 = i2 + i3 + i4 + (2127773517 * i5) + (1026174006 * i);
        int i13 = i12 * i12;
        int i14 = (i2 * (-484454144)) + 743702528 + ((-484454144) * i3) + (i7 * (-1605095679)) + (1605095679 * i10) + ((-1605095679) * i11) + ((-2089549824) * i4) + (367263744 * i5) + ((-1434976256) * i) + (1105526784 * i13);
        int i15 = (i2 * 21308160) + 1622758390 + (i3 * 21308160) + (i7 * 947) + (i10 * (-947)) + (i11 * 947) + (i4 * 21309107) + (i5 * 1708896471) + (i * 664464834) + (i13 * 287244288);
        int i16 = i14 + (i15 * i15 * 966983680);
        return i16 != 1 ? i16 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    public PendencyDialogFragment(ModalPendency modalPendency) {
        Intrinsics.checkNotNullParameter(modalPendency, "");
        this.FlutterError = modalPendency;
    }

    private ViewDependencyBottomSheetBinding FlutterError() {
        int i = 2 % 2;
        ViewDependencyBottomSheetBinding viewDependencyBottomSheetBinding = this.ColorUtils;
        if (viewDependencyBottomSheetBinding != null) {
            int i2 = IsEnabledMessage + 67;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return viewDependencyBottomSheetBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PendencyDialogFragment pendencyDialogFragment = (PendencyDialogFragment) objArr[0];
        LayoutInflater layoutInflater = (LayoutInflater) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        pendencyDialogFragment.IsEnabledMessage(ViewDependencyBottomSheetBinding.IsEnabledMessageCompanion(pendencyDialogFragment.getLayoutInflater()));
        ConstraintLayout constraintLayoutFlutterError = pendencyDialogFragment.FlutterError().FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        ConstraintLayout constraintLayout = constraintLayoutFlutterError;
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 84 / 0;
        }
        return constraintLayout;
    }

    private static final void ColorUtils(PendencyDialogFragment pendencyDialogFragment) {
        PendencyDialogClickListener pendencyDialogClickListener;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pendencyDialogFragment, "");
        pendencyDialogFragment.dismiss();
        ActivityResultCaller parentFragment = pendencyDialogFragment.getParentFragment();
        if (parentFragment instanceof PendencyDialogClickListener) {
            int i4 = IsEnabledMessage + 85;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            pendencyDialogClickListener = (PendencyDialogClickListener) parentFragment;
        } else {
            pendencyDialogClickListener = null;
        }
        if (pendencyDialogClickListener != null) {
            int i6 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            pendencyDialogClickListener.ColorUtils(pendencyDialogFragment.FlutterError.getAction());
            int i8 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
    }

    private static final void IsEnabledMessageCompanion(PendencyDialogFragment pendencyDialogFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pendencyDialogFragment, "");
            pendencyDialogFragment.dismiss();
        } else {
            Intrinsics.checkNotNullParameter(pendencyDialogFragment, "");
            pendencyDialogFragment.dismiss();
            int i3 = 48 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ViewDependencyBottomSheetBinding viewDependencyBottomSheetBindingFlutterError = FlutterError();
        viewDependencyBottomSheetBindingFlutterError.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.widgets.tabbar.presentation.PendencyDialogFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 67;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    PendencyDialogFragment.IsEnabledMessage(this.ColorUtils, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                PendencyDialogFragment.IsEnabledMessage(this.ColorUtils, view);
                int i4 = ColorUtilsCompanion + 83;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        viewDependencyBottomSheetBindingFlutterError.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.widgets.tabbar.presentation.PendencyDialogFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 55;
                IsEnabledMessage = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    PendencyDialogFragment.IsEnabledMessageCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 1974939794, -1974939794, new Object[]{this.IsEnabledMessageCompanion, view}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion());
                    obj.hashCode();
                    throw null;
                }
                PendencyDialogFragment.IsEnabledMessageCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 1974939794, -1974939794, new Object[]{this.IsEnabledMessageCompanion, view}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion());
                int i4 = IsEnabledMessage + 35;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        viewDependencyBottomSheetBindingFlutterError.IsEnabledMessageCompanion.setText(this.FlutterError.getCloseButtonTitle());
        viewDependencyBottomSheetBindingFlutterError.ColorUtils.setText(this.FlutterError.getTitle());
        viewDependencyBottomSheetBindingFlutterError.IsEnabledMessage.setText(this.FlutterError.getDescription());
        viewDependencyBottomSheetBindingFlutterError.ColorUtilsCompanion.setText(this.FlutterError.getMainButtonTitle());
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface p0) {
        DialogInterface.OnDismissListener onDismissListener;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onDismiss(p0);
        ActivityResultCaller parentFragment = getParentFragment();
        if (!(parentFragment instanceof DialogInterface.OnDismissListener)) {
            onDismissListener = null;
        } else {
            int i2 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            onDismissListener = (DialogInterface.OnDismissListener) parentFragment;
        }
        if (onDismissListener != null) {
            onDismissListener.onDismiss(p0);
        }
        int i4 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessage(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog;
        FrameLayout frameLayout;
        ViewParent parent;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (!(dialogInterface instanceof BottomSheetDialog)) {
            bottomSheetDialog = null;
        } else {
            int i5 = i3 + 75;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        }
        if (bottomSheetDialog != null) {
            int i7 = i3 + 1;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                coordinatorLayout.hashCode();
                throw null;
            }
            frameLayout = (FrameLayout) bottomSheetDialog.findViewById(R.id.design_bottom_sheet);
        } else {
            frameLayout = null;
        }
        if (frameLayout != null) {
            parent = frameLayout.getParent();
            int i8 = ColorUtilsCompanion + 19;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        } else {
            parent = null;
        }
        coordinatorLayout = parent instanceof CoordinatorLayout ? (CoordinatorLayout) parent : null;
        if (coordinatorLayout != null) {
            coordinatorLayout.setBackgroundColor(ContextCompat.getColor(coordinatorLayout.getContext(), br.com.xpinc.widgets.tabbar.R.color.IsEnabledMessageCompanion));
            int i10 = IsEnabledMessage + 23;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        Dialog dialogOnCreateDialog = super.onCreateDialog(p0);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: br.com.xpinc.widgets.tabbar.presentation.PendencyDialogFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                PendencyDialogFragment.IsEnabledMessageCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -752403618, 752403619, new Object[]{dialogInterface}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion());
                int i5 = ColorUtils + 45;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        BottomSheetDialog bottomSheetDialog2 = bottomSheetDialog;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bottomSheetDialog2;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = br.com.xpinc.widgets.tabbar.R.style.FlutterError;
        int i5 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        DialogInterface dialogInterface = (DialogInterface) objArr[0];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(dialogInterface);
        if (i3 != 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        PendencyDialogFragment pendencyDialogFragment = (PendencyDialogFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(pendencyDialogFragment, view);
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private void IsEnabledMessage(ViewDependencyBottomSheetBinding viewDependencyBottomSheetBinding) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewDependencyBottomSheetBinding, "");
        this.ColorUtils = viewDependencyBottomSheetBinding;
        if (i3 == 0) {
            int i4 = 20 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) IsEnabledMessageCompanion(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 1729507360, -1729507358, new Object[]{this, p0, p1, p2}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion());
    }

    private static /* synthetic */ void ColorUtilsCompanion(PendencyDialogFragment pendencyDialogFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(pendencyDialogFragment);
                Callback.onClick_exit();
                int i4 = 68 / 0;
            } else {
                IsEnabledMessageCompanion(pendencyDialogFragment);
                Callback.onClick_exit();
            }
            int i5 = IsEnabledMessage + 31;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtils(PendencyDialogFragment pendencyDialogFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtils(pendencyDialogFragment);
                Callback.onClick_exit();
                int i4 = 81 / 0;
            } else {
                ColorUtils(pendencyDialogFragment);
                Callback.onClick_exit();
            }
            int i5 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(PendencyDialogFragment pendencyDialogFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(pendencyDialogFragment, view);
        int i4 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
