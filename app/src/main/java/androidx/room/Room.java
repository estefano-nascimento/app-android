package androidx.room;

import android.content.Context;
import androidx.room.RoomDatabase;

/* JADX INFO: loaded from: classes2.dex */
public class Room {
    public static <T extends RoomDatabase> RoomDatabase.Builder<T> IsEnabledMessageCompanion(Context context, Class<T> cls, String str) {
        if (str == null || str.trim().length() == 0) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new RoomDatabase.Builder<>(context, cls, str);
    }

    public static <T extends RoomDatabase> RoomDatabase.Builder<T> IsEnabledMessage(Context context, Class<T> cls) {
        return new RoomDatabase.Builder<>(context, cls, null);
    }

    public static <T, C> T ColorUtils(Class<C> cls, String str) {
        String string;
        String name = cls.getPackage().getName();
        String canonicalName = cls.getCanonicalName();
        if (!name.isEmpty()) {
            canonicalName = canonicalName.substring(name.length() + 1);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(canonicalName.replace('.', '_'));
        sb.append(str);
        String string2 = sb.toString();
        try {
            if (name.isEmpty()) {
                string = string2;
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(name);
                sb2.append(".");
                sb2.append(string2);
                string = sb2.toString();
            }
            return (T) Class.forName(string).newInstance();
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder("cannot find implementation for ");
            sb3.append(cls.getCanonicalName());
            sb3.append(". ");
            sb3.append(string2);
            sb3.append(" does not exist");
            throw new RuntimeException(sb3.toString());
        } catch (IllegalAccessException unused2) {
            StringBuilder sb4 = new StringBuilder("Cannot access the constructor");
            sb4.append(cls.getCanonicalName());
            throw new RuntimeException(sb4.toString());
        } catch (InstantiationException unused3) {
            StringBuilder sb5 = new StringBuilder("Failed to create an instance of ");
            sb5.append(cls.getCanonicalName());
            throw new RuntimeException(sb5.toString());
        }
    }

    @Deprecated
    public Room() {
    }
}
