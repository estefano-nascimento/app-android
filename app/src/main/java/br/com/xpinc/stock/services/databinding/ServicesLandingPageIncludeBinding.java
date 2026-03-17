package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class ServicesLandingPageIncludeBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    private final ConstraintLayout ColorUtils;
    public final RecyclerView ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = FlutterError + 61;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private ServicesLandingPageIncludeBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = recyclerView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.IsEnabledMessage = somaTextView2;
    }

    public static ServicesLandingPageIncludeBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = R.id.IEngagementSignalsCallbackStubProxy;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i3);
            if (recyclerView != null) {
                i3 = R.id.ITrustedWebActivityService_Parcel;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView != null) {
                    int i4 = ToggleMessageCompanion + 43;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    i3 = R.id.ITrustedWebActivityServiceStub;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                    if (somaTextView2 != null) {
                        return new ServicesLandingPageIncludeBinding((ConstraintLayout) view, recyclerView, somaTextView, somaTextView2);
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i5 = i2 + 79;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
