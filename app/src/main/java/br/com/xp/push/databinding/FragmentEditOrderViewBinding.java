package br.com.xp.push.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.push.R;
import br.com.xp.xpviewcomponents.databinding.ContainerWalletErrorWhiteBinding;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentEditOrderViewBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private final ConstraintLayout ArtificialStackFrames;
    public final SomaButton ColorUtils;
    public final ContainerWalletErrorWhiteBinding ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final SomaButton IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final Group Messages_gKt;
    public final TextView ToggleMessage;
    public final EditOrderWarningBinding ToggleMessageCompanion;
    public final TextView WakelockPlusApi;
    public final RecyclerView WakelockPlusApiCompanion;
    public final TextView WakelockPlusApiCompanioncodec2;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private FragmentEditOrderViewBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaButton somaButton2, SomaButton somaButton3, LinearLayout linearLayout, ContainerWalletErrorWhiteBinding containerWalletErrorWhiteBinding, Group group, RecyclerView recyclerView, EditOrderWarningBinding editOrderWarningBinding, TextView textView, TextView textView2, TextView textView3) {
        this.ArtificialStackFrames = constraintLayout;
        this.IsEnabledMessageCompanion = somaButton;
        this.IsEnabledMessage = somaButton2;
        this.ColorUtils = somaButton3;
        this.FlutterError = linearLayout;
        this.ColorUtilsCompanion = containerWalletErrorWhiteBinding;
        this.Messages_gKt = group;
        this.WakelockPlusApiCompanion = recyclerView;
        this.ToggleMessageCompanion = editOrderWarningBinding;
        this.WakelockPlusApi = textView;
        this.ToggleMessage = textView2;
        this.WakelockPlusApiCompanioncodec2 = textView3;
    }

    public static FragmentEditOrderViewBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.ToggleMessage;
            z = true;
        } else {
            i = R.layout.ToggleMessage;
            z = false;
        }
        FragmentEditOrderViewBinding fragmentEditOrderViewBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(i, viewGroup, z));
        int i4 = WakelockPlusApiCodec + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return fragmentEditOrderViewBindingIsEnabledMessage;
    }

    private static FragmentEditOrderViewBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ColorUtilsCompanion;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i4);
        if (somaButton != null) {
            i4 = R.id.FlutterError;
            SomaButton somaButton2 = (SomaButton) ViewBindings.findChildViewById(view, i4);
            if (somaButton2 != null) {
                int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
                WakelockPlusApiCodec = i5 % 128;
                Object obj = null;
                if (i5 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
                i4 = R.id.WakelockPlusApi;
                SomaButton somaButton3 = (SomaButton) ViewBindings.findChildViewById(view, i4);
                if (somaButton3 != null) {
                    i4 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i4);
                    if (linearLayout != null) {
                        int i6 = WakelockPlusApiCodec + 29;
                        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
                        int i7 = i6 % 2;
                        i4 = R.id.WakelockPlusApiCodec;
                        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
                        if (viewFindChildViewById != null) {
                            int i8 = WakelockPlusApiCodec + 55;
                            WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
                            if (i8 % 2 == 0) {
                                ContainerWalletErrorWhiteBinding.IsEnabledMessage(viewFindChildViewById);
                                obj.hashCode();
                                throw null;
                            }
                            ContainerWalletErrorWhiteBinding containerWalletErrorWhiteBindingIsEnabledMessage = ContainerWalletErrorWhiteBinding.IsEnabledMessage(viewFindChildViewById);
                            i4 = R.id._BOUNDARY;
                            Group group = (Group) ViewBindings.findChildViewById(view, i4);
                            if (group != null) {
                                i4 = R.id.ICustomTabsCallback_Parcel;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i4);
                                if (recyclerView != null) {
                                    int i9 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
                                    WakelockPlusApiCodec = i9 % 128;
                                    int i10 = i9 % 2;
                                    i4 = R.id.ITrustedWebActivityService;
                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i4);
                                    if (viewFindChildViewById2 != null) {
                                        int i11 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
                                        WakelockPlusApiCodec = i11 % 128;
                                        int i12 = i11 % 2;
                                        EditOrderWarningBinding editOrderWarningBindingColorUtils = EditOrderWarningBinding.ColorUtils(viewFindChildViewById2);
                                        i4 = R.id.ITrustedWebActivityCallbackStubProxy;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
                                        if (textView != null) {
                                            i4 = R.id.ITrustedWebActivityServiceDefault;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i4);
                                            if (textView2 != null) {
                                                i4 = R.id.INotificationSideChannel;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i4);
                                                if (textView3 != null) {
                                                    return new FragmentEditOrderViewBinding((ConstraintLayout) view, somaButton, somaButton2, somaButton3, linearLayout, containerWalletErrorWhiteBindingIsEnabledMessage, group, recyclerView, editOrderWarningBindingColorUtils, textView, textView2, textView3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.ArtificialStackFrames;
        if (i3 == 0) {
            int i4 = 91 / 0;
        }
        return constraintLayout;
    }
}
