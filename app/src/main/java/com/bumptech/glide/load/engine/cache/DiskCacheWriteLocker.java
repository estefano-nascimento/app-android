package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.util.Preconditions;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
final class DiskCacheWriteLocker {
    final Map<String, WriteLock> ColorUtilsCompanion = new HashMap();
    final WriteLockPool IsEnabledMessage = new WriteLockPool();

    DiskCacheWriteLocker() {
    }

    final void ColorUtilsCompanion(String str) {
        WriteLock writeLock;
        synchronized (this) {
            writeLock = (WriteLock) Preconditions.IsEnabledMessage(this.ColorUtilsCompanion.get(str));
            if (writeLock.FlutterError <= 0) {
                StringBuilder sb = new StringBuilder("Cannot release a lock that is not held, safeKey: ");
                sb.append(str);
                sb.append(", interestedThreads: ");
                sb.append(writeLock.FlutterError);
                throw new IllegalStateException(sb.toString());
            }
            writeLock.FlutterError--;
            if (writeLock.FlutterError == 0) {
                WriteLock writeLockRemove = this.ColorUtilsCompanion.remove(str);
                if (!writeLockRemove.equals(writeLock)) {
                    StringBuilder sb2 = new StringBuilder("Removed the wrong lock, expected to remove: ");
                    sb2.append(writeLock);
                    sb2.append(", but actually removed: ");
                    sb2.append(writeLockRemove);
                    sb2.append(", safeKey: ");
                    sb2.append(str);
                    throw new IllegalStateException(sb2.toString());
                }
                WriteLockPool writeLockPool = this.IsEnabledMessage;
                synchronized (writeLockPool.ColorUtilsCompanion) {
                    if (writeLockPool.ColorUtilsCompanion.size() < 10) {
                        writeLockPool.ColorUtilsCompanion.offer(writeLockRemove);
                    }
                }
            }
        }
        writeLock.ColorUtils.unlock();
    }

    static class WriteLock {
        final Lock ColorUtils = new ReentrantLock();
        int FlutterError;

        WriteLock() {
        }
    }

    static class WriteLockPool {
        final Queue<WriteLock> ColorUtilsCompanion = new ArrayDeque();

        WriteLockPool() {
        }

        final WriteLock FlutterError() {
            WriteLock writeLockPoll;
            synchronized (this.ColorUtilsCompanion) {
                writeLockPoll = this.ColorUtilsCompanion.poll();
            }
            return writeLockPoll == null ? new WriteLock() : writeLockPoll;
        }
    }
}
