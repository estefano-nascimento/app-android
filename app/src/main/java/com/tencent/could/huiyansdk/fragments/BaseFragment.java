package com.tencent.could.huiyansdk.fragments;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.manager.e;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public class BaseFragment extends Fragment {
    public static final String TAG = "BaseFragment";
    public View fragmentView;

    public void backPopEvent() {
    }

    public void exit() {
        if (getActivity() == null || ((FragmentActivity) Objects.requireNonNull(getActivity())).isFinishing()) {
            return;
        }
        ((FragmentActivity) Objects.requireNonNull(getActivity())).finish();
    }

    public Resources getContextResources() {
        if (!isAdded()) {
            Context contextA = j.a.a.a();
            if (contextA != null) {
                return contextA.getResources();
            }
            Context contextA2 = HuiYanBaseApi.a.a.a();
            if (contextA2 != null) {
                return contextA2.getResources();
            }
        }
        return getResources();
    }

    public String getResString(int i) {
        return getContextResources().getString(i);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        com.tencent.could.huiyansdk.api.g gVar = j.a.a.a;
        if (gVar != null) {
            gVar.onMainViewDestroy();
        }
        if (this.fragmentView != null) {
            this.fragmentView = null;
        }
        super.onDestroy();
    }

    public void runOnUiThread(Runnable runnable) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(runnable);
        } else {
            e.a.a.a(2, TAG, "fragment attach activity is null");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.tencent.could.huiyansdk.api.g gVar;
        View view = this.fragmentView;
        if (view == null) {
            return super.onCreateView(layoutInflater, viewGroup, bundle);
        }
        j jVar = j.a.a;
        if (view != null && (gVar = jVar.a) != null) {
            gVar.onMainViewCreate(view);
        }
        return this.fragmentView;
    }
}
