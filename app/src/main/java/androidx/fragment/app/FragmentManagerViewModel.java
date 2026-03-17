package androidx.fragment.app;

import androidx.view.ViewModel;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class FragmentManagerViewModel extends ViewModel {
    private static final ViewModelProvider.Factory ToggleMessageCompanion = new ViewModelProvider.Factory() { // from class: androidx.fragment.app.FragmentManagerViewModel.1
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> cls) {
            return new FragmentManagerViewModel(true);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
        }
    };
    final boolean FlutterError;
    final HashMap<String, Fragment> IsEnabledMessage = new HashMap<>();
    final HashMap<String, FragmentManagerViewModel> ColorUtilsCompanion = new HashMap<>();
    final HashMap<String, ViewModelStore> ToggleMessage = new HashMap<>();
    boolean ColorUtils = false;
    private boolean WakelockPlusApi = false;
    boolean IsEnabledMessageCompanion = false;

    static FragmentManagerViewModel IsEnabledMessage(ViewModelStore viewModelStore) {
        return (FragmentManagerViewModel) new ViewModelProvider(viewModelStore, ToggleMessageCompanion).get(FragmentManagerViewModel.class);
    }

    FragmentManagerViewModel(boolean z) {
        this.FlutterError = z;
    }

    @Override // androidx.view.ViewModel
    public final void onCleared() {
        FragmentManager.FlutterError(3);
        this.ColorUtils = true;
    }

    final void FlutterError(Fragment fragment) {
        if (this.IsEnabledMessageCompanion) {
            FragmentManager.FlutterError(2);
        } else {
            if (this.IsEnabledMessage.containsKey(fragment.mWho)) {
                return;
            }
            this.IsEnabledMessage.put(fragment.mWho, fragment);
            FragmentManager.FlutterError(2);
        }
    }

    final boolean ColorUtils(Fragment fragment) {
        if (this.IsEnabledMessage.containsKey(fragment.mWho)) {
            return this.FlutterError ? this.ColorUtils : !this.WakelockPlusApi;
        }
        return true;
    }

    final void IsEnabledMessageCompanion(Fragment fragment) {
        if (this.IsEnabledMessageCompanion) {
            FragmentManager.FlutterError(2);
        } else if (this.IsEnabledMessage.remove(fragment.mWho) != null) {
            FragmentManager.FlutterError(2);
        }
    }

    final void ColorUtils(String str, boolean z) {
        FragmentManagerViewModel fragmentManagerViewModel = this.ColorUtilsCompanion.get(str);
        if (fragmentManagerViewModel != null) {
            if (z) {
                ArrayList<String> arrayList = new ArrayList();
                arrayList.addAll(fragmentManagerViewModel.ColorUtilsCompanion.keySet());
                for (String str2 : arrayList) {
                    FragmentManager.FlutterError(3);
                    fragmentManagerViewModel.ColorUtils(str2, true);
                }
            }
            fragmentManagerViewModel.onCleared();
            this.ColorUtilsCompanion.remove(str);
        }
        ViewModelStore viewModelStore = this.ToggleMessage.get(str);
        if (viewModelStore != null) {
            viewModelStore.clear();
            this.ToggleMessage.remove(str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FragmentManagerViewModel fragmentManagerViewModel = (FragmentManagerViewModel) obj;
        return this.IsEnabledMessage.equals(fragmentManagerViewModel.IsEnabledMessage) && this.ColorUtilsCompanion.equals(fragmentManagerViewModel.ColorUtilsCompanion) && this.ToggleMessage.equals(fragmentManagerViewModel.ToggleMessage);
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        return (((iHashCode * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.ToggleMessage.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.IsEnabledMessage.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.ColorUtilsCompanion.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.ToggleMessage.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
