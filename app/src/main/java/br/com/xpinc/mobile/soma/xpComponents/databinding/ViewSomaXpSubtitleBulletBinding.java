package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewSomaXpSubtitleBulletBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final LinearLayout ColorUtils;
    public final SomaTextView FlutterError;
    public final ImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return linearLayoutFlutterError;
        }
        throw null;
    }

    private ViewSomaXpSubtitleBulletBinding(LinearLayout linearLayout, ImageView imageView, SomaTextView somaTextView) {
        this.ColorUtils = linearLayout;
        this.IsEnabledMessageCompanion = imageView;
        this.FlutterError = somaTextView;
    }

    public static ViewSomaXpSubtitleBulletBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.IPostMessageServiceStubProxy, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpSubtitleBulletBinding viewSomaXpSubtitleBulletBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 88 / 0;
        }
        return viewSomaXpSubtitleBulletBindingIsEnabledMessage;
    }

    private static ViewSomaXpSubtitleBulletBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id._CREATION;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            int i3 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ITrustedWebActivityServiceStub;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                ViewSomaXpSubtitleBulletBinding viewSomaXpSubtitleBulletBinding = new ViewSomaXpSubtitleBulletBinding((LinearLayout) view, imageView, somaTextView);
                int i5 = IsEnabledMessage + 9;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return viewSomaXpSubtitleBulletBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayout = this.ColorUtils;
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        return linearLayout;
    }
}
