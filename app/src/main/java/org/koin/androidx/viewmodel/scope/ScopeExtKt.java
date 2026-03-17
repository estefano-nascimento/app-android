package org.koin.androidx.viewmodel.scope;

import androidx.view.ViewModel;
import androidx.view.ViewModelStore;
import androidx.view.ViewModelStoreOwner;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.koin.androidx.viewmodel.ViewModelParameter;
import org.koin.androidx.viewmodel.ViewModelResolutionKt;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001aQ\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0004\u0018\u0001`\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\r\u0010\u0010"}, d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Lorg/koin/core/scope/Scope;", "Landroidx/lifecycle/ViewModelStoreOwner;", "p0", "Lkotlin/reflect/KClass;", "p1", "Lorg/koin/core/qualifier/Qualifier;", "p2", "Lkotlin/Function0;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lorg/koin/core/parameter/ParametersDefinition;", "p3", "FlutterError", "(Lorg/koin/core/scope/Scope;Landroidx/lifecycle/ViewModelStoreOwner;Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Landroidx/lifecycle/ViewModel;", "Lorg/koin/androidx/viewmodel/ViewModelParameter;", "(Lorg/koin/core/scope/Scope;Lorg/koin/androidx/viewmodel/ViewModelParameter;)Landroidx/lifecycle/ViewModel;"}, k = 2, mv = {2, 2, 0})
public final class ScopeExtKt {
    public static final <T extends ViewModel> T FlutterError(Scope scope, ViewModelStoreOwner viewModelStoreOwner, KClass<T> kClass, Qualifier qualifier, Function0<DefinitionParameters> function0) {
        ViewModelStore store = viewModelStoreOwner.getStore();
        Intrinsics.checkExpressionValueIsNotNull(store, "");
        ViewModelParameter viewModelParameter = new ViewModelParameter(kClass, qualifier, function0, null, store, null);
        return (T) ViewModelResolutionKt.ColorUtilsCompanion(ViewModelResolutionKt.IsEnabledMessageCompanion(scope, viewModelParameter), viewModelParameter);
    }

    public static final <T extends ViewModel> T FlutterError(Scope scope, ViewModelParameter<T> viewModelParameter) {
        return (T) ViewModelResolutionKt.ColorUtilsCompanion(ViewModelResolutionKt.IsEnabledMessageCompanion(scope, viewModelParameter), viewModelParameter);
    }
}
