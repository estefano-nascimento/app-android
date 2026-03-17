package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.FieldSet;
import androidx.content.preferences.protobuf.Internal;
import androidx.content.preferences.protobuf.SmallSortedMap;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class SchemaUtil {
    private static final Class<?> ColorUtilsCompanion = IsEnabledMessageCompanion();
    private static final UnknownFieldSchema<?, ?> ColorUtils = FlutterError(false);
    private static final UnknownFieldSchema<?, ?> FlutterError = FlutterError(true);
    private static final UnknownFieldSchema<?, ?> IsEnabledMessageCompanion = new UnknownFieldSetLiteSchema();

    private SchemaUtil() {
    }

    public static void IsEnabledMessage(Class<?> cls) {
        Class<?> cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = ColorUtilsCompanion) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void IsEnabledMessage(int i, List<Double> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.ColorUtilsCompanion(i, list, z);
    }

    public static void WakelockPlusApi(int i, List<Float> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.ToggleMessageCompanion(i, list, z);
    }

    public static void ToggleMessageCompanion(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.Messages_gKt(i, list, z);
    }

    public static void WakelockPlusApiCompanionExternalSyntheticLambda1(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.WakelockPlusApiCompanionExternalSyntheticLambda1(i, list, z);
    }

    public static void WakelockPlusApiCodec(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.WakelockPlusApiCodec(i, list, z);
    }

    public static void ColorUtils(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.FlutterError(i, list, z);
    }

    public static void ToggleMessage(int i, List<Long> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.WakelockPlusApi(i, list, z);
    }

    public static void WakelockPlusApiCompanion(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.WakelockPlusApiCompanion(i, list, z);
    }

    public static void WakelockPlusApiCompanionExternalSyntheticLambda0(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.WakelockPlusApiCompanioncodec2(i, list, z);
    }

    public static void ArtificialStackFrames(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.ArtificialStackFrames(i, list, z);
    }

    public static void FlutterError(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.IsEnabledMessage(i, list, z);
    }

    public static void Messages_gKt(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.ToggleMessage(i, list, z);
    }

    public static void ColorUtilsCompanion(int i, List<Integer> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.ColorUtils(i, list, z);
    }

    public static void IsEnabledMessageCompanion(int i, List<Boolean> list, Writer writer, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.IsEnabledMessageCompanion(i, list, z);
    }

    public static void ColorUtils(int i, List<String> list, Writer writer) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.FlutterError(i, list);
    }

    public static void ColorUtilsCompanion(int i, List<ByteString> list, Writer writer) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.IsEnabledMessageCompanion(i, list);
    }

    public static void ColorUtils(int i, List<?> list, Writer writer, Schema schema) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.ColorUtilsCompanion(i, list, schema);
    }

    public static void IsEnabledMessageCompanion(int i, List<?> list, Writer writer, Schema schema) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.IsEnabledMessage(i, list, schema);
    }

    static int WakelockPlusApi(List<Long> list) {
        int size = list.size();
        int iColorUtils = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            for (int i = 0; i < size; i++) {
                iColorUtils += CodedOutputStream.ColorUtils(longArrayList.ColorUtils(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iColorUtils += CodedOutputStream.ColorUtils(list.get(i2).longValue());
            }
        }
        return iColorUtils;
    }

    static int ToggleMessageCompanion(int i, List<Long> list) {
        if (list.size() == 0) {
            return 0;
        }
        return WakelockPlusApi(list) + (list.size() * CodedOutputStream.WakelockPlusApiCompanioncodec2(i));
    }

    static int WakelockPlusApiCompanion(List<Long> list) {
        int size = list.size();
        int iFlutterError = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            for (int i = 0; i < size; i++) {
                iFlutterError += CodedOutputStream.FlutterError(longArrayList.ColorUtils(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iFlutterError += CodedOutputStream.FlutterError(list.get(i2).longValue());
            }
        }
        return iFlutterError;
    }

    static int WakelockPlusApiCompanioncodec2(int i, List<Long> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return WakelockPlusApiCompanion(list) + (size * CodedOutputStream.WakelockPlusApiCompanioncodec2(i));
    }

    static int ToggleMessageCompanion(List<Long> list) {
        int size = list.size();
        int iIsEnabledMessageCompanion = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            for (int i = 0; i < size; i++) {
                iIsEnabledMessageCompanion += CodedOutputStream.IsEnabledMessageCompanion(longArrayList.ColorUtils(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iIsEnabledMessageCompanion += CodedOutputStream.IsEnabledMessageCompanion(list.get(i2).longValue());
            }
        }
        return iIsEnabledMessageCompanion;
    }

    static int WakelockPlusApiCompanion(int i, List<Long> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ToggleMessageCompanion(list) + (size * CodedOutputStream.WakelockPlusApiCompanioncodec2(i));
    }

    static int ColorUtils(List<Integer> list) {
        int size = list.size();
        int iColorUtilsCompanion = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            for (int i = 0; i < size; i++) {
                iColorUtilsCompanion += CodedOutputStream.ColorUtilsCompanion(intArrayList.ColorUtils(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iColorUtilsCompanion += CodedOutputStream.ColorUtilsCompanion(list.get(i2).intValue());
            }
        }
        return iColorUtilsCompanion;
    }

    static int ColorUtilsCompanion(int i, List<Integer> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ColorUtils(list) + (size * CodedOutputStream.WakelockPlusApiCompanioncodec2(i));
    }

    static int FlutterError(List<Integer> list) {
        int size = list.size();
        int iWakelockPlusApi = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            for (int i = 0; i < size; i++) {
                iWakelockPlusApi += CodedOutputStream.WakelockPlusApi(intArrayList.ColorUtils(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iWakelockPlusApi += CodedOutputStream.WakelockPlusApi(list.get(i2).intValue());
            }
        }
        return iWakelockPlusApi;
    }

    static int ToggleMessage(int i, List<Integer> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return FlutterError(list) + (size * CodedOutputStream.WakelockPlusApiCompanioncodec2(i));
    }

    static int ToggleMessage(List<Integer> list) {
        int size = list.size();
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            for (int i = 0; i < size; i++) {
                iWakelockPlusApiCompanionExternalSyntheticLambda0 += CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(intArrayList.ColorUtils(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iWakelockPlusApiCompanionExternalSyntheticLambda0 += CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(list.get(i2).intValue());
            }
        }
        return iWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    static int ArtificialStackFrames(int i, List<Integer> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ToggleMessage(list) + (size * CodedOutputStream.WakelockPlusApiCompanioncodec2(i));
    }

    static int Messages_gKt(List<Integer> list) {
        int size = list.size();
        int iArtificialStackFrames = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            for (int i = 0; i < size; i++) {
                iArtificialStackFrames += CodedOutputStream.ArtificialStackFrames(intArrayList.ColorUtils(i));
            }
        } else {
            for (int i2 = 0; i2 < size; i2++) {
                iArtificialStackFrames += CodedOutputStream.ArtificialStackFrames(list.get(i2).intValue());
            }
        }
        return iArtificialStackFrames;
    }

    static int WakelockPlusApi(int i, List<Integer> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return Messages_gKt(list) + (size * CodedOutputStream.WakelockPlusApiCompanioncodec2(i));
    }

    static int IsEnabledMessageCompanion(List<?> list) {
        return list.size() * 4;
    }

    static int IsEnabledMessageCompanion(int i, List<?> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * CodedOutputStream.IsEnabledMessageCompanion(i);
    }

    static int IsEnabledMessage(List<?> list) {
        return list.size() * 8;
    }

    static int FlutterError(int i, List<?> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * CodedOutputStream.IsEnabledMessage(i);
    }

    static int ColorUtilsCompanion(List<?> list) {
        return list.size();
    }

    static int IsEnabledMessage(int i, List<?> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * CodedOutputStream.FlutterError(i);
    }

    static int Messages_gKt(int i, List<?> list) {
        int iIsEnabledMessageCompanion;
        int iIsEnabledMessageCompanion2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i) * size;
        if (list instanceof LazyStringList) {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i2 < size) {
                Object objColorUtilsCompanion = lazyStringList.ColorUtilsCompanion(i2);
                if (objColorUtilsCompanion instanceof ByteString) {
                    iIsEnabledMessageCompanion2 = CodedOutputStream.IsEnabledMessage((ByteString) objColorUtilsCompanion);
                } else {
                    iIsEnabledMessageCompanion2 = CodedOutputStream.IsEnabledMessageCompanion((String) objColorUtilsCompanion);
                }
                iWakelockPlusApiCompanioncodec2 += iIsEnabledMessageCompanion2;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof ByteString) {
                    iIsEnabledMessageCompanion = CodedOutputStream.IsEnabledMessage((ByteString) obj);
                } else {
                    iIsEnabledMessageCompanion = CodedOutputStream.IsEnabledMessageCompanion((String) obj);
                }
                iWakelockPlusApiCompanioncodec2 += iIsEnabledMessageCompanion;
                i2++;
            }
        }
        return iWakelockPlusApiCompanioncodec2;
    }

    static int IsEnabledMessage(int i, Object obj, Schema schema) {
        if (obj instanceof LazyFieldLite) {
            return CodedOutputStream.ColorUtilsCompanion(i, (LazyFieldLite) obj);
        }
        return CodedOutputStream.ColorUtilsCompanion(i, (MessageLite) obj, schema);
    }

    static int ColorUtils(int i, List<?> list, Schema schema) {
        int iColorUtils;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof LazyFieldLite) {
                iColorUtils = CodedOutputStream.ColorUtilsCompanion((LazyFieldLite) obj);
            } else {
                iColorUtils = CodedOutputStream.ColorUtils((MessageLite) obj, schema);
            }
            iWakelockPlusApiCompanioncodec2 += iColorUtils;
        }
        return iWakelockPlusApiCompanioncodec2;
    }

    static int ColorUtils(int i, List<ByteString> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iWakelockPlusApiCompanioncodec2 = size * CodedOutputStream.WakelockPlusApiCompanioncodec2(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iWakelockPlusApiCompanioncodec2 += CodedOutputStream.IsEnabledMessage(list.get(i2));
        }
        return iWakelockPlusApiCompanioncodec2;
    }

    static int IsEnabledMessage(int i, List<MessageLite> list, Schema schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iIsEnabledMessageCompanion = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iIsEnabledMessageCompanion += CodedOutputStream.IsEnabledMessageCompanion(i, list.get(i2), schema);
        }
        return iIsEnabledMessageCompanion;
    }

    private static UnknownFieldSchema<?, ?> FlutterError(boolean z) {
        try {
            Class<?> clsIsEnabledMessage = IsEnabledMessage();
            if (clsIsEnabledMessage == null) {
                return null;
            }
            return (UnknownFieldSchema) clsIsEnabledMessage.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> IsEnabledMessageCompanion() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> IsEnabledMessage() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean IsEnabledMessageCompanion(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    static <T> void IsEnabledMessage(MapFieldSchema mapFieldSchema, T t, T t2, long j) {
        UnsafeUtil.ColorUtilsCompanion(t, j, mapFieldSchema.ColorUtilsCompanion(UnsafeUtil.WakelockPlusApi(t, j), UnsafeUtil.WakelockPlusApi(t2, j)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <T, FT extends FieldSet.FieldDescriptorLite<FT>> void IsEnabledMessage(ExtensionSchema<FT> extensionSchema, T t, T t2) {
        Iterable iterableEntrySet;
        FieldSet<T> fieldSetIsEnabledMessage = extensionSchema.IsEnabledMessage(t2);
        if (fieldSetIsEnabledMessage.ColorUtilsCompanion.isEmpty()) {
            return;
        }
        FieldSet<T> fieldSetIsEnabledMessageCompanion = extensionSchema.IsEnabledMessageCompanion(t);
        for (int i = 0; i < fieldSetIsEnabledMessage.ColorUtilsCompanion.IsEnabledMessageCompanion.size(); i++) {
            fieldSetIsEnabledMessageCompanion.IsEnabledMessage(fieldSetIsEnabledMessage.ColorUtilsCompanion.IsEnabledMessageCompanion.get(i));
        }
        SmallSortedMap<T, Object> smallSortedMap = fieldSetIsEnabledMessage.ColorUtilsCompanion;
        if (smallSortedMap.FlutterError.isEmpty()) {
            iterableEntrySet = SmallSortedMap.EmptySet.FlutterError();
        } else {
            iterableEntrySet = smallSortedMap.FlutterError.entrySet();
        }
        Iterator<T> it = iterableEntrySet.iterator();
        while (it.hasNext()) {
            fieldSetIsEnabledMessageCompanion.IsEnabledMessage((Map.Entry) it.next());
        }
    }

    static <T, UT, UB> void ColorUtils(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t, T t2) {
        unknownFieldSchema.ColorUtils(t, unknownFieldSchema.IsEnabledMessage(unknownFieldSchema.FlutterError(t), unknownFieldSchema.FlutterError(t2)));
    }

    static <UT, UB> UB IsEnabledMessage(int i, List<Integer> list, Internal.EnumLiteMap<?> enumLiteMap, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (enumLiteMap == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (enumLiteMap.IsEnabledMessageCompanion(iIntValue) != null) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    if (ub == null) {
                        ub = unknownFieldSchema.IsEnabledMessageCompanion();
                    }
                    unknownFieldSchema.ColorUtils(ub, i, iIntValue);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (enumLiteMap.IsEnabledMessageCompanion(iIntValue2) == null) {
                    if (ub == null) {
                        ub = unknownFieldSchema.IsEnabledMessageCompanion();
                    }
                    unknownFieldSchema.ColorUtils(ub, i, iIntValue2);
                    it.remove();
                }
            }
        }
        return ub;
    }

    static <UT, UB> UB IsEnabledMessageCompanion(int i, List<Integer> list, Internal.EnumVerifier enumVerifier, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (enumVerifier == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (enumVerifier.ColorUtilsCompanion(iIntValue)) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    if (ub == null) {
                        ub = unknownFieldSchema.IsEnabledMessageCompanion();
                    }
                    unknownFieldSchema.ColorUtils(ub, i, iIntValue);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!enumVerifier.ColorUtilsCompanion(iIntValue2)) {
                    if (ub == null) {
                        ub = unknownFieldSchema.IsEnabledMessageCompanion();
                    }
                    unknownFieldSchema.ColorUtils(ub, i, iIntValue2);
                    it.remove();
                }
            }
        }
        return ub;
    }

    static <UT, UB> UB IsEnabledMessage(int i, int i2, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (ub == null) {
            ub = unknownFieldSchema.IsEnabledMessageCompanion();
        }
        unknownFieldSchema.ColorUtils(ub, i, i2);
        return ub;
    }

    public static UnknownFieldSchema<?, ?> ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static UnknownFieldSchema<?, ?> ColorUtils() {
        return FlutterError;
    }

    public static UnknownFieldSchema<?, ?> FlutterError() {
        return ColorUtils;
    }
}
