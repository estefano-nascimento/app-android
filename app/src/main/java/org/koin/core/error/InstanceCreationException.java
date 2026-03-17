package org.koin.core.error;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lorg/koin/core/error/InstanceCreationException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "", "p0", "p1", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V"}, k = 1, mv = {2, 2, 0})
public final class InstanceCreationException extends Exception {
    public InstanceCreationException(String str, Exception exc) {
        super(str, exc);
    }
}
