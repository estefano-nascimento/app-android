package com.microsoft.appcenter.utils.storage;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.storage.DatabaseManager;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class StorageHelper {
    private static SharedPreferences ColorUtilsCompanion;
    private static Context FlutterError;

    public static void FlutterError(Context context) {
        synchronized (StorageHelper.class) {
            if (FlutterError == null) {
                FlutterError = context;
                ColorUtilsCompanion = context.getSharedPreferences("AppCenter", 0);
            }
        }
    }

    public static class PreferencesStorage {
        public static boolean ColorUtilsCompanion(String str) {
            return StorageHelper.ColorUtilsCompanion.getBoolean(str, true);
        }

        public static void IsEnabledMessageCompanion(String str, boolean z) {
            SharedPreferences.Editor editorEdit = StorageHelper.ColorUtilsCompanion.edit();
            editorEdit.putBoolean(str, z);
            editorEdit.apply();
        }

        public static String IsEnabledMessageCompanion(String str, String str2) {
            return StorageHelper.ColorUtilsCompanion.getString(str, str2);
        }

        public static void ColorUtilsCompanion(String str, String str2) {
            SharedPreferences.Editor editorEdit = StorageHelper.ColorUtilsCompanion.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        }

        public static void IsEnabledMessageCompanion(String str, Set<String> set) {
            SharedPreferences.Editor editorEdit = StorageHelper.ColorUtilsCompanion.edit();
            editorEdit.putStringSet(str, set);
            editorEdit.apply();
        }

        public static void IsEnabledMessageCompanion(String str) {
            SharedPreferences.Editor editorEdit = StorageHelper.ColorUtilsCompanion.edit();
            editorEdit.remove(str);
            editorEdit.apply();
        }

        public static Set<String> ColorUtils(String str) {
            return StorageHelper.ColorUtilsCompanion.getStringSet(str, null);
        }
    }

    public static class InternalStorage {
        public static String ColorUtils(File file) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    String property = System.getProperty("line.separator");
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb.append(line);
                            sb.append(property);
                        } else {
                            bufferedReader.close();
                            return sb.toString();
                        }
                    }
                } catch (Throwable th) {
                    bufferedReader.close();
                    throw th;
                }
            } catch (IOException unused) {
                file.getAbsolutePath();
                AppCenterLog.ColorUtilsCompanion();
                return null;
            }
        }

        public static void FlutterError(File file, String str) throws IOException {
            if (TextUtils.isEmpty(str) || TextUtils.getTrimmedLength(str) <= 0) {
                return;
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
            try {
                bufferedWriter.write(str);
            } finally {
                bufferedWriter.close();
            }
        }
    }

    public static class DatabaseStorage implements Closeable {
        public final DatabaseManager IsEnabledMessage;

        public interface DatabaseErrorListener {
            void ColorUtils(String str, RuntimeException runtimeException);
        }

        private DatabaseStorage(DatabaseManager databaseManager) {
            this.IsEnabledMessage = databaseManager;
        }

        public static DatabaseStorage FlutterError(String str, String str2, int i, ContentValues contentValues, int i2, final DatabaseErrorListener databaseErrorListener) {
            return new DatabaseStorage(new DatabaseManager(StorageHelper.FlutterError, str, str2, i, contentValues, 300, new DatabaseManager.ErrorListener() { // from class: com.microsoft.appcenter.utils.storage.StorageHelper.DatabaseStorage.1
                @Override // com.microsoft.appcenter.utils.storage.DatabaseManager.ErrorListener
                public final void IsEnabledMessage(String str3, RuntimeException runtimeException) {
                    databaseErrorListener.ColorUtils(str3, runtimeException);
                }
            }));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.IsEnabledMessage.close();
        }

        public static class DatabaseScanner implements Iterable<ContentValues>, Closeable {
            public final DatabaseManager.Scanner IsEnabledMessage;

            public /* synthetic */ DatabaseScanner(DatabaseManager.Scanner scanner, byte b) {
                this(scanner);
            }

            private DatabaseScanner(DatabaseManager.Scanner scanner) {
                this.IsEnabledMessage = scanner;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.IsEnabledMessage.close();
            }

            @Override // java.lang.Iterable
            public Iterator<ContentValues> iterator() {
                return this.IsEnabledMessage.iterator();
            }
        }
    }
}
