package com.tencent.could.huiyansdk.manager;

import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.fragments.BaseFragment;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    public String a = "";
    public FragmentManager b;
    public FragmentTransaction c;

    /* JADX INFO: renamed from: com.tencent.could.huiyansdk.manager.a$a */
    public static final class C0258a {
        public static final a a = new a();
    }

    public BaseFragment a() {
        FragmentManager fragmentManager = this.b;
        if (fragmentManager == null) {
            return null;
        }
        Fragment fragmentFindFragmentById = fragmentManager.findFragmentById(R.id.txy_main_fragment);
        if (fragmentFindFragmentById instanceof BaseFragment) {
            return (BaseFragment) fragmentFindFragmentById;
        }
        return null;
    }

    public void a(Fragment fragment) {
        FragmentManager fragmentManager = this.b;
        if (fragmentManager == null || fragment == null) {
            return;
        }
        this.c = new BackStackRecord(fragmentManager);
        this.b.findFragmentById(R.id.txy_main_fragment);
        FragmentTransaction fragmentTransactionIsEnabledMessageCompanion = this.c.IsEnabledMessageCompanion(R.id.txy_main_fragment, fragment);
        if (fragmentTransactionIsEnabledMessageCompanion.ToggleMessage) {
            fragmentTransactionIsEnabledMessageCompanion.ColorUtils = true;
            fragmentTransactionIsEnabledMessageCompanion.ArtificialStackFrames = null;
            fragmentTransactionIsEnabledMessageCompanion.FlutterError();
            return;
        }
        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
    }
}
