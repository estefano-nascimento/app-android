package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.TextFieldValue;
import com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0018B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\nR\u0016\u0010\b\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014"}, d2 = {"Landroidx/compose/foundation/text/UndoManager;", "", "", "p0", "<init>", "(I)V", "Landroidx/compose/ui/text/input/TextFieldValue;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/input/TextFieldValue;)V", "()V", "", "ColorUtils", "Z", "", "IsEnabledMessage", "Ljava/lang/Long;", "WakelockPlusApiCompanion", "I", "Landroidx/compose/foundation/text/UndoManager$Entry;", "Landroidx/compose/foundation/text/UndoManager$Entry;", "IsEnabledMessageCompanion", "FlutterError", "WakelockPlusApi", "Entry"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UndoManager {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Entry IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Entry WakelockPlusApi;
    private Long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    private UndoManager(int i) {
        this.ColorUtils = i;
    }

    public /* synthetic */ UndoManager(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND : i);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00008\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00038\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/foundation/text/UndoManager$Entry;", "", "p0", "Landroidx/compose/ui/text/input/TextFieldValue;", "p1", "<init>", "(Landroidx/compose/foundation/text/UndoManager$Entry;Landroidx/compose/ui/text/input/TextFieldValue;)V", "FlutterError", "Landroidx/compose/foundation/text/UndoManager$Entry;", "IsEnabledMessage", "Landroidx/compose/ui/text/input/TextFieldValue;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Entry {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        Entry IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        TextFieldValue IsEnabledMessageCompanion;

        public Entry(Entry entry, TextFieldValue textFieldValue) {
            this.IsEnabledMessage = entry;
            this.IsEnabledMessageCompanion = textFieldValue;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(UndoManager undoManager, TextFieldValue textFieldValue) {
        long jColorUtilsCompanion = UndoManager_jvmKt.ColorUtilsCompanion();
        if (!undoManager.ColorUtilsCompanion) {
            Long l = undoManager.IsEnabledMessage;
            if (jColorUtilsCompanion <= (l != null ? l.longValue() : 0L) + ((long) UndoManagerKt.IsEnabledMessageCompanion())) {
                return;
            }
        }
        undoManager.IsEnabledMessage = Long.valueOf(jColorUtilsCompanion);
        undoManager.ColorUtilsCompanion(textFieldValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion() {
        /*
            r3 = this;
            androidx.compose.foundation.text.UndoManager$Entry r0 = r3.WakelockPlusApi
            r1 = 0
            if (r0 == 0) goto L8
            androidx.compose.foundation.text.UndoManager$Entry r2 = r0.IsEnabledMessage
            goto L9
        L8:
            r2 = r1
        L9:
            if (r2 != 0) goto Lc
            return
        Lc:
            if (r0 == 0) goto L15
            androidx.compose.foundation.text.UndoManager$Entry r2 = r0.IsEnabledMessage
            if (r2 == 0) goto L15
            androidx.compose.foundation.text.UndoManager$Entry r2 = r2.IsEnabledMessage
            goto L16
        L15:
            r2 = r1
        L16:
            if (r2 == 0) goto L1b
            androidx.compose.foundation.text.UndoManager$Entry r0 = r0.IsEnabledMessage
            goto Lc
        L1b:
            if (r0 == 0) goto L1f
            r0.IsEnabledMessage = r1
        L1f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.UndoManager.ColorUtilsCompanion():void");
    }

    public final void ColorUtilsCompanion(TextFieldValue p0) {
        TextFieldValue textFieldValue;
        this.ColorUtilsCompanion = false;
        Entry entry = this.WakelockPlusApi;
        if (Intrinsics.areEqual(p0, entry != null ? entry.IsEnabledMessageCompanion : null)) {
            return;
        }
        String colorUtils = p0.ColorUtilsCompanion.getColorUtils();
        Entry entry2 = this.WakelockPlusApi;
        if (Intrinsics.areEqual(colorUtils, (entry2 == null || (textFieldValue = entry2.IsEnabledMessageCompanion) == null) ? null : textFieldValue.ColorUtilsCompanion.getColorUtils())) {
            Entry entry3 = this.WakelockPlusApi;
            if (entry3 != null) {
                entry3.IsEnabledMessageCompanion = p0;
                return;
            }
            return;
        }
        this.WakelockPlusApi = new Entry(this.WakelockPlusApi, p0);
        this.IsEnabledMessageCompanion = null;
        int length = this.FlutterError + p0.ColorUtilsCompanion.getColorUtils().length();
        this.FlutterError = length;
        if (length > this.ColorUtils) {
            ColorUtilsCompanion();
        }
    }

    public UndoManager() {
        this(0, 1, null);
    }
}
