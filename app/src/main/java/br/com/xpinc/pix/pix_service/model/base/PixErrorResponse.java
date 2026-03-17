package br.com.xpinc.pix.pix_service.model.base;

import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B)\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J>\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00018\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0010"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/base/PixErrorResponse;", "T", "", "", "", "errorMessages", "result", "Lbr/com/xpinc/pix/pix_service/model/base/PixResponseError;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Ljava/util/List;Ljava/lang/Object;Lbr/com/xpinc/pix/pix_service/model/base/PixResponseError;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/Object;", "component3", "()Lbr/com/xpinc/pix/pix_service/model/base/PixResponseError;", "copy", "(Ljava/util/List;Ljava/lang/Object;Lbr/com/xpinc/pix/pix_service/model/base/PixResponseError;)Lbr/com/xpinc/pix/pix_service/model/base/PixErrorResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getErrorMessages", "Ljava/lang/Object;", "getResult", "Lbr/com/xpinc/pix/pix_service/model/base/PixResponseError;", "getError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixErrorResponse<T> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final PixResponseError error;
    private final List<String> errorMessages;
    private final T result;

    public PixErrorResponse(List<String> list, T t, PixResponseError pixResponseError) {
        Intrinsics.checkNotNullParameter(list, "");
        this.errorMessages = list;
        this.result = t;
        this.error = pixResponseError;
    }

    public final String toString() {
        int i = 2 % 2;
        List<String> list = this.errorMessages;
        T t = this.result;
        PixResponseError pixResponseError = this.error;
        StringBuilder sb = new StringBuilder("PixErrorResponse(errorMessages=");
        sb.append(list);
        sb.append(", result=");
        sb.append(t);
        sb.append(", error=");
        sb.append(pixResponseError);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.errorMessages.hashCode();
        T t = this.result;
        if (t == null) {
            int i4 = FlutterError + 1;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = t.hashCode();
        }
        PixResponseError pixResponseError = this.error;
        return (((iHashCode2 * 31) + iHashCode) * 31) + (pixResponseError != null ? pixResponseError.hashCode() : 0);
    }

    public final T getResult() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        T t = this.result;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return t;
        }
        throw null;
    }

    public final List<String> getErrorMessages() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.errorMessages;
        int i5 = i2 + 51;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final PixResponseError getError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixResponseError pixResponseError = this.error;
        if (i3 == 0) {
            int i4 = 5 / 0;
        }
        return pixResponseError;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixErrorResponse)) {
            return false;
        }
        PixErrorResponse pixErrorResponse = (PixErrorResponse) other;
        if (!Intrinsics.areEqual(this.errorMessages, pixErrorResponse.errorMessages)) {
            int i3 = IsEnabledMessageCompanion + 89;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.result, pixErrorResponse.result)) {
            int i5 = FlutterError + 35;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.error, pixErrorResponse.error)) {
            return true;
        }
        int i7 = IsEnabledMessageCompanion + 97;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final PixErrorResponse<T> copy(List<String> errorMessages, T result, PixResponseError error) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(errorMessages, "");
        PixErrorResponse<T> pixErrorResponse = new PixErrorResponse<>(errorMessages, result, error);
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixErrorResponse;
    }

    public final PixResponseError component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixResponseError pixResponseError = this.error;
        int i4 = i2 + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pixResponseError;
    }

    public final T component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        T t = this.result;
        int i4 = i3 + 103;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return t;
    }

    public final List<String> component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<String> list = this.errorMessages;
        int i4 = i2 + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixErrorResponse copy$default(PixErrorResponse pixErrorResponse, List list, Object obj, PixResponseError pixResponseError, int i, Object obj2) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 49;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            list = pixErrorResponse.errorMessages;
            int i6 = i4 + 115;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            int i8 = FlutterError + 7;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            obj = pixErrorResponse.result;
        }
        if ((i & 4) != 0) {
            pixResponseError = pixErrorResponse.error;
        }
        return pixErrorResponse.copy(list, obj, pixResponseError);
    }
}
