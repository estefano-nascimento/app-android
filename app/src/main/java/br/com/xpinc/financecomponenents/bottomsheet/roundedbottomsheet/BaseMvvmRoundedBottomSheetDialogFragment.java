package br.com.xpinc.financecomponenents.bottomsheet.roundedbottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.mobile.commons.base.BaseMvvmDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/roundedbottomsheet/BaseMvvmRoundedBottomSheetDialogFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmDialogFragment;", "<init>", "()V", "", "getTheme", "()I", "Landroid/os/Bundle;", "p0", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseMvvmRoundedBottomSheetDialogFragment extends BaseMvvmDialogFragment {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.style.ColorUtils;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = R.style.ColorUtils;
        int i5 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), getTheme());
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bottomSheetDialog;
    }
}
