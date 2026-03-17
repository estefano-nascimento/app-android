package androidx.media3.datasource.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.AtomicFile;
import androidx.media3.common.util.Util;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.database.DatabaseProvider;
import androidx.media3.database.VersionTable;
import androidx.media3.datasource.cache.ContentMetadata;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes6.dex */
class CachedContentIndex {
    Storage ColorUtils;
    private final SparseBooleanArray ColorUtilsCompanion;
    final HashMap<String, CachedContent> FlutterError;
    final SparseArray<String> IsEnabledMessage;
    Storage IsEnabledMessageCompanion;
    private final SparseBooleanArray ToggleMessageCompanion;

    interface Storage {
        void ColorUtilsCompanion(long j);

        void ColorUtilsCompanion(HashMap<String, CachedContent> map) throws IOException;

        void IsEnabledMessage() throws IOException;

        void IsEnabledMessage(CachedContent cachedContent);

        void IsEnabledMessageCompanion(CachedContent cachedContent, boolean z);

        void IsEnabledMessageCompanion(HashMap<String, CachedContent> map) throws IOException;

        void IsEnabledMessageCompanion(HashMap<String, CachedContent> map, SparseArray<String> sparseArray) throws IOException;

        boolean IsEnabledMessageCompanion() throws IOException;
    }

    public static boolean IsEnabledMessage(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    public final void ColorUtilsCompanion() throws IOException {
        this.ColorUtils.ColorUtilsCompanion(this.FlutterError);
        int size = this.ToggleMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            this.IsEnabledMessage.remove(this.ToggleMessageCompanion.keyAt(i));
        }
        this.ToggleMessageCompanion.clear();
        this.ColorUtilsCompanion.clear();
    }

    public final void ColorUtilsCompanion(String str) {
        CachedContent cachedContent = this.FlutterError.get(str);
        if (cachedContent != null && cachedContent.ColorUtils.isEmpty() && cachedContent.FlutterError.isEmpty()) {
            this.FlutterError.remove(str);
            int i = cachedContent.IsEnabledMessage;
            boolean z = this.ColorUtilsCompanion.get(i);
            this.ColorUtils.IsEnabledMessageCompanion(cachedContent, z);
            if (z) {
                this.IsEnabledMessage.remove(i);
                this.ColorUtilsCompanion.delete(i);
            } else {
                this.IsEnabledMessage.put(i, null);
                this.ToggleMessageCompanion.put(i, true);
            }
        }
    }

