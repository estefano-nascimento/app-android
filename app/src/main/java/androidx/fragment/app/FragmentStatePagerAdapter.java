package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.view.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class FragmentStatePagerAdapter extends PagerAdapter {
    private boolean ToggleMessage;
    private final FragmentManager WakelockPlusApiCompanion;
    private FragmentTransaction IsEnabledMessageCompanion = null;
    private ArrayList<Fragment.SavedState> Messages_gKt = new ArrayList<>();
    private ArrayList<Fragment> ToggleMessageCompanion = new ArrayList<>();
    private Fragment IsEnabledMessage = null;
    private final int ColorUtils = 1;

    public abstract Fragment ColorUtils(int i);

    public FragmentStatePagerAdapter(FragmentManager fragmentManager) {
        this.WakelockPlusApiCompanion = fragmentManager;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void ColorUtils(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        StringBuilder sb = new StringBuilder("ViewPager with adapter ");
        sb.append(this);
        sb.append(" requires a view id");
        throw new IllegalStateException(sb.toString());
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object IsEnabledMessageCompanion(ViewGroup viewGroup, int i) {
        Fragment.SavedState savedState;
        Fragment fragment;
        if (this.ToggleMessageCompanion.size() > i && (fragment = this.ToggleMessageCompanion.get(i)) != null) {
            return fragment;
        }
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = new BackStackRecord(this.WakelockPlusApiCompanion);
        }
        Fragment fragmentColorUtils = ColorUtils(i);
        if (this.Messages_gKt.size() > i && (savedState = this.Messages_gKt.get(i)) != null) {
            fragmentColorUtils.setInitialSavedState(savedState);
        }
        while (this.ToggleMessageCompanion.size() <= i) {
            this.ToggleMessageCompanion.add(null);
        }
        fragmentColorUtils.setMenuVisibility(false);
        if (this.ColorUtils == 0) {
            fragmentColorUtils.setUserVisibleHint(false);
        }
        this.ToggleMessageCompanion.set(i, fragmentColorUtils);
        this.IsEnabledMessageCompanion.ColorUtils(viewGroup.getId(), fragmentColorUtils, null, 1);
        if (this.ColorUtils == 1) {
            this.IsEnabledMessageCompanion.FlutterError(fragmentColorUtils, Lifecycle.State.STARTED);
        }
        return fragmentColorUtils;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void ColorUtilsCompanion(int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = new BackStackRecord(this.WakelockPlusApiCompanion);
        }
        while (this.Messages_gKt.size() <= i) {
            this.Messages_gKt.add(null);
        }
        this.Messages_gKt.set(i, fragment.isAdded() ? this.WakelockPlusApiCompanion.WakelockPlusApiCompanioncodec2(fragment) : null);
        this.ToggleMessageCompanion.set(i, null);
        this.IsEnabledMessageCompanion.ColorUtils(fragment);
        if (fragment.equals(this.IsEnabledMessage)) {
            this.IsEnabledMessage = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void ColorUtils(Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.IsEnabledMessage;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.ColorUtils == 1) {
                    if (this.IsEnabledMessageCompanion == null) {
                        this.IsEnabledMessageCompanion = new BackStackRecord(this.WakelockPlusApiCompanion);
                    }
                    this.IsEnabledMessageCompanion.FlutterError(this.IsEnabledMessage, Lifecycle.State.STARTED);
                } else {
                    this.IsEnabledMessage.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.ColorUtils == 1) {
                if (this.IsEnabledMessageCompanion == null) {
                    this.IsEnabledMessageCompanion = new BackStackRecord(this.WakelockPlusApiCompanion);
                }
                this.IsEnabledMessageCompanion.FlutterError(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.IsEnabledMessage = fragment;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void IsEnabledMessage() {
        FragmentTransaction fragmentTransaction = this.IsEnabledMessageCompanion;
        if (fragmentTransaction != null) {
            if (!this.ToggleMessage) {
                try {
                    this.ToggleMessage = true;
                    fragmentTransaction.IsEnabledMessage();
                } finally {
                    this.ToggleMessage = false;
                }
            }
            this.IsEnabledMessageCompanion = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean ColorUtilsCompanion(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Parcelable ColorUtils() {
        Bundle bundle;
        if (this.Messages_gKt.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[this.Messages_gKt.size()];
            this.Messages_gKt.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        for (int i = 0; i < this.ToggleMessageCompanion.size(); i++) {
            Fragment fragment = this.ToggleMessageCompanion.get(i);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                StringBuilder sb = new StringBuilder("f");
                sb.append(i);
                this.WakelockPlusApiCompanion.ColorUtils(bundle, sb.toString(), fragment);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void FlutterError(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.Messages_gKt.clear();
            this.ToggleMessageCompanion.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.Messages_gKt.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i = Integer.parseInt(str.substring(1));
                    Fragment fragmentFlutterError = this.WakelockPlusApiCompanion.FlutterError(bundle, str);
                    if (fragmentFlutterError != null) {
                        while (this.ToggleMessageCompanion.size() <= i) {
                            this.ToggleMessageCompanion.add(null);
                        }
                        fragmentFlutterError.setMenuVisibility(false);
                        this.ToggleMessageCompanion.set(i, fragmentFlutterError);
                    }
                }
            }
        }
    }
}
