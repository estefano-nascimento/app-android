package androidx.view;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/navigation/PopUpToBuilder;", "", "IsEnabledMessageCompanion", "(Landroidx/navigation/PopUpToBuilder;)V"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class NavOptionsBuilder$popUpTo$1 extends Lambda implements Function1<PopUpToBuilder, Unit> {
    public static final NavOptionsBuilder$popUpTo$1 IsEnabledMessageCompanion = new NavOptionsBuilder$popUpTo$1();

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(PopUpToBuilder popUpToBuilder) {
        IsEnabledMessageCompanion(popUpToBuilder);
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessageCompanion(PopUpToBuilder popUpToBuilder) {
        Intrinsics.checkNotNullParameter(popUpToBuilder, "");
    }

    NavOptionsBuilder$popUpTo$1() {
        super(1);
    }
}
