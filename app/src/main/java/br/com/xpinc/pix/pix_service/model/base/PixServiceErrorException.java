package br.com.xpinc.pix.pix_service.model.base;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0007\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\u00048\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/base/PixServiceErrorException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "", "errorMessages", "", "statusCode", "<init>", "(Ljava/util/List;I)V", "Ljava/util/List;", "getErrorMessages", "()Ljava/util/List;", "setErrorMessages", "(Ljava/util/List;)V", "I", "getStatusCode", "()I", "setStatusCode", "(I)V", "message", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixServiceErrorException extends Exception {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private List<String> errorMessages;
    private String message;
    private int statusCode;

    public PixServiceErrorException(List<String> list, int i) {
        Intrinsics.checkNotNullParameter(list, "");
        this.errorMessages = list;
        this.statusCode = i;
        this.message = (String) CollectionsKt.first((List) list);
    }

    public final void setStatusCode(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 33;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        this.statusCode = i;
        if (i5 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i6 = i4 + 97;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setMessage(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.message = str;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setErrorMessages(List<String> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.errorMessages = list;
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
    }

    public final int getStatusCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.statusCode;
        if (i3 == 0) {
            int i5 = 81 / 0;
        }
        return i4;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.message;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<String> getErrorMessages() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.errorMessages;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
