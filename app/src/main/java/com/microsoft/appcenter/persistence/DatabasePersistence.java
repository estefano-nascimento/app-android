package com.microsoft.appcenter.persistence;

import android.content.ContentValues;
import com.microsoft.appcenter.Constants;
import com.microsoft.appcenter.ingestion.models.Log;
import com.microsoft.appcenter.ingestion.models.json.LogSerializer;
import com.microsoft.appcenter.persistence.Persistence;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.UUIDUtils;
import com.microsoft.appcenter.utils.storage.DatabaseManager;
import com.microsoft.appcenter.utils.storage.StorageHelper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONException;

/* JADX INFO: loaded from: classes10.dex */
public class DatabasePersistence extends Persistence {
    private static final ContentValues FlutterError;
    final StorageHelper.DatabaseStorage ColorUtilsCompanion;
    final Map<String, List<Long>> IsEnabledMessage;
    final Set<Long> IsEnabledMessageCompanion;
    private final File Messages_gKt;

    public DatabasePersistence() {
        this("com.microsoft.appcenter.persistence", "logs");
    }

    private DatabasePersistence(String str, String str2) {
        this(str, str2, 1);
    }

    private DatabasePersistence(String str, String str2, int i) {
        this.IsEnabledMessage = new HashMap();
        this.IsEnabledMessageCompanion = new HashSet();
        this.ColorUtilsCompanion = StorageHelper.DatabaseStorage.FlutterError(str, str2, 1, FlutterError, 300, new StorageHelper.DatabaseStorage.DatabaseErrorListener() { // from class: com.microsoft.appcenter.persistence.DatabasePersistence.1
            @Override // com.microsoft.appcenter.utils.storage.StorageHelper.DatabaseStorage.DatabaseErrorListener
            public final void ColorUtils(String str3, RuntimeException runtimeException) {
                AppCenterLog.ColorUtilsCompanion();
            }
        });
        StringBuilder sb = new StringBuilder();
        sb.append(Constants.FlutterError);
        sb.append("/appcenter/database_large_payloads");
        File file = new File(sb.toString());
        this.Messages_gKt = file;
        file.mkdirs();
    }

    @Override // com.microsoft.appcenter.persistence.Persistence
    public final long ColorUtils(String str, Log log) throws Persistence.PersistenceException {
        ContentValues contentValues;
        try {
            try {
                log.getType();
                log.getSid();
                AppCenterLog.FlutterError();
                LogSerializer logSerializer = this.ColorUtils;
                if (logSerializer != null) {
                    String strSerializeLog = logSerializer.serializeLog(log);
                    boolean z = strSerializeLog.getBytes("UTF-8").length >= 1992294;
                    if (z) {
                        contentValues = new ContentValues();
                        contentValues.put("persistence_group", str);
                        contentValues.put("log", (String) null);
                    } else {
                        contentValues = new ContentValues();
                        contentValues.put("persistence_group", str);
                        contentValues.put("log", strSerializeLog);
                    }
                    long jIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessage.IsEnabledMessageCompanion(contentValues);
                    log.getType();
                    AppCenterLog.FlutterError();
                    if (z) {
                        AppCenterLog.FlutterError();
                        File file = new File(this.Messages_gKt, str);
                        file.mkdir();
                        try {
                            StorageHelper.InternalStorage.FlutterError(IsEnabledMessageCompanion(file, jIsEnabledMessageCompanion), strSerializeLog);
                            AppCenterLog.FlutterError();
                        } catch (IOException e) {
                            this.ColorUtilsCompanion.IsEnabledMessage.IsEnabledMessage("oid", Long.valueOf(jIsEnabledMessageCompanion));
                            throw e;
                        }
                    }
                    return jIsEnabledMessageCompanion;
                }
                throw new IllegalStateException("logSerializer not configured");
            } catch (IOException e2) {
                throw new Persistence.PersistenceException("Cannot save large payload in a file", e2);
            }
        } catch (JSONException e3) {
            throw new Persistence.PersistenceException("Cannot convert to JSON string", e3);
        }
    }

    private static File IsEnabledMessageCompanion(File file, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        sb.append(".json");
        return new File(file, sb.toString());
    }

    private void ColorUtilsCompanion(File file, long j) {
        IsEnabledMessageCompanion(file, j).delete();
        this.ColorUtilsCompanion.IsEnabledMessage.IsEnabledMessage("oid", Long.valueOf(j));
    }

    @Override // com.microsoft.appcenter.persistence.Persistence
    public final void IsEnabledMessageCompanion(String str, String str2) {
        AppCenterLog.FlutterError();
        AppCenterLog.FlutterError();
        Map<String, List<Long>> map = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        List<Long> listRemove = map.remove(sb.toString());
        File file = new File(this.Messages_gKt, str);
        if (listRemove != null) {
            for (Long l : listRemove) {
                AppCenterLog.FlutterError();
                ColorUtilsCompanion(file, l.longValue());
                this.IsEnabledMessageCompanion.remove(l);
            }
        }
    }

