package org.koin.android.viewmodel.ext.android;

import androidx.view.ViewModel;
import androidx.view.ViewModelStoreOwner;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/lifecycle/ViewModel;", "T", "invoke", "()Landroid/arch/lifecycle/ViewModel;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
public final class ViewModelStoreOwnerExtKt$viewModel$2<T> extends Lambda implements Function0<T> {
    final /* synthetic */ Qualifier ColorUtils;
    final /* synthetic */ ViewModelStoreOwner FlutterError;
    final /* synthetic */ Function0 IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        ViewModelStoreOwner viewModelStoreOwner = this.FlutterError;
        Qualifier qualifier = this.ColorUtils;
        Function0 function0 = this.IsEnabledMessage;
        Intrinsics.reifiedOperationMarker(4, "T");
        return ViewModelStoreOwnerExtKt.IsEnabledMessage(viewModelStoreOwner, Reflection.getOrCreateKotlinClass(ViewModel.class), qualifier, function0);
    }
}
