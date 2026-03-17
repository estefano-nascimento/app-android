package androidx.content.preferences.protobuf;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.content.preferences.protobuf.Internal;
import androidx.content.preferences.protobuf.MapEntryLite;
import androidx.content.preferences.protobuf.Utf8;
import androidx.content.preferences.protobuf.WireFormat;
import androidx.content.preferences.protobuf.Writer;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
abstract class BinaryWriter extends ByteOutput implements Writer {
    final ArrayDeque<AllocatedBuffer> ColorUtils;
    private final BufferAllocator FlutterError;
    int IsEnabledMessage;
    private final int IsEnabledMessageCompanion;

    static /* synthetic */ byte ColorUtils(long j) {
        byte b;
        if (((-128) & j) == 0) {
            return (byte) 1;
        }
        if (j < 0) {
            return (byte) 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            b = 6;
        } else {
            b = 2;
        }
        if (((-2097152) & j) != 0) {
            b = (byte) (b + 2);
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? (byte) (b + 1) : b;
    }

    abstract void ColorUtils(int i, int i2);

    abstract void ColorUtilsCompanion(int i);

    abstract void ColorUtilsCompanion(long j);

    public abstract int FlutterError();

    abstract void FlutterError(int i);

    abstract void IsEnabledMessage();

    abstract void IsEnabledMessage(int i);

    abstract void IsEnabledMessage(long j);

    abstract void IsEnabledMessage(String str);

    abstract void IsEnabledMessage(boolean z);

    abstract void IsEnabledMessageCompanion(long j);

    abstract void Messages_gKt(int i);

    abstract void ToggleMessage(int i);

    @Override // androidx.content.preferences.protobuf.Writer
    public final Writer.FieldOrder IsEnabledMessageCompanion() {
        return Writer.FieldOrder.DESCENDING;
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtilsCompanion(int i, int i2) throws IOException {
        FlutterError(i, i2);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessage(int i, long j) throws IOException {
        IsEnabledMessageCompanion(i, j);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtilsCompanion(int i, long j) throws IOException {
        FlutterError(i, j);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtils(int i, float f) throws IOException {
        FlutterError(i, Float.floatToRawIntBits(f));
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessageCompanion(int i, double d) throws IOException {
        FlutterError(i, Double.doubleToRawLongBits(d));
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessage(int i, int i2) throws IOException {
        IsEnabledMessageCompanion(i, i2);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void WakelockPlusApiCompanion(int i, List<Integer> list, boolean z) throws IOException {
        if (list instanceof IntArrayList) {
            ColorUtilsCompanion(i, (IntArrayList) list, z);
        } else {
            WakelockPlusApiCompanionExternalSyntheticLambda0(i, list, z);
        }
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0(int i, List<Integer> list, boolean z) throws IOException {
        if (z) {
            IsEnabledMessage((list.size() * 10) + 10);
            int iFlutterError = FlutterError();
            for (int size = list.size() - 1; size >= 0; size--) {
                FlutterError(list.get(size).intValue());
            }
            ToggleMessage(FlutterError() - iFlutterError);
            ColorUtils(i, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            IsEnabledMessageCompanion(i, list.get(size2).intValue());
        }
    }

    private final void ColorUtilsCompanion(int i, IntArrayList intArrayList, boolean z) throws IOException {
        if (z) {
            IsEnabledMessage((intArrayList.size() * 10) + 10);
            int iFlutterError = FlutterError();
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                if (size >= 0 && size < intArrayList.ColorUtilsCompanion) {
                    FlutterError(intArrayList.ColorUtils[size]);
                } else {
                    throw new IndexOutOfBoundsException(intArrayList.ColorUtilsCompanion(size));
                }
            }
            ToggleMessage(FlutterError() - iFlutterError);
            ColorUtils(i, 2);
            return;
        }
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            if (size2 >= 0 && size2 < intArrayList.ColorUtilsCompanion) {
                IsEnabledMessageCompanion(i, intArrayList.ColorUtils[size2]);
            } else {
                throw new IndexOutOfBoundsException(intArrayList.ColorUtilsCompanion(size2));
            }
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessage(int i, List<Integer> list, boolean z) throws IOException {
        if (!(list instanceof IntArrayList)) {
            if (z) {
                IsEnabledMessage((list.size() * 4) + 10);
                int iFlutterError = FlutterError();
                for (int size = list.size() - 1; size >= 0; size--) {
                    ColorUtilsCompanion(list.get(size).intValue());
                }
                ToggleMessage(FlutterError() - iFlutterError);
                ColorUtils(i, 2);
                return;
            }
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                FlutterError(i, list.get(size2).intValue());
            }
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        if (z) {
            IsEnabledMessage((intArrayList.size() * 4) + 10);
            int iFlutterError2 = FlutterError();
            for (int size3 = intArrayList.size() - 1; size3 >= 0; size3--) {
                if (size3 >= 0 && size3 < intArrayList.ColorUtilsCompanion) {
                    ColorUtilsCompanion(intArrayList.ColorUtils[size3]);
                } else {
                    throw new IndexOutOfBoundsException(intArrayList.ColorUtilsCompanion(size3));
                }
            }
            ToggleMessage(FlutterError() - iFlutterError2);
            ColorUtils(i, 2);
            return;
        }
        for (int size4 = intArrayList.size() - 1; size4 >= 0; size4--) {
            if (size4 >= 0 && size4 < intArrayList.ColorUtilsCompanion) {
                FlutterError(i, intArrayList.ColorUtils[size4]);
            } else {
                throw new IndexOutOfBoundsException(intArrayList.ColorUtilsCompanion(size4));
            }
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void WakelockPlusApiCompanionExternalSyntheticLambda1(int i, List<Long> list, boolean z) throws IOException {
        if (list instanceof LongArrayList) {
            IsEnabledMessage(i, (LongArrayList) list, z);
        } else {
            _BOUNDARY(i, list, z);
        }
    }

    private final void _BOUNDARY(int i, List<Long> list, boolean z) throws IOException {
        if (z) {
            IsEnabledMessage((list.size() * 10) + 10);
            int iFlutterError = FlutterError();
            for (int size = list.size() - 1; size >= 0; size--) {
                IsEnabledMessageCompanion(list.get(size).longValue());
            }
            ToggleMessage(FlutterError() - iFlutterError);
            ColorUtils(i, 2);
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            IsEnabledMessageCompanion(i, list.get(size2).longValue());
        }
    }

    private final void IsEnabledMessage(int i, LongArrayList longArrayList, boolean z) throws IOException {
        if (z) {
            IsEnabledMessage((longArrayList.size() * 10) + 10);
            int iFlutterError = FlutterError();
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                if (size >= 0 && size < longArrayList.IsEnabledMessageCompanion) {
                    IsEnabledMessageCompanion(longArrayList.ColorUtils[size]);
                } else {
                    throw new IndexOutOfBoundsException(longArrayList.ColorUtilsCompanion(size));
                }
            }
            ToggleMessage(FlutterError() - iFlutterError);
            ColorUtils(i, 2);
            return;
        }
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            if (size2 >= 0 && size2 < longArrayList.IsEnabledMessageCompanion) {
                IsEnabledMessageCompanion(i, longArrayList.ColorUtils[size2]);
            } else {
                throw new IndexOutOfBoundsException(longArrayList.ColorUtilsCompanion(size2));
            }
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void FlutterError(int i, List<Long> list, boolean z) throws IOException {
        if (!(list instanceof LongArrayList)) {
            if (z) {
                IsEnabledMessage((list.size() * 8) + 10);
                int iFlutterError = FlutterError();
                for (int size = list.size() - 1; size >= 0; size--) {
                    IsEnabledMessage(list.get(size).longValue());
                }
                ToggleMessage(FlutterError() - iFlutterError);
                ColorUtils(i, 2);
                return;
            }
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                FlutterError(i, list.get(size2).longValue());
            }
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        if (z) {
            IsEnabledMessage((longArrayList.size() * 8) + 10);
            int iFlutterError2 = FlutterError();
            for (int size3 = longArrayList.size() - 1; size3 >= 0; size3--) {
                if (size3 >= 0 && size3 < longArrayList.IsEnabledMessageCompanion) {
                    IsEnabledMessage(longArrayList.ColorUtils[size3]);
                } else {
                    throw new IndexOutOfBoundsException(longArrayList.ColorUtilsCompanion(size3));
                }
            }
            ToggleMessage(FlutterError() - iFlutterError2);
            ColorUtils(i, 2);
            return;
        }
        for (int size4 = longArrayList.size() - 1; size4 >= 0; size4--) {
            if (size4 >= 0 && size4 < longArrayList.IsEnabledMessageCompanion) {
                FlutterError(i, longArrayList.ColorUtils[size4]);
            } else {
                throw new IndexOutOfBoundsException(longArrayList.ColorUtilsCompanion(size4));
            }
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ToggleMessageCompanion(int i, List<Float> list, boolean z) throws IOException {
        if (!(list instanceof FloatArrayList)) {
            if (z) {
                IsEnabledMessage((list.size() * 4) + 10);
                int iFlutterError = FlutterError();
                for (int size = list.size() - 1; size >= 0; size--) {
                    ColorUtilsCompanion(Float.floatToRawIntBits(list.get(size).floatValue()));
                }
                ToggleMessage(FlutterError() - iFlutterError);
                ColorUtils(i, 2);
                return;
            }
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                FlutterError(i, Float.floatToRawIntBits(list.get(size2).floatValue()));
            }
            return;
        }
        FloatArrayList floatArrayList = (FloatArrayList) list;
        if (z) {
            IsEnabledMessage((floatArrayList.size() * 4) + 10);
            int iFlutterError2 = FlutterError();
            for (int size3 = floatArrayList.size() - 1; size3 >= 0; size3--) {
                if (size3 >= 0 && size3 < floatArrayList.ColorUtilsCompanion) {
                    ColorUtilsCompanion(Float.floatToRawIntBits(floatArrayList.FlutterError[size3]));
                } else {
                    throw new IndexOutOfBoundsException(floatArrayList.FlutterError(size3));
                }
            }
            ToggleMessage(FlutterError() - iFlutterError2);
            ColorUtils(i, 2);
            return;
        }
        for (int size4 = floatArrayList.size() - 1; size4 >= 0; size4--) {
            if (size4 < 0 || size4 >= floatArrayList.ColorUtilsCompanion) {
                throw new IndexOutOfBoundsException(floatArrayList.FlutterError(size4));
            }
            FlutterError(i, Float.floatToRawIntBits(floatArrayList.FlutterError[size4]));
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtilsCompanion(int i, List<Double> list, boolean z) throws IOException {
        if (!(list instanceof DoubleArrayList)) {
            if (z) {
                IsEnabledMessage((list.size() * 8) + 10);
                int iFlutterError = FlutterError();
                for (int size = list.size() - 1; size >= 0; size--) {
                    IsEnabledMessage(Double.doubleToRawLongBits(list.get(size).doubleValue()));
                }
                ToggleMessage(FlutterError() - iFlutterError);
                ColorUtils(i, 2);
                return;
            }
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                FlutterError(i, Double.doubleToRawLongBits(list.get(size2).doubleValue()));
            }
            return;
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) list;
        if (z) {
            IsEnabledMessage((doubleArrayList.size() * 8) + 10);
            int iFlutterError2 = FlutterError();
            for (int size3 = doubleArrayList.size() - 1; size3 >= 0; size3--) {
                if (size3 >= 0 && size3 < doubleArrayList.FlutterError) {
                    IsEnabledMessage(Double.doubleToRawLongBits(doubleArrayList.IsEnabledMessage[size3]));
                } else {
                    throw new IndexOutOfBoundsException(doubleArrayList.ColorUtilsCompanion(size3));
                }
            }
            ToggleMessage(FlutterError() - iFlutterError2);
            ColorUtils(i, 2);
            return;
        }
        for (int size4 = doubleArrayList.size() - 1; size4 >= 0; size4--) {
            if (size4 < 0 || size4 >= doubleArrayList.FlutterError) {
                throw new IndexOutOfBoundsException(doubleArrayList.ColorUtilsCompanion(size4));
            }
            FlutterError(i, Double.doubleToRawLongBits(doubleArrayList.IsEnabledMessage[size4]));
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessageCompanion(int i, List<Boolean> list, boolean z) throws IOException {
        if (!(list instanceof BooleanArrayList)) {
            if (z) {
                IsEnabledMessage(list.size() + 10);
                int iFlutterError = FlutterError();
                for (int size = list.size() - 1; size >= 0; size--) {
                    IsEnabledMessage(list.get(size).booleanValue());
                }
                ToggleMessage(FlutterError() - iFlutterError);
                ColorUtils(i, 2);
                return;
            }
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                ColorUtils(i, list.get(size2).booleanValue());
            }
            return;
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) list;
        if (z) {
            IsEnabledMessage(booleanArrayList.size() + 10);
            int iFlutterError2 = FlutterError();
            for (int size3 = booleanArrayList.size() - 1; size3 >= 0; size3--) {
                if (size3 >= 0 && size3 < booleanArrayList.FlutterError) {
                    IsEnabledMessage(booleanArrayList.IsEnabledMessageCompanion[size3]);
                } else {
                    throw new IndexOutOfBoundsException(booleanArrayList.ColorUtils(size3));
                }
            }
            ToggleMessage(FlutterError() - iFlutterError2);
            ColorUtils(i, 2);
            return;
        }
        for (int size4 = booleanArrayList.size() - 1; size4 >= 0; size4--) {
            if (size4 >= 0 && size4 < booleanArrayList.FlutterError) {
                ColorUtils(i, booleanArrayList.IsEnabledMessageCompanion[size4]);
            } else {
                throw new IndexOutOfBoundsException(booleanArrayList.ColorUtils(size4));
            }
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void FlutterError(int i, List<String> list) throws IOException {
        if (list instanceof LazyStringList) {
            LazyStringList lazyStringList = (LazyStringList) list;
            for (int size = list.size() - 1; size >= 0; size--) {
                Object objColorUtilsCompanion = lazyStringList.ColorUtilsCompanion(size);
                if (objColorUtilsCompanion instanceof String) {
                    ColorUtils(i, (String) objColorUtilsCompanion);
                } else {
                    FlutterError(i, (ByteString) objColorUtilsCompanion);
                }
            }
            return;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            ColorUtils(i, list.get(size2));
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessageCompanion(int i, List<ByteString> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            FlutterError(i, list.get(size));
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void WakelockPlusApiCompanioncodec2(int i, List<Integer> list, boolean z) throws IOException {
        if (!(list instanceof IntArrayList)) {
            if (z) {
                IsEnabledMessage((list.size() * 5) + 10);
                int iFlutterError = FlutterError();
                for (int size = list.size() - 1; size >= 0; size--) {
                    ToggleMessage(list.get(size).intValue());
                }
                ToggleMessage(FlutterError() - iFlutterError);
                ColorUtils(i, 2);
                return;
            }
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                WakelockPlusApi(i, list.get(size2).intValue());
            }
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        if (z) {
            IsEnabledMessage((intArrayList.size() * 5) + 10);
            int iFlutterError2 = FlutterError();
            for (int size3 = intArrayList.size() - 1; size3 >= 0; size3--) {
                if (size3 < 0 || size3 >= intArrayList.ColorUtilsCompanion) {
                    throw new IndexOutOfBoundsException(intArrayList.ColorUtilsCompanion(size3));
                }
                ToggleMessage(intArrayList.ColorUtils[size3]);
            }
            ToggleMessage(FlutterError() - iFlutterError2);
            ColorUtils(i, 2);
            return;
        }
        for (int size4 = intArrayList.size() - 1; size4 >= 0; size4--) {
            if (size4 < 0 || size4 >= intArrayList.ColorUtilsCompanion) {
                throw new IndexOutOfBoundsException(intArrayList.ColorUtilsCompanion(size4));
            }
            WakelockPlusApi(i, intArrayList.ColorUtils[size4]);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ToggleMessage(int i, List<Integer> list, boolean z) throws IOException {
        IsEnabledMessage(i, list, z);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void WakelockPlusApi(int i, List<Long> list, boolean z) throws IOException {
        FlutterError(i, list, z);
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ArtificialStackFrames(int i, List<Integer> list, boolean z) throws IOException {
        if (!(list instanceof IntArrayList)) {
            if (z) {
                IsEnabledMessage((list.size() * 5) + 10);
                int iFlutterError = FlutterError();
                for (int size = list.size() - 1; size >= 0; size--) {
                    Messages_gKt(list.get(size).intValue());
                }
                ToggleMessage(FlutterError() - iFlutterError);
                ColorUtils(i, 2);
                return;
            }
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                ToggleMessage(i, list.get(size2).intValue());
            }
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        if (z) {
            IsEnabledMessage((intArrayList.size() * 5) + 10);
            int iFlutterError2 = FlutterError();
            for (int size3 = intArrayList.size() - 1; size3 >= 0; size3--) {
                if (size3 >= 0 && size3 < intArrayList.ColorUtilsCompanion) {
                    Messages_gKt(intArrayList.ColorUtils[size3]);
                } else {
                    throw new IndexOutOfBoundsException(intArrayList.ColorUtilsCompanion(size3));
                }
            }
            ToggleMessage(FlutterError() - iFlutterError2);
            ColorUtils(i, 2);
            return;
        }
        for (int size4 = intArrayList.size() - 1; size4 >= 0; size4--) {
            if (size4 >= 0 && size4 < intArrayList.ColorUtilsCompanion) {
                ToggleMessage(i, intArrayList.ColorUtils[size4]);
            } else {
                throw new IndexOutOfBoundsException(intArrayList.ColorUtilsCompanion(size4));
            }
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void WakelockPlusApiCodec(int i, List<Long> list, boolean z) throws IOException {
        if (!(list instanceof LongArrayList)) {
            if (z) {
                IsEnabledMessage((list.size() * 10) + 10);
                int iFlutterError = FlutterError();
                for (int size = list.size() - 1; size >= 0; size--) {
                    ColorUtilsCompanion(list.get(size).longValue());
                }
                ToggleMessage(FlutterError() - iFlutterError);
                ColorUtils(i, 2);
                return;
            }
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                ColorUtils(i, list.get(size2).longValue());
            }
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        if (z) {
            IsEnabledMessage((longArrayList.size() * 10) + 10);
            int iFlutterError2 = FlutterError();
            for (int size3 = longArrayList.size() - 1; size3 >= 0; size3--) {
                if (size3 < 0 || size3 >= longArrayList.IsEnabledMessageCompanion) {
                    throw new IndexOutOfBoundsException(longArrayList.ColorUtilsCompanion(size3));
                }
                ColorUtilsCompanion(longArrayList.ColorUtils[size3]);
            }
            ToggleMessage(FlutterError() - iFlutterError2);
            ColorUtils(i, 2);
            return;
        }
        for (int size4 = longArrayList.size() - 1; size4 >= 0; size4--) {
            if (size4 < 0 || size4 >= longArrayList.IsEnabledMessageCompanion) {
                throw new IndexOutOfBoundsException(longArrayList.ColorUtilsCompanion(size4));
            }
            ColorUtils(i, longArrayList.ColorUtils[size4]);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final <K, V> void IsEnabledMessageCompanion(int i, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            int iFlutterError = FlutterError();
            ColorUtils(this, 2, metadata.IsEnabledMessage, entry.getValue());
            ColorUtils(this, 1, metadata.FlutterError, entry.getKey());
            ToggleMessage(FlutterError() - iFlutterError);
            ColorUtils(i, 2);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.BinaryWriter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            ColorUtilsCompanion = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.FIXED64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.INT32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.INT64.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.SFIXED32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.SINT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.SINT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.STRING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.UINT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.FLOAT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.DOUBLE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.MESSAGE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.BYTES.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                ColorUtilsCompanion[WireFormat.FieldType.ENUM.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private static void ColorUtils(Writer writer, int i, WireFormat.FieldType fieldType, Object obj) throws IOException {
        switch (AnonymousClass1.ColorUtilsCompanion[fieldType.ordinal()]) {
            case 1:
                writer.ColorUtils(i, ((Boolean) obj).booleanValue());
                return;
            case 2:
                writer.FlutterError(i, ((Integer) obj).intValue());
                return;
            case 3:
                writer.FlutterError(i, ((Long) obj).longValue());
                return;
            case 4:
                writer.IsEnabledMessageCompanion(i, ((Integer) obj).intValue());
                return;
            case 5:
                writer.IsEnabledMessage(i, ((Long) obj).longValue());
                return;
            case 6:
                writer.ColorUtilsCompanion(i, ((Integer) obj).intValue());
                return;
            case 7:
                writer.ColorUtilsCompanion(i, ((Long) obj).longValue());
                return;
            case 8:
                writer.ToggleMessage(i, ((Integer) obj).intValue());
                return;
            case 9:
                writer.ColorUtils(i, ((Long) obj).longValue());
                return;
            case 10:
                writer.ColorUtils(i, (String) obj);
                return;
            case 11:
                writer.WakelockPlusApi(i, ((Integer) obj).intValue());
                return;
            case 12:
                writer.IsEnabledMessageCompanion(i, ((Long) obj).longValue());
                return;
            case 13:
                writer.ColorUtils(i, ((Float) obj).floatValue());
                return;
            case 14:
                writer.IsEnabledMessageCompanion(i, ((Double) obj).doubleValue());
                return;
            case 15:
                writer.ColorUtils(i, obj);
                return;
            case 16:
                writer.FlutterError(i, (ByteString) obj);
                return;
            case 17:
                if (obj instanceof Internal.EnumLite) {
                    writer.IsEnabledMessage(i, ((Internal.EnumLite) obj).FlutterError());
                    return;
                } else {
                    if (obj instanceof Integer) {
                        writer.IsEnabledMessage(i, ((Integer) obj).intValue());
                        return;
                    }
                    throw new IllegalArgumentException("Unexpected type for enum in map.");
                }
            default:
                StringBuilder sb = new StringBuilder("Unsupported map value type for: ");
                sb.append(fieldType);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtilsCompanion(int i, List<?> list, Schema schema) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            FlutterError(i, list.get(size), schema);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void IsEnabledMessage(int i, List<?> list, Schema schema) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            ColorUtils(i, list.get(size), schema);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtilsCompanion(int i, Object obj) throws IOException {
        ColorUtils(1, 4);
        if (obj instanceof ByteString) {
            FlutterError(3, (ByteString) obj);
        } else {
            ColorUtils(3, obj);
        }
        WakelockPlusApi(2, i);
        ColorUtils(1, 3);
    }

    final AllocatedBuffer ColorUtilsCompanion() {
        return this.FlutterError.ColorUtils(this.IsEnabledMessageCompanion);
    }

    final AllocatedBuffer ColorUtils(int i) {
        return this.FlutterError.ColorUtils(Math.max(i, this.IsEnabledMessageCompanion));
    }

    final AllocatedBuffer ColorUtils() {
        return this.FlutterError.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
    }

    final AllocatedBuffer IsEnabledMessageCompanion(int i) {
        return this.FlutterError.IsEnabledMessageCompanion(Math.max(i, this.IsEnabledMessageCompanion));
    }

    static final class SafeHeapWriter extends BinaryWriter {
        private AllocatedBuffer ColorUtilsCompanion;
        private int FlutterError;
        private byte[] IsEnabledMessageCompanion;
        private int Messages_gKt;
        private int ToggleMessageCompanion;
        private int WakelockPlusApi;
        private int WakelockPlusApiCompanion;

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage() {
            if (this.ColorUtilsCompanion != null) {
                this.IsEnabledMessage += this.WakelockPlusApi - this.Messages_gKt;
                AllocatedBuffer allocatedBuffer = this.ColorUtilsCompanion;
                allocatedBuffer.ColorUtilsCompanion((this.Messages_gKt - allocatedBuffer.FlutterError()) + 1);
                this.ColorUtilsCompanion = null;
                this.Messages_gKt = 0;
                this.WakelockPlusApi = 0;
            }
        }

        private void ColorUtilsCompanion(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.ColorUtilsCompanion()) {
                throw new RuntimeException("Allocator returned non-heap buffer");
            }
            IsEnabledMessage();
            this.ColorUtils.addFirst(allocatedBuffer);
            this.ColorUtilsCompanion = allocatedBuffer;
            this.IsEnabledMessageCompanion = allocatedBuffer.IsEnabledMessage();
            int iFlutterError = allocatedBuffer.FlutterError();
            this.FlutterError = allocatedBuffer.ColorUtils() + iFlutterError;
            int iWakelockPlusApi = iFlutterError + allocatedBuffer.WakelockPlusApi();
            this.WakelockPlusApiCompanion = iWakelockPlusApi;
            this.ToggleMessageCompanion = iWakelockPlusApi - 1;
            int i = this.FlutterError - 1;
            this.WakelockPlusApi = i;
            this.Messages_gKt = i;
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        public final int FlutterError() {
            return this.IsEnabledMessage + (this.WakelockPlusApi - this.Messages_gKt);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, ByteString byteString) throws IOException {
            try {
                byteString.IsEnabledMessage(this);
                if (this.Messages_gKt - this.ToggleMessageCompanion < 10) {
                    ColorUtilsCompanion(ColorUtils(10));
                }
                ToggleMessage(byteString.Messages_gKt());
                ToggleMessage(WireFormat.ColorUtils(i, 2));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void FlutterError(int i) {
            if (i >= 0) {
                ToggleMessage(i);
            } else {
                IsEnabledMessageCompanion(i);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void Messages_gKt(int i) {
            ToggleMessage(CodedOutputStream.CoroutineDebuggingKt(i));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ColorUtilsCompanion(long j) {
            IsEnabledMessageCompanion(CodedOutputStream.ColorUtilsCompanion(j));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(boolean z) {
            byte b = z ? (byte) 1 : (byte) 0;
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i = this.Messages_gKt;
            this.Messages_gKt = i - 1;
            bArr[i] = b;
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ColorUtils(int i, int i2) {
            ToggleMessage(WireFormat.ColorUtils(i, i2));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ToggleMessage(int i) {
            if ((i & (-128)) == 0) {
                byte[] bArr = this.IsEnabledMessageCompanion;
                int i2 = this.Messages_gKt;
                this.Messages_gKt = i2 - 1;
                bArr[i2] = (byte) i;
                return;
            }
            if ((i & (-16384)) == 0) {
                WakelockPlusApiCompanioncodec2(i);
                return;
            }
            if (((-2097152) & i) == 0) {
                ArtificialStackFrames(i);
            } else if (((-268435456) & i) == 0) {
                WakelockPlusApiCompanionExternalSyntheticLambda1(i);
            } else {
                WakelockPlusApiCompanion(i);
            }
        }

        private void WakelockPlusApiCompanioncodec2(int i) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i2 = this.Messages_gKt;
            bArr[i2] = (byte) (i >>> 7);
            this.Messages_gKt = i2 - 2;
            bArr[i2 - 1] = (byte) ((i & 127) | 128);
        }

        private void ArtificialStackFrames(int i) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i2 = this.Messages_gKt;
            bArr[i2] = (byte) (i >>> 14);
            bArr[i2 - 1] = (byte) (((i >>> 7) & 127) | 128);
            this.Messages_gKt = i2 - 3;
            bArr[i2 - 2] = (byte) ((i & 127) | 128);
        }

        private void WakelockPlusApiCompanionExternalSyntheticLambda1(int i) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i2 = this.Messages_gKt;
            bArr[i2] = (byte) (i >>> 21);
            bArr[i2 - 1] = (byte) (((i >>> 14) & 127) | 128);
            bArr[i2 - 2] = (byte) (((i >>> 7) & 127) | 128);
            this.Messages_gKt = i2 - 4;
            bArr[i2 - 3] = (byte) ((i & 127) | 128);
        }

        private void WakelockPlusApiCompanion(int i) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i2 = this.Messages_gKt;
            bArr[i2] = (byte) (i >>> 28);
            bArr[i2 - 1] = (byte) (((i >>> 21) & 127) | 128);
            bArr[i2 - 2] = (byte) (((i >>> 14) & 127) | 128);
            bArr[i2 - 3] = (byte) (((i >>> 7) & 127) | 128);
            this.Messages_gKt = i2 - 5;
            bArr[i2 - 4] = (byte) ((i & 127) | 128);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessageCompanion(long j) {
            switch (BinaryWriter.ColorUtils(j)) {
                case 1:
                    byte[] bArr = this.IsEnabledMessageCompanion;
                    int i = this.Messages_gKt;
                    this.Messages_gKt = i - 1;
                    bArr[i] = (byte) j;
                    break;
                case 2:
                    WakelockPlusApiCompanioncodec2(j);
                    break;
                case 3:
                    WakelockPlusApiCompanionExternalSyntheticLambda1(j);
                    break;
                case 4:
                    WakelockPlusApiCompanion(j);
                    break;
                case 5:
                    ToggleMessageCompanion(j);
                    break;
                case 6:
                    ToggleMessage(j);
                    break;
                case 7:
                    Messages_gKt(j);
                    break;
                case 8:
                    FlutterError(j);
                    break;
                case 9:
                    WakelockPlusApi(j);
                    break;
                case 10:
                    ArtificialStackFrames(j);
                    break;
            }
        }

        private void WakelockPlusApiCompanioncodec2(long j) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i = this.Messages_gKt;
            bArr[i] = (byte) (j >>> 7);
            this.Messages_gKt = i - 2;
            bArr[i - 1] = (byte) ((((int) j) & 127) | 128);
        }

        private void WakelockPlusApiCompanionExternalSyntheticLambda1(long j) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i = this.Messages_gKt;
            bArr[i] = (byte) (((int) j) >>> 14);
            bArr[i - 1] = (byte) (((j >>> 7) & 127) | 128);
            this.Messages_gKt = i - 3;
            bArr[i - 2] = (byte) ((j & 127) | 128);
        }

        private void WakelockPlusApiCompanion(long j) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i = this.Messages_gKt;
            bArr[i] = (byte) (j >>> 21);
            bArr[i - 1] = (byte) (((j >>> 14) & 127) | 128);
            bArr[i - 2] = (byte) (((j >>> 7) & 127) | 128);
            this.Messages_gKt = i - 4;
            bArr[i - 3] = (byte) ((j & 127) | 128);
        }

        private void ToggleMessageCompanion(long j) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i = this.Messages_gKt;
            bArr[i] = (byte) (j >>> 28);
            bArr[i - 1] = (byte) (((j >>> 21) & 127) | 128);
            bArr[i - 2] = (byte) (((j >>> 14) & 127) | 128);
            bArr[i - 3] = (byte) (((j >>> 7) & 127) | 128);
            this.Messages_gKt = i - 5;
            bArr[i - 4] = (byte) ((j & 127) | 128);
        }

        private void ToggleMessage(long j) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i = this.Messages_gKt;
            bArr[i] = (byte) (j >>> 35);
            bArr[i - 1] = (byte) (((j >>> 28) & 127) | 128);
            bArr[i - 2] = (byte) (((j >>> 21) & 127) | 128);
            bArr[i - 3] = (byte) (((j >>> 14) & 127) | 128);
            bArr[i - 4] = (byte) (((j >>> 7) & 127) | 128);
            this.Messages_gKt = i - 6;
            bArr[i - 5] = (byte) ((j & 127) | 128);
        }

        private void Messages_gKt(long j) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i = this.Messages_gKt;
            bArr[i] = (byte) (j >>> 42);
            bArr[i - 1] = (byte) (((j >>> 35) & 127) | 128);
            bArr[i - 2] = (byte) (((j >>> 28) & 127) | 128);
            bArr[i - 3] = (byte) (((j >>> 21) & 127) | 128);
            bArr[i - 4] = (byte) (((j >>> 14) & 127) | 128);
            bArr[i - 5] = (byte) (((j >>> 7) & 127) | 128);
            this.Messages_gKt = i - 7;
            bArr[i - 6] = (byte) ((j & 127) | 128);
        }

        private void FlutterError(long j) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i = this.Messages_gKt;
            bArr[i] = (byte) (j >>> 49);
            bArr[i - 1] = (byte) (((j >>> 42) & 127) | 128);
            bArr[i - 2] = (byte) (((j >>> 35) & 127) | 128);
            bArr[i - 3] = (byte) (((j >>> 28) & 127) | 128);
            bArr[i - 4] = (byte) (((j >>> 21) & 127) | 128);
            bArr[i - 5] = (byte) (((j >>> 14) & 127) | 128);
            bArr[i - 6] = (byte) (((j >>> 7) & 127) | 128);
            this.Messages_gKt = i - 8;
            bArr[i - 7] = (byte) ((j & 127) | 128);
        }

        private void WakelockPlusApi(long j) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i = this.Messages_gKt;
            bArr[i] = (byte) (j >>> 56);
            bArr[i - 1] = (byte) (((j >>> 49) & 127) | 128);
            bArr[i - 2] = (byte) (((j >>> 42) & 127) | 128);
            bArr[i - 3] = (byte) (((j >>> 35) & 127) | 128);
            bArr[i - 4] = (byte) (((j >>> 28) & 127) | 128);
            bArr[i - 5] = (byte) (((j >>> 21) & 127) | 128);
            bArr[i - 6] = (byte) (((j >>> 14) & 127) | 128);
            bArr[i - 7] = (byte) (((j >>> 7) & 127) | 128);
            this.Messages_gKt = i - 9;
            bArr[i - 8] = (byte) ((j & 127) | 128);
        }

        private void ArtificialStackFrames(long j) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i = this.Messages_gKt;
            bArr[i] = (byte) (j >>> 63);
            bArr[i - 1] = (byte) (((j >>> 56) & 127) | 128);
            bArr[i - 2] = (byte) (((j >>> 49) & 127) | 128);
            bArr[i - 3] = (byte) (((j >>> 42) & 127) | 128);
            bArr[i - 4] = (byte) (((j >>> 35) & 127) | 128);
            bArr[i - 5] = (byte) (((j >>> 28) & 127) | 128);
            bArr[i - 6] = (byte) (((j >>> 21) & 127) | 128);
            bArr[i - 7] = (byte) (((j >>> 14) & 127) | 128);
            bArr[i - 8] = (byte) (((j >>> 7) & 127) | 128);
            this.Messages_gKt = i - 10;
            bArr[i - 9] = (byte) ((j & 127) | 128);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ColorUtilsCompanion(int i) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i2 = this.Messages_gKt;
            bArr[i2] = (byte) ((i >> 24) & 255);
            bArr[i2 - 1] = (byte) ((i >> 16) & 255);
            bArr[i2 - 2] = (byte) ((i >> 8) & 255);
            this.Messages_gKt = i2 - 4;
            bArr[i2 - 3] = (byte) (i & 255);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(long j) {
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i = this.Messages_gKt;
            bArr[i] = (byte) (((int) (j >> 56)) & 255);
            bArr[i - 1] = (byte) (((int) (j >> 48)) & 255);
            bArr[i - 2] = (byte) (((int) (j >> 40)) & 255);
            bArr[i - 3] = (byte) (((int) (j >> 32)) & 255);
            bArr[i - 4] = (byte) (((int) (j >> 24)) & 255);
            bArr[i - 5] = (byte) (((int) (j >> 16)) & 255);
            bArr[i - 6] = (byte) (((int) (j >> 8)) & 255);
            this.Messages_gKt = i - 8;
            bArr[i - 7] = (byte) (((int) j) & 255);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(String str) {
            int i;
            int i2;
            int i3;
            char cCharAt;
            int length = str.length();
            if (this.Messages_gKt - this.ToggleMessageCompanion < length) {
                ColorUtilsCompanion(ColorUtils(length));
            }
            int length2 = str.length() - 1;
            this.Messages_gKt -= length2;
            while (length2 >= 0 && (cCharAt = str.charAt(length2)) < 128) {
                this.IsEnabledMessageCompanion[this.Messages_gKt + length2] = (byte) cCharAt;
                length2--;
            }
            if (length2 == -1) {
                this.Messages_gKt--;
                return;
            }
            this.Messages_gKt += length2;
            while (length2 >= 0) {
                char cCharAt2 = str.charAt(length2);
                if (cCharAt2 < 128 && (i3 = this.Messages_gKt) > this.ToggleMessageCompanion) {
                    byte[] bArr = this.IsEnabledMessageCompanion;
                    this.Messages_gKt = i3 - 1;
                    bArr[i3] = (byte) cCharAt2;
                } else if (cCharAt2 < 2048 && (i2 = this.Messages_gKt) > this.WakelockPlusApiCompanion) {
                    byte[] bArr2 = this.IsEnabledMessageCompanion;
                    bArr2[i2] = (byte) ((cCharAt2 & '?') | 128);
                    this.Messages_gKt = i2 - 2;
                    bArr2[i2 - 1] = (byte) ((cCharAt2 >>> 6) | 960);
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i = this.Messages_gKt) > this.WakelockPlusApiCompanion + 1) {
                    byte[] bArr3 = this.IsEnabledMessageCompanion;
                    bArr3[i] = (byte) ((cCharAt2 & '?') | 128);
                    bArr3[i - 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    this.Messages_gKt = i - 3;
                    bArr3[i - 2] = (byte) ((cCharAt2 >>> '\f') | 480);
                } else {
                    int i4 = this.Messages_gKt;
                    if (i4 > this.WakelockPlusApiCompanion + 2) {
                        if (length2 != 0) {
                            char cCharAt3 = str.charAt(length2 - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length2--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                byte[] bArr4 = this.IsEnabledMessageCompanion;
                                int i5 = this.Messages_gKt;
                                bArr4[i5] = (byte) ((codePoint & 63) | 128);
                                bArr4[i5 - 1] = (byte) (((codePoint >>> 6) & 63) | 128);
                                bArr4[i5 - 2] = (byte) (((codePoint >>> 12) & 63) | 128);
                                this.Messages_gKt = i5 - 4;
                                bArr4[i5 - 3] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length2 - 1, length2);
                    }
                    if (i4 - this.ToggleMessageCompanion < length2) {
                        ColorUtilsCompanion(ColorUtils(length2));
                    }
                    length2++;
                }
                length2--;
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtils(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (this.Messages_gKt - this.ToggleMessageCompanion < iRemaining) {
                this.IsEnabledMessage += iRemaining;
                this.ColorUtils.addFirst(AllocatedBuffer.IsEnabledMessage(byteBuffer));
                ColorUtilsCompanion(ColorUtilsCompanion());
            }
            int i = this.Messages_gKt - iRemaining;
            this.Messages_gKt = i;
            byteBuffer.get(this.IsEnabledMessageCompanion, i + 1, iRemaining);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(int i) {
            if (this.Messages_gKt - this.ToggleMessageCompanion < i) {
                ColorUtilsCompanion(ColorUtils(i));
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void IsEnabledMessage(byte[] bArr, int i, int i2) {
            if (this.Messages_gKt - this.ToggleMessageCompanion < i2) {
                ColorUtilsCompanion(ColorUtils(i2));
            }
            int i3 = this.Messages_gKt - i2;
            this.Messages_gKt = i3;
            System.arraycopy(bArr, i, this.IsEnabledMessageCompanion, i3 + 1, i2);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, boolean z) throws IOException {
            if (this.Messages_gKt - this.ToggleMessageCompanion < 6) {
                ColorUtilsCompanion(ColorUtils(6));
            }
            byte b = z ? (byte) 1 : (byte) 0;
            byte[] bArr = this.IsEnabledMessageCompanion;
            int i2 = this.Messages_gKt;
            this.Messages_gKt = i2 - 1;
            bArr[i2] = b;
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ToggleMessageCompanion(int i) {
            ToggleMessage(WireFormat.ColorUtils(i, 4));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, int i2) throws IOException {
            if (this.Messages_gKt - this.ToggleMessageCompanion < 9) {
                ColorUtilsCompanion(ColorUtils(9));
            }
            ColorUtilsCompanion(i2);
            ToggleMessage(WireFormat.ColorUtils(i, 5));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, long j) throws IOException {
            if (this.Messages_gKt - this.ToggleMessageCompanion < 13) {
                ColorUtilsCompanion(ColorUtils(13));
            }
            IsEnabledMessage(j);
            ToggleMessage(WireFormat.ColorUtils(i, 1));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, Object obj, Schema schema) throws IOException {
            ToggleMessage(WireFormat.ColorUtils(i, 4));
            schema.IsEnabledMessage(obj, this);
            ToggleMessage(WireFormat.ColorUtils(i, 3));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void IsEnabledMessageCompanion(int i, int i2) throws IOException {
            if (this.Messages_gKt - this.ToggleMessageCompanion < 15) {
                ColorUtilsCompanion(ColorUtils(15));
            }
            if (i2 >= 0) {
                ToggleMessage(i2);
            } else {
                IsEnabledMessageCompanion(i2);
            }
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtilsCompanion(byte[] bArr, int i, int i2) {
            int i3 = this.Messages_gKt;
            if (i3 - this.ToggleMessageCompanion < i2) {
                this.IsEnabledMessage += i2;
                this.ColorUtils.addFirst(AllocatedBuffer.ColorUtils(bArr, i, i2));
                ColorUtilsCompanion(ColorUtilsCompanion());
            } else {
                int i4 = i3 - i2;
                this.Messages_gKt = i4;
                System.arraycopy(bArr, i, this.IsEnabledMessageCompanion, i4 + 1, i2);
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, Object obj) throws IOException {
            int i2 = this.IsEnabledMessage + (this.WakelockPlusApi - this.Messages_gKt);
            Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(obj.getClass()).IsEnabledMessage(obj, this);
            int i3 = this.IsEnabledMessage;
            int i4 = this.WakelockPlusApi;
            int i5 = this.Messages_gKt;
            int i6 = i3 + (i4 - i5);
            if (i5 - this.ToggleMessageCompanion < 10) {
                ColorUtilsCompanion(ColorUtils(10));
            }
            ToggleMessage(i6 - i2);
            ToggleMessage(WireFormat.ColorUtils(i, 2));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, Object obj, Schema schema) throws IOException {
            int i2 = this.IsEnabledMessage + (this.WakelockPlusApi - this.Messages_gKt);
            schema.IsEnabledMessage(obj, this);
            int i3 = this.IsEnabledMessage;
            int i4 = this.WakelockPlusApi;
            int i5 = this.Messages_gKt;
            int i6 = i3 + (i4 - i5);
            if (i5 - this.ToggleMessageCompanion < 10) {
                ColorUtilsCompanion(ColorUtils(10));
            }
            ToggleMessage(i6 - i2);
            ToggleMessage(WireFormat.ColorUtils(i, 2));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ToggleMessage(int i, int i2) throws IOException {
            if (this.Messages_gKt - this.ToggleMessageCompanion < 10) {
                ColorUtilsCompanion(ColorUtils(10));
            }
            ToggleMessage(CodedOutputStream.CoroutineDebuggingKt(i2));
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, long j) throws IOException {
            if (this.Messages_gKt - this.ToggleMessageCompanion < 15) {
                ColorUtilsCompanion(ColorUtils(15));
            }
            IsEnabledMessageCompanion(CodedOutputStream.ColorUtilsCompanion(j));
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void WakelockPlusApi(int i, int i2) throws IOException {
            if (this.Messages_gKt - this.ToggleMessageCompanion < 10) {
                ColorUtilsCompanion(ColorUtils(10));
            }
            ToggleMessage(i2);
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void IsEnabledMessageCompanion(int i, long j) throws IOException {
            if (this.Messages_gKt - this.ToggleMessageCompanion < 15) {
                ColorUtilsCompanion(ColorUtils(15));
            }
            IsEnabledMessageCompanion(j);
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, String str) throws IOException {
            int i2 = this.IsEnabledMessage + (this.WakelockPlusApi - this.Messages_gKt);
            IsEnabledMessage(str);
            int i3 = this.IsEnabledMessage;
            int i4 = this.WakelockPlusApi;
            int i5 = this.Messages_gKt;
            int i6 = i3 + (i4 - i5);
            if (i5 - this.ToggleMessageCompanion < 10) {
                ColorUtilsCompanion(ColorUtils(10));
            }
            ToggleMessage(i6 - i2);
            ToggleMessage(WireFormat.ColorUtils(i, 2));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void WakelockPlusApi(int i) {
            ToggleMessage(WireFormat.ColorUtils(i, 3));
        }
    }

    static final class UnsafeHeapWriter extends BinaryWriter {
        private long ColorUtilsCompanion;
        private byte[] FlutterError;
        private AllocatedBuffer IsEnabledMessageCompanion;
        private long Messages_gKt;
        private long ToggleMessage;
        private long ToggleMessageCompanion;
        private long WakelockPlusApiCompanion;

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage() {
            if (this.IsEnabledMessageCompanion != null) {
                this.IsEnabledMessage += (int) (this.ToggleMessageCompanion - this.ToggleMessage);
                AllocatedBuffer allocatedBuffer = this.IsEnabledMessageCompanion;
                allocatedBuffer.ColorUtilsCompanion((((int) this.ToggleMessage) - allocatedBuffer.FlutterError()) + 1);
                this.IsEnabledMessageCompanion = null;
                this.ToggleMessage = 0L;
                this.ToggleMessageCompanion = 0L;
            }
        }

        private void FlutterError(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.ColorUtilsCompanion()) {
                throw new RuntimeException("Allocator returned non-heap buffer");
            }
            IsEnabledMessage();
            this.ColorUtils.addFirst(allocatedBuffer);
            this.IsEnabledMessageCompanion = allocatedBuffer;
            this.FlutterError = allocatedBuffer.IsEnabledMessage();
            int iFlutterError = allocatedBuffer.FlutterError();
            this.ColorUtilsCompanion = allocatedBuffer.ColorUtils() + iFlutterError;
            long jWakelockPlusApi = iFlutterError + allocatedBuffer.WakelockPlusApi();
            this.WakelockPlusApiCompanion = jWakelockPlusApi;
            this.Messages_gKt = jWakelockPlusApi - 1;
            long j = this.ColorUtilsCompanion - 1;
            this.ToggleMessageCompanion = j;
            this.ToggleMessage = j;
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        public final int FlutterError() {
            return this.IsEnabledMessage + ((int) (this.ToggleMessageCompanion - this.ToggleMessage));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, ByteString byteString) {
            try {
                byteString.IsEnabledMessage(this);
                if (((int) (this.ToggleMessage - this.Messages_gKt)) < 10) {
                    FlutterError(ColorUtils(10));
                }
                ToggleMessage(byteString.Messages_gKt());
                ToggleMessage(WireFormat.ColorUtils(i, 2));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void FlutterError(int i) {
            if (i >= 0) {
                ToggleMessage(i);
            } else {
                IsEnabledMessageCompanion(i);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void Messages_gKt(int i) {
            ToggleMessage(CodedOutputStream.CoroutineDebuggingKt(i));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ColorUtilsCompanion(long j) {
            IsEnabledMessageCompanion(CodedOutputStream.ColorUtilsCompanion(j));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(boolean z) {
            byte b = z ? (byte) 1 : (byte) 0;
            byte[] bArr = this.FlutterError;
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j, b);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ColorUtils(int i, int i2) {
            ToggleMessage(WireFormat.ColorUtils(i, i2));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ToggleMessage(int i) {
            if ((i & (-128)) == 0) {
                byte[] bArr = this.FlutterError;
                long j = this.ToggleMessage;
                this.ToggleMessage = j - 1;
                UnsafeUtil.IsEnabledMessageCompanion(bArr, j, (byte) i);
                return;
            }
            if ((i & (-16384)) == 0) {
                WakelockPlusApiCompanionExternalSyntheticLambda0(i);
                return;
            }
            if (((-2097152) & i) == 0) {
                WakelockPlusApiCompanionExternalSyntheticLambda1(i);
            } else if (((-268435456) & i) == 0) {
                ArtificialStackFrames(i);
            } else {
                WakelockPlusApiCompanion(i);
            }
        }

        private void WakelockPlusApiCompanionExternalSyntheticLambda0(int i) {
            byte[] bArr = this.FlutterError;
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j, (byte) (i >>> 7));
            byte[] bArr2 = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j2, (byte) ((i & 127) | 128));
        }

        private void WakelockPlusApiCompanionExternalSyntheticLambda1(int i) {
            byte[] bArr = this.FlutterError;
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j, (byte) (i >>> 14));
            byte[] bArr2 = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j2, (byte) (((i >>> 7) & 127) | 128));
            byte[] bArr3 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr3, j3, (byte) ((i & 127) | 128));
        }

        private void ArtificialStackFrames(int i) {
            byte[] bArr = this.FlutterError;
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j, (byte) (i >>> 21));
            byte[] bArr2 = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j2, (byte) (((i >>> 14) & 127) | 128));
            byte[] bArr3 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr3, j3, (byte) (((i >>> 7) & 127) | 128));
            byte[] bArr4 = this.FlutterError;
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr4, j4, (byte) ((i & 127) | 128));
        }

        private void WakelockPlusApiCompanion(int i) {
            byte[] bArr = this.FlutterError;
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j, (byte) (i >>> 28));
            byte[] bArr2 = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j2, (byte) (((i >>> 21) & 127) | 128));
            byte[] bArr3 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr3, j3, (byte) (((i >>> 14) & 127) | 128));
            byte[] bArr4 = this.FlutterError;
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr4, j4, (byte) (((i >>> 7) & 127) | 128));
            byte[] bArr5 = this.FlutterError;
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr5, j5, (byte) ((i & 127) | 128));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessageCompanion(long j) {
            switch (BinaryWriter.ColorUtils(j)) {
                case 1:
                    Messages_gKt(j);
                    break;
                case 2:
                    WakelockPlusApiCompanionExternalSyntheticLambda1(j);
                    break;
                case 3:
                    ArtificialStackFrames(j);
                    break;
                case 4:
                    ToggleMessage(j);
                    break;
                case 5:
                    WakelockPlusApi(j);
                    break;
                case 6:
                    WakelockPlusApiCompanioncodec2(j);
                    break;
                case 7:
                    ToggleMessageCompanion(j);
                    break;
                case 8:
                    FlutterError(j);
                    break;
                case 9:
                    WakelockPlusApiCompanion(j);
                    break;
                case 10:
                    WakelockPlusApiCodec(j);
                    break;
            }
        }

        private void Messages_gKt(long j) {
            byte[] bArr = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) j);
        }

        private void WakelockPlusApiCompanionExternalSyntheticLambda1(long j) {
            byte[] bArr = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) (j >>> 7));
            byte[] bArr2 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j3, (byte) ((((int) j) & 127) | 128));
        }

        private void ArtificialStackFrames(long j) {
            byte[] bArr = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) (((int) j) >>> 14));
            byte[] bArr2 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j3, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr3 = this.FlutterError;
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr3, j4, (byte) ((j & 127) | 128));
        }

        private void ToggleMessage(long j) {
            byte[] bArr = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) (j >>> 21));
            byte[] bArr2 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j3, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr3 = this.FlutterError;
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr3, j4, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr4 = this.FlutterError;
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr4, j5, (byte) ((j & 127) | 128));
        }

        private void WakelockPlusApi(long j) {
            byte[] bArr = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) (j >>> 28));
            byte[] bArr2 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j3, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr3 = this.FlutterError;
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr3, j4, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr4 = this.FlutterError;
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr4, j5, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr5 = this.FlutterError;
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr5, j6, (byte) ((j & 127) | 128));
        }

        private void WakelockPlusApiCompanioncodec2(long j) {
            byte[] bArr = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) (j >>> 35));
            byte[] bArr2 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j3, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr3 = this.FlutterError;
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr3, j4, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr4 = this.FlutterError;
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr4, j5, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr5 = this.FlutterError;
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr5, j6, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr6 = this.FlutterError;
            long j7 = this.ToggleMessage;
            this.ToggleMessage = j7 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr6, j7, (byte) ((j & 127) | 128));
        }

        private void ToggleMessageCompanion(long j) {
            byte[] bArr = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) (j >>> 42));
            byte[] bArr2 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j3, (byte) (((j >>> 35) & 127) | 128));
            byte[] bArr3 = this.FlutterError;
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr3, j4, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr4 = this.FlutterError;
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr4, j5, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr5 = this.FlutterError;
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr5, j6, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr6 = this.FlutterError;
            long j7 = this.ToggleMessage;
            this.ToggleMessage = j7 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr6, j7, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr7 = this.FlutterError;
            long j8 = this.ToggleMessage;
            this.ToggleMessage = j8 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr7, j8, (byte) ((j & 127) | 128));
        }

        private void FlutterError(long j) {
            byte[] bArr = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) (j >>> 49));
            byte[] bArr2 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j3, (byte) (((j >>> 42) & 127) | 128));
            byte[] bArr3 = this.FlutterError;
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr3, j4, (byte) (((j >>> 35) & 127) | 128));
            byte[] bArr4 = this.FlutterError;
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr4, j5, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr5 = this.FlutterError;
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr5, j6, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr6 = this.FlutterError;
            long j7 = this.ToggleMessage;
            this.ToggleMessage = j7 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr6, j7, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr7 = this.FlutterError;
            long j8 = this.ToggleMessage;
            this.ToggleMessage = j8 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr7, j8, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr8 = this.FlutterError;
            long j9 = this.ToggleMessage;
            this.ToggleMessage = j9 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr8, j9, (byte) ((j & 127) | 128));
        }

        private void WakelockPlusApiCompanion(long j) {
            byte[] bArr = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) (j >>> 56));
            byte[] bArr2 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j3, (byte) (((j >>> 49) & 127) | 128));
            byte[] bArr3 = this.FlutterError;
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr3, j4, (byte) (((j >>> 42) & 127) | 128));
            byte[] bArr4 = this.FlutterError;
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr4, j5, (byte) (((j >>> 35) & 127) | 128));
            byte[] bArr5 = this.FlutterError;
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr5, j6, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr6 = this.FlutterError;
            long j7 = this.ToggleMessage;
            this.ToggleMessage = j7 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr6, j7, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr7 = this.FlutterError;
            long j8 = this.ToggleMessage;
            this.ToggleMessage = j8 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr7, j8, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr8 = this.FlutterError;
            long j9 = this.ToggleMessage;
            this.ToggleMessage = j9 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr8, j9, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr9 = this.FlutterError;
            long j10 = this.ToggleMessage;
            this.ToggleMessage = j10 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr9, j10, (byte) ((j & 127) | 128));
        }

        private void WakelockPlusApiCodec(long j) {
            byte[] bArr = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) (j >>> 63));
            byte[] bArr2 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j3, (byte) (((j >>> 56) & 127) | 128));
            byte[] bArr3 = this.FlutterError;
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr3, j4, (byte) (((j >>> 49) & 127) | 128));
            byte[] bArr4 = this.FlutterError;
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr4, j5, (byte) (((j >>> 42) & 127) | 128));
            byte[] bArr5 = this.FlutterError;
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr5, j6, (byte) (((j >>> 35) & 127) | 128));
            byte[] bArr6 = this.FlutterError;
            long j7 = this.ToggleMessage;
            this.ToggleMessage = j7 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr6, j7, (byte) (((j >>> 28) & 127) | 128));
            byte[] bArr7 = this.FlutterError;
            long j8 = this.ToggleMessage;
            this.ToggleMessage = j8 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr7, j8, (byte) (((j >>> 21) & 127) | 128));
            byte[] bArr8 = this.FlutterError;
            long j9 = this.ToggleMessage;
            this.ToggleMessage = j9 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr8, j9, (byte) (((j >>> 14) & 127) | 128));
            byte[] bArr9 = this.FlutterError;
            long j10 = this.ToggleMessage;
            this.ToggleMessage = j10 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr9, j10, (byte) (((j >>> 7) & 127) | 128));
            byte[] bArr10 = this.FlutterError;
            long j11 = this.ToggleMessage;
            this.ToggleMessage = j11 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr10, j11, (byte) ((j & 127) | 128));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ColorUtilsCompanion(int i) {
            byte[] bArr = this.FlutterError;
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j, (byte) ((i >> 24) & 255));
            byte[] bArr2 = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j2, (byte) ((i >> 16) & 255));
            byte[] bArr3 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr3, j3, (byte) ((i >> 8) & 255));
            byte[] bArr4 = this.FlutterError;
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr4, j4, (byte) (i & 255));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(long j) {
            byte[] bArr = this.FlutterError;
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j2, (byte) (((int) (j >> 56)) & 255));
            byte[] bArr2 = this.FlutterError;
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr2, j3, (byte) (((int) (j >> 48)) & 255));
            byte[] bArr3 = this.FlutterError;
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr3, j4, (byte) (((int) (j >> 40)) & 255));
            byte[] bArr4 = this.FlutterError;
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr4, j5, (byte) (((int) (j >> 32)) & 255));
            byte[] bArr5 = this.FlutterError;
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr5, j6, (byte) (((int) (j >> 24)) & 255));
            byte[] bArr6 = this.FlutterError;
            long j7 = this.ToggleMessage;
            this.ToggleMessage = j7 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr6, j7, (byte) (((int) (j >> 16)) & 255));
            byte[] bArr7 = this.FlutterError;
            long j8 = this.ToggleMessage;
            this.ToggleMessage = j8 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr7, j8, (byte) (((int) (j >> 8)) & 255));
            byte[] bArr8 = this.FlutterError;
            long j9 = this.ToggleMessage;
            this.ToggleMessage = j9 - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr8, j9, (byte) (((int) j) & 255));
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void IsEnabledMessage(java.lang.String r13) {
            /*
                Method dump skipped, instruction units count: 318
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.BinaryWriter.UnsafeHeapWriter.IsEnabledMessage(java.lang.String):void");
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void IsEnabledMessage(byte[] bArr, int i, int i2) {
            if (i < 0 || i + i2 > bArr.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            if (((int) (this.ToggleMessage - this.Messages_gKt)) < i2) {
                FlutterError(ColorUtils(i2));
            }
            long j = this.ToggleMessage - ((long) i2);
            this.ToggleMessage = j;
            System.arraycopy(bArr, i, this.FlutterError, ((int) j) + 1, i2);
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtilsCompanion(byte[] bArr, int i, int i2) {
            if (i < 0 || i + i2 > bArr.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
            }
            long j = this.ToggleMessage;
            if (((int) (j - this.Messages_gKt)) < i2) {
                this.IsEnabledMessage += i2;
                this.ColorUtils.addFirst(AllocatedBuffer.ColorUtils(bArr, i, i2));
                FlutterError(ColorUtilsCompanion());
            } else {
                long j2 = j - ((long) i2);
                this.ToggleMessage = j2;
                System.arraycopy(bArr, i, this.FlutterError, ((int) j2) + 1, i2);
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtils(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (((int) (this.ToggleMessage - this.Messages_gKt)) < iRemaining) {
                this.IsEnabledMessage += iRemaining;
                this.ColorUtils.addFirst(AllocatedBuffer.IsEnabledMessage(byteBuffer));
                FlutterError(ColorUtilsCompanion());
            }
            long j = this.ToggleMessage - ((long) iRemaining);
            this.ToggleMessage = j;
            byteBuffer.get(this.FlutterError, ((int) j) + 1, iRemaining);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(int i) {
            if (((int) (this.ToggleMessage - this.Messages_gKt)) < i) {
                FlutterError(ColorUtils(i));
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, boolean z) {
            if (((int) (this.ToggleMessage - this.Messages_gKt)) < 6) {
                FlutterError(ColorUtils(6));
            }
            byte b = z ? (byte) 1 : (byte) 0;
            byte[] bArr = this.FlutterError;
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.IsEnabledMessageCompanion(bArr, j, b);
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ToggleMessageCompanion(int i) {
            ToggleMessage(WireFormat.ColorUtils(i, 4));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, int i2) {
            if (((int) (this.ToggleMessage - this.Messages_gKt)) < 9) {
                FlutterError(ColorUtils(9));
            }
            ColorUtilsCompanion(i2);
            ToggleMessage(WireFormat.ColorUtils(i, 5));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, long j) {
            if (((int) (this.ToggleMessage - this.Messages_gKt)) < 13) {
                FlutterError(ColorUtils(13));
            }
            IsEnabledMessage(j);
            ToggleMessage(WireFormat.ColorUtils(i, 1));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, Object obj, Schema schema) throws IOException {
            ToggleMessage(WireFormat.ColorUtils(i, 4));
            schema.IsEnabledMessage(obj, this);
            ToggleMessage(WireFormat.ColorUtils(i, 3));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void IsEnabledMessageCompanion(int i, int i2) {
            if (((int) (this.ToggleMessage - this.Messages_gKt)) < 15) {
                FlutterError(ColorUtils(15));
            }
            if (i2 >= 0) {
                ToggleMessage(i2);
            } else {
                IsEnabledMessageCompanion(i2);
            }
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, Object obj) throws IOException {
            int i2 = this.IsEnabledMessage + ((int) (this.ToggleMessageCompanion - this.ToggleMessage));
            Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(obj.getClass()).IsEnabledMessage(obj, this);
            int i3 = this.IsEnabledMessage;
            long j = this.ToggleMessageCompanion;
            long j2 = this.ToggleMessage;
            int i4 = i3 + ((int) (j - j2));
            if (((int) (j2 - this.Messages_gKt)) < 10) {
                FlutterError(ColorUtils(10));
            }
            ToggleMessage(i4 - i2);
            ToggleMessage(WireFormat.ColorUtils(i, 2));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ToggleMessage(int i, int i2) {
            if (((int) (this.ToggleMessage - this.Messages_gKt)) < 10) {
                FlutterError(ColorUtils(10));
            }
            ToggleMessage(CodedOutputStream.CoroutineDebuggingKt(i2));
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, long j) {
            if (((int) (this.ToggleMessage - this.Messages_gKt)) < 15) {
                FlutterError(ColorUtils(15));
            }
            IsEnabledMessageCompanion(CodedOutputStream.ColorUtilsCompanion(j));
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void WakelockPlusApi(int i, int i2) {
            if (((int) (this.ToggleMessage - this.Messages_gKt)) < 10) {
                FlutterError(ColorUtils(10));
            }
            ToggleMessage(i2);
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void IsEnabledMessageCompanion(int i, long j) {
            if (((int) (this.ToggleMessage - this.Messages_gKt)) < 15) {
                FlutterError(ColorUtils(15));
            }
            IsEnabledMessageCompanion(j);
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, Object obj, Schema schema) throws IOException {
            int i2 = this.IsEnabledMessage + ((int) (this.ToggleMessageCompanion - this.ToggleMessage));
            schema.IsEnabledMessage(obj, this);
            int i3 = this.IsEnabledMessage;
            long j = this.ToggleMessageCompanion;
            long j2 = this.ToggleMessage;
            int i4 = i3 + ((int) (j - j2));
            if (((int) (j2 - this.Messages_gKt)) < 10) {
                FlutterError(ColorUtils(10));
            }
            ToggleMessage(i4 - i2);
            ToggleMessage(WireFormat.ColorUtils(i, 2));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, String str) {
            int i2 = this.IsEnabledMessage + ((int) (this.ToggleMessageCompanion - this.ToggleMessage));
            IsEnabledMessage(str);
            int i3 = this.IsEnabledMessage;
            long j = this.ToggleMessageCompanion;
            long j2 = this.ToggleMessage;
            int i4 = i3 + ((int) (j - j2));
            if (((int) (j2 - this.Messages_gKt)) < 10) {
                FlutterError(ColorUtils(10));
            }
            ToggleMessage(i4 - i2);
            ToggleMessage(WireFormat.ColorUtils(i, 2));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void WakelockPlusApi(int i) {
            ToggleMessage(WireFormat.ColorUtils(i, 3));
        }
    }

    static final class SafeDirectWriter extends BinaryWriter {
        private int ColorUtilsCompanion;
        private int FlutterError;
        private ByteBuffer IsEnabledMessageCompanion;

        private void IsEnabledMessageCompanion(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.IsEnabledMessageCompanion()) {
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            }
            ByteBuffer byteBufferToggleMessageCompanion = allocatedBuffer.ToggleMessageCompanion();
            if (!byteBufferToggleMessageCompanion.isDirect()) {
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            IsEnabledMessage();
            this.ColorUtils.addFirst(allocatedBuffer);
            this.IsEnabledMessageCompanion = byteBufferToggleMessageCompanion;
            byteBufferToggleMessageCompanion.limit(byteBufferToggleMessageCompanion.capacity());
            this.IsEnabledMessageCompanion.position(0);
            this.IsEnabledMessageCompanion.order(ByteOrder.LITTLE_ENDIAN);
            int iLimit = this.IsEnabledMessageCompanion.limit() - 1;
            this.ColorUtilsCompanion = iLimit;
            this.FlutterError = iLimit;
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        public final int FlutterError() {
            return this.IsEnabledMessage + (this.ColorUtilsCompanion - this.FlutterError);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage() {
            if (this.IsEnabledMessageCompanion != null) {
                this.IsEnabledMessage += this.ColorUtilsCompanion - this.FlutterError;
                this.IsEnabledMessageCompanion.position(this.FlutterError + 1);
                this.IsEnabledMessageCompanion = null;
                this.FlutterError = 0;
                this.ColorUtilsCompanion = 0;
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, ByteString byteString) {
            try {
                byteString.IsEnabledMessage(this);
                if (this.FlutterError + 1 < 10) {
                    IsEnabledMessageCompanion(IsEnabledMessageCompanion(10));
                }
                ToggleMessage(byteString.Messages_gKt());
                ToggleMessage(WireFormat.ColorUtils(i, 2));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void FlutterError(int i) {
            if (i >= 0) {
                ToggleMessage(i);
            } else {
                IsEnabledMessageCompanion(i);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void Messages_gKt(int i) {
            ToggleMessage(CodedOutputStream.CoroutineDebuggingKt(i));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ColorUtilsCompanion(long j) {
            IsEnabledMessageCompanion(CodedOutputStream.ColorUtilsCompanion(j));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(boolean z) {
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = this.IsEnabledMessageCompanion;
            int i = this.FlutterError;
            this.FlutterError = i - 1;
            byteBuffer.put(i, b);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ColorUtils(int i, int i2) {
            ToggleMessage(WireFormat.ColorUtils(i, i2));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ToggleMessage(int i) {
            if ((i & (-128)) == 0) {
                ByteBuffer byteBuffer = this.IsEnabledMessageCompanion;
                int i2 = this.FlutterError;
                this.FlutterError = i2 - 1;
                byteBuffer.put(i2, (byte) i);
                return;
            }
            if ((i & (-16384)) == 0) {
                WakelockPlusApiCompanioncodec2(i);
                return;
            }
            if (((-2097152) & i) == 0) {
                WakelockPlusApiCompanionExternalSyntheticLambda1(i);
            } else if (((-268435456) & i) == 0) {
                WakelockPlusApiCompanionExternalSyntheticLambda0(i);
            } else {
                WakelockPlusApiCompanion(i);
            }
        }

        private void WakelockPlusApiCompanioncodec2(int i) {
            int i2 = this.FlutterError;
            this.FlutterError = i2 - 2;
            this.IsEnabledMessageCompanion.putShort(i2 - 1, (short) (((i & 16256) << 1) | (i & 127) | 128));
        }

        private void WakelockPlusApiCompanionExternalSyntheticLambda1(int i) {
            int i2 = this.FlutterError - 3;
            this.FlutterError = i2;
            this.IsEnabledMessageCompanion.putInt(i2, (((i & 16256) | 16384) << 9) | ((2080768 & i) << 10) | (((i & 127) | 128) << 8));
        }

        private void WakelockPlusApiCompanionExternalSyntheticLambda0(int i) {
            int i2 = this.FlutterError;
            this.FlutterError = i2 - 4;
            this.IsEnabledMessageCompanion.putInt(i2 - 3, (((i & 16256) | 16384) << 1) | ((266338304 & i) << 3) | (((2080768 & i) | 2097152) << 2) | (i & 127) | 128);
        }

        private void WakelockPlusApiCompanion(int i) {
            ByteBuffer byteBuffer = this.IsEnabledMessageCompanion;
            int i2 = this.FlutterError;
            this.FlutterError = i2 - 1;
            byteBuffer.put(i2, (byte) (i >>> 28));
            int i3 = this.FlutterError;
            this.FlutterError = i3 - 4;
            this.IsEnabledMessageCompanion.putInt(i3 - 3, ((((i >>> 7) & 127) | 128) << 8) | ((((i >>> 21) & 127) | 128) << 24) | ((((i >>> 14) & 127) | 128) << 16) | (i & 127) | 128);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessageCompanion(long j) {
            switch (BinaryWriter.ColorUtils(j)) {
                case 1:
                    Messages_gKt(j);
                    break;
                case 2:
                    WakelockPlusApiCompanioncodec2((int) j);
                    break;
                case 3:
                    WakelockPlusApiCompanionExternalSyntheticLambda1((int) j);
                    break;
                case 4:
                    WakelockPlusApiCompanionExternalSyntheticLambda0((int) j);
                    break;
                case 5:
                    ToggleMessage(j);
                    break;
                case 6:
                    WakelockPlusApiCompanionExternalSyntheticLambda0(j);
                    break;
                case 7:
                    WakelockPlusApi(j);
                    break;
                case 8:
                    FlutterError(j);
                    break;
                case 9:
                    ToggleMessageCompanion(j);
                    break;
                case 10:
                    ArtificialStackFrames(j);
                    break;
            }
        }

        private void Messages_gKt(long j) {
            ByteBuffer byteBuffer = this.IsEnabledMessageCompanion;
            int i = this.FlutterError;
            this.FlutterError = i - 1;
            byteBuffer.put(i, (byte) j);
        }

        private void ToggleMessage(long j) {
            int i = this.FlutterError;
            this.FlutterError = i - 5;
            this.IsEnabledMessageCompanion.putLong(i - 7, (((j & 16256) | PlaybackStateCompat.ACTION_PREPARE) << 25) | ((34091302912L & j) << 28) | (((266338304 & j) | 268435456) << 27) | (((2080768 & j) | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) << 26) | (((127 & j) | 128) << 24));
        }

        private void WakelockPlusApiCompanionExternalSyntheticLambda0(long j) {
            int i = this.FlutterError;
            this.FlutterError = i - 6;
            this.IsEnabledMessageCompanion.putLong(i - 7, (((j & 16256) | PlaybackStateCompat.ACTION_PREPARE) << 17) | ((4363686772736L & j) << 21) | (((34091302912L & j) | 34359738368L) << 20) | (((266338304 & j) | 268435456) << 19) | (((2080768 & j) | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) << 18) | (((127 & j) | 128) << 16));
        }

        private void WakelockPlusApi(long j) {
            int i = this.FlutterError - 7;
            this.FlutterError = i;
            this.IsEnabledMessageCompanion.putLong(i, (((j & 16256) | PlaybackStateCompat.ACTION_PREPARE) << 9) | ((558551906910208L & j) << 14) | (((4363686772736L & j) | 4398046511104L) << 13) | (((34091302912L & j) | 34359738368L) << 12) | (((266338304 & j) | 268435456) << 11) | (((2080768 & j) | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) << 10) | (((127 & j) | 128) << 8));
        }

        private void FlutterError(long j) {
            int i = this.FlutterError;
            this.FlutterError = i - 8;
            this.IsEnabledMessageCompanion.putLong(i - 7, (((j & 16256) | PlaybackStateCompat.ACTION_PREPARE) << 1) | ((71494644084506624L & j) << 7) | (((558551906910208L & j) | 562949953421312L) << 6) | (((4363686772736L & j) | 4398046511104L) << 5) | (((34091302912L & j) | 34359738368L) << 4) | (((266338304 & j) | 268435456) << 3) | (((2080768 & j) | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) << 2) | (127 & j) | 128);
        }

        private void WakelockPlusApiCompanion(long j) {
            int i = this.FlutterError;
            this.FlutterError = i - 8;
            this.IsEnabledMessageCompanion.putLong(i - 7, (((j & 16256) | PlaybackStateCompat.ACTION_PREPARE) << 1) | (((71494644084506624L & j) | 72057594037927936L) << 7) | (((558551906910208L & j) | 562949953421312L) << 6) | (((4363686772736L & j) | 4398046511104L) << 5) | (((34091302912L & j) | 34359738368L) << 4) | (((266338304 & j) | 268435456) << 3) | (((2080768 & j) | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) << 2) | (127 & j) | 128);
        }

        private void ToggleMessageCompanion(long j) {
            ByteBuffer byteBuffer = this.IsEnabledMessageCompanion;
            int i = this.FlutterError;
            this.FlutterError = i - 1;
            byteBuffer.put(i, (byte) (j >>> 56));
            WakelockPlusApiCompanion(j & 72057594037927935L);
        }

        private void ArtificialStackFrames(long j) {
            ByteBuffer byteBuffer = this.IsEnabledMessageCompanion;
            int i = this.FlutterError;
            this.FlutterError = i - 1;
            byteBuffer.put(i, (byte) (j >>> 63));
            ByteBuffer byteBuffer2 = this.IsEnabledMessageCompanion;
            int i2 = this.FlutterError;
            this.FlutterError = i2 - 1;
            byteBuffer2.put(i2, (byte) (((j >>> 56) & 127) | 128));
            WakelockPlusApiCompanion(j & 72057594037927935L);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ColorUtilsCompanion(int i) {
            int i2 = this.FlutterError;
            this.FlutterError = i2 - 4;
            this.IsEnabledMessageCompanion.putInt(i2 - 3, i);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(long j) {
            int i = this.FlutterError;
            this.FlutterError = i - 8;
            this.IsEnabledMessageCompanion.putLong(i - 7, j);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(String str) {
            int i;
            int i2;
            int i3;
            char cCharAt;
            int length = str.length();
            if (this.FlutterError + 1 < length) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(length));
            }
            int length2 = str.length() - 1;
            this.FlutterError -= length2;
            while (length2 >= 0 && (cCharAt = str.charAt(length2)) < 128) {
                this.IsEnabledMessageCompanion.put(this.FlutterError + length2, (byte) cCharAt);
                length2--;
            }
            if (length2 == -1) {
                this.FlutterError--;
                return;
            }
            this.FlutterError += length2;
            while (length2 >= 0) {
                char cCharAt2 = str.charAt(length2);
                if (cCharAt2 < 128 && (i3 = this.FlutterError) >= 0) {
                    ByteBuffer byteBuffer = this.IsEnabledMessageCompanion;
                    this.FlutterError = i3 - 1;
                    byteBuffer.put(i3, (byte) cCharAt2);
                } else if (cCharAt2 < 2048 && (i2 = this.FlutterError) > 0) {
                    ByteBuffer byteBuffer2 = this.IsEnabledMessageCompanion;
                    this.FlutterError = i2 - 1;
                    byteBuffer2.put(i2, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer3 = this.IsEnabledMessageCompanion;
                    int i4 = this.FlutterError;
                    this.FlutterError = i4 - 1;
                    byteBuffer3.put(i4, (byte) ((cCharAt2 >>> 6) | 960));
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i = this.FlutterError) > 1) {
                    ByteBuffer byteBuffer4 = this.IsEnabledMessageCompanion;
                    this.FlutterError = i - 1;
                    byteBuffer4.put(i, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer5 = this.IsEnabledMessageCompanion;
                    int i5 = this.FlutterError;
                    this.FlutterError = i5 - 1;
                    byteBuffer5.put(i5, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    ByteBuffer byteBuffer6 = this.IsEnabledMessageCompanion;
                    int i6 = this.FlutterError;
                    this.FlutterError = i6 - 1;
                    byteBuffer6.put(i6, (byte) ((cCharAt2 >>> '\f') | 480));
                } else {
                    int i7 = this.FlutterError;
                    if (i7 > 2) {
                        if (length2 != 0) {
                            char cCharAt3 = str.charAt(length2 - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length2--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                ByteBuffer byteBuffer7 = this.IsEnabledMessageCompanion;
                                int i8 = this.FlutterError;
                                this.FlutterError = i8 - 1;
                                byteBuffer7.put(i8, (byte) ((codePoint & 63) | 128));
                                ByteBuffer byteBuffer8 = this.IsEnabledMessageCompanion;
                                int i9 = this.FlutterError;
                                this.FlutterError = i9 - 1;
                                byteBuffer8.put(i9, (byte) (((codePoint >>> 6) & 63) | 128));
                                ByteBuffer byteBuffer9 = this.IsEnabledMessageCompanion;
                                int i10 = this.FlutterError;
                                this.FlutterError = i10 - 1;
                                byteBuffer9.put(i10, (byte) (((codePoint >>> 12) & 63) | 128));
                                ByteBuffer byteBuffer10 = this.IsEnabledMessageCompanion;
                                int i11 = this.FlutterError;
                                this.FlutterError = i11 - 1;
                                byteBuffer10.put(i11, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length2 - 1, length2);
                    }
                    if (i7 + 1 < length2) {
                        IsEnabledMessageCompanion(IsEnabledMessageCompanion(length2));
                    }
                    length2++;
                }
                length2--;
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtils(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            int i = this.FlutterError;
            if (i + 1 < iRemaining) {
                this.IsEnabledMessage += iRemaining;
                this.ColorUtils.addFirst(AllocatedBuffer.IsEnabledMessage(byteBuffer));
                IsEnabledMessageCompanion(ColorUtils());
            } else {
                int i2 = i - iRemaining;
                this.FlutterError = i2;
                this.IsEnabledMessageCompanion.position(i2 + 1);
                this.IsEnabledMessageCompanion.put(byteBuffer);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(int i) {
            if (this.FlutterError + 1 < i) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(i));
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void IsEnabledMessage(byte[] bArr, int i, int i2) {
            if (this.FlutterError + 1 < i2) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(i2));
            }
            int i3 = this.FlutterError - i2;
            this.FlutterError = i3;
            this.IsEnabledMessageCompanion.position(i3 + 1);
            this.IsEnabledMessageCompanion.put(bArr, i, i2);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, boolean z) {
            if (this.FlutterError + 1 < 6) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(6));
            }
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = this.IsEnabledMessageCompanion;
            int i2 = this.FlutterError;
            this.FlutterError = i2 - 1;
            byteBuffer.put(i2, b);
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, int i2) {
            if (this.FlutterError + 1 < 9) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(9));
            }
            int i3 = this.FlutterError;
            this.FlutterError = i3 - 4;
            this.IsEnabledMessageCompanion.putInt(i3 - 3, i2);
            ToggleMessage(WireFormat.ColorUtils(i, 5));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ToggleMessageCompanion(int i) {
            ToggleMessage(WireFormat.ColorUtils(i, 4));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, long j) {
            if (this.FlutterError + 1 < 13) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(13));
            }
            int i2 = this.FlutterError;
            this.FlutterError = i2 - 8;
            this.IsEnabledMessageCompanion.putLong(i2 - 7, j);
            ToggleMessage(WireFormat.ColorUtils(i, 1));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, Object obj, Schema schema) throws IOException {
            ToggleMessage(WireFormat.ColorUtils(i, 4));
            schema.IsEnabledMessage(obj, this);
            ToggleMessage(WireFormat.ColorUtils(i, 3));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void IsEnabledMessageCompanion(int i, int i2) {
            if (this.FlutterError + 1 < 15) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(15));
            }
            if (i2 >= 0) {
                ToggleMessage(i2);
            } else {
                IsEnabledMessageCompanion(i2);
            }
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtilsCompanion(byte[] bArr, int i, int i2) {
            int i3 = this.FlutterError;
            if (i3 + 1 < i2) {
                this.IsEnabledMessage += i2;
                this.ColorUtils.addFirst(AllocatedBuffer.ColorUtils(bArr, i, i2));
                IsEnabledMessageCompanion(ColorUtils());
            } else {
                int i4 = i3 - i2;
                this.FlutterError = i4;
                this.IsEnabledMessageCompanion.position(i4 + 1);
                this.IsEnabledMessageCompanion.put(bArr, i, i2);
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, Object obj) throws IOException {
            int i2 = this.IsEnabledMessage + (this.ColorUtilsCompanion - this.FlutterError);
            Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(obj.getClass()).IsEnabledMessage(obj, this);
            int i3 = this.IsEnabledMessage;
            int i4 = this.ColorUtilsCompanion;
            int i5 = this.FlutterError;
            int i6 = i3 + (i4 - i5);
            if (i5 + 1 < 10) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(10));
            }
            ToggleMessage(i6 - i2);
            ToggleMessage(WireFormat.ColorUtils(i, 2));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ToggleMessage(int i, int i2) {
            if (this.FlutterError + 1 < 10) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(10));
            }
            ToggleMessage(CodedOutputStream.CoroutineDebuggingKt(i2));
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, long j) {
            if (this.FlutterError + 1 < 15) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(15));
            }
            IsEnabledMessageCompanion(CodedOutputStream.ColorUtilsCompanion(j));
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void WakelockPlusApi(int i, int i2) {
            if (this.FlutterError + 1 < 10) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(10));
            }
            ToggleMessage(i2);
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void IsEnabledMessageCompanion(int i, long j) {
            if (this.FlutterError + 1 < 15) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(15));
            }
            IsEnabledMessageCompanion(j);
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, Object obj, Schema schema) throws IOException {
            int i2 = this.IsEnabledMessage + (this.ColorUtilsCompanion - this.FlutterError);
            schema.IsEnabledMessage(obj, this);
            int i3 = this.IsEnabledMessage;
            int i4 = this.ColorUtilsCompanion;
            int i5 = this.FlutterError;
            int i6 = i3 + (i4 - i5);
            if (i5 + 1 < 10) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(10));
            }
            ToggleMessage(i6 - i2);
            ToggleMessage(WireFormat.ColorUtils(i, 2));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, String str) {
            int i2 = this.IsEnabledMessage + (this.ColorUtilsCompanion - this.FlutterError);
            IsEnabledMessage(str);
            int i3 = this.IsEnabledMessage;
            int i4 = this.ColorUtilsCompanion;
            int i5 = this.FlutterError;
            int i6 = i3 + (i4 - i5);
            if (i5 + 1 < 10) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(10));
            }
            ToggleMessage(i6 - i2);
            ToggleMessage(WireFormat.ColorUtils(i, 2));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void WakelockPlusApi(int i) {
            ToggleMessage(WireFormat.ColorUtils(i, 3));
        }
    }

    static final class UnsafeDirectWriter extends BinaryWriter {
        private long ColorUtilsCompanion;
        private long FlutterError;
        private ByteBuffer IsEnabledMessageCompanion;
        private long ToggleMessage;

        private void IsEnabledMessageCompanion(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.IsEnabledMessageCompanion()) {
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            }
            ByteBuffer byteBufferToggleMessageCompanion = allocatedBuffer.ToggleMessageCompanion();
            if (!byteBufferToggleMessageCompanion.isDirect()) {
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            IsEnabledMessage();
            this.ColorUtils.addFirst(allocatedBuffer);
            this.IsEnabledMessageCompanion = byteBufferToggleMessageCompanion;
            byteBufferToggleMessageCompanion.limit(byteBufferToggleMessageCompanion.capacity());
            this.IsEnabledMessageCompanion.position(0);
            long jFlutterError = UnsafeUtil.FlutterError(this.IsEnabledMessageCompanion);
            this.FlutterError = jFlutterError;
            long jLimit = jFlutterError + ((long) (this.IsEnabledMessageCompanion.limit() - 1));
            this.ColorUtilsCompanion = jLimit;
            this.ToggleMessage = jLimit;
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        public final int FlutterError() {
            return this.IsEnabledMessage + ((int) (this.ColorUtilsCompanion - this.ToggleMessage));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage() {
            if (this.IsEnabledMessageCompanion != null) {
                this.IsEnabledMessage += (int) (this.ColorUtilsCompanion - this.ToggleMessage);
                this.IsEnabledMessageCompanion.position(((int) (this.ToggleMessage - this.FlutterError)) + 1);
                this.IsEnabledMessageCompanion = null;
                this.ToggleMessage = 0L;
                this.ColorUtilsCompanion = 0L;
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, ByteString byteString) {
            try {
                byteString.IsEnabledMessage(this);
                if (((int) (this.ToggleMessage - this.FlutterError)) + 1 < 10) {
                    IsEnabledMessageCompanion(IsEnabledMessageCompanion(10));
                }
                ToggleMessage(byteString.Messages_gKt());
                ToggleMessage(WireFormat.ColorUtils(i, 2));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void FlutterError(int i) {
            if (i >= 0) {
                ToggleMessage(i);
            } else {
                IsEnabledMessageCompanion(i);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void Messages_gKt(int i) {
            ToggleMessage(CodedOutputStream.CoroutineDebuggingKt(i));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ColorUtilsCompanion(long j) {
            IsEnabledMessageCompanion(CodedOutputStream.ColorUtilsCompanion(j));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(boolean z) {
            byte b = z ? (byte) 1 : (byte) 0;
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.ColorUtilsCompanion(j, b);
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ColorUtils(int i, int i2) {
            ToggleMessage(WireFormat.ColorUtils(i, i2));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ToggleMessage(int i) {
            if ((i & (-128)) == 0) {
                long j = this.ToggleMessage;
                this.ToggleMessage = j - 1;
                UnsafeUtil.ColorUtilsCompanion(j, (byte) i);
            } else {
                if ((i & (-16384)) == 0) {
                    WakelockPlusApiCompanionExternalSyntheticLambda0(i);
                    return;
                }
                if (((-2097152) & i) == 0) {
                    WakelockPlusApiCompanionExternalSyntheticLambda1(i);
                } else if (((-268435456) & i) == 0) {
                    ArtificialStackFrames(i);
                } else {
                    WakelockPlusApiCompanion(i);
                }
            }
        }

        private void WakelockPlusApiCompanionExternalSyntheticLambda0(int i) {
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.ColorUtilsCompanion(j, (byte) (i >>> 7));
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) ((i & 127) | 128));
        }

        private void WakelockPlusApiCompanionExternalSyntheticLambda1(int i) {
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.ColorUtilsCompanion(j, (byte) (i >>> 14));
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) (((i >>> 7) & 127) | 128));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) ((i & 127) | 128));
        }

        private void ArtificialStackFrames(int i) {
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.ColorUtilsCompanion(j, (byte) (i >>> 21));
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) (((i >>> 14) & 127) | 128));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) (((i >>> 7) & 127) | 128));
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.ColorUtilsCompanion(j4, (byte) ((i & 127) | 128));
        }

        private void WakelockPlusApiCompanion(int i) {
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.ColorUtilsCompanion(j, (byte) (i >>> 28));
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) (((i >>> 21) & 127) | 128));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) (((i >>> 14) & 127) | 128));
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.ColorUtilsCompanion(j4, (byte) (((i >>> 7) & 127) | 128));
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.ColorUtilsCompanion(j5, (byte) ((i & 127) | 128));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessageCompanion(long j) {
            switch (BinaryWriter.ColorUtils(j)) {
                case 1:
                    long j2 = this.ToggleMessage;
                    this.ToggleMessage = j2 - 1;
                    UnsafeUtil.ColorUtilsCompanion(j2, (byte) j);
                    break;
                case 2:
                    WakelockPlusApiCompanioncodec2(j);
                    break;
                case 3:
                    WakelockPlusApiCodec(j);
                    break;
                case 4:
                    ToggleMessage(j);
                    break;
                case 5:
                    ToggleMessageCompanion(j);
                    break;
                case 6:
                    Messages_gKt(j);
                    break;
                case 7:
                    WakelockPlusApiCompanion(j);
                    break;
                case 8:
                    FlutterError(j);
                    break;
                case 9:
                    WakelockPlusApi(j);
                    break;
                case 10:
                    ArtificialStackFrames(j);
                    break;
            }
        }

        private void WakelockPlusApiCompanioncodec2(long j) {
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) (j >>> 7));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) ((((int) j) & 127) | 128));
        }

        private void WakelockPlusApiCodec(long j) {
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) (((int) j) >>> 14));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) (((j >>> 7) & 127) | 128));
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.ColorUtilsCompanion(j4, (byte) ((j & 127) | 128));
        }

        private void ToggleMessage(long j) {
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) (j >>> 21));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) (((j >>> 14) & 127) | 128));
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.ColorUtilsCompanion(j4, (byte) (((j >>> 7) & 127) | 128));
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.ColorUtilsCompanion(j5, (byte) ((j & 127) | 128));
        }

        private void ToggleMessageCompanion(long j) {
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) (j >>> 28));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) (((j >>> 21) & 127) | 128));
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.ColorUtilsCompanion(j4, (byte) (((j >>> 14) & 127) | 128));
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.ColorUtilsCompanion(j5, (byte) (((j >>> 7) & 127) | 128));
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.ColorUtilsCompanion(j6, (byte) ((j & 127) | 128));
        }

        private void Messages_gKt(long j) {
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) (j >>> 35));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) (((j >>> 28) & 127) | 128));
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.ColorUtilsCompanion(j4, (byte) (((j >>> 21) & 127) | 128));
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.ColorUtilsCompanion(j5, (byte) (((j >>> 14) & 127) | 128));
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.ColorUtilsCompanion(j6, (byte) (((j >>> 7) & 127) | 128));
            long j7 = this.ToggleMessage;
            this.ToggleMessage = j7 - 1;
            UnsafeUtil.ColorUtilsCompanion(j7, (byte) ((j & 127) | 128));
        }

        private void WakelockPlusApiCompanion(long j) {
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) (j >>> 42));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) (((j >>> 35) & 127) | 128));
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.ColorUtilsCompanion(j4, (byte) (((j >>> 28) & 127) | 128));
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.ColorUtilsCompanion(j5, (byte) (((j >>> 21) & 127) | 128));
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.ColorUtilsCompanion(j6, (byte) (((j >>> 14) & 127) | 128));
            long j7 = this.ToggleMessage;
            this.ToggleMessage = j7 - 1;
            UnsafeUtil.ColorUtilsCompanion(j7, (byte) (((j >>> 7) & 127) | 128));
            long j8 = this.ToggleMessage;
            this.ToggleMessage = j8 - 1;
            UnsafeUtil.ColorUtilsCompanion(j8, (byte) ((j & 127) | 128));
        }

        private void FlutterError(long j) {
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) (j >>> 49));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) (((j >>> 42) & 127) | 128));
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.ColorUtilsCompanion(j4, (byte) (((j >>> 35) & 127) | 128));
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.ColorUtilsCompanion(j5, (byte) (((j >>> 28) & 127) | 128));
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.ColorUtilsCompanion(j6, (byte) (((j >>> 21) & 127) | 128));
            long j7 = this.ToggleMessage;
            this.ToggleMessage = j7 - 1;
            UnsafeUtil.ColorUtilsCompanion(j7, (byte) (((j >>> 14) & 127) | 128));
            long j8 = this.ToggleMessage;
            this.ToggleMessage = j8 - 1;
            UnsafeUtil.ColorUtilsCompanion(j8, (byte) (((j >>> 7) & 127) | 128));
            long j9 = this.ToggleMessage;
            this.ToggleMessage = j9 - 1;
            UnsafeUtil.ColorUtilsCompanion(j9, (byte) ((j & 127) | 128));
        }

        private void WakelockPlusApi(long j) {
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) (j >>> 56));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) (((j >>> 49) & 127) | 128));
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.ColorUtilsCompanion(j4, (byte) (((j >>> 42) & 127) | 128));
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.ColorUtilsCompanion(j5, (byte) (((j >>> 35) & 127) | 128));
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.ColorUtilsCompanion(j6, (byte) (((j >>> 28) & 127) | 128));
            long j7 = this.ToggleMessage;
            this.ToggleMessage = j7 - 1;
            UnsafeUtil.ColorUtilsCompanion(j7, (byte) (((j >>> 21) & 127) | 128));
            long j8 = this.ToggleMessage;
            this.ToggleMessage = j8 - 1;
            UnsafeUtil.ColorUtilsCompanion(j8, (byte) (((j >>> 14) & 127) | 128));
            long j9 = this.ToggleMessage;
            this.ToggleMessage = j9 - 1;
            UnsafeUtil.ColorUtilsCompanion(j9, (byte) (((j >>> 7) & 127) | 128));
            long j10 = this.ToggleMessage;
            this.ToggleMessage = j10 - 1;
            UnsafeUtil.ColorUtilsCompanion(j10, (byte) ((j & 127) | 128));
        }

        private void ArtificialStackFrames(long j) {
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) (j >>> 63));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) (((j >>> 56) & 127) | 128));
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.ColorUtilsCompanion(j4, (byte) (((j >>> 49) & 127) | 128));
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.ColorUtilsCompanion(j5, (byte) (((j >>> 42) & 127) | 128));
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.ColorUtilsCompanion(j6, (byte) (((j >>> 35) & 127) | 128));
            long j7 = this.ToggleMessage;
            this.ToggleMessage = j7 - 1;
            UnsafeUtil.ColorUtilsCompanion(j7, (byte) (((j >>> 28) & 127) | 128));
            long j8 = this.ToggleMessage;
            this.ToggleMessage = j8 - 1;
            UnsafeUtil.ColorUtilsCompanion(j8, (byte) (((j >>> 21) & 127) | 128));
            long j9 = this.ToggleMessage;
            this.ToggleMessage = j9 - 1;
            UnsafeUtil.ColorUtilsCompanion(j9, (byte) (((j >>> 14) & 127) | 128));
            long j10 = this.ToggleMessage;
            this.ToggleMessage = j10 - 1;
            UnsafeUtil.ColorUtilsCompanion(j10, (byte) (((j >>> 7) & 127) | 128));
            long j11 = this.ToggleMessage;
            this.ToggleMessage = j11 - 1;
            UnsafeUtil.ColorUtilsCompanion(j11, (byte) ((j & 127) | 128));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void ColorUtilsCompanion(int i) {
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.ColorUtilsCompanion(j, (byte) ((i >> 24) & 255));
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) ((i >> 16) & 255));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) ((i >> 8) & 255));
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.ColorUtilsCompanion(j4, (byte) (i & 255));
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(long j) {
            long j2 = this.ToggleMessage;
            this.ToggleMessage = j2 - 1;
            UnsafeUtil.ColorUtilsCompanion(j2, (byte) (((int) (j >> 56)) & 255));
            long j3 = this.ToggleMessage;
            this.ToggleMessage = j3 - 1;
            UnsafeUtil.ColorUtilsCompanion(j3, (byte) (((int) (j >> 48)) & 255));
            long j4 = this.ToggleMessage;
            this.ToggleMessage = j4 - 1;
            UnsafeUtil.ColorUtilsCompanion(j4, (byte) (((int) (j >> 40)) & 255));
            long j5 = this.ToggleMessage;
            this.ToggleMessage = j5 - 1;
            UnsafeUtil.ColorUtilsCompanion(j5, (byte) (((int) (j >> 32)) & 255));
            long j6 = this.ToggleMessage;
            this.ToggleMessage = j6 - 1;
            UnsafeUtil.ColorUtilsCompanion(j6, (byte) (((int) (j >> 24)) & 255));
            long j7 = this.ToggleMessage;
            this.ToggleMessage = j7 - 1;
            UnsafeUtil.ColorUtilsCompanion(j7, (byte) (((int) (j >> 16)) & 255));
            long j8 = this.ToggleMessage;
            this.ToggleMessage = j8 - 1;
            UnsafeUtil.ColorUtilsCompanion(j8, (byte) (((int) (j >> 8)) & 255));
            long j9 = this.ToggleMessage;
            this.ToggleMessage = j9 - 1;
            UnsafeUtil.ColorUtilsCompanion(j9, (byte) (((int) j) & 255));
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00b5  */
        @Override // androidx.content.preferences.protobuf.BinaryWriter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void IsEnabledMessage(java.lang.String r13) {
            /*
                Method dump skipped, instruction units count: 297
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.BinaryWriter.UnsafeDirectWriter.IsEnabledMessage(java.lang.String):void");
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtils(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            long j = this.ToggleMessage;
            long j2 = this.FlutterError;
            if (((int) (j - j2)) + 1 < iRemaining) {
                this.IsEnabledMessage += iRemaining;
                this.ColorUtils.addFirst(AllocatedBuffer.IsEnabledMessage(byteBuffer));
                IsEnabledMessageCompanion(ColorUtils());
            } else {
                long j3 = j - ((long) iRemaining);
                this.ToggleMessage = j3;
                this.IsEnabledMessageCompanion.position(((int) (j3 - j2)) + 1);
                this.IsEnabledMessageCompanion.put(byteBuffer);
            }
        }

        @Override // androidx.content.preferences.protobuf.BinaryWriter
        final void IsEnabledMessage(int i) {
            if (((int) (this.ToggleMessage - this.FlutterError)) + 1 < i) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(i));
            }
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void IsEnabledMessage(byte[] bArr, int i, int i2) {
            if (((int) (this.ToggleMessage - this.FlutterError)) + 1 < i2) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(i2));
            }
            long j = this.ToggleMessage - ((long) i2);
            this.ToggleMessage = j;
            this.IsEnabledMessageCompanion.position(((int) (j - this.FlutterError)) + 1);
            this.IsEnabledMessageCompanion.put(bArr, i, i2);
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, boolean z) {
            if (((int) (this.ToggleMessage - this.FlutterError)) + 1 < 6) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(6));
            }
            byte b = z ? (byte) 1 : (byte) 0;
            long j = this.ToggleMessage;
            this.ToggleMessage = j - 1;
            UnsafeUtil.ColorUtilsCompanion(j, b);
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ToggleMessageCompanion(int i) {
            ToggleMessage(WireFormat.ColorUtils(i, 4));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, int i2) {
            if (((int) (this.ToggleMessage - this.FlutterError)) + 1 < 9) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(9));
            }
            ColorUtilsCompanion(i2);
            ToggleMessage(WireFormat.ColorUtils(i, 5));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, long j) {
            if (((int) (this.ToggleMessage - this.FlutterError)) + 1 < 13) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(13));
            }
            IsEnabledMessage(j);
            ToggleMessage(WireFormat.ColorUtils(i, 1));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, Object obj, Schema schema) throws IOException {
            ToggleMessage(WireFormat.ColorUtils(i, 4));
            schema.IsEnabledMessage(obj, this);
            ToggleMessage(WireFormat.ColorUtils(i, 3));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void IsEnabledMessageCompanion(int i, int i2) {
            if (((int) (this.ToggleMessage - this.FlutterError)) + 1 < 15) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(15));
            }
            if (i2 >= 0) {
                ToggleMessage(i2);
            } else {
                IsEnabledMessageCompanion(i2);
            }
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.ByteOutput
        public final void ColorUtilsCompanion(byte[] bArr, int i, int i2) {
            long j = this.ToggleMessage;
            long j2 = this.FlutterError;
            if (((int) (j - j2)) + 1 < i2) {
                this.IsEnabledMessage += i2;
                this.ColorUtils.addFirst(AllocatedBuffer.ColorUtils(bArr, i, i2));
                IsEnabledMessageCompanion(ColorUtils());
            } else {
                long j3 = j - ((long) i2);
                this.ToggleMessage = j3;
                this.IsEnabledMessageCompanion.position(((int) (j3 - j2)) + 1);
                this.IsEnabledMessageCompanion.put(bArr, i, i2);
            }
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ToggleMessage(int i, int i2) {
            if (((int) (this.ToggleMessage - this.FlutterError)) + 1 < 10) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(10));
            }
            ToggleMessage(CodedOutputStream.CoroutineDebuggingKt(i2));
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, long j) {
            if (((int) (this.ToggleMessage - this.FlutterError)) + 1 < 15) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(15));
            }
            IsEnabledMessageCompanion(CodedOutputStream.ColorUtilsCompanion(j));
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void WakelockPlusApi(int i, int i2) {
            if (((int) (this.ToggleMessage - this.FlutterError)) + 1 < 10) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(10));
            }
            ToggleMessage(i2);
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void IsEnabledMessageCompanion(int i, long j) {
            if (((int) (this.ToggleMessage - this.FlutterError)) + 1 < 15) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(15));
            }
            IsEnabledMessageCompanion(j);
            ToggleMessage(WireFormat.ColorUtils(i, 0));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, Object obj) throws IOException {
            int i2 = this.IsEnabledMessage + ((int) (this.ColorUtilsCompanion - this.ToggleMessage));
            Protobuf.ColorUtilsCompanion().IsEnabledMessageCompanion(obj.getClass()).IsEnabledMessage(obj, this);
            int i3 = this.IsEnabledMessage;
            long j = this.ColorUtilsCompanion;
            long j2 = this.ToggleMessage;
            int i4 = i3 + ((int) (j - j2));
            if (((int) (j2 - this.FlutterError)) + 1 < 10) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(10));
            }
            ToggleMessage(i4 - i2);
            ToggleMessage(WireFormat.ColorUtils(i, 2));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void FlutterError(int i, Object obj, Schema schema) throws IOException {
            int i2 = this.IsEnabledMessage + ((int) (this.ColorUtilsCompanion - this.ToggleMessage));
            schema.IsEnabledMessage(obj, this);
            int i3 = this.IsEnabledMessage;
            long j = this.ColorUtilsCompanion;
            long j2 = this.ToggleMessage;
            int i4 = i3 + ((int) (j - j2));
            if (((int) (j2 - this.FlutterError)) + 1 < 10) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(10));
            }
            ToggleMessage(i4 - i2);
            ToggleMessage(WireFormat.ColorUtils(i, 2));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void ColorUtils(int i, String str) {
            int i2 = this.IsEnabledMessage + ((int) (this.ColorUtilsCompanion - this.ToggleMessage));
            IsEnabledMessage(str);
            int i3 = this.IsEnabledMessage;
            long j = this.ColorUtilsCompanion;
            long j2 = this.ToggleMessage;
            int i4 = i3 + ((int) (j - j2));
            if (((int) (j2 - this.FlutterError)) + 1 < 10) {
                IsEnabledMessageCompanion(IsEnabledMessageCompanion(10));
            }
            ToggleMessage(i4 - i2);
            ToggleMessage(WireFormat.ColorUtils(i, 2));
        }

        @Override // androidx.content.preferences.protobuf.Writer
        public final void WakelockPlusApi(int i) {
            ToggleMessage(WireFormat.ColorUtils(i, 3));
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void ColorUtils(int i, List<Integer> list, boolean z) throws IOException {
        if (list instanceof IntArrayList) {
            ColorUtilsCompanion(i, (IntArrayList) list, z);
        } else {
            WakelockPlusApiCompanionExternalSyntheticLambda0(i, list, z);
        }
    }

    @Override // androidx.content.preferences.protobuf.Writer
    public final void Messages_gKt(int i, List<Long> list, boolean z) throws IOException {
        if (list instanceof LongArrayList) {
            IsEnabledMessage(i, (LongArrayList) list, z);
        } else {
            _BOUNDARY(i, list, z);
        }
    }
}
