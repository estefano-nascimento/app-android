package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u000f\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0012J\u001d\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\b\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\b\u0010\u0017J\r\u0010\b\u001a\u00020\u0018¢\u0006\u0004\b\b\u0010\u0019J\u001d\u0010\u0015\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u001aJ\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u001fJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010 J\u001d\u0010!\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\r¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u001d\u0010#\u001a\u00020'2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b#\u0010*J\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\fJ\u000f\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b,\u0010-JC\u0010\u0015\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u0010/*\u00020.2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u0001002\b\u00102\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0015\u00103J;\u0010\u000f\u001a\u00028\u0001\"\u0004\b\u0001\u0010/2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\f\u00101\u001a\b\u0012\u0004\u0012\u00028\u0001002\b\u00102\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u000f\u00103J\r\u00105\u001a\u000204¢\u0006\u0004\b5\u00106J\u001d\u0010,\u001a\u0002042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b,\u00107J\r\u00109\u001a\u000208¢\u0006\u0004\b9\u0010:J\u001d\u0010(\u001a\u0002082\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b(\u0010;J\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000f\u0010<J\u0017\u0010\b\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\b\u0010=J\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001d\u0010>J\u0017\u0010\u000b\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000b\u0010?J\u001f\u0010\u000b\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010@J\u0017\u0010\u0015\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0015\u0010AJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010BJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b!\u0010CJ\u0017\u0010(\u001a\u00020'2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b(\u0010DJ\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b#\u0010<J\u0017\u0010,\u001a\u0002042\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b,\u0010EJ\u0017\u0010%\u001a\u0002082\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b%\u0010FJ\u0017\u0010G\u001a\u00020.2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\bG\u0010HJ\u0017\u0010\u001d\u001a\u00020I2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010JJ\u0017\u0010K\u001a\u00020I2\u0006\u0010\u0007\u001a\u00028\u0000H\u0004¢\u0006\u0004\bK\u0010LJ+\u0010\u000f\u001a\u00028\u0001\"\u0004\b\u0001\u0010M2\u0006\u0010\u0007\u001a\u00028\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010NH\u0002¢\u0006\u0004\b\u000f\u0010OJ\u001b\u00105\u001a\u00028\u0000*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\rH$¢\u0006\u0004\b5\u0010PR\u0016\u0010\u001d\u001a\u0004\u0018\u00018\u00008EX\u0084\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010HR\u0016\u0010\u0015\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010RR\u0014\u0010\b\u001a\u00020S8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR$\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00028\u00000Vj\b\u0012\u0004\u0012\u00028\u0000`W8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010X"}, d2 = {"Lkotlinx/serialization/internal/TaggedDecoder;", "Tag", "Lkotlinx/serialization/encoding/Decoder;", "Lkotlinx/serialization/encoding/CompositeDecoder;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "p0", "FlutterError", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;", "", "IsEnabledMessageCompanion", "()Z", "", "p1", "IsEnabledMessage", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "", "()B", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)B", "", "ColorUtilsCompanion", "()C", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)C", "", "()D", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)D", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "", "ColorUtils", "()F", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;", "Messages_gKt", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Lkotlinx/serialization/encoding/Decoder;", "WakelockPlusApi", "()I", "WakelockPlusApiCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)I", "", "ToggleMessageCompanion", "()J", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)J", "", "ToggleMessage", "()Ljava/lang/Void;", "", "T", "Lkotlinx/serialization/DeserializationStrategy;", "p2", "p3", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;)Ljava/lang/Object;", "", "ArtificialStackFrames", "()S", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)S", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Ljava/lang/String;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;", "(Ljava/lang/Object;)Z", "(Ljava/lang/Object;)B", "(Ljava/lang/Object;)C", "(Ljava/lang/Object;)D", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "(Ljava/lang/Object;)F", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;", "(Ljava/lang/Object;)I", "(Ljava/lang/Object;)J", "(Ljava/lang/Object;)S", "(Ljava/lang/Object;)Ljava/lang/String;", "_BOUNDARY", "()Ljava/lang/Object;", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "WakelockPlusApiCompanioncodec2", "(Ljava/lang/Object;)V", "E", "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/Object;", "aa_", "Z", "Lkotlinx/serialization/modules/SerializersModule;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lkotlinx/serialization/modules/SerializersModule;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "Ljava/util/ArrayList;"}, k = 1, mv = {1, 7, 1}, xi = 48)
@InternalSerializationApi
public abstract class TaggedDecoder<Tag> implements Decoder, CompositeDecoder {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ArrayList<Tag> IsEnabledMessage = new ArrayList<>();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    protected abstract Tag ArtificialStackFrames(SerialDescriptor serialDescriptor, int i);

    @Override // kotlinx.serialization.encoding.Decoder
    public final Void ToggleMessage() {
        return null;
    }

