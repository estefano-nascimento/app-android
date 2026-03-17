package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class ServiceDialogBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final AppCompatImageView ColorUtils;
    public final LinkText ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    private final LinearLayoutCompat Messages_gKt;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        LinearLayoutCompat linearLayoutCompatColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 83 / 0;
        }
        return linearLayoutCompatColorUtils;
    }

    private ServiceDialogBinding(LinearLayoutCompat linearLayoutCompat, SomaTextView somaTextView, LinkText linkText, SomaTextView somaTextView2, AppCompatImageView appCompatImageView, SomaTextView somaTextView3) {
        this.Messages_gKt = linearLayoutCompat;
        this.FlutterError = somaTextView;
        this.ColorUtilsCompanion = linkText;
        this.IsEnabledMessageCompanion = somaTextView2;
        this.ColorUtils = appCompatImageView;
        this.IsEnabledMessage = somaTextView3;
    }

    public static ServiceDialogBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsService_Parcel, viewGroup, false);
        viewGroup.addView(viewInflate);
        ServiceDialogBinding serviceDialogBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = WakelockPlusApi + 65;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return serviceDialogBindingIsEnabledMessage;
        }
        throw null;
    }

    private static ServiceDialogBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id._BOUNDARY;
        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
        if (somaTextView != null) {
            i4 = R.id.MediaBrowserCompatCallbackHandler;
            LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i4);
            if (linkText != null) {
                i4 = R.id.MediaBrowserCompatMediaBrowserImplBase;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                if (somaTextView2 != null) {
                    i4 = R.id.MediaBrowserCompatMediaBrowserImplBase1;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i4);
                    if (appCompatImageView != null) {
                        i4 = R.id.MediaBrowserCompatMediaItem1;
                        SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                        if (somaTextView3 != null) {
                            ServiceDialogBinding serviceDialogBinding = new ServiceDialogBinding((LinearLayoutCompat) view, somaTextView, linkText, somaTextView2, appCompatImageView, somaTextView3);
                            int i5 = ToggleMessageCompanion + 21;
                            WakelockPlusApi = i5 % 128;
                            if (i5 % 2 != 0) {
                                return serviceDialogBinding;
                            }
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private LinearLayoutCompat ColorUtils() {
        LinearLayoutCompat linearLayoutCompat;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 71;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 != 0) {
            linearLayoutCompat = this.Messages_gKt;
            int i4 = 79 / 0;
        } else {
            linearLayoutCompat = this.Messages_gKt;
        }
        int i5 = i3 + 69;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return linearLayoutCompat;
        }
        throw null;
    }
}
