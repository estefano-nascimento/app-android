package kotlinx.serialization.json.internal;

import com.google.maps.android.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.PolymorphicSerializerKt;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.AbstractEncoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0004\b\u000b\u0010\fB1\u0012\u0006\u0010\u0004\u001a\u00020\r\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0015\u0010\u001bJ\u0017\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u0011\u0010\u001dJ\u001f\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u0015\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010\u0018\u001a\u00020%2\u0006\u0010\u0004\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010&J\u0017\u0010#\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010'J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020(H\u0016¢\u0006\u0004\b\u0018\u0010)J\u000f\u0010\u0011\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0011\u0010*JA\u0010\u0015\u001a\u00020\u0014\"\b\b\u0000\u0010,*\u00020+2\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u001e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000-2\b\u0010\n\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0015\u0010.J+\u0010\u0011\u001a\u00020\u0014\"\u0004\b\u0000\u0010,2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000-2\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010/J\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u0004\u001a\u000200H\u0016¢\u0006\u0004\b \u00101J\u0017\u0010\u0011\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u000202H\u0016¢\u0006\u0004\b\u0011\u00103J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u00104J\u001f\u0010 \u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u00105R\u0014\u0010\u0015\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00106R\u0014\u0010#\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00108R\u0016\u0010 \u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00109R\u001a\u0010\u0011\u001a\u00020\u00058\u0017X\u0096\u0004¢\u0006\f\n\u0004\b \u0010:\u001a\u0004\b#\u0010;R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b#\u0010<R\u001e\u0010?\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010=\u001a\u00020C8\u0017X\u0097\u0004¢\u0006\f\n\u0004\bB\u0010D\u001a\u0004\b\u0015\u0010E"}, d2 = {"Lkotlinx/serialization/json/internal/StreamingJsonEncoder;", "Lkotlinx/serialization/json/JsonEncoder;", "Lkotlinx/serialization/encoding/AbstractEncoder;", "Lkotlinx/serialization/json/internal/JsonWriter;", "p0", "Lkotlinx/serialization/json/Json;", "p1", "Lkotlinx/serialization/json/internal/WriteMode;", "p2", "", "p3", "<init>", "(Lkotlinx/serialization/json/internal/JsonWriter;Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/internal/WriteMode;[Lkotlinx/serialization/json/JsonEncoder;)V", "Lkotlinx/serialization/json/internal/Composer;", "(Lkotlinx/serialization/json/internal/Composer;Lkotlinx/serialization/json/Json;Lkotlinx/serialization/json/internal/WriteMode;[Lkotlinx/serialization/json/JsonEncoder;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/encoding/CompositeEncoder;", "FlutterError", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeEncoder;", "", "", "ColorUtils", "(Z)V", "", "IsEnabledMessageCompanion", "(B)V", "", "(C)V", "", "(D)V", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "IsEnabledMessage", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V", "", "ColorUtilsCompanion", "(F)V", "Lkotlinx/serialization/encoding/Encoder;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "(I)V", "", "(J)V", "()V", "", "T", "Lkotlinx/serialization/SerializationStrategy;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "", "(S)V", "", "(Ljava/lang/String;)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Z", "Lkotlinx/serialization/json/internal/Composer;", "Lkotlinx/serialization/json/JsonConfiguration;", "Lkotlinx/serialization/json/JsonConfiguration;", "Z", "Lkotlinx/serialization/json/Json;", "()Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/json/internal/WriteMode;", "WakelockPlusApiCompanion", "[Lkotlinx/serialization/json/JsonEncoder;", "ToggleMessageCompanion", "ToggleMessage", "Ljava/lang/String;", "WakelockPlusApi", "Lkotlinx/serialization/modules/SerializersModule;", "Lkotlinx/serialization/modules/SerializersModule;", "()Lkotlinx/serialization/modules/SerializersModule;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StreamingJsonEncoder extends AbstractEncoder implements JsonEncoder {
    private final Composer ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final WriteMode IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Json FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final JsonConfiguration ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private String WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final SerializersModule WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final JsonEncoder[] ToggleMessageCompanion;

    private StreamingJsonEncoder(Composer composer, Json json, WriteMode writeMode, JsonEncoder[] jsonEncoderArr) {
        Intrinsics.checkNotNullParameter(composer, "");
        Intrinsics.checkNotNullParameter(json, "");
        Intrinsics.checkNotNullParameter(writeMode, "");
        this.ColorUtils = composer;
        this.FlutterError = json;
        this.IsEnabledMessageCompanion = writeMode;
        this.ToggleMessageCompanion = jsonEncoderArr;
        this.WakelockPlusApiCompanion = json.FlutterError;
        this.ColorUtilsCompanion = json.ColorUtils;
        int iOrdinal = writeMode.ordinal();
        if (jsonEncoderArr != null) {
            JsonEncoder jsonEncoder = jsonEncoderArr[iOrdinal];
            if (jsonEncoder == null && jsonEncoder == this) {
                return;
            }
            jsonEncoderArr[iOrdinal] = this;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StreamingJsonEncoder(JsonWriter jsonWriter, Json json, WriteMode writeMode, JsonEncoder[] jsonEncoderArr) {
        this(ComposersKt.IsEnabledMessage(jsonWriter, json), json, writeMode, jsonEncoderArr);
        Intrinsics.checkNotNullParameter(jsonWriter, "");
        Intrinsics.checkNotNullParameter(json, "");
        Intrinsics.checkNotNullParameter(writeMode, "");
        Intrinsics.checkNotNullParameter(jsonEncoderArr, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final <T> void FlutterError(SerializationStrategy<? super T> p0, T p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        StreamingJsonEncoder streamingJsonEncoder = this;
        if (!(p0 instanceof AbstractPolymorphicSerializer) || streamingJsonEncoder.getFlutterError().ColorUtils.WakelockPlusApiCompanioncodec2) {
            p0.serialize(streamingJsonEncoder, p1);
            return;
        }
        AbstractPolymorphicSerializer abstractPolymorphicSerializer = (AbstractPolymorphicSerializer) p0;
        String strIsEnabledMessage = PolymorphicKt.IsEnabledMessage(p0.getColorUtils(), streamingJsonEncoder.getFlutterError());
        StreamingJsonEncoder streamingJsonEncoder2 = streamingJsonEncoder;
        Intrinsics.checkNotNull(p1, "");
        SerializationStrategy serializationStrategyColorUtils = PolymorphicSerializerKt.ColorUtils(abstractPolymorphicSerializer, streamingJsonEncoder2, p1);
        PolymorphicKt.ColorUtils(abstractPolymorphicSerializer, serializationStrategyColorUtils, strIsEnabledMessage);
        PolymorphicKt.ColorUtilsCompanion(serializationStrategyColorUtils.getColorUtils().getWakelockPlusApiCompanion());
        this.WakelockPlusApi = strIsEnabledMessage;
        serializationStrategyColorUtils.serialize(streamingJsonEncoder2, p1);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.CompositeEncoder
    public final void ColorUtils(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion != 0) {
            this.ColorUtils.ColorUtils();
            this.ColorUtils.IsEnabledMessageCompanion();
            Composer composer = this.ColorUtils;
            composer.IsEnabledMessage.IsEnabledMessage(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder
    public final boolean ColorUtils(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        int i = WhenMappings.$EnumSwitchMapping$0[this.IsEnabledMessageCompanion.ordinal()];
        if (i != 1) {
            boolean z = false;
            if (i != 2) {
                if (i != 3) {
                    if (!this.ColorUtils.ColorUtilsCompanion) {
                        this.ColorUtils.IsEnabledMessage.IsEnabledMessage(',');
                    }
                    this.ColorUtils.IsEnabledMessageCompanion();
                    String strIsEnabledMessage = p0.IsEnabledMessage(p1);
                    Intrinsics.checkNotNullParameter(strIsEnabledMessage, "");
                    Composer composer = this.ColorUtils;
                    Intrinsics.checkNotNullParameter(strIsEnabledMessage, "");
                    composer.IsEnabledMessage.IsEnabledMessage(strIsEnabledMessage);
                    this.ColorUtils.IsEnabledMessage.IsEnabledMessage(':');
                    this.ColorUtils.FlutterError();
                } else {
                    if (p1 == 0) {
                        this.IsEnabledMessage = true;
                    }
                    if (p1 == 1) {
                        this.ColorUtils.IsEnabledMessage.IsEnabledMessage(',');
                        this.ColorUtils.FlutterError();
                        this.IsEnabledMessage = false;
                    }
                }
            } else if (this.ColorUtils.ColorUtilsCompanion) {
                this.IsEnabledMessage = true;
            } else {
                if (p1 % 2 == 0) {
                    this.ColorUtils.IsEnabledMessage.IsEnabledMessage(',');
                    this.ColorUtils.IsEnabledMessageCompanion();
                    z = true;
                } else {
                    this.ColorUtils.IsEnabledMessage.IsEnabledMessage(':');
                    this.ColorUtils.FlutterError();
                }
                this.IsEnabledMessage = z;
            }
            return true;
        }
        if (!this.ColorUtils.ColorUtilsCompanion) {
            this.ColorUtils.IsEnabledMessage.IsEnabledMessage(',');
        }
        this.ColorUtils.IsEnabledMessageCompanion();
        return true;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final Encoder IsEnabledMessageCompanion(SerialDescriptor p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        if (StreamingJsonEncoderKt.IsEnabledMessageCompanion(p0)) {
            ComposerForUnsignedNumbers composerForUnsignedNumbers = this.ColorUtils;
            if (!(composerForUnsignedNumbers instanceof ComposerForUnsignedNumbers)) {
                composerForUnsignedNumbers = new ComposerForUnsignedNumbers(composerForUnsignedNumbers.IsEnabledMessage, this.IsEnabledMessage);
            }
            return new StreamingJsonEncoder(composerForUnsignedNumbers, this.FlutterError, this.IsEnabledMessageCompanion, (JsonEncoder[]) null);
        }
        return super.IsEnabledMessageCompanion(p0);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void FlutterError() {
        Composer composer = this.ColorUtils;
        Intrinsics.checkNotNullParameter(BuildConfig.TRAVIS, "");
        composer.IsEnabledMessage.FlutterError(BuildConfig.TRAVIS);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void ColorUtils(boolean p0) {
        if (this.IsEnabledMessage) {
            String strValueOf = String.valueOf(p0);
            Intrinsics.checkNotNullParameter(strValueOf, "");
            Composer composer = this.ColorUtils;
            Intrinsics.checkNotNullParameter(strValueOf, "");
            composer.IsEnabledMessage.IsEnabledMessage(strValueOf);
            return;
        }
        this.ColorUtils.IsEnabledMessage.FlutterError(String.valueOf(p0));
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void IsEnabledMessageCompanion(byte p0) {
        if (this.IsEnabledMessage) {
            String strValueOf = String.valueOf((int) p0);
            Intrinsics.checkNotNullParameter(strValueOf, "");
            Composer composer = this.ColorUtils;
            Intrinsics.checkNotNullParameter(strValueOf, "");
            composer.IsEnabledMessage.IsEnabledMessage(strValueOf);
            return;
        }
        this.ColorUtils.ColorUtilsCompanion(p0);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void IsEnabledMessage(short p0) {
        if (this.IsEnabledMessage) {
            String strValueOf = String.valueOf((int) p0);
            Intrinsics.checkNotNullParameter(strValueOf, "");
            Composer composer = this.ColorUtils;
            Intrinsics.checkNotNullParameter(strValueOf, "");
            composer.IsEnabledMessage.IsEnabledMessage(strValueOf);
            return;
        }
        this.ColorUtils.FlutterError(p0);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void ColorUtilsCompanion(int p0) {
        if (this.IsEnabledMessage) {
            String strValueOf = String.valueOf(p0);
            Intrinsics.checkNotNullParameter(strValueOf, "");
            Composer composer = this.ColorUtils;
            Intrinsics.checkNotNullParameter(strValueOf, "");
            composer.IsEnabledMessage.IsEnabledMessage(strValueOf);
            return;
        }
        this.ColorUtils.IsEnabledMessage(p0);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void IsEnabledMessageCompanion(long p0) {
        if (this.IsEnabledMessage) {
            String strValueOf = String.valueOf(p0);
            Intrinsics.checkNotNullParameter(strValueOf, "");
            Composer composer = this.ColorUtils;
            Intrinsics.checkNotNullParameter(strValueOf, "");
            composer.IsEnabledMessage.IsEnabledMessage(strValueOf);
            return;
        }
        this.ColorUtils.ColorUtilsCompanion(p0);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void ColorUtilsCompanion(float p0) {
        if (this.IsEnabledMessage) {
            String strValueOf = String.valueOf(p0);
            Intrinsics.checkNotNullParameter(strValueOf, "");
            Composer composer = this.ColorUtils;
            Intrinsics.checkNotNullParameter(strValueOf, "");
            composer.IsEnabledMessage.IsEnabledMessage(strValueOf);
        } else {
            this.ColorUtils.IsEnabledMessage.FlutterError(String.valueOf(p0));
        }
        if (this.ColorUtilsCompanion.IsEnabledMessageCompanion) {
            return;
        }
        if (Float.isInfinite(p0) || Float.isNaN(p0)) {
            throw JsonExceptionsKt.FlutterError(Float.valueOf(p0), this.ColorUtils.IsEnabledMessage.toString());
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void FlutterError(double p0) {
        if (this.IsEnabledMessage) {
            String strValueOf = String.valueOf(p0);
            Intrinsics.checkNotNullParameter(strValueOf, "");
            Composer composer = this.ColorUtils;
            Intrinsics.checkNotNullParameter(strValueOf, "");
            composer.IsEnabledMessage.IsEnabledMessage(strValueOf);
        } else {
            this.ColorUtils.IsEnabledMessage.FlutterError(String.valueOf(p0));
        }
        if (this.ColorUtilsCompanion.IsEnabledMessageCompanion) {
            return;
        }
        if (Double.isInfinite(p0) || Double.isNaN(p0)) {
            throw JsonExceptionsKt.FlutterError(Double.valueOf(p0), this.ColorUtils.IsEnabledMessage.toString());
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void ColorUtils(char p0) {
        String strValueOf = String.valueOf(p0);
        Intrinsics.checkNotNullParameter(strValueOf, "");
        Composer composer = this.ColorUtils;
        Intrinsics.checkNotNullParameter(strValueOf, "");
        composer.IsEnabledMessage.IsEnabledMessage(strValueOf);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void FlutterError(String p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        Composer composer = this.ColorUtils;
        Intrinsics.checkNotNullParameter(p0, "");
        composer.IsEnabledMessage.IsEnabledMessage(p0);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final void IsEnabledMessage(SerialDescriptor p0, int p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        String strIsEnabledMessage = p0.IsEnabledMessage(p1);
        Intrinsics.checkNotNullParameter(strIsEnabledMessage, "");
        Composer composer = this.ColorUtils;
        Intrinsics.checkNotNullParameter(strIsEnabledMessage, "");
        composer.IsEnabledMessage.IsEnabledMessage(strIsEnabledMessage);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    public final CompositeEncoder FlutterError(SerialDescriptor p0) {
        JsonEncoder streamingJsonEncoder;
        Intrinsics.checkNotNullParameter(p0, "");
        WriteMode writeModeIsEnabledMessage = WriteModeKt.IsEnabledMessage(this.FlutterError, p0);
        if (writeModeIsEnabledMessage.FlutterError != 0) {
            this.ColorUtils.IsEnabledMessage.IsEnabledMessage(writeModeIsEnabledMessage.FlutterError);
            this.ColorUtils.ColorUtilsCompanion();
        }
        if (this.WakelockPlusApi != null) {
            this.ColorUtils.IsEnabledMessageCompanion();
            String str = this.WakelockPlusApi;
            Intrinsics.checkNotNull(str);
            Intrinsics.checkNotNullParameter(str, "");
            Composer composer = this.ColorUtils;
            Intrinsics.checkNotNullParameter(str, "");
            composer.IsEnabledMessage.IsEnabledMessage(str);
            this.ColorUtils.IsEnabledMessage.IsEnabledMessage(':');
            this.ColorUtils.FlutterError();
            String wakelockPlusApiCompanionExternalSyntheticLambda1 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda1();
            Intrinsics.checkNotNullParameter(wakelockPlusApiCompanionExternalSyntheticLambda1, "");
            Composer composer2 = this.ColorUtils;
            Intrinsics.checkNotNullParameter(wakelockPlusApiCompanionExternalSyntheticLambda1, "");
            composer2.IsEnabledMessage.IsEnabledMessage(wakelockPlusApiCompanionExternalSyntheticLambda1);
            this.WakelockPlusApi = null;
        }
        if (this.IsEnabledMessageCompanion == writeModeIsEnabledMessage) {
            return this;
        }
        JsonEncoder[] jsonEncoderArr = this.ToggleMessageCompanion;
        if (jsonEncoderArr == null || (streamingJsonEncoder = jsonEncoderArr[writeModeIsEnabledMessage.ordinal()]) == null) {
            streamingJsonEncoder = new StreamingJsonEncoder(this.ColorUtils, this.FlutterError, writeModeIsEnabledMessage, this.ToggleMessageCompanion);
        }
        return streamingJsonEncoder;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.CompositeEncoder
    public final <T> void ColorUtils(SerialDescriptor p0, int p1, SerializationStrategy<? super T> p2, T p3) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        if (p3 != null || this.ColorUtilsCompanion.ToggleMessage) {
            super.ColorUtils(p0, p1, p2, p3);
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.CompositeEncoder
    public final boolean IsEnabledMessage(SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "");
        return this.ColorUtilsCompanion.IsEnabledMessage;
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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final SerializersModule getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    @Override // kotlinx.serialization.json.JsonEncoder
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final Json getFlutterError() {
        return this.FlutterError;
    }
}
