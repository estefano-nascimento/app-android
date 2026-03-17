package com.tencent.could.huiyansdk.overseas.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentManager;
import com.dynatrace.android.callback.Callback;
import com.tencent.could.huiyansdk.R;
import com.tencent.could.huiyansdk.api.j;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.base.HuiYanBaseCallBack;
import com.tencent.could.huiyansdk.fragments.AuthingFragment;
import com.tencent.could.huiyansdk.fragments.BaseFragment;
import com.tencent.could.huiyansdk.manager.a;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.operate.HuiYanOperateBody;
import com.tencent.could.huiyansdk.operate.a;
import com.tencent.could.huiyansdk.utils.CommonUtils;

/* JADX INFO: loaded from: classes10.dex */
public class GuideFragment extends BaseFragment {
    public static final String TAG = "GuideFragment";

    public static void a(View view) {
        e.a.a.a(2, TAG, "want go to authing fragment");
        a aVar = a.C0258a.a;
        AuthingFragment authingFragment = new AuthingFragment();
        FragmentManager fragmentManager = aVar.b;
        if (fragmentManager != null) {
            if (j.a.a.d) {
                e.a.a.a(2, "AuthFragmentManager", "Activity is exit, do can not change fragment");
                return;
            }
            aVar.c = new BackStackRecord(fragmentManager);
            aVar.b.findFragmentById(R.id.txy_main_fragment);
            aVar.c.IsEnabledMessageCompanion(R.id.txy_main_fragment, authingFragment).IsEnabledMessageCompanion();
        }
    }

    private /* synthetic */ void b(View view) {
        doUserCancelEvent();
    }

    private void doUserCancelEvent() {
        String resString = getResString(R.string.txt_user_cancel_check);
        HuiYanBaseCallBack huiYanBaseCallBack = HuiYanBaseApi.a.a.b;
        if (huiYanBaseCallBack != null) {
            huiYanBaseCallBack.updateOperateInfo("UserCancel", 1, 0L, "GuidePage");
        }
        CommonUtils.sendErrorAndExitAuth(212, resString);
    }

    @Override // com.tencent.could.huiyansdk.fragments.BaseFragment
    public void backPopEvent() {
        super.backPopEvent();
        doUserCancelEvent();
    }

    @Override // com.tencent.could.huiyansdk.fragments.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.fragmentView == null) {
            View viewInflate = layoutInflater.inflate(com.tencent.cloud.overseas.R.layout.ColorUtils, viewGroup, false);
            this.fragmentView = viewInflate;
            viewInflate.findViewById(com.tencent.cloud.overseas.R.id.ColorUtils).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.could.huiyansdk.overseas.fragment.GuideFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GuideFragment.m1299xd0e31f79(view);
                }
            });
            this.fragmentView.findViewById(com.tencent.cloud.overseas.R.id.CoroutineDebuggingKt).setOnClickListener(new View.OnClickListener() { // from class: com.tencent.could.huiyansdk.overseas.fragment.GuideFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GuideFragment.m1300x961510d8(this.f$0, view);
                }
            });
        }
        HuiYanOperateBody huiYanOperateBody = a.b.a.a;
        if (huiYanOperateBody != null) {
            huiYanOperateBody.updateInfo("ShowProtocolPage", 1, 1L, System.currentTimeMillis());
        }
        return this.fragmentView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$1$onCreateView$-Landroid-view-LayoutInflater-Landroid-view-ViewGroup-Landroid-os-Bundle--Landroid-view-View-, reason: not valid java name */
    public static /* synthetic */ void m1300x961510d8(GuideFragment guideFragment, View view) {
        Callback.onClick_enter(view);
        try {
            guideFragment.b(view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$onCreateView$-Landroid-view-LayoutInflater-Landroid-view-ViewGroup-Landroid-os-Bundle--Landroid-view-View-, reason: not valid java name */
    public static /* synthetic */ void m1299xd0e31f79(View view) {
        Callback.onClick_enter(view);
        try {
            a(view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
