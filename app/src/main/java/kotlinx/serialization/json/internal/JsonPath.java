package kotlinx.serialization.json.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.StructureKind;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\u0006R\u0016\u0010\f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u001e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lkotlinx/serialization/json/internal/JsonPath;", "", "<init>", "()V", "", "ColorUtils", "()Ljava/lang/String;", "", "ColorUtilsCompanion", "toString", "", "I", "IsEnabledMessage", "", "[Ljava/lang/Object;", "FlutterError", "", "IsEnabledMessageCompanion", "[I", "Tombstone"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JsonPath {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Object[] FlutterError = new Object[8];
    int[] IsEnabledMessageCompanion;

    public JsonPath() {
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        this.IsEnabledMessageCompanion = iArr;
        this.IsEnabledMessage = -1;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/serialization/json/internal/JsonPath$Tombstone;", "", "<init>", "()V"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class Tombstone {
        public static final Tombstone INSTANCE = new Tombstone();

        private Tombstone() {
        }
    }

    public final String ColorUtils() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.IsEnabledMessage;
        for (int i2 = 0; i2 < i + 1; i2++) {
            Object obj = this.FlutterError[i2];
            if (obj instanceof SerialDescriptor) {
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                if (Intrinsics.areEqual(serialDescriptor.getIsEnabledMessageCompanion(), StructureKind.LIST.INSTANCE)) {
                    if (this.IsEnabledMessageCompanion[i2] != -1) {
                        sb.append("[");
                        sb.append(this.IsEnabledMessageCompanion[i2]);
                        sb.append("]");
                    }
                } else {
                    int i3 = this.IsEnabledMessageCompanion[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(serialDescriptor.IsEnabledMessage(i3));
                    }
                }
            } else if (obj != Tombstone.INSTANCE) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    final void ColorUtilsCompanion() {
        int i = this.IsEnabledMessage * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.FlutterError, i);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        this.FlutterError = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.IsEnabledMessageCompanion, i);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "");
        this.IsEnabledMessageCompanion = iArrCopyOf;
    }

    public final String toString() {
        return ColorUtils();
    }
}
