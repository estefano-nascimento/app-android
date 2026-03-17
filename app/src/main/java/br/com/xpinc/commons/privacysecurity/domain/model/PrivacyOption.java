package br.com.xpinc.commons.privacysecurity.domain.model;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0005\u0010\u000b"}, d2 = {"Lbr/com/xpinc/commons/privacysecurity/domain/model/PrivacyOption;", "", "", Constants.IDENTIFIER, "", "isEnabled", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xpinc/commons/privacysecurity/domain/model/PrivacyOption;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIdentifier", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PrivacyOption {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String identifier;
    private final boolean isEnabled;

    public PrivacyOption(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.identifier = str;
        this.isEnabled = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.identifier;
        boolean z = this.isEnabled;
        StringBuilder sb = new StringBuilder("PrivacyOption(identifier=");
        sb.append(str);
        sb.append(", isEnabled=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isEnabled;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.identifier.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.isEnabled);
        int i4 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIdentifier() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.identifier;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivacyOption)) {
            return false;
        }
        PrivacyOption privacyOption = (PrivacyOption) other;
        if (!Intrinsics.areEqual(this.identifier, privacyOption.identifier)) {
            int i2 = IsEnabledMessage + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (this.isEnabled == privacyOption.isEnabled) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i4 % 128;
        return i4 % 2 != 0;
    }

    public final PrivacyOption copy(String identifier, boolean isEnabled) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(identifier, "");
        PrivacyOption privacyOption = new PrivacyOption(identifier, isEnabled);
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return privacyOption;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isEnabled;
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.identifier;
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PrivacyOption copy$default(PrivacyOption privacyOption, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            str = privacyOption.identifier;
            int i5 = i3 + 115;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            z = privacyOption.isEnabled;
        }
        return privacyOption.copy(str, z);
    }
}
