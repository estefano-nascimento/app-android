package kotlin.reflect.jvm.internal.impl.name;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
public final class StandardClassIdsKt {
    public static final ClassId baseId(String str) {
        FqName base_kotlin_package = StandardClassIds.INSTANCE.getBASE_KOTLIN_PACKAGE();
        Name nameIdentifier = Name.identifier(str);
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "");
        return new ClassId(base_kotlin_package, nameIdentifier);
    }

    public static final ClassId unsignedId(ClassId classId) {
        FqName base_kotlin_package = StandardClassIds.INSTANCE.getBASE_KOTLIN_PACKAGE();
        StringBuilder sb = new StringBuilder(CoreConstants.Wrapper.Type.UNITY);
        sb.append(classId.getShortClassName().getIdentifier());
        Name nameIdentifier = Name.identifier(sb.toString());
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "");
        return new ClassId(base_kotlin_package, nameIdentifier);
    }

    public static final ClassId reflectId(String str) {
        FqName base_reflect_package = StandardClassIds.INSTANCE.getBASE_REFLECT_PACKAGE();
        Name nameIdentifier = Name.identifier(str);
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "");
        return new ClassId(base_reflect_package, nameIdentifier);
    }

    public static final ClassId primitiveArrayId(Name name) {
        FqName packageFqName = StandardClassIds.INSTANCE.getArray().getPackageFqName();
        StringBuilder sb = new StringBuilder();
        sb.append(name.getIdentifier());
        sb.append(StandardClassIds.INSTANCE.getArray().getShortClassName().getIdentifier());
        Name nameIdentifier = Name.identifier(sb.toString());
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "");
        return new ClassId(packageFqName, nameIdentifier);
    }

    public static final ClassId collectionsId(String str) {
        FqName base_collections_package = StandardClassIds.INSTANCE.getBASE_COLLECTIONS_PACKAGE();
        Name nameIdentifier = Name.identifier(str);
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "");
        return new ClassId(base_collections_package, nameIdentifier);
    }

    public static final ClassId rangesId(String str) {
        FqName base_ranges_package = StandardClassIds.INSTANCE.getBASE_RANGES_PACKAGE();
        Name nameIdentifier = Name.identifier(str);
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "");
        return new ClassId(base_ranges_package, nameIdentifier);
    }

    public static final ClassId annotationId(String str) {
        FqName base_annotation_package = StandardClassIds.INSTANCE.getBASE_ANNOTATION_PACKAGE();
        Name nameIdentifier = Name.identifier(str);
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "");
        return new ClassId(base_annotation_package, nameIdentifier);
    }

    public static final ClassId coroutinesId(String str) {
        FqName base_coroutines_package = StandardClassIds.INSTANCE.getBASE_COROUTINES_PACKAGE();
        Name nameIdentifier = Name.identifier(str);
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "");
        return new ClassId(base_coroutines_package, nameIdentifier);
    }

    public static final ClassId enumsId(String str) {
        FqName base_enums_package = StandardClassIds.INSTANCE.getBASE_ENUMS_PACKAGE();
        Name nameIdentifier = Name.identifier(str);
        Intrinsics.checkNotNullExpressionValue(nameIdentifier, "");
        return new ClassId(base_enums_package, nameIdentifier);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<V, K> inverseMap(Map<K, ? extends V> map) {
        Set<Map.Entry<K, ? extends V>> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = TuplesKt.to(entry.getValue(), entry.getKey());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }
}
