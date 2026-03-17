package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.NamedValueDecoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonDecoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b2\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\rH$¢\u0006\u0004\b\u000e\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00162\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0016¢\u0006\u0004\b\u000e\u0010\u0018J\u0017\u0010\u000b\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000b\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0004\u001a\u00020\rH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\rH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0004\u001a\u00020\rH\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0004\u001a\u00020\rH\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0004\u001a\u00020\rH\u0014¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010\u0004\u001a\u00020\rH\u0014¢\u0006\u0004\b*\u0010+J\u0017\u0010\u0014\u001a\u00020,2\u0006\u0010\u0004\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0014\u0010-J\u0017\u0010\u000e\u001a\u00020.2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010/J\u0017\u00101\u001a\u0002002\u0006\u0010\u0004\u001a\u00020\rH\u0004¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u0010\u0004\u001a\u00020\rH\u0002¢\u0006\u0004\b4\u00105J\u001b\u0010\u000e\u001a\u000206*\u0002002\u0006\u0010\u0004\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u00107R\u0014\u00104\u001a\u0002088\u0004X\u0084\u0004¢\u0006\u0006\n\u0004\b\u001e\u00109R\u001a\u0010\u000e\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010\u000b\u001a\u00020=8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u001a\u0010\u001b\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b4\u0010@\u001a\u0004\bA\u0010\u0012\u0082\u0001\u0003BCD"}, d2 = {"Lkotlinx/serialization/json/internal/AbstractJsonTreeDecoder;", "Lkotlinx/serialization/internal/NamedValueDecoder;", "Lkotlinx/serialization/json/JsonDecoder;", "Lkotlinx/serialization/json/Json;", "p0", "Lkotlinx/serialization/json/JsonElement;", "p1", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/JsonElement;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/encoding/CompositeDecoder;", "FlutterError", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;", "", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;", "WakelockPlusApiCodec", "()Lkotlinx/serialization/json/JsonElement;", "", "Messages_gKt", "()Z", "T", "Lkotlinx/serialization/DeserializationStrategy;", "(Lkotlinx/serialization/DeserializationStrategy;)Ljava/lang/Object;", "(Ljava/lang/String;)Z", "", "ColorUtilsCompanion", "(Ljava/lang/String;)B", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)C", "", "WakelockPlusApiCompanion", "(Ljava/lang/String;)D", "", "ToggleMessage", "(Ljava/lang/String;)F", "", "WakelockPlusApi", "(Ljava/lang/String;)I", "", "ToggleMessageCompanion", "(Ljava/lang/String;)J", "", "(Ljava/lang/String;)S", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "Lkotlinx/serialization/json/JsonPrimitive;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "(Ljava/lang/String;)Lkotlinx/serialization/json/JsonPrimitive;", "", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/lang/Void;", "Lkotlinx/serialization/json/JsonLiteral;", "(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;)Lkotlinx/serialization/json/JsonLiteral;", "Lkotlinx/serialization/json/JsonConfiguration;", "Lkotlinx/serialization/json/JsonConfiguration;", "Lkotlinx/serialization/json/Json;", "WakelockPlusApiCompanioncodec2", "()Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/modules/SerializersModule;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lkotlinx/serialization/modules/SerializersModule;", "Lkotlinx/serialization/json/JsonElement;", "ICustomTabsCallbackDefault", "Lkotlinx/serialization/json/internal/JsonPrimitiveDecoder;", "Lkotlinx/serialization/json/internal/JsonTreeDecoder;", "Lkotlinx/serialization/json/internal/JsonTreeListDecoder;"}, k = 1, mv = {1, 7, 1}, xi = 48)
abstract class AbstractJsonTreeDecoder extends NamedValueDecoder implements JsonDecoder {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Json ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final JsonElement ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    protected final JsonConfiguration IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: avoid collision after fix types in other method */
    protected abstract JsonElement ColorUtils2(String p0);

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final /* synthetic */ Decoder IsEnabledMessage(String str, SerialDescriptor serialDescriptor) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        if (StreamingJsonEncoderKt.IsEnabledMessageCompanion(serialDescriptor)) {
            return new JsonDecoderForUnsignedTypes(new StringJsonLexer(WakelockPlusApiCompanionExternalSyntheticLambda0(str2).getIsEnabledMessage()), this.ColorUtils);
        }
        return super.IsEnabledMessage(str2, serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final /* synthetic */ int IsEnabledMessageCompanion(String str, SerialDescriptor serialDescriptor) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        return JsonNamesMapKt.IsEnabledMessage(serialDescriptor, this.ColorUtils, WakelockPlusApiCompanionExternalSyntheticLambda0(str2).getIsEnabledMessage(), "");
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final /* synthetic */ boolean WakelockPlusApi(String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        return ColorUtils2(str2) != JsonNull.INSTANCE;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder
    public final /* synthetic */ String WakelockPlusApiCompanion(String str) {
        JsonElement colorUtilsCompanion;
        JsonElement colorUtilsCompanion2;
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        JsonPrimitive jsonPrimitiveWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(str2);
        if (!this.ColorUtils.ColorUtils.Messages_gKt && !ColorUtils(jsonPrimitiveWakelockPlusApiCompanionExternalSyntheticLambda0, "string").ColorUtilsCompanion) {
            StringBuilder sb = new StringBuilder("String literal for key '");
            sb.append(str2);
            sb.append("' should be quoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.");
            String string = sb.toString();
            String strAa_ = aa_();
            if (strAa_ == null || (colorUtilsCompanion2 = ColorUtils2(strAa_)) == null) {
                colorUtilsCompanion2 = getColorUtilsCompanion();
            }
            throw JsonExceptionsKt.IsEnabledMessageCompanion(-1, string, colorUtilsCompanion2.toString());
        }
        if (!(jsonPrimitiveWakelockPlusApiCompanionExternalSyntheticLambda0 instanceof JsonNull)) {
            return jsonPrimitiveWakelockPlusApiCompanionExternalSyntheticLambda0.getIsEnabledMessage();
        }
        String strAa_2 = aa_();
        if (strAa_2 == null || (colorUtilsCompanion = ColorUtils2(strAa_2)) == null) {
            colorUtilsCompanion = getColorUtilsCompanion();
        }
        throw JsonExceptionsKt.IsEnabledMessageCompanion(-1, "Unexpected 'null' value instead of string literal", colorUtilsCompanion.toString());
    }

    private AbstractJsonTreeDecoder(Json json, JsonElement jsonElement) {
        this.ColorUtils = json;
        this.ColorUtilsCompanion = jsonElement;
        this.IsEnabledMessage = json.ColorUtils;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public final <T> T ColorUtils(DeserializationStrategy<T> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        return (T) PolymorphicKt.IsEnabledMessage(this, p0);
    }

    private JsonPrimitive WakelockPlusApiCompanionExternalSyntheticLambda0(String p0) {
        JsonElement colorUtilsCompanion;
        Intrinsics.checkNotNullParameter(p0, "");
        JsonElement jsonElementColorUtils2 = ColorUtils2(p0);
        JsonPrimitive jsonPrimitive = jsonElementColorUtils2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElementColorUtils2 : null;
        if (jsonPrimitive != null) {
            return jsonPrimitive;
        }
        StringBuilder sb = new StringBuilder("Expected JsonPrimitive at ");
        sb.append(p0);
        sb.append(", found ");
        sb.append(jsonElementColorUtils2);
        String string = sb.toString();
        String strAa_ = aa_();
        if (strAa_ == null || (colorUtilsCompanion = ColorUtils2(strAa_)) == null) {
            colorUtilsCompanion = getColorUtilsCompanion();
        }
        throw JsonExceptionsKt.IsEnabledMessageCompanion(-1, string, colorUtilsCompanion.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: FlutterError, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean IsEnabledMessage(String p0) {
        JsonElement colorUtilsCompanion;
        Intrinsics.checkNotNullParameter(p0, "");
        JsonPrimitive jsonPrimitiveWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(p0);
        if (!this.ColorUtils.ColorUtils.Messages_gKt && ColorUtils(jsonPrimitiveWakelockPlusApiCompanionExternalSyntheticLambda0, "boolean").ColorUtilsCompanion) {
            StringBuilder sb = new StringBuilder("Boolean literal for key '");
            sb.append(p0);
            sb.append("' should be unquoted.\nUse 'isLenient = true' in 'Json {}` builder to accept non-compliant JSON.");
            String string = sb.toString();
            String strAa_ = aa_();
            if (strAa_ == null || (colorUtilsCompanion = ColorUtils2(strAa_)) == null) {
                colorUtilsCompanion = getColorUtilsCompanion();
            }
            throw JsonExceptionsKt.IsEnabledMessageCompanion(-1, string, colorUtilsCompanion.toString());
        }
        try {
            Boolean boolFlutterError = JsonElementKt.FlutterError(jsonPrimitiveWakelockPlusApiCompanionExternalSyntheticLambda0);
            if (boolFlutterError != null) {
                return boolFlutterError.booleanValue();
            }
            throw new IllegalArgumentException();
        } catch (IllegalArgumentException unused) {
            IsEnabledMessage2("boolean");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte FlutterError(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            int iMessages_gKt = JsonElementKt.Messages_gKt(WakelockPlusApiCompanionExternalSyntheticLambda0(p0));
            Byte bValueOf = (-128 > iMessages_gKt || iMessages_gKt > 127) ? null : Byte.valueOf((byte) iMessages_gKt);
            if (bValueOf == null) {
                IsEnabledMessage2("byte");
                throw new KotlinNothingValueException();
            }
            return bValueOf.byteValue();
        } catch (IllegalArgumentException unused) {
            IsEnabledMessage2("byte");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: Messages_gKt, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public short ToggleMessage(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            int iMessages_gKt = JsonElementKt.Messages_gKt(WakelockPlusApiCompanionExternalSyntheticLambda0(p0));
            Short shValueOf = (-32768 > iMessages_gKt || iMessages_gKt > 32767) ? null : Short.valueOf((short) iMessages_gKt);
            if (shValueOf == null) {
                IsEnabledMessage2("short");
                throw new KotlinNothingValueException();
            }
            return shValueOf.shortValue();
        } catch (IllegalArgumentException unused) {
            IsEnabledMessage2("short");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: WakelockPlusApi, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public int Messages_gKt(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            return JsonElementKt.Messages_gKt(WakelockPlusApiCompanionExternalSyntheticLambda0(p0));
        } catch (IllegalArgumentException unused) {
            IsEnabledMessage2("int");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    public long ToggleMessageCompanion(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            return JsonElementKt.ToggleMessage(WakelockPlusApiCompanionExternalSyntheticLambda0(p0));
        } catch (IllegalArgumentException unused) {
            IsEnabledMessage2("long");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: ToggleMessage, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public float ColorUtilsCompanion(String p0) {
        JsonElement colorUtilsCompanion;
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            float fIsEnabledMessageCompanion = JsonElementKt.IsEnabledMessageCompanion(WakelockPlusApiCompanionExternalSyntheticLambda0(p0));
            if (this.ColorUtils.ColorUtils.IsEnabledMessageCompanion || !(Float.isInfinite(fIsEnabledMessageCompanion) || Float.isNaN(fIsEnabledMessageCompanion))) {
                return fIsEnabledMessageCompanion;
            }
            Float fValueOf = Float.valueOf(fIsEnabledMessageCompanion);
            String strAa_ = aa_();
            if (strAa_ == null || (colorUtilsCompanion = ColorUtils2(strAa_)) == null) {
                colorUtilsCompanion = getColorUtilsCompanion();
            }
            throw JsonExceptionsKt.IsEnabledMessage(fValueOf, p0, colorUtilsCompanion.toString());
        } catch (IllegalArgumentException unused) {
            IsEnabledMessage2("float");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public double IsEnabledMessageCompanion(String p0) {
        JsonElement colorUtilsCompanion;
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            double dIsEnabledMessage = JsonElementKt.IsEnabledMessage(WakelockPlusApiCompanionExternalSyntheticLambda0(p0));
            if (this.ColorUtils.ColorUtils.IsEnabledMessageCompanion || !(Double.isInfinite(dIsEnabledMessage) || Double.isNaN(dIsEnabledMessage))) {
                return dIsEnabledMessage;
            }
            Double dValueOf = Double.valueOf(dIsEnabledMessage);
            String strAa_ = aa_();
            if (strAa_ == null || (colorUtilsCompanion = ColorUtils2(strAa_)) == null) {
                colorUtilsCompanion = getColorUtilsCompanion();
            }
            throw JsonExceptionsKt.IsEnabledMessage(dValueOf, p0, colorUtilsCompanion.toString());
        } catch (IllegalArgumentException unused) {
            IsEnabledMessage2("double");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public char ColorUtils(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            return StringsKt.single(WakelockPlusApiCompanionExternalSyntheticLambda0(p0).getIsEnabledMessage());
        } catch (IllegalArgumentException unused) {
            IsEnabledMessage2("char");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: avoid collision after fix types in other method */
    private final Void IsEnabledMessage2(String p0) {
        JsonElement colorUtilsCompanion;
        StringBuilder sb = new StringBuilder("Failed to parse '");
        sb.append(p0);
        sb.append('\'');
        String string = sb.toString();
        String strAa_ = aa_();
        if (strAa_ == null || (colorUtilsCompanion = ColorUtils2(strAa_)) == null) {
            colorUtilsCompanion = getColorUtilsCompanion();
        }
        throw JsonExceptionsKt.IsEnabledMessageCompanion(-1, string, colorUtilsCompanion.toString());
    }

    private static JsonLiteral ColorUtils(JsonPrimitive jsonPrimitive, String str) {
        JsonLiteral jsonLiteral = jsonPrimitive instanceof JsonLiteral ? (JsonLiteral) jsonPrimitive : null;
        if (jsonLiteral != null) {
            return jsonLiteral;
        }
        StringBuilder sb = new StringBuilder("Unexpected 'null' when ");
        sb.append(str);
        sb.append(" was expected");
        throw JsonExceptionsKt.ColorUtils(-1, sb.toString());
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public CompositeDecoder FlutterError(SerialDescriptor p0) {
        JsonElement colorUtilsCompanion;
        CompositeDecoder jsonTreeMapDecoder;
        Intrinsics.checkNotNullParameter(p0, "");
        String strAa_ = aa_();
        if (strAa_ == null || (colorUtilsCompanion = ColorUtils2(strAa_)) == null) {
            colorUtilsCompanion = getColorUtilsCompanion();
        }
        SerialKind wakelockPlusApiCompanion = p0.getWakelockPlusApiCompanion();
        if (!Intrinsics.areEqual(wakelockPlusApiCompanion, StructureKind.LIST.INSTANCE) && !(wakelockPlusApiCompanion instanceof PolymorphicKind)) {
            if (Intrinsics.areEqual(wakelockPlusApiCompanion, StructureKind.MAP.INSTANCE)) {
                Json json = this.ColorUtils;
                SerialDescriptor serialDescriptorIsEnabledMessage = WriteModeKt.IsEnabledMessage(p0.ColorUtilsCompanion(0), json.FlutterError);
                SerialKind wakelockPlusApiCompanion2 = serialDescriptorIsEnabledMessage.getWakelockPlusApiCompanion();
                if (!(wakelockPlusApiCompanion2 instanceof PrimitiveKind) && !Intrinsics.areEqual(wakelockPlusApiCompanion2, SerialKind.ENUM.INSTANCE)) {
                    if (!json.ColorUtils.ColorUtilsCompanion) {
                        throw JsonExceptionsKt.FlutterError(serialDescriptorIsEnabledMessage);
                    }
                    Json json2 = this.ColorUtils;
                    if (colorUtilsCompanion instanceof JsonArray) {
                        jsonTreeMapDecoder = new JsonTreeListDecoder(json2, (JsonArray) colorUtilsCompanion);
                    } else {
                        StringBuilder sb = new StringBuilder("Expected ");
                        sb.append(Reflection.getOrCreateKotlinClass(JsonArray.class));
                        sb.append(" as the serialized body of ");
                        sb.append(p0.getWakelockPlusApiCompanionExternalSyntheticLambda1());
                        sb.append(", but had ");
                        sb.append(Reflection.getOrCreateKotlinClass(colorUtilsCompanion.getClass()));
                        throw JsonExceptionsKt.ColorUtils(-1, sb.toString());
                    }
                } else {
                    Json json3 = this.ColorUtils;
                    if (colorUtilsCompanion instanceof JsonObject) {
                        jsonTreeMapDecoder = new JsonTreeMapDecoder(json3, (JsonObject) colorUtilsCompanion);
                    } else {
                        StringBuilder sb2 = new StringBuilder("Expected ");
                        sb2.append(Reflection.getOrCreateKotlinClass(JsonObject.class));
                        sb2.append(" as the serialized body of ");
                        sb2.append(p0.getWakelockPlusApiCompanionExternalSyntheticLambda1());
                        sb2.append(", but had ");
                        sb2.append(Reflection.getOrCreateKotlinClass(colorUtilsCompanion.getClass()));
                        throw JsonExceptionsKt.ColorUtils(-1, sb2.toString());
                    }
                }
                return jsonTreeMapDecoder;
            }
            Json json4 = this.ColorUtils;
            if (colorUtilsCompanion instanceof JsonObject) {
                return new JsonTreeDecoder(json4, (JsonObject) colorUtilsCompanion, null, null, 12, null);
            }
            StringBuilder sb3 = new StringBuilder("Expected ");
            sb3.append(Reflection.getOrCreateKotlinClass(JsonObject.class));
            sb3.append(" as the serialized body of ");
            sb3.append(p0.getWakelockPlusApiCompanionExternalSyntheticLambda1());
            sb3.append(", but had ");
            sb3.append(Reflection.getOrCreateKotlinClass(colorUtilsCompanion.getClass()));
            throw JsonExceptionsKt.ColorUtils(-1, sb3.toString());
        }
        Json json5 = this.ColorUtils;
        if (colorUtilsCompanion instanceof JsonArray) {
            return new JsonTreeListDecoder(json5, (JsonArray) colorUtilsCompanion);
        }
        StringBuilder sb4 = new StringBuilder("Expected ");
        sb4.append(Reflection.getOrCreateKotlinClass(JsonArray.class));
        sb4.append(" as the serialized body of ");
        sb4.append(p0.getWakelockPlusApiCompanionExternalSyntheticLambda1());
        sb4.append(", but had ");
        sb4.append(Reflection.getOrCreateKotlinClass(colorUtilsCompanion.getClass()));
        throw JsonExceptionsKt.ColorUtils(-1, sb4.toString());
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    public final JsonElement WakelockPlusApiCodec() {
        JsonElement jsonElementColorUtils2;
        String strAa_ = aa_();
        return (strAa_ == null || (jsonElementColorUtils2 = ColorUtils2(strAa_)) == null) ? getColorUtilsCompanion() : jsonElementColorUtils2;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder
    public boolean Messages_gKt() {
        JsonElement colorUtilsCompanion;
        String strAa_ = aa_();
        if (strAa_ == null || (colorUtilsCompanion = ColorUtils2(strAa_)) == null) {
            colorUtilsCompanion = getColorUtilsCompanion();
        }
        return !(colorUtilsCompanion instanceof JsonNull);
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1 */
    public final SerializersModule getIsEnabledMessage() {
        return this.ColorUtils.FlutterError;
    }

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from getter */
    public JsonElement getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // kotlinx.serialization.json.JsonDecoder
    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final Json getColorUtils() {
        return this.ColorUtils;
    }

    @Override // kotlinx.serialization.internal.TaggedDecoder, kotlinx.serialization.encoding.CompositeDecoder
    public void ColorUtils(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
    }

    @Override // kotlinx.serialization.internal.NamedValueDecoder
    public final String ColorUtils(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        return p1;
    }

    public /* synthetic */ AbstractJsonTreeDecoder(Json json, JsonElement jsonElement, DefaultConstructorMarker defaultConstructorMarker) {
        this(json, jsonElement);
    }
}
