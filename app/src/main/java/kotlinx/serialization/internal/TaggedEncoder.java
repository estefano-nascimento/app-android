package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0018¢\u0006\u0004\b\f\u0010\u0019J%\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0018¢\u0006\u0004\b\u0011\u0010\u001aJ\u0015\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u001b¢\u0006\u0004\b\b\u0010\u001cJ%\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u001b¢\u0006\u0004\b\b\u0010\u001dJ\u001d\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u001eJ\u0015\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u001f¢\u0006\u0004\b\u0016\u0010 J%\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u001f¢\u0006\u0004\b\u0016\u0010!J\u0015\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\"J\u001d\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\b\u0010#J\u0015\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010$J%\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010%J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020&¢\u0006\u0004\b\u0014\u0010'J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020&¢\u0006\u0004\b\f\u0010(J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\b\u0010\u0005JA\u0010\f\u001a\u00020\u000b\"\b\b\u0001\u0010**\u00020)2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010+2\b\u0010,\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0004\b\f\u0010-J;\u0010\u0016\u001a\u00020\u000b\"\u0004\b\u0001\u0010*2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010+2\u0006\u0010,\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0016\u0010-J\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020.¢\u0006\u0004\b\u0011\u0010/J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020.¢\u0006\u0004\b\f\u00100J\u0015\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u000201¢\u0006\u0004\b\b\u00102J%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u000201¢\u0006\u0004\b\f\u00103J\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0011\u00104J\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0011\u00105J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\f\u00106J\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u0011\u00107J'\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\b\u00108J\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u001fH\u0014¢\u0006\u0004\b\u0011\u00109J\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010:J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0014\u0010;J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020&H\u0014¢\u0006\u0004\b\u0014\u0010<J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0011\u0010=J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020.H\u0014¢\u0006\u0004\b\f\u0010>J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u000201H\u0014¢\u0006\u0004\b\f\u0010?J\u001f\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020)H\u0014¢\u0006\u0004\b\b\u0010@J\u0017\u0010A\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\bA\u0010BJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010BJ\u000f\u0010C\u001a\u00028\u0000H\u0004¢\u0006\u0004\bC\u0010DJ\u0017\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\b\u0010=J\u001b\u0010\f\u001a\u00028\u0000*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000eH$¢\u0006\u0004\b\f\u0010ER\u0014\u0010\b\u001a\u00028\u00008EX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010DR\u0016\u0010\u0014\u001a\u0004\u0018\u00018\u00008EX\u0084\u0004¢\u0006\u0006\u001a\u0004\bF\u0010DR\u0014\u0010\f\u001a\u00020G8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010HR$\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00028\u00000Ij\b\u0012\u0004\u0012\u00028\u0000`J8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010K"}, d2 = {"Lkotlinx/serialization/internal/TaggedEncoder;", "Tag", "Lkotlinx/serialization/encoding/Encoder;", "Lkotlinx/serialization/encoding/CompositeEncoder;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "p0", "FlutterError", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeEncoder;", "", "", "ColorUtils", "(Z)V", "", "p1", "p2", "IsEnabledMessage", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V", "", "IsEnabledMessageCompanion", "(B)V", "ColorUtilsCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IB)V", "", "(C)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IC)V", "", "(D)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ID)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V", "", "(F)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Lkotlinx/serialization/encoding/Encoder;", "(I)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;II)V", "", "(J)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IJ)V", "", "T", "Lkotlinx/serialization/SerializationStrategy;", "p3", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "", "(S)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IS)V", "", "(Ljava/lang/String;)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V", "(Ljava/lang/Object;Z)V", "(Ljava/lang/Object;B)V", "(Ljava/lang/Object;C)V", "(Ljava/lang/Object;D)V", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;I)V", "(Ljava/lang/Object;F)V", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "(Ljava/lang/Object;I)V", "(Ljava/lang/Object;J)V", "(Ljava/lang/Object;)V", "(Ljava/lang/Object;S)V", "(Ljava/lang/Object;Ljava/lang/String;)V", "(Ljava/lang/Object;Ljava/lang/Object;)V", "WakelockPlusApiCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "WakelockPlusApi", "()Ljava/lang/Object;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/Object;", "ab_", "Lkotlinx/serialization/modules/SerializersModule;", "()Lkotlinx/serialization/modules/SerializersModule;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "Ljava/util/ArrayList;"}, k = 1, mv = {1, 7, 1}, xi = 48)
@InternalSerializationApi
public abstract class TaggedEncoder<Tag> implements Encoder, CompositeEncoder {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ArrayList<Tag> ColorUtilsCompanion = new ArrayList<>();

    protected abstract Tag ColorUtils(SerialDescriptor serialDescriptor, int i);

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
    public SerializersModule ColorUtils() {
        return SerializersModuleBuildersKt.ColorUtilsCompanion();
    }

    protected void FlutterError(Tag p0, Object p1) {
        Intrinsics.checkNotNullParameter(p1, "");
        StringBuilder sb = new StringBuilder("Non-serializable ");
        sb.append(Reflection.getOrCreateKotlinClass(p1.getClass()));
        sb.append(" is not supported by ");
        sb.append(Reflection.getOrCreateKotlinClass(getClass()));
        sb.append(" encoder");
        throw new SerializationException(sb.toString());
    }

    protected void IsEnabledMessage(Tag p0) {
        throw new SerializationException("null is not supported");
    }

    protected void IsEnabledMessageCompanion(Tag p0, int p1) {
        FlutterError(p0, Integer.valueOf(p1));
    }

