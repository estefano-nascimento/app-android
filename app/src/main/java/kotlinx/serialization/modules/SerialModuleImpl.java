package kotlinx.serialization.modules;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.internal.PlatformKt;
import kotlinx.serialization.modules.ContextualProvider;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001BÜ\u0001\u0012\u0016\u0010\u0005\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012*\u0010\u0007\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u0002\u0012.\u0010\u000b\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\t0\bj\u0006\u0012\u0002\b\u0003`\n0\u0002\u0012&\u0010\r\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u0002\u00127\u0010\u0011\u001a3\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012%\u0012#\u0012\u000b\u0012\t\u0018\u00010\f¢\u0006\u0002\b\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000f0\bj\u0006\u0012\u0002\b\u0003`\u00100\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017JA\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\"\b\b\u0000\u0010\u0019*\u00020\u00182\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ9\u0010\u001d\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\b\b\u0000\u0010\u0019*\u00020\u00182\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00032\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ=\u0010\u001f\u001a\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u000f\"\b\b\u0000\u0010\u0019*\u00020\u00182\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u001f\u0010 R$\u0010\u001f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!RE\u0010\u001b\u001a3\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012%\u0012#\u0012\u000b\u0012\t\u0018\u00010\f¢\u0006\u0002\b\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u000f0\bj\u0006\u0012\u0002\b\u0003`\u00100\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R<\u0010\u0016\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\t0\bj\u0006\u0012\u0002\b\u0003`\n0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010!R4\u0010\u001d\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!R5\u0010\"\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010!"}, d2 = {"Lkotlinx/serialization/modules/SerialModuleImpl;", "Lkotlinx/serialization/modules/SerializersModule;", "", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/modules/ContextualProvider;", "p0", "Lkotlinx/serialization/KSerializer;", "p1", "Lkotlin/Function1;", "Lkotlinx/serialization/SerializationStrategy;", "Lkotlinx/serialization/modules/PolymorphicSerializerProvider;", "p2", "", "p3", "Lkotlin/ParameterName;", "Lkotlinx/serialization/DeserializationStrategy;", "Lkotlinx/serialization/modules/PolymorphicDeserializerProvider;", "p4", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "Lkotlinx/serialization/modules/SerializersModuleCollector;", "", "ColorUtils", "(Lkotlinx/serialization/modules/SerializersModuleCollector;)V", "", "T", "", "FlutterError", "(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/KSerializer;", "IsEnabledMessageCompanion", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Lkotlinx/serialization/SerializationStrategy;", "IsEnabledMessage", "(Lkotlin/reflect/KClass;Ljava/lang/String;)Lkotlinx/serialization/DeserializationStrategy;", "Ljava/util/Map;", "ColorUtilsCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SerialModuleImpl extends SerializersModule {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Map<KClass<?>, Map<String, KSerializer<?>>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Map<KClass<?>, Function1<String, DeserializationStrategy<?>>> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Map<KClass<?>, ContextualProvider> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Map<KClass<?>, Map<KClass<?>, KSerializer<?>>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Map<KClass<?>, Function1<?, SerializationStrategy<?>>> ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SerialModuleImpl(Map<KClass<?>, ? extends ContextualProvider> map, Map<KClass<?>, ? extends Map<KClass<?>, ? extends KSerializer<?>>> map2, Map<KClass<?>, ? extends Function1<?, ? extends SerializationStrategy<?>>> map3, Map<KClass<?>, ? extends Map<String, ? extends KSerializer<?>>> map4, Map<KClass<?>, ? extends Function1<? super String, ? extends DeserializationStrategy<?>>> map5) {
        super(null);
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(map2, "");
        Intrinsics.checkNotNullParameter(map3, "");
        Intrinsics.checkNotNullParameter(map4, "");
        Intrinsics.checkNotNullParameter(map5, "");
        this.IsEnabledMessage = map;
        this.ColorUtilsCompanion = map2;
        this.ColorUtils = map3;
        this.IsEnabledMessageCompanion = map4;
        this.FlutterError = map5;
    }

    @Override // kotlinx.serialization.modules.SerializersModule
    public final <T> SerializationStrategy<T> IsEnabledMessageCompanion(KClass<? super T> p0, T p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!PlatformKt.ColorUtilsCompanion(p1, p0)) {
            return null;
        }
        Map<KClass<?>, KSerializer<?>> map = this.ColorUtilsCompanion.get(p0);
        KSerializer<?> kSerializer = map != null ? map.get(Reflection.getOrCreateKotlinClass(p1.getClass())) : null;
        KSerializer<?> kSerializer2 = kSerializer instanceof SerializationStrategy ? kSerializer : null;
        if (kSerializer2 != null) {
            return kSerializer2;
        }
        Function1<?, SerializationStrategy<?>> function1 = this.ColorUtils.get(p0);
        Function1<?, SerializationStrategy<?>> function12 = TypeIntrinsics.isFunctionOfArity(function1, 1) ? function1 : null;
        if (function12 != null) {
            return (SerializationStrategy) function12.invoke(p1);
        }
        return null;
    }

    @Override // kotlinx.serialization.modules.SerializersModule
    public final <T> DeserializationStrategy<? extends T> IsEnabledMessage(KClass<? super T> p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Map<String, KSerializer<?>> map = this.IsEnabledMessageCompanion.get(p0);
        KSerializer<?> kSerializer = map != null ? map.get(p1) : null;
        if (!(kSerializer instanceof KSerializer)) {
            kSerializer = null;
        }
        if (kSerializer != null) {
            return kSerializer;
        }
        Function1<String, DeserializationStrategy<?>> function1 = this.FlutterError.get(p0);
        Function1<String, DeserializationStrategy<?>> function12 = TypeIntrinsics.isFunctionOfArity(function1, 1) ? function1 : null;
        if (function12 != null) {
            return (DeserializationStrategy) function12.invoke(p1);
        }
        return null;
    }

    @Override // kotlinx.serialization.modules.SerializersModule
    public final <T> KSerializer<T> FlutterError(KClass<T> p0, List<? extends KSerializer<?>> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        ContextualProvider contextualProvider = this.IsEnabledMessage.get(p0);
        KSerializer<?> kSerializerColorUtilsCompanion = contextualProvider != null ? contextualProvider.ColorUtilsCompanion(p1) : null;
        if (kSerializerColorUtilsCompanion instanceof KSerializer) {
            return (KSerializer<T>) kSerializerColorUtilsCompanion;
        }
        return null;
    }

    @Override // kotlinx.serialization.modules.SerializersModule
    public final void ColorUtils(SerializersModuleCollector p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        for (Map.Entry<KClass<?>, ContextualProvider> entry : this.IsEnabledMessage.entrySet()) {
            KClass<?> key = entry.getKey();
            ContextualProvider value = entry.getValue();
            if (value instanceof ContextualProvider.Argless) {
                Intrinsics.checkNotNull(key, "");
                KSerializer<?> kSerializer = ((ContextualProvider.Argless) value).ColorUtils;
                Intrinsics.checkNotNull(kSerializer, "");
                p0.IsEnabledMessage(key, kSerializer);
            } else if (value instanceof ContextualProvider.WithTypeArguments) {
                p0.ColorUtilsCompanion(key, ((ContextualProvider.WithTypeArguments) value).IsEnabledMessageCompanion);
            }
        }
        for (Map.Entry<KClass<?>, Map<KClass<?>, KSerializer<?>>> entry2 : this.ColorUtilsCompanion.entrySet()) {
            KClass<?> key2 = entry2.getKey();
            for (Map.Entry<KClass<?>, KSerializer<?>> entry3 : entry2.getValue().entrySet()) {
                KClass<?> key3 = entry3.getKey();
                KSerializer<?> value2 = entry3.getValue();
                Intrinsics.checkNotNull(key2, "");
                Intrinsics.checkNotNull(key3, "");
                Intrinsics.checkNotNull(value2, "");
                p0.ColorUtils(key2, key3, value2);
            }
        }
        for (Map.Entry<KClass<?>, Function1<?, SerializationStrategy<?>>> entry4 : this.ColorUtils.entrySet()) {
            KClass<?> key4 = entry4.getKey();
            Function1<?, SerializationStrategy<?>> value3 = entry4.getValue();
            Intrinsics.checkNotNull(key4, "");
            Intrinsics.checkNotNull(value3, "");
            p0.IsEnabledMessage(key4, (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(value3, 1));
        }
        for (Map.Entry<KClass<?>, Function1<String, DeserializationStrategy<?>>> entry5 : this.FlutterError.entrySet()) {
            KClass<?> key5 = entry5.getKey();
            Function1<String, DeserializationStrategy<?>> value4 = entry5.getValue();
            Intrinsics.checkNotNull(key5, "");
            Intrinsics.checkNotNull(value4, "");
            p0.ColorUtils(key5, (Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(value4, 1));
        }
    }
}
