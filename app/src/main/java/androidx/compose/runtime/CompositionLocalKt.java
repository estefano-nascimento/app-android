package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u0007\u001a,\u0010\u0000\u001a\u00020\u00012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t2\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\n\u001a<\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u000b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\t0\f\"\u0006\u0012\u0002\b\u00030\t2\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\r\u001a0\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00100\u000f\"\u0004\b\u0000\u0010\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0005\u001a \u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00100\u000f\"\u0004\b\u0000\u0010\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0005¨\u0006\u0015"}, d2 = {"CompositionLocalProvider", "", "context", "Landroidx/compose/runtime/CompositionLocalContext;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/runtime/CompositionLocalContext;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "value", "Landroidx/compose/runtime/ProvidedValue;", "(Landroidx/compose/runtime/ProvidedValue;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "values", "", "([Landroidx/compose/runtime/ProvidedValue;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "compositionLocalOf", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "T", "policy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "defaultFactory", "staticCompositionLocalOf", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CompositionLocalKt {
    public static /* synthetic */ ProvidableCompositionLocal ColorUtils(Function0 function0) {
        return new DynamicProvidableCompositionLocal(SnapshotStateKt.WakelockPlusApiCompanion(), function0);
    }

    public static final <T> ProvidableCompositionLocal<T> ColorUtils(SnapshotMutationPolicy<T> snapshotMutationPolicy, Function0<? extends T> function0) {
        return new DynamicProvidableCompositionLocal(snapshotMutationPolicy, function0);
    }

    public static final <T> ProvidableCompositionLocal<T> IsEnabledMessage(Function0<? extends T> function0) {
        return new StaticProvidableCompositionLocal(function0);
    }

    public static final void IsEnabledMessageCompanion(final ProvidedValue<?>[] providedValueArr, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-1390796515);
        composerFlutterError.FlutterError(providedValueArr);
        function2.invoke(composerFlutterError, Integer.valueOf((i >> 3) & 14));
        composerFlutterError.WakelockPlusApiCompanion();
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.CompositionLocalKt$CompositionLocalProvider$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ProvidedValue<?>[] providedValueArr2 = providedValueArr;
                    CompositionLocalKt.IsEnabledMessageCompanion((ProvidedValue<?>[]) Arrays.copyOf(providedValueArr2, providedValueArr2.length), function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }

    public static final void ColorUtilsCompanion(final ProvidedValue<?> providedValue, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-1350970552);
        composerFlutterError.FlutterError(providedValue);
        function2.invoke(composerFlutterError, Integer.valueOf((i >> 3) & 14));
        composerFlutterError.ToggleMessage();
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.CompositionLocalKt$CompositionLocalProvider$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    CompositionLocalKt.ColorUtilsCompanion(providedValue, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }

    public static final void IsEnabledMessageCompanion(final CompositionLocalContext compositionLocalContext, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(1853897736);
        int i2 = (i & 14) == 0 ? (composerFlutterError.IsEnabledMessageCompanion(compositionLocalContext) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function2) ? 32 : 16;
        }
        if ((i2 & 91) != 18 || !composerFlutterError.ICustomTabsServiceDefault()) {
            PersistentCompositionLocalMap isEnabledMessage = compositionLocalContext.getIsEnabledMessage();
            ArrayList arrayList = new ArrayList(isEnabledMessage.size());
            for (Map.Entry<CompositionLocal<Object>, State<? extends Object>> entry : isEnabledMessage.entrySet()) {
                CompositionLocal<Object> key = entry.getKey();
                Intrinsics.checkNotNull(key, "");
                arrayList.add(new ProvidedValue((ProvidableCompositionLocal) key, entry.getValue().getIsEnabledMessage(), true));
            }
            ProvidedValue[] providedValueArr = (ProvidedValue[]) arrayList.toArray(new ProvidedValue[0]);
            IsEnabledMessageCompanion((ProvidedValue<?>[]) Arrays.copyOf(providedValueArr, providedValueArr.length), function2, composerFlutterError, (i2 & 112) | 8);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.CompositionLocalKt$CompositionLocalProvider$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    CompositionLocalKt.IsEnabledMessageCompanion(compositionLocalContext, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }
}
