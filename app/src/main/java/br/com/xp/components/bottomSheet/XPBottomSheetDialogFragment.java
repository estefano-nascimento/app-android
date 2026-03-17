package br.com.xp.components.bottomSheet;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import br.com.xp.xpviewcomponents.R;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import dagger.android.support.DaggerDialogFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/components/bottomSheet/XPBottomSheetDialogFragment;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class XPBottomSheetDialogFragment extends DaggerDialogFragment {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context, R.style.ColorUtils);
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return bottomSheetDialog;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
