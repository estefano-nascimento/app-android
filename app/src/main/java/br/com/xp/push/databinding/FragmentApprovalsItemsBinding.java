package br.com.xp.push.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.push.R;
import br.com.xp.xpviewcomponents.databinding.ContainerWalletErrorWhiteBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentApprovalsItemsBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final TextView ColorUtils;
    public final RecyclerView ColorUtilsCompanion;
    public final ContainerWalletErrorWhiteBinding FlutterError;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 52 / 0;
        }
        return constraintLayoutColorUtils;
    }

    private FragmentApprovalsItemsBinding(ConstraintLayout constraintLayout, ContainerWalletErrorWhiteBinding containerWalletErrorWhiteBinding, RecyclerView recyclerView, TextView textView) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.FlutterError = containerWalletErrorWhiteBinding;
        this.ColorUtilsCompanion = recyclerView;
        this.ColorUtils = textView;
    }

    public static FragmentApprovalsItemsBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(layoutInflater);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FragmentApprovalsItemsBinding fragmentApprovalsItemsBindingColorUtils = ColorUtils(layoutInflater);
        int i3 = IsEnabledMessage + 85;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return fragmentApprovalsItemsBindingColorUtils;
    }

    private static FragmentApprovalsItemsBinding ColorUtils(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 125;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.Messages_gKt;
            z = true;
        } else {
            i = R.layout.Messages_gKt;
            z = false;
        }
        FragmentApprovalsItemsBinding fragmentApprovalsItemsBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = WakelockPlusApiCompanion + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return fragmentApprovalsItemsBindingIsEnabledMessage;
        }
        throw null;
    }

    private static FragmentApprovalsItemsBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.ICustomTabsCallbackStubProxy;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            int i3 = IsEnabledMessage + 91;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            ContainerWalletErrorWhiteBinding containerWalletErrorWhiteBindingIsEnabledMessage = ContainerWalletErrorWhiteBinding.IsEnabledMessage(viewFindChildViewById);
            int i5 = R.id.ICustomTabsServiceStub;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i5);
            if (recyclerView != null) {
                int i6 = WakelockPlusApiCompanion + 63;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                i5 = R.id.ITrustedWebActivityCallbackStub;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i5);
                if (textView != null) {
                    FragmentApprovalsItemsBinding fragmentApprovalsItemsBinding = new FragmentApprovalsItemsBinding((ConstraintLayout) view, containerWalletErrorWhiteBindingIsEnabledMessage, recyclerView, textView);
                    int i8 = IsEnabledMessage + 75;
                    WakelockPlusApiCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    return fragmentApprovalsItemsBinding;
                }
            }
            i2 = i5;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
