package com.bumptech.glide.manager;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SupportRequestManagerFragment extends Fragment {
    private final Set<SupportRequestManagerFragment> ColorUtils;
    final RequestManagerTreeNode ColorUtilsCompanion;
    RequestManager FlutterError;
    final ActivityFragmentLifecycle IsEnabledMessage;
    Fragment IsEnabledMessageCompanion;
    private SupportRequestManagerFragment WakelockPlusApiCompanion;

    public SupportRequestManagerFragment() {
        this(new ActivityFragmentLifecycle());
    }

    private SupportRequestManagerFragment(ActivityFragmentLifecycle activityFragmentLifecycle) {
        this.ColorUtilsCompanion = new SupportFragmentRequestManagerTreeNode();
        this.ColorUtils = new HashSet();
        this.IsEnabledMessage = activityFragmentLifecycle;
    }

    final Set<SupportRequestManagerFragment> FlutterError() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.WakelockPlusApiCompanion;
        if (supportRequestManagerFragment == null) {
            return Collections.emptySet();
        }
        if (equals(supportRequestManagerFragment)) {
            return Collections.unmodifiableSet(this.ColorUtils);
        }
        HashSet hashSet = new HashSet();
        for (SupportRequestManagerFragment supportRequestManagerFragment2 : this.WakelockPlusApiCompanion.FlutterError()) {
            Fragment parentFragment = supportRequestManagerFragment2.getParentFragment();
            if (parentFragment == null) {
                parentFragment = supportRequestManagerFragment2.IsEnabledMessageCompanion;
            }
            Fragment parentFragment2 = getParentFragment();
            if (parentFragment2 == null) {
                parentFragment2 = this.IsEnabledMessageCompanion;
            }
            while (true) {
                Fragment parentFragment3 = parentFragment.getParentFragment();
                if (parentFragment3 == null) {
                    break;
                }
                if (parentFragment3.equals(parentFragment2)) {
                    hashSet.add(supportRequestManagerFragment2);
                    break;
                }
                parentFragment = parentFragment.getParentFragment();
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    static FragmentManager ColorUtilsCompanion(Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    final void IsEnabledMessageCompanion(Context context, FragmentManager fragmentManager) {
        SupportRequestManagerFragment supportRequestManagerFragment = this.WakelockPlusApiCompanion;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.ColorUtils.remove(this);
            this.WakelockPlusApiCompanion = null;
        }
        SupportRequestManagerFragment supportRequestManagerFragmentColorUtils = Glide.IsEnabledMessageCompanion(context).ToggleMessage.ColorUtils(fragmentManager, null, RequestManagerRetriever.ColorUtilsCompanion(context));
        this.WakelockPlusApiCompanion = supportRequestManagerFragmentColorUtils;
        if (equals(supportRequestManagerFragmentColorUtils)) {
            return;
        }
        this.WakelockPlusApiCompanion.ColorUtils.add(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        Fragment parentFragment = this;
        while (parentFragment.getParentFragment() != null) {
            parentFragment = parentFragment.getParentFragment();
        }
        FragmentManager fragmentManager = parentFragment.getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        try {
            IsEnabledMessageCompanion(getContext(), fragmentManager);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.IsEnabledMessageCompanion = null;
        SupportRequestManagerFragment supportRequestManagerFragment = this.WakelockPlusApiCompanion;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.ColorUtils.remove(this);
            this.WakelockPlusApiCompanion = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.IsEnabledMessage.FlutterError();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.IsEnabledMessage.IsEnabledMessage();
        SupportRequestManagerFragment supportRequestManagerFragment = this.WakelockPlusApiCompanion;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.ColorUtils.remove(this);
            this.WakelockPlusApiCompanion = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = this.IsEnabledMessageCompanion;
        }
        sb.append(parentFragment);
        sb.append("}");
        return sb.toString();
    }

    class SupportFragmentRequestManagerTreeNode implements RequestManagerTreeNode {
        SupportFragmentRequestManagerTreeNode() {
        }

        @Override // com.bumptech.glide.manager.RequestManagerTreeNode
        public final Set<RequestManager> FlutterError() {
            Set<SupportRequestManagerFragment> setFlutterError = SupportRequestManagerFragment.this.FlutterError();
            HashSet hashSet = new HashSet(setFlutterError.size());
            for (SupportRequestManagerFragment supportRequestManagerFragment : setFlutterError) {
                if (supportRequestManagerFragment.FlutterError != null) {
                    hashSet.add(supportRequestManagerFragment.FlutterError);
                }
            }
            return hashSet;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append("{fragment=");
            sb.append(SupportRequestManagerFragment.this);
            sb.append("}");
            return sb.toString();
        }
    }
}
