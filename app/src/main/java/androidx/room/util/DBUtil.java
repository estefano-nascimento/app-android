package androidx.room.util;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteQuery;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.spi.AbstractInterruptibleChannel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class DBUtil {
    public static void ColorUtilsCompanion(SupportSQLiteDatabase supportSQLiteDatabase) {
        ArrayList<String> arrayList = new ArrayList();
        Cursor cursorIsEnabledMessageCompanion = supportSQLiteDatabase.IsEnabledMessageCompanion("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursorIsEnabledMessageCompanion.moveToNext()) {
            try {
                arrayList.add(cursorIsEnabledMessageCompanion.getString(0));
            } catch (Throwable th) {
                cursorIsEnabledMessageCompanion.close();
                throw th;
            }
        }
        cursorIsEnabledMessageCompanion.close();
        for (String str : arrayList) {
            if (str.startsWith("room_fts_content_sync_")) {
                StringBuilder sb = new StringBuilder("DROP TRIGGER IF EXISTS ");
                sb.append(str);
                supportSQLiteDatabase.FlutterError(sb.toString());
            }
        }
    }

    public static int ColorUtils(File file) throws IOException {
        AbstractInterruptibleChannel abstractInterruptibleChannel = null;
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            FileChannel channel = new FileInputStream(file).getChannel();
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i = byteBufferAllocate.getInt();
            if (channel != null) {
                channel.close();
            }
            return i;
        } catch (Throwable th) {
            if (0 != 0) {
                abstractInterruptibleChannel.close();
            }
            throw th;
        }
    }

    private DBUtil() {
    }

    public static Cursor IsEnabledMessage(RoomDatabase roomDatabase, SupportSQLiteQuery supportSQLiteQuery, boolean z) {
        roomDatabase.ColorUtilsCompanion();
        roomDatabase.FlutterError();
        Cursor cursorIsEnabledMessage = roomDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().IsEnabledMessage(supportSQLiteQuery);
        if (!z || !(cursorIsEnabledMessage instanceof AbstractWindowedCursor)) {
            return cursorIsEnabledMessage;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorIsEnabledMessage;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? CursorUtil.IsEnabledMessageCompanion(abstractWindowedCursor) : cursorIsEnabledMessage;
    }
}
