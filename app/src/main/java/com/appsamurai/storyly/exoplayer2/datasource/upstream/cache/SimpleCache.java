package com.appsamurai.storyly.exoplayer2.datasource.upstream.cache;

import android.os.ConditionVariable;
import com.appsamurai.storyly.exoplayer2.common.util.Assertions;
import com.appsamurai.storyly.exoplayer2.common.util.Log;
import com.appsamurai.storyly.exoplayer2.common.util.Util;
import com.appsamurai.storyly.exoplayer2.database.DatabaseIOException;
import com.appsamurai.storyly.exoplayer2.database.DatabaseProvider;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache;
import com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.ContentMetadata;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes4.dex */
public final class SimpleCache implements Cache {
    private static final int SUBDIRECTORY_COUNT = 10;
    private static final String TAG = "SimpleCache";
    private static final String UID_FILE_SUFFIX = ".uid";
    private static final HashSet<File> lockedCacheDirs = new HashSet<>();
    private final File cacheDir;
    private final CachedContentIndex contentIndex;
    private final CacheEvictor evictor;
    private final CacheFileMetadataIndex fileIndex;
    private Cache.CacheException initializationException;
    private final HashMap<String, ArrayList<Cache.Listener>> listeners;
    private final Random random;
    private boolean released;
    private long totalSpace;
    private final boolean touchCacheSpans;
    private long uid;

    public static boolean isCacheFolderLocked(File file) {
        boolean zContains;
        synchronized (SimpleCache.class) {
            zContains = lockedCacheDirs.contains(file.getAbsoluteFile());
        }
        return zContains;
    }

