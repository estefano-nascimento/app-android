package androidx.content.core;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Landroidx/datastore/core/ReadException;", "T", "Landroidx/datastore/core/State;", "", "p0", "<init>", "(Ljava/lang/Throwable;)V", "ColorUtils", "Ljava/lang/Throwable;", "ColorUtilsCompanion", "()Ljava/lang/Throwable;", "IsEnabledMessage"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class ReadException<T> extends State<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Throwable IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadException(Throwable th) {
        super(null);
        Intrinsics.checkNotNullParameter(th, "");
        this.IsEnabledMessage = th;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final Throwable getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
