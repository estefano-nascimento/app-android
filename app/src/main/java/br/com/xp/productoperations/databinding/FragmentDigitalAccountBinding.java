package br.com.xp.productoperations.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.productoperations.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentDigitalAccountBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final ConstraintLayout ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i3 = ColorUtils + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutFlutterError;
    }

    private FragmentDigitalAccountBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaTextView somaTextView) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = somaButton;
        this.IsEnabledMessage = somaTextView;
    }

    public static FragmentDigitalAccountBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FragmentDigitalAccountBinding fragmentDigitalAccountBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.WakelockPlusApiCompanion, viewGroup, false));
        int i4 = FlutterError + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentDigitalAccountBindingFlutterError;
        }
        throw null;
    }

    private static FragmentDigitalAccountBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = R.id.ToggleMessage;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
        if (somaButton != null) {
            int i3 = ColorUtils + 13;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            i2 = R.id.ITrustedWebActivityServiceStubProxy;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                FragmentDigitalAccountBinding fragmentDigitalAccountBinding = new FragmentDigitalAccountBinding((ConstraintLayout) view, somaButton, somaTextView);
                int i4 = FlutterError + 83;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return fragmentDigitalAccountBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i4 = i3 + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
