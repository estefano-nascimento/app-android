package androidx.browser.browseractions;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.ParcelFileDescriptor;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.content.FileProvider;
import androidx.core.util.AtomicFile;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class BrowserServiceFileProvider extends FileProvider {
    static Object ColorUtilsCompanion = new Object();

    static class FileCleanupTask extends AsyncTask<Void, Void, Void> {
        private final Context ColorUtilsCompanion;
        private static final long IsEnabledMessage = TimeUnit.DAYS.toMillis(7);
        private static final long IsEnabledMessageCompanion = TimeUnit.DAYS.toMillis(7);
        private static final long ColorUtils = TimeUnit.DAYS.toMillis(1);

        @Override // android.os.AsyncTask
        protected /* synthetic */ Void doInBackground(Void[] voidArr) {
            return IsEnabledMessage();
        }

        FileCleanupTask(Context context) {
            this.ColorUtilsCompanion = context.getApplicationContext();
        }

        private Void IsEnabledMessage() {
            long jCurrentTimeMillis;
            Context context = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder();
            sb.append(this.ColorUtilsCompanion.getPackageName());
            sb.append(".image_provider");
            SharedPreferences sharedPreferences = context.getSharedPreferences(sb.toString(), 0);
            if (System.currentTimeMillis() <= sharedPreferences.getLong("last_cleanup_time", System.currentTimeMillis()) + IsEnabledMessageCompanion) {
                return null;
            }
            synchronized (BrowserServiceFileProvider.ColorUtilsCompanion) {
                File file = new File(this.ColorUtilsCompanion.getFilesDir(), "image_provider");
                if (!file.exists()) {
                    return null;
                }
                File[] fileArrListFiles = file.listFiles();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                long j = IsEnabledMessage;
                boolean z = true;
                for (File file2 : fileArrListFiles) {
                    if (file2.getName().endsWith("..png") && file2.lastModified() < jCurrentTimeMillis2 - j && !file2.delete()) {
                        file2.getAbsoluteFile();
                        z = false;
                    }
                }
                if (z) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                } else {
                    jCurrentTimeMillis = (System.currentTimeMillis() - IsEnabledMessageCompanion) + ColorUtils;
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong("last_cleanup_time", jCurrentTimeMillis);
                editorEdit.apply();
                return null;
            }
        }
    }

    static class FileSaveTask extends AsyncTask<String, Void, Void> {
        private final Context ColorUtils;
        private final Bitmap ColorUtilsCompanion;
        private final String FlutterError;
        private final ResolvableFuture<Uri> IsEnabledMessage;
        private final Uri IsEnabledMessageCompanion;

        @Override // android.os.AsyncTask
        protected /* synthetic */ Void doInBackground(String[] strArr) {
            FileOutputStream fileOutputStreamIsEnabledMessageCompanion;
            File file = new File(this.ColorUtils.getFilesDir(), "image_provider");
            synchronized (BrowserServiceFileProvider.ColorUtilsCompanion) {
                if (!file.exists() && !file.mkdir()) {
                    this.IsEnabledMessage.setException(new IOException("Could not create file directory."));
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.FlutterError);
                    sb.append(".png");
                    File file2 = new File(file, sb.toString());
                    if (file2.exists()) {
                        this.IsEnabledMessage.set(this.IsEnabledMessageCompanion);
                    } else {
                        AtomicFile atomicFile = new AtomicFile(file2);
                        try {
                            fileOutputStreamIsEnabledMessageCompanion = atomicFile.IsEnabledMessageCompanion();
                            try {
                                this.ColorUtilsCompanion.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStreamIsEnabledMessageCompanion);
                                fileOutputStreamIsEnabledMessageCompanion.close();
                                AtomicFile.FlutterError(fileOutputStreamIsEnabledMessageCompanion);
                                try {
                                    fileOutputStreamIsEnabledMessageCompanion.close();
                                } catch (IOException unused) {
                                }
                                AtomicFile.FlutterError(atomicFile.ColorUtilsCompanion, atomicFile.FlutterError);
                                this.IsEnabledMessage.set(this.IsEnabledMessageCompanion);
                            } catch (IOException e) {
                                e = e;
                                if (fileOutputStreamIsEnabledMessageCompanion != null) {
                                    AtomicFile.FlutterError(fileOutputStreamIsEnabledMessageCompanion);
                                    try {
                                        fileOutputStreamIsEnabledMessageCompanion.close();
                                    } catch (IOException unused2) {
                                    }
                                    if (!atomicFile.ColorUtilsCompanion.delete()) {
                                        File file3 = atomicFile.ColorUtilsCompanion;
                                    }
                                }
                                this.IsEnabledMessage.setException(e);
                            }
                        } catch (IOException e2) {
                            e = e2;
                            fileOutputStreamIsEnabledMessageCompanion = null;
                        }
                    }
                    file2.setLastModified(System.currentTimeMillis());
                }
            }
            return null;
        }

        @Override // android.os.AsyncTask
        protected /* synthetic */ void onPostExecute(Void r3) {
            new FileCleanupTask(this.ColorUtils).executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }
    }

    public static ListenableFuture<Bitmap> ColorUtils(final ContentResolver contentResolver, final Uri uri) {
        final ResolvableFuture resolvableFutureFlutterError = ResolvableFuture.FlutterError();
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: androidx.browser.browseractions.BrowserServiceFileProvider.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        resolvableFutureFlutterError.setException(new FileNotFoundException());
                        return;
                    }
                    Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    parcelFileDescriptorOpenFileDescriptor.close();
                    if (bitmapDecodeFileDescriptor == null) {
                        resolvableFutureFlutterError.setException(new IOException("File could not be decoded."));
                    } else {
                        resolvableFutureFlutterError.set(bitmapDecodeFileDescriptor);
                    }
                } catch (IOException e) {
                    resolvableFutureFlutterError.setException(e);
                }
            }
        });
        return resolvableFutureFlutterError;
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public final boolean onCreate() {
        return super.onCreate();
    }
}
