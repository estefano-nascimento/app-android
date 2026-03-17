package androidx.view;

import androidx.fragment.app.Fragment;
import androidx.view.fragment.FragmentKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/navigation/NavBackStackEntry;", "IsEnabledMessage", "()Landroidx/navigation/NavBackStackEntry;"}, k = 3, mv = {1, 6, 0}, xi = 176)
public final class NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$8 extends Lambda implements Function0<NavBackStackEntry> {
    final /* synthetic */ String $ColorUtilsCompanion;
    final /* synthetic */ Fragment $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public final NavBackStackEntry invoke() {
        return FragmentKt.IsEnabledMessageCompanion(this.$IsEnabledMessageCompanion).ColorUtils(this.$ColorUtilsCompanion);
    }
}
