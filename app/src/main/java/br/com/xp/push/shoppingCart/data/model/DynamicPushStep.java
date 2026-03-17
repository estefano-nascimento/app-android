package br.com.xp.push.shoppingCart.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0001HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\n"}, d2 = {"Lbr/com/xp/push/shoppingCart/data/model/DynamicPushStep;", "", "Lbr/com/xp/push/shoppingCart/data/model/DynamicPushType;", "type", "value", "<init>", "(Lbr/com/xp/push/shoppingCart/data/model/DynamicPushType;Ljava/lang/Object;)V", "component1", "()Lbr/com/xp/push/shoppingCart/data/model/DynamicPushType;", "component2", "()Ljava/lang/Object;", "copy", "(Lbr/com/xp/push/shoppingCart/data/model/DynamicPushType;Ljava/lang/Object;)Lbr/com/xp/push/shoppingCart/data/model/DynamicPushStep;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xp/push/shoppingCart/data/model/DynamicPushType;", "getType", "Ljava/lang/Object;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DynamicPushStep {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final DynamicPushType type;
    private final Object value;

    public DynamicPushStep(DynamicPushType dynamicPushType, Object obj) {
        Intrinsics.checkNotNullParameter(dynamicPushType, "");
        Intrinsics.checkNotNullParameter(obj, "");
        this.type = dynamicPushType;
        this.value = obj;
    }

    public final String toString() {
        int i = 2 % 2;
        DynamicPushType dynamicPushType = this.type;
        Object obj = this.value;
        StringBuilder sb = new StringBuilder("DynamicPushStep(type=");
        sb.append(dynamicPushType);
        sb.append(", value=");
        sb.append(obj);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.type.hashCode() * 46) - this.value.hashCode() : (this.type.hashCode() * 31) + this.value.hashCode();
        int i3 = ColorUtils + 103;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final Object getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = this.value;
        if (i3 != 0) {
            int i4 = 55 / 0;
        }
        return obj;
    }

    public final DynamicPushType getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        DynamicPushType dynamicPushType = this.type;
        int i5 = i3 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return dynamicPushType;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 121;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof DynamicPushStep)) {
            int i4 = FlutterError + 83;
            ColorUtils = i4 % 128;
            return i4 % 2 == 0;
        }
        DynamicPushStep dynamicPushStep = (DynamicPushStep) other;
        if (this.type != dynamicPushStep.type) {
            return false;
        }
        if (Intrinsics.areEqual(this.value, dynamicPushStep.value)) {
            return true;
        }
        int i5 = FlutterError + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final DynamicPushStep copy(DynamicPushType type, Object value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(value, "");
        DynamicPushStep dynamicPushStep = new DynamicPushStep(type, value);
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return dynamicPushStep;
    }

    public final Object component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        throw null;
    }

    public final DynamicPushType component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DynamicPushType dynamicPushType = this.type;
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        return dynamicPushType;
    }

    public static /* synthetic */ DynamicPushStep copy$default(DynamicPushStep dynamicPushStep, DynamicPushType dynamicPushType, Object obj, int i, Object obj2) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 71;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            dynamicPushType = dynamicPushStep.type;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 115;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            obj = dynamicPushStep.value;
        }
        DynamicPushStep dynamicPushStepCopy = dynamicPushStep.copy(dynamicPushType, obj);
        int i7 = ColorUtils + 51;
        FlutterError = i7 % 128;
        if (i7 % 2 == 0) {
            return dynamicPushStepCopy;
        }
        Object obj3 = null;
        obj3.hashCode();
        throw null;
    }
}
