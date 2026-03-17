package androidx.compose.ui.text.input;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import com.dynatrace.android.agent.Global;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\n8\u0000@BX\u0080\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000bR\u001e\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078\u0000@BX\u0080\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/ui/text/input/EditProcessor;", "", "<init>", "()V", "", "Landroidx/compose/ui/text/input/EditCommand;", "p0", "Landroidx/compose/ui/text/input/TextFieldValue;", "ColorUtils", "(Ljava/util/List;)Landroidx/compose/ui/text/input/TextFieldValue;", "Landroidx/compose/ui/text/input/EditingBuffer;", "Landroidx/compose/ui/text/input/EditingBuffer;", "IsEnabledMessage", "FlutterError", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EditProcessor {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public EditingBuffer IsEnabledMessage;
    public TextFieldValue FlutterError;

    public EditProcessor() {
        AnnotatedString annotatedStringColorUtils = AnnotatedStringKt.ColorUtils();
        TextRange.Companion companion = TextRange.INSTANCE;
        TextFieldValue textFieldValue = new TextFieldValue(annotatedStringColorUtils, TextRange.Companion.FlutterError(), (TextRange) null, (DefaultConstructorMarker) null);
        this.FlutterError = textFieldValue;
        this.IsEnabledMessage = new EditingBuffer(textFieldValue.getColorUtilsCompanion(), this.FlutterError.getIsEnabledMessage(), null);
    }

    public final TextFieldValue ColorUtils(List<? extends EditCommand> p0) {
        final EditCommand editCommand = null;
        try {
            int size = p0.size();
            int i = 0;
            EditCommand editCommand2 = null;
            while (i < size) {
                try {
                    EditCommand editCommand3 = p0.get(i);
                    try {
                        editCommand3.ColorUtils(this.IsEnabledMessage);
                        i++;
                        editCommand2 = editCommand3;
                    } catch (Exception e) {
                        e = e;
                        editCommand = editCommand3;
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb2.append(this.IsEnabledMessage.FlutterError.IsEnabledMessage());
                        sb2.append(", composition=");
                        sb2.append(this.IsEnabledMessage.IsEnabledMessageCompanion());
                        sb2.append(", selection=");
                        EditingBuffer editingBuffer = this.IsEnabledMessage;
                        sb2.append((Object) TextRange.WakelockPlusApiCompanioncodec2(TextRangeKt.FlutterError(editingBuffer.Messages_gKt, editingBuffer.IsEnabledMessage)));
                        sb2.append("):");
                        sb.append(sb2.toString());
                        Intrinsics.checkNotNullExpressionValue(sb, "");
                        sb.append('\n');
                        Intrinsics.checkNotNullExpressionValue(sb, "");
                        CollectionsKt.joinTo(p0, sb, (112 & 2) != 0 ? ", " : Global.NEWLINE, (112 & 4) != 0 ? "" : null, (112 & 8) != 0 ? "" : null, (112 & 16) != 0 ? -1 : 0, (112 & 32) != 0 ? "..." : null, (112 & 64) != 0 ? null : new Function1<EditCommand, CharSequence>() { // from class: androidx.compose.ui.text.input.EditProcessor$generateBatchErrorMessage$1$1
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                            public final CharSequence invoke(EditCommand editCommand4) {
                                String str = editCommand == editCommand4 ? " > " : "   ";
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(str);
                                sb3.append(EditProcessor.ColorUtils(editCommand4));
                                return sb3.toString();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }
                        });
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        throw new RuntimeException(string, e);
                    }
                } catch (Exception e2) {
                    e = e2;
                    editCommand = editCommand2;
                }
            }
            AnnotatedString annotatedString = new AnnotatedString(this.IsEnabledMessage.toString(), null, null, 6, null);
            EditingBuffer editingBuffer2 = this.IsEnabledMessage;
            long jFlutterError = TextRangeKt.FlutterError(editingBuffer2.Messages_gKt, editingBuffer2.IsEnabledMessage);
            TextRange textRangeColorUtilsCompanion = TextRange.ColorUtilsCompanion(jFlutterError);
            long j = textRangeColorUtilsCompanion.Messages_gKt;
            TextRange textRange = TextRange.WakelockPlusApi(this.FlutterError.getIsEnabledMessage()) ? null : textRangeColorUtilsCompanion;
            TextFieldValue textFieldValue = new TextFieldValue(annotatedString, textRange != null ? textRange.Messages_gKt : TextRangeKt.FlutterError(TextRange.ToggleMessage(jFlutterError), TextRange.ToggleMessageCompanion(jFlutterError)), this.IsEnabledMessage.IsEnabledMessageCompanion(), (DefaultConstructorMarker) null);
            this.FlutterError = textFieldValue;
            return textFieldValue;
        } catch (Exception e3) {
            e = e3;
        }
    }

    public static final /* synthetic */ String ColorUtils(EditCommand editCommand) {
        if (editCommand instanceof CommitTextCommand) {
            StringBuilder sb = new StringBuilder("CommitTextCommand(text.length=");
            CommitTextCommand commitTextCommand = (CommitTextCommand) editCommand;
            sb.append(commitTextCommand.ColorUtilsCompanion.getColorUtils().length());
            sb.append(", newCursorPosition=");
            sb.append(commitTextCommand.getFlutterError());
            sb.append(')');
            return sb.toString();
        }
        if (editCommand instanceof SetComposingTextCommand) {
            StringBuilder sb2 = new StringBuilder("SetComposingTextCommand(text.length=");
            SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) editCommand;
            sb2.append(setComposingTextCommand.ColorUtilsCompanion.getColorUtils().length());
            sb2.append(", newCursorPosition=");
            sb2.append(setComposingTextCommand.getIsEnabledMessageCompanion());
            sb2.append(')');
            return sb2.toString();
        }
        if (!(editCommand instanceof SetComposingRegionCommand) && !(editCommand instanceof DeleteSurroundingTextCommand) && !(editCommand instanceof DeleteSurroundingTextInCodePointsCommand) && !(editCommand instanceof SetSelectionCommand) && !(editCommand instanceof FinishComposingTextCommand) && !(editCommand instanceof BackspaceCommand) && !(editCommand instanceof MoveCursorCommand) && !(editCommand instanceof DeleteAllCommand)) {
            StringBuilder sb3 = new StringBuilder("Unknown EditCommand: ");
            String simpleName = Reflection.getOrCreateKotlinClass(editCommand.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "{anonymous EditCommand}";
            }
            sb3.append(simpleName);
            return sb3.toString();
        }
        return editCommand.toString();
    }
}
