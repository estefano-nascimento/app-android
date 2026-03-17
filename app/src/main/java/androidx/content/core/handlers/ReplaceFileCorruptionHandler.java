package androidx.content.core.handlers;

import androidx.content.core.CorruptionException;
import androidx.content.core.CorruptionHandler;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u001b\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/datastore/core/handlers/ReplaceFileCorruptionHandler;", "T", "Landroidx/datastore/core/CorruptionHandler;", "Landroidx/datastore/core/CorruptionException;", "p0", "ColorUtils", "(Landroidx/datastore/core/CorruptionException;)Ljava/lang/Object;", "Lkotlin/Function1;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "FlutterError"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ReplaceFileCorruptionHandler<T> implements CorruptionHandler<T> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function1<CorruptionException, T> FlutterError;

    @Override // androidx.content.core.CorruptionHandler
    public final Object ColorUtils(CorruptionException p0) throws IOException {
        return this.FlutterError.invoke(p0);
    }
}
