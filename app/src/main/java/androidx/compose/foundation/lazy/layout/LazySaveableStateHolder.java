package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\b\b\u0002\u0018\u0000 \"2\u00020\u00012\u00020\u0002:\u0001\"B1\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\u001c\u0010\b\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u000bJ*\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00072\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0005H\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0014J#\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0015J(\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00052\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\fH\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR/\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00028G@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u000f\u0010\u001f\"\u0004\b\u000f\u0010 R\u0014\u0010\u001b\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010!"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazySaveableStateHolder;", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "Landroidx/compose/runtime/saveable/SaveableStateHolder;", "p0", "", "", "", "", "p1", "<init>", "(Landroidx/compose/runtime/saveable/SaveableStateRegistry;Ljava/util/Map;)V", "(Landroidx/compose/runtime/saveable/SaveableStateRegistry;)V", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "ColorUtils", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Z", "(Ljava/lang/String;)Ljava/lang/Object;", "()Ljava/util/Map;", "Landroidx/compose/runtime/saveable/SaveableStateRegistry$Entry;", "ColorUtilsCompanion", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/saveable/SaveableStateRegistry$Entry;", "(Ljava/lang/Object;)V", "", "FlutterError", "Ljava/util/Set;", "IsEnabledMessage", "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/runtime/saveable/SaveableStateHolder;", "(Landroidx/compose/runtime/saveable/SaveableStateHolder;)V", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class LazySaveableStateHolder implements SaveableStateRegistry, SaveableStateHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableState ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Set<Object> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SaveableStateRegistry FlutterError;

    private LazySaveableStateHolder(SaveableStateRegistry saveableStateRegistry) {
        this.FlutterError = saveableStateRegistry;
        this.ColorUtils = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.IsEnabledMessage = new LinkedHashSet();
    }

    public LazySaveableStateHolder(final SaveableStateRegistry saveableStateRegistry, Map<String, ? extends List<? extends Object>> map) {
        this(SaveableStateRegistryKt.ColorUtils(map, new Function1<Object, Boolean>() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object obj) {
                SaveableStateRegistry saveableStateRegistry2 = saveableStateRegistry;
                return Boolean.valueOf(saveableStateRegistry2 != null ? saveableStateRegistry2.IsEnabledMessageCompanion(obj) : true);
            }

            {
                super(1);
            }
        }));
    }

    public final SaveableStateHolder ColorUtils() {
        return (SaveableStateHolder) this.ColorUtils.IsEnabledMessage();
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final Map<String, List<Object>> IsEnabledMessageCompanion() {
        SaveableStateHolder saveableStateHolderColorUtils = ColorUtils();
        if (saveableStateHolderColorUtils != null) {
            Iterator<T> it = this.IsEnabledMessage.iterator();
            while (it.hasNext()) {
                saveableStateHolderColorUtils.ColorUtilsCompanion(it.next());
            }
        }
        return this.FlutterError.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateHolder
    public final void ColorUtils(final Object obj, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-697180401);
        SaveableStateHolder saveableStateHolderColorUtils = ColorUtils();
        if (saveableStateHolderColorUtils == null) {
            throw new IllegalArgumentException("null wrappedHolder".toString());
        }
        saveableStateHolderColorUtils.ColorUtils(obj, function2, composerFlutterError, (i & 112) | 520);
        EffectsKt.IsEnabledMessageCompanion(obj, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$SaveableStateProvider$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                this.IsEnabledMessage.IsEnabledMessage.remove(obj);
                final LazySaveableStateHolder lazySaveableStateHolder = this.IsEnabledMessage;
                final Object obj2 = obj;
                return new DisposableEffectResult() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$SaveableStateProvider$2$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        lazySaveableStateHolder.IsEnabledMessage.add(obj2);
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, composerFlutterError);
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$SaveableStateProvider$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.IsEnabledMessage.ColorUtils(obj, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    @Override // androidx.compose.runtime.saveable.SaveableStateHolder
    public final void ColorUtilsCompanion(Object p0) {
        SaveableStateHolder saveableStateHolderColorUtils = ColorUtils();
        if (saveableStateHolderColorUtils == null) {
            throw new IllegalArgumentException("null wrappedHolder".toString());
        }
        saveableStateHolderColorUtils.ColorUtilsCompanion(p0);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n0\b0\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazySaveableStateHolder$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "p0", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/lazy/layout/LazySaveableStateHolder;", "", "", "", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/saveable/SaveableStateRegistry;)Landroidx/compose/runtime/saveable/Saver;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<LazySaveableStateHolder, Map<String, List<Object>>> IsEnabledMessageCompanion(final SaveableStateRegistry p0) {
            return SaverKt.ColorUtilsCompanion(new Function2<SaverScope, LazySaveableStateHolder, Map<String, ? extends List<? extends Object>>>() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$Companion$saver$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                public final Map<String, List<Object>> invoke(SaverScope saverScope, LazySaveableStateHolder lazySaveableStateHolder) {
                    Map<String, List<Object>> mapIsEnabledMessageCompanion = lazySaveableStateHolder.IsEnabledMessageCompanion();
                    if (mapIsEnabledMessageCompanion.isEmpty()) {
                        return null;
                    }
                    return mapIsEnabledMessageCompanion;
                }
            }, new Function1<Map<String, ? extends List<? extends Object>>, LazySaveableStateHolder>() { // from class: androidx.compose.foundation.lazy.layout.LazySaveableStateHolder$Companion$saver$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public final LazySaveableStateHolder invoke(Map<String, ? extends List<? extends Object>> map) {
                    return new LazySaveableStateHolder(p0, map);
                }

                {
                    super(1);
                }
            });
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void ColorUtils(SaveableStateHolder saveableStateHolder) {
        this.ColorUtils.IsEnabledMessage(saveableStateHolder);
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final SaveableStateRegistry.Entry ColorUtilsCompanion(String p0, Function0<? extends Object> p1) {
        return this.FlutterError.ColorUtilsCompanion(p0, p1);
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final Object ColorUtils(String p0) {
        return this.FlutterError.ColorUtils(p0);
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final boolean IsEnabledMessageCompanion(Object p0) {
        return this.FlutterError.IsEnabledMessageCompanion(p0);
    }
}
