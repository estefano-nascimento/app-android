package br.com.xpinc.stock.home.serviceswidget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.serviceswidget.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ServicesWidgetFragmentBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    public final ServicesWidgetLoadingBinding ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final RecyclerView FlutterError;
    public final ServicesWidgetErrorBinding IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils();
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i3 = Messages_gKt + 119;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return constraintLayoutColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private ServicesWidgetFragmentBinding(ConstraintLayout constraintLayout, ServicesWidgetErrorBinding servicesWidgetErrorBinding, ServicesWidgetLoadingBinding servicesWidgetLoadingBinding, RecyclerView recyclerView, SomaTextView somaTextView) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = servicesWidgetErrorBinding;
        this.ColorUtils = servicesWidgetLoadingBinding;
        this.FlutterError = recyclerView;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public static ServicesWidgetFragmentBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetFragmentBinding servicesWidgetFragmentBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false));
        int i4 = Messages_gKt + 61;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return servicesWidgetFragmentBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ServicesWidgetFragmentBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.FlutterError;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById != null) {
            int i5 = WakelockPlusApi + 93;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            ServicesWidgetErrorBinding servicesWidgetErrorBindingColorUtilsCompanion = ServicesWidgetErrorBinding.ColorUtilsCompanion(viewFindChildViewById);
            i4 = R.id.ToggleMessage;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i4);
            if (viewFindChildViewById2 != null) {
                ServicesWidgetLoadingBinding servicesWidgetLoadingBindingFlutterError = ServicesWidgetLoadingBinding.FlutterError(viewFindChildViewById2);
                i4 = R.id.WakelockPlusApiCompanion;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i4);
                if (recyclerView != null) {
                    i4 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                    if (somaTextView != null) {
                        ServicesWidgetFragmentBinding servicesWidgetFragmentBinding = new ServicesWidgetFragmentBinding((ConstraintLayout) view, servicesWidgetErrorBindingColorUtilsCompanion, servicesWidgetLoadingBindingFlutterError, recyclerView, somaTextView);
                        int i7 = WakelockPlusApi + 21;
                        Messages_gKt = i7 % 128;
                        int i8 = i7 % 2;
                        return servicesWidgetFragmentBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 107;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 79;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
