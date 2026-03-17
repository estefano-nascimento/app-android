package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.MapEntryLite;
import androidx.content.preferences.protobuf.WireFormat;
import androidx.content.preferences.protobuf.Writer;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class CodedOutputStreamWriter implements Writer {
    private final CodedOutputStream IsEnabledMessage;

    public static CodedOutputStreamWriter ColorUtilsCompanion(CodedOutputStream codedOutputStream) {
        if (codedOutputStream.ColorUtilsCompanion != null) {
            return codedOutputStream.ColorUtilsCompanion;
        }
        return new CodedOutputStreamWriter(codedOutputStream);
    }

    private CodedOutputStreamWriter(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) Internal.FlutterError(codedOutputStream, "output");
        this.IsEnabledMessage = codedOutputStream2;
        codedOutputStream2.ColorUtilsCompanion = this;
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final Writer.FieldOrder IsEnabledMessageCompanion() {
        return Writer.FieldOrder.ASCENDING;
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessageCompanion(int i, long j) throws IOException {
        this.IsEnabledMessage.FlutterError(i, j);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessageCompanion(int i, int i2) throws IOException {
        this.IsEnabledMessage.ToggleMessage(i, i2);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void FlutterError(int i, long j) throws IOException {
        this.IsEnabledMessage.ColorUtils(i, j);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void FlutterError(int i, int i2) throws IOException {
        this.IsEnabledMessage.FlutterError(i, i2);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtils(int i, boolean z) throws IOException {
        this.IsEnabledMessage.IsEnabledMessage(i, z);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtils(int i, String str) throws IOException {
        this.IsEnabledMessage.ColorUtilsCompanion(i, str);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void FlutterError(int i, ByteString byteString) throws IOException {
        this.IsEnabledMessage.ColorUtilsCompanion(i, byteString);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void WakelockPlusApi(int i, int i2) throws IOException {
        this.IsEnabledMessage.Messages_gKt(i, i2);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtils(int i, Object obj) throws IOException {
        this.IsEnabledMessage.ColorUtilsCompanion(i, (MessageLite) obj);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void FlutterError(int i, Object obj, Schema schema) throws IOException {
        this.IsEnabledMessage.IsEnabledMessage(i, (MessageLite) obj, schema);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtils(int i, Object obj, Schema schema) throws IOException {
        CodedOutputStream codedOutputStream = this.IsEnabledMessage;
        codedOutputStream.WakelockPlusApiCompanion(i, 3);
        schema.IsEnabledMessage((MessageLite) obj, codedOutputStream.ColorUtilsCompanion);
        codedOutputStream.WakelockPlusApiCompanion(i, 4);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void WakelockPlusApi(int i) throws IOException {
        this.IsEnabledMessage.WakelockPlusApiCompanion(i, 3);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ToggleMessageCompanion(int i) throws IOException {
        this.IsEnabledMessage.WakelockPlusApiCompanion(i, 4);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtilsCompanion(int i, Object obj) throws IOException {
        if (obj instanceof ByteString) {
            this.IsEnabledMessage.IsEnabledMessageCompanion(i, (ByteString) obj);
        } else {
            this.IsEnabledMessage.FlutterError(i, (MessageLite) obj);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void WakelockPlusApiCompanion(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iWakelockPlusApi = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iWakelockPlusApi += CodedOutputStream.WakelockPlusApi(list.get(i3).intValue());
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iWakelockPlusApi);
            while (i2 < list.size()) {
                this.IsEnabledMessage.ICustomTabsCallback(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.IsEnabledMessage.ToggleMessage(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessage(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iFlutterError = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3);
                iFlutterError += CodedOutputStream.FlutterError();
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iFlutterError);
            while (i2 < list.size()) {
                this.IsEnabledMessage._CREATION(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.IsEnabledMessage.FlutterError(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void Messages_gKt(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iColorUtils = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iColorUtils += CodedOutputStream.ColorUtils(list.get(i3).longValue());
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iColorUtils);
            while (i2 < list.size()) {
                this.IsEnabledMessage.ToggleMessage(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.IsEnabledMessage.FlutterError(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iFlutterError = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iFlutterError += CodedOutputStream.FlutterError(list.get(i3).longValue());
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iFlutterError);
            while (i2 < list.size()) {
                this.IsEnabledMessage.ToggleMessage(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.IsEnabledMessage.FlutterError(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void FlutterError(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iIsEnabledMessage = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3);
                iIsEnabledMessage += CodedOutputStream.IsEnabledMessage();
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iIsEnabledMessage);
            while (i2 < list.size()) {
                this.IsEnabledMessage.IsEnabledMessage(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.IsEnabledMessage.ColorUtils(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ToggleMessageCompanion(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iWakelockPlusApiCompanion = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3);
                iWakelockPlusApiCompanion += CodedOutputStream.WakelockPlusApiCompanion();
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iWakelockPlusApiCompanion);
            while (i2 < list.size()) {
                this.IsEnabledMessage._CREATION(Float.floatToRawIntBits(list.get(i2).floatValue()));
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.IsEnabledMessage.FlutterError(i, Float.floatToRawIntBits(list.get(i2).floatValue()));
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtilsCompanion(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iColorUtils = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3);
                iColorUtils += CodedOutputStream.ColorUtils();
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iColorUtils);
            while (i2 < list.size()) {
                this.IsEnabledMessage.IsEnabledMessage(Double.doubleToRawLongBits(list.get(i2).doubleValue()));
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.IsEnabledMessage.ColorUtils(i, Double.doubleToRawLongBits(list.get(i2).doubleValue()));
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtils(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iColorUtilsCompanion = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iColorUtilsCompanion += CodedOutputStream.ColorUtilsCompanion(list.get(i3).intValue());
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iColorUtilsCompanion);
            while (i2 < list.size()) {
                this.IsEnabledMessage.ICustomTabsCallback(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.IsEnabledMessage.ToggleMessage(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessageCompanion(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iColorUtilsCompanion = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3);
                iColorUtilsCompanion += CodedOutputStream.ColorUtilsCompanion();
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iColorUtilsCompanion);
            while (i2 < list.size()) {
                this.IsEnabledMessage.FlutterError(list.get(i2).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.IsEnabledMessage.IsEnabledMessage(i, list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void FlutterError(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (list instanceof LazyStringList) {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i2 < list.size()) {
                Object objColorUtilsCompanion = lazyStringList.ColorUtilsCompanion(i2);
                if (objColorUtilsCompanion instanceof String) {
                    this.IsEnabledMessage.ColorUtilsCompanion(i, (String) objColorUtilsCompanion);
                } else {
                    this.IsEnabledMessage.ColorUtilsCompanion(i, (ByteString) objColorUtilsCompanion);
                }
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.IsEnabledMessage.ColorUtilsCompanion(i, list.get(i2));
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessageCompanion(int i, List<ByteString> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.IsEnabledMessage.ColorUtilsCompanion(i, list.get(i2));
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void WakelockPlusApiCompanioncodec2(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iWakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iWakelockPlusApiCompanionExternalSyntheticLambda0 += CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(list.get(i3).intValue());
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iWakelockPlusApiCompanionExternalSyntheticLambda0);
            while (i2 < list.size()) {
                this.IsEnabledMessage.ICustomTabsCallbackDefault(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.IsEnabledMessage.Messages_gKt(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ToggleMessage(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iWakelockPlusApi = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3);
                iWakelockPlusApi += CodedOutputStream.WakelockPlusApi();
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iWakelockPlusApi);
            while (i2 < list.size()) {
                this.IsEnabledMessage._CREATION(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.IsEnabledMessage.FlutterError(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void WakelockPlusApi(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iToggleMessage = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                list.get(i3);
                iToggleMessage += CodedOutputStream.ToggleMessage();
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iToggleMessage);
            while (i2 < list.size()) {
                this.IsEnabledMessage.IsEnabledMessage(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.IsEnabledMessage.ColorUtils(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ArtificialStackFrames(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iArtificialStackFrames = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iArtificialStackFrames += CodedOutputStream.ArtificialStackFrames(list.get(i3).intValue());
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iArtificialStackFrames);
            while (i2 < list.size()) {
                CodedOutputStream codedOutputStream = this.IsEnabledMessage;
                int iIntValue = list.get(i2).intValue();
                codedOutputStream.ICustomTabsCallbackDefault((iIntValue << 1) ^ (iIntValue >> 31));
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            CodedOutputStream codedOutputStream2 = this.IsEnabledMessage;
            int iIntValue2 = list.get(i2).intValue();
            codedOutputStream2.Messages_gKt(i, (iIntValue2 << 1) ^ (iIntValue2 >> 31));
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void WakelockPlusApiCodec(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
            int iIsEnabledMessageCompanion = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iIsEnabledMessageCompanion += CodedOutputStream.IsEnabledMessageCompanion(list.get(i3).longValue());
            }
            this.IsEnabledMessage.ICustomTabsCallbackDefault(iIsEnabledMessageCompanion);
            while (i2 < list.size()) {
                CodedOutputStream codedOutputStream = this.IsEnabledMessage;
                long jLongValue = list.get(i2).longValue();
                codedOutputStream.ToggleMessage((jLongValue << 1) ^ (jLongValue >> 63));
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            CodedOutputStream codedOutputStream2 = this.IsEnabledMessage;
            long jLongValue2 = list.get(i2).longValue();
            codedOutputStream2.FlutterError(i, (jLongValue2 << 1) ^ (jLongValue2 >> 63));
            i2++;
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtilsCompanion(int i, List<?> list, Schema schema) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.IsEnabledMessage.IsEnabledMessage(i, (MessageLite) list.get(i2), schema);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessage(int i, List<?> list, Schema schema) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            ColorUtils(i, list.get(i2), schema);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.CodedOutputStreamWriter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] FlutterError;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            FlutterError = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                FlutterError[WireFormat.FieldType.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                FlutterError[WireFormat.FieldType.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                FlutterError[WireFormat.FieldType.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                FlutterError[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                FlutterError[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                FlutterError[WireFormat.FieldType.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                FlutterError[WireFormat.FieldType.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                FlutterError[WireFormat.FieldType.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                FlutterError[WireFormat.FieldType.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                FlutterError[WireFormat.FieldType.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private <V> void IsEnabledMessage(int i, boolean z, V v, MapEntryLite.Metadata<Boolean, V> metadata) throws IOException {
        this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
        this.IsEnabledMessage.ICustomTabsCallbackDefault(MapEntryLite.ColorUtilsCompanion(metadata, Boolean.valueOf(z), v));
        MapEntryLite.ColorUtils(this.IsEnabledMessage, metadata, Boolean.valueOf(z), v);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessageCompanion(int i, double d) throws IOException {
        this.IsEnabledMessage.ColorUtils(i, Double.doubleToRawLongBits(d));
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessage(int i, int i2) throws IOException {
        this.IsEnabledMessage.ToggleMessage(i, i2);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtils(int i, float f) throws IOException {
        this.IsEnabledMessage.FlutterError(i, Float.floatToRawIntBits(f));
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessage(int i, long j) throws IOException {
        this.IsEnabledMessage.FlutterError(i, j);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final <K, V> void IsEnabledMessageCompanion(int i, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map) throws IOException {
        if (!this.IsEnabledMessage.IsEnabledMessageCompanion) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
                this.IsEnabledMessage.ICustomTabsCallbackDefault(MapEntryLite.ColorUtilsCompanion(metadata, entry.getKey(), entry.getValue()));
                MapEntryLite.ColorUtils(this.IsEnabledMessage, metadata, entry.getKey(), entry.getValue());
            }
            return;
        }
        int i2 = 0;
        switch (AnonymousClass1.FlutterError[metadata.FlutterError.ordinal()]) {
            case 1:
                V v = map.get(Boolean.FALSE);
                if (v != null) {
                    IsEnabledMessage(i, false, v, metadata);
                }
                V v2 = map.get(Boolean.TRUE);
                if (v2 != null) {
                    IsEnabledMessage(i, true, v2, metadata);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                int size = map.size();
                int[] iArr = new int[size];
                Iterator<K> it = map.keySet().iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    iArr[i3] = ((Integer) it.next()).intValue();
                    i3++;
                }
                Arrays.sort(iArr);
                while (i2 < size) {
                    int i4 = iArr[i2];
                    V v3 = map.get(Integer.valueOf(i4));
                    this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
                    this.IsEnabledMessage.ICustomTabsCallbackDefault(MapEntryLite.ColorUtilsCompanion(metadata, Integer.valueOf(i4), v3));
                    MapEntryLite.ColorUtils(this.IsEnabledMessage, metadata, Integer.valueOf(i4), v3);
                    i2++;
                }
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                int size2 = map.size();
                long[] jArr = new long[size2];
                Iterator<K> it2 = map.keySet().iterator();
                int i5 = 0;
                while (it2.hasNext()) {
                    jArr[i5] = ((Long) it2.next()).longValue();
                    i5++;
                }
                Arrays.sort(jArr);
                while (i2 < size2) {
                    long j = jArr[i2];
                    V v4 = map.get(Long.valueOf(j));
                    this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
                    this.IsEnabledMessage.ICustomTabsCallbackDefault(MapEntryLite.ColorUtilsCompanion(metadata, Long.valueOf(j), v4));
                    MapEntryLite.ColorUtils(this.IsEnabledMessage, metadata, Long.valueOf(j), v4);
                    i2++;
                }
                return;
            case 12:
                int size3 = map.size();
                String[] strArr = new String[size3];
                Iterator<K> it3 = map.keySet().iterator();
                int i6 = 0;
                while (it3.hasNext()) {
                    strArr[i6] = (String) it3.next();
                    i6++;
                }
                Arrays.sort(strArr);
                while (i2 < size3) {
                    String str = strArr[i2];
                    V v5 = map.get(str);
                    this.IsEnabledMessage.WakelockPlusApiCompanion(i, 2);
                    this.IsEnabledMessage.ICustomTabsCallbackDefault(MapEntryLite.ColorUtilsCompanion(metadata, str, v5));
                    MapEntryLite.ColorUtils(this.IsEnabledMessage, metadata, str, v5);
                    i2++;
                }
                return;
            default:
                StringBuilder sb = new StringBuilder("does not support key type: ");
                sb.append(metadata.FlutterError);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtilsCompanion(int i, int i2) throws IOException {
        this.IsEnabledMessage.FlutterError(i, i2);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtilsCompanion(int i, long j) throws IOException {
        this.IsEnabledMessage.ColorUtils(i, j);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ToggleMessage(int i, int i2) throws IOException {
        this.IsEnabledMessage.Messages_gKt(i, (i2 << 1) ^ (i2 >> 31));
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtils(int i, long j) throws IOException {
        this.IsEnabledMessage.FlutterError(i, (j << 1) ^ (j >> 63));
    }
}
