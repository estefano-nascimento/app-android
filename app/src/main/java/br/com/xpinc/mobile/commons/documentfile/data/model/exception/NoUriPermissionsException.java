package br.com.xpinc.mobile.commons.documentfile.data.model.exception;

import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/documentfile/data/model/exception/NoUriPermissionsException;", "Ljava/io/IOException;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NoUriPermissionsException extends IOException {
    public NoUriPermissionsException() {
        super("There is no Uri permissions granted.");
    }
}
