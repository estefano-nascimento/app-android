package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Landroidx/compose/ui/text/VerbatimTtsAnnotation;", "Landroidx/compose/ui/text/TtsAnnotation;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class VerbatimTtsAnnotation extends TtsAnnotation {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    public VerbatimTtsAnnotation(String str) {
        super(null);
        this.IsEnabledMessageCompanion = str;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof VerbatimTtsAnnotation) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((VerbatimTtsAnnotation) p0).IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerbatimTtsAnnotation(verbatim=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final String getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
