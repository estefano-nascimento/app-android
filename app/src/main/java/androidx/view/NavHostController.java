package androidx.view;

import android.content.Context;
import androidx.view.LifecycleOwner;
import androidx.view.OnBackPressedDispatcher;
import androidx.view.ViewModelStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\n¢\u0006\u0004\b\b\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u000f¢\u0006\u0004\b\b\u0010\u0010"}, d2 = {"Landroidx/navigation/NavHostController;", "Landroidx/navigation/NavController;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "", "ColorUtilsCompanion", "(Z)V", "Landroidx/lifecycle/LifecycleOwner;", "(Landroidx/lifecycle/LifecycleOwner;)V", "Landroidx/activity/OnBackPressedDispatcher;", "ColorUtils", "(Landroidx/activity/OnBackPressedDispatcher;)V", "Landroidx/lifecycle/ViewModelStore;", "(Landroidx/lifecycle/ViewModelStore;)V"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class NavHostController extends NavController {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavHostController(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
    }

    @Override // androidx.view.NavController
    public final void ColorUtilsCompanion(LifecycleOwner p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        super.ColorUtilsCompanion(p0);
    }

    @Override // androidx.view.NavController
    public final void ColorUtils(OnBackPressedDispatcher p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        super.ColorUtils(p0);
    }

    @Override // androidx.view.NavController
    public final void ColorUtilsCompanion(boolean p0) {
        super.ColorUtilsCompanion(p0);
    }

    @Override // androidx.view.NavController
    public final void ColorUtilsCompanion(ViewModelStore p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        super.ColorUtilsCompanion(p0);
    }
}
