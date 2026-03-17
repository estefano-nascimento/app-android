package androidx.sqlite.db;

import android.database.Cursor;
import android.database.SQLException;
import android.util.Pair;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface SupportSQLiteDatabase extends Closeable {
    void ColorUtils();

    String ColorUtilsCompanion();

    void FlutterError();

    void FlutterError(String str) throws SQLException;

    Cursor IsEnabledMessage(SupportSQLiteQuery supportSQLiteQuery);

    SupportSQLiteStatement IsEnabledMessage(String str);

    boolean IsEnabledMessage();

    Cursor IsEnabledMessageCompanion(String str);

    List<Pair<String, String>> IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(String str, Object[] objArr) throws SQLException;

    void ToggleMessage();

    boolean ToggleMessageCompanion();
}
