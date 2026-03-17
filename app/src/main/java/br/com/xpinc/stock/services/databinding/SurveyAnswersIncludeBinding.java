package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyAnswersIncludeBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SurveyFooterIncludeBinding IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;
    public final NestedScrollView Messages_gKt;
    private final ConstraintLayout ToggleMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private SurveyAnswersIncludeBinding(ConstraintLayout constraintLayout, SurveyFooterIncludeBinding surveyFooterIncludeBinding, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, RecyclerView recyclerView, NestedScrollView nestedScrollView) {
        this.ToggleMessage = constraintLayout;
        this.IsEnabledMessage = surveyFooterIncludeBinding;
        this.FlutterError = somaTextView;
        this.ColorUtils = somaTextView2;
        this.ColorUtilsCompanion = somaTextView3;
        this.IsEnabledMessageCompanion = recyclerView;
        this.Messages_gKt = nestedScrollView;
    }

    public static SurveyAnswersIncludeBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = R.id.ICustomTabsCallback;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, i3);
            if (viewFindChildViewById != null) {
                SurveyFooterIncludeBinding surveyFooterIncludeBindingIsEnabledMessage = SurveyFooterIncludeBinding.IsEnabledMessage(viewFindChildViewById);
                i3 = R.id.IEngagementSignalsCallback;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView != null) {
                    int i4 = WakelockPlusApi + 31;
                    ToggleMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    i3 = R.id.ICustomTabsServiceStubProxy;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                    if (somaTextView2 != null) {
                        i3 = R.id.IPostMessageService;
                        SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                        if (somaTextView3 != null) {
                            i3 = R.id.IEngagementSignalsCallback_Parcel;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i3);
                            if (recyclerView != null) {
                                int i6 = WakelockPlusApi + 37;
                                ToggleMessageCompanion = i6 % 128;
                                int i7 = i6 % 2;
                                i3 = R.id.IPostMessageServiceStubProxy;
                                NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i3);
                                if (nestedScrollView != null) {
                                    return new SurveyAnswersIncludeBinding((ConstraintLayout) view, surveyFooterIncludeBindingIsEnabledMessage, somaTextView, somaTextView2, somaTextView3, recyclerView, nestedScrollView);
                                }
                            }
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        ViewBindings.findChildViewById(view, R.id.ICustomTabsCallback);
        throw null;
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 77;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i4 = i2 + 17;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
