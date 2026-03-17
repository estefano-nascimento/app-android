package androidx.compose.runtime.saveable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.saveable.SaveableStateHolderImpl;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB1\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u0002¢\u0006\u0004\b\b\u0010\tJ*\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00032\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u00060\u0016R\u00020\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R4\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017"}, d2 = {"Landroidx/compose/runtime/saveable/SaveableStateHolderImpl;", "Landroidx/compose/runtime/saveable/SaveableStateHolder;", "", "", "", "", "", "p0", "<init>", "(Ljava/util/Map;)V", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "p1", "ColorUtils", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ColorUtilsCompanion", "(Ljava/lang/Object;)V", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "FlutterError", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/saveable/SaveableStateHolderImpl$RegistryHolder;", "Ljava/util/Map;", "IsEnabledMessage", "Companion", "RegistryHolder"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SaveableStateHolderImpl implements SaveableStateHolder {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    SaveableStateRegistry IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Map<Object, Map<String, List<Object>>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Map<Object, RegistryHolder> ColorUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Saver<SaveableStateHolderImpl, ?> ColorUtils = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, SaveableStateHolderImpl, Map<Object, Map<String, ? extends List<? extends Object>>>>() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderImpl$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Map<Object, Map<String, List<Object>>> invoke(SaverScope saverScope, SaveableStateHolderImpl saveableStateHolderImpl) {
            return SaveableStateHolderImpl.ColorUtils(saveableStateHolderImpl);
        }
    }, new Function1<Map<Object, Map<String, ? extends List<? extends Object>>>, SaveableStateHolderImpl>() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderImpl$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final SaveableStateHolderImpl invoke(Map<Object, Map<String, List<Object>>> map) {
            return new SaveableStateHolderImpl(map);
        }
    });

    public SaveableStateHolderImpl(Map<Object, Map<String, List<Object>>> map) {
        this.ColorUtilsCompanion = map;
        this.ColorUtils = new LinkedHashMap();
    }

    public static final /* synthetic */ Map ColorUtils(SaveableStateHolderImpl saveableStateHolderImpl) {
        Map<Object, Map<String, List<Object>>> mutableMap = MapsKt.toMutableMap(saveableStateHolderImpl.ColorUtilsCompanion);
        Iterator<T> it = saveableStateHolderImpl.ColorUtils.values().iterator();
        while (it.hasNext()) {
            ((RegistryHolder) it.next()).IsEnabledMessage(mutableMap);
        }
        if (mutableMap.isEmpty()) {
            return null;
        }
        return mutableMap;
    }

    public /* synthetic */ SaveableStateHolderImpl(LinkedHashMap linkedHashMap, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new LinkedHashMap() : linkedHashMap);
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateHolder
    public final void ColorUtils(final Object obj, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-1198538093);
        composerFlutterError.IsEnabledMessage(444418301);
        composerFlutterError.ColorUtils(obj);
        composerFlutterError.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            SaveableStateRegistry saveableStateRegistry = this.IsEnabledMessageCompanion;
            if (saveableStateRegistry != null && !saveableStateRegistry.IsEnabledMessageCompanion(obj)) {
                StringBuilder sb = new StringBuilder("Type of the key ");
                sb.append(obj);
                sb.append(" is not supported. On Android you can only use types which can be stored inside the Bundle.");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            objICustomTabsCallback_Parcel = new RegistryHolder(obj);
            composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
        }
        composerFlutterError.Messages_gKt();
        final RegistryHolder registryHolder = (RegistryHolder) objICustomTabsCallback_Parcel;
        CompositionLocalKt.ColorUtilsCompanion(new ProvidedValue(SaveableStateRegistryKt.ColorUtilsCompanion(), registryHolder.getColorUtils(), true), function2, composerFlutterError, i & 112);
        EffectsKt.IsEnabledMessageCompanion(Unit.INSTANCE, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderImpl$SaveableStateProvider$1$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                boolean zContainsKey = this.ColorUtils.ColorUtils.containsKey(obj);
                Object obj2 = obj;
                if (!zContainsKey) {
                    this.ColorUtils.ColorUtilsCompanion.remove(obj);
                    this.ColorUtils.ColorUtils.put(obj, registryHolder);
                    final SaveableStateHolderImpl.RegistryHolder registryHolder2 = registryHolder;
                    final SaveableStateHolderImpl saveableStateHolderImpl = this.ColorUtils;
                    final Object obj3 = obj;
                    return new DisposableEffectResult() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderImpl$SaveableStateProvider$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void dispose() {
                            registryHolder2.IsEnabledMessage(saveableStateHolderImpl.ColorUtilsCompanion);
                            saveableStateHolderImpl.ColorUtils.remove(obj3);
                        }
                    };
                }
                StringBuilder sb2 = new StringBuilder("Key ");
                sb2.append(obj2);
                sb2.append(" was used multiple times ");
                throw new IllegalArgumentException(sb2.toString().toString());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }, composerFlutterError);
        composerFlutterError.ArtificialStackFrames();
        composerFlutterError.Messages_gKt();
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderImpl$SaveableStateProvider$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.IsEnabledMessageCompanion.ColorUtils(obj, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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
        RegistryHolder registryHolder = this.ColorUtils.get(p0);
        if (registryHolder == null) {
            this.ColorUtilsCompanion.remove(p0);
        } else {
            registryHolder.IsEnabledMessage = false;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J5\u0010\n\u001a\u00020\t2&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u00060\u0005¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\r\u001a\u00020\u00018\u0006¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0017\u0010\u000f\u001a\u00020\u000e8\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\n\u0010\u0011R\u0016\u0010\n\u001a\u00020\u00128\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\r\u0010\u0013"}, d2 = {"Landroidx/compose/runtime/saveable/SaveableStateHolderImpl$RegistryHolder;", "", "p0", "<init>", "(Landroidx/compose/runtime/saveable/SaveableStateHolderImpl;Ljava/lang/Object;)V", "", "", "", "", "", "IsEnabledMessage", "(Ljava/util/Map;)V", "Ljava/lang/Object;", "FlutterError", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "ColorUtils", "Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "()Landroidx/compose/runtime/saveable/SaveableStateRegistry;", "", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class RegistryHolder {
        private final SaveableStateRegistry ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        boolean IsEnabledMessage = true;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Object FlutterError;

        public RegistryHolder(Object obj) {
            this.FlutterError = obj;
            this.ColorUtils = SaveableStateRegistryKt.ColorUtils((Map) SaveableStateHolderImpl.this.ColorUtilsCompanion.get(obj), new Function1<Object, Boolean>() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderImpl$RegistryHolder$registry$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object obj2) {
                    SaveableStateRegistry saveableStateRegistry = saveableStateHolderImpl.IsEnabledMessageCompanion;
                    return Boolean.valueOf(saveableStateRegistry != null ? saveableStateRegistry.IsEnabledMessageCompanion(obj2) : true);
                }

                {
                    super(1);
                }
            });
        }

        public final void IsEnabledMessage(Map<Object, Map<String, List<Object>>> p0) {
            if (this.IsEnabledMessage) {
                Map<String, List<Object>> mapIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
                if (mapIsEnabledMessageCompanion.isEmpty()) {
                    p0.remove(this.FlutterError);
                } else {
                    p0.put(this.FlutterError, mapIsEnabledMessageCompanion);
                }
            }
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final SaveableStateRegistry getColorUtils() {
            return this.ColorUtils;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/runtime/saveable/SaveableStateHolderImpl$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/runtime/saveable/SaveableStateHolderImpl;", "ColorUtils", "Landroidx/compose/runtime/saveable/Saver;", "ColorUtilsCompanion", "()Landroidx/compose/runtime/saveable/Saver;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<SaveableStateHolderImpl, ?> ColorUtilsCompanion() {
            return SaveableStateHolderImpl.ColorUtils;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SaveableStateHolderImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
