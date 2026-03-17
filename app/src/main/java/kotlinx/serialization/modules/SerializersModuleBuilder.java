package kotlinx.serialization.modules;

import com.samsung.android.sdk.samsungpay.v2.InternalConst;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.modules.ContextualProvider;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003JX\u0010\u0010\u001a\u00020\u000f\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062/\u0010\u000e\u001a+\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0012\u001a\u00020\u000f\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013JM\u0010\u0017\u001a\u00020\u000f\"\b\b\u0000\u0010\u0014*\u00020\u0004\"\b\b\u0001\u0010\u0015*\u00028\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018JV\u0010\u0017\u001a\u00020\u000f\"\b\b\u0000\u0010\u0014*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062-\u0010\u000e\u001a)\u0012\u0015\u0012\u0013\u0018\u00010\u0019¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001a\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u001b0\bH\u0017¢\u0006\u0004\b\u0017\u0010\u0011JR\u0010\u0012\u001a\u00020\u000f\"\b\b\u0000\u0010\u0014*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062)\u0010\u000e\u001a%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d0\bH\u0017¢\u0006\u0004\b\u0012\u0010\u0011J^\u0010\u001f\u001a\u00020\u000f\"\b\b\u0000\u0010\u0014*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062-\u0010\u000e\u001a)\u0012\u0015\u0012\u0013\u0018\u00010\u0019¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001a\u0012\u000e\u0012\f\u0012\u0006\b\u0001\u0012\u00028\u0000\u0018\u00010\u001b0\b2\u0006\u0010\u0016\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\u001f\u0010 JZ\u0010!\u001a\u00020\u000f\"\b\b\u0000\u0010\u0014*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062)\u0010\u000e\u001a%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d0\b2\u0006\u0010\u0016\u001a\u00020\u001eH\u0000¢\u0006\u0004\b!\u0010 JU\u0010\u0012\u001a\u00020\u000f\"\b\b\u0000\u0010\u0014*\u00020\u0004\"\b\b\u0001\u0010\u0015*\u00028\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\n2\u0006\u0010\"\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\u0012\u0010#J7\u0010\u001f\u001a\u00020\u000f\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u000e\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u001eH\u0000¢\u0006\u0004\b\u001f\u0010%R$\u0010\u0017\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0004\u0012\u00020$0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010'RO\u0010!\u001a=\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012/\u0012-\u0012\u0015\u0012\u0013\u0018\u00010\u0019¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001a\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001b0\bj\u0006\u0012\u0002\b\u0003`(0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010'R<\u0010\u001f\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001d0\bj\u0006\u0012\u0002\b\u0003`)0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010'R4\u0010\u0010\u001a\"\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0019\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0&0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010'R8\u0010\u0012\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\u0018\u0012\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0&0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010'"}, d2 = {"Lkotlinx/serialization/modules/SerializersModuleBuilder;", "Lkotlinx/serialization/modules/SerializersModuleCollector;", "<init>", "()V", "", "T", "Lkotlin/reflect/KClass;", "p0", "Lkotlin/Function1;", "", "Lkotlinx/serialization/KSerializer;", "Lkotlin/ParameterName;", "name", "typeArgumentsSerializers", "p1", "", "ColorUtilsCompanion", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)V", "Base", "Sub", "p2", "ColorUtils", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)V", "", InternalConst.EXTRA_CLASS_NAME, "Lkotlinx/serialization/DeserializationStrategy;", "value", "Lkotlinx/serialization/SerializationStrategy;", "", "IsEnabledMessageCompanion", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;Z)V", "FlutterError", "p3", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;Z)V", "Lkotlinx/serialization/modules/ContextualProvider;", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/modules/ContextualProvider;Z)V", "", "Ljava/util/Map;", "Lkotlinx/serialization/modules/PolymorphicDeserializerProvider;", "Lkotlinx/serialization/modules/PolymorphicSerializerProvider;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SerializersModuleBuilder implements SerializersModuleCollector {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Map<KClass<?>, ContextualProvider> ColorUtils = new HashMap();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Map<KClass<?>, Map<KClass<?>, KSerializer<?>>> IsEnabledMessage = new HashMap();
    private final Map<KClass<?>, Function1<?, SerializationStrategy<?>>> IsEnabledMessageCompanion = new HashMap();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Map<KClass<?>, Map<String, KSerializer<?>>> ColorUtilsCompanion = new HashMap();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Map<KClass<?>, Function1<String, DeserializationStrategy<?>>> FlutterError = new HashMap();

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final <T> void IsEnabledMessage(KClass<T> p0, KSerializer<T> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        IsEnabledMessageCompanion((KClass) p0, (ContextualProvider) new ContextualProvider.Argless(p1), false);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final <T> void ColorUtilsCompanion(KClass<T> p0, Function1<? super List<? extends KSerializer<?>>, ? extends KSerializer<?>> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        IsEnabledMessageCompanion((KClass) p0, (ContextualProvider) new ContextualProvider.WithTypeArguments(p1), false);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    @ExperimentalSerializationApi
    public final <Base> void IsEnabledMessage(KClass<Base> p0, Function1<? super Base, ? extends SerializationStrategy<? super Base>> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FlutterError(p0, p1, false);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    @ExperimentalSerializationApi
    public final <Base> void ColorUtils(KClass<Base> p0, Function1<? super String, ? extends DeserializationStrategy<? extends Base>> p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        IsEnabledMessageCompanion((KClass) p0, (Function1) p1, false);
    }

    public final <T> void IsEnabledMessageCompanion(KClass<T> p0, ContextualProvider p1, boolean p2) {
        ContextualProvider contextualProvider;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (!p2 && (contextualProvider = this.ColorUtils.get(p0)) != null && !Intrinsics.areEqual(contextualProvider, p1)) {
            StringBuilder sb = new StringBuilder("Contextual serializer or serializer provider for ");
            sb.append(p0);
            sb.append(" already registered in this module");
            throw new SerializerAlreadyRegisteredException(sb.toString());
        }
        this.ColorUtils.put(p0, p1);
    }

    public final <Base> void FlutterError(KClass<Base> p0, Function1<? super Base, ? extends SerializationStrategy<? super Base>> p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Function1<?, SerializationStrategy<?>> function1 = this.IsEnabledMessageCompanion.get(p0);
        if (function1 != null && !Intrinsics.areEqual(function1, p1) && !p2) {
            StringBuilder sb = new StringBuilder("Default serializers provider for ");
            sb.append(p0);
            sb.append(" is already registered: ");
            sb.append(function1);
            throw new IllegalArgumentException(sb.toString());
        }
        this.IsEnabledMessageCompanion.put(p0, p1);
    }

    public final <Base> void IsEnabledMessageCompanion(KClass<Base> p0, Function1<? super String, ? extends DeserializationStrategy<? extends Base>> p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Function1<String, DeserializationStrategy<?>> function1 = this.FlutterError.get(p0);
        if (function1 != null && !Intrinsics.areEqual(function1, p1) && !p2) {
            StringBuilder sb = new StringBuilder("Default deserializers provider for ");
            sb.append(p0);
            sb.append(" is already registered: ");
            sb.append(function1);
            throw new IllegalArgumentException(sb.toString());
        }
        this.FlutterError.put(p0, p1);
    }

    public final <Base, Sub extends Base> void IsEnabledMessage(KClass<Base> p0, KClass<Sub> p1, KSerializer<Sub> p2, boolean p3) {
        Object next;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        String wakelockPlusApiCompanion = p2.getIsEnabledMessageCompanion().getWakelockPlusApiCompanion();
        Map<KClass<?>, Map<KClass<?>, KSerializer<?>>> map = this.IsEnabledMessage;
        Map<KClass<?>, KSerializer<?>> map2 = map.get(p0);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(p0, map2);
        }
        Map<KClass<?>, KSerializer<?>> map3 = map2;
        KSerializer<?> kSerializer = map3.get(p1);
        Map<KClass<?>, Map<String, KSerializer<?>>> map4 = this.ColorUtilsCompanion;
        Map<String, KSerializer<?>> map5 = map4.get(p0);
        if (map5 == null) {
            map5 = new HashMap<>();
            map4.put(p0, map5);
        }
        Map<String, KSerializer<?>> map6 = map5;
        if (p3) {
            if (kSerializer != null) {
                map6.remove(kSerializer.getIsEnabledMessageCompanion().getWakelockPlusApiCompanion());
            }
            map3.put(p1, p2);
            map6.put(wakelockPlusApiCompanion, p2);
            return;
        }
        if (kSerializer != null) {
            if (!Intrinsics.areEqual(kSerializer, p2)) {
                throw new SerializerAlreadyRegisteredException(p0, p1);
            }
            map6.remove(kSerializer.getIsEnabledMessageCompanion().getWakelockPlusApiCompanion());
        }
        KSerializer<?> kSerializer2 = map6.get(wakelockPlusApiCompanion);
        if (kSerializer2 != null) {
            Map<KClass<?>, KSerializer<?>> map7 = this.IsEnabledMessage.get(p0);
            Intrinsics.checkNotNull(map7);
            Iterator it = MapsKt.asSequence(map7).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((Map.Entry) next).getValue() == kSerializer2) {
                        break;
                    }
                }
            }
            StringBuilder sb = new StringBuilder("Multiple polymorphic serializers for base class '");
            sb.append(p0);
            sb.append("' have the same serial name '");
            sb.append(wakelockPlusApiCompanion);
            sb.append("': '");
            sb.append(p1);
            sb.append("' and '");
            sb.append((Map.Entry) next);
            sb.append('\'');
            throw new IllegalArgumentException(sb.toString());
        }
        map3.put(p1, p2);
        map6.put(wakelockPlusApiCompanion, p2);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    public final <Base, Sub extends Base> void ColorUtils(KClass<Base> p0, KClass<Sub> p1, KSerializer<Sub> p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        IsEnabledMessage(p0, p1, p2, false);
    }
}
