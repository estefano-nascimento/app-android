package org.koin.android.viewmodel.compat;

import androidx.view.ViewModelStoreOwner;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.koin.android.viewmodel.scope.ScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/ViewModel;", "T", "invoke", "()Landroid/arch/lifecycle/ViewModel;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class ScopeCompat$viewModel$1<T> extends Lambda implements Function0<T> {
    final /* synthetic */ Scope ColorUtils;
    final /* synthetic */ Function0 ColorUtilsCompanion;
    final /* synthetic */ ViewModelStoreOwner FlutterError;
    final /* synthetic */ Class IsEnabledMessage;
    final /* synthetic */ Qualifier IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        return ScopeExtKt.ColorUtilsCompanion(this.ColorUtils, this.FlutterError, JvmClassMappingKt.getKotlinClass(this.IsEnabledMessage), this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
    }
}
