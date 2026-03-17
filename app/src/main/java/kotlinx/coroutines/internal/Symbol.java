package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Lkotlinx/coroutines/internal/Symbol;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Symbol {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final String IsEnabledMessageCompanion;

    public Symbol(String str) {
        this.IsEnabledMessageCompanion = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(Typography.greater);
        return sb.toString();
    }
}
