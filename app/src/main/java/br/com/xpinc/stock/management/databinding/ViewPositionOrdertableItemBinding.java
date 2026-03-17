package br.com.xpinc.stock.management.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.management.R;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewPositionOrdertableItemBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;
    public final SomaTextView ColorUtils;
    public final SomaCheckBox ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final CardView IsEnabledMessageCompanion;
    public final View ToggleMessageCompanion;
    private final CardView WakelockPlusApi;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        CardView cardViewIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessage + 109;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return cardViewIsEnabledMessageCompanion;
        }
        throw null;
    }

    private ViewPositionOrdertableItemBinding(CardView cardView, SomaCheckBox somaCheckBox, CardView cardView2, ImageView imageView, ConstraintLayout constraintLayout, SomaTextView somaTextView, View view) {
        this.WakelockPlusApi = cardView;
        this.ColorUtilsCompanion = somaCheckBox;
        this.IsEnabledMessageCompanion = cardView2;
        this.FlutterError = imageView;
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtils = somaTextView;
        this.ToggleMessageCompanion = view;
    }

    public static ViewPositionOrdertableItemBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 95;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ICustomTabsCallbackStub;
            z = true;
        } else {
            i = R.layout.ICustomTabsCallbackStub;
            z = false;
        }
        ViewPositionOrdertableItemBinding viewPositionOrdertableItemBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(i, viewGroup, z));
        int i4 = WakelockPlusApiCompanion + 13;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return viewPositionOrdertableItemBindingIsEnabledMessage;
        }
        throw null;
    }

    private static ViewPositionOrdertableItemBinding IsEnabledMessage(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessageCompanion;
        SomaCheckBox somaCheckBox = (SomaCheckBox) ViewBindings.findChildViewById(view, i4);
        if (somaCheckBox != null) {
            CardView cardView = (CardView) view;
            i4 = R.id.ToggleMessageCompanion;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
            if (imageView != null) {
                i4 = R.id.ICustomTabsCallback_Parcel;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i4);
                if (constraintLayout != null) {
                    i4 = R.id.ICustomTabsServiceStub;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                    if (somaTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i4 = R.id.IPostMessageServiceStub))) != null) {
                        ViewPositionOrdertableItemBinding viewPositionOrdertableItemBinding = new ViewPositionOrdertableItemBinding(cardView, somaCheckBox, cardView, imageView, constraintLayout, somaTextView, viewFindChildViewById);
                        int i5 = ToggleMessage + 15;
                        WakelockPlusApiCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        return viewPositionOrdertableItemBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private CardView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        CardView cardView = this.WakelockPlusApi;
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        return cardView;
    }
}
