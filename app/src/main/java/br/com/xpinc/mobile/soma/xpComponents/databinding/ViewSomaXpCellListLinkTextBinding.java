package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpCellListLinkTextBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private final ConstraintLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final LinkText IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewSomaXpCellListLinkTextBinding(ConstraintLayout constraintLayout, LinkText linkText, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessage = linkText;
        this.FlutterError = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
    }

    public static ViewSomaXpCellListLinkTextBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 5;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ICustomTabsCallbackStubProxy;
            z = true;
        } else {
            i = R.layout.ICustomTabsCallbackStubProxy;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        return FlutterError(viewInflate);
    }

    private static ViewSomaXpCellListLinkTextBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = R.id.ICustomTabsServiceDefault;
        LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i2);
        if (linkText != null) {
            int i3 = Messages_gKt + 125;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ITrustedWebActivityCallbackStubProxy;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                int i5 = Messages_gKt + 59;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
                i2 = R.id.ITrustedWebActivityService_Parcel;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView2 != null) {
                    return new ViewSomaXpCellListLinkTextBinding((ConstraintLayout) view, linkText, somaTextView, somaTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        if (i3 != 0) {
            int i4 = 0 / 0;
        }
        return constraintLayout;
    }
}
