package androidx.content.core;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u000b\u001a\u00028\u00008\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\u000f"}, d2 = {"Landroidx/datastore/core/Data;", "T", "Landroidx/datastore/core/State;", "p0", "", "p1", "<init>", "(Ljava/lang/Object;I)V", "", "IsEnabledMessageCompanion", "()V", "ColorUtilsCompanion", "I", "ColorUtils", "Ljava/lang/Object;", "()Ljava/lang/Object;"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class Data<T> extends State<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final T ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    public Data(T t, int i) {
        super(null);
        this.ColorUtilsCompanion = t;
        this.ColorUtils = i;
    }

    public final void IsEnabledMessageCompanion() {
        T t = this.ColorUtilsCompanion;
        if ((t != null ? t.hashCode() : 0) != this.ColorUtils) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.".toString());
        }
    }

    public final T ColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
