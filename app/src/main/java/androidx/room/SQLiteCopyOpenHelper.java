package androidx.room;

import android.content.Context;
import androidx.room.util.CopyLock;
import androidx.room.util.DBUtil;
import androidx.room.util.FileUtil;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: loaded from: classes2.dex */
class SQLiteCopyOpenHelper implements SupportSQLiteOpenHelper {
    private final File ColorUtils;
    private final Context ColorUtilsCompanion;
    private final String FlutterError;
    private final int IsEnabledMessage;
    DatabaseConfiguration IsEnabledMessageCompanion;
    private final SupportSQLiteOpenHelper Messages_gKt;
    private boolean ToggleMessageCompanion;

    SQLiteCopyOpenHelper(Context context, String str, File file, int i, SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        this.ColorUtilsCompanion = context;
        this.FlutterError = str;
        this.ColorUtils = file;
        this.IsEnabledMessage = i;
        this.Messages_gKt = supportSQLiteOpenHelper;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final String ColorUtilsCompanion() {
        return this.Messages_gKt.ColorUtilsCompanion();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final void IsEnabledMessage(boolean z) {
        this.Messages_gKt.IsEnabledMessage(z);
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            this.Messages_gKt.close();
            this.ToggleMessageCompanion = false;
        }
    }

    private void IsEnabledMessage(File file) throws IOException {
        ReadableByteChannel channel;
        if (this.FlutterError != null) {
            channel = Channels.newChannel(this.ColorUtilsCompanion.getAssets().open(this.FlutterError));
        } else if (this.ColorUtils != null) {
            channel = new FileInputStream(this.ColorUtils).getChannel();
        } else {
            throw new IllegalStateException("copyFromAssetPath and copyFromFile == null!");
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.ColorUtilsCompanion.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        FileUtil.ColorUtils(channel, new FileOutputStream(fileCreateTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            StringBuilder sb = new StringBuilder("Failed to create directories for ");
            sb.append(file.getAbsolutePath());
            throw new IOException(sb.toString());
        }
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Failed to move intermediate file (");
        sb2.append(fileCreateTempFile.getAbsolutePath());
        sb2.append(") to destination (");
        sb2.append(file.getAbsolutePath());
        sb2.append(").");
        throw new IOException(sb2.toString());
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final SupportSQLiteDatabase IsEnabledMessageCompanion() {
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion;
        synchronized (this) {
            if (!this.ToggleMessageCompanion) {
                String strColorUtilsCompanion = this.Messages_gKt.ColorUtilsCompanion();
                File databasePath = this.ColorUtilsCompanion.getDatabasePath(strColorUtilsCompanion);
                DatabaseConfiguration databaseConfiguration = this.IsEnabledMessageCompanion;
                CopyLock copyLock = new CopyLock(strColorUtilsCompanion, this.ColorUtilsCompanion.getFilesDir(), databaseConfiguration == null || databaseConfiguration.Messages_gKt);
                try {
                    copyLock.IsEnabledMessageCompanion.lock();
                    if (copyLock.ColorUtils) {
                        try {
                            FileChannel channel = new FileOutputStream(copyLock.FlutterError).getChannel();
                            copyLock.IsEnabledMessage = channel;
                            channel.lock();
                        } catch (IOException e) {
                            throw new IllegalStateException("Unable to grab copy lock.", e);
                        }
                    }
                    if (databasePath.exists()) {
                        if (this.IsEnabledMessageCompanion == null) {
                            FileChannel fileChannel = copyLock.IsEnabledMessage;
                            if (fileChannel != null) {
                                try {
                                    fileChannel.close();
                                } catch (IOException unused) {
                                }
                            }
                            copyLock.IsEnabledMessageCompanion.unlock();
                        } else {
                            try {
                                int iColorUtils = DBUtil.ColorUtils(databasePath);
                                int i = this.IsEnabledMessage;
                                if (iColorUtils == i) {
                                    FileChannel fileChannel2 = copyLock.IsEnabledMessage;
                                    if (fileChannel2 != null) {
                                        try {
                                            fileChannel2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    copyLock.IsEnabledMessageCompanion.unlock();
                                } else if (this.IsEnabledMessageCompanion.IsEnabledMessage(iColorUtils, i)) {
                                    FileChannel fileChannel3 = copyLock.IsEnabledMessage;
                                    if (fileChannel3 != null) {
                                        try {
                                            fileChannel3.close();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    copyLock.IsEnabledMessageCompanion.unlock();
                                } else {
                                    if (this.ColorUtilsCompanion.deleteDatabase(strColorUtilsCompanion)) {
                                        try {
                                            IsEnabledMessage(databasePath);
                                        } catch (IOException unused4) {
                                        }
                                    }
                                    FileChannel fileChannel4 = copyLock.IsEnabledMessage;
                                    if (fileChannel4 != null) {
                                        try {
                                            fileChannel4.close();
                                        } catch (IOException unused5) {
                                        }
                                    }
                                    copyLock.IsEnabledMessageCompanion.unlock();
                                }
                            } catch (IOException unused6) {
                            }
                        }
                        this.ToggleMessageCompanion = true;
                    } else {
                        try {
                            IsEnabledMessage(databasePath);
                            FileChannel fileChannel5 = copyLock.IsEnabledMessage;
                            if (fileChannel5 != null) {
                                try {
                                    fileChannel5.close();
                                } catch (IOException unused7) {
                                }
                            }
                            copyLock.IsEnabledMessageCompanion.unlock();
                            this.ToggleMessageCompanion = true;
                        } catch (IOException e2) {
                            throw new RuntimeException("Unable to copy database file.", e2);
                        }
                    }
                } finally {
                    FileChannel fileChannel6 = copyLock.IsEnabledMessage;
                    if (fileChannel6 != null) {
                        try {
                            fileChannel6.close();
                        } catch (IOException unused8) {
                        }
                    }
                    copyLock.IsEnabledMessageCompanion.unlock();
                }
            }
            supportSQLiteDatabaseIsEnabledMessageCompanion = this.Messages_gKt.IsEnabledMessageCompanion();
        }
        return supportSQLiteDatabaseIsEnabledMessageCompanion;
    }
}
