package br.com.xpinc.finance.appconfig.firestore.settings.datasource.model;

import com.google.firebase.firestore.PropertyName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/model/SettingsDTO;", "", "", "", "option", "<init>", "(Ljava/util/List;)V", "Ljava/util/List;", "getOption", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SettingsDTO {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @PropertyName("option")
    private final List<String> option;

    public SettingsDTO(List<String> list) {
        this.option = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SettingsDTO(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 7;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 113;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            list = null;
        }
        this(list);
    }

    public final List<String> getOption() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<String> list = this.option;
        if (i3 != 0) {
            int i4 = 72 / 0;
        }
        return list;
    }

    public SettingsDTO() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
