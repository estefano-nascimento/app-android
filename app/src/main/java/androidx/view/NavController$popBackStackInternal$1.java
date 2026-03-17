package androidx.view;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/navigation/NavBackStackEntry;", "p0", "", "IsEnabledMessage", "(Landroidx/navigation/NavBackStackEntry;)V"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class NavController$popBackStackInternal$1 extends Lambda implements Function1<NavBackStackEntry, Unit> {
    public static final NavController$popBackStackInternal$1 IsEnabledMessage = new NavController$popBackStackInternal$1();

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(NavBackStackEntry navBackStackEntry) {
        IsEnabledMessage(navBackStackEntry);
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessage(NavBackStackEntry navBackStackEntry) {
        Intrinsics.checkNotNullParameter(navBackStackEntry, "");
    }

    NavController$popBackStackInternal$1() {
        super(1);
    }
}
