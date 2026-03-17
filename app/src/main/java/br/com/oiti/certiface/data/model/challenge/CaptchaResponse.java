package br.com.oiti.certiface.data.model.challenge;

import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\r\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/oiti/certiface/data/model/challenge/CaptchaResponse;", "", "", "valid", "", "cause", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PROTOCOL, "", "codID", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Double;)V", "Ljava/lang/String;", "getCause", "()Ljava/lang/String;", "Ljava/lang/Double;", "getCodID", "()Ljava/lang/Double;", "getProtocol", "Z", "getValid", "()Z"}, k = 1, mv = {1, 4, 2})
public final class CaptchaResponse {
    private final String cause;
    private final Double codID;
    private final String protocol;
    private final boolean valid;

    public CaptchaResponse(boolean z, String str, String str2, Double d) {
        this.valid = z;
        this.cause = str;
        this.protocol = str2;
        this.codID = d;
    }

    public final boolean getValid() {
        return this.valid;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final Double getCodID() {
        return this.codID;
    }

    public final String getCause() {
        return this.cause;
    }
}
