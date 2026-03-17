package androidx.view;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.navigation.ActivityKt, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroid/app/Activity;", "", "p0", "Landroidx/navigation/NavController;", "ColorUtilsCompanion", "(Landroid/app/Activity;I)Landroidx/navigation/NavController;"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class Activity {
    public static final NavController ColorUtilsCompanion(android.app.Activity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "");
        return Navigation.FlutterError(activity, i);
    }
}
