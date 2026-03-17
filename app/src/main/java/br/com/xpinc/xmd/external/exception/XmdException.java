package br.com.xpinc.xmd.external.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/xmd/external/exception/XmdException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "Lbr/com/xpinc/xmd/external/exception/Codes;", "p0", "p1", "<init>", "(Lbr/com/xpinc/xmd/external/exception/Codes;Ljava/lang/Exception;)V", "FlutterError", "Lbr/com/xpinc/xmd/external/exception/Codes;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/xmd/external/exception/Codes;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class XmdException extends Exception {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Codes FlutterError;

    public final Codes IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Codes codes = this.FlutterError;
        int i5 = i2 + 29;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return codes;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XmdException(Codes codes, Exception exc, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 17;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 33;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 / 4;
            } else {
                int i7 = 2 % 2;
            }
            exc = null;
        }
        this(codes, exc);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private XmdException(Codes codes, Exception exc) {
        super(codes.name(), exc);
        Intrinsics.checkNotNullParameter(codes, "");
        this.FlutterError = codes;
    }
}
