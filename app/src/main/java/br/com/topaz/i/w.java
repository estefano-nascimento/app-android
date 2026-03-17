package br.com.topaz.i;

import android.content.Context;
import android.database.Cursor;
import android.provider.CallLog;
import br.com.topaz.heartbeat.utils.OFDException;

/* JADX INFO: loaded from: classes2.dex */
public class w {
    private final Context a;
    private final OFDException b;

    private boolean a(long j, long j2, long j3, long j4) {
        return j > 0 && j3 > 0 && j4 >= 0 && (j2 == 1 || j2 == 2);
    }

    long a(long j) {
        if (j == 1 || j == 3 || j == 5 || j == 6) {
            return 1L;
        }
        return j != 2 ? -1L : 2L;
    }

    public void a(a aVar) {
        try {
            b(aVar);
        } catch (Exception e) {
            this.b.b(e, "249");
        }
    }

    protected long a(Cursor cursor, String str) {
        try {
            int columnIndex = cursor.getColumnIndex(str);
            if (columnIndex >= 0) {
                return cursor.getLong(columnIndex);
            }
        } catch (Exception unused) {
        }
        return -1L;
    }

    private void b(a aVar) {
        Cursor cursorQuery = this.a.getContentResolver().query(CallLog.Calls.CONTENT_URI, new String[]{"number", "type", "date", "duration"}, null, null, "date DESC");
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            return;
        }
        do {
            long jA = a(cursorQuery, "number");
            long jA2 = a(a(cursorQuery, "type"));
            long jA3 = a(cursorQuery, "date");
            long jA4 = a(cursorQuery, "duration");
            if (a(jA, jA2, jA3, jA4) && !aVar.a(Long.toString(jA), jA3, jA4, jA2)) {
                break;
            }
        } while (cursorQuery.moveToNext());
        cursorQuery.close();
    }

    static abstract class a {
        abstract boolean a(String str, long j, long j2, long j3);

        a() {
        }
    }

    public w(Context context, OFDException oFDException) {
        this.a = context;
        this.b = oFDException;
    }
}
