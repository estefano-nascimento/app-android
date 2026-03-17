package androidx.content.preferences.protobuf;

import androidx.content.preferences.protobuf.Internal;
import androidx.content.preferences.protobuf.LazyField;
import androidx.content.preferences.protobuf.MessageLite;
import androidx.content.preferences.protobuf.SmallSortedMap;
import androidx.content.preferences.protobuf.WireFormat;
import androidx.datastore.preferences.protobuf.FieldSet.FieldDescriptorLite;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class FieldSet<T extends FieldDescriptorLite<T>> {
    private static final FieldSet FlutterError = new FieldSet((byte) 0);
    final SmallSortedMap<T, Object> ColorUtilsCompanion;
    boolean IsEnabledMessage;
    boolean IsEnabledMessageCompanion;

    public interface FieldDescriptorLite<T extends FieldDescriptorLite<T>> extends Comparable<T> {
        WireFormat.FieldType ColorUtils();

        boolean ColorUtilsCompanion();

        int FlutterError();

        boolean IsEnabledMessage();

        MessageLite.Builder IsEnabledMessageCompanion(MessageLite.Builder builder, MessageLite messageLite);

        WireFormat.JavaType IsEnabledMessageCompanion();
    }

    private FieldSet() {
        this.ColorUtilsCompanion = SmallSortedMap.FlutterError(16);
    }

    private FieldSet(byte b) {
        this(SmallSortedMap.FlutterError(0));
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        this.IsEnabledMessageCompanion = true;
    }

    private FieldSet(SmallSortedMap<T, Object> smallSortedMap) {
        this.ColorUtilsCompanion = smallSortedMap;
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        smallSortedMap.IsEnabledMessageCompanion();
        this.IsEnabledMessageCompanion = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FieldSet) {
            return this.ColorUtilsCompanion.equals(((FieldSet) obj).ColorUtilsCompanion);
        }
        return false;
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion.hashCode();
    }

    public final Iterator<Map.Entry<T, Object>> IsEnabledMessage() {
        if (this.IsEnabledMessage) {
            return new LazyField.LazyIterator(this.ColorUtilsCompanion.entrySet().iterator());
        }
        return this.ColorUtilsCompanion.entrySet().iterator();
    }

    public final void ColorUtils(T t, Object obj) {
        if (t.ColorUtilsCompanion()) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ColorUtilsCompanion(t.ColorUtils(), it.next());
            }
            obj = arrayList;
        } else {
            ColorUtilsCompanion(t.ColorUtils(), obj);
        }
        if (obj instanceof LazyField) {
            this.IsEnabledMessage = true;
        }
        this.ColorUtilsCompanion.put(t, obj);
    }

    public final void IsEnabledMessageCompanion(T t, Object obj) {
        List arrayList;
        if (!t.ColorUtilsCompanion()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        ColorUtilsCompanion(t.ColorUtils(), obj);
        Object objIsEnabledMessageCompanion = this.ColorUtilsCompanion.get(t);
        if (objIsEnabledMessageCompanion instanceof LazyField) {
            LazyField lazyField = (LazyField) objIsEnabledMessageCompanion;
            objIsEnabledMessageCompanion = lazyField.IsEnabledMessageCompanion(lazyField.IsEnabledMessage);
        }
        if (objIsEnabledMessageCompanion == null) {
            arrayList = new ArrayList();
            this.ColorUtilsCompanion.put(t, arrayList);
        } else {
            arrayList = (List) objIsEnabledMessageCompanion;
        }
        arrayList.add(obj);
    }

    public final boolean FlutterError() {
        Iterable iterableEntrySet;
        for (int i = 0; i < this.ColorUtilsCompanion.IsEnabledMessageCompanion.size(); i++) {
            if (!IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessageCompanion.get(i))) {
                return false;
            }
        }
        SmallSortedMap<T, Object> smallSortedMap = this.ColorUtilsCompanion;
        if (smallSortedMap.FlutterError.isEmpty()) {
            iterableEntrySet = SmallSortedMap.EmptySet.FlutterError();
        } else {
            iterableEntrySet = smallSortedMap.FlutterError.entrySet();
        }
        Iterator it = iterableEntrySet.iterator();
        while (it.hasNext()) {
            if (!IsEnabledMessageCompanion((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private static <T extends FieldDescriptorLite<T>> boolean IsEnabledMessageCompanion(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.IsEnabledMessageCompanion() == WireFormat.JavaType.MESSAGE) {
            if (key.ColorUtilsCompanion()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((MessageLite) it.next())._BOUNDARY()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof MessageLite) {
                    if (!((MessageLite) value)._BOUNDARY()) {
                        return false;
                    }
                } else {
                    if (value instanceof LazyField) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    final void IsEnabledMessage(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof LazyField) {
            LazyField lazyField = (LazyField) value;
            value = lazyField.IsEnabledMessageCompanion(lazyField.IsEnabledMessage);
        }
        if (!key.ColorUtilsCompanion()) {
            if (key.IsEnabledMessageCompanion() == WireFormat.JavaType.MESSAGE) {
                Object objIsEnabledMessageCompanion = this.ColorUtilsCompanion.get(key);
                if (objIsEnabledMessageCompanion instanceof LazyField) {
                    LazyField lazyField2 = (LazyField) objIsEnabledMessageCompanion;
                    objIsEnabledMessageCompanion = lazyField2.IsEnabledMessageCompanion(lazyField2.IsEnabledMessage);
                }
                if (objIsEnabledMessageCompanion == null) {
                    SmallSortedMap<T, Object> smallSortedMap = this.ColorUtilsCompanion;
                    if (value instanceof byte[]) {
                        byte[] bArr = (byte[]) value;
                        byte[] bArr2 = new byte[bArr.length];
                        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                        value = bArr2;
                    }
                    smallSortedMap.put(key, value);
                    return;
                }
                this.ColorUtilsCompanion.put(key, key.IsEnabledMessageCompanion(((MessageLite) objIsEnabledMessageCompanion).ICustomTabsCallbackStub(), (MessageLite) value).FlutterError());
                return;
            }
            SmallSortedMap<T, Object> smallSortedMap2 = this.ColorUtilsCompanion;
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            smallSortedMap2.put(key, value);
            return;
        }
        Object arrayList = this.ColorUtilsCompanion.get(key);
        if (arrayList instanceof LazyField) {
            LazyField lazyField3 = (LazyField) arrayList;
            arrayList = lazyField3.IsEnabledMessageCompanion(lazyField3.IsEnabledMessage);
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        for (Object obj : (List) value) {
            List list = (List) arrayList;
            if (obj instanceof byte[]) {
                byte[] bArr5 = (byte[]) obj;
                byte[] bArr6 = new byte[bArr5.length];
                System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
                obj = bArr6;
            }
            list.add(obj);
        }
        this.ColorUtilsCompanion.put(key, arrayList);
    }

    static void IsEnabledMessage(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i, Object obj) throws IOException {
        if (fieldType != WireFormat.FieldType.GROUP) {
            codedOutputStream.WakelockPlusApiCompanion(i, fieldType.ICustomTabsCallback);
            switch (AnonymousClass1.IsEnabledMessageCompanion[fieldType.ordinal()]) {
                case 1:
                    codedOutputStream.IsEnabledMessage(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                    break;
                case 2:
                    codedOutputStream._CREATION(Float.floatToRawIntBits(((Float) obj).floatValue()));
                    break;
                case 3:
                    codedOutputStream.ToggleMessage(((Long) obj).longValue());
                    break;
                case 4:
                    codedOutputStream.ToggleMessage(((Long) obj).longValue());
                    break;
                case 5:
                    codedOutputStream.ICustomTabsCallback(((Integer) obj).intValue());
                    break;
                case 6:
                    codedOutputStream.IsEnabledMessage(((Long) obj).longValue());
                    break;
                case 7:
                    codedOutputStream._CREATION(((Integer) obj).intValue());
                    break;
                case 8:
                    codedOutputStream.FlutterError(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                    break;
                case 9:
                    ((MessageLite) obj).ColorUtils(codedOutputStream);
                    break;
                case 10:
                    codedOutputStream.IsEnabledMessageCompanion((MessageLite) obj);
                    break;
                case 11:
                    if (obj instanceof ByteString) {
                        codedOutputStream.IsEnabledMessageCompanion((ByteString) obj);
                    } else {
                        codedOutputStream.ColorUtils((String) obj);
                    }
                    break;
                case 12:
                    if (obj instanceof ByteString) {
                        codedOutputStream.IsEnabledMessageCompanion((ByteString) obj);
                    } else {
                        byte[] bArr = (byte[]) obj;
                        codedOutputStream.IsEnabledMessageCompanion(bArr, bArr.length);
                    }
                    break;
                case 13:
                    codedOutputStream.ICustomTabsCallbackDefault(((Integer) obj).intValue());
                    break;
                case 14:
                    codedOutputStream._CREATION(((Integer) obj).intValue());
                    break;
                case 15:
                    codedOutputStream.IsEnabledMessage(((Long) obj).longValue());
                    break;
                case 16:
                    int iIntValue = ((Integer) obj).intValue();
                    codedOutputStream.ICustomTabsCallbackDefault((iIntValue << 1) ^ (iIntValue >> 31));
                    break;
                case 17:
                    long jLongValue = ((Long) obj).longValue();
                    codedOutputStream.ToggleMessage((jLongValue << 1) ^ (jLongValue >> 63));
                    break;
                case 18:
                    if (obj instanceof Internal.EnumLite) {
                        codedOutputStream.ICustomTabsCallback(((Internal.EnumLite) obj).FlutterError());
                    } else {
                        codedOutputStream.ICustomTabsCallback(((Integer) obj).intValue());
                    }
                    break;
            }
        }
        codedOutputStream.WakelockPlusApiCompanion(i, 3);
        ((MessageLite) obj).ColorUtils(codedOutputStream);
        codedOutputStream.WakelockPlusApiCompanion(i, 4);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.FieldSet$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] FlutterError;
        static final /* synthetic */ int[] IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            IsEnabledMessageCompanion = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.STRING.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.BYTES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.UINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.SFIXED32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.SFIXED64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.SINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.SINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                IsEnabledMessageCompanion[WireFormat.FieldType.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            FlutterError = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                FlutterError[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                FlutterError[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                FlutterError[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                FlutterError[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                FlutterError[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                FlutterError[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                FlutterError[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                FlutterError[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    static int FlutterError(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.IsEnabledMessageCompanion() == WireFormat.JavaType.MESSAGE && !key.ColorUtilsCompanion() && !key.IsEnabledMessage()) {
            if (value instanceof LazyField) {
                return CodedOutputStream.IsEnabledMessage(entry.getKey().FlutterError(), (LazyField) value);
            }
            return CodedOutputStream.IsEnabledMessage(entry.getKey().FlutterError(), (MessageLite) value);
        }
        return FlutterError((FieldDescriptorLite<?>) key, value);
    }

    static int IsEnabledMessageCompanion(WireFormat.FieldType fieldType, int i, Object obj) {
        int iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(i);
        if (fieldType == WireFormat.FieldType.GROUP) {
            iWakelockPlusApiCompanioncodec2 *= 2;
        }
        return iWakelockPlusApiCompanioncodec2 + FlutterError(fieldType, obj);
    }

    private static int FlutterError(WireFormat.FieldType fieldType, Object obj) {
        switch (AnonymousClass1.IsEnabledMessageCompanion[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.ColorUtils();
            case 2:
                return CodedOutputStream.WakelockPlusApiCompanion();
            case 3:
                return CodedOutputStream.ColorUtils(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.FlutterError(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.WakelockPlusApi(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.IsEnabledMessage();
            case 7:
                return CodedOutputStream.FlutterError();
            case 8:
                return CodedOutputStream.ColorUtilsCompanion();
            case 9:
                return CodedOutputStream.FlutterError((MessageLite) obj);
            case 10:
                if (obj instanceof LazyField) {
                    return CodedOutputStream.ColorUtilsCompanion((LazyField) obj);
                }
                return CodedOutputStream.ColorUtils((MessageLite) obj);
            case 11:
                if (obj instanceof ByteString) {
                    return CodedOutputStream.IsEnabledMessage((ByteString) obj);
                }
                return CodedOutputStream.IsEnabledMessageCompanion((String) obj);
            case 12:
                if (obj instanceof ByteString) {
                    return CodedOutputStream.IsEnabledMessage((ByteString) obj);
                }
                return CodedOutputStream.FlutterError((byte[]) obj);
            case 13:
                return CodedOutputStream.WakelockPlusApiCompanionExternalSyntheticLambda0(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.WakelockPlusApi();
            case 15:
                return CodedOutputStream.ToggleMessage();
            case 16:
                return CodedOutputStream.ArtificialStackFrames(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.IsEnabledMessageCompanion(((Long) obj).longValue());
            case 18:
                if (obj instanceof Internal.EnumLite) {
                    return CodedOutputStream.ColorUtilsCompanion(((Internal.EnumLite) obj).FlutterError());
                }
                return CodedOutputStream.ColorUtilsCompanion(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int FlutterError(FieldDescriptorLite<?> fieldDescriptorLite, Object obj) {
        int iWakelockPlusApiCompanioncodec2;
        int iFlutterError;
        WireFormat.FieldType fieldTypeColorUtils = fieldDescriptorLite.ColorUtils();
        int iFlutterError2 = fieldDescriptorLite.FlutterError();
        if (fieldDescriptorLite.ColorUtilsCompanion()) {
            int iFlutterError3 = 0;
            if (fieldDescriptorLite.IsEnabledMessage()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iFlutterError3 += FlutterError(fieldTypeColorUtils, it.next());
                }
                iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(iFlutterError2) + iFlutterError3;
                iFlutterError = CodedOutputStream.Messages_gKt(iFlutterError3);
            } else {
                for (Object obj2 : (List) obj) {
                    int iWakelockPlusApiCompanioncodec22 = CodedOutputStream.WakelockPlusApiCompanioncodec2(iFlutterError2);
                    if (fieldTypeColorUtils == WireFormat.FieldType.GROUP) {
                        iWakelockPlusApiCompanioncodec22 *= 2;
                    }
                    iFlutterError3 += iWakelockPlusApiCompanioncodec22 + FlutterError(fieldTypeColorUtils, obj2);
                }
                return iFlutterError3;
            }
        } else {
            iWakelockPlusApiCompanioncodec2 = CodedOutputStream.WakelockPlusApiCompanioncodec2(iFlutterError2);
            if (fieldTypeColorUtils == WireFormat.FieldType.GROUP) {
                iWakelockPlusApiCompanioncodec2 *= 2;
            }
            iFlutterError = FlutterError(fieldTypeColorUtils, obj);
        }
        return iWakelockPlusApiCompanioncodec2 + iFlutterError;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static final class Builder<T extends FieldDescriptorLite<T>> {
        private SmallSortedMap<T, Object> ColorUtils;
        private boolean IsEnabledMessageCompanion;

        private Builder() {
            this(SmallSortedMap.FlutterError(16));
        }

        private Builder(SmallSortedMap<T, Object> smallSortedMap) {
            this.ColorUtils = smallSortedMap;
            this.IsEnabledMessageCompanion = true;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void ColorUtilsCompanion(androidx.datastore.preferences.protobuf.WireFormat.FieldType r1, java.lang.Object r2) {
        /*
            androidx.content.preferences.protobuf.Internal.IsEnabledMessage(r2)
            int[] r0 = androidx.content.preferences.protobuf.FieldSet.AnonymousClass1.FlutterError
            androidx.datastore.preferences.protobuf.WireFormat$JavaType r1 = r1.ICustomTabsCallbackDefault
            int r1 = r1.ordinal()
            r1 = r0[r1]
            switch(r1) {
                case 1: goto L3b;
                case 2: goto L38;
                case 3: goto L35;
                case 4: goto L32;
                case 5: goto L2f;
                case 6: goto L2c;
                case 7: goto L23;
                case 8: goto L1a;
                case 9: goto L11;
                default: goto L10;
            }
        L10:
            goto L40
        L11:
            boolean r1 = r2 instanceof androidx.content.preferences.protobuf.MessageLite
            if (r1 != 0) goto L3f
            boolean r1 = r2 instanceof androidx.content.preferences.protobuf.LazyField
            if (r1 == 0) goto L40
            goto L3f
        L1a:
            boolean r1 = r2 instanceof java.lang.Integer
            if (r1 != 0) goto L3f
            boolean r1 = r2 instanceof androidx.datastore.preferences.protobuf.Internal.EnumLite
            if (r1 == 0) goto L40
            goto L3f
        L23:
            boolean r1 = r2 instanceof androidx.content.preferences.protobuf.ByteString
            if (r1 != 0) goto L3f
            boolean r1 = r2 instanceof byte[]
            if (r1 == 0) goto L40
            goto L3f
        L2c:
            boolean r1 = r2 instanceof java.lang.String
            goto L3d
        L2f:
            boolean r1 = r2 instanceof java.lang.Boolean
            goto L3d
        L32:
            boolean r1 = r2 instanceof java.lang.Double
            goto L3d
        L35:
            boolean r1 = r2 instanceof java.lang.Float
            goto L3d
        L38:
            boolean r1 = r2 instanceof java.lang.Long
            goto L3d
        L3b:
            boolean r1 = r2 instanceof java.lang.Integer
        L3d:
            if (r1 == 0) goto L40
        L3f:
            return
        L40:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Wrong object type used with protocol message reflection."
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.content.preferences.protobuf.FieldSet.ColorUtilsCompanion(androidx.datastore.preferences.protobuf.WireFormat$FieldType, java.lang.Object):void");
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
    public final FieldSet<T> clone() {
        FieldSet<T> fieldSet = new FieldSet<>();
        for (int i = 0; i < this.ColorUtilsCompanion.IsEnabledMessageCompanion.size(); i++) {
            SmallSortedMap<T, Object>.Entry entry = this.ColorUtilsCompanion.IsEnabledMessageCompanion.get(i);
            fieldSet.ColorUtils(entry.getKey(), entry.getValue());
        }
        SmallSortedMap<T, Object> smallSortedMap = this.ColorUtilsCompanion;
        for (Map.Entry entry2 : smallSortedMap.FlutterError.isEmpty() ? SmallSortedMap.EmptySet.FlutterError() : smallSortedMap.FlutterError.entrySet()) {
            fieldSet.ColorUtils((FieldDescriptorLite) entry2.getKey(), entry2.getValue());
        }
        fieldSet.IsEnabledMessage = this.IsEnabledMessage;
        return fieldSet;
    }

    public static <T extends FieldDescriptorLite<T>> FieldSet<T> ColorUtils() {
        return FlutterError;
    }
}
