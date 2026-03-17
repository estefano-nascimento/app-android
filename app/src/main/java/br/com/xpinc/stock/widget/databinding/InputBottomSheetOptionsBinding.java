package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class InputBottomSheetOptionsBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final ConstraintLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    private final ConstraintLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private InputBottomSheetOptionsBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, SomaTextView somaTextView, ImageView imageView, SomaTextView somaTextView2) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtils = constraintLayout2;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtilsCompanion = imageView;
        this.FlutterError = somaTextView2;
    }

    public static InputBottomSheetOptionsBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        ToggleMessage = i2 % 128;
        View viewInflate = i2 % 2 != 0 ? layoutInflater.inflate(R.layout.ICustomTabsCallback, viewGroup, false) : layoutInflater.inflate(R.layout.ICustomTabsCallback, viewGroup, false);
        viewGroup.addView(viewInflate);
        InputBottomSheetOptionsBinding inputBottomSheetOptionsBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i3 = WakelockPlusApi + 37;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return inputBottomSheetOptionsBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static InputBottomSheetOptionsBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i4);
        if (constraintLayout != null) {
            i4 = R.id.ICustomTabsService_Parcel;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView != null) {
                i4 = R.id.IPostMessageService;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
                if (imageView != null) {
                    int i5 = ToggleMessage + 109;
                    WakelockPlusApi = i5 % 128;
                    if (i5 % 2 != 0) {
                        i4 = R.id.MediaBrowserCompatMediaBrowserImplBase5;
                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                        if (somaTextView2 != null) {
                            return new InputBottomSheetOptionsBinding((ConstraintLayout) view, constraintLayout, somaTextView, imageView, somaTextView2);
                        }
                    } else {
                        throw null;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout IsEnabledMessage() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 != 0) {
            constraintLayout = this.IsEnabledMessage;
            int i4 = 46 / 0;
        } else {
            constraintLayout = this.IsEnabledMessage;
        }
        int i5 = i3 + 85;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
