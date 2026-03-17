package androidx.room;

import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class DatabaseConfiguration {
    private final Set<Integer> ArtificialStackFrames;
    public final Context ColorUtils;
    public final String ColorUtilsCompanion;
    public final List<RoomDatabase.Callback> FlutterError;
    public final boolean IsEnabledMessage;
    public final boolean IsEnabledMessageCompanion;
    public final boolean Messages_gKt;
    public final RoomDatabase.MigrationContainer ToggleMessage;
    public final RoomDatabase.JournalMode ToggleMessageCompanion;
    public final String WakelockPlusApi;
    public final boolean WakelockPlusApiCodec;
    public final File WakelockPlusApiCompanion;
    public final Executor WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final Executor WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SupportSQLiteOpenHelper.Factory WakelockPlusApiCompanioncodec2;

    public DatabaseConfiguration(Context context, String str, SupportSQLiteOpenHelper.Factory factory, RoomDatabase.MigrationContainer migrationContainer, List<RoomDatabase.Callback> list, boolean z, RoomDatabase.JournalMode journalMode, Executor executor, Executor executor2, boolean z2, boolean z3, boolean z4, Set<Integer> set, String str2, File file) {
        this.WakelockPlusApiCompanioncodec2 = factory;
        this.ColorUtils = context;
        this.WakelockPlusApi = str;
        this.ToggleMessage = migrationContainer;
        this.FlutterError = list;
        this.IsEnabledMessageCompanion = z;
        this.ToggleMessageCompanion = journalMode;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = executor;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = executor2;
        this.Messages_gKt = z2;
        this.WakelockPlusApiCodec = z3;
        this.IsEnabledMessage = z4;
        this.ArtificialStackFrames = set;
        this.ColorUtilsCompanion = str2;
        this.WakelockPlusApiCompanion = file;
    }

    public final boolean IsEnabledMessage(int i, int i2) {
        if ((i > i2 && this.IsEnabledMessage) || !this.WakelockPlusApiCodec) {
            return false;
        }
        Set<Integer> set = this.ArtificialStackFrames;
        return set == null || !set.contains(Integer.valueOf(i));
    }
}
