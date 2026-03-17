package br.com.xpinc.credit.servicecore.api;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import java.io.IOException;
import java.lang.Enum;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 %*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001%B)\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0016\u0010\u0006\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR0\u0010#\u001a\u001e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00028\u00000 j\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00028\u0000`\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$"}, d2 = {"Lbr/com/xpinc/credit/servicecore/api/EnumDefaultAdapter;", "", "T", "Lcom/squareup/moshi/JsonAdapter;", "Ljava/lang/Class;", "enumType", "fallbackValue", "", "useFallbackValue", "<init>", "(Ljava/lang/Class;Ljava/lang/Enum;Z)V", "withUnknownFallback", "(Ljava/lang/Enum;)Lbr/com/xpinc/credit/servicecore/api/EnumDefaultAdapter;", "Lcom/squareup/moshi/JsonReader;", "reader", "fromJson", "(Lcom/squareup/moshi/JsonReader;)Ljava/lang/Enum;", "Lcom/squareup/moshi/JsonWriter;", "writer", "value", "", "toJson", "(Lcom/squareup/moshi/JsonWriter;Ljava/lang/Enum;)V", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Class;", "Ljava/lang/Enum;", "Z", "", "constants", "[Ljava/lang/Enum;", "Ljava/util/HashMap;", "", "Lkotlin/collections/IsEnabledMessage;", "enumValues", "Ljava/util/HashMap;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EnumDefaultAdapter<T extends Enum<T>> extends JsonAdapter<T> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final T[] constants;
    private final Class<T> enumType;
    private final HashMap<Integer, T> enumValues;
    private final T fallbackValue;
    private final boolean useFallbackValue;

    @Override // com.squareup.moshi.JsonAdapter
    public final /* synthetic */ Object fromJson(JsonReader jsonReader) throws IOException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return fromJson(jsonReader);
        }
        fromJson(jsonReader);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public final /* bridge */ /* synthetic */ void toJson(JsonWriter jsonWriter, Object obj) throws IOException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        toJson(jsonWriter, (Enum) obj);
        int i4 = ColorUtils + 85;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 55 / 0;
        }
    }

    private EnumDefaultAdapter(Class<T> cls, T t, boolean z) {
        this.enumType = cls;
        this.fallbackValue = t;
        this.useFallbackValue = z;
        T[] enumConstants = cls.getEnumConstants();
        Intrinsics.checkNotNullExpressionValue(enumConstants, "");
        T[] tArr = enumConstants;
        this.constants = tArr;
        HashMap<Integer, T> map = new HashMap<>();
        int length = tArr.length;
        int i = 2 % 2;
        int i2 = 0;
        while (i2 < length) {
            int i3 = ColorUtils + 91;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                T t2 = tArr[i2];
                map.put(Integer.valueOf(t2.ordinal()), t2);
                i2++;
            } else {
                T t3 = tArr[i2];
                map.put(Integer.valueOf(t3.ordinal()), t3);
                i2 += 39;
            }
        }
        this.enumValues = map;
        int i4 = ColorUtils + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final EnumDefaultAdapter<T> withUnknownFallback(T fallbackValue) {
        int i = 2 % 2;
        EnumDefaultAdapter<T> enumDefaultAdapter = new EnumDefaultAdapter<>(this.enumType, fallbackValue, true);
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
        return enumDefaultAdapter;
    }

    @Override // com.squareup.moshi.JsonAdapter
    public final T fromJson(JsonReader reader) throws IOException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(reader, "");
        int iNextInt = reader.nextInt();
        if (!(!this.enumValues.containsKey(Integer.valueOf(iNextInt)))) {
            int i4 = ColorUtils + 55;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            T t = this.enumValues.get(Integer.valueOf(iNextInt));
            int i6 = IsEnabledMessage + 123;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return t;
        }
        String path = reader.getPath();
        if (this.useFallbackValue) {
            return this.fallbackValue;
        }
        String name = this.enumType.getName();
        StringBuilder sb = new StringBuilder("Unknown value of enum ");
        sb.append(name);
        sb.append(" (");
        sb.append(iNextInt);
        sb.append(") at path ");
        sb.append(path);
        throw new JsonDataException(sb.toString());
    }

    public final void toJson(JsonWriter writer, T value) throws IOException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(writer, "");
        if (value == null) {
            throw new NullPointerException("value was null! Wrap in .nullSafe() to write nullable values.");
        }
        int i4 = ColorUtils + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        writer.value(Integer.valueOf(value.ordinal()));
    }

    public final String toString() {
        int i = 2 % 2;
        String name = this.enumType.getName();
        StringBuilder sb = new StringBuilder("EnumJsonAdapter(");
        sb.append(name);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/servicecore/api/EnumDefaultAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ EnumDefaultAdapter(Class cls, Enum r2, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, r2, z);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
