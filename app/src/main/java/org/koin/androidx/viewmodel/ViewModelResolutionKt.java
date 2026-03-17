package org.koin.androidx.viewmodel;

import androidx.view.AbstractSavedStateViewModelFactory;
import androidx.view.ViewModel;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0000¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Lorg/koin/core/scope/Scope;", "Lorg/koin/androidx/viewmodel/ViewModelParameter;", "p0", "Landroidx/lifecycle/ViewModelProvider;", "IsEnabledMessageCompanion", "(Lorg/koin/core/scope/Scope;Lorg/koin/androidx/viewmodel/ViewModelParameter;)Landroidx/lifecycle/ViewModelProvider;", "ColorUtilsCompanion", "(Landroidx/lifecycle/ViewModelProvider;Lorg/koin/androidx/viewmodel/ViewModelParameter;)Landroidx/lifecycle/ViewModel;"}, k = 2, mv = {2, 2, 0})
public final class ViewModelResolutionKt {
    public static final <T extends ViewModel> ViewModelProvider IsEnabledMessageCompanion(Scope scope, ViewModelParameter<T> viewModelParameter) {
        AbstractSavedStateViewModelFactory abstractSavedStateViewModelFactoryColorUtilsCompanion;
        ViewModelStore viewModelStore = viewModelParameter.WakelockPlusApiCompanion;
        if (viewModelParameter.IsEnabledMessage != null) {
            abstractSavedStateViewModelFactoryColorUtilsCompanion = ViewModelFactoryKt.IsEnabledMessageCompanion(scope, viewModelParameter);
        } else {
            abstractSavedStateViewModelFactoryColorUtilsCompanion = ViewModelFactoryKt.ColorUtilsCompanion(scope, viewModelParameter);
        }
        return new ViewModelProvider(viewModelStore, abstractSavedStateViewModelFactoryColorUtilsCompanion);
    }

    public static final <T extends ViewModel> T ColorUtilsCompanion(ViewModelProvider viewModelProvider, ViewModelParameter<T> viewModelParameter) {
        Class<T> javaClass = JvmClassMappingKt.getJavaClass((KClass) viewModelParameter.ColorUtils);
        Qualifier qualifier = viewModelParameter.IsEnabledMessageCompanion;
        if (viewModelParameter.IsEnabledMessageCompanion != null) {
            T t = (T) viewModelProvider.get(String.valueOf(qualifier), javaClass);
            Intrinsics.checkExpressionValueIsNotNull(t, "");
            return t;
        }
        T t2 = (T) viewModelProvider.get(javaClass);
        Intrinsics.checkExpressionValueIsNotNull(t2, "");
        return t2;
    }
}
