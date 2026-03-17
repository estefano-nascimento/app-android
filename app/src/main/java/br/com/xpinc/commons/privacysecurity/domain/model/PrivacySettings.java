package br.com.xpinc.commons.privacysecurity.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/privacysecurity/domain/model/PrivacySettings;", "", "", "Lbr/com/xpinc/commons/privacysecurity/domain/model/PrivacyOption;", "result", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/commons/privacysecurity/domain/model/PrivacySettings;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getResult"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PrivacySettings {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final List<PrivacyOption> result;

    public PrivacySettings(List<PrivacyOption> list) {
        this.result = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<PrivacyOption> list = this.result;
        StringBuilder sb = new StringBuilder("PrivacySettings(result=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 5 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        List<PrivacyOption> list = this.result;
        if (list == null) {
            int i2 = ColorUtils + 33;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = list.hashCode();
        }
        int i4 = ColorUtilsCompanion + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<PrivacyOption> getResult() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.result;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PrivacySettings)) {
            int i4 = ColorUtilsCompanion + 83;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.result, ((PrivacySettings) other).result)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 111;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final PrivacySettings copy(List<PrivacyOption> result) {
        int i = 2 % 2;
        PrivacySettings privacySettings = new PrivacySettings(result);
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return privacySettings;
    }

    public final List<PrivacyOption> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<PrivacyOption> list = this.result;
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrivacySettings copy$default(PrivacySettings privacySettings, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 109;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            List<PrivacyOption> list2 = privacySettings.result;
            int i6 = i3 + 91;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            list = list2;
        }
        return privacySettings.copy(list);
    }
}
