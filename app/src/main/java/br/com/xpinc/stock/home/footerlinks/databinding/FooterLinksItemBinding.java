package br.com.xpinc.stock.home.footerlinks.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.footerlinks.R;
import com.xpinc.soma.cells.cell.SomaCell;

/* JADX INFO: loaded from: classes3.dex */
public final class FooterLinksItemBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final ConstraintLayout ColorUtilsCompanion;
    public final SomaCell IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private FooterLinksItemBinding(ConstraintLayout constraintLayout, SomaCell somaCell) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = somaCell;
    }

    public static FooterLinksItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FooterLinksItemBinding footerLinksItemBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.IsEnabledMessage, viewGroup, false));
        int i4 = FlutterError + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return footerLinksItemBindingIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static FooterLinksItemBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessageCompanion;
        SomaCell somaCell = (SomaCell) ViewBindings.findChildViewById(view, i4);
        if (somaCell != null) {
            FooterLinksItemBinding footerLinksItemBinding = new FooterLinksItemBinding((ConstraintLayout) view, somaCell);
            int i5 = ColorUtils + 5;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return footerLinksItemBinding;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout FlutterError() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            constraintLayout = this.ColorUtilsCompanion;
            int i4 = 29 / 0;
        } else {
            constraintLayout = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
