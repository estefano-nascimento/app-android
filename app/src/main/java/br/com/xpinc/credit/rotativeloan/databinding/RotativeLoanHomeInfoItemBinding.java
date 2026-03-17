package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanHomeInfoItemBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final ConstraintLayout ColorUtils;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 99;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return constraintLayoutColorUtilsCompanion;
        }
        throw null;
    }

    private RotativeLoanHomeInfoItemBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView) {
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public static RotativeLoanHomeInfoItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanHomeInfoItemBinding rotativeLoanHomeInfoItemBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.ICustomTabsCallbackStub, viewGroup, false));
        int i4 = IsEnabledMessage + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanHomeInfoItemBindingFlutterError;
    }

    private static RotativeLoanHomeInfoItemBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ITrustedWebActivityService;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
        if (somaTextView != null) {
            RotativeLoanHomeInfoItemBinding rotativeLoanHomeInfoItemBinding = new RotativeLoanHomeInfoItemBinding((ConstraintLayout) view, somaTextView);
            int i5 = FlutterError + 101;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return rotativeLoanHomeInfoItemBinding;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i4 = i3 + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayout;
        }
        obj.hashCode();
        throw null;
    }
}
