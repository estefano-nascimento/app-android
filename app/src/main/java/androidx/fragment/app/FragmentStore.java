package androidx.fragment.app;

import android.os.Bundle;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentStore {
    FragmentManagerViewModel IsEnabledMessageCompanion;
    final ArrayList<Fragment> ColorUtils = new ArrayList<>();
    final HashMap<String, FragmentStateManager> IsEnabledMessage = new HashMap<>();
    final HashMap<String, Bundle> ColorUtilsCompanion = new HashMap<>();

    FragmentStore() {
    }

    final void IsEnabledMessageCompanion(List<String> list) {
        this.ColorUtils.clear();
        if (list != null) {
            for (String str : list) {
                FragmentStateManager fragmentStateManager = this.IsEnabledMessage.get(str);
                Fragment fragment = fragmentStateManager != null ? fragmentStateManager.ColorUtils : null;
                if (fragment == null) {
                    StringBuilder sb = new StringBuilder("No instantiated fragment for (");
                    sb.append(str);
                    sb.append(")");
                    throw new IllegalStateException(sb.toString());
                }
                FragmentManager.FlutterError(2);
                IsEnabledMessage(fragment);
            }
        }
    }

    final void IsEnabledMessage(Fragment fragment) {
        if (this.ColorUtils.contains(fragment)) {
            StringBuilder sb = new StringBuilder("Fragment already added: ");
            sb.append(fragment);
            throw new IllegalStateException(sb.toString());
        }
        synchronized (this.ColorUtils) {
            this.ColorUtils.add(fragment);
        }
        fragment.mAdded = true;
    }

    final void IsEnabledMessageCompanion() {
        Iterator<Fragment> it = this.ColorUtils.iterator();
        while (it.hasNext()) {
            FragmentStateManager fragmentStateManager = this.IsEnabledMessage.get(it.next().mWho);
            if (fragmentStateManager != null) {
                fragmentStateManager.ColorUtils();
            }
        }
        for (FragmentStateManager fragmentStateManager2 : this.IsEnabledMessage.values()) {
            if (fragmentStateManager2 != null) {
                fragmentStateManager2.ColorUtils();
                Fragment fragment = fragmentStateManager2.ColorUtils;
                if (fragment.mRemoving && !fragment.isInBackStack()) {
                    if (fragment.mBeingSaved && !this.ColorUtilsCompanion.containsKey(fragment.mWho)) {
                        String str = fragment.mWho;
                        Bundle bundleFlutterError = fragmentStateManager2.FlutterError();
                        if (bundleFlutterError != null) {
                            this.ColorUtilsCompanion.put(str, bundleFlutterError);
                        } else {
                            this.ColorUtilsCompanion.remove(str);
                        }
                    }
                    ColorUtilsCompanion(fragmentStateManager2);
                }
            }
        }
    }

    final ArrayList<String> IsEnabledMessage() {
        synchronized (this.ColorUtils) {
            if (this.ColorUtils.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.ColorUtils.size());
            for (Fragment fragment : this.ColorUtils) {
                arrayList.add(fragment.mWho);
                if (FragmentManager.FlutterError(2)) {
                    String str = fragment.mWho;
                }
            }
            return arrayList;
        }
    }

    final List<FragmentStateManager> ColorUtils() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager fragmentStateManager : this.IsEnabledMessage.values()) {
            if (fragmentStateManager != null) {
                arrayList.add(fragmentStateManager);
            }
        }
        return arrayList;
    }

    public final List<Fragment> ColorUtilsCompanion() {
        ArrayList arrayList;
        if (this.ColorUtils.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.ColorUtils) {
            arrayList = new ArrayList(this.ColorUtils);
        }
        return arrayList;
    }

    final List<Fragment> FlutterError() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager fragmentStateManager : this.IsEnabledMessage.values()) {
            if (fragmentStateManager != null) {
                arrayList.add(fragmentStateManager.ColorUtils);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    final Fragment FlutterError(String str) {
        Fragment fragmentFindFragmentByWho;
        for (FragmentStateManager fragmentStateManager : this.IsEnabledMessage.values()) {
            if (fragmentStateManager != null && (fragmentFindFragmentByWho = fragmentStateManager.ColorUtils.findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    final int FlutterError(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.ColorUtils.indexOf(fragment);
        for (int i = iIndexOf - 1; i >= 0; i--) {
            Fragment fragment2 = this.ColorUtils.get(i);
            if (fragment2.mContainer == viewGroup && fragment2.mView != null) {
                return viewGroup.indexOfChild(fragment2.mView) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.ColorUtils.size()) {
                return -1;
            }
            Fragment fragment3 = this.ColorUtils.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && fragment3.mView != null) {
                return viewGroup.indexOfChild(fragment3.mView);
            }
        }
    }

    final void IsEnabledMessage(FragmentStateManager fragmentStateManager) {
        Fragment fragment = fragmentStateManager.ColorUtils;
        if (this.IsEnabledMessage.get(fragment.mWho) != null) {
            return;
        }
        this.IsEnabledMessage.put(fragment.mWho, fragmentStateManager);
        if (fragment.mRetainInstanceChangedWhileDetached) {
            if (fragment.mRetainInstance) {
                this.IsEnabledMessageCompanion.FlutterError(fragment);
            } else {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(fragment);
            }
            fragment.mRetainInstanceChangedWhileDetached = false;
        }
        FragmentManager.FlutterError(2);
    }

    final void ColorUtilsCompanion(FragmentStateManager fragmentStateManager) {
        Fragment fragment = fragmentStateManager.ColorUtils;
        if (fragment.mRetainInstance) {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(fragment);
        }
        if (this.IsEnabledMessage.get(fragment.mWho) == fragmentStateManager && this.IsEnabledMessage.put(fragment.mWho, null) != null) {
            FragmentManager.FlutterError(2);
        }
    }
}
