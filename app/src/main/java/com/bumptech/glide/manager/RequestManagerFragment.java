package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class RequestManagerFragment extends Fragment {
    final ActivityFragmentLifecycle ColorUtils;
    RequestManager ColorUtilsCompanion;
    Fragment FlutterError;
    private final Set<RequestManagerFragment> IsEnabledMessage;
    final RequestManagerTreeNode IsEnabledMessageCompanion;
    private RequestManagerFragment ToggleMessage;

    public RequestManagerFragment() {
        this(new ActivityFragmentLifecycle());
    }

    private RequestManagerFragment(ActivityFragmentLifecycle activityFragmentLifecycle) {
        this.IsEnabledMessageCompanion = new FragmentRequestManagerTreeNode();
        this.IsEnabledMessage = new HashSet();
        this.ColorUtils = activityFragmentLifecycle;
    }

    final Set<RequestManagerFragment> IsEnabledMessageCompanion() {
        if (equals(this.ToggleMessage)) {
            return Collections.unmodifiableSet(this.IsEnabledMessage);
        }
        if (this.ToggleMessage == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (RequestManagerFragment requestManagerFragment : this.ToggleMessage.IsEnabledMessageCompanion()) {
            Fragment parentFragment = requestManagerFragment.getParentFragment();
            Fragment parentFragment2 = getParentFragment();
            while (true) {
                Fragment parentFragment3 = parentFragment.getParentFragment();
                if (parentFragment3 == null) {
                    break;
                }
                if (parentFragment3.equals(parentFragment2)) {
                    hashSet.add(requestManagerFragment);
                    break;
                }
                parentFragment = parentFragment.getParentFragment();
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    void IsEnabledMessage(Activity activity) {
        RequestManagerFragment requestManagerFragment = this.ToggleMessage;
        if (requestManagerFragment != null) {
            requestManagerFragment.IsEnabledMessage.remove(this);
            this.ToggleMessage = null;
        }
        RequestManagerFragment requestManagerFragmentColorUtilsCompanion = Glide.IsEnabledMessageCompanion(activity).ToggleMessage.ColorUtilsCompanion(activity.getFragmentManager(), null, RequestManagerRetriever.ColorUtilsCompanion((Context) activity));
        this.ToggleMessage = requestManagerFragmentColorUtilsCompanion;
        if (equals(requestManagerFragmentColorUtilsCompanion)) {
            return;
        }
        this.ToggleMessage.IsEnabledMessage.add(this);
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            IsEnabledMessage(activity);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        RequestManagerFragment requestManagerFragment = this.ToggleMessage;
        if (requestManagerFragment != null) {
            requestManagerFragment.IsEnabledMessage.remove(this);
            this.ToggleMessage = null;
        }
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.ColorUtils.IsEnabledMessageCompanion();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.ColorUtils.FlutterError();
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.ColorUtils.IsEnabledMessage();
        RequestManagerFragment requestManagerFragment = this.ToggleMessage;
        if (requestManagerFragment != null) {
            requestManagerFragment.IsEnabledMessage.remove(this);
            this.ToggleMessage = null;
        }
    }

    @Override // android.app.Fragment
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = this.FlutterError;
        }
        sb.append(parentFragment);
        sb.append("}");
        return sb.toString();
    }

    class FragmentRequestManagerTreeNode implements RequestManagerTreeNode {
        FragmentRequestManagerTreeNode() {
        }

        @Override // com.bumptech.glide.manager.RequestManagerTreeNode
        public final Set<RequestManager> FlutterError() {
            Set<RequestManagerFragment> setIsEnabledMessageCompanion = RequestManagerFragment.this.IsEnabledMessageCompanion();
            HashSet hashSet = new HashSet(setIsEnabledMessageCompanion.size());
            for (RequestManagerFragment requestManagerFragment : setIsEnabledMessageCompanion) {
                if (requestManagerFragment.ColorUtilsCompanion != null) {
                    hashSet.add(requestManagerFragment.ColorUtilsCompanion);
                }
            }
            return hashSet;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            sb.append("{fragment=");
            sb.append(RequestManagerFragment.this);
            sb.append("}");
            return sb.toString();
        }
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
