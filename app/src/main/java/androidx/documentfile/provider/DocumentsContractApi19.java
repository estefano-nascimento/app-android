package androidx.documentfile.provider;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
class DocumentsContractApi19 {
    private static String IsEnabledMessage(Context context, Uri uri) {
        return IsEnabledMessageCompanion(context, uri, "mime_type", (String) null);
    }

    public static boolean ColorUtils(Context context, Uri uri) {
        if (context.checkCallingOrSelfUriPermission(uri, 2) != 0) {
            return false;
        }
        String strIsEnabledMessage = IsEnabledMessage(context, uri);
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(context, uri, "flags", 0);
        if (TextUtils.isEmpty(strIsEnabledMessage)) {
            return false;
        }
        if ((iIsEnabledMessageCompanion & 4) != 0) {
            return true;
        }
        if (!"vnd.android.document/directory".equals(strIsEnabledMessage) || (iIsEnabledMessageCompanion & 8) == 0) {
            return (TextUtils.isEmpty(strIsEnabledMessage) || (iIsEnabledMessageCompanion & 2) == 0) ? false : true;
        }
        return true;
    }

    public static boolean IsEnabledMessageCompanion(Context context, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{"document_id"}, null, null, null);
            return cursorQuery.getCount() > 0;
        } catch (Exception unused) {
            return false;
        } finally {
            ColorUtils(cursorQuery);
        }
    }

    private static String IsEnabledMessageCompanion(Context context, Uri uri, String str, String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? str2 : cursorQuery.getString(0);
        } catch (Exception unused) {
            return str2;
        } finally {
            ColorUtils(cursorQuery);
        }
    }

    private static int IsEnabledMessageCompanion(Context context, Uri uri, String str, int i) {
        return (int) IsEnabledMessage(context, uri, str, i);
    }

    private static long IsEnabledMessage(Context context, Uri uri, String str, long j) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? j : cursorQuery.getLong(0);
        } catch (Exception unused) {
            return j;
        } finally {
            ColorUtils(cursorQuery);
        }
    }

    private static void ColorUtils(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    private DocumentsContractApi19() {
    }
}
