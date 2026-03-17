package androidx.view.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.slidingpanelayout.widget.SlidingPaneLayout;
import androidx.view.C0322R;
import androidx.view.LifecycleOwner;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.fragment.NavHostFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0015R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010!"}, d2 = {"Landroidx/navigation/fragment/AbstractListDetailFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "ColorUtilsCompanion", "()Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "Landroid/util/AttributeSet;", "", "onInflate", "(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/os/Bundle;)V", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onViewStateRestored", "Landroidx/navigation/fragment/NavHostFragment;", "Landroidx/navigation/fragment/NavHostFragment;", "IsEnabledMessageCompanion", "", "I", "ColorUtils", "Landroidx/activity/OnBackPressedCallback;", "IsEnabledMessage", "Landroidx/activity/OnBackPressedCallback;", "FlutterError", "InnerOnBackPressedCallback"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AbstractListDetailFragment extends Fragment {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private NavHostFragment IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private OnBackPressedCallback FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ColorUtils;

    public abstract View ColorUtilsCompanion();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\r\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012"}, d2 = {"Landroidx/navigation/fragment/AbstractListDetailFragment$InnerOnBackPressedCallback;", "Landroidx/activity/OnBackPressedCallback;", "Landroidx/slidingpanelayout/widget/SlidingPaneLayout$PanelSlideListener;", "Landroidx/slidingpanelayout/widget/SlidingPaneLayout;", "p0", "<init>", "(Landroidx/slidingpanelayout/widget/SlidingPaneLayout;)V", "", "handleOnBackPressed", "()V", "Landroid/view/View;", "FlutterError", "(Landroid/view/View;)V", "ColorUtils", "", "p1", "ColorUtilsCompanion", "(Landroid/view/View;F)V", "Landroidx/slidingpanelayout/widget/SlidingPaneLayout;"}, k = 1, mv = {1, 6, 0}, xi = 48)
    static final class InnerOnBackPressedCallback extends OnBackPressedCallback implements SlidingPaneLayout.PanelSlideListener {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final SlidingPaneLayout ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerOnBackPressedCallback(SlidingPaneLayout slidingPaneLayout) {
            super(true);
            Intrinsics.checkNotNullParameter(slidingPaneLayout, "");
            this.ColorUtils = slidingPaneLayout;
            slidingPaneLayout.WakelockPlusApi.add(this);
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

        @Override // androidx.view.OnBackPressedCallback
        public final void handleOnBackPressed() {
            this.ColorUtils.ColorUtils();
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        public final void ColorUtilsCompanion(View p0, float p1) {
            Intrinsics.checkNotNullParameter(p0, "");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onInflate(Context p0, AttributeSet p1, Bundle p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        super.onInflate(p0, p1, p2);
        TypedArray typedArrayObtainStyledAttributes = p0.obtainStyledAttributes(p1, C0322R.styleable.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C0322R.styleable.WakelockPlusApiCompanion, 0);
        if (resourceId != 0) {
            this.ColorUtils = resourceId;
        }
        Unit unit = Unit.INSTANCE;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        NavHostFragment navHostFragment;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p2 != null) {
            this.ColorUtils = p2.getInt("android-support-nav:fragment:graphId");
        }
        final SlidingPaneLayout slidingPaneLayout = new SlidingPaneLayout(p0.getContext());
        slidingPaneLayout.setId(R.id.ColorUtils);
        View viewColorUtilsCompanion = ColorUtilsCompanion();
        if (!Intrinsics.areEqual(viewColorUtilsCompanion, slidingPaneLayout) && !Intrinsics.areEqual(viewColorUtilsCompanion.getParent(), slidingPaneLayout)) {
            slidingPaneLayout.addView(viewColorUtilsCompanion);
        }
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        fragmentContainerView.setId(R.id.IsEnabledMessage);
        SlidingPaneLayout.LayoutParams layoutParams = new SlidingPaneLayout.LayoutParams(p0.getContext().getResources().getDimensionPixelSize(R.dimen.IsEnabledMessageCompanion));
        layoutParams.FlutterError = 1.0f;
        slidingPaneLayout.addView(fragmentContainerView, layoutParams);
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.IsEnabledMessage);
        boolean z = true;
        if (fragmentFindFragmentById != null) {
            navHostFragment = (NavHostFragment) fragmentFindFragmentById;
        } else {
            if (this.ColorUtils != 0) {
                NavHostFragment.Companion companion = NavHostFragment.INSTANCE;
                navHostFragment = NavHostFragment.Companion.IsEnabledMessage(this.ColorUtils);
            } else {
                navHostFragment = new NavHostFragment();
            }
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
            BackStackRecord backStackRecord = new BackStackRecord(childFragmentManager);
            Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
            backStackRecord._CREATION = true;
            backStackRecord.ColorUtils(R.id.IsEnabledMessage, navHostFragment, null, 1);
            backStackRecord.FlutterError();
        }
        this.IsEnabledMessageCompanion = navHostFragment;
        this.FlutterError = new InnerOnBackPressedCallback(slidingPaneLayout);
        SlidingPaneLayout slidingPaneLayout2 = slidingPaneLayout;
        if (!ViewCompat.IEngagementSignalsCallback_Parcel(slidingPaneLayout2) || slidingPaneLayout2.isLayoutRequested()) {
            slidingPaneLayout2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.navigation.fragment.AbstractListDetailFragment$onCreateView$$inlined$doOnLayout$1
                /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
                @Override // android.view.View.OnLayoutChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                    /*
                        r0 = this;
                        r2 = r0
                        android.view.View$OnLayoutChangeListener r2 = (android.view.View.OnLayoutChangeListener) r2
                        r1.removeOnLayoutChangeListener(r2)
                        androidx.navigation.fragment.AbstractListDetailFragment r1 = r0.FlutterError
                        androidx.activity.OnBackPressedCallback r1 = androidx.view.fragment.AbstractListDetailFragment.FlutterError(r1)
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                        androidx.slidingpanelayout.widget.SlidingPaneLayout r2 = r2
                        boolean r2 = r2.ColorUtils
                        if (r2 == 0) goto L25
                        androidx.slidingpanelayout.widget.SlidingPaneLayout r2 = r2
                        boolean r3 = r2.ColorUtils
                        if (r3 == 0) goto L23
                        float r2 = r2.WakelockPlusApiCompanion
                        r3 = 0
                        int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                        if (r2 == 0) goto L23
                        goto L25
                    L23:
                        r2 = 1
                        goto L26
                    L25:
                        r2 = 0
                    L26:
                        r1.setEnabled(r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.view.fragment.AbstractListDetailFragment$onCreateView$$inlined$doOnLayout$1.onLayoutChange(android.view.View, int, int, int, int, int, int, int, int):void");
                }
            });
        } else {
            OnBackPressedCallback onBackPressedCallback = this.FlutterError;
            Intrinsics.checkNotNull(onBackPressedCallback);
            if (!slidingPaneLayout.ColorUtils || (slidingPaneLayout.ColorUtils && slidingPaneLayout.WakelockPlusApiCompanion != 0.0f)) {
                z = false;
            }
            onBackPressedCallback.setEnabled(z);
        }
        OnBackPressedDispatcher dispatcher = requireActivity().getDispatcher();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        OnBackPressedCallback onBackPressedCallback2 = this.FlutterError;
        Intrinsics.checkNotNull(onBackPressedCallback2);
        dispatcher.IsEnabledMessageCompanion(viewLifecycleOwner, onBackPressedCallback2);
        return slidingPaneLayout2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        View childAt = ((SlidingPaneLayout) requireView()).getChildAt(0);
        Intrinsics.checkNotNullExpressionValue(childAt, "");
        Intrinsics.checkNotNullParameter(childAt, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onViewStateRestored(android.os.Bundle r3) {
        /*
            r2 = this;
            super.onViewStateRestored(r3)
            androidx.activity.OnBackPressedCallback r3 = r2.FlutterError
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            android.view.View r0 = r2.requireView()
            androidx.slidingpanelayout.widget.SlidingPaneLayout r0 = (androidx.slidingpanelayout.widget.SlidingPaneLayout) r0
            boolean r0 = r0.ColorUtils
            if (r0 == 0) goto L26
            android.view.View r0 = r2.requireView()
            androidx.slidingpanelayout.widget.SlidingPaneLayout r0 = (androidx.slidingpanelayout.widget.SlidingPaneLayout) r0
            boolean r1 = r0.ColorUtils
            if (r1 == 0) goto L24
            float r0 = r0.WakelockPlusApiCompanion
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L24
            goto L26
        L24:
            r0 = 1
            goto L27
        L26:
            r0 = 0
        L27:
            r3.setEnabled(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.view.fragment.AbstractListDetailFragment.onViewStateRestored(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        super.onSaveInstanceState(p0);
        int i = this.ColorUtils;
        if (i != 0) {
            p0.putInt("android-support-nav:fragment:graphId", i);
        }
    }
}
