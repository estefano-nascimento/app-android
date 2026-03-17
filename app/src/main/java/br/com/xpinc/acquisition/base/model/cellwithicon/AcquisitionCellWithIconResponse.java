package br.com.xpinc.acquisition.base.model.cellwithicon;

import br.com.xpinc.acquisition.base.model.AcquisitionActionResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/cellwithicon/AcquisitionCellWithIconResponse;", "", "", "title", "description", "", "showDivider", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "androidAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getDescription", "Ljava/lang/Boolean;", "getShowDivider", "()Ljava/lang/Boolean;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "getAndroidAction", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionCellWithIconResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final AcquisitionActionResponse androidAction;
    private final String description;
    private final Boolean showDivider;
    private final String title;

    public AcquisitionCellWithIconResponse(String str, String str2, Boolean bool, AcquisitionActionResponse acquisitionActionResponse) {
        this.title = str;
        this.description = str2;
        this.showDivider = bool;
        this.androidAction = acquisitionActionResponse;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean getShowDivider() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.showDivider;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final AcquisitionActionResponse getAndroidAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        int i5 = i2 + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionActionResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
