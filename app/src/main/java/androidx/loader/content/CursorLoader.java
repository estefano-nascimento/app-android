package androidx.loader.content;

import android.database.Cursor;
import android.net.Uri;
import androidx.core.content.ContentResolverCompat;
import androidx.core.os.CancellationSignal;
import androidx.core.os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class CursorLoader extends AsyncTaskLoader<Cursor> {
    String ArtificialStackFrames;
    Cursor Messages_gKt;
    String ToggleMessage;
    final Loader<Cursor>.ForceLoadContentObserver ToggleMessageCompanion;
    CancellationSignal WakelockPlusApi;
    String[] WakelockPlusApiCompanion;
    Uri WakelockPlusApiCompanionExternalSyntheticLambda0;
    String[] WakelockPlusApiCompanioncodec2;

    @Override // androidx.loader.content.AsyncTaskLoader
    public final /* synthetic */ void IsEnabledMessageCompanion(Cursor cursor) {
        Cursor cursor2 = cursor;
        if (cursor2 == null || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.loader.content.AsyncTaskLoader
    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: merged with bridge method [inline-methods] */
    public Cursor FlutterError() {
        synchronized (this) {
            if (this.ColorUtils != null) {
                throw new OperationCanceledException();
            }
            this.WakelockPlusApi = new CancellationSignal();
        }
        try {
            Cursor cursorColorUtils = ContentResolverCompat.ColorUtils(this.CoroutineDebuggingKt.getContentResolver(), this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCompanion, this.ToggleMessage, this.WakelockPlusApiCompanioncodec2, this.ArtificialStackFrames, this.WakelockPlusApi);
            if (cursorColorUtils != null) {
                try {
                    cursorColorUtils.getCount();
                    cursorColorUtils.registerContentObserver(this.ToggleMessageCompanion);
                } catch (RuntimeException e) {
                    cursorColorUtils.close();
                    throw e;
                }
            }
            synchronized (this) {
                this.WakelockPlusApi = null;
            }
            return cursorColorUtils;
        } catch (Throwable th) {
            synchronized (this) {
                this.WakelockPlusApi = null;
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    public final void IsEnabledMessageCompanion() {
        super.IsEnabledMessageCompanion();
        synchronized (this) {
            CancellationSignal cancellationSignal = this.WakelockPlusApi;
            if (cancellationSignal != null) {
                cancellationSignal.FlutterError();
            }
        }
    }

    @Override // androidx.loader.content.Loader
    protected final void WakelockPlusApi() {
        Cursor cursor = this.Messages_gKt;
        if (cursor != null) {
            ColorUtils(cursor);
        }
        boolean z = this.WakelockPlusApiCodec;
        this.WakelockPlusApiCodec = false;
        this.ICustomTabsCallback |= z;
        if (z || this.Messages_gKt == null) {
            ToggleMessage();
        }
    }

    @Override // androidx.loader.content.Loader
    protected final void WakelockPlusApiCompanion() {
        ToggleMessageCompanion();
    }

    @Override // androidx.loader.content.Loader
    protected final void Messages_gKt() {
        super.Messages_gKt();
        ToggleMessageCompanion();
        Cursor cursor = this.Messages_gKt;
        if (cursor != null && !cursor.isClosed()) {
            this.Messages_gKt.close();
        }
        this.Messages_gKt = null;
    }

    @Override // androidx.loader.content.AsyncTaskLoader, androidx.loader.content.Loader
    @Deprecated
    public final void FlutterError(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.FlutterError(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.WakelockPlusApiCompanion));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.ToggleMessage);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.WakelockPlusApiCompanioncodec2));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.ArtificialStackFrames);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.Messages_gKt);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.WakelockPlusApiCodec);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.loader.content.Loader
    public void ColorUtils(Cursor cursor) {
        if (this.ICustomTabsCallbackDefault) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.Messages_gKt;
        this.Messages_gKt = cursor;
        if (this.ICustomTabsCallbackStub) {
            super.ColorUtils(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }
}
