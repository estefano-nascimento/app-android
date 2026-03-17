package br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.biometric.base.BaseBiometryAuthDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/roundedbottomsheet/BaseMvvmRoundedBottomSheetDialogBiometryFragment;", "Lbr/com/xpinc/financecomponenents/biometric/base/BaseBiometryAuthDialogFragment;", "<init>", "()V", "", "getTheme", "()I", "Landroid/os/Bundle;", "p0", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseMvvmRoundedBottomSheetDialogBiometryFragment extends BaseBiometryAuthDialogFragment {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 19;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.style.ColorUtils;
            int i4 = 18 / 0;
        } else {
            i = R.style.ColorUtils;
        }
        int i5 = FlutterError + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return i;
        }
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return bottomSheetDialog;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
