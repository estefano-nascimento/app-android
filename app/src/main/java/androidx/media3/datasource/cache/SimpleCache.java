package androidx.media3.datasource.cache;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.ConditionVariable;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.database.DatabaseIOException;
import androidx.media3.database.VersionTable;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CachedContent;
import androidx.media3.datasource.cache.CachedContentIndex;
import androidx.media3.datasource.cache.ContentMetadata;
import com.google.common.collect.ImmutableSet;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes6.dex */
public final class SimpleCache implements Cache {
    private static final HashSet<File> IsEnabledMessage = new HashSet<>();
    private final boolean ArtificialStackFrames;
    private final CachedContentIndex ColorUtils;
    private final CacheFileMetadataIndex ColorUtilsCompanion;
    private final File FlutterError;
    private final CacheEvictor IsEnabledMessageCompanion;
    private long Messages_gKt;
    private final Random ToggleMessage;
    private Cache.CacheException ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private long WakelockPlusApiCodec;
    private final HashMap<String, ArrayList<Cache.Listener>> WakelockPlusApiCompanion;

    static /* synthetic */ void ColorUtils(SimpleCache simpleCache) {
        SQLiteDatabase writableDatabase;
        CachedContentIndex.Storage storage;
        if (!simpleCache.FlutterError.exists()) {
            try {
                ColorUtils(simpleCache.FlutterError);
            } catch (Cache.CacheException e) {
                simpleCache.ToggleMessageCompanion = e;
                return;
            }
        }
        File[] fileArrListFiles = simpleCache.FlutterError.listFiles();
        if (fileArrListFiles == null) {
            StringBuilder sb = new StringBuilder("Failed to list cache directory files: ");
            sb.append(simpleCache.FlutterError);
            String string = sb.toString();
            Log.FlutterError("SimpleCache", string);
            simpleCache.ToggleMessageCompanion = new Cache.CacheException(string);
            return;
        }
        long jColorUtils = ColorUtils(fileArrListFiles);
        simpleCache.WakelockPlusApiCodec = jColorUtils;
        if (jColorUtils == -1) {
            try {
                File file = simpleCache.FlutterError;
                long jNextLong = new SecureRandom().nextLong();
                long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
                String string2 = Long.toString(jAbs, 16);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string2);
                sb2.append(".uid");
                File file2 = new File(file, sb2.toString());
                if (file2.createNewFile()) {
                    simpleCache.WakelockPlusApiCodec = jAbs;
                } else {
                    StringBuilder sb3 = new StringBuilder("Failed to create UID file: ");
                    sb3.append(file2);
                    throw new IOException(sb3.toString());
                }
            } catch (IOException e2) {
                StringBuilder sb4 = new StringBuilder("Failed to create cache UID: ");
                sb4.append(simpleCache.FlutterError);
                String string3 = sb4.toString();
                Log.ColorUtilsCompanion("SimpleCache", string3, e2);
                simpleCache.ToggleMessageCompanion = new Cache.CacheException(string3, e2);
                return;
            }
        }
        try {
            CachedContentIndex cachedContentIndex = simpleCache.ColorUtils;
            long j = simpleCache.WakelockPlusApiCodec;
            cachedContentIndex.ColorUtils.ColorUtilsCompanion(j);
            CachedContentIndex.Storage storage2 = cachedContentIndex.IsEnabledMessageCompanion;
            if (storage2 != null) {
                storage2.ColorUtilsCompanion(j);
            }
            if (!cachedContentIndex.ColorUtils.IsEnabledMessageCompanion() && (storage = cachedContentIndex.IsEnabledMessageCompanion) != null && storage.IsEnabledMessageCompanion()) {
                cachedContentIndex.IsEnabledMessageCompanion.IsEnabledMessageCompanion(cachedContentIndex.FlutterError, cachedContentIndex.IsEnabledMessage);
                cachedContentIndex.ColorUtils.IsEnabledMessageCompanion(cachedContentIndex.FlutterError);
            } else {
                cachedContentIndex.ColorUtils.IsEnabledMessageCompanion(cachedContentIndex.FlutterError, cachedContentIndex.IsEnabledMessage);
            }
            CachedContentIndex.Storage storage3 = cachedContentIndex.IsEnabledMessageCompanion;
            if (storage3 != null) {
                storage3.IsEnabledMessage();
                cachedContentIndex.IsEnabledMessageCompanion = null;
            }
            CacheFileMetadataIndex cacheFileMetadataIndex = simpleCache.ColorUtilsCompanion;
            if (cacheFileMetadataIndex == null) {
                simpleCache.ColorUtilsCompanion(simpleCache.FlutterError, true, fileArrListFiles, null);
            } else {
                try {
                    String hexString = Long.toHexString(simpleCache.WakelockPlusApiCodec);
                    StringBuilder sb5 = new StringBuilder("ExoPlayerCacheFileMetadata");
                    sb5.append(hexString);
                    cacheFileMetadataIndex.FlutterError = sb5.toString();
                    if (VersionTable.FlutterError(cacheFileMetadataIndex.IsEnabledMessage.getReadableDatabase(), 2, hexString) != 1) {
                        writableDatabase = cacheFileMetadataIndex.IsEnabledMessage.getWritableDatabase();
                        writableDatabase.beginTransactionNonExclusive();
                        try {
                            VersionTable.ColorUtils(writableDatabase, 2, hexString, 1);
                            String str = cacheFileMetadataIndex.FlutterError;
                            StringBuilder sb6 = new StringBuilder("DROP TABLE IF EXISTS ");
                            sb6.append(str);
                            writableDatabase.execSQL(sb6.toString());
                            StringBuilder sb7 = new StringBuilder("CREATE TABLE ");
                            sb7.append(cacheFileMetadataIndex.FlutterError);
                            sb7.append(" (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                            writableDatabase.execSQL(sb7.toString());
                            writableDatabase.setTransactionSuccessful();
                            writableDatabase.endTransaction();
                        } finally {
                        }
                    }
                    Map<String, CacheFileMetadata> mapIsEnabledMessage = simpleCache.ColorUtilsCompanion.IsEnabledMessage();
                    simpleCache.ColorUtilsCompanion(simpleCache.FlutterError, true, fileArrListFiles, mapIsEnabledMessage);
                    CacheFileMetadataIndex cacheFileMetadataIndex2 = simpleCache.ColorUtilsCompanion;
                    Set<String> setKeySet = mapIsEnabledMessage.keySet();
                    Assertions.FlutterError(cacheFileMetadataIndex2.FlutterError);
                    try {
                        writableDatabase = cacheFileMetadataIndex2.IsEnabledMessage.getWritableDatabase();
                        writableDatabase.beginTransactionNonExclusive();
                        try {
                            Iterator<String> it = setKeySet.iterator();
                            while (it.hasNext()) {
                                writableDatabase.delete(cacheFileMetadataIndex2.FlutterError, "name = ?", new String[]{it.next()});
                            }
                            writableDatabase.setTransactionSuccessful();
                            writableDatabase.endTransaction();
                        } finally {
                        }
                    } catch (SQLException e3) {
                        throw new DatabaseIOException(e3);
                    }
                } catch (SQLException e4) {
                    throw new DatabaseIOException(e4);
                }
            }
            CachedContentIndex cachedContentIndex2 = simpleCache.ColorUtils;
            Iterator it2 = ImmutableSet.copyOf((Collection) cachedContentIndex2.FlutterError.keySet()).iterator();
            while (it2.hasNext()) {
                cachedContentIndex2.ColorUtilsCompanion((String) it2.next());
            }
            try {
                simpleCache.ColorUtils.ColorUtilsCompanion();
            } catch (IOException e5) {
                Log.ColorUtilsCompanion("SimpleCache", "Storing index file failed", e5);
            }
        } catch (IOException e6) {
            StringBuilder sb8 = new StringBuilder("Failed to initialize cache indices: ");
            sb8.append(simpleCache.FlutterError);
            String string4 = sb8.toString();
            Log.ColorUtilsCompanion("SimpleCache", string4, e6);
            simpleCache.ToggleMessageCompanion = new Cache.CacheException(string4, e6);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.datasource.cache.SimpleCache$1, reason: invalid class name */
    class AnonymousClass1 extends Thread {
        final /* synthetic */ ConditionVariable ColorUtilsCompanion;
        final /* synthetic */ SimpleCache IsEnabledMessageCompanion;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (this.IsEnabledMessageCompanion) {
                this.ColorUtilsCompanion.open();
                SimpleCache.ColorUtils(this.IsEnabledMessageCompanion);
                CacheEvictor unused = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
            }
        }
    }

    private NavigableSet<CacheSpan> ColorUtils(String str) {
        TreeSet treeSet;
        synchronized (this) {
            Assertions.FlutterError(!this.WakelockPlusApi);
            CachedContent cachedContent = this.ColorUtils.FlutterError.get(str);
            if (cachedContent == null || cachedContent.ColorUtils.isEmpty()) {
                treeSet = new TreeSet();
            } else {
                treeSet = new TreeSet((Collection) cachedContent.ColorUtils);
            }
        }
        return treeSet;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public final long FlutterError() {
        long j;
        synchronized (this) {
            Assertions.FlutterError(!this.WakelockPlusApi);
            j = this.Messages_gKt;
        }
        return j;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public final CacheSpan IsEnabledMessage(String str, long j, long j2) throws InterruptedException, Cache.CacheException {
        CacheSpan cacheSpanFlutterError;
        synchronized (this) {
            Assertions.FlutterError(!this.WakelockPlusApi);
            synchronized (this) {
                Cache.CacheException cacheException = this.ToggleMessageCompanion;
                if (cacheException != null) {
                    throw cacheException;
                }
            }
            return cacheSpanFlutterError;
        }
        while (true) {
            cacheSpanFlutterError = FlutterError(str, j, j2);
            if (cacheSpanFlutterError != null) {
                return cacheSpanFlutterError;
            }
            wait();
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    public final CacheSpan FlutterError(String str, long j, long j2) throws Cache.CacheException {
        SimpleCacheSpan simpleCacheSpanColorUtils;
        SimpleCacheSpan simpleCacheSpanFlutterError;
        synchronized (this) {
            Assertions.FlutterError(!this.WakelockPlusApi);
            synchronized (this) {
                Cache.CacheException cacheException = this.ToggleMessageCompanion;
                if (cacheException != null) {
                    throw cacheException;
                }
            }
        }
        CachedContent cachedContent = this.ColorUtils.FlutterError.get(str);
        if (cachedContent == null) {
            simpleCacheSpanFlutterError = SimpleCacheSpan.FlutterError(str, j, j2);
        } else {
            while (true) {
                simpleCacheSpanColorUtils = cachedContent.ColorUtils(j, j2);
                if (!simpleCacheSpanColorUtils.IsEnabledMessageCompanion || ((File) Assertions.FlutterError(simpleCacheSpanColorUtils.ColorUtils)).length() == simpleCacheSpanColorUtils.IsEnabledMessage) {
                    break;
                }
                IsEnabledMessageCompanion();
            }
            simpleCacheSpanFlutterError = simpleCacheSpanColorUtils;
        }
        if (simpleCacheSpanFlutterError.IsEnabledMessageCompanion) {
            return IsEnabledMessageCompanion(str, simpleCacheSpanFlutterError);
        }
        CachedContentIndex cachedContentIndex = this.ColorUtils;
        CachedContent cachedContentIsEnabledMessageCompanion = cachedContentIndex.FlutterError.get(str);
        if (cachedContentIsEnabledMessageCompanion == null) {
            cachedContentIsEnabledMessageCompanion = cachedContentIndex.IsEnabledMessageCompanion(str);
        }
        long j3 = simpleCacheSpanFlutterError.IsEnabledMessage;
        for (int i = 0; i < cachedContentIsEnabledMessageCompanion.FlutterError.size(); i++) {
            CachedContent.Range range = cachedContentIsEnabledMessageCompanion.FlutterError.get(i);
            long j4 = range.FlutterError;
            if (j4 <= j) {
                long j5 = range.IsEnabledMessage;
                if (j5 == -1 || j4 + j5 > j) {
                    return null;
                }
            } else {
                if (j3 == -1 || j + j3 > j4) {
                    return null;
                }
            }
        }
        cachedContentIsEnabledMessageCompanion.FlutterError.add(new CachedContent.Range(j, j3));
        return simpleCacheSpanFlutterError;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public final File ColorUtils(String str, long j, long j2) throws Cache.CacheException {
        synchronized (this) {
            Assertions.FlutterError(!this.WakelockPlusApi);
            synchronized (this) {
                Cache.CacheException cacheException = this.ToggleMessageCompanion;
                if (cacheException != null) {
                    throw cacheException;
                }
            }
            return SimpleCacheSpan.ColorUtilsCompanion(file, cachedContent.IsEnabledMessage, j, System.currentTimeMillis());
        }
        CachedContent cachedContent = this.ColorUtils.FlutterError.get(str);
        Assertions.FlutterError(cachedContent);
        Assertions.FlutterError(cachedContent.IsEnabledMessageCompanion(j, j2));
        if (!this.FlutterError.exists()) {
            ColorUtils(this.FlutterError);
            IsEnabledMessageCompanion();
        }
        this.IsEnabledMessageCompanion.ColorUtils(this, j2);
        File file = new File(this.FlutterError, Integer.toString(this.ToggleMessage.nextInt(10)));
        if (!file.exists()) {
            ColorUtils(file);
        }
        return SimpleCacheSpan.ColorUtilsCompanion(file, cachedContent.IsEnabledMessage, j, System.currentTimeMillis());
    }

    @Override // androidx.media3.datasource.cache.Cache
    public final void ColorUtils(File file, long j) throws Cache.CacheException {
        synchronized (this) {
            boolean z = true;
            Assertions.FlutterError(!this.WakelockPlusApi);
            if (file.exists()) {
                if (j == 0) {
                    file.delete();
                    return;
                }
                SimpleCacheSpan simpleCacheSpan = (SimpleCacheSpan) Assertions.FlutterError(SimpleCacheSpan.IsEnabledMessage(file, j, this.ColorUtils));
                CachedContent cachedContent = (CachedContent) Assertions.FlutterError(this.ColorUtils.FlutterError.get(simpleCacheSpan.ColorUtilsCompanion));
                Assertions.FlutterError(cachedContent.IsEnabledMessageCompanion(simpleCacheSpan.ToggleMessageCompanion, simpleCacheSpan.IsEnabledMessage));
                long jIsEnabledMessageCompanion = ContentMetadata.CC.IsEnabledMessageCompanion(cachedContent.IsEnabledMessageCompanion);
                if (jIsEnabledMessageCompanion != -1) {
                    if (simpleCacheSpan.ToggleMessageCompanion + simpleCacheSpan.IsEnabledMessage > jIsEnabledMessageCompanion) {
                        z = false;
                    }
                    Assertions.FlutterError(z);
                }
                if (this.ColorUtilsCompanion != null) {
                    try {
                        this.ColorUtilsCompanion.IsEnabledMessageCompanion(file.getName(), simpleCacheSpan.IsEnabledMessage, simpleCacheSpan.FlutterError);
                        ColorUtilsCompanion(simpleCacheSpan);
                        try {
                            this.ColorUtils.ColorUtilsCompanion();
                            notifyAll();
                            return;
                        } catch (IOException e) {
                            throw new Cache.CacheException(e);
                        }
                    } catch (IOException e2) {
                        throw new Cache.CacheException(e2);
                    }
                }
                ColorUtilsCompanion(simpleCacheSpan);
                this.ColorUtils.ColorUtilsCompanion();
                notifyAll();
                return;
            }
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    public final void ColorUtilsCompanion(CacheSpan cacheSpan) {
        synchronized (this) {
            Assertions.FlutterError(!this.WakelockPlusApi);
            CachedContent cachedContent = (CachedContent) Assertions.FlutterError(this.ColorUtils.FlutterError.get(cacheSpan.ColorUtilsCompanion));
            long j = cacheSpan.ToggleMessageCompanion;
            for (int i = 0; i < cachedContent.FlutterError.size(); i++) {
                if (cachedContent.FlutterError.get(i).FlutterError == j) {
                    cachedContent.FlutterError.remove(i);
                    this.ColorUtils.ColorUtilsCompanion(cachedContent.ColorUtilsCompanion);
                    notifyAll();
                }
            }
            throw new IllegalStateException();
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    public final void IsEnabledMessageCompanion(String str) {
        synchronized (this) {
            Assertions.FlutterError(!this.WakelockPlusApi);
            Iterator<CacheSpan> it = ColorUtils(str).iterator();
            while (it.hasNext()) {
                FlutterError(it.next());
            }
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    public final void IsEnabledMessage(CacheSpan cacheSpan) {
        synchronized (this) {
            Assertions.FlutterError(!this.WakelockPlusApi);
            FlutterError(cacheSpan);
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    public final long IsEnabledMessageCompanion(String str, long j, long j2) {
        long jMin;
        synchronized (this) {
            Assertions.FlutterError(!this.WakelockPlusApi);
            if (j2 == -1) {
                j2 = Long.MAX_VALUE;
            }
            CachedContent cachedContent = this.ColorUtils.FlutterError.get(str);
            if (cachedContent != null) {
                Assertions.ColorUtilsCompanion(j >= 0);
                Assertions.ColorUtilsCompanion(j2 >= 0);
                SimpleCacheSpan simpleCacheSpanColorUtils = cachedContent.ColorUtils(j, j2);
                if (true ^ simpleCacheSpanColorUtils.IsEnabledMessageCompanion) {
                    if (simpleCacheSpanColorUtils.IsEnabledMessage != -1) {
                        j = simpleCacheSpanColorUtils.IsEnabledMessage;
                    }
                    jMin = -Math.min(j, j2);
                } else {
                    long j3 = j + j2;
                    j = j3 >= 0 ? j3 : Long.MAX_VALUE;
                    long jMax = simpleCacheSpanColorUtils.ToggleMessageCompanion + simpleCacheSpanColorUtils.IsEnabledMessage;
                    if (jMax < j) {
                        for (SimpleCacheSpan simpleCacheSpan : cachedContent.ColorUtils.tailSet(simpleCacheSpanColorUtils, false)) {
                            if (simpleCacheSpan.ToggleMessageCompanion > jMax) {
                                break;
                            }
                            jMax = Math.max(jMax, simpleCacheSpan.ToggleMessageCompanion + simpleCacheSpan.IsEnabledMessage);
                            if (jMax >= j) {
                                break;
                            }
                        }
                    }
                    jMin = Math.min(jMax - j, j2);
                }
            } else {
                jMin = -j2;
            }
        }
        return jMin;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public final long ColorUtilsCompanion(String str, long j, long j2) {
        long j3;
        synchronized (this) {
            long j4 = j2 == -1 ? Long.MAX_VALUE : j + j2;
            long j5 = j4 < 0 ? Long.MAX_VALUE : j4;
            long j6 = j;
            j3 = 0;
            while (j6 < j5) {
                long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, j6, j5 - j6);
                if (jIsEnabledMessageCompanion > 0) {
                    j3 += jIsEnabledMessageCompanion;
                } else {
                    jIsEnabledMessageCompanion = -jIsEnabledMessageCompanion;
                }
                j6 += jIsEnabledMessageCompanion;
            }
        }
        return j3;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public final void IsEnabledMessage(String str, ContentMetadataMutations contentMetadataMutations) throws Cache.CacheException {
        try {
            synchronized (this) {
                Assertions.FlutterError(!this.WakelockPlusApi);
                synchronized (this) {
                    Cache.CacheException cacheException = this.ToggleMessageCompanion;
                    if (cacheException != null) {
                        throw cacheException;
                    }
                }
                return;
            }
            this.ColorUtils.ColorUtilsCompanion();
            return;
        } catch (IOException e) {
            throw new Cache.CacheException(e);
        }
        CachedContentIndex cachedContentIndex = this.ColorUtils;
        CachedContent cachedContentIsEnabledMessageCompanion = cachedContentIndex.FlutterError.get(str);
        if (cachedContentIsEnabledMessageCompanion == null) {
            cachedContentIsEnabledMessageCompanion = cachedContentIndex.IsEnabledMessageCompanion(str);
        }
        DefaultContentMetadata defaultContentMetadata = cachedContentIsEnabledMessageCompanion.IsEnabledMessageCompanion;
        Map<String, byte[]> mapIsEnabledMessageCompanion = DefaultContentMetadata.IsEnabledMessageCompanion(defaultContentMetadata.IsEnabledMessageCompanion, contentMetadataMutations);
        cachedContentIsEnabledMessageCompanion.IsEnabledMessageCompanion = DefaultContentMetadata.IsEnabledMessage(defaultContentMetadata.IsEnabledMessageCompanion, mapIsEnabledMessageCompanion) ? defaultContentMetadata : new DefaultContentMetadata(mapIsEnabledMessageCompanion);
        if (!r2.equals(defaultContentMetadata)) {
            cachedContentIndex.ColorUtils.IsEnabledMessage(cachedContentIsEnabledMessageCompanion);
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    public final ContentMetadata IsEnabledMessage(String str) {
        DefaultContentMetadata defaultContentMetadata;
        synchronized (this) {
            Assertions.FlutterError(!this.WakelockPlusApi);
            CachedContent cachedContent = this.ColorUtils.FlutterError.get(str);
            if (cachedContent == null) {
                defaultContentMetadata = DefaultContentMetadata.IsEnabledMessage;
            } else {
                defaultContentMetadata = cachedContent.IsEnabledMessageCompanion;
            }
        }
        return defaultContentMetadata;
    }

    private void ColorUtilsCompanion(File file, boolean z, File[] fileArr, Map<String, CacheFileMetadata> map) {
        long j;
        long j2;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                ColorUtilsCompanion(file2, false, file2.listFiles(), map);
            } else if (!z || (!CachedContentIndex.IsEnabledMessage(name) && !name.endsWith(".uid"))) {
                CacheFileMetadata cacheFileMetadataRemove = map != null ? map.remove(name) : null;
                if (cacheFileMetadataRemove != null) {
                    j = cacheFileMetadataRemove.ColorUtilsCompanion;
                    j2 = cacheFileMetadataRemove.IsEnabledMessage;
                } else {
                    j = -1;
                    j2 = -9223372036854775807L;
                }
                SimpleCacheSpan simpleCacheSpanFlutterError = SimpleCacheSpan.FlutterError(file2, j, j2, this.ColorUtils);
                if (simpleCacheSpanFlutterError != null) {
                    ColorUtilsCompanion(simpleCacheSpanFlutterError);
                } else {
                    file2.delete();
                }
            }
        }
    }

    private SimpleCacheSpan IsEnabledMessageCompanion(String str, SimpleCacheSpan simpleCacheSpan) {
        boolean z;
        File file;
        if (!this.ArtificialStackFrames) {
            return simpleCacheSpan;
        }
        String name = ((File) Assertions.FlutterError(simpleCacheSpan.ColorUtils)).getName();
        long j = simpleCacheSpan.IsEnabledMessage;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CacheFileMetadataIndex cacheFileMetadataIndex = this.ColorUtilsCompanion;
        if (cacheFileMetadataIndex != null) {
            try {
                cacheFileMetadataIndex.IsEnabledMessageCompanion(name, j, jCurrentTimeMillis);
            } catch (IOException unused) {
                Log.ColorUtils("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        CachedContent cachedContent = (CachedContent) Assertions.FlutterError(this.ColorUtils.FlutterError.get(str));
        Assertions.FlutterError(cachedContent.ColorUtils.remove(simpleCacheSpan));
        File file2 = (File) Assertions.FlutterError(simpleCacheSpan.ColorUtils);
        if (z) {
            File fileColorUtilsCompanion = SimpleCacheSpan.ColorUtilsCompanion((File) Assertions.FlutterError(file2.getParentFile()), cachedContent.IsEnabledMessage, simpleCacheSpan.ToggleMessageCompanion, jCurrentTimeMillis);
            if (file2.renameTo(fileColorUtilsCompanion)) {
                file = fileColorUtilsCompanion;
            } else {
                StringBuilder sb = new StringBuilder("Failed to rename ");
                sb.append(file2);
                sb.append(" to ");
                sb.append(fileColorUtilsCompanion);
                Log.ColorUtils("CachedContent", sb.toString());
                file = file2;
            }
        } else {
            file = file2;
        }
        Assertions.FlutterError(simpleCacheSpan.IsEnabledMessageCompanion);
        SimpleCacheSpan simpleCacheSpan2 = new SimpleCacheSpan(simpleCacheSpan.ColorUtilsCompanion, simpleCacheSpan.ToggleMessageCompanion, simpleCacheSpan.IsEnabledMessage, jCurrentTimeMillis, file);
        cachedContent.ColorUtils.add(simpleCacheSpan2);
        ArrayList<Cache.Listener> arrayList = this.WakelockPlusApiCompanion.get(simpleCacheSpan.ColorUtilsCompanion);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).ColorUtils(this, simpleCacheSpan, simpleCacheSpan2);
            }
        }
        this.IsEnabledMessageCompanion.ColorUtils(this, simpleCacheSpan, simpleCacheSpan2);
        return simpleCacheSpan2;
    }

    private void ColorUtilsCompanion(SimpleCacheSpan simpleCacheSpan) {
        CachedContentIndex cachedContentIndex = this.ColorUtils;
        String str = simpleCacheSpan.ColorUtilsCompanion;
        CachedContent cachedContentIsEnabledMessageCompanion = cachedContentIndex.FlutterError.get(str);
        if (cachedContentIsEnabledMessageCompanion == null) {
            cachedContentIsEnabledMessageCompanion = cachedContentIndex.IsEnabledMessageCompanion(str);
        }
        cachedContentIsEnabledMessageCompanion.ColorUtils.add(simpleCacheSpan);
        this.Messages_gKt += simpleCacheSpan.IsEnabledMessage;
        ArrayList<Cache.Listener> arrayList = this.WakelockPlusApiCompanion.get(simpleCacheSpan.ColorUtilsCompanion);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).IsEnabledMessage(this, simpleCacheSpan);
            }
        }
        this.IsEnabledMessageCompanion.IsEnabledMessage(this, simpleCacheSpan);
    }

    private void FlutterError(CacheSpan cacheSpan) {
        CachedContent cachedContent = this.ColorUtils.FlutterError.get(cacheSpan.ColorUtilsCompanion);
        if (cachedContent == null || !cachedContent.ColorUtils.remove(cacheSpan)) {
            return;
        }
        if (cacheSpan.ColorUtils != null) {
            cacheSpan.ColorUtils.delete();
        }
        this.Messages_gKt -= cacheSpan.IsEnabledMessage;
        if (this.ColorUtilsCompanion != null) {
            String name = ((File) Assertions.FlutterError(cacheSpan.ColorUtils)).getName();
            try {
                CacheFileMetadataIndex cacheFileMetadataIndex = this.ColorUtilsCompanion;
                Assertions.FlutterError(cacheFileMetadataIndex.FlutterError);
                try {
                    cacheFileMetadataIndex.IsEnabledMessage.getWritableDatabase().delete(cacheFileMetadataIndex.FlutterError, "name = ?", new String[]{name});
                } catch (SQLException e) {
                    throw new DatabaseIOException(e);
                }
            } catch (IOException unused) {
                StringBuilder sb = new StringBuilder("Failed to remove file index entry for: ");
                sb.append(name);
                Log.ColorUtils("SimpleCache", sb.toString());
            }
        }
        this.ColorUtils.ColorUtilsCompanion(cachedContent.ColorUtilsCompanion);
        ArrayList<Cache.Listener> arrayList = this.WakelockPlusApiCompanion.get(cacheSpan.ColorUtilsCompanion);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).ColorUtils(cacheSpan);
            }
        }
        this.IsEnabledMessageCompanion.ColorUtils(cacheSpan);
    }

    private void IsEnabledMessageCompanion() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(this.ColorUtils.FlutterError.values()).iterator();
        while (it.hasNext()) {
            for (SimpleCacheSpan simpleCacheSpan : ((CachedContent) it.next()).ColorUtils) {
                if (((File) Assertions.FlutterError(simpleCacheSpan.ColorUtils)).length() != simpleCacheSpan.IsEnabledMessage) {
                    arrayList.add(simpleCacheSpan);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            FlutterError((CacheSpan) arrayList.get(i));
        }
    }

    private static long ColorUtils(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                } catch (NumberFormatException unused) {
                    StringBuilder sb = new StringBuilder("Malformed UID file: ");
                    sb.append(file);
                    Log.FlutterError("SimpleCache", sb.toString());
                    file.delete();
                }
            }
        }
        return -1L;
    }

    private static void ColorUtils(File file) throws Cache.CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        StringBuilder sb = new StringBuilder("Failed to create cache directory: ");
        sb.append(file);
        String string = sb.toString();
        Log.FlutterError("SimpleCache", string);
        throw new Cache.CacheException(string);
    }
}
