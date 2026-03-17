package br.com.xpinc.stock.widget.xpviewcomponents;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import br.com.xpinc.stock.widget.R;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.xpinc.soma.utils.ContextExtensionKt;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.HasAndroidInjector;
import dagger.android.support.AndroidSupportInjection;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00128\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/DaggerBottomSheetDialogFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Ldagger/android/HasAndroidInjector;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/Context;", "", "onAttach", "(Landroid/content/Context;)V", "Ldagger/android/AndroidInjector;", "", "androidInjector", "()Ldagger/android/AndroidInjector;", "Ldagger/android/DispatchingAndroidInjector;", "mChildFragmentInjector", "Ldagger/android/DispatchingAndroidInjector;", "getMChildFragmentInjector", "()Ldagger/android/DispatchingAndroidInjector;", "setMChildFragmentInjector", "(Ldagger/android/DispatchingAndroidInjector;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class DaggerBottomSheetDialogFragment extends BottomSheetDialogFragment implements HasAndroidInjector {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    @Inject
    public DispatchingAndroidInjector<Object> mChildFragmentInjector;

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        Context contextRequireContext = requireContext();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(contextRequireContext, ContextExtensionKt.ToggleMessage(contextRequireContext2, R.attr.Messages_gKt).resourceId);
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return bottomSheetDialog;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final DispatchingAndroidInjector<Object> getMChildFragmentInjector() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.mChildFragmentInjector;
        if (dispatchingAndroidInjector == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i3 + 33;
        FlutterError = i7 % 128;
        if (i7 % 2 != 0) {
            return dispatchingAndroidInjector;
        }
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            AndroidSupportInjection.ColorUtilsCompanion(this);
            super.onAttach(p0);
            int i3 = 62 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            AndroidSupportInjection.ColorUtilsCompanion(this);
            super.onAttach(p0);
        }
        int i4 = FlutterError + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
    }

    @Override // dagger.android.HasAndroidInjector
    public AndroidInjector<Object> androidInjector() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DispatchingAndroidInjector<Object> mChildFragmentInjector = getMChildFragmentInjector();
        int i4 = FlutterError + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return mChildFragmentInjector;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setMChildFragmentInjector(DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dispatchingAndroidInjector, "");
        this.mChildFragmentInjector = dispatchingAndroidInjector;
        int i4 = ColorUtilsCompanion + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
