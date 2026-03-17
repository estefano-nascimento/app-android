package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentTransaction;
import androidx.view.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;
import com.dynatrace.android.agent.Global;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class FragmentPagerAdapter extends PagerAdapter {
    private boolean ToggleMessage;
    private final FragmentManager WakelockPlusApi;
    private FragmentTransaction IsEnabledMessageCompanion = null;
    private Fragment IsEnabledMessage = null;
    private final int ColorUtils = 1;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Parcelable ColorUtils() {
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void FlutterError(Parcelable parcelable, ClassLoader classLoader) {
    }

    public abstract Fragment IsEnabledMessage(int i);

    public FragmentPagerAdapter(FragmentManager fragmentManager) {
        this.WakelockPlusApi = fragmentManager;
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
    public final void ColorUtilsCompanion(int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = new BackStackRecord(this.WakelockPlusApi);
        }
        this.IsEnabledMessageCompanion.IsEnabledMessage(fragment);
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
                        this.IsEnabledMessageCompanion = new BackStackRecord(this.WakelockPlusApi);
                    }
                    this.IsEnabledMessageCompanion.FlutterError(this.IsEnabledMessage, Lifecycle.State.STARTED);
                } else {
                    this.IsEnabledMessage.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.ColorUtils == 1) {
                if (this.IsEnabledMessageCompanion == null) {
                    this.IsEnabledMessageCompanion = new BackStackRecord(this.WakelockPlusApi);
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

    private static String ColorUtilsCompanion(int i, long j) {
        StringBuilder sb = new StringBuilder("android:switcher:");
        sb.append(i);
        sb.append(Global.COLON);
        sb.append(j);
        return sb.toString();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object IsEnabledMessageCompanion(ViewGroup viewGroup, int i) {
        if (this.IsEnabledMessageCompanion == null) {
            this.IsEnabledMessageCompanion = new BackStackRecord(this.WakelockPlusApi);
        }
        long j = i;
        Fragment fragmentFindFragmentByTag = this.WakelockPlusApi.findFragmentByTag(ColorUtilsCompanion(viewGroup.getId(), j));
        if (fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = IsEnabledMessage(i);
            this.IsEnabledMessageCompanion.ColorUtils(viewGroup.getId(), fragmentFindFragmentByTag, ColorUtilsCompanion(viewGroup.getId(), j), 1);
        } else {
            this.IsEnabledMessageCompanion.IsEnabledMessage(new FragmentTransaction.Op(7, fragmentFindFragmentByTag));
        }
        if (fragmentFindFragmentByTag != this.IsEnabledMessage) {
            fragmentFindFragmentByTag.setMenuVisibility(false);
            if (this.ColorUtils == 1) {
                this.IsEnabledMessageCompanion.FlutterError(fragmentFindFragmentByTag, Lifecycle.State.STARTED);
            } else {
                fragmentFindFragmentByTag.setUserVisibleHint(false);
            }
        }
        return fragmentFindFragmentByTag;
    }
}