    protected void IsEnabledMessage(Tag p0, byte p1) {
        FlutterError(p0, Byte.valueOf(p1));
    }

    protected void ColorUtils(Tag p0, short p1) {
        FlutterError(p0, Short.valueOf(p1));
    }

    protected void IsEnabledMessageCompanion(Tag p0, long p1) {
        FlutterError(p0, Long.valueOf(p1));
    }

    protected void IsEnabledMessage(Tag p0, float p1) {
        FlutterError(p0, Float.valueOf(p1));
    }

    protected void IsEnabledMessage(Tag p0, double p1) {
        FlutterError(p0, Double.valueOf(p1));
    }

    protected void IsEnabledMessage(Tag p0, boolean p1) {
        FlutterError(p0, Boolean.valueOf(p1));
    }

    protected void ColorUtils(Tag p0, char p1) {
        FlutterError(p0, Character.valueOf(p1));
    }

    protected void ColorUtils(Tag p0, String p1) {
        Intrinsics.checkNotNullParameter(p1, "");
        FlutterError(p0, p1);
    }

    protected void FlutterError(Tag p0, SerialDescriptor p1, int p2) {
        Intrinsics.checkNotNullParameter(p1, "");
        FlutterError(p0, Integer.valueOf(p2));
    }

    public Encoder IsEnabledMessage(Tag p0, SerialDescriptor p1) {
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtilsCompanion.add(p0);
        return this;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final Encoder IsEnabledMessageCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return IsEnabledMessage(WakelockPlusApi(), p0);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void IsEnabledMessageCompanion() {
        CollectionsKt.last((List) this.ColorUtilsCompanion);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void FlutterError() {
        IsEnabledMessage(WakelockPlusApi());
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void ColorUtils(boolean p0) {
        IsEnabledMessage(WakelockPlusApi(), p0);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void IsEnabledMessageCompanion(byte p0) {
        IsEnabledMessage((Object) WakelockPlusApi(), p0);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void IsEnabledMessage(short p0) {
        ColorUtils(WakelockPlusApi(), p0);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void ColorUtilsCompanion(int p0) {
        IsEnabledMessageCompanion((Object) WakelockPlusApi(), p0);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void IsEnabledMessageCompanion(long p0) {
        IsEnabledMessageCompanion(WakelockPlusApi(), p0);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void ColorUtilsCompanion(float p0) {
        IsEnabledMessage((Object) WakelockPlusApi(), p0);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void FlutterError(double p0) {
        IsEnabledMessage(WakelockPlusApi(), p0);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void ColorUtils(char p0) {
        ColorUtils(WakelockPlusApi(), p0);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void FlutterError(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(WakelockPlusApi(), p0);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void IsEnabledMessage(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        FlutterError(WakelockPlusApi(), p0, p1);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public CompositeEncoder FlutterError(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return this;
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void ColorUtils(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.ColorUtilsCompanion.isEmpty()) {
            WakelockPlusApi();
        }
        WakelockPlusApiCompanion(p0);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void IsEnabledMessage(SerialDescriptor p0, int p1, boolean p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage(ColorUtils(p0, p1), p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void ColorUtilsCompanion(SerialDescriptor p0, int p1, byte p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage((Object) ColorUtils(p0, p1), p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void ColorUtils(SerialDescriptor p0, int p1, short p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(ColorUtils(p0, p1), p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void IsEnabledMessageCompanion(SerialDescriptor p0, int p1, int p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessageCompanion((Object) ColorUtils(p0, p1), p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void ColorUtils(SerialDescriptor p0, int p1, long p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessageCompanion(ColorUtils(p0, p1), p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void ColorUtilsCompanion(SerialDescriptor p0, int p1, float p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage((Object) ColorUtils(p0, p1), p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void FlutterError(SerialDescriptor p0, int p1, double p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage(ColorUtils(p0, p1), p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void IsEnabledMessage(SerialDescriptor p0, int p1, char p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils(ColorUtils(p0, p1), p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final void ColorUtils(SerialDescriptor p0, int p1, String p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        ColorUtils(ColorUtils(p0, p1), p2);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final Encoder FlutterError(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return IsEnabledMessage(ColorUtils(p0, p1), p0.ColorUtilsCompanion(p1));
    }

    public final Tag IsEnabledMessage() {
        return (Tag) CollectionsKt.last((List) this.ColorUtilsCompanion);
    }

    protected final Tag ab_() {
        return (Tag) CollectionsKt.lastOrNull((List) this.ColorUtilsCompanion);
    }

    protected final void FlutterError(Tag p0) {
        this.ColorUtilsCompanion.add(p0);
    }

    private Tag WakelockPlusApi() {
        if (!this.ColorUtilsCompanion.isEmpty()) {
            ArrayList<Tag> arrayList = this.ColorUtilsCompanion;
            return arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        }
        throw new SerializationException("No tag in stack for requested element");
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public <T> void ColorUtils(SerialDescriptor p0, int p1, SerializationStrategy<? super T> p2, T p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.ColorUtilsCompanion.add(ColorUtils(p0, p1));
        Encoder.DefaultImpls.ColorUtilsCompanion(this, p2, p3);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    public final <T> void ColorUtilsCompanion(SerialDescriptor p0, int p1, SerializationStrategy<? super T> p2, T p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        this.ColorUtilsCompanion.add(ColorUtils(p0, p1));
        FlutterError((SerializationStrategy) p2, (Object) p3);
    }

    protected void WakelockPlusApiCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }
}
