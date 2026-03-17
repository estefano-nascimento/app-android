package org.koin.androidx.viewmodel.scope;

import android.os.Bundle;
import androidx.view.SavedStateRegistryOwner;
import androidx.view.ViewModel;
import androidx.view.ViewModelStore;
import androidx.view.ViewModelStoreOwner;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.koin.androidx.viewmodel.ViewModelParameter;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a[\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bj\u0004\u0018\u0001`\r¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Lorg/koin/core/scope/Scope;", "Landroidx/savedstate/SavedStateRegistryOwner;", "p0", "Lkotlin/reflect/KClass;", "p1", "Lorg/koin/core/qualifier/Qualifier;", "p2", "Landroid/os/Bundle;", "p3", "Lkotlin/Function0;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lorg/koin/core/parameter/ParametersDefinition;", "p4", "IsEnabledMessageCompanion", "(Lorg/koin/core/scope/Scope;Landroidx/savedstate/SavedStateRegistryOwner;Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Landroid/os/Bundle;Lkotlin/jvm/functions/Function0;)Landroidx/lifecycle/ViewModel;"}, k = 2, mv = {2, 2, 0})
public final class ScopeStateVMExtKt {
    public static final <T extends ViewModel> T IsEnabledMessageCompanion(Scope scope, SavedStateRegistryOwner savedStateRegistryOwner, KClass<T> kClass, Qualifier qualifier, Bundle bundle, Function0<DefinitionParameters> function0) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (savedStateRegistryOwner instanceof ViewModelStoreOwner) {
            ViewModelStore store = ((ViewModelStoreOwner) savedStateRegistryOwner).getStore();
            Intrinsics.checkExpressionValueIsNotNull(store, "");
            return (T) ScopeExtKt.FlutterError(scope, new ViewModelParameter(kClass, qualifier, function0, bundle2, store, savedStateRegistryOwner));
        }
        StringBuilder sb = new StringBuilder("getStateViewModel error - Can't get ViewModelStore from ");
        sb.append(savedStateRegistryOwner);
        throw new IllegalStateException(sb.toString().toString());
    }
}
