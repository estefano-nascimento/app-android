package kotlinx.serialization.json;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.internal.StringOpsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\r8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lkotlinx/serialization/json/JsonLiteral;", "Lkotlinx/serialization/json/JsonPrimitive;", "", "p0", "", "p1", "<init>", "(Ljava/lang/Object;Z)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage", "FlutterError", "Z", "ColorUtilsCompanion"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JsonLiteral extends JsonPrimitive {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final String IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonLiteral(Object obj, boolean z) {
        super(null);
        Intrinsics.checkNotNullParameter(obj, "");
        this.ColorUtilsCompanion = z;
        this.IsEnabledMessage = obj.toString();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || !Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(getClass()), Reflection.getOrCreateKotlinClass(p0.getClass()))) {
            return false;
        }
        JsonLiteral jsonLiteral = (JsonLiteral) p0;
        return this.ColorUtilsCompanion == jsonLiteral.ColorUtilsCompanion && Intrinsics.areEqual(this.IsEnabledMessage, jsonLiteral.IsEnabledMessage);
    }

    public final int hashCode() {
        return (UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion) * 31) + this.IsEnabledMessage.hashCode();
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    public final String toString() {
        if (this.ColorUtilsCompanion) {
            StringBuilder sb = new StringBuilder();
            StringOpsKt.IsEnabledMessageCompanion(sb, this.IsEnabledMessage);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            return string;
        }
        return this.IsEnabledMessage;
    }

    @Override // kotlinx.serialization.json.JsonPrimitive
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final String getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
