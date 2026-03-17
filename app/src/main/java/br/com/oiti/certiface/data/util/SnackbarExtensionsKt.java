package br.com.oiti.certiface.data.util;

import android.graphics.Color;
import android.view.View;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.snackbar.Snackbar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lcom/google/android/material/snackbar/Snackbar;", "", "p0", "", "p1", "Lkotlin/Function1;", "Landroid/view/View;", "", "p2", "IsEnabledMessage", "(Lcom/google/android/material/snackbar/Snackbar;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V"}, k = 2, mv = {1, 4, 2})
public final class SnackbarExtensionsKt {
    public static final void IsEnabledMessage(Snackbar snackbar, String str, Integer num, final Function1<? super View, Unit> function1) {
        Intrinsics.checkNotNullParameter(snackbar, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(function1, "");
        snackbar.setAction(str, new View.OnClickListener() { // from class: br.com.oiti.certiface.data.util.SnackbarExtensionsKt$sam$android_view_View_OnClickListener$0
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                Callback.onClick_enter(view);
                try {
                    Intrinsics.checkNotNullExpressionValue(function1.invoke(view), "");
                } finally {
                    Callback.onClick_exit();
                }
            }
        });
        if (num != null) {
            snackbar.setActionTextColor(num.intValue());
        }
        if (num != null) {
            snackbar.setBackgroundTint(Color.parseColor("#505AFF"));
        }
    }
}
