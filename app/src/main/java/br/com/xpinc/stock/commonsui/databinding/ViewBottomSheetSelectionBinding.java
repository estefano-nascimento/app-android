package br.com.xpinc.stock.commonsui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.commonsui.R;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewBottomSheetSelectionBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaLoadingButton ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final View IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutColorUtils;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 49;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutColorUtils = ColorUtils();
            int i3 = 87 / 0;
        } else {
            constraintLayoutColorUtils = ColorUtils();
        }
        int i4 = Messages_gKt + 33;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private ViewBottomSheetSelectionBinding(ConstraintLayout constraintLayout, SomaLoadingButton somaLoadingButton, RecyclerView recyclerView, SomaTextView somaTextView, View view) {
        this.ColorUtilsCompanion = constraintLayout;
        this.ColorUtils = somaLoadingButton;
        this.IsEnabledMessageCompanion = recyclerView;
        this.FlutterError = somaTextView;
        this.IsEnabledMessage = view;
    }

    public static ViewBottomSheetSelectionBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ViewBottomSheetSelectionBinding viewBottomSheetSelectionBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.Messages_gKt, viewGroup, false));
        int i4 = Messages_gKt + 45;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 70 / 0;
        }
        return viewBottomSheetSelectionBindingColorUtilsCompanion;
    }

    private static ViewBottomSheetSelectionBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.FlutterError;
        SomaLoadingButton somaLoadingButton = (SomaLoadingButton) ViewBindings.findChildViewById(view, i2);
        if (somaLoadingButton != null) {
            int i3 = WakelockPlusApiCompanion + 101;
            Messages_gKt = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                i2 = R.id.ICustomTabsCallbackDefault;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
                if (recyclerView != null) {
                    i2 = R.id.ICustomTabsCallback_Parcel;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView != null) {
                        int i4 = Messages_gKt + 35;
                        WakelockPlusApiCompanion = i4 % 128;
                        if (i4 % 2 != 0) {
                            i2 = R.id.ITrustedWebActivityCallbackDefault;
                            View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
                            if (viewFindChildViewById != null) {
                                return new ViewBottomSheetSelectionBinding((ConstraintLayout) view, somaLoadingButton, recyclerView, somaTextView, viewFindChildViewById);
                            }
                        } else {
                            ViewBindings.findChildViewById(view, R.id.ITrustedWebActivityCallbackDefault);
                            obj.hashCode();
                            throw null;
                        }
                    }
                }
            } else {
                obj.hashCode();
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
