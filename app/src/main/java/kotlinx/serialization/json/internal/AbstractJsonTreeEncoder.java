package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.encoding.AbstractEncoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.internal.NamedValueEncoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b3\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u0013J+\u0010\r\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00142\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00152\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\u001bJ\u001f\u0010\u0010\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u0010\u0010\u001eR\u0014\u0010\u0012\u001a\u00020\u001f8\u0004X\u0084\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0017\u0010\u0010\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b \u0010#R \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010$\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010&R\u0011\u0010\r\u001a\u00020'8G¢\u0006\u0006\u001a\u0004\b$\u0010(\u0082\u0001\u0003)*+"}, d2 = {"Lkotlinx/serialization/json/internal/AbstractJsonTreeEncoder;", "Lkotlinx/serialization/internal/NamedValueEncoder;", "Lkotlinx/serialization/json/JsonEncoder;", "Lkotlinx/serialization/json/Json;", "p0", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonElement;", "", "p1", "<init>", "(Lkotlinx/serialization/json/Json;Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/encoding/CompositeEncoder;", "FlutterError", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeEncoder;", "", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "IsEnabledMessageCompanion", "()V", "T", "Lkotlinx/serialization/SerializationStrategy;", "(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "WakelockPlusApiCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "ToggleMessage", "()Lkotlinx/serialization/json/JsonElement;", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;)V", "", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z", "Lkotlinx/serialization/json/JsonConfiguration;", "ColorUtilsCompanion", "Lkotlinx/serialization/json/JsonConfiguration;", "Lkotlinx/serialization/json/Json;", "()Lkotlinx/serialization/json/Json;", "ColorUtils", "Lkotlin/jvm/functions/Function1;", "Ljava/lang/String;", "Lkotlinx/serialization/modules/SerializersModule;", "()Lkotlinx/serialization/modules/SerializersModule;", "Lkotlinx/serialization/json/internal/JsonPrimitiveEncoder;", "Lkotlinx/serialization/json/internal/JsonTreeEncoder;", "Lkotlinx/serialization/json/internal/JsonTreeListEncoder;"}, k = 1, mv = {1, 7, 1}, xi = 48)
@ExperimentalSerializationApi
abstract class AbstractJsonTreeEncoder extends NamedValueEncoder implements JsonEncoder {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<JsonElement, Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    protected final JsonConfiguration IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final Json IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String ColorUtils;

    public abstract void FlutterError(String p0, JsonElement p1);

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    public final void IsEnabledMessageCompanion() {
    }

