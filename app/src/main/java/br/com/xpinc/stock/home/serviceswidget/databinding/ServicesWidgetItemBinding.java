package br.com.xpinc.stock.home.serviceswidget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.serviceswidget.R;
import com.xpinc.soma.cards.SomaCardService;

/* JADX INFO: loaded from: classes3.dex */
public final class ServicesWidgetItemBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ConstraintLayout ColorUtilsCompanion;
    public final SomaCardService FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ServicesWidgetItemBinding(ConstraintLayout constraintLayout, SomaCardService somaCardService) {
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = somaCardService;
    }

    public static ServicesWidgetItemBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ServicesWidgetItemBinding servicesWidgetItemBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false));
        int i4 = ColorUtils + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return servicesWidgetItemBindingIsEnabledMessage;
    }

    private static ServicesWidgetItemBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.WakelockPlusApi;
        SomaCardService somaCardService = (SomaCardService) ViewBindings.findChildViewById(view, i4);
        if (somaCardService != null) {
            ServicesWidgetItemBinding servicesWidgetItemBinding = new ServicesWidgetItemBinding((ConstraintLayout) view, somaCardService);
            int i5 = ColorUtils + 9;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return servicesWidgetItemBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
