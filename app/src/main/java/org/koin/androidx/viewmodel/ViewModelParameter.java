package org.koin.androidx.viewmodel;

import android.os.Bundle;
import androidx.view.SavedStateRegistryOwner;
import androidx.view.ViewModelStore;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import org.koin.core.parameter.DefinitionParameters;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001BY\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0007¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0007¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\t8\u0007¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0007¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u000f8\u0007¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\r8\u0007¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e"}, d2 = {"Lorg/koin/androidx/viewmodel/ViewModelParameter;", "", "T", "Lkotlin/reflect/KClass;", "p0", "Lorg/koin/core/qualifier/Qualifier;", "p1", "Lkotlin/Function0;", "Lorg/koin/core/parameter/DefinitionParameters;", "Lorg/koin/core/parameter/ParametersDefinition;", "p2", "Landroid/os/Bundle;", "p3", "Landroidx/lifecycle/ViewModelStore;", "p4", "Landroidx/savedstate/SavedStateRegistryOwner;", "p5", "<init>", "(Lkotlin/reflect/KClass;Lorg/koin/core/qualifier/Qualifier;Lkotlin/jvm/functions/Function0;Landroid/os/Bundle;Landroidx/lifecycle/ViewModelStore;Landroidx/savedstate/SavedStateRegistryOwner;)V", "ColorUtils", "Landroid/os/Bundle;", "IsEnabledMessage", "Lkotlin/reflect/KClass;", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function0;", "ColorUtilsCompanion", "Lorg/koin/core/qualifier/Qualifier;", "FlutterError", "Landroidx/savedstate/SavedStateRegistryOwner;", "WakelockPlusApi", "Landroidx/lifecycle/ViewModelStore;", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 2, 0})
public final class ViewModelParameter<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final Bundle IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final Qualifier IsEnabledMessageCompanion;
    final SavedStateRegistryOwner FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final KClass<T> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final Function0<DefinitionParameters> ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    final ViewModelStore WakelockPlusApiCompanion;

    public ViewModelParameter(KClass<T> kClass, Qualifier qualifier, Function0<DefinitionParameters> function0, Bundle bundle, ViewModelStore viewModelStore, SavedStateRegistryOwner savedStateRegistryOwner) {
        this.ColorUtils = kClass;
        this.IsEnabledMessageCompanion = qualifier;
        this.ColorUtilsCompanion = function0;
        this.IsEnabledMessage = bundle;
        this.WakelockPlusApiCompanion = viewModelStore;
        this.FlutterError = savedStateRegistryOwner;
    }
}
