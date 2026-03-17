package br.com.xpinc.stock.home.content.databinding;

import android.view.View;
import android.widget.HorizontalScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.content.R;
import com.xpinc.soma.cards.somacardimage.SomaCardImageSM;

/* JADX INFO: loaded from: classes3.dex */
public final class ContentErrorBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    public final HorizontalScrollView ColorUtils;
    public final SomaCardImageSM ColorUtilsCompanion;
    public final SomaCardImageSM FlutterError;
    private final HorizontalScrollView IsEnabledMessage;
    public final SomaCardImageSM IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        HorizontalScrollView horizontalScrollViewColorUtils = ColorUtils();
        int i4 = WakelockPlusApi + 73;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return horizontalScrollViewColorUtils;
        }
        throw null;
    }

    private ContentErrorBinding(HorizontalScrollView horizontalScrollView, HorizontalScrollView horizontalScrollView2, SomaCardImageSM somaCardImageSM, SomaCardImageSM somaCardImageSM2, SomaCardImageSM somaCardImageSM3) {
        this.IsEnabledMessage = horizontalScrollView;
        this.ColorUtils = horizontalScrollView2;
        this.ColorUtilsCompanion = somaCardImageSM;
        this.IsEnabledMessageCompanion = somaCardImageSM2;
        this.FlutterError = somaCardImageSM3;
    }

    public static ContentErrorBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) view;
        int i4 = R.id.IsEnabledMessage;
        SomaCardImageSM somaCardImageSM = (SomaCardImageSM) ViewBindings.findChildViewById(view, i4);
        if (somaCardImageSM != null) {
            int i5 = WakelockPlusApi + 99;
            ToggleMessage = i5 % 128;
            if (i5 % 2 != 0) {
                i4 = R.id.ToggleMessage;
                SomaCardImageSM somaCardImageSM2 = (SomaCardImageSM) ViewBindings.findChildViewById(view, i4);
                if (somaCardImageSM2 != null) {
                    i4 = R.id.WakelockPlusApiCompanion;
                    SomaCardImageSM somaCardImageSM3 = (SomaCardImageSM) ViewBindings.findChildViewById(view, i4);
                    if (somaCardImageSM3 != null) {
                        return new ContentErrorBinding(horizontalScrollView, horizontalScrollView, somaCardImageSM, somaCardImageSM2, somaCardImageSM3);
                    }
                }
            } else {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private HorizontalScrollView ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
