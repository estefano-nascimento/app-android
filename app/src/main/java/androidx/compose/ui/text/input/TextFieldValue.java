package androidx.compose.ui.text.input;

import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SaversKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB)\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB%\u0012\u0006\u0010\u0003\u001a\u00020\t\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\nJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0013\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0013\u0010\u001d\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/input/TextFieldValue;", "", "", "p0", "Landroidx/compose/ui/text/TextRange;", "p1", "p2", "<init>", "(Ljava/lang/String;JLandroidx/compose/ui/text/TextRange;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/AnnotatedString;", "(Landroidx/compose/ui/text/AnnotatedString;JLandroidx/compose/ui/text/TextRange;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Landroidx/compose/ui/text/AnnotatedString;", "ColorUtils", "()Landroidx/compose/ui/text/AnnotatedString;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/TextRange;", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/text/TextRange;", "FlutterError", "J", "()J", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldValue {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Saver<TextFieldValue, Object> IsEnabledMessageCompanion = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, TextFieldValue, Object>() { // from class: androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, TextFieldValue textFieldValue) {
            Object objColorUtilsCompanion = SaversKt.ColorUtilsCompanion(textFieldValue.getColorUtilsCompanion(), SaversKt.IsEnabledMessage(), saverScope);
            TextRange textRangeColorUtilsCompanion = TextRange.ColorUtilsCompanion(textFieldValue.getIsEnabledMessage());
            TextRange.Companion companion = TextRange.INSTANCE;
            return CollectionsKt.arrayListOf(objColorUtilsCompanion, SaversKt.ColorUtilsCompanion(textRangeColorUtilsCompanion, SaversKt.Messages_gKt(), saverScope));
        }
    }, new Function1<Object, TextFieldValue>() { // from class: androidx.compose.ui.text.input.TextFieldValue$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final TextFieldValue invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            Boolean bool = Boolean.FALSE;
            Object obj2 = list.get(0);
            TextRange textRangeColorUtils = null;
            AnnotatedString annotatedStringColorUtils = (Intrinsics.areEqual(obj2, bool) || obj2 == null) ? null : SaversKt.IsEnabledMessage().ColorUtils(obj2);
            Intrinsics.checkNotNull(annotatedStringColorUtils);
            Object obj3 = list.get(1);
            TextRange.Companion companion = TextRange.INSTANCE;
            Saver<TextRange, Object> saverMessages_gKt = SaversKt.Messages_gKt();
            if (!Intrinsics.areEqual(obj3, bool) && obj3 != null) {
                textRangeColorUtils = saverMessages_gKt.ColorUtils(obj3);
            }
            Intrinsics.checkNotNull(textRangeColorUtils);
            return new TextFieldValue(annotatedStringColorUtils, textRangeColorUtils.Messages_gKt, (TextRange) null, 4, (DefaultConstructorMarker) null);
        }
    });

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TextRange IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final AnnotatedString ColorUtilsCompanion;

    private TextFieldValue(AnnotatedString annotatedString, long j, TextRange textRange) {
        this.ColorUtilsCompanion = annotatedString;
        this.IsEnabledMessage = TextRangeKt.ColorUtils(j, annotatedString.getColorUtils().length());
        this.IsEnabledMessageCompanion = textRange != null ? TextRange.ColorUtilsCompanion(TextRangeKt.ColorUtils(textRange.Messages_gKt, annotatedString.getColorUtils().length())) : null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextFieldValue(AnnotatedString annotatedString, long j, TextRange textRange, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            TextRange.Companion companion = TextRange.INSTANCE;
            j = TextRange.Companion.FlutterError();
        }
        this(annotatedString, j, (i & 4) != 0 ? null : textRange, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextFieldValue(String str, long j, TextRange textRange, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str2 = (i & 1) != 0 ? "" : str;
        if ((i & 2) != 0) {
            TextRange.Companion companion = TextRange.INSTANCE;
            j = TextRange.Companion.FlutterError();
        }
        this(str2, j, (i & 4) != 0 ? null : textRange, (DefaultConstructorMarker) null);
    }

    private TextFieldValue(String str, long j, TextRange textRange) {
        this(new AnnotatedString(str, null, null, 6, null), j, textRange, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ TextFieldValue FlutterError(TextFieldValue textFieldValue, AnnotatedString annotatedString, long j, TextRange textRange, int i) {
        if ((i & 1) != 0) {
            annotatedString = textFieldValue.ColorUtilsCompanion;
        }
        AnnotatedString annotatedString2 = annotatedString;
        if ((i & 2) != 0) {
            j = textFieldValue.IsEnabledMessage;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            textRange = textFieldValue.IsEnabledMessageCompanion;
        }
        return new TextFieldValue(annotatedString2, j2, textRange, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ TextFieldValue IsEnabledMessageCompanion(TextFieldValue textFieldValue, String str) {
        return new TextFieldValue(new AnnotatedString(str, null, null, 6, null), textFieldValue.IsEnabledMessage, textFieldValue.IsEnabledMessageCompanion, (DefaultConstructorMarker) null);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TextFieldValue)) {
            return false;
        }
        TextFieldValue textFieldValue = (TextFieldValue) p0;
        return TextRange.ColorUtils(this.IsEnabledMessage, textFieldValue.IsEnabledMessage) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, textFieldValue.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtilsCompanion, textFieldValue.ColorUtilsCompanion);
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        int iWakelockPlusApiCompanion = TextRange.WakelockPlusApiCompanion(this.IsEnabledMessage);
        TextRange textRange = this.IsEnabledMessageCompanion;
        return (((iHashCode * 31) + iWakelockPlusApiCompanion) * 31) + (textRange != null ? TextRange.WakelockPlusApiCompanion(textRange.Messages_gKt) : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextFieldValue(text='");
        sb.append((Object) this.ColorUtilsCompanion);
        sb.append("', selection=");
        sb.append((Object) TextRange.WakelockPlusApiCompanioncodec2(this.IsEnabledMessage));
        sb.append(", composition=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b"}, d2 = {"Landroidx/compose/ui/text/input/TextFieldValue$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/input/TextFieldValue;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/saveable/Saver;", "()Landroidx/compose/runtime/saveable/Saver;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<TextFieldValue, Object> IsEnabledMessageCompanion() {
            return TextFieldValue.IsEnabledMessageCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final long getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final TextRange getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final AnnotatedString getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public /* synthetic */ TextFieldValue(String str, long j, TextRange textRange, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, textRange);
    }

    public /* synthetic */ TextFieldValue(AnnotatedString annotatedString, long j, TextRange textRange, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, j, textRange);
    }
}
