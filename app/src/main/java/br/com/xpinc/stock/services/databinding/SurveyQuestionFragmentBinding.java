package br.com.xpinc.stock.services.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.services.R;

/* JADX INFO: loaded from: classes4.dex */
public final class SurveyQuestionFragmentBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SurveyAnswersIncludeBinding ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final ViewFlipper FlutterError;
    public final FeedbackStateLayoutIncludeBinding IsEnabledMessage;
    public final SurveyLoadingIncludeBinding IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 93;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private SurveyQuestionFragmentBinding(ConstraintLayout constraintLayout, FeedbackStateLayoutIncludeBinding feedbackStateLayoutIncludeBinding, SurveyLoadingIncludeBinding surveyLoadingIncludeBinding, SurveyAnswersIncludeBinding surveyAnswersIncludeBinding, ViewFlipper viewFlipper) {
        this.ColorUtilsCompanion = constraintLayout;
        this.IsEnabledMessage = feedbackStateLayoutIncludeBinding;
        this.IsEnabledMessageCompanion = surveyLoadingIncludeBinding;
        this.ColorUtils = surveyAnswersIncludeBinding;
        this.FlutterError = viewFlipper;
    }

    public static SurveyQuestionFragmentBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 121;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.WakelockPlusApiCompanioncodec2;
            z = true;
        } else {
            i = R.layout.WakelockPlusApiCompanioncodec2;
            z = false;
        }
        SurveyQuestionFragmentBinding surveyQuestionFragmentBindingFlutterError = FlutterError(layoutInflater.inflate(i, viewGroup, z));
        int i4 = ToggleMessage + 19;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return surveyQuestionFragmentBindingFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048 A[PHI: r0 r2
      0x0048: PHI (r0v3 br.com.xpinc.stock.services.databinding.SurveyLoadingIncludeBinding) = 
      (r0v2 br.com.xpinc.stock.services.databinding.SurveyLoadingIncludeBinding)
      (r0v6 br.com.xpinc.stock.services.databinding.SurveyLoadingIncludeBinding)
     binds: [B:12:0x0046, B:9:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r2v3 android.view.View) = (r2v2 android.view.View), (r2v4 android.view.View) binds: [B:12:0x0046, B:9:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.services.databinding.SurveyQuestionFragmentBinding FlutterError(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.R.id.CoroutineDebuggingKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            if (r2 == 0) goto L62
            int r1 = br.com.xpinc.stock.services.databinding.SurveyQuestionFragmentBinding.ToggleMessage
            int r1 = r1 + 89
            int r3 = r1 % 128
            br.com.xpinc.stock.services.databinding.SurveyQuestionFragmentBinding.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            br.com.xpinc.stock.services.databinding.FeedbackStateLayoutIncludeBinding r5 = br.com.xpinc.stock.services.databinding.FeedbackStateLayoutIncludeBinding.IsEnabledMessage(r2)
            int r1 = br.com.xpinc.stock.services.R.id.ICustomTabsCallback_Parcel
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            if (r2 == 0) goto L62
            int r1 = br.com.xpinc.stock.services.databinding.SurveyQuestionFragmentBinding.ToggleMessage
            int r1 = r1 + 35
            int r3 = r1 % 128
            br.com.xpinc.stock.services.databinding.SurveyQuestionFragmentBinding.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L3c
            br.com.xpinc.stock.services.databinding.SurveyLoadingIncludeBinding r0 = br.com.xpinc.stock.services.databinding.SurveyLoadingIncludeBinding.ColorUtils(r2)
            int r1 = br.com.xpinc.stock.services.R.id.ITrustedWebActivityCallback_Parcel
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r3 = 86
            int r3 = r3 / 0
            if (r2 == 0) goto L62
            goto L48
        L3c:
            br.com.xpinc.stock.services.databinding.SurveyLoadingIncludeBinding r0 = br.com.xpinc.stock.services.databinding.SurveyLoadingIncludeBinding.ColorUtils(r2)
            int r1 = br.com.xpinc.stock.services.R.id.ITrustedWebActivityCallback_Parcel
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            if (r2 == 0) goto L62
        L48:
            r6 = r0
            br.com.xpinc.stock.services.databinding.SurveyAnswersIncludeBinding r7 = br.com.xpinc.stock.services.databinding.SurveyAnswersIncludeBinding.ColorUtils(r2)
            int r1 = br.com.xpinc.stock.services.R.id.INotificationSideChannel_Parcel
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r8 = r0
            android.widget.ViewFlipper r8 = (android.widget.ViewFlipper) r8
            if (r8 == 0) goto L62
            br.com.xpinc.stock.services.databinding.SurveyQuestionFragmentBinding r0 = new br.com.xpinc.stock.services.databinding.SurveyQuestionFragmentBinding
            r4 = r9
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            return r0
        L62:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.databinding.SurveyQuestionFragmentBinding.FlutterError(android.view.View):br.com.xpinc.stock.services.databinding.SurveyQuestionFragmentBinding");
    }

    public final ConstraintLayout IsEnabledMessage() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 51;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            constraintLayout = this.ColorUtilsCompanion;
            int i4 = 16 / 0;
        } else {
            constraintLayout = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 81;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 95 / 0;
        }
        return constraintLayout;
    }
}