    static class LegacyStorage implements Storage {
        private final boolean ColorUtils;
        private final Cipher ColorUtilsCompanion;
        private ReusableBufferedOutputStream FlutterError;
        private boolean IsEnabledMessage;
        private final AtomicFile IsEnabledMessageCompanion;
        private final SecretKeySpec ToggleMessage;
        private final SecureRandom ToggleMessageCompanion;

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void ColorUtilsCompanion(long j) {
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final boolean IsEnabledMessageCompanion() {
            AtomicFile atomicFile = this.IsEnabledMessageCompanion;
            return atomicFile.FlutterError.exists() || atomicFile.IsEnabledMessage.exists();
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void IsEnabledMessage() {
            AtomicFile atomicFile = this.IsEnabledMessageCompanion;
            atomicFile.FlutterError.delete();
            atomicFile.IsEnabledMessage.delete();
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void IsEnabledMessageCompanion(HashMap<String, CachedContent> map, SparseArray<String> sparseArray) {
            Assertions.FlutterError(!this.IsEnabledMessage);
            if (ColorUtils(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            AtomicFile atomicFile = this.IsEnabledMessageCompanion;
            atomicFile.FlutterError.delete();
            atomicFile.IsEnabledMessage.delete();
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void IsEnabledMessageCompanion(HashMap<String, CachedContent> map) throws Throwable {
            ReusableBufferedOutputStream reusableBufferedOutputStream;
            DataOutputStream dataOutputStream;
            DataOutputStream dataOutputStream2 = null;
            try {
                OutputStream outputStreamColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
                ReusableBufferedOutputStream reusableBufferedOutputStream2 = this.FlutterError;
                if (reusableBufferedOutputStream2 == null) {
                    this.FlutterError = new ReusableBufferedOutputStream(outputStreamColorUtils);
                } else {
                    reusableBufferedOutputStream2.FlutterError(outputStreamColorUtils);
                }
                reusableBufferedOutputStream = this.FlutterError;
                dataOutputStream = new DataOutputStream(reusableBufferedOutputStream);
            } catch (Throwable th) {
                th = th;
            }
            try {
                dataOutputStream.writeInt(2);
                dataOutputStream.writeInt(this.ColorUtils ? 1 : 0);
                if (this.ColorUtils) {
                    byte[] bArr = new byte[16];
                    ((SecureRandom) Util.ColorUtilsCompanion(this.ToggleMessageCompanion)).nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        ((Cipher) Util.ColorUtilsCompanion(this.ColorUtilsCompanion)).init(1, (Key) Util.ColorUtilsCompanion(this.ToggleMessage), new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        dataOutputStream = new DataOutputStream(new CipherOutputStream(reusableBufferedOutputStream, this.ColorUtilsCompanion));
                    } catch (InvalidAlgorithmParameterException e) {
                        e = e;
                        throw new IllegalStateException(e);
                    } catch (InvalidKeyException e2) {
                        e = e2;
                        throw new IllegalStateException(e);
                    }
                }
                dataOutputStream.writeInt(map.size());
                int iColorUtils = 0;
                for (CachedContent cachedContent : map.values()) {
                    dataOutputStream.writeInt(cachedContent.IsEnabledMessage);
                    dataOutputStream.writeUTF(cachedContent.ColorUtilsCompanion);
                    CachedContentIndex.IsEnabledMessageCompanion(cachedContent.IsEnabledMessageCompanion, dataOutputStream);
                    iColorUtils += ColorUtils(cachedContent, 2);
                }
                dataOutputStream.writeInt(iColorUtils);
                AtomicFile atomicFile = this.IsEnabledMessageCompanion;
                dataOutputStream.close();
                atomicFile.IsEnabledMessage.delete();
                Util.FlutterError((Closeable) null);
                this.IsEnabledMessage = false;
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream2 = dataOutputStream;
                Util.FlutterError(dataOutputStream2);
                throw th;
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void ColorUtilsCompanion(HashMap<String, CachedContent> map) throws Throwable {
            if (this.IsEnabledMessage) {
                IsEnabledMessageCompanion(map);
            }
        }

        private boolean ColorUtils(HashMap<String, CachedContent> map, SparseArray<String> sparseArray) throws Throwable {
            DefaultContentMetadata defaultContentMetadataIsEnabledMessage;
            AtomicFile atomicFile = this.IsEnabledMessageCompanion;
            if (!atomicFile.FlutterError.exists() && !atomicFile.IsEnabledMessage.exists()) {
                return true;
            }
            DataInputStream dataInputStream = null;
            try {
                AtomicFile atomicFile2 = this.IsEnabledMessageCompanion;
                if (atomicFile2.IsEnabledMessage.exists()) {
                    atomicFile2.FlutterError.delete();
                    atomicFile2.IsEnabledMessage.renameTo(atomicFile2.FlutterError);
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(atomicFile2.FlutterError));
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int i = dataInputStream2.readInt();
                    if (i < 0 || i > 2) {
                        Util.FlutterError(dataInputStream2);
                        return false;
                    }
                    if ((dataInputStream2.readInt() & 1) != 0) {
                        if (this.ColorUtilsCompanion != null) {
                            byte[] bArr = new byte[16];
                            dataInputStream2.readFully(bArr);
                            try {
                                this.ColorUtilsCompanion.init(2, (Key) Util.ColorUtilsCompanion(this.ToggleMessage), new IvParameterSpec(bArr));
                                dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.ColorUtilsCompanion));
                            } catch (InvalidAlgorithmParameterException e) {
                                e = e;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e2) {
                                e = e2;
                                throw new IllegalStateException(e);
                            }
                        } else {
                            Util.FlutterError(dataInputStream2);
                            return false;
                        }
                    } else if (this.ColorUtils) {
                        this.IsEnabledMessage = true;
                    }
                    int i2 = dataInputStream2.readInt();
                    int iColorUtils = 0;
                    for (int i3 = 0; i3 < i2; i3++) {
                        int i4 = dataInputStream2.readInt();
                        String utf = dataInputStream2.readUTF();
                        if (i < 2) {
                            long j = dataInputStream2.readLong();
                            ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
                            ContentMetadataMutations.IsEnabledMessage(contentMetadataMutations, j);
                            defaultContentMetadataIsEnabledMessage = DefaultContentMetadata.IsEnabledMessage;
                            Map<String, byte[]> mapIsEnabledMessageCompanion = DefaultContentMetadata.IsEnabledMessageCompanion(defaultContentMetadataIsEnabledMessage.IsEnabledMessageCompanion, contentMetadataMutations);
                            if (!DefaultContentMetadata.IsEnabledMessage(defaultContentMetadataIsEnabledMessage.IsEnabledMessageCompanion, mapIsEnabledMessageCompanion)) {
                                defaultContentMetadataIsEnabledMessage = new DefaultContentMetadata(mapIsEnabledMessageCompanion);
                            }
                        } else {
                            defaultContentMetadataIsEnabledMessage = CachedContentIndex.IsEnabledMessage(dataInputStream2);
                        }
                        CachedContent cachedContent = new CachedContent(i4, utf, defaultContentMetadataIsEnabledMessage);
                        map.put(cachedContent.ColorUtilsCompanion, cachedContent);
                        sparseArray.put(cachedContent.IsEnabledMessage, cachedContent.ColorUtilsCompanion);
                        iColorUtils += ColorUtils(cachedContent, i);
                    }
                    int i5 = dataInputStream2.readInt();
                    boolean z = dataInputStream2.read() == -1;
                    if (i5 == iColorUtils && z) {
                        Util.FlutterError(dataInputStream2);
                        return true;
                    }
                    Util.FlutterError(dataInputStream2);
                    return false;
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        Util.FlutterError(dataInputStream);
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        Util.FlutterError(dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private static int ColorUtils(CachedContent cachedContent, int i) {
            int i2;
            int iHashCode;
            int iHashCode2 = (cachedContent.IsEnabledMessage * 31) + cachedContent.ColorUtilsCompanion.hashCode();
            if (i < 2) {
                long jIsEnabledMessageCompanion = ContentMetadata.CC.IsEnabledMessageCompanion(cachedContent.IsEnabledMessageCompanion);
                i2 = iHashCode2 * 31;
                iHashCode = (int) (jIsEnabledMessageCompanion ^ (jIsEnabledMessageCompanion >>> 32));
            } else {
                i2 = iHashCode2 * 31;
                iHashCode = cachedContent.IsEnabledMessageCompanion.hashCode();
            }
            return i2 + iHashCode;
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void IsEnabledMessage(CachedContent cachedContent) {
            this.IsEnabledMessage = true;
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void IsEnabledMessageCompanion(CachedContent cachedContent, boolean z) {
            this.IsEnabledMessage = true;
        }
    }

    static final class DatabaseStorage implements Storage {
        private static final String[] FlutterError = {"id", Constants.KEY, "metadata"};
        private final SparseArray<CachedContent> ColorUtils;
        private String ColorUtilsCompanion;
        private final DatabaseProvider IsEnabledMessage;
        private String IsEnabledMessageCompanion;

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void ColorUtilsCompanion(long j) {
            String hexString = Long.toHexString(j);
            this.IsEnabledMessageCompanion = hexString;
            StringBuilder sb = new StringBuilder("ExoPlayerCacheIndex");
            sb.append(hexString);
            this.ColorUtilsCompanion = sb.toString();
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final boolean IsEnabledMessageCompanion() throws DatabaseIOException {
            try {
                return VersionTable.FlutterError(this.IsEnabledMessage.getReadableDatabase(), 1, (String) Assertions.FlutterError(this.IsEnabledMessageCompanion)) != -1;
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void IsEnabledMessage() throws DatabaseIOException {
            DatabaseProvider databaseProvider = this.IsEnabledMessage;
            String str = (String) Assertions.FlutterError(this.IsEnabledMessageCompanion);
            try {
                StringBuilder sb = new StringBuilder("ExoPlayerCacheIndex");
                sb.append(str);
                String string = sb.toString();
                SQLiteDatabase writableDatabase = databaseProvider.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    VersionTable.ColorUtils(writableDatabase, str);
                    StringBuilder sb2 = new StringBuilder("DROP TABLE IF EXISTS ");
                    sb2.append(string);
                    writableDatabase.execSQL(sb2.toString());
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void IsEnabledMessageCompanion(HashMap<String, CachedContent> map, SparseArray<String> sparseArray) throws IOException {
            Assertions.FlutterError(this.ColorUtils.size() == 0);
            try {
                if (VersionTable.FlutterError(this.IsEnabledMessage.getReadableDatabase(), 1, (String) Assertions.FlutterError(this.IsEnabledMessageCompanion)) != 1) {
                    SQLiteDatabase writableDatabase = this.IsEnabledMessage.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        FlutterError(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor cursorQuery = this.IsEnabledMessage.getReadableDatabase().query((String) Assertions.FlutterError(this.ColorUtilsCompanion), FlutterError, null, null, null, null, null);
                while (cursorQuery.moveToNext()) {
                    try {
                        CachedContent cachedContent = new CachedContent(cursorQuery.getInt(0), (String) Assertions.FlutterError(cursorQuery.getString(1)), CachedContentIndex.IsEnabledMessage(new DataInputStream(new ByteArrayInputStream(cursorQuery.getBlob(2)))));
                        map.put(cachedContent.ColorUtilsCompanion, cachedContent);
                        sparseArray.put(cachedContent.IsEnabledMessage, cachedContent.ColorUtilsCompanion);
                    } finally {
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (SQLiteException e) {
                map.clear();
                sparseArray.clear();
                throw new DatabaseIOException(e);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void IsEnabledMessageCompanion(HashMap<String, CachedContent> map) throws IOException {
            try {
                SQLiteDatabase writableDatabase = this.IsEnabledMessage.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    FlutterError(writableDatabase);
                    Iterator<CachedContent> it = map.values().iterator();
                    while (it.hasNext()) {
                        IsEnabledMessageCompanion(writableDatabase, it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.ColorUtils.clear();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void ColorUtilsCompanion(HashMap<String, CachedContent> map) throws IOException {
            if (this.ColorUtils.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.IsEnabledMessage.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i = 0; i < this.ColorUtils.size(); i++) {
                    try {
                        CachedContent cachedContentValueAt = this.ColorUtils.valueAt(i);
                        if (cachedContentValueAt != null) {
                            IsEnabledMessageCompanion(writableDatabase, cachedContentValueAt);
                        } else {
                            writableDatabase.delete((String) Assertions.FlutterError(this.ColorUtilsCompanion), "id = ?", new String[]{Integer.toString(this.ColorUtils.keyAt(i))});
                        }
                    } finally {
                        writableDatabase.endTransaction();
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.ColorUtils.clear();
            } catch (SQLException e) {
                throw new DatabaseIOException(e);
            }
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void IsEnabledMessage(CachedContent cachedContent) {
            this.ColorUtils.put(cachedContent.IsEnabledMessage, cachedContent);
        }

        @Override // androidx.media3.datasource.cache.CachedContentIndex.Storage
        public final void IsEnabledMessageCompanion(CachedContent cachedContent, boolean z) {
            if (z) {
                this.ColorUtils.delete(cachedContent.IsEnabledMessage);
            } else {
                this.ColorUtils.put(cachedContent.IsEnabledMessage, null);
            }
        }

        private void FlutterError(SQLiteDatabase sQLiteDatabase) throws DatabaseIOException {
            VersionTable.ColorUtils(sQLiteDatabase, 1, (String) Assertions.FlutterError(this.IsEnabledMessageCompanion), 1);
            String str = (String) Assertions.FlutterError(this.ColorUtilsCompanion);
            StringBuilder sb = new StringBuilder("DROP TABLE IF EXISTS ");
            sb.append(str);
            sQLiteDatabase.execSQL(sb.toString());
            StringBuilder sb2 = new StringBuilder("CREATE TABLE ");
            sb2.append(this.ColorUtilsCompanion);
            sb2.append(" (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
            sQLiteDatabase.execSQL(sb2.toString());
        }

        private void IsEnabledMessageCompanion(SQLiteDatabase sQLiteDatabase, CachedContent cachedContent) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            CachedContentIndex.IsEnabledMessageCompanion(cachedContent.IsEnabledMessageCompanion, new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(cachedContent.IsEnabledMessage));
            contentValues.put(Constants.KEY, cachedContent.ColorUtilsCompanion);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) Assertions.FlutterError(this.ColorUtilsCompanion), null, contentValues);
        }
    }

    static /* synthetic */ DefaultContentMetadata IsEnabledMessage(DataInputStream dataInputStream) throws IOException {
        int i = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            String utf = dataInputStream.readUTF();
            int i3 = dataInputStream.readInt();
            if (i3 < 0) {
                StringBuilder sb = new StringBuilder("Invalid value size: ");
                sb.append(i3);
                throw new IOException(sb.toString());
            }
            int iMin = Math.min(i3, 10485760);
            byte[] bArrCopyOf = Util.ColorUtilsCompanion;
            int i4 = 0;
            while (i4 != i3) {
                int i5 = i4 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i5);
                dataInputStream.readFully(bArrCopyOf, i4, iMin);
                iMin = Math.min(i3 - i5, 10485760);
                i4 = i5;
            }
            map.put(utf, bArrCopyOf);
        }
        return new DefaultContentMetadata(map);
    }

    static /* synthetic */ void IsEnabledMessageCompanion(DefaultContentMetadata defaultContentMetadata, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry<String, byte[]>> setEntrySet = defaultContentMetadata.IsEnabledMessageCompanion.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry<String, byte[]> entry : setEntrySet) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    final CachedContent IsEnabledMessageCompanion(String str) {
        SparseArray<String> sparseArray = this.IsEnabledMessage;
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            iKeyAt = i;
        }
        CachedContent cachedContent = new CachedContent(iKeyAt, str);
        this.FlutterError.put(str, cachedContent);
        this.IsEnabledMessage.put(iKeyAt, str);
        this.ColorUtilsCompanion.put(iKeyAt, true);
        this.ColorUtils.IsEnabledMessage(cachedContent);
        return cachedContent;
    }
}
