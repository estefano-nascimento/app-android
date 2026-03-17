package org.koin.androidx.viewmodel.scope;

import android.os.Bundle;
import androidx.view.SavedStateRegistryOwner;
import androidx.view.ViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/ViewModel;", "T", "FlutterError", "()Landroidx/lifecycle/ViewModel;"}, k = 3, mv = {2, 2, 0})
final class ScopeStateVMExtKt$stateViewModel$2<T> extends Lambda implements Function0<T> {
    final /* synthetic */ Qualifier $ColorUtils;
    final /* synthetic */ Function0 $ColorUtilsCompanion;
    final /* synthetic */ Bundle $FlutterError;
    final /* synthetic */ KClass $IsEnabledMessage;
    final /* synthetic */ SavedStateRegistryOwner $IsEnabledMessageCompanion;
    final /* synthetic */ Scope $WakelockPlusApi;

    /* JADX WARN: Incorrect return type in method signature: ()TT; */
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public final ViewModel invoke() {
        return ScopeStateVMExtKt.IsEnabledMessageCompanion(this.$WakelockPlusApi, this.$IsEnabledMessageCompanion, this.$IsEnabledMessage, this.$ColorUtils, this.$FlutterError, this.$ColorUtilsCompanion);
    }
}
