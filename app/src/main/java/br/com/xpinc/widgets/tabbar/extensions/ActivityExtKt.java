package br.com.xpinc.widgets.tabbar.extensions;

import androidx.appcompat.app.AppCompatActivity;
import androidx.view.result.ActivityResultCaller;
import br.com.xpinc.widgets.tabbar.presentation.TabBarNavController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/appcompat/app/AppCompatActivity;", "", "p0", "Lkotlin/Function1;", "Lbr/com/xpinc/widgets/tabbar/presentation/TabBarNavController;", "", "p1", "ColorUtilsCompanion", "(Landroidx/appcompat/app/AppCompatActivity;ILkotlin/jvm/functions/Function1;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ActivityExtKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final void ColorUtilsCompanion(AppCompatActivity appCompatActivity, int i, Function1<? super TabBarNavController, Unit> function1) {
        TabBarNavController tabBarNavController;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ActivityResultCaller activityResultCallerFindFragmentById = appCompatActivity.getSupportFragmentManager().findFragmentById(i);
        Object obj = null;
        if (activityResultCallerFindFragmentById instanceof TabBarNavController) {
            int i3 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i3 % 128;
            tabBarNavController = (TabBarNavController) activityResultCallerFindFragmentById;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
        } else {
            tabBarNavController = null;
        }
        if (tabBarNavController != null) {
            int i4 = ColorUtilsCompanion + 5;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(tabBarNavController);
            if (i5 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
    }
}
