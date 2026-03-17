package br.com.xpinc.stock.commonsui.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.commonsui.R;
import com.xpinc.soma.toggles.SomaRadioButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class BottomSheetActionItemBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    public final SomaRadioButton ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final View IsEnabledMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private BottomSheetActionItemBinding(ConstraintLayout constraintLayout, SomaRadioButton somaRadioButton, View view, ImageView imageView, ConstraintLayout constraintLayout2, SomaTextView somaTextView) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.ColorUtils = somaRadioButton;
        this.IsEnabledMessageCompanion = view;
        this.ColorUtilsCompanion = imageView;
        this.IsEnabledMessage = constraintLayout2;
        this.FlutterError = somaTextView;
    }

    public static BottomSheetActionItemBinding ColorUtilsCompanion(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id.Messages_gKt;
        SomaRadioButton somaRadioButton = (SomaRadioButton) ViewBindings.findChildViewById(view, i2);
        if (somaRadioButton != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.WakelockPlusApiCompanion))) != null) {
            int i3 = ToggleMessage + 45;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.WakelockPlusApi;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                int i5 = ToggleMessage + 99;
                Messages_gKt = i5 % 128;
                Object obj = null;
                if (i5 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i2 = R.id.ICustomTabsService;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView != null) {
                    BottomSheetActionItemBinding bottomSheetActionItemBinding = new BottomSheetActionItemBinding(constraintLayout, somaRadioButton, viewFindChildViewById, imageView, constraintLayout, somaTextView);
                    int i6 = Messages_gKt + 67;
                    ToggleMessage = i6 % 128;
                    if (i6 % 2 == 0) {
                        return bottomSheetActionItemBinding;
                    }
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 35;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        int i5 = i2 + 77;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }
}
