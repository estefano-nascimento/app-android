package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u000e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u000e\u0010\u0011J\u001d\u0010\n\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0007\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0007\u0010\u0016J\u000f\u0010\u0007\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0007\u0010\u0018J\u001d\u0010\u0014\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0019J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001eJ\u0017\u0010\n\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u001d\u0010\"\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\"\u0010)J\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u000bJ\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b+\u0010,JC\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010.*\u00020-2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000/2\b\u00101\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0014\u00102J=\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010.2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\b\u00101\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000e\u00102J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u001d\u0010+\u001a\u0002032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b+\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u001d\u0010'\u001a\u0002072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b'\u0010:J\u000f\u0010;\u001a\u00020-H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010\u001c\u001a\u00020=2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010>"}, d2 = {"Lkotlinx/serialization/encoding/AbstractDecoder;", "Lkotlinx/serialization/encoding/Decoder;", "Lkotlinx/serialization/encoding/CompositeDecoder;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "p0", "FlutterError", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;", "", "IsEnabledMessageCompanion", "()Z", "", "p1", "IsEnabledMessage", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "", "()B", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)B", "", "ColorUtilsCompanion", "()C", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)C", "", "()D", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)D", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "", "ColorUtils", "()F", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;", "Messages_gKt", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Lkotlinx/serialization/encoding/Decoder;", "WakelockPlusApi", "()I", "WakelockPlusApiCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)I", "", "ToggleMessageCompanion", "()J", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)J", "", "ToggleMessage", "()Ljava/lang/Void;", "", "T", "Lkotlinx/serialization/DeserializationStrategy;", "p2", "p3", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;)Ljava/lang/Object;", "", "ArtificialStackFrames", "()S", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)S", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Ljava/lang/String;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;", "WakelockPlusApiCodec", "()Ljava/lang/Object;", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
public abstract class AbstractDecoder implements Decoder, CompositeDecoder {
    @Override // kotlinx.serialization.encoding.Decoder
    public boolean Messages_gKt() {
        return true;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Void ToggleMessage() {
        return null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public <T> T ColorUtils(DeserializationStrategy<T> deserializationStrategy) {
        return (T) Decoder.DefaultImpls.ColorUtils(this, deserializationStrategy);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final int IsEnabledMessage(SerialDescriptor serialDescriptor) {
        return CompositeDecoder.DefaultImpls.IsEnabledMessage(serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    @ExperimentalSerializationApi
    public final boolean WakelockPlusApiCompanion() {
        return CompositeDecoder.DefaultImpls.IsEnabledMessage();
    }

    private Object WakelockPlusApiCodec() {
        StringBuilder sb = new StringBuilder();
        sb.append(Reflection.getOrCreateKotlinClass(getClass()));
        sb.append(" can't retrieve untyped values");
        throw new SerializationException(sb.toString());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean IsEnabledMessageCompanion() {
        Object objWakelockPlusApiCodec = WakelockPlusApiCodec();
        Intrinsics.checkNotNull(objWakelockPlusApiCodec, "");
        return ((Boolean) objWakelockPlusApiCodec).booleanValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public byte IsEnabledMessage() {
        Object objWakelockPlusApiCodec = WakelockPlusApiCodec();
        Intrinsics.checkNotNull(objWakelockPlusApiCodec, "");
        return ((Byte) objWakelockPlusApiCodec).byteValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public short ArtificialStackFrames() {
        Object objWakelockPlusApiCodec = WakelockPlusApiCodec();
        Intrinsics.checkNotNull(objWakelockPlusApiCodec, "");
        return ((Short) objWakelockPlusApiCodec).shortValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int WakelockPlusApi() {
        Object objWakelockPlusApiCodec = WakelockPlusApiCodec();
        Intrinsics.checkNotNull(objWakelockPlusApiCodec, "");
        return ((Integer) objWakelockPlusApiCodec).intValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public long ToggleMessageCompanion() {
        Object objWakelockPlusApiCodec = WakelockPlusApiCodec();
        Intrinsics.checkNotNull(objWakelockPlusApiCodec, "");
        return ((Long) objWakelockPlusApiCodec).longValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public float ColorUtils() {
        Object objWakelockPlusApiCodec = WakelockPlusApiCodec();
        Intrinsics.checkNotNull(objWakelockPlusApiCodec, "");
        return ((Float) objWakelockPlusApiCodec).floatValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public double FlutterError() {
        Object objWakelockPlusApiCodec = WakelockPlusApiCodec();
        Intrinsics.checkNotNull(objWakelockPlusApiCodec, "");
        return ((Double) objWakelockPlusApiCodec).doubleValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public char ColorUtilsCompanion() {
        Object objWakelockPlusApiCodec = WakelockPlusApiCodec();
        Intrinsics.checkNotNull(objWakelockPlusApiCodec, "");
        return ((Character) objWakelockPlusApiCodec).charValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public String WakelockPlusApiCompanionExternalSyntheticLambda0() {
        Object objWakelockPlusApiCodec = WakelockPlusApiCodec();
        Intrinsics.checkNotNull(objWakelockPlusApiCodec, "");
        return (String) objWakelockPlusApiCodec;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int ColorUtilsCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Object objWakelockPlusApiCodec = WakelockPlusApiCodec();
        Intrinsics.checkNotNull(objWakelockPlusApiCodec, "");
        return ((Integer) objWakelockPlusApiCodec).intValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Decoder IsEnabledMessageCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return this;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public CompositeDecoder FlutterError(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return this;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final boolean IsEnabledMessage(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return IsEnabledMessageCompanion();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final byte IsEnabledMessageCompanion(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return IsEnabledMessage();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final short ToggleMessage(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return ArtificialStackFrames();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final int WakelockPlusApiCompanion(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return WakelockPlusApi();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final long WakelockPlusApi(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return ToggleMessageCompanion();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final float ColorUtils(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return ColorUtils();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final double ColorUtilsCompanion(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return FlutterError();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final char FlutterError(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return ColorUtilsCompanion();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final String ToggleMessageCompanion(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return WakelockPlusApiCompanionExternalSyntheticLambda0();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final Decoder Messages_gKt(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return IsEnabledMessageCompanion(p0.ColorUtilsCompanion(p1));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public <T> T IsEnabledMessage(SerialDescriptor p0, int p1, DeserializationStrategy<T> p2, T p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p2, "");
        return (T) ColorUtils(p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final <T> T ColorUtilsCompanion(SerialDescriptor p0, int p1, DeserializationStrategy<T> p2, T p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (!p2.getIsEnabledMessageCompanion().WakelockPlusApiCompanion() && !Messages_gKt()) {
            return (T) ToggleMessage();
        }
        Intrinsics.checkNotNullParameter(p2, "");
        return (T) ColorUtils(p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public void ColorUtils(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }
}