    @Override // com.microsoft.appcenter.persistence.Persistence
    public final void FlutterError(String str) {
        AppCenterLog.FlutterError();
        File file = new File(this.Messages_gKt, str);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        }
        file.delete();
        this.ColorUtilsCompanion.IsEnabledMessage.IsEnabledMessage("persistence_group", str);
        Iterator<String> it = this.IsEnabledMessage.keySet().iterator();
        while (it.hasNext()) {
            if (it.next().startsWith(str)) {
                it.remove();
            }
        }
    }

    @Override // com.microsoft.appcenter.persistence.Persistence
    public final int ColorUtilsCompanion(String str) {
        StorageHelper.DatabaseStorage.DatabaseScanner databaseScanner = new StorageHelper.DatabaseStorage.DatabaseScanner(new DatabaseManager.Scanner(this.ColorUtilsCompanion.IsEnabledMessage, "persistence_group", str, true, (byte) 0), (byte) 0);
        int iIsEnabledMessageCompanion = databaseScanner.IsEnabledMessage.IsEnabledMessageCompanion();
        databaseScanner.close();
        return iIsEnabledMessageCompanion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.microsoft.appcenter.persistence.Persistence
    public final String IsEnabledMessageCompanion(String str, int i, List<Log> list) {
        Iterator<ContentValues> it;
        AppCenterLog.FlutterError();
        StorageHelper.DatabaseStorage.DatabaseScanner databaseScanner = new StorageHelper.DatabaseStorage.DatabaseScanner(new DatabaseManager.Scanner(this.ColorUtilsCompanion.IsEnabledMessage, "persistence_group", str, false, (byte) 0), (byte) 0);
        TreeMap treeMap = new TreeMap();
        ArrayList arrayList = new ArrayList();
        File file = new File(this.Messages_gKt, str);
        Iterator<ContentValues> it2 = databaseScanner.iterator();
        int i2 = 0;
        while (it2.hasNext() && i2 < i) {
            ContentValues next = it2.next();
            Long asLong = next.getAsLong("oid");
            if (asLong == null) {
                AppCenterLog.IsEnabledMessageCompanion();
                it = it2;
                String str2 = "oid";
                StorageHelper.DatabaseStorage.DatabaseScanner databaseScanner2 = new StorageHelper.DatabaseStorage.DatabaseScanner(new DatabaseManager.Scanner(this.ColorUtilsCompanion.IsEnabledMessage, "persistence_group", str, true, (byte) 0), (byte) 0);
                Iterator<ContentValues> it3 = databaseScanner2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    String str3 = str2;
                    Long asLong2 = it3.next().getAsLong(str3);
                    if (!this.IsEnabledMessageCompanion.contains(asLong2) && !treeMap.containsKey(asLong2)) {
                        ColorUtilsCompanion(file, asLong2.longValue());
                        AppCenterLog.IsEnabledMessageCompanion();
                        break;
                    }
                    str2 = str3;
                }
                databaseScanner2.close();
            } else {
                it = it2;
                if (this.IsEnabledMessageCompanion.contains(asLong)) {
                    continue;
                } else {
                    try {
                        String asString = next.getAsString("log");
                        if (asString == null) {
                            File fileIsEnabledMessageCompanion = IsEnabledMessageCompanion(file, asLong.longValue());
                            AppCenterLog.FlutterError();
                            asString = StorageHelper.InternalStorage.ColorUtils(fileIsEnabledMessageCompanion);
                            if (asString == null) {
                                throw new JSONException("Log payload is null and not stored as a file.");
                            }
                        }
                        LogSerializer logSerializer = this.ColorUtils;
                        if (logSerializer == null) {
                            throw new IllegalStateException("logSerializer not configured");
                        }
                        treeMap.put(asLong, logSerializer.deserializeLog(asString));
                        i2++;
                    } catch (JSONException unused) {
                        AppCenterLog.ColorUtilsCompanion();
                        arrayList.add(asLong);
                    }
                }
            }
            it2 = it;
        }
        databaseScanner.close();
        if (arrayList.size() > 0) {
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                ColorUtilsCompanion(file, ((Long) it4.next()).longValue());
            }
            AppCenterLog.ToggleMessage();
        }
        if (treeMap.size() <= 0) {
            AppCenterLog.FlutterError();
            return null;
        }
        String string = UUIDUtils.IsEnabledMessageCompanion().toString();
        treeMap.size();
        AppCenterLog.FlutterError();
        AppCenterLog.FlutterError();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : treeMap.entrySet()) {
            Long l = (Long) entry.getKey();
            this.IsEnabledMessageCompanion.add(l);
            arrayList2.add(l);
            list.add(entry.getValue());
            ((Log) entry.getValue()).getSid();
            AppCenterLog.FlutterError();
        }
        Map<String, List<Long>> map = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(string);
        map.put(sb.toString(), arrayList2);
        return string;
    }

    @Override // com.microsoft.appcenter.persistence.Persistence
    public final void ColorUtils() {
        this.IsEnabledMessageCompanion.clear();
        this.IsEnabledMessage.clear();
        AppCenterLog.FlutterError();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.ColorUtilsCompanion.close();
    }

    static {
        ContentValues contentValues = new ContentValues();
        contentValues.put("persistence_group", "");
        contentValues.put("log", "");
        FlutterError = contentValues;
    }
}
