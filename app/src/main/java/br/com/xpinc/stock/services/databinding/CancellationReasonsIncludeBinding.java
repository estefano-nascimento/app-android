package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class CancellationReasonsIncludeBinding implements ViewBinding {
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final SomaInputLayout ColorUtils;
    public final SomaDialog ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaEditText IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    private final ConstraintLayout ToggleMessage;
    public final RecyclerView ToggleMessageCompanion;
    public final NestedScrollView WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 17;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private CancellationReasonsIncludeBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaDialog somaDialog, SomaEditText somaEditText, SomaInputLayout somaInputLayout, SomaTextView somaTextView2, RecyclerView recyclerView, NestedScrollView nestedScrollView, SomaTextView somaTextView3) {
        this.ToggleMessage = constraintLayout;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtilsCompanion = somaDialog;
        this.IsEnabledMessageCompanion = somaEditText;
        this.ColorUtils = somaInputLayout;
        this.FlutterError = somaTextView2;
        this.ToggleMessageCompanion = recyclerView;
        this.WakelockPlusApi = nestedScrollView;
        this.Messages_gKt = somaTextView3;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.services.databinding.CancellationReasonsIncludeBinding IsEnabledMessage(android.view.View r13) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.databinding.CancellationReasonsIncludeBinding.IsEnabledMessage(android.view.View):br.com.xpinc.stock.services.databinding.CancellationReasonsIncludeBinding");
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 11;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            constraintLayout = this.ToggleMessage;
            int i4 = 4 / 0;
        } else {
            constraintLayout = this.ToggleMessage;
        }
        int i5 = i2 + 109;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
