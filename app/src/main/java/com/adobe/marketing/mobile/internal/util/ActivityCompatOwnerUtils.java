package com.adobe.marketing.mobile.internal.util;

import android.app.Activity;
import android.view.View;
import androidx.view.C0311ViewTreeLifecycleOwner;
import androidx.view.LifecycleOwner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\b"}, d2 = {"Lcom/adobe/marketing/mobile/internal/util/ActivityCompatOwnerUtils;", "", "<init>", "()V", "Landroid/app/Activity;", "activityToAttach", "", "attachActivityCompatOwner$core_phoneRelease", "(Landroid/app/Activity;)V", "activityToDetach", "detachActivityCompatOwner$core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ActivityCompatOwnerUtils {
    public final void attachActivityCompatOwner$core_phoneRelease(Activity activityToAttach) {
        Intrinsics.checkNotNullParameter(activityToAttach, "");
        View decorView = activityToAttach.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "");
        if (C0311ViewTreeLifecycleOwner.get(decorView) != null) {
            return;
        }
        ActivityCompatOwner activityCompatOwner = new ActivityCompatOwner();
        activityCompatOwner.onCreate$core_phoneRelease();
        activityCompatOwner.attachToView$core_phoneRelease(decorView);
    }

    public final void detachActivityCompatOwner$core_phoneRelease(Activity activityToDetach) {
        Intrinsics.checkNotNullParameter(activityToDetach, "");
        View decorView = activityToDetach.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "");
        LifecycleOwner lifecycleOwner = C0311ViewTreeLifecycleOwner.get(decorView);
        if (lifecycleOwner instanceof ActivityCompatOwner) {
            ActivityCompatOwner activityCompatOwner = (ActivityCompatOwner) lifecycleOwner;
            activityCompatOwner.detachFromView$core_phoneRelease(decorView);
            activityCompatOwner.onDestroy$core_phoneRelease();
        }
    }
}
