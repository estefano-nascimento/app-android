package androidx.compose.foundation.text2.input.internal.undo;

import androidx.compose.foundation.text.UndoManager_jvmKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001'BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\u0010\u001a\u00020\u00078\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001a\u0010\u0015\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010 \u001a\u00020\u00078\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b \u0010\u001cR\u001a\u0010!\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u001a\u0010\u001e\u001a\u00020#8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b!\u0010%R\u001a\u0010\"\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b&\u0010\u001c\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;", "", "", "p0", "", "p1", "p2", "Landroidx/compose/ui/text/TextRange;", "p3", "p4", "", "p5", "", "p6", "<init>", "(ILjava/lang/String;Ljava/lang/String;JJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "IsEnabledMessageCompanion", "Z", "()Z", "ColorUtils", "Landroidx/compose/foundation/text2/input/internal/undo/TextDeleteType;", "ColorUtilsCompanion", "()Landroidx/compose/foundation/text2/input/internal/undo/TextDeleteType;", "IsEnabledMessage", "I", "()I", "FlutterError", "J", "()J", "Ljava/lang/String;", "Messages_gKt", "()Ljava/lang/String;", "ToggleMessage", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/text2/input/internal/undo/TextEditType;", "Landroidx/compose/foundation/text2/input/internal/undo/TextEditType;", "()Landroidx/compose/foundation/text2/input/internal/undo/TextEditType;", "WakelockPlusApi", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextUndoOperation {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanion;
    private final long ToggleMessage;
    private final String ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final TextEditType Messages_gKt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Saver<TextUndoOperation, Object> ColorUtilsCompanion = new Saver<TextUndoOperation, Object>() { // from class: androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation$Companion$Saver$1
        @Override // androidx.compose.runtime.saveable.Saver
        public final /* synthetic */ Object ColorUtils(SaverScope saverScope, TextUndoOperation textUndoOperation) {
            TextUndoOperation textUndoOperation2 = textUndoOperation;
            return CollectionsKt.listOf(Integer.valueOf(textUndoOperation2.getFlutterError()), textUndoOperation2.getToggleMessageCompanion(), textUndoOperation2.getColorUtilsCompanion(), Integer.valueOf(TextRange.Messages_gKt(textUndoOperation2.getToggleMessage())), Integer.valueOf(TextRange.IsEnabledMessage(textUndoOperation2.getToggleMessage())), Integer.valueOf(TextRange.Messages_gKt(textUndoOperation2.getIsEnabledMessageCompanion())), Integer.valueOf(TextRange.IsEnabledMessage(textUndoOperation2.getIsEnabledMessageCompanion())), Long.valueOf(textUndoOperation2.getWakelockPlusApiCompanion()));
        }

        @Override // androidx.compose.runtime.saveable.Saver
        public final /* synthetic */ TextUndoOperation ColorUtils(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.checkNotNull(obj2, "");
            int iIntValue = ((Integer) obj2).intValue();
            Object obj3 = list.get(1);
            Intrinsics.checkNotNull(obj3, "");
            String str = (String) obj3;
            Object obj4 = list.get(2);
            Intrinsics.checkNotNull(obj4, "");
            String str2 = (String) obj4;
            Object obj5 = list.get(3);
            Intrinsics.checkNotNull(obj5, "");
            int iIntValue2 = ((Integer) obj5).intValue();
            Object obj6 = list.get(4);
            Intrinsics.checkNotNull(obj6, "");
            long jFlutterError = TextRangeKt.FlutterError(iIntValue2, ((Integer) obj6).intValue());
            Object obj7 = list.get(5);
            Intrinsics.checkNotNull(obj7, "");
            int iIntValue3 = ((Integer) obj7).intValue();
            Object obj8 = list.get(6);
            Intrinsics.checkNotNull(obj8, "");
            long jFlutterError2 = TextRangeKt.FlutterError(iIntValue3, ((Integer) obj8).intValue());
            Object obj9 = list.get(7);
            Intrinsics.checkNotNull(obj9, "");
            return new TextUndoOperation(iIntValue, str, str2, jFlutterError, jFlutterError2, ((Long) obj9).longValue(), false, 64, null);
        }
    };

    private TextUndoOperation(int i, String str, String str2, long j, long j2, long j3, boolean z) {
        TextEditType textEditType;
        this.FlutterError = i;
        this.ToggleMessageCompanion = str;
        this.ColorUtilsCompanion = str2;
        this.ToggleMessage = j;
        this.IsEnabledMessageCompanion = j2;
        this.WakelockPlusApiCompanion = j3;
        this.ColorUtils = z;
        String str3 = str;
        if (str3.length() == 0 && str2.length() == 0) {
            throw new IllegalArgumentException("Either pre or post text must not be empty");
        }
        if (str3.length() != 0 || str2.length() <= 0) {
            textEditType = (str3.length() <= 0 || str2.length() != 0) ? TextEditType.Replace : TextEditType.Delete;
        } else {
            textEditType = TextEditType.Insert;
        }
        this.Messages_gKt = textEditType;
    }

    public /* synthetic */ TextUndoOperation(int i, String str, String str2, long j, long j2, long j3, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, j, j2, (i2 & 32) != 0 ? UndoManager_jvmKt.ColorUtilsCompanion() : j3, (i2 & 64) != 0 ? true : z, null);
    }

    public final TextDeleteType ColorUtilsCompanion() {
        if (this.Messages_gKt == TextEditType.Delete && TextRange.ColorUtils(this.IsEnabledMessageCompanion)) {
            if (TextRange.ColorUtils(this.ToggleMessage)) {
                if (TextRange.Messages_gKt(this.ToggleMessage) > TextRange.Messages_gKt(this.IsEnabledMessageCompanion)) {
                    return TextDeleteType.Start;
                }
                return TextDeleteType.End;
            }
            if (TextRange.Messages_gKt(this.ToggleMessage) == TextRange.Messages_gKt(this.IsEnabledMessageCompanion) && TextRange.Messages_gKt(this.ToggleMessage) == this.FlutterError) {
                return TextDeleteType.Inner;
            }
            return TextDeleteType.NotByUser;
        }
        return TextDeleteType.NotByUser;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text2/input/internal/undo/TextUndoOperation;", "ColorUtilsCompanion", "Landroidx/compose/runtime/saveable/Saver;", "IsEnabledMessage", "()Landroidx/compose/runtime/saveable/Saver;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<TextUndoOperation, Object> IsEnabledMessage() {
            return TextUndoOperation.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final long getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final TextEditType getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final String getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final long getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final String getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final long getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ TextUndoOperation(int i, String str, String str2, long j, long j2, long j3, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, j, j2, j3, z);
    }
}
