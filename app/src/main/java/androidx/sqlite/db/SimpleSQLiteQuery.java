package androidx.sqlite.db;

/* JADX INFO: loaded from: classes6.dex */
public final class SimpleSQLiteQuery implements SupportSQLiteQuery {
    private final Object[] FlutterError;
    private final String IsEnabledMessage;

    public SimpleSQLiteQuery(String str, Object[] objArr) {
        this.IsEnabledMessage = str;
        this.FlutterError = objArr;
    }

    public SimpleSQLiteQuery(String str) {
        this(str, null);
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public final void ColorUtilsCompanion(SupportSQLiteProgram supportSQLiteProgram) {
        Object[] objArr = this.FlutterError;
        if (objArr != null) {
            int length = objArr.length;
            int i = 0;
            while (i < length) {
                Object obj = objArr[i];
                i++;
                if (obj == null) {
                    supportSQLiteProgram.ColorUtilsCompanion(i);
                } else if (obj instanceof byte[]) {
                    supportSQLiteProgram.IsEnabledMessage(i, (byte[]) obj);
                } else if (obj instanceof Float) {
                    supportSQLiteProgram.IsEnabledMessageCompanion(i, ((Float) obj).floatValue());
                } else if (obj instanceof Double) {
                    supportSQLiteProgram.IsEnabledMessageCompanion(i, ((Double) obj).doubleValue());
                } else if (obj instanceof Long) {
                    supportSQLiteProgram.ColorUtils(i, ((Long) obj).longValue());
                } else if (obj instanceof Integer) {
                    supportSQLiteProgram.ColorUtils(i, ((Integer) obj).intValue());
                } else if (obj instanceof Short) {
                    supportSQLiteProgram.ColorUtils(i, ((Short) obj).shortValue());
                } else if (obj instanceof Byte) {
                    supportSQLiteProgram.ColorUtils(i, ((Byte) obj).byteValue());
                } else if (obj instanceof String) {
                    supportSQLiteProgram.ColorUtils(i, (String) obj);
                } else if (obj instanceof Boolean) {
                    supportSQLiteProgram.ColorUtils(i, ((Boolean) obj).booleanValue() ? 1L : 0L);
                } else {
                    StringBuilder sb = new StringBuilder("Cannot bind ");
                    sb.append(obj);
                    sb.append(" at index ");
                    sb.append(i);
                    sb.append(" Supported types: null, byte[], float, double, long, int, short, byte, string");
                    throw new IllegalArgumentException(sb.toString());
                }
            }
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public final String ColorUtils() {
        return this.IsEnabledMessage;
    }
}
