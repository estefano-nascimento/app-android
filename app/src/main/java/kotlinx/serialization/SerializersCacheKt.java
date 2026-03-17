package kotlinx.serialization;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.CachingKt;
import kotlinx.serialization.internal.ParametrizedSerializerCache;
import kotlinx.serialization.internal.SerializerCache;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aF\u0010\u0006\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00050\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\f\"\u001c\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\"\u001c\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014\"\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlin/reflect/KClass;", "", "p0", "", "p1", "Lkotlinx/serialization/KSerializer;", "FlutterError", "(Lkotlin/reflect/KClass;Z)Lkotlinx/serialization/KSerializer;", "", "Lkotlin/reflect/KType;", "p2", "Lkotlin/Result;", "(Lkotlin/reflect/KClass;Ljava/util/List;Z)Ljava/lang/Object;", "Lkotlinx/serialization/internal/ParametrizedSerializerCache;", "IsEnabledMessageCompanion", "Lkotlinx/serialization/internal/ParametrizedSerializerCache;", "ColorUtils", "IsEnabledMessage", "ColorUtilsCompanion", "Lkotlinx/serialization/internal/SerializerCache;", "Lkotlinx/serialization/internal/SerializerCache;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class SerializersCacheKt {
    private static final SerializerCache<? extends Object> FlutterError = CachingKt.ColorUtils(new Function1<KClass<?>, KSerializer<? extends Object>>() { // from class: kotlinx.serialization.SerializersCacheKt$SERIALIZERS_CACHE$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final KSerializer<? extends Object> invoke(KClass<?> kClass) {
            Intrinsics.checkNotNullParameter(kClass, "");
            return SerializersKt.IsEnabledMessage(kClass);
        }
    });
    private static final SerializerCache<Object> ColorUtilsCompanion = CachingKt.ColorUtils(new Function1<KClass<?>, KSerializer<Object>>() { // from class: kotlinx.serialization.SerializersCacheKt$SERIALIZERS_CACHE_NULLABLE$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final KSerializer<Object> invoke(KClass<?> kClass) {
            KSerializer<Object> kSerializerFlutterError;
            Intrinsics.checkNotNullParameter(kClass, "");
            KSerializer kSerializerIsEnabledMessage = SerializersKt.IsEnabledMessage(kClass);
            if (kSerializerIsEnabledMessage == null || (kSerializerFlutterError = BuiltinSerializersKt.FlutterError(kSerializerIsEnabledMessage)) == null) {
                return null;
            }
            return kSerializerFlutterError;
        }
    });
    private static final ParametrizedSerializerCache<? extends Object> IsEnabledMessageCompanion = CachingKt.IsEnabledMessageCompanion(new Function2<KClass<Object>, List<? extends KType>, KSerializer<? extends Object>>() { // from class: kotlinx.serialization.SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final KSerializer<? extends Object> invoke(KClass<Object> kClass, List<? extends KType> list) {
            Intrinsics.checkNotNullParameter(kClass, "");
            Intrinsics.checkNotNullParameter(list, "");
            List<KSerializer<Object>> listIsEnabledMessage = SerializersKt.IsEnabledMessage(SerializersModuleBuildersKt.ColorUtilsCompanion(), list, true);
            Intrinsics.checkNotNull(listIsEnabledMessage);
            return SerializersKt.ColorUtils(kClass, list, listIsEnabledMessage);
        }
    });
    private static final ParametrizedSerializerCache<Object> IsEnabledMessage = CachingKt.IsEnabledMessageCompanion(new Function2<KClass<Object>, List<? extends KType>, KSerializer<Object>>() { // from class: kotlinx.serialization.SerializersCacheKt$PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final KSerializer<Object> invoke(KClass<Object> kClass, List<? extends KType> list) {
            KSerializer<Object> kSerializerFlutterError;
            Intrinsics.checkNotNullParameter(kClass, "");
            Intrinsics.checkNotNullParameter(list, "");
            List<KSerializer<Object>> listIsEnabledMessage = SerializersKt.IsEnabledMessage(SerializersModuleBuildersKt.ColorUtilsCompanion(), list, true);
            Intrinsics.checkNotNull(listIsEnabledMessage);
            KSerializer<? extends Object> kSerializerColorUtils = SerializersKt.ColorUtils(kClass, list, listIsEnabledMessage);
            if (kSerializerColorUtils == null || (kSerializerFlutterError = BuiltinSerializersKt.FlutterError(kSerializerColorUtils)) == null) {
                return null;
            }
            return kSerializerFlutterError;
        }
    });

    public static final KSerializer<Object> FlutterError(KClass<Object> kClass, boolean z) {
        Intrinsics.checkNotNullParameter(kClass, "");
        if (!z) {
            KSerializer<? extends Object> kSerializerColorUtilsCompanion = FlutterError.ColorUtilsCompanion(kClass);
            if (kSerializerColorUtilsCompanion == null) {
                return null;
            }
            return kSerializerColorUtilsCompanion;
        }
        return ColorUtilsCompanion.ColorUtilsCompanion(kClass);
    }

    public static final Object FlutterError(KClass<Object> kClass, List<? extends KType> list, boolean z) {
        Intrinsics.checkNotNullParameter(kClass, "");
        Intrinsics.checkNotNullParameter(list, "");
        if (!z) {
            return IsEnabledMessageCompanion.ColorUtils(kClass, list);
        }
        return IsEnabledMessage.ColorUtils(kClass, list);
    }
}
