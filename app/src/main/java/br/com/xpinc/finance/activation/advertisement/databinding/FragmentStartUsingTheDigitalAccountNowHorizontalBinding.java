package br.com.xpinc.finance.activation.advertisement.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.finance.activation.advertisement.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentStartUsingTheDigitalAccountNowHorizontalBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    public final LinkText ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    private final ScrollView ToggleMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FragmentStartUsingTheDigitalAccountNowHorizontalBinding(ScrollView scrollView, ConstraintLayout constraintLayout, ImageView imageView, LinkText linkText, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ToggleMessage = scrollView;
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = imageView;
        this.ColorUtils = linkText;
        this.IsEnabledMessageCompanion = somaTextView;
        this.FlutterError = somaTextView2;
    }

    public static FragmentStartUsingTheDigitalAccountNowHorizontalBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FragmentStartUsingTheDigitalAccountNowHorizontalBinding fragmentStartUsingTheDigitalAccountNowHorizontalBindingFlutterError = FlutterError(layoutInflater);
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        int i5 = WakelockPlusApi + 91;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return fragmentStartUsingTheDigitalAccountNowHorizontalBindingFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static FragmentStartUsingTheDigitalAccountNowHorizontalBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FragmentStartUsingTheDigitalAccountNowHorizontalBinding fragmentStartUsingTheDigitalAccountNowHorizontalBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.WakelockPlusApiCodec, (ViewGroup) null, false));
        int i4 = WakelockPlusApi + 21;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return fragmentStartUsingTheDigitalAccountNowHorizontalBindingIsEnabledMessage;
        }
        throw null;
    }

    private static FragmentStartUsingTheDigitalAccountNowHorizontalBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.FlutterError;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i4);
        if (constraintLayout != null) {
            int i5 = Messages_gKt + 115;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 != 0) {
                i4 = R.id.ColorUtils;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
                if (imageView != null) {
                    i4 = R.id.IsEnabledMessage;
                    LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i4);
                    if (linkText != null) {
                        i4 = R.id.Messages_gKt;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                        if (somaTextView != null) {
                            i4 = R.id.WakelockPlusApiCompanion;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                            if (somaTextView2 != null) {
                                return new FragmentStartUsingTheDigitalAccountNowHorizontalBinding((ScrollView) view, constraintLayout, imageView, linkText, somaTextView, somaTextView2);
                            }
                        }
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

    public final ScrollView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        ScrollView scrollView = this.ToggleMessage;
        int i4 = i3 + 111;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return scrollView;
        }
        obj.hashCode();
        throw null;
    }
}
