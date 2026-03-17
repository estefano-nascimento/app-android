package org.koin.androidx.viewmodel.ext.android;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.ViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.koin.android.ext.android.ComponentCallbackExtKt;
import org.koin.androidx.viewmodel.koin.KoinExtKt;
import org.koin.androidx.viewmodel.koin.KoinStateVMExtKt;
import org.koin.core.Koin;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\f\u001aS\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\t¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/fragment/app/Fragment;", "Lkotlin/reflect/KClass;", "p0", "Lorg/koin/core/qualifier/Qualifier;", "p1", "Lkotlin/Function0;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lorg/koin/core/parameter/ParametersDefinition;", "p2", "ColorUtilsCompanion", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;)Landroidx/lifecycle/ViewModel;", "Landroid/os/Bundle;", "p3", "ColorUtils", "(Landroidx/fragment/app/Fragment;Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Landroid/os/Bundle;Lkotlin/jvm/functions/Function0;)Landroidx/lifecycle/ViewModel;"}, k = 2, mv = {2, 2, 0})
public final class FragmentExtKt {
    public static final <T extends ViewModel> T ColorUtilsCompanion(Fragment fragment, KClass<T> kClass, Qualifier qualifier, Function0<DefinitionParameters> function0) {
        Koin koinColorUtils = ComponentCallbackExtKt.ColorUtils(fragment);
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkExpressionValueIsNotNull(fragmentActivityRequireActivity, "");
        return (T) KoinExtKt.IsEnabledMessageCompanion(koinColorUtils, fragmentActivityRequireActivity, kClass, qualifier, function0);
    }

    public static final <T extends ViewModel> T ColorUtils(Fragment fragment, KClass<T> kClass, Qualifier qualifier, Bundle bundle, Function0<DefinitionParameters> function0) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        Koin koinColorUtils = ComponentCallbackExtKt.ColorUtils(fragment);
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkExpressionValueIsNotNull(fragmentActivityRequireActivity, "");
        return (T) KoinStateVMExtKt.ColorUtils(koinColorUtils, fragmentActivityRequireActivity, kClass, qualifier, bundle2, function0);
    }
}
