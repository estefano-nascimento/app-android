package kotlinx.serialization.encoding;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u000b\u0010\u0018J%\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0017¢\u0006\u0004\b\u0010\u0010\u0019J\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0007\u0010\u001bJ%\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u001a¢\u0006\u0004\b\u0007\u0010\u001cJ\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000b\u0010\u001dJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u001eJ\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u0015\u0010 J%\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u001f¢\u0006\u0004\b\u0015\u0010!J\u0017\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\"J\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0007\u0010#J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010$J%\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010%J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020&H\u0016¢\u0006\u0004\b\u0013\u0010'J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020&¢\u0006\u0004\b\u000b\u0010(J\u000f\u0010\u0007\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0007\u0010\u0004JA\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010**\u00020)2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000+2\b\u0010,\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000b\u0010-J;\u0010\u0015\u001a\u00020\n\"\u0004\b\u0000\u0010*2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000+2\u0006\u0010,\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010-J\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020.H\u0016¢\u0006\u0004\b\u0010\u0010/J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020.¢\u0006\u0004\b\u000b\u00100J\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0006\u001a\u000201H\u0016¢\u0006\u0004\b\u0007\u00102J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u000201¢\u0006\u0004\b\u000b\u00103J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020)H\u0016¢\u0006\u0004\b\u000b\u00104J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u00105"}, d2 = {"Lkotlinx/serialization/encoding/AbstractEncoder;", "Lkotlinx/serialization/encoding/Encoder;", "Lkotlinx/serialization/encoding/CompositeEncoder;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "p0", "FlutterError", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeEncoder;", "", "", "ColorUtils", "(Z)V", "", "p1", "p2", "IsEnabledMessage", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V", "", "IsEnabledMessageCompanion", "(B)V", "ColorUtilsCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IB)V", "", "(C)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IC)V", "", "(D)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ID)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V", "", "(F)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Lkotlinx/serialization/encoding/Encoder;", "(I)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;II)V", "", "(J)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IJ)V", "", "T", "Lkotlinx/serialization/SerializationStrategy;", "p3", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "", "(S)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IS)V", "", "(Ljava/lang/String;)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V", "(Ljava/lang/Object;)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
public abstract class AbstractEncoder implements Encoder, CompositeEncoder {
    @Override // kotlinx.serialization.encoding.Encoder
    public final CompositeEncoder ColorUtilsCompanion(SerialDescriptor serialDescriptor) {
        return Encoder.DefaultImpls.ColorUtilsCompanion(this, serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    @ExperimentalSerializationApi
    public final <T> void ColorUtilsCompanion(SerializationStrategy<? super T> serializationStrategy, T t) {
        Encoder.DefaultImpls.ColorUtilsCompanion(this, serializationStrategy, t);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public <T> void FlutterError(SerializationStrategy<? super T> serializationStrategy, T t) {
        Encoder.DefaultImpls.FlutterError(this, serializationStrategy, t);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    @ExperimentalSerializationApi
    public boolean IsEnabledMessage(SerialDescriptor serialDescriptor) {
        return CompositeEncoder.DefaultImpls.FlutterError(serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    @ExperimentalSerializationApi
    public final void IsEnabledMessageCompanion() {
        Encoder.DefaultImpls.IsEnabledMessageCompanion();
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public CompositeEncoder FlutterError(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return this;
    }

    public void ColorUtils(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        StringBuilder sb = new StringBuilder("Non-serializable ");
        sb.append(Reflection.getOrCreateKotlinClass(p0.getClass()));
        sb.append(" is not supported by ");
        sb.append(Reflection.getOrCreateKotlinClass(getClass()));
        sb.append(" encoder");
        throw new SerializationException(sb.toString());
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void FlutterError() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void ColorUtils(boolean p0) {
        ColorUtils(Boolean.valueOf(p0));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void IsEnabledMessageCompanion(byte p0) {
        ColorUtils(Byte.valueOf(p0));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void IsEnabledMessage(short p0) {
        ColorUtils(Short.valueOf(p0));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void ColorUtilsCompanion(int p0) {
        ColorUtils(Integer.valueOf(p0));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void IsEnabledMessageCompanion(long p0) {
        ColorUtils(Long.valueOf(p0));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void ColorUtilsCompanion(float p0) {
        ColorUtils(Float.valueOf(p0));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void FlutterError(double p0) {
        ColorUtils(Double.valueOf(p0));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void ColorUtils(char p0) {
        ColorUtils(Character.valueOf(p0));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void FlutterError(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(p0);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void IsEnabledMessage(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(Integer.valueOf(p1));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public Encoder IsEnabledMessageCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return this;
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void IsEnabledMessage(SerialDescriptor p0, int p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(p0, p1);
        ColorUtils(p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void ColorUtilsCompanion(SerialDescriptor p0, int p1, byte p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(p0, p1);
        IsEnabledMessageCompanion(p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void ColorUtils(SerialDescriptor p0, int p1, short p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(p0, p1);
        IsEnabledMessage(p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void IsEnabledMessageCompanion(SerialDescriptor p0, int p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(p0, p1);
        ColorUtilsCompanion(p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void ColorUtils(SerialDescriptor p0, int p1, long p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(p0, p1);
        IsEnabledMessageCompanion(p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void ColorUtilsCompanion(SerialDescriptor p0, int p1, float p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(p0, p1);
        ColorUtilsCompanion(p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void FlutterError(SerialDescriptor p0, int p1, double p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(p0, p1);
        FlutterError(p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void IsEnabledMessage(SerialDescriptor p0, int p1, char p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(p0, p1);
        ColorUtils(p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void ColorUtils(SerialDescriptor p0, int p1, String p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        ColorUtils(p0, p1);
        FlutterError(p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final Encoder FlutterError(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(p0, p1);
        return IsEnabledMessageCompanion(p0.ColorUtilsCompanion(p1));
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final <T> void ColorUtilsCompanion(SerialDescriptor p0, int p1, SerializationStrategy<? super T> p2, T p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        ColorUtils(p0, p1);
        FlutterError(p2, p3);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public <T> void ColorUtils(SerialDescriptor p0, int p1, SerializationStrategy<? super T> p2, T p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        ColorUtils(p0, p1);
        Encoder.DefaultImpls.ColorUtilsCompanion(this, p2, p3);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public void ColorUtils(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }

    public boolean ColorUtils(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return true;
    }
}
