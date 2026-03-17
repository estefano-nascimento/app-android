package br.com.xpinc.commons.privacysecurity.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/commons/privacysecurity/domain/PrivacyNotFoundException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "p0", "<init>", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PrivacyNotFoundException extends Exception {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PrivacyNotFoundException(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PrivacyNotFoundException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 63;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 95;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str = "Identifier not found";
        }
        this(str);
    }

    public PrivacyNotFoundException() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
