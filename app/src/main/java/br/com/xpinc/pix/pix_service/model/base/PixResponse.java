package br.com.xpinc.pix.pix_service.model.base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00018\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/base/PixResponse;", "T", "", "", "", "errorMessages", "result", "<init>", "(Ljava/util/List;Ljava/lang/Object;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/Object;", "copy", "(Ljava/util/List;Ljava/lang/Object;)Lbr/com/xpinc/pix/pix_service/model/base/PixResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getErrorMessages", "Ljava/lang/Object;", "getResult"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixResponse<T> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final List<String> errorMessages;
    private final T result;

    public PixResponse(List<String> list, T t) {
        Intrinsics.checkNotNullParameter(list, "");
        this.errorMessages = list;
        this.result = t;
    }

    public final String toString() {
        int i = 2 % 2;
        List<String> list = this.errorMessages;
        T t = this.result;
        StringBuilder sb = new StringBuilder("PixResponse(errorMessages=");
        sb.append(list);
        sb.append(", result=");
        sb.append(t);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 78 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.errorMessages.hashCode();
        T t = this.result;
        if (t == null) {
            int i3 = ColorUtilsCompanion + 59;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode2 = t.hashCode();
            int i5 = FlutterError + 69;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode2;
        }
        return (iHashCode * 31) + i;
    }

    public final T getResult() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        T t = this.result;
        int i5 = i2 + 63;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return t;
    }

    public final List<String> getErrorMessages() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.errorMessages;
        int i5 = i2 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 113;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof PixResponse)) {
            return false;
        }
        PixResponse pixResponse = (PixResponse) other;
        if (!Intrinsics.areEqual(this.errorMessages, pixResponse.errorMessages)) {
            int i7 = FlutterError + 85;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.result, pixResponse.result)) {
            return true;
        }
        int i9 = FlutterError + 21;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final PixResponse<T> copy(List<String> errorMessages, T result) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(errorMessages, "");
        PixResponse<T> pixResponse = new PixResponse<>(errorMessages, result);
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixResponse;
    }

    public final T component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        T t = this.result;
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return t;
    }

    public final List<String> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<String> list = this.errorMessages;
        int i5 = i3 + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixResponse copy$default(PixResponse pixResponse, List list, Object obj, int i, Object obj2) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            list = pixResponse.errorMessages;
            int i5 = i3 + 65;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 4 % 3;
            }
        }
        if ((i & 2) != 0) {
            int i7 = FlutterError + 77;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                T t = pixResponse.result;
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
            obj = pixResponse.result;
        }
        return pixResponse.copy(list, obj);
    }
}
