package androidx.compose.ui.text.font;

import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bp\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0007\bR\u0014\u0010\u0006\u001a\u00020\u00038'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\t\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceResult;", "Landroidx/compose/runtime/State;", "", "", "ColorUtilsCompanion", "()Z", "IsEnabledMessage", "Async", "Immutable", "Landroidx/compose/ui/text/font/TypefaceResult$Async;", "Landroidx/compose/ui/text/font/TypefaceResult$Immutable;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface TypefaceResult extends State<Object> {
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    boolean getFlutterError();

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceResult$Immutable;", "Landroidx/compose/ui/text/font/TypefaceResult;", "", "p0", "", "p1", "<init>", "(Ljava/lang/Object;Z)V", "ColorUtils", "Z", "ColorUtilsCompanion", "()Z", "FlutterError", "IsEnabledMessage", "Ljava/lang/Object;", "()Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Immutable implements TypefaceResult {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final boolean FlutterError;
        private final Object IsEnabledMessage;

        public Immutable(Object obj, boolean z) {
            this.IsEnabledMessage = obj;
            this.FlutterError = z;
        }

        public /* synthetic */ Immutable(Object obj, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i & 2) != 0 ? true : z);
        }

        @Override // androidx.compose.runtime.State
        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final Object getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        @Override // androidx.compose.ui.text.font.TypefaceResult
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final boolean getFlutterError() {
            return this.FlutterError;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00038\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\u000f"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceResult$Async;", "Landroidx/compose/ui/text/font/TypefaceResult;", "Landroidx/compose/runtime/State;", "", "Landroidx/compose/ui/text/font/AsyncFontListLoader;", "p0", "<init>", "(Landroidx/compose/ui/text/font/AsyncFontListLoader;)V", "", "ColorUtilsCompanion", "()Z", "FlutterError", "IsEnabledMessage", "Landroidx/compose/ui/text/font/AsyncFontListLoader;", "ColorUtils", "()Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Async implements TypefaceResult, State<Object> {

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final AsyncFontListLoader ColorUtils;

        public Async(AsyncFontListLoader asyncFontListLoader) {
            this.ColorUtils = asyncFontListLoader;
        }

        @Override // androidx.compose.ui.text.font.TypefaceResult
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final boolean getFlutterError() {
            return this.ColorUtils.ColorUtils;
        }

        @Override // androidx.compose.runtime.State
        /* JADX INFO: renamed from: IsEnabledMessage */
        public final Object getIsEnabledMessage() {
            return this.ColorUtils.getIsEnabledMessage();
        }
    }
}
