package androidx.view;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityCompat;
import com.dynatrace.android.callback.Callback;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/navigation/Navigation;", "", "<init>", "()V", "Landroid/app/Activity;", "p0", "", "p1", "Landroidx/navigation/NavController;", "FlutterError", "(Landroid/app/Activity;I)Landroidx/navigation/NavController;", "Landroid/view/View;", "ColorUtils", "(Landroid/view/View;)Landroidx/navigation/NavController;", "", "IsEnabledMessageCompanion", "(Landroid/view/View;Landroidx/navigation/NavController;)V"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Navigation {
    public static final Navigation INSTANCE = new Navigation();

    private Navigation() {
    }

    @JvmStatic
    public static final NavController FlutterError(Activity p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        View viewFlutterError = ActivityCompat.FlutterError(p0, p1);
        Intrinsics.checkNotNullExpressionValue(viewFlutterError, "");
        NavController navController = (NavController) SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.generateSequence(viewFlutterError, C0320Navigation$findViewNavController$1.IsEnabledMessage), C0321Navigation$findViewNavController$2.FlutterError));
        if (navController != null) {
            return navController;
        }
        StringBuilder sb = new StringBuilder("Activity ");
        sb.append(p0);
        sb.append(" does not have a NavController set on ");
        sb.append(p1);
        throw new IllegalStateException(sb.toString());
    }

    @JvmStatic
    public static final void IsEnabledMessageCompanion(View p0, NavController p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        p0.setTag(C0322R.id.FlutterError, p1);
    }

    public static /* synthetic */ void FlutterError(NavDirections navDirections, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullParameter(navDirections, "");
            Intrinsics.checkNotNullExpressionValue(view, "");
            NavController navControllerColorUtils = ColorUtils(view);
            Intrinsics.checkNotNullParameter(navDirections, "");
            navControllerColorUtils.IsEnabledMessageCompanion(navDirections.getIsEnabledMessageCompanion(), navDirections.getColorUtils(), null);
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void FlutterError(int i, Bundle bundle, View view) {
        Callback.onClick_enter(view);
        try {
            Intrinsics.checkNotNullExpressionValue(view, "");
            ColorUtils(view).IsEnabledMessageCompanion(i, bundle, null);
        } finally {
            Callback.onClick_exit();
        }
    }

    public static final /* synthetic */ NavController ColorUtilsCompanion(View view) {
        Object tag = view.getTag(C0322R.id.FlutterError);
        if (tag instanceof WeakReference) {
            return (NavController) ((WeakReference) tag).get();
        }
        if (tag instanceof NavController) {
            return (NavController) tag;
        }
        return null;
    }

    @JvmStatic
    public static final NavController ColorUtils(View p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        NavController navController = (NavController) SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.generateSequence(p0, C0320Navigation$findViewNavController$1.IsEnabledMessage), C0321Navigation$findViewNavController$2.FlutterError));
        if (navController != null) {
            return navController;
        }
        StringBuilder sb = new StringBuilder("View ");
        sb.append(p0);
        sb.append(" does not have a NavController set");
        throw new IllegalStateException(sb.toString());
    }
}
