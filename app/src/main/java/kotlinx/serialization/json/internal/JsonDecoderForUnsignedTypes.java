package kotlinx.serialization.json.internal;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.UStringsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.AbstractDecoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u001a\u0010\t\u001a\u00020\u00198\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d"}, d2 = {"Lkotlinx/serialization/json/internal/JsonDecoderForUnsignedTypes;", "Lkotlinx/serialization/encoding/AbstractDecoder;", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "p0", "Lkotlinx/serialization/json/Json;", "p1", "<init>", "(Lkotlinx/serialization/json/internal/AbstractJsonLexer;Lkotlinx/serialization/json/Json;)V", "", "IsEnabledMessage", "()B", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "WakelockPlusApiCompanion", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "WakelockPlusApi", "()I", "", "ToggleMessageCompanion", "()J", "", "ArtificialStackFrames", "()S", "Lkotlinx/serialization/json/internal/AbstractJsonLexer;", "FlutterError", "Lkotlinx/serialization/modules/SerializersModule;", "IsEnabledMessageCompanion", "Lkotlinx/serialization/modules/SerializersModule;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lkotlinx/serialization/modules/SerializersModule;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JsonDecoderForUnsignedTypes extends AbstractDecoder {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AbstractJsonLexer FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SerializersModule IsEnabledMessage;

    public JsonDecoderForUnsignedTypes(AbstractJsonLexer abstractJsonLexer, Json json) {
        Intrinsics.checkNotNullParameter(abstractJsonLexer, "");
        Intrinsics.checkNotNullParameter(json, "");
        this.FlutterError = abstractJsonLexer;
        this.IsEnabledMessage = json.FlutterError;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public final int WakelockPlusApiCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        throw new IllegalStateException("unsupported".toString());
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final int WakelockPlusApi() {
        AbstractJsonLexer abstractJsonLexer = this.FlutterError;
        String strMessages_gKt = abstractJsonLexer.Messages_gKt();
        try {
            return UStringsKt.toUInt(strMessages_gKt);
        } catch (IllegalArgumentException unused) {
            StringBuilder sb = new StringBuilder("Failed to parse type 'UInt' for input '");
            sb.append(strMessages_gKt);
            sb.append('\'');
            AbstractJsonLexer.FlutterError(abstractJsonLexer, sb.toString(), 0, null, 6);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final long ToggleMessageCompanion() {
        AbstractJsonLexer abstractJsonLexer = this.FlutterError;
        String strMessages_gKt = abstractJsonLexer.Messages_gKt();
        try {
            return UStringsKt.toULong(strMessages_gKt);
        } catch (IllegalArgumentException unused) {
            StringBuilder sb = new StringBuilder("Failed to parse type 'ULong' for input '");
            sb.append(strMessages_gKt);
            sb.append('\'');
            AbstractJsonLexer.FlutterError(abstractJsonLexer, sb.toString(), 0, null, 6);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final byte IsEnabledMessage() {
        AbstractJsonLexer abstractJsonLexer = this.FlutterError;
        String strMessages_gKt = abstractJsonLexer.Messages_gKt();
        try {
            return UStringsKt.toUByte(strMessages_gKt);
        } catch (IllegalArgumentException unused) {
            StringBuilder sb = new StringBuilder("Failed to parse type 'UByte' for input '");
            sb.append(strMessages_gKt);
            sb.append('\'');
            AbstractJsonLexer.FlutterError(abstractJsonLexer, sb.toString(), 0, null, 6);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public final short ArtificialStackFrames() {
        AbstractJsonLexer abstractJsonLexer = this.FlutterError;
        String strMessages_gKt = abstractJsonLexer.Messages_gKt();
        try {
            return UStringsKt.toUShort(strMessages_gKt);
        } catch (IllegalArgumentException unused) {
            StringBuilder sb = new StringBuilder("Failed to parse type 'UShort' for input '");
            sb.append(strMessages_gKt);
            sb.append('\'');
            AbstractJsonLexer.FlutterError(abstractJsonLexer, sb.toString(), 0, null, 6);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final SerializersModule getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
