package org.koin.androidx.viewmodel.koin;

import androidx.view.ViewModel;
import androidx.view.ViewModelStoreOwner;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/ViewModel;", "T", "FlutterError", "()Landroidx/lifecycle/ViewModel;"}, k = 3, mv = {2, 2, 0})
public final class KoinExtKt$viewModel$1<T> extends Lambda implements Function0<T> {
    final /* synthetic */ Function0 $ColorUtils;
    final /* synthetic */ Koin $ColorUtilsCompanion;
    final /* synthetic */ Qualifier $FlutterError;
    final /* synthetic */ ViewModelStoreOwner $IsEnabledMessageCompanion;

    /* JADX WARN: Incorrect return type in method signature: ()TT; */
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public final ViewModel invoke() {
        Koin koin = this.$ColorUtilsCompanion;
        ViewModelStoreOwner viewModelStoreOwner = this.$IsEnabledMessageCompanion;
        Qualifier qualifier = this.$FlutterError;
        Function0 function0 = this.$ColorUtils;
        Intrinsics.reifiedOperationMarker(4, "T");
        return KoinExtKt.IsEnabledMessageCompanion(koin, viewModelStoreOwner, Reflection.getOrCreateKotlinClass(ViewModel.class), qualifier, function0);
    }
}
