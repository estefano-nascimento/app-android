package com.appsamurai.storyly.data.managers.product;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.EnumSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002>?B\u001f\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b7\u00108BU\b\u0017\u0012\u0006\u00109\u001a\u00020\u0017\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0017\u0012\u0006\u0010*\u001a\u00020\u0002\u0012\b\u00101\u001a\u0004\u0018\u000100\u0012\b\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b7\u0010<J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bHÇ\u0001J\u000f\u0010\u000e\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0010\u001a\u00020\u000fHÆ\u0003J\t\u0010\u0011\u001a\u00020\u000fHÆ\u0003J\t\u0010\u0012\u001a\u00020\u000fHÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u000fHÆ\u0001J\t\u0010\u0016\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0018\u001a\u00020\u0017HÖ\u0001J\u0013\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u0013\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0014\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\"\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR$\u0010$\u001a\u0004\u0018\u00010\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010*\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006@"}, d2 = {"Lcom/appsamurai/storyly/data/managers/product/STRProductVariant;", "", "", "isHex", "isUrl", "self", "Lkotlinx/serialization/encoding/CompositeEncoder;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self", "copy$storyly_release", "()Lcom/appsamurai/storyly/data/managers/product/STRProductVariant;", "copy", "", "component1", "component2", "component3", "name", "value", Constants.KEY, "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getValue", "setValue", "getKey", "setKey", "order", "Ljava/lang/Integer;", "getOrder$storyly_release", "()Ljava/lang/Integer;", "setOrder$storyly_release", "(Ljava/lang/Integer;)V", "isEnabled", "Z", "isEnabled$storyly_release", "()Z", "setEnabled$storyly_release", "(Z)V", "Lcom/appsamurai/storyly/data/managers/product/d;", "sourceType", "Lcom/appsamurai/storyly/data/managers/product/d;", "getSourceType$storyly_release", "()Lcom/appsamurai/storyly/data/managers/product/d;", "setSourceType$storyly_release", "(Lcom/appsamurai/storyly/data/managers/product/d;)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen1", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZLcom/appsamurai/storyly/data/managers/product/d;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "Companion", "a", "b", "storyly_release"}, k = 1, mv = {1, 5, 1})
@Serializable
public final /* data */ class STRProductVariant {
    private boolean isEnabled;
    private String key;
    private String name;
    private Integer order;
    private d sourceType;
    private String value;

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public /* synthetic */ STRProductVariant(int i, String str, String str2, String str3, Integer num, boolean z, d dVar, SerializationConstructorMarker serializationConstructorMarker) {
        if (39 != (i & 39)) {
            PluginExceptionsKt.IsEnabledMessageCompanion(i, 39, a.a.getColorUtilsCompanion());
        }
        this.name = str;
        this.value = str2;
        this.key = str3;
        if ((i & 8) == 0) {
            this.order = null;
        } else {
            this.order = num;
        }
        if ((i & 16) == 0) {
            this.isEnabled = true;
        } else {
            this.isEnabled = z;
        }
        this.sourceType = dVar;
        this.sourceType = isHex() ? d.Color : isUrl() ? d.ImageUrl : d.Raw;
    }

    private final boolean isHex() {
        return Pattern.compile("^#(?:[0-9a-fA-F]{3}){1,2}$").matcher(this.value).matches();
    }

    private final boolean isUrl() {
        return Pattern.compile("^(https?|ftp)://[^\\s/$.?#].[^\\s]*$").matcher(this.value).matches();
    }

    @JvmStatic
    public static final void write$Self(STRProductVariant self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Intrinsics.checkNotNullParameter(self, "");
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(serialDesc, "");
        output.ColorUtils(serialDesc, 0, self.name);
        output.ColorUtils(serialDesc, 1, self.value);
        output.ColorUtils(serialDesc, 2, self.key);
        if (output.IsEnabledMessage(serialDesc) || self.order != null) {
            output.ColorUtils(serialDesc, 3, IntSerializer.INSTANCE, self.order);
        }
        if (output.IsEnabledMessage(serialDesc) || !self.isEnabled) {
            output.IsEnabledMessage(serialDesc, 4, self.isEnabled);
        }
        output.ColorUtilsCompanion(serialDesc, 5, new EnumSerializer("com.appsamurai.storyly.data.managers.product.VariantSourceType", d.values()), self.sourceType);
    }

    public final STRProductVariant copy$storyly_release() {
        STRProductVariant sTRProductVariant = new STRProductVariant(this.name, this.value, this.key);
        sTRProductVariant.setEnabled$storyly_release(getIsEnabled());
        sTRProductVariant.setSourceType$storyly_release(getSourceType());
        sTRProductVariant.setOrder$storyly_release(getOrder());
        return sTRProductVariant;
    }

    public STRProductVariant(String str, String str2, String str3) {
        d dVar;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.name = str;
        this.value = str2;
        this.key = str3;
        this.isEnabled = true;
        if (isHex()) {
            dVar = d.Color;
        } else {
            dVar = isUrl() ? d.ImageUrl : d.Raw;
        }
        this.sourceType = dVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("STRProductVariant(name=");
        sb.append(this.name);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", key=");
        sb.append(this.key);
        sb.append(')');
        return sb.toString();
    }

    public final void setValue(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.value = str;
    }

    public final void setSourceType$storyly_release(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "");
        this.sourceType = dVar;
    }

    public final void setOrder$storyly_release(Integer num) {
        this.order = num;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.name = str;
    }

    public final void setKey(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.key = str;
    }

    public final void setEnabled$storyly_release(boolean z) {
        this.isEnabled = z;
    }

    /* JADX INFO: renamed from: isEnabled$storyly_release, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final int hashCode() {
        return (((this.name.hashCode() * 31) + this.value.hashCode()) * 31) + this.key.hashCode();
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: getSourceType$storyly_release, reason: from getter */
    public final d getSourceType() {
        return this.sourceType;
    }

    /* JADX INFO: renamed from: getOrder$storyly_release, reason: from getter */
    public final Integer getOrder() {
        return this.order;
    }

    public final String getName() {
        return this.name;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof STRProductVariant)) {
            return false;
        }
        STRProductVariant sTRProductVariant = (STRProductVariant) other;
        return Intrinsics.areEqual(this.name, sTRProductVariant.name) && Intrinsics.areEqual(this.value, sTRProductVariant.value) && Intrinsics.areEqual(this.key, sTRProductVariant.key);
    }

    public final STRProductVariant copy(String name, String value, String key) {
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(key, "");
        return new STRProductVariant(name, value, key);
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public static final class a implements GeneratedSerializer<STRProductVariant> {
        public static final a a;
        public static final /* synthetic */ SerialDescriptor b;

        static {
            a aVar = new a();
            a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.appsamurai.storyly.data.managers.product.STRProductVariant", aVar, 6);
            pluginGeneratedSerialDescriptor.ColorUtils("name", false);
            pluginGeneratedSerialDescriptor.ColorUtils("value", false);
            pluginGeneratedSerialDescriptor.ColorUtils(Constants.KEY, false);
            pluginGeneratedSerialDescriptor.ColorUtils("order", true);
            pluginGeneratedSerialDescriptor.ColorUtils("isEnabled", true);
            pluginGeneratedSerialDescriptor.ColorUtils("sourceType", false);
            b = pluginGeneratedSerialDescriptor;
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] childSerializers() {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            return new KSerializer[]{stringSerializer, stringSerializer, stringSerializer, BuiltinSerializersKt.FlutterError(IntSerializer.INSTANCE), BooleanSerializer.INSTANCE, new EnumSerializer("com.appsamurai.storyly.data.managers.product.VariantSourceType", d.values())};
        }

        @Override // kotlinx.serialization.DeserializationStrategy
        public final Object deserialize(Decoder decoder) {
            boolean z;
            Object objColorUtilsCompanion;
            Object objIsEnabledMessage;
            String str;
            String str2;
            String str3;
            int i;
            Intrinsics.checkNotNullParameter(decoder, "");
            SerialDescriptor serialDescriptor = b;
            CompositeDecoder compositeDecoderFlutterError = decoder.FlutterError(serialDescriptor);
            int i2 = 1;
            if (compositeDecoderFlutterError.WakelockPlusApiCompanion()) {
                String strToggleMessageCompanion = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                String strToggleMessageCompanion2 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 1);
                String strToggleMessageCompanion3 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 2);
                objColorUtilsCompanion = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, IntSerializer.INSTANCE, null);
                boolean zIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 4);
                objIsEnabledMessage = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 5, new EnumSerializer("com.appsamurai.storyly.data.managers.product.VariantSourceType", d.values()), null);
                str = strToggleMessageCompanion;
                i = 63;
                z = zIsEnabledMessage;
                str2 = strToggleMessageCompanion3;
                str3 = strToggleMessageCompanion2;
            } else {
                boolean z2 = true;
                int i3 = 0;
                String strToggleMessageCompanion4 = null;
                Object objColorUtilsCompanion2 = null;
                String strToggleMessageCompanion5 = null;
                Object objIsEnabledMessage2 = null;
                String strToggleMessageCompanion6 = null;
                boolean zIsEnabledMessage2 = false;
                while (z2) {
                    int iWakelockPlusApiCompanion = compositeDecoderFlutterError.WakelockPlusApiCompanion(serialDescriptor);
                    switch (iWakelockPlusApiCompanion) {
                        case -1:
                            z2 = false;
                            break;
                        case 0:
                            strToggleMessageCompanion6 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 0);
                            i3 |= 1;
                            break;
                        case 1:
                            strToggleMessageCompanion4 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, i2);
                            i3 |= 2;
                            break;
                        case 2:
                            strToggleMessageCompanion5 = compositeDecoderFlutterError.ToggleMessageCompanion(serialDescriptor, 2);
                            i3 |= 4;
                            i2 = 1;
                            break;
                        case 3:
                            objColorUtilsCompanion2 = compositeDecoderFlutterError.ColorUtilsCompanion(serialDescriptor, 3, IntSerializer.INSTANCE, objColorUtilsCompanion2);
                            i3 |= 8;
                            i2 = 1;
                            break;
                        case 4:
                            zIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 4);
                            i3 |= 16;
                            i2 = 1;
                            break;
                        case 5:
                            objIsEnabledMessage2 = compositeDecoderFlutterError.IsEnabledMessage(serialDescriptor, 5, new EnumSerializer("com.appsamurai.storyly.data.managers.product.VariantSourceType", d.values()), objIsEnabledMessage2);
                            i3 |= 32;
                            i2 = 1;
                            break;
                        default:
                            throw new UnknownFieldException(iWakelockPlusApiCompanion);
                    }
                }
                z = zIsEnabledMessage2;
                objColorUtilsCompanion = objColorUtilsCompanion2;
                objIsEnabledMessage = objIsEnabledMessage2;
                str = strToggleMessageCompanion6;
                str2 = strToggleMessageCompanion5;
                str3 = strToggleMessageCompanion4;
                i = i3;
            }
            compositeDecoderFlutterError.ColorUtils(serialDescriptor);
            return new STRProductVariant(i, str, str3, str2, (Integer) objColorUtilsCompanion, z, (d) objIsEnabledMessage, null);
        }

        @Override // kotlinx.serialization.SerializationStrategy
        public final void serialize(Encoder encoder, Object obj) {
            STRProductVariant sTRProductVariant = (STRProductVariant) obj;
            Intrinsics.checkNotNullParameter(encoder, "");
            Intrinsics.checkNotNullParameter(sTRProductVariant, "");
            SerialDescriptor serialDescriptor = b;
            CompositeEncoder compositeEncoderFlutterError = encoder.FlutterError(serialDescriptor);
            STRProductVariant.write$Self(sTRProductVariant, compositeEncoderFlutterError, serialDescriptor);
            compositeEncoderFlutterError.ColorUtils(serialDescriptor);
        }

        @Override // kotlinx.serialization.internal.GeneratedSerializer
        public final KSerializer<?>[] typeParametersSerializers() {
            return GeneratedSerializer.DefaultImpls.FlutterError();
        }

        @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
        /* JADX INFO: renamed from: getDescriptor */
        public final SerialDescriptor getColorUtilsCompanion() {
            return b;
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public static /* synthetic */ STRProductVariant copy$default(STRProductVariant sTRProductVariant, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sTRProductVariant.name;
        }
        if ((i & 2) != 0) {
            str2 = sTRProductVariant.value;
        }
        if ((i & 4) != 0) {
            str3 = sTRProductVariant.key;
        }
        return sTRProductVariant.copy(str, str2, str3);
    }
}
