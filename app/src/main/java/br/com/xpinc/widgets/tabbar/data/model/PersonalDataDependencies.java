package br.com.xpinc.widgets.tabbar.data.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/data/model/PersonalDataDependencies;", "", "", "hasPendencies", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/widgets/tabbar/data/model/PersonalDataDependencies;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getHasPendencies"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PersonalDataDependencies {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean hasPendencies;

    public PersonalDataDependencies(@JsonProperty("hasPendencies") boolean z) {
        this.hasPendencies = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.hasPendencies;
        StringBuilder sb = new StringBuilder("PersonalDataDependencies(hasPendencies=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.hasPendencies;
        if (i3 != 0) {
            return UByte$$ExternalSyntheticBackport0.m(z);
        }
        UByte$$ExternalSyntheticBackport0.m(z);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getHasPendencies() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.hasPendencies;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 85;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (other instanceof PersonalDataDependencies) {
            return this.hasPendencies == ((PersonalDataDependencies) other).hasPendencies;
        }
        int i8 = i4 + 119;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final PersonalDataDependencies copy(@JsonProperty("hasPendencies") boolean hasPendencies) {
        int i = 2 % 2;
        PersonalDataDependencies personalDataDependencies = new PersonalDataDependencies(hasPendencies);
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return personalDataDependencies;
        }
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.hasPendencies;
        int i5 = i3 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public static /* synthetic */ PersonalDataDependencies copy$default(PersonalDataDependencies personalDataDependencies, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            z = personalDataDependencies.hasPendencies;
            int i6 = i3 + 61;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 3 % 2;
            }
        }
        return personalDataDependencies.copy(z);
    }
}
