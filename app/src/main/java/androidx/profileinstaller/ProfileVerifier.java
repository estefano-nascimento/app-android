package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.concurrent.futures.ResolvableFuture;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class ProfileVerifier {
    private static final ResolvableFuture<CompilationStatus> IsEnabledMessage = ResolvableFuture.FlutterError();
    private static final Object ColorUtils = new Object();
    private static CompilationStatus IsEnabledMessageCompanion = null;

    private ProfileVerifier() {
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078 A[Catch: NameNotFoundException -> 0x0138, all -> 0x015c, TryCatch #1 {NameNotFoundException -> 0x0138, blocks: (B:30:0x006a, B:32:0x0078, B:33:0x0081), top: B:97:0x006a, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081 A[Catch: NameNotFoundException -> 0x0138, all -> 0x015c, TRY_LEAVE, TryCatch #1 {NameNotFoundException -> 0x0138, blocks: (B:30:0x006a, B:32:0x0078, B:33:0x0081), top: B:97:0x006a, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static androidx.profileinstaller.ProfileVerifier.CompilationStatus IsEnabledMessage(android.content.Context r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.ProfileVerifier.IsEnabledMessage(android.content.Context, boolean):androidx.profileinstaller.ProfileVerifier$CompilationStatus");
    }

    static class Cache {
        final long ColorUtils;
        final int ColorUtilsCompanion;
        final int IsEnabledMessage;
        final long IsEnabledMessageCompanion;

        Cache(int i, int i2, long j, long j2) {
            this.IsEnabledMessage = i;
            this.ColorUtilsCompanion = i2;
            this.ColorUtils = j;
            this.IsEnabledMessageCompanion = j2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof Cache)) {
                return false;
            }
            Cache cache = (Cache) obj;
            return this.ColorUtilsCompanion == cache.ColorUtilsCompanion && this.ColorUtils == cache.ColorUtils && this.IsEnabledMessage == cache.IsEnabledMessage && this.IsEnabledMessageCompanion == cache.IsEnabledMessageCompanion;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.ColorUtilsCompanion), Long.valueOf(this.ColorUtils), Integer.valueOf(this.IsEnabledMessage), Long.valueOf(this.IsEnabledMessageCompanion));
        }

        static Cache ColorUtilsCompanion(File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                Cache cache = new Cache(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return cache;
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static class CompilationStatus {
        final int ColorUtilsCompanion;
        private final boolean FlutterError;
        private final boolean IsEnabledMessageCompanion;

        /* JADX INFO: loaded from: classes2.dex */
        @Retention(RetentionPolicy.SOURCE)
        public @interface ResultCode {
        }

        CompilationStatus(int i, boolean z, boolean z2) {
            this.ColorUtilsCompanion = i;
            this.FlutterError = z2;
            this.IsEnabledMessageCompanion = z;
        }
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        static PackageInfo ColorUtilsCompanion(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }
}
