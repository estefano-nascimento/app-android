package kotlinx.serialization.json;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lkotlinx/serialization/json/JsonArraySerializer;", "Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/json/JsonArray;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "IsEnabledMessage", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "ColorUtils", "JsonArrayDescriptor"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JsonArraySerializer implements KSerializer<JsonArray> {
    public static final JsonArraySerializer INSTANCE = new JsonArraySerializer();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final SerialDescriptor ColorUtils = JsonArrayDescriptor.INSTANCE;

    private JsonArraySerializer() {
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final /* synthetic */ Object deserialize(Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "");
        JsonElementSerializersKt.ColorUtils(decoder);
        return new JsonArray((List) BuiltinSerializersKt.ColorUtils(JsonElementSerializer.INSTANCE).deserialize(decoder));
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final /* synthetic */ void serialize(Encoder encoder, Object obj) {
        JsonArray jsonArray = (JsonArray) obj;
        Intrinsics.checkNotNullParameter(encoder, "");
        Intrinsics.checkNotNullParameter(jsonArray, "");
        JsonElementSerializersKt.IsEnabledMessage(encoder);
        BuiltinSerializersKt.ColorUtils(JsonElementSerializer.INSTANCE).serialize(encoder, jsonArray);
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0097\u0001¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0097\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\fH\u0097\u0001¢\u0006\u0004\b\b\u0010\rJ\u0018\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0097\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0097\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\n\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\u00048\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00108WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\u0015R\u0014\u0010\n\u001a\u00020\u00108WX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0011\u001a\u00020\u00188\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019R\u001a\u0010\u001c\u001a\u00020\f8\u0017X\u0097D¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u000e\u0010\u001b"}, d2 = {"Lkotlinx/serialization/json/JsonArraySerializer$JsonArrayDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "<init>", "()V", "", "p0", "", "", "ColorUtils", "(I)Ljava/util/List;", "ColorUtilsCompanion", "(I)Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "(Ljava/lang/String;)I", "IsEnabledMessage", "(I)Ljava/lang/String;", "", "FlutterError", "(I)Z", "()Ljava/util/List;", "()I", "()Z", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "Lkotlinx/serialization/descriptors/SerialKind;", "()Lkotlinx/serialization/descriptors/SerialKind;", "Ljava/lang/String;", "()Ljava/lang/String;", "Messages_gKt"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class JsonArrayDescriptor implements SerialDescriptor {
        private final /* synthetic */ SerialDescriptor IsEnabledMessageCompanion = BuiltinSerializersKt.ColorUtils(JsonElementSerializer.INSTANCE).getIsEnabledMessageCompanion();
        public static final JsonArrayDescriptor INSTANCE = new JsonArrayDescriptor();

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private static final String Messages_gKt = "kotlinx.serialization.json.JsonArray";

        private JsonArrayDescriptor() {
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public final boolean WakelockPlusApiCompanion() {
            return this.IsEnabledMessageCompanion.WakelockPlusApiCompanion();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        /* JADX INFO: renamed from: ColorUtils */
        public final boolean getColorUtils() {
            return this.IsEnabledMessageCompanion.getColorUtils();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        @ExperimentalSerializationApi
        public final boolean FlutterError(int p0) {
            return this.IsEnabledMessageCompanion.FlutterError(p0);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        /* JADX INFO: renamed from: IsEnabledMessage */
        public final String getWakelockPlusApiCompanionExternalSyntheticLambda1() {
            return Messages_gKt;
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        /* JADX INFO: renamed from: IsEnabledMessageCompanion */
        public final SerialKind getWakelockPlusApiCompanion() {
            return this.IsEnabledMessageCompanion.getWakelockPlusApiCompanion();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        /* JADX INFO: renamed from: FlutterError */
        public final int getToggleMessageCompanion() {
            return this.IsEnabledMessageCompanion.getToggleMessageCompanion();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        @ExperimentalSerializationApi
        public final String IsEnabledMessage(int p0) {
            return this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        @ExperimentalSerializationApi
        public final int ColorUtils(String p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            return this.IsEnabledMessageCompanion.ColorUtils(p0);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        @ExperimentalSerializationApi
        public final SerialDescriptor ColorUtilsCompanion(int p0) {
            return this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        @ExperimentalSerializationApi
        public final List<Annotation> ColorUtils(int p0) {
            return this.IsEnabledMessageCompanion.ColorUtils(p0);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public final List<Annotation> ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        }
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    /* JADX INFO: renamed from: getDescriptor */
    public final SerialDescriptor getIsEnabledMessageCompanion() {
        return ColorUtils;
    }
}
