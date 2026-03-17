package com.tekartik.sqflite;

import android.database.Cursor;
import com.tekartik.sqflite.dev.Debug;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class Utils {
    public static List<Object> ColorUtils(Cursor cursor, int i) {
        Object objValueOf;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            int type = cursor.getType(i2);
            if (type == 1) {
                objValueOf = Long.valueOf(cursor.getLong(i2));
            } else if (type == 2) {
                objValueOf = Double.valueOf(cursor.getDouble(i2));
            } else if (type == 3) {
                objValueOf = cursor.getString(i2);
            } else {
                objValueOf = type != 4 ? null : cursor.getBlob(i2);
            }
            if (Debug.IsEnabledMessage) {
                cursor.getType(i2);
            }
            arrayList.add(objValueOf);
        }
        return arrayList;
    }

    static Locale FlutterError(String str) {
        return Locale.forLanguageTag(str);
    }
}
