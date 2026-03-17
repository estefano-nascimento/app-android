package org.koin.core.context;

import kotlin.Metadata;
import org.koin.core.Koin;
import org.koin.core.KoinApplication;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lorg/koin/core/context/KoinContext;", "", "Lorg/koin/core/Koin;", "ColorUtils", "()Lorg/koin/core/Koin;", "Lorg/koin/core/KoinApplication;", "p0", "", "FlutterError", "(Lorg/koin/core/KoinApplication;)V"}, k = 1, mv = {2, 2, 0})
public interface KoinContext {
    Koin ColorUtils();

    void FlutterError(KoinApplication p0);
}
