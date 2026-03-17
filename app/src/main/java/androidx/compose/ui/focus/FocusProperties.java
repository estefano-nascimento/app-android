package androidx.compose.ui.focus;

import androidx.compose.ui.focus.FocusRequester;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eRB\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u00122\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u00128W@WX\u0097\u000e¢\u0006\u0012\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aRB\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u00122\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u00128W@WX\u0097\u000e¢\u0006\u0012\u0012\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR$\u0010\u001f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u000eR$\u0010\"\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u000eR$\u0010%\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u000eR$\u0010(\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b)\u0010\f\"\u0004\b*\u0010\u000eR$\u0010+\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b,\u0010\f\"\u0004\b-\u0010\u000eR$\u0010.\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b/\u0010\f\"\u0004\b0\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00061À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/focus/FocusProperties;", "", "canFocus", "", "getCanFocus", "()Z", "setCanFocus", "(Z)V", "<anonymous parameter 0>", "Landroidx/compose/ui/focus/FocusRequester;", "down", "getDown", "()Landroidx/compose/ui/focus/FocusRequester;", "setDown", "(Landroidx/compose/ui/focus/FocusRequester;)V", TtmlNode.END, "getEnd", "setEnd", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusDirection;", "enter", "getEnter$annotations", "()V", "getEnter", "()Lkotlin/jvm/functions/Function1;", "setEnter", "(Lkotlin/jvm/functions/Function1;)V", "exit", "getExit$annotations", "getExit", "setExit", TtmlNode.LEFT, "getLeft", "setLeft", LinkHeader.Rel.Next, "getNext", "setNext", "previous", "getPrevious", "setPrevious", TtmlNode.RIGHT, "getRight", "setRight", "start", "getStart", "setStart", "up", "getUp", "setUp", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface FocusProperties {
    Function1<FocusDirection, FocusRequester> ColorUtils();

    FocusRequester ColorUtilsCompanion();

    void ColorUtilsCompanion(Function1<? super FocusDirection, FocusRequester> function1);

    Function1<FocusDirection, FocusRequester> FlutterError();

    FocusRequester IsEnabledMessage();

    void IsEnabledMessage(Function1<? super FocusDirection, FocusRequester> function1);

    void IsEnabledMessage(boolean z);

    boolean IsEnabledMessageCompanion();

    FocusRequester Messages_gKt();

    FocusRequester ToggleMessage();

    FocusRequester ToggleMessageCompanion();

    FocusRequester WakelockPlusApi();

    FocusRequester WakelockPlusApiCompanion();

    FocusRequester WakelockPlusApiCompanioncodec2();

    /* JADX INFO: renamed from: androidx.compose.ui.focus.FocusProperties$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    public final /* synthetic */ class CC {
        public static void WakelockPlusApiCodec() {
        }

        public static void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        }

        public static FocusRequester ToggleMessage() {
            FocusRequester.Companion companion = FocusRequester.INSTANCE;
            return FocusRequester.Companion.IsEnabledMessage();
        }

        public static FocusRequester ToggleMessageCompanion() {
            FocusRequester.Companion companion = FocusRequester.INSTANCE;
            return FocusRequester.Companion.IsEnabledMessage();
        }

        public static FocusRequester WakelockPlusApi() {
            FocusRequester.Companion companion = FocusRequester.INSTANCE;
            return FocusRequester.Companion.IsEnabledMessage();
        }

        public static FocusRequester ColorUtils() {
            FocusRequester.Companion companion = FocusRequester.INSTANCE;
            return FocusRequester.Companion.IsEnabledMessage();
        }

        public static FocusRequester IsEnabledMessage() {
            FocusRequester.Companion companion = FocusRequester.INSTANCE;
            return FocusRequester.Companion.IsEnabledMessage();
        }

        public static FocusRequester WakelockPlusApiCompanion() {
            FocusRequester.Companion companion = FocusRequester.INSTANCE;
            return FocusRequester.Companion.IsEnabledMessage();
        }

        public static FocusRequester Messages_gKt() {
            FocusRequester.Companion companion = FocusRequester.INSTANCE;
            return FocusRequester.Companion.IsEnabledMessage();
        }

        public static FocusRequester FlutterError() {
            FocusRequester.Companion companion = FocusRequester.INSTANCE;
            return FocusRequester.Companion.IsEnabledMessage();
        }

        public static Function1 ColorUtilsCompanion() {
            return new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusProperties$enter$1
                public final FocusRequester IsEnabledMessage(int i) {
                    FocusRequester.Companion companion = FocusRequester.INSTANCE;
                    return FocusRequester.Companion.IsEnabledMessage();
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ FocusRequester invoke(FocusDirection focusDirection) {
                    return IsEnabledMessage(focusDirection.FlutterError);
                }
            };
        }

        public static Function1 IsEnabledMessageCompanion() {
            return new Function1<FocusDirection, FocusRequester>() { // from class: androidx.compose.ui.focus.FocusProperties$exit$1
                public final FocusRequester IsEnabledMessage(int i) {
                    FocusRequester.Companion companion = FocusRequester.INSTANCE;
                    return FocusRequester.Companion.IsEnabledMessage();
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ FocusRequester invoke(FocusDirection focusDirection) {
                    return IsEnabledMessage(focusDirection.FlutterError);
                }
            };
        }
    }
}