    public static void delete(File file, DatabaseProvider databaseProvider) {
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                file.delete();
                return;
            }
            if (databaseProvider != null) {
                long jLoadUid = loadUid(fileArrListFiles);
                if (jLoadUid != -1) {
                    try {
                        CacheFileMetadataIndex.delete(databaseProvider, jLoadUid);
                    } catch (DatabaseIOException unused) {
                        StringBuilder sb = new StringBuilder("Failed to delete file metadata: ");
                        sb.append(jLoadUid);
                        Log.w(TAG, sb.toString());
                    }
                    try {
                        CachedContentIndex.delete(databaseProvider, jLoadUid);
                    } catch (DatabaseIOException unused2) {
                        StringBuilder sb2 = new StringBuilder("Failed to delete file metadata: ");
                        sb2.append(jLoadUid);
                        Log.w(TAG, sb2.toString());
                    }
                }
            }
            Util.recursiveDelete(file);
        }
    }

    @Deprecated
    public SimpleCache(File file, CacheEvictor cacheEvictor) {
        this(file, cacheEvictor, (byte[]) null, false);
    }

    @Deprecated
    public SimpleCache(File file, CacheEvictor cacheEvictor, byte[] bArr) {
        this(file, cacheEvictor, bArr, bArr != null);
    }

    @Deprecated
    public SimpleCache(File file, CacheEvictor cacheEvictor, byte[] bArr, boolean z) {
        this(file, cacheEvictor, null, bArr, z, true);
    }

    public SimpleCache(File file, CacheEvictor cacheEvictor, DatabaseProvider databaseProvider) {
        this(file, cacheEvictor, databaseProvider, null, false, false);
    }

    public SimpleCache(File file, CacheEvictor cacheEvictor, DatabaseProvider databaseProvider, byte[] bArr, boolean z, boolean z2) {
        this(file, cacheEvictor, new CachedContentIndex(databaseProvider, file, bArr, z, z2), (databaseProvider == null || z2) ? null : new CacheFileMetadataIndex(databaseProvider));
    }

    SimpleCache(File file, CacheEvictor cacheEvictor, CachedContentIndex cachedContentIndex, CacheFileMetadataIndex cacheFileMetadataIndex) {
        if (!lockFolder(file)) {
            StringBuilder sb = new StringBuilder("Another SimpleCache instance uses the folder: ");
            sb.append(file);
            throw new IllegalStateException(sb.toString());
        }
        this.cacheDir = file;
        this.evictor = cacheEvictor;
        this.contentIndex = cachedContentIndex;
        this.fileIndex = cacheFileMetadataIndex;
        this.listeners = new HashMap<>();
        this.random = new Random();
        this.touchCacheSpans = cacheEvictor.requiresCacheSpanTouches();
        this.uid = -1L;
        final ConditionVariable conditionVariable = new ConditionVariable();
        new Thread("ExoPlayer:SimpleCacheInit") { // from class: com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.SimpleCache.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                synchronized (SimpleCache.this) {
                    conditionVariable.open();
                    SimpleCache.this.initialize();
                    SimpleCache.this.evictor.onCacheInitialized();
                }
            }
        }.start();
        conditionVariable.block();
    }

    public final void checkInitialization() throws Cache.CacheException {
        synchronized (this) {
            Cache.CacheException cacheException = this.initializationException;
            if (cacheException != null) {
                throw cacheException;
            }
        }
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final long getUid() {
        long j;
        synchronized (this) {
            j = this.uid;
        }
        return j;
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final void release() {
        File file;
        synchronized (this) {
            if (this.released) {
                return;
            }
            this.listeners.clear();
            removeStaleSpans();
            try {
                try {
                    this.contentIndex.store();
                    file = this.cacheDir;
                } catch (IOException e) {
                    Log.e(TAG, "Storing index file failed", e);
                    file = this.cacheDir;
                }
                unlockFolder(file);
                this.released = true;
            } catch (Throwable th) {
                unlockFolder(this.cacheDir);
                this.released = true;
                throw th;
            }
        }
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final NavigableSet<CacheSpan> addListener(String str, Cache.Listener listener) {
        NavigableSet<CacheSpan> cachedSpans;
        synchronized (this) {
            Assertions.checkState(!this.released);
            Assertions.checkNotNull(str);
            Assertions.checkNotNull(listener);
            ArrayList<Cache.Listener> arrayList = this.listeners.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.listeners.put(str, arrayList);
            }
            arrayList.add(listener);
            cachedSpans = getCachedSpans(str);
        }
        return cachedSpans;
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final void removeListener(String str, Cache.Listener listener) {
        synchronized (this) {
            if (this.released) {
                return;
            }
            ArrayList<Cache.Listener> arrayList = this.listeners.get(str);
            if (arrayList != null) {
                arrayList.remove(listener);
                if (arrayList.isEmpty()) {
                    this.listeners.remove(str);
                }
            }
        }
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final NavigableSet<CacheSpan> getCachedSpans(String str) {
        TreeSet treeSet;
        synchronized (this) {
            Assertions.checkState(!this.released);
            CachedContent cachedContent = this.contentIndex.get(str);
            if (cachedContent == null || cachedContent.isEmpty()) {
                treeSet = new TreeSet();
            } else {
                treeSet = new TreeSet((Collection) cachedContent.getSpans());
            }
        }
        return treeSet;
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final Set<String> getKeys() {
        HashSet hashSet;
        synchronized (this) {
            Assertions.checkState(!this.released);
            hashSet = new HashSet(this.contentIndex.getKeys());
        }
        return hashSet;
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final long getCacheSpace() {
        long j;
        synchronized (this) {
            Assertions.checkState(!this.released);
            j = this.totalSpace;
        }
        return j;
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final CacheSpan startReadWrite(String str, long j, long j2) throws InterruptedException, Cache.CacheException {
        CacheSpan cacheSpanStartReadWriteNonBlocking;
        synchronized (this) {
            Assertions.checkState(!this.released);
            checkInitialization();
            while (true) {
                cacheSpanStartReadWriteNonBlocking = startReadWriteNonBlocking(str, j, j2);
                if (cacheSpanStartReadWriteNonBlocking == null) {
                    wait();
                }
            }
        }
        return cacheSpanStartReadWriteNonBlocking;
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final CacheSpan startReadWriteNonBlocking(String str, long j, long j2) throws Cache.CacheException {
        synchronized (this) {
            Assertions.checkState(!this.released);
            checkInitialization();
            SimpleCacheSpan span = getSpan(str, j, j2);
            if (span.isCached) {
                return touchSpan(str, span);
            }
            if (this.contentIndex.getOrAdd(str).lockRange(j, span.length)) {
                return span;
            }
            return null;
        }
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final File startFile(String str, long j, long j2) throws Cache.CacheException {
        File cacheFile;
        synchronized (this) {
            Assertions.checkState(!this.released);
            checkInitialization();
            CachedContent cachedContent = this.contentIndex.get(str);
            Assertions.checkNotNull(cachedContent);
            Assertions.checkState(cachedContent.isFullyLocked(j, j2));
            if (!this.cacheDir.exists()) {
                createCacheDirectories(this.cacheDir);
                removeStaleSpans();
            }
            this.evictor.onStartFile(this, str, j, j2);
            File file = new File(this.cacheDir, Integer.toString(this.random.nextInt(10)));
            if (!file.exists()) {
                createCacheDirectories(file);
            }
            cacheFile = SimpleCacheSpan.getCacheFile(file, cachedContent.id, j, System.currentTimeMillis());
        }
        return cacheFile;
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final void commitFile(File file, long j) throws Cache.CacheException {
        synchronized (this) {
            boolean z = true;
            Assertions.checkState(!this.released);
            if (file.exists()) {
                if (j == 0) {
                    file.delete();
                    return;
                }
                SimpleCacheSpan simpleCacheSpan = (SimpleCacheSpan) Assertions.checkNotNull(SimpleCacheSpan.createCacheEntry(file, j, this.contentIndex));
                CachedContent cachedContent = (CachedContent) Assertions.checkNotNull(this.contentIndex.get(simpleCacheSpan.key));
                Assertions.checkState(cachedContent.isFullyLocked(simpleCacheSpan.position, simpleCacheSpan.length));
                long contentLength = ContentMetadata.CC.getContentLength(cachedContent.getMetadata());
                if (contentLength != -1) {
                    if (simpleCacheSpan.position + simpleCacheSpan.length > contentLength) {
                        z = false;
                    }
                    Assertions.checkState(z);
                }
                if (this.fileIndex != null) {
                    try {
                        this.fileIndex.set(file.getName(), simpleCacheSpan.length, simpleCacheSpan.lastTouchTimestamp);
                        addSpan(simpleCacheSpan);
                        try {
                            this.contentIndex.store();
                            notifyAll();
                            return;
                        } catch (IOException e) {
                            throw new Cache.CacheException(e);
                        }
                    } catch (IOException e2) {
                        throw new Cache.CacheException(e2);
                    }
                }
                addSpan(simpleCacheSpan);
                this.contentIndex.store();
                notifyAll();
                return;
            }
        }
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final void releaseHoleSpan(CacheSpan cacheSpan) {
        synchronized (this) {
            Assertions.checkState(!this.released);
            CachedContent cachedContent = (CachedContent) Assertions.checkNotNull(this.contentIndex.get(cacheSpan.key));
            cachedContent.unlockRange(cacheSpan.position);
            this.contentIndex.maybeRemove(cachedContent.key);
            notifyAll();
        }
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final void removeResource(String str) {
        synchronized (this) {
            Assertions.checkState(!this.released);
            Iterator<CacheSpan> it = getCachedSpans(str).iterator();
            while (it.hasNext()) {
                removeSpanInternal(it.next());
            }
        }
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final void removeSpan(CacheSpan cacheSpan) {
        synchronized (this) {
            Assertions.checkState(!this.released);
            removeSpanInternal(cacheSpan);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean isCached(java.lang.String r3, long r4, long r6) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.released     // Catch: java.lang.Throwable -> L1b
            r1 = 1
            r0 = r0 ^ r1
            com.appsamurai.storyly.exoplayer2.common.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L1b
            com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CachedContentIndex r0 = r2.contentIndex     // Catch: java.lang.Throwable -> L1b
            com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.CachedContent r3 = r0.get(r3)     // Catch: java.lang.Throwable -> L1b
            if (r3 == 0) goto L18
            long r3 = r3.getCachedBytesLength(r4, r6)     // Catch: java.lang.Throwable -> L1b
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 >= 0) goto L19
        L18:
            r1 = 0
        L19:
            monitor-exit(r2)
            return r1
        L1b:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.SimpleCache.isCached(java.lang.String, long, long):boolean");
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final long getCachedLength(String str, long j, long j2) {
        long cachedBytesLength;
        synchronized (this) {
            Assertions.checkState(!this.released);
            if (j2 == -1) {
                j2 = Long.MAX_VALUE;
            }
            CachedContent cachedContent = this.contentIndex.get(str);
            cachedBytesLength = cachedContent != null ? cachedContent.getCachedBytesLength(j, j2) : -j2;
        }
        return cachedBytesLength;
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final long getCachedBytes(String str, long j, long j2) {
        long j3;
        synchronized (this) {
            long j4 = j2 == -1 ? Long.MAX_VALUE : j + j2;
            long j5 = j4 < 0 ? Long.MAX_VALUE : j4;
            long j6 = j;
            j3 = 0;
            while (j6 < j5) {
                long cachedLength = getCachedLength(str, j6, j5 - j6);
                if (cachedLength > 0) {
                    j3 += cachedLength;
                } else {
                    cachedLength = -cachedLength;
                }
                j6 += cachedLength;
            }
        }
        return j3;
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final void applyContentMetadataMutations(String str, ContentMetadataMutations contentMetadataMutations) throws Cache.CacheException {
        synchronized (this) {
            Assertions.checkState(!this.released);
            checkInitialization();
            this.contentIndex.applyContentMetadataMutations(str, contentMetadataMutations);
            try {
                this.contentIndex.store();
            } catch (IOException e) {
                throw new Cache.CacheException(e);
            }
        }
    }

    @Override // com.appsamurai.storyly.exoplayer2.datasource.upstream.cache.Cache
    public final ContentMetadata getContentMetadata(String str) {
        ContentMetadata contentMetadata;
        synchronized (this) {
            Assertions.checkState(!this.released);
            contentMetadata = this.contentIndex.getContentMetadata(str);
        }
        return contentMetadata;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initialize() {
        if (!this.cacheDir.exists()) {
            try {
                createCacheDirectories(this.cacheDir);
            } catch (Cache.CacheException e) {
                this.initializationException = e;
                return;
            }
        }
        File[] fileArrListFiles = this.cacheDir.listFiles();
        if (fileArrListFiles == null) {
            StringBuilder sb = new StringBuilder("Failed to list cache directory files: ");
            sb.append(this.cacheDir);
            String string = sb.toString();
            Log.e(TAG, string);
            this.initializationException = new Cache.CacheException(string);
            return;
        }
        long jLoadUid = loadUid(fileArrListFiles);
        this.uid = jLoadUid;
        if (jLoadUid == -1) {
            try {
                this.uid = createUid(this.cacheDir);
            } catch (IOException e2) {
                StringBuilder sb2 = new StringBuilder("Failed to create cache UID: ");
                sb2.append(this.cacheDir);
                String string2 = sb2.toString();
                Log.e(TAG, string2, e2);
                this.initializationException = new Cache.CacheException(string2, e2);
                return;
            }
        }
        try {
            this.contentIndex.initialize(this.uid);
            CacheFileMetadataIndex cacheFileMetadataIndex = this.fileIndex;
            if (cacheFileMetadataIndex != null) {
                cacheFileMetadataIndex.initialize(this.uid);
                Map<String, CacheFileMetadata> all = this.fileIndex.getAll();
                loadDirectory(this.cacheDir, true, fileArrListFiles, all);
                this.fileIndex.removeAll(all.keySet());
            } else {
                loadDirectory(this.cacheDir, true, fileArrListFiles, null);
            }
            this.contentIndex.removeEmpty();
            try {
                this.contentIndex.store();
            } catch (IOException e3) {
                Log.e(TAG, "Storing index file failed", e3);
            }
        } catch (IOException e4) {
            StringBuilder sb3 = new StringBuilder("Failed to initialize cache indices: ");
            sb3.append(this.cacheDir);
            String string3 = sb3.toString();
            Log.e(TAG, string3, e4);
            this.initializationException = new Cache.CacheException(string3, e4);
        }
    }

    private void loadDirectory(File file, boolean z, File[] fileArr, Map<String, CacheFileMetadata> map) {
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
                loadDirectory(file2, false, file2.listFiles(), map);
            } else if (!z || (!CachedContentIndex.isIndexFile(name) && !name.endsWith(UID_FILE_SUFFIX))) {
                CacheFileMetadata cacheFileMetadataRemove = map != null ? map.remove(name) : null;
                if (cacheFileMetadataRemove != null) {
                    j = cacheFileMetadataRemove.length;
                    j2 = cacheFileMetadataRemove.lastTouchTimestamp;
                } else {
                    j = -1;
                    j2 = -9223372036854775807L;
                }
                SimpleCacheSpan simpleCacheSpanCreateCacheEntry = SimpleCacheSpan.createCacheEntry(file2, j, j2, this.contentIndex);
                if (simpleCacheSpanCreateCacheEntry != null) {
                    addSpan(simpleCacheSpanCreateCacheEntry);
                } else {
                    file2.delete();
                }
            }
        }
    }

    private SimpleCacheSpan touchSpan(String str, SimpleCacheSpan simpleCacheSpan) {
        boolean z;
        if (!this.touchCacheSpans) {
            return simpleCacheSpan;
        }
        String name = ((File) Assertions.checkNotNull(simpleCacheSpan.file)).getName();
        long j = simpleCacheSpan.length;
        long jCurrentTimeMillis = System.currentTimeMillis();
        CacheFileMetadataIndex cacheFileMetadataIndex = this.fileIndex;
        if (cacheFileMetadataIndex != null) {
            try {
                cacheFileMetadataIndex.set(name, j, jCurrentTimeMillis);
            } catch (IOException unused) {
                Log.w(TAG, "Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        SimpleCacheSpan lastTouchTimestamp = this.contentIndex.get(str).setLastTouchTimestamp(simpleCacheSpan, jCurrentTimeMillis, z);
        notifySpanTouched(simpleCacheSpan, lastTouchTimestamp);
        return lastTouchTimestamp;
    }

    private SimpleCacheSpan getSpan(String str, long j, long j2) {
        SimpleCacheSpan span;
        CachedContent cachedContent = this.contentIndex.get(str);
        if (cachedContent == null) {
            return SimpleCacheSpan.createHole(str, j, j2);
        }
        while (true) {
            span = cachedContent.getSpan(j, j2);
            if (!span.isCached || span.file.length() == span.length) {
                break;
            }
            removeStaleSpans();
        }
        return span;
    }

    private void addSpan(SimpleCacheSpan simpleCacheSpan) {
        this.contentIndex.getOrAdd(simpleCacheSpan.key).addSpan(simpleCacheSpan);
        this.totalSpace += simpleCacheSpan.length;
        notifySpanAdded(simpleCacheSpan);
    }

    private void removeSpanInternal(CacheSpan cacheSpan) {
        CachedContent cachedContent = this.contentIndex.get(cacheSpan.key);
        if (cachedContent == null || !cachedContent.removeSpan(cacheSpan)) {
            return;
        }
        this.totalSpace -= cacheSpan.length;
        if (this.fileIndex != null) {
            String name = cacheSpan.file.getName();
            try {
                this.fileIndex.remove(name);
            } catch (IOException unused) {
                StringBuilder sb = new StringBuilder("Failed to remove file index entry for: ");
                sb.append(name);
                Log.w(TAG, sb.toString());
            }
        }
        this.contentIndex.maybeRemove(cachedContent.key);
        notifySpanRemoved(cacheSpan);
    }

    private void removeStaleSpans() {
        ArrayList arrayList = new ArrayList();
        Iterator<CachedContent> it = this.contentIndex.getAll().iterator();
        while (it.hasNext()) {
            for (SimpleCacheSpan simpleCacheSpan : it.next().getSpans()) {
                if (simpleCacheSpan.file.length() != simpleCacheSpan.length) {
                    arrayList.add(simpleCacheSpan);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            removeSpanInternal((CacheSpan) arrayList.get(i));
        }
    }

    private void notifySpanRemoved(CacheSpan cacheSpan) {
        ArrayList<Cache.Listener> arrayList = this.listeners.get(cacheSpan.key);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).onSpanRemoved(this, cacheSpan);
            }
        }
        this.evictor.onSpanRemoved(this, cacheSpan);
    }

    private void notifySpanAdded(SimpleCacheSpan simpleCacheSpan) {
        ArrayList<Cache.Listener> arrayList = this.listeners.get(simpleCacheSpan.key);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).onSpanAdded(this, simpleCacheSpan);
            }
        }
        this.evictor.onSpanAdded(this, simpleCacheSpan);
    }

    private void notifySpanTouched(SimpleCacheSpan simpleCacheSpan, CacheSpan cacheSpan) {
        ArrayList<Cache.Listener> arrayList = this.listeners.get(simpleCacheSpan.key);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).onSpanTouched(this, simpleCacheSpan, cacheSpan);
            }
        }
        this.evictor.onSpanTouched(this, simpleCacheSpan, cacheSpan);
    }

    private static long loadUid(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            String name = file.getName();
            if (name.endsWith(UID_FILE_SUFFIX)) {
                try {
                    return parseUid(name);
                } catch (NumberFormatException unused) {
                    StringBuilder sb = new StringBuilder("Malformed UID file: ");
                    sb.append(file);
                    Log.e(TAG, sb.toString());
                    file.delete();
                }
            }
        }
        return -1L;
    }

    private static long createUid(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        String string = Long.toString(jAbs, 16);
        StringBuilder sb = new StringBuilder();
        sb.append(string);
        sb.append(UID_FILE_SUFFIX);
        File file2 = new File(file, sb.toString());
        if (file2.createNewFile()) {
            return jAbs;
        }
        StringBuilder sb2 = new StringBuilder("Failed to create UID file: ");
        sb2.append(file2);
        throw new IOException(sb2.toString());
    }

    private static long parseUid(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    private static void createCacheDirectories(File file) throws Cache.CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        StringBuilder sb = new StringBuilder("Failed to create cache directory: ");
        sb.append(file);
        String string = sb.toString();
        Log.e(TAG, string);
        throw new Cache.CacheException(string);
    }

    private static boolean lockFolder(File file) {
        boolean zAdd;
        synchronized (SimpleCache.class) {
            zAdd = lockedCacheDirs.add(file.getAbsoluteFile());
        }
        return zAdd;
    }

    private static void unlockFolder(File file) {
        synchronized (SimpleCache.class) {
            lockedCacheDirs.remove(file.getAbsoluteFile());
        }
    }
}
