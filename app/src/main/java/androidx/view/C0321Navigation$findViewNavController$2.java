package androidx.view;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.Navigation$findViewNavController$2, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "p0", "Landroidx/navigation/NavController;", "ColorUtils", "(Landroid/view/View;)Landroidx/navigation/NavController;"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class C0321Navigation$findViewNavController$2 extends Lambda implements Function1<View, NavController> {
    public static final C0321Navigation$findViewNavController$2 FlutterError = new C0321Navigation$findViewNavController$2();

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final NavController invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        Navigation navigation = Navigation.INSTANCE;
        return Navigation.ColorUtilsCompanion(view);
    }

    C0321Navigation$findViewNavController$2() {
        super(1);
    }
}
