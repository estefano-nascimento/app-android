package androidx.room.util;

import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.appsamurai.storyly.util.ui.blur.c;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
public class TableInfo {
    public final Set<ForeignKey> ColorUtils;
    public final Set<Index> ColorUtilsCompanion;
    public final String FlutterError;
    public final Map<String, Column> IsEnabledMessage;

    public TableInfo(String str, Map<String, Column> map, Set<ForeignKey> set, Set<Index> set2) {
        this.FlutterError = str;
        this.IsEnabledMessage = Collections.unmodifiableMap(map);
        this.ColorUtils = Collections.unmodifiableSet(set);
        this.ColorUtilsCompanion = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public boolean equals(Object obj) {
        Set<Index> set;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TableInfo tableInfo = (TableInfo) obj;
        String str = this.FlutterError;
        if (str == null ? tableInfo.FlutterError != null : !str.equals(tableInfo.FlutterError)) {
            return false;
        }
        Map<String, Column> map = this.IsEnabledMessage;
        if (map == null ? tableInfo.IsEnabledMessage != null : !map.equals(tableInfo.IsEnabledMessage)) {
            return false;
        }
        Set<ForeignKey> set2 = this.ColorUtils;
        if (set2 == null ? tableInfo.ColorUtils != null : !set2.equals(tableInfo.ColorUtils)) {
            return false;
        }
        Set<Index> set3 = this.ColorUtilsCompanion;
        if (set3 == null || (set = tableInfo.ColorUtilsCompanion) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.FlutterError;
        int iHashCode = str != null ? str.hashCode() : 0;
        Map<String, Column> map = this.IsEnabledMessage;
        int iHashCode2 = map != null ? map.hashCode() : 0;
        Set<ForeignKey> set = this.ColorUtils;
        return (((iHashCode * 31) + iHashCode2) * 31) + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TableInfo{name='");
        sb.append(this.FlutterError);
        sb.append("', columns=");
        sb.append(this.IsEnabledMessage);
        sb.append(", foreignKeys=");
        sb.append(this.ColorUtils);
        sb.append(", indices=");
        sb.append(this.ColorUtilsCompanion);
        sb.append('}');
        return sb.toString();
    }

    public static TableInfo FlutterError(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        return new TableInfo(str, ColorUtilsCompanion(supportSQLiteDatabase, str), ColorUtils(supportSQLiteDatabase, str), IsEnabledMessageCompanion(supportSQLiteDatabase, str));
    }

    private static Set<ForeignKey> ColorUtils(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder("PRAGMA foreign_key_list(`");
        sb.append(str);
        sb.append("`)");
        Cursor cursorIsEnabledMessageCompanion = supportSQLiteDatabase.IsEnabledMessageCompanion(sb.toString());
        try {
            int columnIndex = cursorIsEnabledMessageCompanion.getColumnIndex("id");
            int columnIndex2 = cursorIsEnabledMessageCompanion.getColumnIndex("seq");
            int columnIndex3 = cursorIsEnabledMessageCompanion.getColumnIndex("table");
            int columnIndex4 = cursorIsEnabledMessageCompanion.getColumnIndex("on_delete");
            int columnIndex5 = cursorIsEnabledMessageCompanion.getColumnIndex("on_update");
            int columnIndex6 = cursorIsEnabledMessageCompanion.getColumnIndex("id");
            int columnIndex7 = cursorIsEnabledMessageCompanion.getColumnIndex("seq");
            int columnIndex8 = cursorIsEnabledMessageCompanion.getColumnIndex(Constants.MessagePayloadKeys.FROM);
            int columnIndex9 = cursorIsEnabledMessageCompanion.getColumnIndex("to");
            int count = cursorIsEnabledMessageCompanion.getCount();
            ArrayList<ForeignKeyWithSequence> arrayList = new ArrayList();
            int i = 0;
            while (i < count) {
                cursorIsEnabledMessageCompanion.moveToPosition(i);
                arrayList.add(new ForeignKeyWithSequence(cursorIsEnabledMessageCompanion.getInt(columnIndex6), cursorIsEnabledMessageCompanion.getInt(columnIndex7), cursorIsEnabledMessageCompanion.getString(columnIndex8), cursorIsEnabledMessageCompanion.getString(columnIndex9)));
                i++;
                columnIndex7 = columnIndex7;
                columnIndex6 = columnIndex6;
                columnIndex8 = columnIndex8;
            }
            Collections.sort(arrayList);
            int count2 = cursorIsEnabledMessageCompanion.getCount();
            for (int i2 = 0; i2 < count2; i2++) {
                cursorIsEnabledMessageCompanion.moveToPosition(i2);
                if (cursorIsEnabledMessageCompanion.getInt(columnIndex2) == 0) {
                    int i3 = cursorIsEnabledMessageCompanion.getInt(columnIndex);
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (ForeignKeyWithSequence foreignKeyWithSequence : arrayList) {
                        if (foreignKeyWithSequence.ColorUtilsCompanion == i3) {
                            arrayList2.add(foreignKeyWithSequence.FlutterError);
                            arrayList3.add(foreignKeyWithSequence.IsEnabledMessage);
                        }
                    }
                    hashSet.add(new ForeignKey(cursorIsEnabledMessageCompanion.getString(columnIndex3), cursorIsEnabledMessageCompanion.getString(columnIndex4), cursorIsEnabledMessageCompanion.getString(columnIndex5), arrayList2, arrayList3));
                }
            }
            return hashSet;
        } finally {
            cursorIsEnabledMessageCompanion.close();
        }
    }

    private static Map<String, Column> ColorUtilsCompanion(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        StringBuilder sb = new StringBuilder("PRAGMA table_info(`");
        sb.append(str);
        sb.append("`)");
        Cursor cursorIsEnabledMessageCompanion = supportSQLiteDatabase.IsEnabledMessageCompanion(sb.toString());
        HashMap map = new HashMap();
        try {
            if (cursorIsEnabledMessageCompanion.getColumnCount() > 0) {
                int columnIndex = cursorIsEnabledMessageCompanion.getColumnIndex("name");
                int columnIndex2 = cursorIsEnabledMessageCompanion.getColumnIndex("type");
                int columnIndex3 = cursorIsEnabledMessageCompanion.getColumnIndex("notnull");
                int columnIndex4 = cursorIsEnabledMessageCompanion.getColumnIndex("pk");
                int columnIndex5 = cursorIsEnabledMessageCompanion.getColumnIndex("dflt_value");
                while (cursorIsEnabledMessageCompanion.moveToNext()) {
                    String string = cursorIsEnabledMessageCompanion.getString(columnIndex);
                    map.put(string, new Column(string, cursorIsEnabledMessageCompanion.getString(columnIndex2), cursorIsEnabledMessageCompanion.getInt(columnIndex3) != 0, cursorIsEnabledMessageCompanion.getInt(columnIndex4), cursorIsEnabledMessageCompanion.getString(columnIndex5), 2));
                }
            }
            return map;
        } finally {
            cursorIsEnabledMessageCompanion.close();
        }
    }

    private static Set<Index> IsEnabledMessageCompanion(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        StringBuilder sb = new StringBuilder("PRAGMA index_list(`");
        sb.append(str);
        sb.append("`)");
        Cursor cursorIsEnabledMessageCompanion = supportSQLiteDatabase.IsEnabledMessageCompanion(sb.toString());
        try {
            int columnIndex = cursorIsEnabledMessageCompanion.getColumnIndex("name");
            int columnIndex2 = cursorIsEnabledMessageCompanion.getColumnIndex("origin");
            int columnIndex3 = cursorIsEnabledMessageCompanion.getColumnIndex("unique");
            if (columnIndex == -1 || columnIndex2 == -1 || columnIndex3 == -1) {
                return null;
            }
            HashSet hashSet = new HashSet();
            while (cursorIsEnabledMessageCompanion.moveToNext()) {
                if (c.c.equals(cursorIsEnabledMessageCompanion.getString(columnIndex2))) {
                    Index indexColorUtilsCompanion = ColorUtilsCompanion(supportSQLiteDatabase, cursorIsEnabledMessageCompanion.getString(columnIndex), cursorIsEnabledMessageCompanion.getInt(columnIndex3) == 1);
                    if (indexColorUtilsCompanion == null) {
                        return null;
                    }
                    hashSet.add(indexColorUtilsCompanion);
                }
            }
            return hashSet;
        } finally {
            cursorIsEnabledMessageCompanion.close();
        }
    }

    private static Index ColorUtilsCompanion(SupportSQLiteDatabase supportSQLiteDatabase, String str, boolean z) {
        StringBuilder sb = new StringBuilder("PRAGMA index_xinfo(`");
        sb.append(str);
        sb.append("`)");
        Cursor cursorIsEnabledMessageCompanion = supportSQLiteDatabase.IsEnabledMessageCompanion(sb.toString());
        try {
            int columnIndex = cursorIsEnabledMessageCompanion.getColumnIndex("seqno");
            int columnIndex2 = cursorIsEnabledMessageCompanion.getColumnIndex("cid");
            int columnIndex3 = cursorIsEnabledMessageCompanion.getColumnIndex("name");
            if (columnIndex == -1 || columnIndex2 == -1 || columnIndex3 == -1) {
                cursorIsEnabledMessageCompanion.close();
                return null;
            }
            TreeMap treeMap = new TreeMap();
            while (cursorIsEnabledMessageCompanion.moveToNext()) {
                if (cursorIsEnabledMessageCompanion.getInt(columnIndex2) >= 0) {
                    int i = cursorIsEnabledMessageCompanion.getInt(columnIndex);
                    treeMap.put(Integer.valueOf(i), cursorIsEnabledMessageCompanion.getString(columnIndex3));
                }
            }
            ArrayList arrayList = new ArrayList(treeMap.size());
            arrayList.addAll(treeMap.values());
            return new Index(str, z, arrayList);
        } finally {
            cursorIsEnabledMessageCompanion.close();
        }
    }

    public static class Column {
        public final int ColorUtils;
        public final String ColorUtilsCompanion;
        public final String FlutterError;
        public final boolean IsEnabledMessage;
        public final int IsEnabledMessageCompanion;
        public final String WakelockPlusApi;
        private final int WakelockPlusApiCompanion;

        public Column(String str, String str2, boolean z, int i, String str3, int i2) {
            this.ColorUtilsCompanion = str;
            this.WakelockPlusApi = str2;
            this.IsEnabledMessage = z;
            this.IsEnabledMessageCompanion = i;
            int i3 = 5;
            if (str2 != null) {
                String upperCase = str2.toUpperCase(Locale.US);
                if (upperCase.contains("INT")) {
                    i3 = 3;
                } else if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                    i3 = 2;
                } else if (!upperCase.contains("BLOB")) {
                    i3 = (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
                }
            }
            this.ColorUtils = i3;
            this.FlutterError = str3;
            this.WakelockPlusApiCompanion = i2;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Column column = (Column) obj;
            if (this.IsEnabledMessageCompanion != column.IsEnabledMessageCompanion || !this.ColorUtilsCompanion.equals(column.ColorUtilsCompanion) || this.IsEnabledMessage != column.IsEnabledMessage) {
                return false;
            }
            if (this.WakelockPlusApiCompanion == 1 && column.WakelockPlusApiCompanion == 2 && (str3 = this.FlutterError) != null && !str3.equals(column.FlutterError)) {
                return false;
            }
            if (this.WakelockPlusApiCompanion == 2 && column.WakelockPlusApiCompanion == 1 && (str2 = column.FlutterError) != null && !str2.equals(this.FlutterError)) {
                return false;
            }
            int i = this.WakelockPlusApiCompanion;
            return (i == 0 || i != column.WakelockPlusApiCompanion || ((str = this.FlutterError) == null ? column.FlutterError == null : str.equals(column.FlutterError))) && this.ColorUtils == column.ColorUtils;
        }

        public int hashCode() {
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            return (((((iHashCode * 31) + this.ColorUtils) * 31) + (this.IsEnabledMessage ? 1231 : 1237)) * 31) + this.IsEnabledMessageCompanion;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Column{name='");
            sb.append(this.ColorUtilsCompanion);
            sb.append("', type='");
            sb.append(this.WakelockPlusApi);
            sb.append("', affinity='");
            sb.append(this.ColorUtils);
            sb.append("', notNull=");
            sb.append(this.IsEnabledMessage);
            sb.append(", primaryKeyPosition=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", defaultValue='");
            sb.append(this.FlutterError);
            sb.append("'}");
            return sb.toString();
        }
    }

    public static class ForeignKey {
        public final List<String> ColorUtils;
        public final String ColorUtilsCompanion;
        public final String FlutterError;
        public final List<String> IsEnabledMessage;
        public final String IsEnabledMessageCompanion;

        public ForeignKey(String str, String str2, String str3, List<String> list, List<String> list2) {
            this.ColorUtilsCompanion = str;
            this.FlutterError = str2;
            this.IsEnabledMessageCompanion = str3;
            this.IsEnabledMessage = Collections.unmodifiableList(list);
            this.ColorUtils = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ForeignKey foreignKey = (ForeignKey) obj;
            if (this.ColorUtilsCompanion.equals(foreignKey.ColorUtilsCompanion) && this.FlutterError.equals(foreignKey.FlutterError) && this.IsEnabledMessageCompanion.equals(foreignKey.IsEnabledMessageCompanion) && this.IsEnabledMessage.equals(foreignKey.IsEnabledMessage)) {
                return this.ColorUtils.equals(foreignKey.ColorUtils);
            }
            return false;
        }

        public int hashCode() {
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int iHashCode2 = this.FlutterError.hashCode();
            int iHashCode3 = this.IsEnabledMessageCompanion.hashCode();
            return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.ColorUtils.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ForeignKey{referenceTable='");
            sb.append(this.ColorUtilsCompanion);
            sb.append("', onDelete='");
            sb.append(this.FlutterError);
            sb.append("', onUpdate='");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append("', columnNames=");
            sb.append(this.IsEnabledMessage);
            sb.append(", referenceColumnNames=");
            sb.append(this.ColorUtils);
            sb.append('}');
            return sb.toString();
        }
    }

    static class ForeignKeyWithSequence implements Comparable<ForeignKeyWithSequence> {
        final int ColorUtilsCompanion;
        final String FlutterError;
        final String IsEnabledMessage;
        final int IsEnabledMessageCompanion;

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(ForeignKeyWithSequence foreignKeyWithSequence) {
            ForeignKeyWithSequence foreignKeyWithSequence2 = foreignKeyWithSequence;
            int i = this.ColorUtilsCompanion - foreignKeyWithSequence2.ColorUtilsCompanion;
            return i == 0 ? this.IsEnabledMessageCompanion - foreignKeyWithSequence2.IsEnabledMessageCompanion : i;
        }

        ForeignKeyWithSequence(int i, int i2, String str, String str2) {
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessageCompanion = i2;
            this.FlutterError = str;
            this.IsEnabledMessage = str2;
        }
    }

    public static class Index {
        public final List<String> ColorUtils;
        public final String ColorUtilsCompanion;
        public final boolean FlutterError;

        public Index(String str, boolean z, List<String> list) {
            this.ColorUtilsCompanion = str;
            this.FlutterError = z;
            this.ColorUtils = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Index index = (Index) obj;
            if (this.FlutterError != index.FlutterError || !this.ColorUtils.equals(index.ColorUtils)) {
                return false;
            }
            if (this.ColorUtilsCompanion.startsWith("index_")) {
                return index.ColorUtilsCompanion.startsWith("index_");
            }
            return this.ColorUtilsCompanion.equals(index.ColorUtilsCompanion);
        }

        public int hashCode() {
            return ((((this.ColorUtilsCompanion.startsWith("index_") ? -1184239155 : this.ColorUtilsCompanion.hashCode()) * 31) + (this.FlutterError ? 1 : 0)) * 31) + this.ColorUtils.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Index{name='");
            sb.append(this.ColorUtilsCompanion);
            sb.append("', unique=");
            sb.append(this.FlutterError);
            sb.append(", columns=");
            sb.append(this.ColorUtils);
            sb.append('}');
            return sb.toString();
        }
    }
}
