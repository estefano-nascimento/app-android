package org.koin.androidx.viewmodel.koin;

import android.os.Bundle;
import androidx.view.SavedStateRegistryOwner;
import androidx.view.ViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/ViewModel;", "T", "ColorUtilsCompanion", "()Landroidx/lifecycle/ViewModel;"}, k = 3, mv = {2, 2, 0})
public final class KoinStateVMExtKt$stateViewModel$1<T> extends Lambda implements Function0<T> {
    final /* synthetic */ SavedStateRegistryOwner $ColorUtils;
    final /* synthetic */ Koin $ColorUtilsCompanion;
    final /* synthetic */ Function0 $FlutterError;
    final /* synthetic */ Bundle $IsEnabledMessage;
    final /* synthetic */ Qualifier $IsEnabledMessageCompanion;

    /* JADX WARN: Incorrect return type in method signature: ()TT; */
    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public final ViewModel invoke() {
        Koin koin = this.$ColorUtilsCompanion;
        SavedStateRegistryOwner savedStateRegistryOwner = this.$ColorUtils;
        Qualifier qualifier = this.$IsEnabledMessageCompanion;
        Bundle bundle = this.$IsEnabledMessage;
        Function0 function0 = this.$FlutterError;
        Intrinsics.reifiedOperationMarker(4, "T");
        return KoinStateVMExtKt.ColorUtils(koin, savedStateRegistryOwner, Reflection.getOrCreateKotlinClass(ViewModel.class), qualifier, bundle, function0);
    }
}
