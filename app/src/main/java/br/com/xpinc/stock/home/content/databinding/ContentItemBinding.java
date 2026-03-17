package br.com.xpinc.stock.home.content.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.home.content.R;
import com.xpinc.soma.cards.somacardimage.SomaCardImageSM;

/* JADX INFO: loaded from: classes3.dex */
public final class ContentItemBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final SomaCardImageSM ColorUtilsCompanion;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutIsEnabledMessage;
        }
        throw null;
    }

    private ContentItemBinding(ConstraintLayout constraintLayout, SomaCardImageSM somaCardImageSM) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtilsCompanion = somaCardImageSM;
    }

    public static ContentItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        return ColorUtilsCompanion(layoutInflater.inflate(i2 % 2 != 0 ? R.layout.IsEnabledMessage : R.layout.IsEnabledMessage, viewGroup, false));
    }

    private static ContentItemBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessageCompanion;
        SomaCardImageSM somaCardImageSM = (SomaCardImageSM) ViewBindings.findChildViewById(view, i4);
        if (somaCardImageSM != null) {
            ContentItemBinding contentItemBinding = new ContentItemBinding((ConstraintLayout) view, somaCardImageSM);
            int i5 = FlutterError + 33;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return contentItemBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
