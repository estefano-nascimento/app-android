package org.koin.core.qualifier;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0012\u001a\u00060\u0002j\u0002`\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000f"}, d2 = {"Lorg/koin/core/qualifier/StringQualifier;", "Lorg/koin/core/qualifier/Qualifier;", "", "Lorg/koin/core/qualifier/QualifierValue;", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 2, 0})
public final /* data */ class StringQualifier implements Qualifier {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final String ColorUtilsCompanion;

    public StringQualifier(String str) {
        this.ColorUtilsCompanion = str;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            return (p0 instanceof StringQualifier) && Intrinsics.areEqual(this.ColorUtilsCompanion, ((StringQualifier) p0).ColorUtilsCompanion);
        }
        return true;
    }

    public final int hashCode() {
        String str = this.ColorUtilsCompanion;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return this.ColorUtilsCompanion;
    }

    @Override // org.koin.core.qualifier.Qualifier
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final String getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