    public abstract JsonElement ToggleMessage();

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ void ColorUtils(String str, char c) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        FlutterError(str2, (JsonElement) JsonElementKt.ColorUtils(String.valueOf(c)));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ void ColorUtils(String str, String str2) {
        String str3 = str;
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str2, "");
        FlutterError(str3, (JsonElement) JsonElementKt.ColorUtils(str2));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ void ColorUtils(String str, short s) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        FlutterError(str2, (JsonElement) JsonElementKt.IsEnabledMessage(Short.valueOf(s)));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ void FlutterError(String str, Object obj) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(obj, "");
        FlutterError(str2, (JsonElement) JsonElementKt.ColorUtils(obj.toString()));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ void FlutterError(String str, SerialDescriptor serialDescriptor, int i) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        FlutterError(str2, (JsonElement) JsonElementKt.ColorUtils(serialDescriptor.IsEnabledMessage(i)));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ Encoder IsEnabledMessage(String str, SerialDescriptor serialDescriptor) {
        final String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        return StreamingJsonEncoderKt.IsEnabledMessageCompanion(serialDescriptor) ? new AbstractEncoder() { // from class: kotlinx.serialization.json.internal.AbstractJsonTreeEncoder$encodeTaggedInline$1

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final SerializersModule IsEnabledMessage;

            {
                this.IsEnabledMessage = this.FlutterError.IsEnabledMessage.FlutterError;
            }

            private void ColorUtilsCompanion(String p0) {
                Intrinsics.checkNotNullParameter(p0, "");
                this.FlutterError.FlutterError(str2, (JsonElement) new JsonLiteral(p0, false));
            }

            @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
            public final void ColorUtilsCompanion(int p0) {
                ColorUtilsCompanion(UByte$$ExternalSyntheticBackport0.m1942m(UInt.m1971constructorimpl(p0), 10));
            }

            @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
            public final void IsEnabledMessageCompanion(long p0) {
                ColorUtilsCompanion(UByte$$ExternalSyntheticBackport0.m(ULong.m2050constructorimpl(p0), 10));
            }

            @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
            public final void IsEnabledMessageCompanion(byte p0) {
                ColorUtilsCompanion(UByte.m1934toStringimpl(UByte.m1890constructorimpl(p0)));
            }

            @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
            public final void IsEnabledMessage(short p0) {
                ColorUtilsCompanion(UShort.m2201toStringimpl(UShort.m2157constructorimpl(p0)));
            }

            @Override // kotlinx.serialization.encoding.Encoder
            /* JADX INFO: renamed from: ColorUtils, reason: from getter */
            public final SerializersModule getIsEnabledMessage() {
                return this.IsEnabledMessage;
            }
        } : super.IsEnabledMessage(str2, serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ void IsEnabledMessage(String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        FlutterError(str2, (JsonElement) JsonNull.INSTANCE);
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ void IsEnabledMessage(String str, byte b) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        FlutterError(str2, (JsonElement) JsonElementKt.IsEnabledMessage(Byte.valueOf(b)));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ void IsEnabledMessage(String str, double d) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        FlutterError(str2, (JsonElement) JsonElementKt.IsEnabledMessage(Double.valueOf(d)));
        if (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion) {
            return;
        }
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            throw JsonExceptionsKt.ColorUtils(Double.valueOf(d), str2, ToggleMessage().toString());
        }
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ void IsEnabledMessage(String str, float f) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        FlutterError(str2, (JsonElement) JsonElementKt.IsEnabledMessage(Float.valueOf(f)));
        if (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion) {
            return;
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            throw JsonExceptionsKt.ColorUtils(Float.valueOf(f), str2, ToggleMessage().toString());
        }
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ void IsEnabledMessage(String str, boolean z) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        FlutterError(str2, (JsonElement) JsonElementKt.IsEnabledMessageCompanion(Boolean.valueOf(z)));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ void IsEnabledMessageCompanion(String str, int i) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        FlutterError(str2, (JsonElement) JsonElementKt.IsEnabledMessage(Integer.valueOf(i)));
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final /* synthetic */ void IsEnabledMessageCompanion(String str, long j) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "");
        FlutterError(str2, (JsonElement) JsonElementKt.IsEnabledMessage(Long.valueOf(j)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private AbstractJsonTreeEncoder(Json json, Function1<? super JsonElement, Unit> function1) {
        this.IsEnabledMessage = json;
        this.ColorUtilsCompanion = function1;
        this.IsEnabledMessageCompanion = json.ColorUtils;
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    public final void FlutterError() {
        String strAb_ = ab_();
        if (strAb_ == null) {
            this.ColorUtilsCompanion.invoke(JsonNull.INSTANCE);
        } else {
            Intrinsics.checkNotNullParameter(strAb_, "");
            FlutterError(strAb_, (JsonElement) JsonNull.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    public final <T> void FlutterError(SerializationStrategy<? super T> p0, T p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (ab_() != null || !TreeJsonEncoderKt.FlutterError(WriteModeKt.IsEnabledMessage(p0.getColorUtilsCompanion(), this.IsEnabledMessage.FlutterError))) {
            AbstractJsonTreeEncoder abstractJsonTreeEncoder = this;
            if (!(p0 instanceof AbstractPolymorphicSerializer) || abstractJsonTreeEncoder.getIsEnabledMessage().ColorUtils.WakelockPlusApiCompanioncodec2) {
                p0.serialize(abstractJsonTreeEncoder, p1);
                return;
            }
            AbstractPolymorphicSerializer abstractPolymorphicSerializer = (AbstractPolymorphicSerializer) p0;
            String strIsEnabledMessage = PolymorphicKt.IsEnabledMessage(p0.getColorUtilsCompanion(), abstractJsonTreeEncoder.getIsEnabledMessage());
            AbstractJsonTreeEncoder abstractJsonTreeEncoder2 = abstractJsonTreeEncoder;
            Intrinsics.checkNotNull(p1, "");
            SerializationStrategy serializationStrategyColorUtils = PolymorphicSerializerKt.ColorUtils(abstractPolymorphicSerializer, abstractJsonTreeEncoder2, p1);
            PolymorphicKt.ColorUtils(abstractPolymorphicSerializer, serializationStrategyColorUtils, strIsEnabledMessage);
            PolymorphicKt.ColorUtilsCompanion(serializationStrategyColorUtils.getColorUtilsCompanion().getWakelockPlusApiCompanion());
            this.ColorUtils = strIsEnabledMessage;
            serializationStrategyColorUtils.serialize(abstractJsonTreeEncoder2, p1);
            return;
        }
        JsonPrimitiveEncoder jsonPrimitiveEncoder = new JsonPrimitiveEncoder(this.IsEnabledMessage, this.ColorUtilsCompanion);
        jsonPrimitiveEncoder.FlutterError((SerializationStrategy) p0, (Object) p1);
        Intrinsics.checkNotNullParameter(p0.getColorUtilsCompanion(), "");
        jsonPrimitiveEncoder.ColorUtilsCompanion.invoke(jsonPrimitiveEncoder.ToggleMessage());
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    public final CompositeEncoder FlutterError(SerialDescriptor p0) {
        JsonTreeListEncoder jsonTreeListEncoder;
        Intrinsics.checkNotNullParameter(p0, "");
        Function1<JsonElement, Unit> function1 = ab_() == null ? this.ColorUtilsCompanion : new Function1<JsonElement, Unit>() { // from class: kotlinx.serialization.json.internal.AbstractJsonTreeEncoder$beginStructure$consumer$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(JsonElement jsonElement) {
                FlutterError(jsonElement);
                return Unit.INSTANCE;
            }

            public final void FlutterError(JsonElement jsonElement) {
                Intrinsics.checkNotNullParameter(jsonElement, "");
                AbstractJsonTreeEncoder abstractJsonTreeEncoder = this.ColorUtils;
                abstractJsonTreeEncoder.FlutterError(abstractJsonTreeEncoder.IsEnabledMessage(), jsonElement);
            }

            {
                super(1);
            }
        };
        SerialKind wakelockPlusApiCompanion = p0.getWakelockPlusApiCompanion();
        if (Intrinsics.areEqual(wakelockPlusApiCompanion, StructureKind.LIST.INSTANCE) || (wakelockPlusApiCompanion instanceof PolymorphicKind)) {
            jsonTreeListEncoder = new JsonTreeListEncoder(this.IsEnabledMessage, function1);
        } else if (!Intrinsics.areEqual(wakelockPlusApiCompanion, StructureKind.MAP.INSTANCE)) {
            jsonTreeListEncoder = new JsonTreeEncoder(this.IsEnabledMessage, function1);
        } else {
            Json json = this.IsEnabledMessage;
            SerialDescriptor serialDescriptorIsEnabledMessage = WriteModeKt.IsEnabledMessage(p0.ColorUtilsCompanion(0), json.FlutterError);
            SerialKind wakelockPlusApiCompanion2 = serialDescriptorIsEnabledMessage.getWakelockPlusApiCompanion();
            if ((wakelockPlusApiCompanion2 instanceof PrimitiveKind) || Intrinsics.areEqual(wakelockPlusApiCompanion2, SerialKind.ENUM.INSTANCE)) {
                jsonTreeListEncoder = new JsonTreeMapEncoder(this.IsEnabledMessage, function1);
            } else if (json.ColorUtils.ColorUtilsCompanion) {
                jsonTreeListEncoder = new JsonTreeListEncoder(this.IsEnabledMessage, function1);
            } else {
                throw JsonExceptionsKt.FlutterError(serialDescriptorIsEnabledMessage);
            }
        }
        String str = this.ColorUtils;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            jsonTreeListEncoder.FlutterError(str, (JsonElement) JsonElementKt.ColorUtils(p0.getWakelockPlusApiCompanionExternalSyntheticLambda1()));
            this.ColorUtils = null;
        }
        return jsonTreeListEncoder;
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder
    public final void WakelockPlusApiCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.invoke(ToggleMessage());
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: ColorUtils */
    public final SerializersModule getIsEnabledMessage() {
        return this.IsEnabledMessage.FlutterError;
    }

    @Override // kotlinx.serialization.internal.TaggedEncoder, kotlinx.serialization.encoding.CompositeEncoder
    public final boolean IsEnabledMessage(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        return this.IsEnabledMessageCompanion.IsEnabledMessage;
    }

    @Override // kotlinx.serialization.json.JsonEncoder
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final Json getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // kotlinx.serialization.internal.NamedValueEncoder
    public final String IsEnabledMessage(String p0, String p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        return p1;
    }

    public /* synthetic */ AbstractJsonTreeEncoder(Json json, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(json, function1);
    }
}
