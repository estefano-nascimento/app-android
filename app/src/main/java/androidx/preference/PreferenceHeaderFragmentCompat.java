package androidx.preference;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.preference.PreferenceFragmentCompat;
import androidx.slidingpanelayout.widget.SlidingPaneLayout;
import androidx.view.OnBackPressedCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\"B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\b\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0011\u0010\u001e\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\b\u001e\u0010!"}, d2 = {"Landroidx/preference/PreferenceHeaderFragmentCompat;", "Landroidx/fragment/app/Fragment;", "Landroidx/preference/PreferenceFragmentCompat$OnPreferenceStartFragmentCallback;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroidx/slidingpanelayout/widget/SlidingPaneLayout;", "IsEnabledMessage", "(Landroid/view/LayoutInflater;)Landroidx/slidingpanelayout/widget/SlidingPaneLayout;", "Landroid/content/Context;", "", "onAttach", "(Landroid/content/Context;)V", "()Landroidx/fragment/app/Fragment;", "Landroidx/preference/PreferenceFragmentCompat;", "ColorUtilsCompanion", "()Landroidx/preference/PreferenceFragmentCompat;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onViewStateRestored", "(Landroid/os/Bundle;)V", "Landroidx/activity/OnBackPressedCallback;", "IsEnabledMessageCompanion", "Landroidx/activity/OnBackPressedCallback;", "ColorUtils", "()Landroidx/slidingpanelayout/widget/SlidingPaneLayout;", "InnerOnBackPressedCallback"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class PreferenceHeaderFragmentCompat extends Fragment implements PreferenceFragmentCompat.OnPreferenceStartFragmentCallback {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private OnBackPressedCallback ColorUtils;

    public abstract PreferenceFragmentCompat ColorUtilsCompanion();

    public final SlidingPaneLayout IsEnabledMessageCompanion() {
        return (SlidingPaneLayout) requireView();
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\r\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/preference/PreferenceHeaderFragmentCompat$InnerOnBackPressedCallback;", "Landroidx/activity/OnBackPressedCallback;", "Landroidx/slidingpanelayout/widget/SlidingPaneLayout$PanelSlideListener;", "Landroidx/preference/PreferenceHeaderFragmentCompat;", "p0", "<init>", "(Landroidx/preference/PreferenceHeaderFragmentCompat;)V", "", "handleOnBackPressed", "()V", "Landroid/view/View;", "FlutterError", "(Landroid/view/View;)V", "ColorUtils", "", "p1", "ColorUtilsCompanion", "(Landroid/view/View;F)V", "IsEnabledMessageCompanion", "Landroidx/preference/PreferenceHeaderFragmentCompat;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static final class InnerOnBackPressedCallback extends OnBackPressedCallback implements SlidingPaneLayout.PanelSlideListener {

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final PreferenceHeaderFragmentCompat ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerOnBackPressedCallback(PreferenceHeaderFragmentCompat preferenceHeaderFragmentCompat) {
            super(true);
            Intrinsics.checkNotNullParameter(preferenceHeaderFragmentCompat, "");
            this.ColorUtils = preferenceHeaderFragmentCompat;
            preferenceHeaderFragmentCompat.IsEnabledMessageCompanion().WakelockPlusApi.add(this);
        }

        @Override // androidx.view.OnBackPressedCallback
        public final void handleOnBackPressed() {
            this.ColorUtils.IsEnabledMessageCompanion().ColorUtils();
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public final void ColorUtils(View p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            setEnabled(true);
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public final void FlutterError(View p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            setEnabled(false);
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public final void ColorUtilsCompanion(View p0, float p1) {
            Intrinsics.checkNotNullParameter(p0, "");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "");
        BackStackRecord backStackRecord = new BackStackRecord(parentFragmentManager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        backStackRecord.IsEnabledMessageCompanion(this);
        backStackRecord.FlutterError();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        SlidingPaneLayout slidingPaneLayoutIsEnabledMessage = IsEnabledMessage(p0);
        if (getChildFragmentManager().findFragmentById(R.id.FlutterError) == null) {
            PreferenceFragmentCompat preferenceFragmentCompatColorUtilsCompanion = ColorUtilsCompanion();
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
            BackStackRecord backStackRecord = new BackStackRecord(childFragmentManager);
            Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
            backStackRecord._CREATION = true;
            backStackRecord.ColorUtils(R.id.FlutterError, preferenceFragmentCompatColorUtilsCompanion, null, 1);
            backStackRecord.FlutterError();
        }
        slidingPaneLayoutIsEnabledMessage.setLockMode(3);
        return slidingPaneLayoutIsEnabledMessage;
    }

    private final SlidingPaneLayout IsEnabledMessage(LayoutInflater p0) {
        SlidingPaneLayout slidingPaneLayout = new SlidingPaneLayout(p0.getContext());
        slidingPaneLayout.setId(R.id.ColorUtilsCompanion);
        FragmentContainerView fragmentContainerView = new FragmentContainerView(p0.getContext());
        fragmentContainerView.setId(R.id.FlutterError);
        SlidingPaneLayout.LayoutParams layoutParams = new SlidingPaneLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.ColorUtils));
        layoutParams.FlutterError = getResources().getInteger(R.integer.ColorUtils);
        slidingPaneLayout.addView(fragmentContainerView, layoutParams);
        FragmentContainerView fragmentContainerView2 = new FragmentContainerView(p0.getContext());
        fragmentContainerView2.setId(R.id.IsEnabledMessage);
        SlidingPaneLayout.LayoutParams layoutParams2 = new SlidingPaneLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.IsEnabledMessage));
        layoutParams2.FlutterError = getResources().getInteger(R.integer.IsEnabledMessage);
        slidingPaneLayout.addView(fragmentContainerView2, layoutParams2);
        return slidingPaneLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onViewCreated(android.view.View r3, android.os.Bundle r4) {
        /*
            r2 = this;
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            super.onViewCreated(r3, r4)
            androidx.preference.PreferenceHeaderFragmentCompat$InnerOnBackPressedCallback r4 = new androidx.preference.PreferenceHeaderFragmentCompat$InnerOnBackPressedCallback
            r4.<init>(r2)
            androidx.activity.OnBackPressedCallback r4 = (androidx.view.OnBackPressedCallback) r4
            r2.ColorUtils = r4
            androidx.slidingpanelayout.widget.SlidingPaneLayout r4 = r2.IsEnabledMessageCompanion()
            android.view.View r4 = (android.view.View) r4
            boolean r0 = androidx.core.view.ViewCompat.IEngagementSignalsCallback_Parcel(r4)
            if (r0 == 0) goto L49
            boolean r0 = r4.isLayoutRequested()
            if (r0 != 0) goto L49
            androidx.activity.OnBackPressedCallback r4 = IsEnabledMessage(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            androidx.slidingpanelayout.widget.SlidingPaneLayout r0 = r2.IsEnabledMessageCompanion()
            boolean r0 = r0.ColorUtils
            if (r0 == 0) goto L44
            androidx.slidingpanelayout.widget.SlidingPaneLayout r0 = r2.IsEnabledMessageCompanion()
            boolean r1 = r0.ColorUtils
            if (r1 == 0) goto L42
            float r0 = r0.WakelockPlusApiCompanion
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L42
            goto L44
        L42:
            r0 = 1
            goto L45
        L44:
            r0 = 0
        L45:
            r4.setEnabled(r0)
            goto L53
        L49:
            androidx.preference.PreferenceHeaderFragmentCompat$onViewCreated$$inlined$doOnLayout$1 r0 = new androidx.preference.PreferenceHeaderFragmentCompat$onViewCreated$$inlined$doOnLayout$1
            r0.<init>()
            android.view.View$OnLayoutChangeListener r0 = (android.view.View.OnLayoutChangeListener) r0
            r4.addOnLayoutChangeListener(r0)
        L53:
            androidx.fragment.app.FragmentManager r4 = r2.getChildFragmentManager()
            androidx.preference.PreferenceHeaderFragmentCompat$$ExternalSyntheticLambda0 r0 = new androidx.preference.PreferenceHeaderFragmentCompat$$ExternalSyntheticLambda0
            r0.<init>()
            java.util.ArrayList<androidx.fragment.app.FragmentManager$OnBackStackChangedListener> r4 = r4.ColorUtilsCompanion
            r4.add(r0)
            androidx.activity.OnBackPressedDispatcherOwner r3 = androidx.view.C0288ViewTreeOnBackPressedDispatcherOwner.IsEnabledMessageCompanion(r3)
            if (r3 == 0) goto L79
            androidx.activity.OnBackPressedDispatcher r3 = r3.getDispatcher()
            if (r3 == 0) goto L79
            androidx.lifecycle.LifecycleOwner r4 = r2.getViewLifecycleOwner()
            androidx.activity.OnBackPressedCallback r0 = r2.ColorUtils
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r3.IsEnabledMessageCompanion(r4, r0)
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.PreferenceHeaderFragmentCompat.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FlutterError(PreferenceHeaderFragmentCompat preferenceHeaderFragmentCompat) {
        Intrinsics.checkNotNullParameter(preferenceHeaderFragmentCompat, "");
        OnBackPressedCallback onBackPressedCallback = preferenceHeaderFragmentCompat.ColorUtils;
        Intrinsics.checkNotNull(onBackPressedCallback);
        FragmentManager childFragmentManager = preferenceHeaderFragmentCompat.getChildFragmentManager();
        onBackPressedCallback.setEnabled(childFragmentManager.IsEnabledMessage.size() + (childFragmentManager.IEngagementSignalsCallback != null ? 1 : 0) == 0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle p0) {
        Fragment fragmentIsEnabledMessage;
        super.onViewStateRestored(p0);
        if (p0 != null || (fragmentIsEnabledMessage = IsEnabledMessage()) == null) {
            return;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
        BackStackRecord backStackRecord = new BackStackRecord(childFragmentManager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        backStackRecord._CREATION = true;
        backStackRecord.IsEnabledMessageCompanion(R.id.IsEnabledMessage, fragmentIsEnabledMessage);
        backStackRecord.FlutterError();
    }

    public Fragment IsEnabledMessage() {
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.FlutterError);
        if (fragmentFindFragmentById == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.preference.PreferenceFragmentCompat");
        }
        PreferenceFragmentCompat preferenceFragmentCompat = (PreferenceFragmentCompat) fragmentFindFragmentById;
        if (((PreferenceGroup) preferenceFragmentCompat.FlutterError()).ColorUtilsCompanion.size() <= 0) {
            return null;
        }
        int size = ((PreferenceGroup) preferenceFragmentCompat.FlutterError()).ColorUtilsCompanion.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Preference preference = ((PreferenceGroup) preferenceFragmentCompat.FlutterError()).ColorUtilsCompanion.get(i);
            Intrinsics.checkNotNullExpressionValue(preference, "");
            if (preference.WakelockPlusApiCompanionExternalSyntheticLambda1() == null) {
                i++;
            } else {
                String strWakelockPlusApiCompanionExternalSyntheticLambda1 = preference.WakelockPlusApiCompanionExternalSyntheticLambda1();
                fragmentFlutterError = strWakelockPlusApiCompanionExternalSyntheticLambda1 != null ? getChildFragmentManager()._BOUNDARY().FlutterError(requireContext().getClassLoader(), strWakelockPlusApiCompanionExternalSyntheticLambda1) : null;
                if (fragmentFlutterError != null) {
                    fragmentFlutterError.setArguments(preference.ToggleMessageCompanion());
                }
            }
        }
        return fragmentFlutterError;
    }
}
