package br.com.xpinc.stock.commonsui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.commonsui.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewBottomSheetActionsBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final BottomSheetActionItemBinding ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final BottomSheetActionItemBinding FlutterError;
    public final BottomSheetActionItemBinding IsEnabledMessage;
    public final BottomSheetActionItemBinding IsEnabledMessageCompanion;
    public final View Messages_gKt;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = WakelockPlusApi + 35;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private ViewBottomSheetActionsBinding(ConstraintLayout constraintLayout, BottomSheetActionItemBinding bottomSheetActionItemBinding, BottomSheetActionItemBinding bottomSheetActionItemBinding2, BottomSheetActionItemBinding bottomSheetActionItemBinding3, BottomSheetActionItemBinding bottomSheetActionItemBinding4, SomaTextView somaTextView, View view) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = bottomSheetActionItemBinding;
        this.IsEnabledMessage = bottomSheetActionItemBinding2;
        this.ColorUtils = bottomSheetActionItemBinding3;
        this.FlutterError = bottomSheetActionItemBinding4;
        this.ColorUtilsCompanion = somaTextView;
        this.Messages_gKt = view;
    }

    public static ViewBottomSheetActionsBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        ToggleMessage = i2 % 128;
        return ColorUtilsCompanion(layoutInflater.inflate(i2 % 2 != 0 ? R.layout.IsEnabledMessage : R.layout.IsEnabledMessage, viewGroup, false));
    }

    private static ViewBottomSheetActionsBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApiCodec;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById != null) {
            BottomSheetActionItemBinding bottomSheetActionItemBindingColorUtilsCompanion = BottomSheetActionItemBinding.ColorUtilsCompanion(viewFindChildViewById);
            i4 = R.id.ArtificialStackFrames;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i4);
            if (viewFindChildViewById2 != null) {
                BottomSheetActionItemBinding bottomSheetActionItemBindingColorUtilsCompanion2 = BottomSheetActionItemBinding.ColorUtilsCompanion(viewFindChildViewById2);
                i4 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i4);
                if (viewFindChildViewById3 != null) {
                    int i5 = ToggleMessage + 5;
                    WakelockPlusApi = i5 % 128;
                    int i6 = i5 % 2;
                    BottomSheetActionItemBinding bottomSheetActionItemBindingColorUtilsCompanion3 = BottomSheetActionItemBinding.ColorUtilsCompanion(viewFindChildViewById3);
                    i4 = R.id.WakelockPlusApiCompanioncodec2;
                    View viewFindChildViewById4 = ViewBindings.findChildViewById(view, i4);
                    if (viewFindChildViewById4 != null) {
                        BottomSheetActionItemBinding bottomSheetActionItemBindingColorUtilsCompanion4 = BottomSheetActionItemBinding.ColorUtilsCompanion(viewFindChildViewById4);
                        i4 = R.id._BOUNDARY;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                        if (somaTextView != null) {
                            int i7 = ToggleMessage + 33;
                            WakelockPlusApi = i7 % 128;
                            int i8 = i7 % 2;
                            i4 = R.id.ITrustedWebActivityCallbackDefault;
                            View viewFindChildViewById5 = ViewBindings.findChildViewById(view, i4);
                            if (viewFindChildViewById5 != null) {
                                ViewBottomSheetActionsBinding viewBottomSheetActionsBinding = new ViewBottomSheetActionsBinding((ConstraintLayout) view, bottomSheetActionItemBindingColorUtilsCompanion, bottomSheetActionItemBindingColorUtilsCompanion2, bottomSheetActionItemBindingColorUtilsCompanion3, bottomSheetActionItemBindingColorUtilsCompanion4, somaTextView, viewFindChildViewById5);
                                int i9 = WakelockPlusApi + 55;
                                ToggleMessage = i9 % 128;
                                int i10 = i9 % 2;
                                return viewBottomSheetActionsBinding;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApiCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
