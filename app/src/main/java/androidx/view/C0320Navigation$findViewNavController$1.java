package androidx.view;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.navigation.Navigation$findViewNavController$1, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/View;", "p0", "ColorUtils", "(Landroid/view/View;)Landroid/view/View;"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class C0320Navigation$findViewNavController$1 extends Lambda implements Function1<View, View> {
    public static final C0320Navigation$findViewNavController$1 IsEnabledMessage = new C0320Navigation$findViewNavController$1();

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final View invoke(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    C0320Navigation$findViewNavController$1() {
        super(1);
    }
}
