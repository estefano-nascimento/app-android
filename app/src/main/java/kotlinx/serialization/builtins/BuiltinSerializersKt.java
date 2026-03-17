package kotlinx.serialization.builtins;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.time.Duration;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.BooleanArraySerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.ByteArraySerializer;
import kotlinx.serialization.internal.ByteSerializer;
import kotlinx.serialization.internal.CharArraySerializer;
import kotlinx.serialization.internal.CharSerializer;
import kotlinx.serialization.internal.DoubleArraySerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlinx.serialization.internal.DurationSerializer;
import kotlinx.serialization.internal.FloatArraySerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.IntArraySerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.LongArraySerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.MapEntrySerializer;
import kotlinx.serialization.internal.NullableSerializer;
import kotlinx.serialization.internal.PairSerializer;
import kotlinx.serialization.internal.ReferenceArraySerializer;
import kotlinx.serialization.internal.ShortArraySerializer;
import kotlinx.serialization.internal.ShortSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.internal.TripleSerializer;
import kotlinx.serialization.internal.UByteArraySerializer;
import kotlinx.serialization.internal.UByteSerializer;
import kotlinx.serialization.internal.UIntArraySerializer;
import kotlinx.serialization.internal.UIntSerializer;
import kotlinx.serialization.internal.ULongArraySerializer;
import kotlinx.serialization.internal.ULongSerializer;
import kotlinx.serialization.internal.UShortArraySerializer;
import kotlinx.serialization.internal.UShortSerializer;
import kotlinx.serialization.internal.UnitSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010&\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u0017\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001aM\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0002*\u0004\u0018\u00018\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\u0004\b\b\u0010\f\u001a\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\u0004\b\u000f\u0010\f\u001a\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\u0004\b\u0011\u0010\f\u001a\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\u0004\b\u0013\u0010\f\u001a\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005¢\u0006\u0004\b\u0015\u0010\f\u001a-\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\u0005\"\u0004\b\u0000\u0010\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u000f\u0010\u0017\u001a\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005¢\u0006\u0004\b\u0019\u0010\f\u001aG\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001c0\u0005\"\u0004\b\u0000\u0010\u001a\"\u0004\b\u0001\u0010\u001b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\b\u0010\u001d\u001aG\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001e0\u0005\"\u0004\b\u0000\u0010\u001a\"\u0004\b\u0001\u0010\u001b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0013\u0010\u001d\u001aG\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001f0\u0005\"\u0004\b\u0000\u0010\u001a\"\u0004\b\u0001\u0010\u001b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u001d\u001a-\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000 0\u0005\"\u0004\b\u0000\u0010\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u000b\u0010\u0017\u001a\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0005¢\u0006\u0004\b\"\u0010\f\u001aa\u0010\b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020'0\u0005\"\u0004\b\u0000\u0010#\"\u0004\b\u0001\u0010$\"\u0004\b\u0002\u0010%2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005¢\u0006\u0004\b\b\u0010(\u001a\u0018\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010\f\u001a\u0018\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010\f\u001a\u0018\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b.\u0010\f\u001a\u0018\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b0\u0010\f\u001a\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u0002020\u0005*\u000201¢\u0006\u0004\b\b\u00103\u001a\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002050\u0005*\u000204¢\u0006\u0004\b\u0013\u00106\u001a\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002080\u0005*\u000207¢\u0006\u0004\b\u0011\u00109\u001a\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020;0\u0005*\u00020:¢\u0006\u0004\b\b\u0010<\u001a\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020>0\u0005*\u00020=¢\u0006\u0004\b\u0011\u0010?\u001a\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020A0\u0005*\u00020@¢\u0006\u0004\b\u0013\u0010B\u001a\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020D0\u0005*\u00020C¢\u0006\u0004\b\u0013\u0010E\u001a\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020G0\u0005*\u00020F¢\u0006\u0004\b\b\u0010H\u001a\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020J0\u0005*\u00020I¢\u0006\u0004\b\u000f\u0010K\u001a\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020M0\u0005*\u00020Lø\u0001\u0000¢\u0006\u0004\b\u000f\u0010N\u001a\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020P0\u0005*\u00020Oø\u0001\u0000¢\u0006\u0004\b\u000b\u0010Q\u001a\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020S0\u0005*\u00020Rø\u0001\u0000¢\u0006\u0004\b\u000f\u0010T\u001a\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020V0\u0005*\u00020Uø\u0001\u0000¢\u0006\u0004\b\u0013\u0010W\u001a\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020X0\u0005*\u00020X¢\u0006\u0004\b\u0013\u0010Y\u001a\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020[0\u0005*\u00020Zø\u0001\u0000¢\u0006\u0004\b\b\u0010\\\"-\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00058G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"", "T", "E", "Lkotlin/reflect/KClass;", "p0", "Lkotlinx/serialization/KSerializer;", "p1", "", "IsEnabledMessageCompanion", "(Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "", "IsEnabledMessage", "()Lkotlinx/serialization/KSerializer;", "", "", "ColorUtils", "", "ColorUtilsCompanion", "", "FlutterError", "", "ToggleMessage", "", "(Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "", "Messages_gKt", "K", "V", "", "(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "", "Lkotlin/Pair;", "", "", "WakelockPlusApi", "A", "B", CoreConstants.Wrapper.Type.CORDOVA, "p2", "Lkotlin/Triple;", "(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "Lkotlin/UByteArray;", "WakelockPlusApiCompanion", "Lkotlin/UIntArray;", "ToggleMessageCompanion", "Lkotlin/ULongArray;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lkotlin/UShortArray;", "WakelockPlusApiCompanioncodec2", "Lkotlin/Boolean$Companion;", "", "(Lkotlin/jvm/internal/BooleanCompanionObject;)Lkotlinx/serialization/KSerializer;", "Lkotlin/Byte$Companion;", "", "(Lkotlin/jvm/internal/ByteCompanionObject;)Lkotlinx/serialization/KSerializer;", "Lkotlin/Char$Companion;", "", "(Lkotlin/jvm/internal/CharCompanionObject;)Lkotlinx/serialization/KSerializer;", "Lkotlin/Double$Companion;", "", "(Lkotlin/jvm/internal/DoubleCompanionObject;)Lkotlinx/serialization/KSerializer;", "Lkotlin/Float$Companion;", "", "(Lkotlin/jvm/internal/FloatCompanionObject;)Lkotlinx/serialization/KSerializer;", "Lkotlin/Int$Companion;", "", "(Lkotlin/jvm/internal/IntCompanionObject;)Lkotlinx/serialization/KSerializer;", "Lkotlin/Long$Companion;", "", "(Lkotlin/jvm/internal/LongCompanionObject;)Lkotlinx/serialization/KSerializer;", "Lkotlin/Short$Companion;", "", "(Lkotlin/jvm/internal/ShortCompanionObject;)Lkotlinx/serialization/KSerializer;", "Lkotlin/String$Companion;", "", "(Lkotlin/jvm/internal/StringCompanionObject;)Lkotlinx/serialization/KSerializer;", "Lkotlin/UByte$Companion;", "Lkotlin/UByte;", "(Lkotlin/UByte$Companion;)Lkotlinx/serialization/KSerializer;", "Lkotlin/UInt$Companion;", "Lkotlin/UInt;", "(Lkotlin/UInt$Companion;)Lkotlinx/serialization/KSerializer;", "Lkotlin/ULong$Companion;", "Lkotlin/ULong;", "(Lkotlin/ULong$Companion;)Lkotlinx/serialization/KSerializer;", "Lkotlin/UShort$Companion;", "Lkotlin/UShort;", "(Lkotlin/UShort$Companion;)Lkotlinx/serialization/KSerializer;", "", "(Lkotlin/Unit;)Lkotlinx/serialization/KSerializer;", "Lkotlin/time/Duration$Companion;", "Lkotlin/time/Duration;", "(Lkotlin/time/Duration$Companion;)Lkotlinx/serialization/KSerializer;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class BuiltinSerializersKt {
    public static final <T> KSerializer<T> FlutterError(KSerializer<T> kSerializer) {
        Intrinsics.checkNotNullParameter(kSerializer, "");
        return !kSerializer.getIsEnabledMessage().WakelockPlusApiCompanion() ? new NullableSerializer(kSerializer) : kSerializer;
    }

    public static final <K, V> KSerializer<Pair<K, V>> ColorUtils(KSerializer<K> kSerializer, KSerializer<V> kSerializer2) {
        Intrinsics.checkNotNullParameter(kSerializer, "");
        Intrinsics.checkNotNullParameter(kSerializer2, "");
        return new PairSerializer(kSerializer, kSerializer2);
    }

    public static final <K, V> KSerializer<Map.Entry<K, V>> IsEnabledMessageCompanion(KSerializer<K> kSerializer, KSerializer<V> kSerializer2) {
        Intrinsics.checkNotNullParameter(kSerializer, "");
        Intrinsics.checkNotNullParameter(kSerializer2, "");
        return new MapEntrySerializer(kSerializer, kSerializer2);
    }

    public static final <A, B, C> KSerializer<Triple<A, B, C>> IsEnabledMessageCompanion(KSerializer<A> kSerializer, KSerializer<B> kSerializer2, KSerializer<C> kSerializer3) {
        Intrinsics.checkNotNullParameter(kSerializer, "");
        Intrinsics.checkNotNullParameter(kSerializer2, "");
        Intrinsics.checkNotNullParameter(kSerializer3, "");
        return new TripleSerializer(kSerializer, kSerializer2, kSerializer3);
    }

    public static final KSerializer<Character> ColorUtilsCompanion(CharCompanionObject charCompanionObject) {
        Intrinsics.checkNotNullParameter(charCompanionObject, "");
        return CharSerializer.INSTANCE;
    }

    public static final KSerializer<char[]> ColorUtils() {
        return CharArraySerializer.INSTANCE;
    }

    public static final KSerializer<Byte> FlutterError(ByteCompanionObject byteCompanionObject) {
        Intrinsics.checkNotNullParameter(byteCompanionObject, "");
        return ByteSerializer.INSTANCE;
    }

    public static final KSerializer<byte[]> IsEnabledMessageCompanion() {
        return ByteArraySerializer.INSTANCE;
    }

    @ExperimentalSerializationApi
    public static final KSerializer<UByteArray> WakelockPlusApiCompanion() {
        return UByteArraySerializer.INSTANCE;
    }

    public static final KSerializer<Short> IsEnabledMessageCompanion(ShortCompanionObject shortCompanionObject) {
        Intrinsics.checkNotNullParameter(shortCompanionObject, "");
        return ShortSerializer.INSTANCE;
    }

    public static final KSerializer<short[]> WakelockPlusApi() {
        return ShortArraySerializer.INSTANCE;
    }

    @ExperimentalSerializationApi
    public static final KSerializer<UShortArray> WakelockPlusApiCompanioncodec2() {
        return UShortArraySerializer.INSTANCE;
    }

    public static final KSerializer<Integer> FlutterError(IntCompanionObject intCompanionObject) {
        Intrinsics.checkNotNullParameter(intCompanionObject, "");
        return IntSerializer.INSTANCE;
    }

    public static final KSerializer<int[]> ToggleMessage() {
        return IntArraySerializer.INSTANCE;
    }

    @ExperimentalSerializationApi
    public static final KSerializer<UIntArray> ToggleMessageCompanion() {
        return UIntArraySerializer.INSTANCE;
    }

    public static final KSerializer<Long> FlutterError(LongCompanionObject longCompanionObject) {
        Intrinsics.checkNotNullParameter(longCompanionObject, "");
        return LongSerializer.INSTANCE;
    }

    public static final KSerializer<long[]> Messages_gKt() {
        return LongArraySerializer.INSTANCE;
    }

    @ExperimentalSerializationApi
    public static final KSerializer<ULongArray> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return ULongArraySerializer.INSTANCE;
    }

    public static final KSerializer<Float> ColorUtilsCompanion(FloatCompanionObject floatCompanionObject) {
        Intrinsics.checkNotNullParameter(floatCompanionObject, "");
        return FloatSerializer.INSTANCE;
    }

    public static final KSerializer<float[]> FlutterError() {
        return FloatArraySerializer.INSTANCE;
    }

    public static final KSerializer<Double> IsEnabledMessageCompanion(DoubleCompanionObject doubleCompanionObject) {
        Intrinsics.checkNotNullParameter(doubleCompanionObject, "");
        return DoubleSerializer.INSTANCE;
    }

    public static final KSerializer<double[]> ColorUtilsCompanion() {
        return DoubleArraySerializer.INSTANCE;
    }

    public static final KSerializer<Boolean> IsEnabledMessageCompanion(BooleanCompanionObject booleanCompanionObject) {
        Intrinsics.checkNotNullParameter(booleanCompanionObject, "");
        return BooleanSerializer.INSTANCE;
    }

    public static final KSerializer<boolean[]> IsEnabledMessage() {
        return BooleanArraySerializer.INSTANCE;
    }

    public static final KSerializer<Unit> FlutterError(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "");
        return UnitSerializer.INSTANCE;
    }

    public static final KSerializer<String> ColorUtils(StringCompanionObject stringCompanionObject) {
        Intrinsics.checkNotNullParameter(stringCompanionObject, "");
        return StringSerializer.INSTANCE;
    }

    @ExperimentalSerializationApi
    public static final <T, E extends T> KSerializer<E[]> IsEnabledMessageCompanion(KClass<T> kClass, KSerializer<E> kSerializer) {
        Intrinsics.checkNotNullParameter(kClass, "");
        Intrinsics.checkNotNullParameter(kSerializer, "");
        return new ReferenceArraySerializer(kClass, kSerializer);
    }

    public static final <T> KSerializer<List<T>> ColorUtils(KSerializer<T> kSerializer) {
        Intrinsics.checkNotNullParameter(kSerializer, "");
        return new ArrayListSerializer(kSerializer);
    }

    public static final <T> KSerializer<Set<T>> IsEnabledMessage(KSerializer<T> kSerializer) {
        Intrinsics.checkNotNullParameter(kSerializer, "");
        return new LinkedHashSetSerializer(kSerializer);
    }

    public static final <K, V> KSerializer<Map<K, V>> FlutterError(KSerializer<K> kSerializer, KSerializer<V> kSerializer2) {
        Intrinsics.checkNotNullParameter(kSerializer, "");
        Intrinsics.checkNotNullParameter(kSerializer2, "");
        return new LinkedHashMapSerializer(kSerializer, kSerializer2);
    }

    public static final KSerializer<UInt> IsEnabledMessage(UInt.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "");
        return UIntSerializer.INSTANCE;
    }

    public static final KSerializer<ULong> ColorUtils(ULong.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "");
        return ULongSerializer.INSTANCE;
    }

    public static final KSerializer<UByte> ColorUtils(UByte.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "");
        return UByteSerializer.INSTANCE;
    }

    public static final KSerializer<UShort> FlutterError(UShort.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "");
        return UShortSerializer.INSTANCE;
    }

    public static final KSerializer<Duration> IsEnabledMessageCompanion(Duration.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "");
        return DurationSerializer.INSTANCE;
    }
}