    protected boolean WakelockPlusApi(Tag p0) {
        return true;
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

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1 */
    public SerializersModule getToggleMessage() {
        return SerializersModuleBuildersKt.ColorUtilsCompanion();
    }

    private Object _BOUNDARY() {
        StringBuilder sb = new StringBuilder();
        sb.append(Reflection.getOrCreateKotlinClass(getClass()));
        sb.append(" can't retrieve untyped values");
        throw new SerializationException(sb.toString());
    }

    protected boolean IsEnabledMessage(Tag p0) {
        Object obj_BOUNDARY = _BOUNDARY();
        Intrinsics.checkNotNull(obj_BOUNDARY, "");
        return ((Boolean) obj_BOUNDARY).booleanValue();
    }

    protected byte FlutterError(Tag p0) {
        Object obj_BOUNDARY = _BOUNDARY();
        Intrinsics.checkNotNull(obj_BOUNDARY, "");
        return ((Byte) obj_BOUNDARY).byteValue();
    }

    protected short ToggleMessage(Tag p0) {
        Object obj_BOUNDARY = _BOUNDARY();
        Intrinsics.checkNotNull(obj_BOUNDARY, "");
        return ((Short) obj_BOUNDARY).shortValue();
    }

    protected int Messages_gKt(Tag p0) {
        Object obj_BOUNDARY = _BOUNDARY();
        Intrinsics.checkNotNull(obj_BOUNDARY, "");
        return ((Integer) obj_BOUNDARY).intValue();
    }

    protected long ToggleMessageCompanion(Tag p0) {
        Object obj_BOUNDARY = _BOUNDARY();
        Intrinsics.checkNotNull(obj_BOUNDARY, "");
        return ((Long) obj_BOUNDARY).longValue();
    }

    protected float ColorUtilsCompanion(Tag p0) {
        Object obj_BOUNDARY = _BOUNDARY();
        Intrinsics.checkNotNull(obj_BOUNDARY, "");
        return ((Float) obj_BOUNDARY).floatValue();
    }

    protected double IsEnabledMessageCompanion(Tag p0) {
        Object obj_BOUNDARY = _BOUNDARY();
        Intrinsics.checkNotNull(obj_BOUNDARY, "");
        return ((Double) obj_BOUNDARY).doubleValue();
    }

    protected char ColorUtils(Tag p0) {
        Object obj_BOUNDARY = _BOUNDARY();
        Intrinsics.checkNotNull(obj_BOUNDARY, "");
        return ((Character) obj_BOUNDARY).charValue();
    }

    protected String WakelockPlusApiCompanion(Tag p0) {
        Object obj_BOUNDARY = _BOUNDARY();
        Intrinsics.checkNotNull(obj_BOUNDARY, "");
        return (String) obj_BOUNDARY;
    }

    protected int IsEnabledMessageCompanion(Tag p0, SerialDescriptor p1) {
        Intrinsics.checkNotNullParameter(p1, "");
        Object obj_BOUNDARY = _BOUNDARY();
        Intrinsics.checkNotNull(obj_BOUNDARY, "");
        return ((Integer) obj_BOUNDARY).intValue();
    }

    public Decoder IsEnabledMessage(Tag p0, SerialDescriptor p1) {
        Intrinsics.checkNotNullParameter(p1, "");
        this.IsEnabledMessage.add(p0);
        return this;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final Decoder IsEnabledMessageCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList<Tag> arrayList = this.IsEnabledMessage;
        Tag tagRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.ColorUtilsCompanion = true;
        return IsEnabledMessage(tagRemove, p0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.encoding.Decoder
    public boolean Messages_gKt() {
        Object objLastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) this.IsEnabledMessage);
        if (objLastOrNull == null) {
            return false;
        }
        return WakelockPlusApi(objLastOrNull);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final boolean IsEnabledMessageCompanion() {
        ArrayList<Tag> arrayList = this.IsEnabledMessage;
        Tag tagRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.ColorUtilsCompanion = true;
        return IsEnabledMessage(tagRemove);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final byte IsEnabledMessage() {
        ArrayList<Tag> arrayList = this.IsEnabledMessage;
        Tag tagRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.ColorUtilsCompanion = true;
        return FlutterError(tagRemove);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final short ArtificialStackFrames() {
        ArrayList<Tag> arrayList = this.IsEnabledMessage;
        Tag tagRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.ColorUtilsCompanion = true;
        return ToggleMessage(tagRemove);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final int WakelockPlusApi() {
        ArrayList<Tag> arrayList = this.IsEnabledMessage;
        Tag tagRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.ColorUtilsCompanion = true;
        return Messages_gKt(tagRemove);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final long ToggleMessageCompanion() {
        ArrayList<Tag> arrayList = this.IsEnabledMessage;
        Tag tagRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.ColorUtilsCompanion = true;
        return ToggleMessageCompanion(tagRemove);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final float ColorUtils() {
        ArrayList<Tag> arrayList = this.IsEnabledMessage;
        Tag tagRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.ColorUtilsCompanion = true;
        return ColorUtilsCompanion(tagRemove);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final double FlutterError() {
        ArrayList<Tag> arrayList = this.IsEnabledMessage;
        Tag tagRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.ColorUtilsCompanion = true;
        return IsEnabledMessageCompanion(tagRemove);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final char ColorUtilsCompanion() {
        ArrayList<Tag> arrayList = this.IsEnabledMessage;
        Tag tagRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.ColorUtilsCompanion = true;
        return ColorUtils(tagRemove);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final String WakelockPlusApiCompanionExternalSyntheticLambda0() {
        ArrayList<Tag> arrayList = this.IsEnabledMessage;
        Tag tagRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.ColorUtilsCompanion = true;
        return WakelockPlusApiCompanion(tagRemove);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final int ColorUtilsCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList<Tag> arrayList = this.IsEnabledMessage;
        Tag tagRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.ColorUtilsCompanion = true;
        return IsEnabledMessageCompanion(tagRemove, p0);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public CompositeDecoder FlutterError(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return this;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final boolean IsEnabledMessage(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return IsEnabledMessage(ArtificialStackFrames(p0, p1));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final byte IsEnabledMessageCompanion(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return FlutterError(ArtificialStackFrames(p0, p1));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final short ToggleMessage(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return ToggleMessage(ArtificialStackFrames(p0, p1));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final int WakelockPlusApiCompanion(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return Messages_gKt(ArtificialStackFrames(p0, p1));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final long WakelockPlusApi(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return ToggleMessageCompanion(ArtificialStackFrames(p0, p1));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final float ColorUtils(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return ColorUtilsCompanion(ArtificialStackFrames(p0, p1));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final double ColorUtilsCompanion(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return IsEnabledMessageCompanion(ArtificialStackFrames(p0, p1));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final char FlutterError(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return ColorUtils(ArtificialStackFrames(p0, p1));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final String ToggleMessageCompanion(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return WakelockPlusApiCompanion(ArtificialStackFrames(p0, p1));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final Decoder Messages_gKt(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        return IsEnabledMessage(ArtificialStackFrames(p0, p1), p0.ColorUtilsCompanion(p1));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final <T> T IsEnabledMessage(SerialDescriptor p0, int p1, final DeserializationStrategy<T> p2, final T p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        return (T) IsEnabledMessage(ArtificialStackFrames(p0, p1), new Function0<T>(this) { // from class: kotlinx.serialization.internal.TaggedDecoder$decodeSerializableElement$1
            final /* synthetic */ TaggedDecoder<Tag> IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final T invoke() {
                Decoder decoder = this.IsEnabledMessage;
                DeserializationStrategy<T> deserializationStrategy = p2;
                Intrinsics.checkNotNullParameter(deserializationStrategy, "");
                return (T) decoder.ColorUtils(deserializationStrategy);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.IsEnabledMessage = this;
            }
        });
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final <T> T ColorUtilsCompanion(SerialDescriptor p0, int p1, final DeserializationStrategy<T> p2, final T p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        return (T) IsEnabledMessage(ArtificialStackFrames(p0, p1), new Function0<T>(this) { // from class: kotlinx.serialization.internal.TaggedDecoder$decodeNullableSerializableElement$1
            final /* synthetic */ TaggedDecoder<Tag> IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final T invoke() {
                if (!this.IsEnabledMessageCompanion.Messages_gKt()) {
                    return null;
                }
                Decoder decoder = this.IsEnabledMessageCompanion;
                DeserializationStrategy<T> deserializationStrategy = p2;
                Intrinsics.checkNotNullParameter(deserializationStrategy, "");
                return (T) decoder.ColorUtils(deserializationStrategy);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.IsEnabledMessageCompanion = this;
            }
        });
    }

    private final <E> E IsEnabledMessage(Tag p0, Function0<? extends E> p1) {
        this.IsEnabledMessage.add(p0);
        E eInvoke = p1.invoke();
        if (!this.ColorUtilsCompanion) {
            ArrayList<Tag> arrayList = this.IsEnabledMessage;
            arrayList.remove(CollectionsKt.getLastIndex(arrayList));
            this.ColorUtilsCompanion = true;
        }
        this.ColorUtilsCompanion = false;
        return eInvoke;
    }

    protected final Tag aa_() {
        return (Tag) CollectionsKt.lastOrNull((List) this.IsEnabledMessage);
    }

    protected final void WakelockPlusApiCompanioncodec2(Tag p0) {
        this.IsEnabledMessage.add(p0);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public void ColorUtils(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }
}
