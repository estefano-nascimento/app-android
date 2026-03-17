package androidx.media3.database;

import android.database.SQLException;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class DatabaseIOException extends IOException {
    public DatabaseIOException(SQLException sQLException) {
        super(sQLException);
    }
}
