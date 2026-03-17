package kotlinx.serialization.json.internal;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.AbstractDecoder;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.internal.JsonPath;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0001LB1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u0010\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u0010\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\u0019\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010\u0013\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010$J\u000f\u0010%\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0012H\u0016¢\u0006\u0004\b-\u0010\u0014J\u0011\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b/\u00100J=\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u001012\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u001d2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u0000022\b\u0010\n\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0016\u00103J#\u0010!\u001a\u00028\u0000\"\u0004\b\u0000\u001012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u000002H\u0016¢\u0006\u0004\b!\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010!\u001a\u00020;2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010<R\u0014\u0010!\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010>R\u0016\u0010\u0019\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010?R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010@R\u0016\u0010\u0013\u001a\u0004\u0018\u00010A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010BR\u0017\u0010\u0010\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u001e\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010\u001e\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010FR\u0014\u0010%\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b/\u0010GR\u001a\u0010/\u001a\u00020H8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b+\u0010I\u001a\u0004\bJ\u0010K"}, d2 = {"Lkotlinx/serialization/json/internal/StreamingJsonDecoder;", "Lkotlinx/serialization/json/JsonDecoder;", "Lkotlinx/serialization/encoding/AbstractDecoder;", "Lkotlinx/serialization/json/Json;", "p0", "Lkotlinx/serialization/json/internal/WriteMode;", "p1", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "p2", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "p3", "Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;", "p4", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/internal/WriteMode;Lkotlinx/serialization/json/internal/AbstractJsonLexer;Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;)V", "Lkotlinx/serialization/encoding/CompositeDecoder;", "FlutterError", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;", "", "IsEnabledMessageCompanion", "()Z", "", "IsEnabledMessage", "()B", "", "ColorUtilsCompanion", "()C", "", "()D", "", "WakelockPlusApiCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "", "ColorUtils", "()F", "Lkotlinx/serialization/encoding/Decoder;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;", "WakelockPlusApi", "()I", "Lkotlinx/serialization/json/JsonElement;", "WakelockPlusApiCodec", "()Lkotlinx/serialization/json/JsonElement;", "", "ToggleMessageCompanion", "()J", "Messages_gKt", "", "ToggleMessage", "()Ljava/lang/Void;", "T", "Lkotlinx/serialization/DeserializationStrategy;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;)Ljava/lang/Object;", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "", "ArtificialStackFrames", "()S", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Ljava/lang/String;", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Lkotlinx/serialization/json/JsonConfiguration;", "Lkotlinx/serialization/json/JsonConfiguration;", "I", "Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;", "Lkotlinx/serialization/json/internal/JsonElementMarker;", "Lkotlinx/serialization/json/internal/JsonElementMarker;", "Lkotlinx/serialization/json/Json;", "WakelockPlusApiCompanioncodec2", "()Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "Lkotlinx/serialization/json/internal/WriteMode;", "Lkotlinx/serialization/modules/SerializersModule;", "Lkotlinx/serialization/modules/SerializersModule;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lkotlinx/serialization/modules/SerializersModule;", "DiscriminatorHolder"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class StreamingJsonDecoder extends AbstractDecoder implements JsonDecoder {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final AbstractJsonLexer WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final JsonConfiguration ColorUtils;
    private DiscriminatorHolder IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final WriteMode WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SerializersModule ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final JsonElementMarker IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Json FlutterError;

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final Void ToggleMessage() {
        return null;
    }

    public StreamingJsonDecoder(Json json, WriteMode writeMode, AbstractJsonLexer abstractJsonLexer, SerialDescriptor serialDescriptor, DiscriminatorHolder discriminatorHolder) {
        Intrinsics.checkNotNullParameter(json, "");
        Intrinsics.checkNotNullParameter(writeMode, "");
        Intrinsics.checkNotNullParameter(abstractJsonLexer, "");
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        this.FlutterError = json;
        this.WakelockPlusApi = writeMode;
        this.WakelockPlusApiCompanion = abstractJsonLexer;
        this.ToggleMessage = json.FlutterError;
        this.ColorUtilsCompanion = -1;
        this.IsEnabledMessage = discriminatorHolder;
        JsonConfiguration jsonConfiguration = json.ColorUtils;
        this.ColorUtils = jsonConfiguration;
        this.IsEnabledMessageCompanion = jsonConfiguration.ToggleMessage ? null : new JsonElementMarker(serialDescriptor);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/serialization/json/internal/StreamingJsonDecoder$DiscriminatorHolder;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class DiscriminatorHolder {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public String ColorUtilsCompanion;

        public DiscriminatorHolder(String str) {
            this.ColorUtilsCompanion = str;
        }
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    public final JsonElement WakelockPlusApiCodec() {
        return new JsonTreeReader(this.FlutterError.ColorUtils, this.WakelockPlusApiCompanion).IsEnabledMessageCompanion();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final <T> T ColorUtils(DeserializationStrategy<T> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            if ((p0 instanceof AbstractPolymorphicSerializer) && !this.FlutterError.ColorUtils.WakelockPlusApiCompanioncodec2) {
                String strIsEnabledMessage = PolymorphicKt.IsEnabledMessage(p0.getIsEnabledMessage(), this.FlutterError);
                String strColorUtilsCompanion = this.WakelockPlusApiCompanion.ColorUtilsCompanion(strIsEnabledMessage, this.ColorUtils.Messages_gKt);
                DeserializationStrategy<? extends T> deserializationStrategyFlutterError = strColorUtilsCompanion != null ? ((AbstractPolymorphicSerializer) p0).FlutterError(this, strColorUtilsCompanion) : null;
                if (deserializationStrategyFlutterError == null) {
                    return (T) PolymorphicKt.IsEnabledMessage(this, p0);
                }
                this.IsEnabledMessage = new DiscriminatorHolder(strIsEnabledMessage);
                return deserializationStrategyFlutterError.deserialize(this);
            }
            return p0.deserialize(this);
        } catch (MissingFieldException e) {
            List<String> list = e.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder();
            sb.append(e.getMessage());
            sb.append(" at path: ");
            sb.append(this.WakelockPlusApiCompanion.IsEnabledMessage.ColorUtils());
            throw new MissingFieldException(list, sb.toString(), e);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final CompositeDecoder FlutterError(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        WriteMode writeModeIsEnabledMessage = WriteModeKt.IsEnabledMessage(this.FlutterError, p0);
        JsonPath jsonPath = this.WakelockPlusApiCompanion.IsEnabledMessage;
        Intrinsics.checkNotNullParameter(p0, "");
        int i = jsonPath.IsEnabledMessage + 1;
        jsonPath.IsEnabledMessage = i;
        if (i == jsonPath.FlutterError.length) {
            jsonPath.ColorUtilsCompanion();
        }
        jsonPath.FlutterError[i] = p0;
        this.WakelockPlusApiCompanion.IsEnabledMessage(writeModeIsEnabledMessage.FlutterError);
        if (this.WakelockPlusApiCompanion.WakelockPlusApiCompanioncodec2() != 4) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[writeModeIsEnabledMessage.ordinal()];
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                return new StreamingJsonDecoder(this.FlutterError, writeModeIsEnabledMessage, this.WakelockPlusApiCompanion, p0, this.IsEnabledMessage);
            }
            return (this.WakelockPlusApi == writeModeIsEnabledMessage && this.FlutterError.ColorUtils.ToggleMessage) ? this : new StreamingJsonDecoder(this.FlutterError, writeModeIsEnabledMessage, this.WakelockPlusApiCompanion, p0, this.IsEnabledMessage);
        }
        AbstractJsonLexer.FlutterError(this.WakelockPlusApiCompanion, "Unexpected leading comma", 0, null, 6);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public final <T> T IsEnabledMessage(SerialDescriptor p0, int p1, DeserializationStrategy<T> p2, T p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        boolean z = this.WakelockPlusApi == WriteMode.MAP && (p1 & 1) == 0;
        if (z) {
            JsonPath jsonPath = this.WakelockPlusApiCompanion.IsEnabledMessage;
            int[] iArr = jsonPath.IsEnabledMessageCompanion;
            int i = jsonPath.IsEnabledMessage;
            if (iArr[i] == -2) {
                jsonPath.FlutterError[i] = JsonPath.Tombstone.INSTANCE;
            }
        }
        T t = (T) super.IsEnabledMessage(p0, p1, p2, p3);
        if (z) {
            JsonPath jsonPath2 = this.WakelockPlusApiCompanion.IsEnabledMessage;
            int[] iArr2 = jsonPath2.IsEnabledMessageCompanion;
            int i2 = jsonPath2.IsEnabledMessage;
            if (iArr2[i2] != -2) {
                int i3 = i2 + 1;
                jsonPath2.IsEnabledMessage = i3;
                if (i3 == jsonPath2.FlutterError.length) {
                    jsonPath2.ColorUtilsCompanion();
                }
            }
            Object[] objArr = jsonPath2.FlutterError;
            int i4 = jsonPath2.IsEnabledMessage;
            objArr[i4] = t;
            jsonPath2.IsEnabledMessageCompanion[i4] = -2;
        }
        return t;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01df  */
    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int WakelockPlusApiCompanion(kotlinx.serialization.descriptors.SerialDescriptor r18) {
        /*
            Method dump skipped, instruction units count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.StreamingJsonDecoder.WakelockPlusApiCompanion(kotlinx.serialization.descriptors.SerialDescriptor):int");
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final byte IsEnabledMessage() {
        long jToggleMessage = this.WakelockPlusApiCompanion.ToggleMessage();
        byte b = (byte) jToggleMessage;
        if (jToggleMessage == b) {
            return b;
        }
        AbstractJsonLexer abstractJsonLexer = this.WakelockPlusApiCompanion;
        StringBuilder sb = new StringBuilder("Failed to parse byte for input '");
        sb.append(jToggleMessage);
        sb.append('\'');
        AbstractJsonLexer.FlutterError(abstractJsonLexer, sb.toString(), 0, null, 6);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final short ArtificialStackFrames() {
        long jToggleMessage = this.WakelockPlusApiCompanion.ToggleMessage();
        short s = (short) jToggleMessage;
        if (jToggleMessage == s) {
            return s;
        }
        AbstractJsonLexer abstractJsonLexer = this.WakelockPlusApiCompanion;
        StringBuilder sb = new StringBuilder("Failed to parse short for input '");
        sb.append(jToggleMessage);
        sb.append('\'');
        AbstractJsonLexer.FlutterError(abstractJsonLexer, sb.toString(), 0, null, 6);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final int WakelockPlusApi() {
        long jToggleMessage = this.WakelockPlusApiCompanion.ToggleMessage();
        int i = (int) jToggleMessage;
        if (jToggleMessage == i) {
            return i;
        }
        AbstractJsonLexer abstractJsonLexer = this.WakelockPlusApiCompanion;
        StringBuilder sb = new StringBuilder("Failed to parse int for input '");
        sb.append(jToggleMessage);
        sb.append('\'');
        AbstractJsonLexer.FlutterError(abstractJsonLexer, sb.toString(), 0, null, 6);
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final long ToggleMessageCompanion() {
        return this.WakelockPlusApiCompanion.ToggleMessage();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final char ColorUtilsCompanion() {
        String strMessages_gKt = this.WakelockPlusApiCompanion.Messages_gKt();
        if (strMessages_gKt.length() != 1) {
            AbstractJsonLexer abstractJsonLexer = this.WakelockPlusApiCompanion;
            StringBuilder sb = new StringBuilder("Expected single char, but got '");
            sb.append(strMessages_gKt);
            sb.append('\'');
            AbstractJsonLexer.FlutterError(abstractJsonLexer, sb.toString(), 0, null, 6);
            throw new KotlinNothingValueException();
        }
        return strMessages_gKt.charAt(0);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final Decoder IsEnabledMessageCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return StreamingJsonEncoderKt.IsEnabledMessageCompanion(p0) ? new JsonDecoderForUnsignedTypes(this.WakelockPlusApiCompanion, this.FlutterError) : super.IsEnabledMessageCompanion(p0);
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final int ColorUtilsCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Json json = this.FlutterError;
        String strWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0();
        StringBuilder sb = new StringBuilder(" at path ");
        sb.append(this.WakelockPlusApiCompanion.IsEnabledMessage.ColorUtils());
        return JsonNamesMapKt.IsEnabledMessage(p0, json, strWakelockPlusApiCompanionExternalSyntheticLambda0, sb.toString());
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final float ColorUtils() {
        AbstractJsonLexer abstractJsonLexer = this.WakelockPlusApiCompanion;
        String strMessages_gKt = abstractJsonLexer.Messages_gKt();
        try {
            float f = Float.parseFloat(strMessages_gKt);
            if (this.FlutterError.ColorUtils.IsEnabledMessageCompanion || !(Float.isInfinite(f) || Float.isNaN(f))) {
                return f;
            }
            JsonExceptionsKt.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, Float.valueOf(f));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            StringBuilder sb = new StringBuilder("Failed to parse type 'float' for input '");
            sb.append(strMessages_gKt);
            sb.append('\'');
            AbstractJsonLexer.FlutterError(abstractJsonLexer, sb.toString(), 0, null, 6);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final double FlutterError() {
        AbstractJsonLexer abstractJsonLexer = this.WakelockPlusApiCompanion;
        String strMessages_gKt = abstractJsonLexer.Messages_gKt();
        try {
            double d = Double.parseDouble(strMessages_gKt);
            if (this.FlutterError.ColorUtils.IsEnabledMessageCompanion || !(Double.isInfinite(d) || Double.isNaN(d))) {
                return d;
            }
            JsonExceptionsKt.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, Double.valueOf(d));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            StringBuilder sb = new StringBuilder("Failed to parse type 'double' for input '");
            sb.append(strMessages_gKt);
            sb.append('\'');
            AbstractJsonLexer.FlutterError(abstractJsonLexer, sb.toString(), 0, null, 6);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final boolean IsEnabledMessageCompanion() {
        if (this.ColorUtils.Messages_gKt) {
            return this.WakelockPlusApiCompanion.ColorUtils();
        }
        return this.WakelockPlusApiCompanion.FlutterError();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final boolean Messages_gKt() {
        JsonElementMarker jsonElementMarker = this.IsEnabledMessageCompanion;
        return (jsonElementMarker == null || !jsonElementMarker.ColorUtilsCompanion) && this.WakelockPlusApiCompanion._BOUNDARY();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final String WakelockPlusApiCompanionExternalSyntheticLambda0() {
        if (this.ColorUtils.Messages_gKt) {
            return this.WakelockPlusApiCompanion.WakelockPlusApiCompanion();
        }
        AbstractJsonLexer abstractJsonLexer = this.WakelockPlusApiCompanion;
        if (abstractJsonLexer.ColorUtilsCompanion != null) {
            String str = abstractJsonLexer.ColorUtilsCompanion;
            Intrinsics.checkNotNull(str);
            abstractJsonLexer.ColorUtilsCompanion = null;
            return str;
        }
        return abstractJsonLexer.ColorUtilsCompanion();
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public final void ColorUtils(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.FlutterError.ColorUtils.WakelockPlusApiCompanion && p0.getToggleMessageCompanion() == 0) {
            while (WakelockPlusApiCompanion(p0) != -1) {
            }
        }
        this.WakelockPlusApiCompanion.IsEnabledMessage(this.WakelockPlusApi.IsEnabledMessageCompanion);
        JsonPath jsonPath = this.WakelockPlusApiCompanion.IsEnabledMessage;
        int i = jsonPath.IsEnabledMessage;
        int[] iArr = jsonPath.IsEnabledMessageCompanion;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            jsonPath.IsEnabledMessage = i - 1;
        }
        int i2 = jsonPath.IsEnabledMessage;
        if (i2 != -1) {
            jsonPath.IsEnabledMessage = i2 - 1;
        }
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final SerializersModule getIsEnabledMessage() {
        return this.ToggleMessage;
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WriteMode.values().length];
            try {
                iArr[WriteMode.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WriteMode.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WriteMode.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WriteMode.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final Json getColorUtils() {
        return this.FlutterError;
    }
}
