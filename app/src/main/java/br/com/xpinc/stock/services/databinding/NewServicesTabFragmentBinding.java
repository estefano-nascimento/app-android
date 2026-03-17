package br.com.xpinc.stock.services.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class NewServicesTabFragmentBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final RecyclerView ColorUtils;
    public final RecyclerView ColorUtilsCompanion;
    public final NewServicesTabIncludeBinding FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final FeedbackStateLayoutBinding IsEnabledMessageCompanion;
    private final LinearLayout ToggleMessage;
    public final ViewFlipper WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private NewServicesTabFragmentBinding(LinearLayout linearLayout, FeedbackStateLayoutBinding feedbackStateLayoutBinding, NewServicesTabIncludeBinding newServicesTabIncludeBinding, RecyclerView recyclerView, RecyclerView recyclerView2, SomaTextView somaTextView, SomaTextView somaTextView2, ViewFlipper viewFlipper) {
        this.ToggleMessage = linearLayout;
        this.IsEnabledMessageCompanion = feedbackStateLayoutBinding;
        this.FlutterError = newServicesTabIncludeBinding;
        this.ColorUtils = recyclerView;
        this.ColorUtilsCompanion = recyclerView2;
        this.IsEnabledMessage = somaTextView;
        this.WakelockPlusApiCompanion = somaTextView2;
        this.WakelockPlusApi = viewFlipper;
    }

    public static NewServicesTabFragmentBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        ToggleMessageCompanion = i2 % 128;
        return FlutterError(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.ColorUtils : R.layout.ColorUtils, viewGroup, false));
    }

    private static NewServicesTabFragmentBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id._BOUNDARY;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById != null) {
            FeedbackStateLayoutBinding feedbackStateLayoutBindingIsEnabledMessage = FeedbackStateLayoutBinding.IsEnabledMessage(viewFindChildViewById);
            i4 = R.id.ICustomTabsCallback_Parcel;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i4);
            if (viewFindChildViewById2 != null) {
                NewServicesTabIncludeBinding newServicesTabIncludeBindingColorUtilsCompanion = NewServicesTabIncludeBinding.ColorUtilsCompanion(viewFindChildViewById2);
                i4 = R.id.ITrustedWebActivityCallbackDefault;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i4);
                if (recyclerView != null) {
                    int i5 = Messages_gKt + 83;
                    ToggleMessageCompanion = i5 % 128;
                    Object obj = null;
                    if (i5 % 2 != 0) {
                        i4 = R.id.ITrustedWebActivityCallback;
                        RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, i4);
                        if (recyclerView2 != null) {
                            i4 = R.id.INotificationSideChannelDefault;
                            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                            if (somaTextView != null) {
                                i4 = R.id.ITrustedWebActivityServiceStubProxy;
                                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                                if (somaTextView2 != null) {
                                    int i6 = ToggleMessageCompanion + 37;
                                    Messages_gKt = i6 % 128;
                                    if (i6 % 2 == 0) {
                                        i4 = R.id.INotificationSideChannel_Parcel;
                                        ViewFlipper viewFlipper = (ViewFlipper) ViewBindings.findChildViewById(view, i4);
                                        if (viewFlipper != null) {
                                            return new NewServicesTabFragmentBinding((LinearLayout) view, feedbackStateLayoutBindingIsEnabledMessage, newServicesTabIncludeBindingColorUtilsCompanion, recyclerView, recyclerView2, somaTextView, somaTextView2, viewFlipper);
                                        }
                                    } else {
                                        throw null;
                                    }
                                }
                            }
                        }
                    } else {
                        obj.hashCode();
                        throw null;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        LinearLayout linearLayout = this.ToggleMessage;
        int i4 = i3 + 1;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return linearLayout;
        }
        throw null;
    }
}
