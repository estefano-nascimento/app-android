package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class BottomSheetDialogBinding implements ViewBinding {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public final View ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final LinkText IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    private final LinearLayout Messages_gKt;
    public final SomaButton ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaProgressView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 57;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayoutFlutterError = FlutterError();
        int i3 = WakelockPlusApiCompanioncodec2 + 27;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutFlutterError;
    }

    private BottomSheetDialogBinding(LinearLayout linearLayout, SomaButton somaButton, SomaTextView somaTextView, ConstraintLayout constraintLayout, View view, LinkText linkText, SomaButton somaButton2, SomaProgressView somaProgressView, SomaTextView somaTextView2) {
        this.Messages_gKt = linearLayout;
        this.IsEnabledMessageCompanion = somaButton;
        this.FlutterError = somaTextView;
        this.ColorUtilsCompanion = constraintLayout;
        this.ColorUtils = view;
        this.IsEnabledMessage = linkText;
        this.ToggleMessage = somaButton2;
        this.WakelockPlusApiCompanion = somaProgressView;
        this.ToggleMessageCompanion = somaTextView2;
    }

    public static BottomSheetDialogBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetDialogBinding bottomSheetDialogBindingFlutterError = FlutterError(layoutInflater);
        int i4 = WakelockPlusApiCompanioncodec2 + 119;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return bottomSheetDialogBindingFlutterError;
    }

    private static BottomSheetDialogBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        BottomSheetDialogBinding bottomSheetDialogBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.FlutterError, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCompanioncodec2 + 59;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return bottomSheetDialogBindingColorUtils;
    }

    private static BottomSheetDialogBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = R.id.ToggleMessageCompanion;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i2);
        if (somaButton != null) {
            int i3 = WakelockPlusApi + 117;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id._BOUNDARY;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                int i5 = WakelockPlusApiCompanioncodec2 + 41;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
                i2 = R.id.ICustomTabsServiceStub;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i2);
                if (constraintLayout != null) {
                    int i7 = WakelockPlusApiCompanioncodec2 + 1;
                    WakelockPlusApi = i7 % 128;
                    if (i7 % 2 != 0) {
                        ViewBindings.findChildViewById(view, R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21);
                        throw null;
                    }
                    i2 = R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
                    View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
                    if (viewFindChildViewById != null) {
                        i2 = R.id.MediaBrowserCompatCustomActionResultReceiver;
                        LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i2);
                        if (linkText != null) {
                            int i8 = WakelockPlusApiCompanioncodec2 + 77;
                            WakelockPlusApi = i8 % 128;
                            int i9 = i8 % 2;
                            i2 = R.id.MediaBrowserCompatMediaBrowserImplApi21;
                            SomaButton somaButton2 = (SomaButton) ViewBindings.findChildViewById(view, i2);
                            if (somaButton2 != null) {
                                i2 = R.id.MediaBrowserCompatMediaBrowserImplApi216;
                                SomaProgressView somaProgressView = (SomaProgressView) ViewBindings.findChildViewById(view, i2);
                                if (somaProgressView != null) {
                                    int i10 = WakelockPlusApi + 33;
                                    WakelockPlusApiCompanioncodec2 = i10 % 128;
                                    if (i10 % 2 == 0) {
                                        throw null;
                                    }
                                    i2 = R.id.MediaBrowserCompatMediaItem1;
                                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                    if (somaTextView2 != null) {
                                        BottomSheetDialogBinding bottomSheetDialogBinding = new BottomSheetDialogBinding((LinearLayout) view, somaButton, somaTextView, constraintLayout, viewFindChildViewById, linkText, somaButton2, somaProgressView, somaTextView2);
                                        int i11 = WakelockPlusApiCompanioncodec2 + 59;
                                        WakelockPlusApi = i11 % 128;
                                        int i12 = i11 % 2;
                                        return bottomSheetDialogBinding;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.Messages_gKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
