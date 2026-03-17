package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.MapEntryLite;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class MapFieldSchemaLite implements MapFieldSchema {
    MapFieldSchemaLite() {
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public final Map<?, ?> ColorUtils(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public final MapEntryLite.Metadata<?, ?> FlutterError(Object obj) {
        return ((MapEntryLite) obj).FlutterError;
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public final Map<?, ?> ColorUtilsCompanion(Object obj) {
        return (MapFieldLite) obj;
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public final boolean IsEnabledMessage(Object obj) {
        return !((MapFieldLite) obj).ColorUtilsCompanion;
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public final Object IsEnabledMessageCompanion(Object obj) {
        ((MapFieldLite) obj).ColorUtilsCompanion = false;
        return obj;
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public final Object ColorUtilsCompanion() {
        MapFieldLite mapFieldLiteIsEnabledMessageCompanion = MapFieldLite.IsEnabledMessageCompanion();
        return mapFieldLiteIsEnabledMessageCompanion.isEmpty() ? new MapFieldLite() : new MapFieldLite(mapFieldLiteIsEnabledMessageCompanion);
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public final int ColorUtils(int i, Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        MapEntryLite mapEntryLite = (MapEntryLite) obj2;
        int iWakelockPlusApiCompanioncodec2 = 0;
        if (mapFieldLite.isEmpty()) {
            return 0;
        }
        Iterator it = mapFieldLite.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iWakelockPlusApiCompanioncodec2 += CodedOutputStream.WakelockPlusApiCompanioncodec2(i) + CodedOutputStream.ToggleMessageCompanion(MapEntryLite.ColorUtilsCompanion(mapEntryLite.FlutterError, entry.getKey(), entry.getValue()));
        }
        return iWakelockPlusApiCompanioncodec2;
    }

    @Override // androidx.content.preferences.protobuf.MapFieldSchema
    public final Object ColorUtilsCompanion(Object obj, Object obj2) {
        MapFieldLite mapFieldLite = (MapFieldLite) obj;
        MapFieldLite mapFieldLite2 = (MapFieldLite) obj2;
        if (!mapFieldLite2.isEmpty()) {
            if (!mapFieldLite.ColorUtilsCompanion) {
                mapFieldLite = mapFieldLite.isEmpty() ? new MapFieldLite() : new MapFieldLite(mapFieldLite);
            }
            if (mapFieldLite.ColorUtilsCompanion) {
                if (!mapFieldLite2.isEmpty()) {
                    mapFieldLite.putAll(mapFieldLite2);
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }
        return mapFieldLite;
    }
}
