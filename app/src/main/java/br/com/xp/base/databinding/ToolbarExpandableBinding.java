package br.com.xp.base.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.base.R;
import br.com.xp.xpviewcomponents.databinding.ToolbarBlackBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class ToolbarExpandableBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    public final ProgressBar ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final RecyclerView IsEnabledMessage;
    public final ToolbarBlackBinding IsEnabledMessageCompanion;
    private final RelativeLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RelativeLayout relativeLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 76 / 0;
        }
        return relativeLayoutIsEnabledMessageCompanion;
    }

    private ToolbarExpandableBinding(RelativeLayout relativeLayout, RecyclerView recyclerView, LinearLayout linearLayout, ProgressBar progressBar, ToolbarBlackBinding toolbarBlackBinding, AppCompatImageView appCompatImageView) {
        this.WakelockPlusApiCompanion = relativeLayout;
        this.IsEnabledMessage = recyclerView;
        this.ColorUtilsCompanion = linearLayout;
        this.ColorUtils = progressBar;
        this.IsEnabledMessageCompanion = toolbarBlackBinding;
        this.FlutterError = appCompatImageView;
    }

    public static ToolbarExpandableBinding IsEnabledMessageCompanion(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.IsEnabledMessage;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i3);
            if (recyclerView != null) {
                i3 = R.id.IsEnabledMessageCompanion;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i3);
                if (linearLayout != null) {
                    int i4 = ToggleMessage + 3;
                    ToggleMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    i3 = R.id.FlutterError;
                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i3);
                    if (progressBar != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i3 = R.id.ToggleMessageCompanion))) != null) {
                        ToolbarBlackBinding toolbarBlackBindingFlutterError = ToolbarBlackBinding.FlutterError(viewFindChildViewById);
                        i3 = R.id.WakelockPlusApi;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i3);
                        if (appCompatImageView != null) {
                            return new ToolbarExpandableBinding((RelativeLayout) view, recyclerView, linearLayout, progressBar, toolbarBlackBindingFlutterError, appCompatImageView);
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RelativeLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        RelativeLayout relativeLayout = this.WakelockPlusApiCompanion;
        int i5 = i3 + 97;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return relativeLayout;
    }
}
