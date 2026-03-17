package br.com.xpinc.global.customeradditionalquestions.features.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ErrorNotAuthorized;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/AdditionalQuestionsAnswersResponse;", "", "errorCode", "", "errorMessage", "<init>", "(ILjava/lang/String;)V", "I", "getErrorCode", "()I", "Ljava/lang/String;", "getErrorMessage", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ErrorNotAuthorized extends AdditionalQuestionsAnswersResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final int errorCode;
    private final String errorMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorNotAuthorized(int i, String str) {
        super(null);
        Intrinsics.checkNotNullParameter(str, "");
        this.errorCode = i;
        this.errorMessage = str;
    }

    public final String getErrorMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.errorMessage;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final int getErrorCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 89;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.errorCode;
            int i5 = 6 / 0;
        } else {
            i = this.errorCode;
        }
        int i6 = i3 + 123;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 30 / 0;
        }
        return i;
    }
}
