package br.com.xpinc.mobile.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.cells.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewSomaXpCellStepBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    public final SomaTextView ArtificialStackFrames;
    public final SomaTextView ColorUtils;
    public final View ColorUtilsCompanion;
    public final LinkText FlutterError;
    public final ImageView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final ImageView ToggleMessage;
    public final ConstraintLayout ToggleMessageCompanion;
    public final View WakelockPlusApi;
    public final FrameLayout WakelockPlusApiCompanion;
    private final ConstraintLayout WakelockPlusApiCompanioncodec2;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 43;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewSomaXpCellStepBinding(ConstraintLayout constraintLayout, LinkText linkText, ImageView imageView, SomaTextView somaTextView, SomaTextView somaTextView2, View view, ImageView imageView2, FrameLayout frameLayout, View view2, View view3, ConstraintLayout constraintLayout2, SomaTextView somaTextView3) {
        this.WakelockPlusApiCompanioncodec2 = constraintLayout;
        this.FlutterError = linkText;
        this.IsEnabledMessage = imageView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.ColorUtils = somaTextView2;
        this.ColorUtilsCompanion = view;
        this.ToggleMessage = imageView2;
        this.WakelockPlusApiCompanion = frameLayout;
        this.Messages_gKt = view2;
        this.WakelockPlusApi = view3;
        this.ToggleMessageCompanion = constraintLayout2;
        this.ArtificialStackFrames = somaTextView3;
    }

    public static ViewSomaXpCellStepBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        return IsEnabledMessageCompanion(viewInflate);
    }

    private static ViewSomaXpCellStepBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.ICustomTabsService;
        LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i2);
        if (linkText != null) {
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ICustomTabsCallback_Parcel;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                i2 = R.id.IEngagementSignalsCallback;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView != null) {
                    int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
                    WakelockPlusApiCodec = i5 % 128;
                    int i6 = i5 % 2;
                    i2 = R.id.ICustomTabsService_Parcel;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView2 != null) {
                        int i7 = WakelockPlusApiCodec + 13;
                        WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
                        Object obj = null;
                        if (i7 % 2 == 0) {
                            ViewBindings.findChildViewById(view, R.id.ICustomTabsServiceStub);
                            obj.hashCode();
                            throw null;
                        }
                        i2 = R.id.ICustomTabsServiceStub;
                        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
                        if (viewFindChildViewById != null) {
                            i2 = R.id.ICustomTabsServiceStubProxy;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i2);
                            if (imageView2 != null) {
                                int i8 = WakelockPlusApiCodec + 41;
                                WakelockPlusApiCompanionExternalSyntheticLambda1 = i8 % 128;
                                int i9 = i8 % 2;
                                i2 = R.id.IEngagementSignalsCallbackDefault;
                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i2);
                                if (frameLayout != null) {
                                    int i10 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
                                    WakelockPlusApiCodec = i10 % 128;
                                    int i11 = i10 % 2;
                                    i2 = R.id.IPostMessageService;
                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i2);
                                    if (viewFindChildViewById2 != null) {
                                        int i12 = WakelockPlusApiCodec + 35;
                                        WakelockPlusApiCompanionExternalSyntheticLambda1 = i12 % 128;
                                        if (i12 % 2 == 0) {
                                            ViewBindings.findChildViewById(view, R.id.IEngagementSignalsCallback_Parcel);
                                            throw null;
                                        }
                                        i2 = R.id.IEngagementSignalsCallback_Parcel;
                                        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i2);
                                        if (viewFindChildViewById3 != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                            i2 = R.id.IPostMessageServiceDefault;
                                            SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                                            if (somaTextView3 != null) {
                                                return new ViewSomaXpCellStepBinding(constraintLayout, linkText, imageView, somaTextView, somaTextView2, viewFindChildViewById, imageView2, frameLayout, viewFindChildViewById2, viewFindChildViewById3, constraintLayout, somaTextView3);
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
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 21;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanioncodec2;
        int i4 = i3 + 55;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }
}
