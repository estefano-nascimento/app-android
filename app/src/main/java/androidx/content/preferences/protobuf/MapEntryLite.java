package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.WireFormat;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class MapEntryLite<K, V> {
    private final K ColorUtilsCompanion;
    final Metadata<K, V> FlutterError;
    private final V IsEnabledMessageCompanion;

    static class Metadata<K, V> {
        public final K ColorUtils;
        public final WireFormat.FieldType FlutterError;
        public final WireFormat.FieldType IsEnabledMessage;
        public final V IsEnabledMessageCompanion;

        public Metadata(WireFormat.FieldType fieldType, K k, WireFormat.FieldType fieldType2, V v) {
            this.FlutterError = fieldType;
            this.ColorUtils = k;
            this.IsEnabledMessage = fieldType2;
            this.IsEnabledMessageCompanion = v;
        }
    }

    private MapEntryLite(WireFormat.FieldType fieldType, K k, WireFormat.FieldType fieldType2, V v) {
        this.FlutterError = new Metadata<>(fieldType, k, fieldType2, v);
        this.ColorUtilsCompanion = k;
        this.IsEnabledMessageCompanion = v;
    }

    public static <K, V> MapEntryLite<K, V> IsEnabledMessage(WireFormat.FieldType fieldType, K k, WireFormat.FieldType fieldType2, V v) {
        return new MapEntryLite<>(fieldType, k, fieldType2, v);
    }

    static <K, V> void ColorUtils(CodedOutputStream codedOutputStream, Metadata<K, V> metadata, K k, V v) throws IOException {
        FieldSet.IsEnabledMessage(codedOutputStream, metadata.FlutterError, 1, k);
        FieldSet.IsEnabledMessage(codedOutputStream, metadata.IsEnabledMessage, 2, v);
    }

    static <K, V> int ColorUtilsCompanion(Metadata<K, V> metadata, K k, V v) {
        return FieldSet.IsEnabledMessageCompanion(metadata.FlutterError, 1, k) + FieldSet.IsEnabledMessageCompanion(metadata.IsEnabledMessage, 2, v);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.MapEntryLite$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtils;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            ColorUtils = iArr;
            try {
                iArr[WireFormat.FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtils[WireFormat.FieldType.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtils[WireFormat.FieldType.GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
