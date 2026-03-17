package kotlinx.serialization.json.internal;

import br.com.xp.push.summary.domain.model.PendingItemContent;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonNames;
import kotlinx.serialization.json.JsonSchemaCacheKt;
import kotlinx.serialization.json.internal.DescriptorSchemaCache;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u0018\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002*\u00020\nH\u0000\u001a\u001c\u0010\u000b\u001a\u00020\u0004*\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0000\u001a&\u0010\u000f\u001a\u00020\u0004*\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003H\u0000\u001aF\u0010\u0011\u001a\u00020\u0012*\u00020\r2\u0006\u0010\u0013\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00152\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00152\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015H\u0080\bø\u0001\u0000\".\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0019"}, d2 = {"JsonAlternativeNamesKey", "Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;", "", "", "", "getJsonAlternativeNamesKey$annotations", "()V", "getJsonAlternativeNamesKey", "()Lkotlinx/serialization/json/internal/DescriptorSchemaCache$Key;", "buildAlternativeNamesMap", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getJsonNameIndex", PendingItemContent.TYPE_JSON, "Lkotlinx/serialization/json/Json;", "name", "getJsonNameIndexOrThrow", DynamicLink.Builder.KEY_SUFFIX, "tryCoerceValue", "", "elementDescriptor", "peekNull", "Lkotlin/Function0;", "peekString", "onEnumCoercing", "", "kotlinx-serialization-json"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class JsonNamesMapKt {
    private static final DescriptorSchemaCache.Key<Map<String, Integer>> FlutterError = new DescriptorSchemaCache.Key<>();

    public static final Map<String, Integer> FlutterError(SerialDescriptor serialDescriptor) {
        String[] colorUtils;
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        int toggleMessageCompanion = serialDescriptor.getToggleMessageCompanion();
        Map<String, Integer> mapColorUtilsCompanion = null;
        for (int i = 0; i < toggleMessageCompanion; i++) {
            List<Annotation> listColorUtils = serialDescriptor.ColorUtils(i);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listColorUtils) {
                if (obj instanceof JsonNames) {
                    arrayList.add(obj);
                }
            }
            JsonNames jsonNames = (JsonNames) CollectionsKt.singleOrNull((List) arrayList);
            if (jsonNames != null && (colorUtils = jsonNames.getColorUtils()) != null) {
                for (String str : colorUtils) {
                    if (mapColorUtilsCompanion == null) {
                        mapColorUtilsCompanion = CreateMapForCacheKt.ColorUtilsCompanion(serialDescriptor.getToggleMessageCompanion());
                    }
                    Intrinsics.checkNotNull(mapColorUtilsCompanion);
                    if (mapColorUtilsCompanion.containsKey(str)) {
                        StringBuilder sb = new StringBuilder("The suggested name '");
                        sb.append(str);
                        sb.append("' for property ");
                        sb.append(serialDescriptor.IsEnabledMessage(i));
                        sb.append(" is already one of the names for property ");
                        sb.append(serialDescriptor.IsEnabledMessage(((Number) MapsKt.getValue(mapColorUtilsCompanion, str)).intValue()));
                        sb.append(" in ");
                        sb.append(serialDescriptor);
                        throw new JsonException(sb.toString());
                    }
                    mapColorUtilsCompanion.put(str, Integer.valueOf(i));
                }
            }
        }
        return mapColorUtilsCompanion == null ? MapsKt.emptyMap() : mapColorUtilsCompanion;
    }

    public static final int ColorUtilsCompanion(SerialDescriptor serialDescriptor, Json json, String str) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        Intrinsics.checkNotNullParameter(json, "");
        Intrinsics.checkNotNullParameter(str, "");
        int iColorUtils = serialDescriptor.ColorUtils(str);
        if (iColorUtils != -3 || !json.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            return iColorUtils;
        }
        Integer num = (Integer) ((Map) JsonSchemaCacheKt.ColorUtils(json).FlutterError(serialDescriptor, FlutterError, new JsonNamesMapKt$getJsonNameIndex$alternativeNamesMap$1(serialDescriptor))).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int IsEnabledMessage(SerialDescriptor serialDescriptor, Json json, String str, String str2) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        Intrinsics.checkNotNullParameter(json, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        int iColorUtilsCompanion = ColorUtilsCompanion(serialDescriptor, json, str);
        if (iColorUtilsCompanion != -3) {
            return iColorUtilsCompanion;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(serialDescriptor.getColorUtils());
        sb.append(" does not contain element with name '");
        sb.append(str);
        sb.append('\'');
        sb.append(str2);
        throw new SerializationException(sb.toString());
    }

    public static final DescriptorSchemaCache.Key<Map<String, Integer>> ColorUtils() {
        return FlutterError;
    }
}
