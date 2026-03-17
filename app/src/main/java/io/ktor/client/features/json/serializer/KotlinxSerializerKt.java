package io.ktor.client.features.json.serializer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\u001a%\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0004*\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "value", "Lkotlinx/serialization/modules/SerializersModule;", "module", "Lkotlinx/serialization/KSerializer;", "buildSerializer", "(Ljava/lang/Object;Lkotlinx/serialization/modules/SerializersModule;)Lkotlinx/serialization/KSerializer;", "", "elementSerializer", "(Ljava/util/Collection;Lkotlinx/serialization/modules/SerializersModule;)Lkotlinx/serialization/KSerializer;"}, k = 2, mv = {1, 4, 1})
public final class KotlinxSerializerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer<Object> buildSerializer(Object obj, SerializersModule serializersModule) {
        KSerializer<Object> kSerializerColorUtils;
        if (obj instanceof JsonElement) {
            JsonElement.Companion companion = JsonElement.INSTANCE;
            kSerializerColorUtils = JsonElement.Companion.ColorUtilsCompanion();
        } else if (obj instanceof List) {
            kSerializerColorUtils = BuiltinSerializersKt.ColorUtils(elementSerializer((Collection) obj, serializersModule));
        } else if (obj instanceof Object[]) {
            Object objFirstOrNull = ArraysKt.firstOrNull((Object[]) obj);
            if (objFirstOrNull == null || (kSerializerColorUtils = buildSerializer(objFirstOrNull, serializersModule)) == null) {
                kSerializerColorUtils = BuiltinSerializersKt.ColorUtils(BuiltinSerializersKt.ColorUtils(StringCompanionObject.INSTANCE));
            }
        } else if (obj instanceof Set) {
            kSerializerColorUtils = BuiltinSerializersKt.IsEnabledMessage(elementSerializer((Collection) obj, serializersModule));
        } else if (obj instanceof Map) {
            Map map = (Map) obj;
            kSerializerColorUtils = BuiltinSerializersKt.FlutterError(elementSerializer(map.keySet(), serializersModule), elementSerializer(map.values(), serializersModule));
        } else {
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(obj.getClass());
            Intrinsics.checkNotNullParameter(orCreateKotlinClass, "");
            KSerializer<Object> kSerializerFlutterError = serializersModule.FlutterError(orCreateKotlinClass, CollectionsKt.emptyList());
            kSerializerColorUtils = kSerializerFlutterError != null ? kSerializerFlutterError : SerializersKt.ColorUtils(Reflection.getOrCreateKotlinClass(obj.getClass()));
        }
        if (kSerializerColorUtils != null) {
            return kSerializerColorUtils;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
    }

    private static final KSerializer<?> elementSerializer(Collection<?> collection, SerializersModule serializersModule) {
        Collection<?> collection2 = collection;
        List listFilterNotNull = CollectionsKt.filterNotNull(collection2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterNotNull, 10));
        Iterator it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            arrayList.add(buildSerializer(it.next(), serializersModule));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(((KSerializer) obj).getIsEnabledMessageCompanion().getWakelockPlusApiCompanionExternalSyntheticLambda1())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = arrayList2;
        if (arrayList3.size() > 1) {
            StringBuilder sb = new StringBuilder("Serializing collections of different element types is not yet supported. Selected serializers: ");
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                arrayList5.add(((KSerializer) it2.next()).getIsEnabledMessageCompanion().getWakelockPlusApiCompanionExternalSyntheticLambda1());
            }
            sb.append(arrayList5);
            throw new IllegalStateException(sb.toString().toString());
        }
        KSerializer<String> kSerializerColorUtils = (KSerializer) CollectionsKt.singleOrNull((List) arrayList3);
        if (kSerializerColorUtils == null) {
            kSerializerColorUtils = BuiltinSerializersKt.ColorUtils(StringCompanionObject.INSTANCE);
        }
        if (kSerializerColorUtils.getIsEnabledMessageCompanion().WakelockPlusApiCompanion()) {
            return kSerializerColorUtils;
        }
        if (kSerializerColorUtils == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any>");
        }
        if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
            Iterator<T> it3 = collection2.iterator();
            while (it3.hasNext()) {
                if (it3.next() == null) {
                    return BuiltinSerializersKt.FlutterError(kSerializerColorUtils);
                }
            }
        }
        return kSerializerColorUtils;
    }
}
