package kotlinx.serialization;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.HashMapSerializer;
import kotlinx.serialization.internal.HashSetSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.PlatformKt;
import kotlinx.serialization.internal.Platform_commonKt;
import kotlinx.serialization.internal.PrimitivesKt;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001aG\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0003\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00030\u00062\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000\u00072\u0014\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u000b*\u00020\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\t\u0010\f\u001a!\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002*\u00020\r2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u000e\u001a-\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002*\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0004\u0010\u0010\u001a+\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\b\b\u0000\u0010\u000b*\u00020\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\f\u001a#\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002*\u00020\r2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u000e\u001a9\u0010\u0011\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0018\u00010\u0007*\u00020\r2\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000\u00072\u0006\u0010\b\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0013"}, d2 = {"Lkotlin/reflect/KType;", "p0", "Lkotlinx/serialization/KSerializer;", "", "IsEnabledMessageCompanion", "(Lkotlin/reflect/KType;)Lkotlinx/serialization/KSerializer;", "Lkotlin/reflect/KClass;", "", "p1", "ColorUtils", "(Lkotlin/reflect/KClass;Ljava/util/List;Ljava/util/List;)Lkotlinx/serialization/KSerializer;", "T", "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/modules/SerializersModule;", "(Lkotlinx/serialization/modules/SerializersModule;Lkotlin/reflect/KType;)Lkotlinx/serialization/KSerializer;", "", "(Lkotlinx/serialization/modules/SerializersModule;Lkotlin/reflect/KType;Z)Lkotlinx/serialization/KSerializer;", "IsEnabledMessage", "ColorUtilsCompanion", "(Lkotlinx/serialization/modules/SerializersModule;Ljava/util/List;Z)Ljava/util/List;"}, k = 5, mv = {1, 7, 1}, xi = 48, xs = "kotlinx/serialization/SerializersKt")
final /* synthetic */ class SerializersKt__SerializersKt {
    public static final KSerializer<Object> IsEnabledMessageCompanion(KType kType) {
        Intrinsics.checkNotNullParameter(kType, "");
        return SerializersKt.IsEnabledMessageCompanion(SerializersModuleBuildersKt.ColorUtilsCompanion(), kType);
    }

    public static final KSerializer<Object> IsEnabledMessageCompanion(SerializersModule serializersModule, KType kType) {
        Intrinsics.checkNotNullParameter(serializersModule, "");
        Intrinsics.checkNotNullParameter(kType, "");
        KSerializer<Object> kSerializerIsEnabledMessageCompanion = IsEnabledMessageCompanion(serializersModule, kType, true);
        if (kSerializerIsEnabledMessageCompanion != null) {
            return kSerializerIsEnabledMessageCompanion;
        }
        PlatformKt.ColorUtils(Platform_commonKt.ColorUtilsCompanion(kType));
        throw new KotlinNothingValueException();
    }

    public static final KSerializer<Object> ColorUtilsCompanion(SerializersModule serializersModule, KType kType) {
        Intrinsics.checkNotNullParameter(serializersModule, "");
        Intrinsics.checkNotNullParameter(kType, "");
        return IsEnabledMessageCompanion(serializersModule, kType, false);
    }

    private static final KSerializer<Object> IsEnabledMessageCompanion(SerializersModule serializersModule, KType kType, boolean z) {
        KSerializer<Object> kSerializerFlutterError;
        KSerializer<? extends Object> kSerializerFlutterError2;
        KClass<Object> kClassColorUtilsCompanion = Platform_commonKt.ColorUtilsCompanion(kType);
        boolean zIsMarkedNullable = kType.isMarkedNullable();
        List<KTypeProjection> arguments = kType.getArguments();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arguments, 10));
        Iterator<T> it = arguments.iterator();
        while (it.hasNext()) {
            KType type = ((KTypeProjection) it.next()).getType();
            if (type == null) {
                StringBuilder sb = new StringBuilder("Star projections in type arguments are not allowed, but had ");
                sb.append(kType);
                throw new IllegalArgumentException(sb.toString().toString());
            }
            arrayList.add(type);
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            kSerializerFlutterError = SerializersCacheKt.FlutterError(kClassColorUtilsCompanion, zIsMarkedNullable);
        } else {
            Object objFlutterError = SerializersCacheKt.FlutterError(kClassColorUtilsCompanion, arrayList2, zIsMarkedNullable);
            if (z) {
                if (Result.m1878isFailureimpl(objFlutterError)) {
                    objFlutterError = null;
                }
                kSerializerFlutterError = (KSerializer) objFlutterError;
            } else {
                if (Result.m1875exceptionOrNullimpl(objFlutterError) != null) {
                    return null;
                }
                kSerializerFlutterError = (KSerializer) objFlutterError;
            }
        }
        if (kSerializerFlutterError != null) {
            return kSerializerFlutterError;
        }
        if (arrayList2.isEmpty()) {
            kSerializerFlutterError2 = serializersModule.FlutterError(kClassColorUtilsCompanion, CollectionsKt.emptyList());
        } else {
            List<KSerializer<Object>> listIsEnabledMessage = SerializersKt.IsEnabledMessage(serializersModule, arrayList2, z);
            if (listIsEnabledMessage == null) {
                return null;
            }
            KSerializer<? extends Object> kSerializerColorUtils = SerializersKt.ColorUtils(kClassColorUtilsCompanion, arrayList2, listIsEnabledMessage);
            kSerializerFlutterError2 = kSerializerColorUtils == null ? serializersModule.FlutterError(kClassColorUtilsCompanion, listIsEnabledMessage) : kSerializerColorUtils;
        }
        if (kSerializerFlutterError2 == null) {
            return null;
        }
        if (zIsMarkedNullable) {
            kSerializerFlutterError2 = BuiltinSerializersKt.FlutterError(kSerializerFlutterError2);
        } else {
            Intrinsics.checkNotNull(kSerializerFlutterError2, "");
        }
        return kSerializerFlutterError2;
    }

    public static final List<KSerializer<Object>> IsEnabledMessage(SerializersModule serializersModule, List<? extends KType> list, boolean z) {
        Intrinsics.checkNotNullParameter(serializersModule, "");
        Intrinsics.checkNotNullParameter(list, "");
        if (z) {
            List<? extends KType> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(SerializersKt.IsEnabledMessageCompanion(serializersModule, (KType) it.next()));
            }
            return arrayList;
        }
        List<? extends KType> list3 = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it2 = list3.iterator();
        while (it2.hasNext()) {
            KSerializer<Object> kSerializerColorUtilsCompanion = SerializersKt.ColorUtilsCompanion(serializersModule, (KType) it2.next());
            if (kSerializerColorUtilsCompanion == null) {
                return null;
            }
            arrayList2.add(kSerializerColorUtilsCompanion);
        }
        return arrayList2;
    }

    @InternalSerializationApi
    public static final <T> KSerializer<T> ColorUtils(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "");
        KSerializer<T> kSerializerIsEnabledMessage = SerializersKt.IsEnabledMessage(kClass);
        if (kSerializerIsEnabledMessage != null) {
            return kSerializerIsEnabledMessage;
        }
        Platform_commonKt.ColorUtils((KClass<?>) kClass);
        throw new KotlinNothingValueException();
    }

    @InternalSerializationApi
    public static final <T> KSerializer<T> IsEnabledMessage(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "");
        KSerializer<T> kSerializerIsEnabledMessage = PlatformKt.IsEnabledMessage(kClass);
        return kSerializerIsEnabledMessage == null ? PrimitivesKt.IsEnabledMessage(kClass) : kSerializerIsEnabledMessage;
    }

    public static final KSerializer<? extends Object> ColorUtils(KClass<Object> kClass, List<? extends KType> list, List<? extends KSerializer<Object>> list2) {
        ArrayListSerializer arrayListSerializer;
        Intrinsics.checkNotNullParameter(kClass, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Collection.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(List.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(List.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(ArrayList.class))) {
            arrayListSerializer = new ArrayListSerializer(list2.get(0));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(HashSet.class))) {
            arrayListSerializer = new HashSetSerializer(list2.get(0));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Set.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Set.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(LinkedHashSet.class))) {
            arrayListSerializer = new LinkedHashSetSerializer(list2.get(0));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(HashMap.class))) {
            arrayListSerializer = new HashMapSerializer(list2.get(0), list2.get(1));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Map.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Map.class)) || Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(LinkedHashMap.class))) {
            arrayListSerializer = new LinkedHashMapSerializer(list2.get(0), list2.get(1));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Map.Entry.class))) {
            arrayListSerializer = BuiltinSerializersKt.IsEnabledMessageCompanion(list2.get(0), list2.get(1));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Pair.class))) {
            arrayListSerializer = BuiltinSerializersKt.ColorUtils(list2.get(0), list2.get(1));
        } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Triple.class))) {
            arrayListSerializer = BuiltinSerializersKt.IsEnabledMessageCompanion(list2.get(0), list2.get(1), list2.get(2));
        } else if (PlatformKt.IsEnabledMessageCompanion(kClass)) {
            KClassifier classifier = list.get(0).getClassifier();
            Intrinsics.checkNotNull(classifier, "");
            arrayListSerializer = BuiltinSerializersKt.IsEnabledMessageCompanion((KClass) classifier, list2.get(0));
        } else {
            arrayListSerializer = null;
        }
        if (arrayListSerializer != null) {
            return arrayListSerializer;
        }
        Object[] array = list2.toArray(new KSerializer[0]);
        Intrinsics.checkNotNull(array, "");
        KSerializer[] kSerializerArr = (KSerializer[]) array;
        return PlatformKt.FlutterError(kClass, (KSerializer<Object>[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length));
    }
}
