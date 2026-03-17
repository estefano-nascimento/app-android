package com.appsamurai.storyly.data;

import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.p;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes4.dex */
@Serializable(FlutterError = a.class)
public final class u {
    public static final a b = new a();
    public static final SerialDescriptor c = SerialDescriptorsKt.ColorUtils("STRProductData", PrimitiveKind.STRING.INSTANCE);
    public final Map<p, List<STRProductItem>> a;

    public static final class a implements KSerializer<u> {
        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            Intrinsics.checkNotNullParameter(decoder, "");
            List list = (List) decoder.ColorUtils(BuiltinSerializersKt.ColorUtils(p.a.a));
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(obj, CollectionsKt.emptyList());
            }
            return new u(MapsKt.toMutableMap(linkedHashMap));
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getIsEnabledMessageCompanion() {
            return u.c;
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            Set<p> setKeySet;
            u uVar = (u) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(uVar, "");
            KSerializer kSerializerColorUtils = BuiltinSerializersKt.ColorUtils(p.a.a);
            Map<p, List<STRProductItem>> map = uVar.a;
            List list = (map == null || (setKeySet = map.keySet()) == null) ? null : CollectionsKt.toList(setKeySet);
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            encoder.FlutterError(kSerializerColorUtils, list);
        }
    }

    public u(Map<p, List<STRProductItem>> map) {
        this.a = map;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("STRProductData(products=");
        sb.append(this.a);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        Map<p, List<STRProductItem>> map = this.a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u) && Intrinsics.areEqual(this.a, ((u) obj).a);
    }
}
