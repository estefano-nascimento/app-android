package org.koin.androidx.viewmodel.scope;

import android.os.Bundle;
import androidx.view.SavedStateRegistryOwner;
import androidx.view.ViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/ViewModel;", "T", "IsEnabledMessage", "()Landroidx/lifecycle/ViewModel;"}, k = 3, mv = {2, 2, 0})
public final class ScopeStateVMExtKt$stateViewModel$1<T> extends Lambda implements Function0<T> {
    final /* synthetic */ Function0 $ColorUtils;
    final /* synthetic */ Function0 $ColorUtilsCompanion;
    final /* synthetic */ SavedStateRegistryOwner $FlutterError;
    final /* synthetic */ Qualifier $IsEnabledMessage;
    final /* synthetic */ Scope $IsEnabledMessageCompanion;

    /* JADX WARN: Incorrect return type in method signature: ()TT; */
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public final ViewModel invoke() {
        Scope scope = this.$IsEnabledMessageCompanion;
        SavedStateRegistryOwner savedStateRegistryOwner = this.$FlutterError;
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ViewModel.class);
        Qualifier qualifier = this.$IsEnabledMessage;
        Function0 function0 = this.$ColorUtils;
        return ScopeStateVMExtKt.IsEnabledMessageCompanion(scope, savedStateRegistryOwner, orCreateKotlinClass, qualifier, function0 != null ? (Bundle) function0.invoke() : null, this.$ColorUtilsCompanion);
    }
}
