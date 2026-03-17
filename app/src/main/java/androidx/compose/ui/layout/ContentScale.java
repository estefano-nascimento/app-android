package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Size;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\"\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/ContentScale;", "", "Landroidx/compose/ui/geometry/Size;", "p0", "p1", "Landroidx/compose/ui/layout/ScaleFactor;", "ColorUtils", "(JJ)J", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ContentScale {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessage;

    long ColorUtils(long p0, long p1);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0011\u0010\n\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\fR\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\n\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/ui/layout/ContentScale$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/layout/ContentScale;", "ColorUtilsCompanion", "Landroidx/compose/ui/layout/ContentScale;", "ColorUtils", "IsEnabledMessageCompanion", "IsEnabledMessage", "FlutterError", "WakelockPlusApiCompanion", "()Landroidx/compose/ui/layout/ContentScale;", "ToggleMessage", "Landroidx/compose/ui/layout/FixedScale;", "WakelockPlusApi", "Landroidx/compose/ui/layout/FixedScale;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion IsEnabledMessage = new Companion();

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private static final ContentScale ColorUtils = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$Crop$1
            @Override // androidx.compose.ui.layout.ContentScale
            public final long ColorUtils(long p0, long p1) {
                float fMax = Math.max(Size.IsEnabledMessage(p1) / Size.IsEnabledMessage(p0), Size.FlutterError(p1) / Size.FlutterError(p0));
                return ScaleFactorKt.ColorUtilsCompanion(fMax, fMax);
            }
        };

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private static final ContentScale IsEnabledMessageCompanion = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$Fit$1
            @Override // androidx.compose.ui.layout.ContentScale
            public final long ColorUtils(long p0, long p1) {
                float fMin = Math.min(Size.IsEnabledMessage(p1) / Size.IsEnabledMessage(p0), Size.FlutterError(p1) / Size.FlutterError(p0));
                return ScaleFactorKt.ColorUtilsCompanion(fMin, fMin);
            }
        };

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private static final ContentScale IsEnabledMessage = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$FillHeight$1
            @Override // androidx.compose.ui.layout.ContentScale
            public final long ColorUtils(long p0, long p1) {
                float fIsEnabledMessage = ContentScaleKt.IsEnabledMessage(p0, p1);
                return ScaleFactorKt.ColorUtilsCompanion(fIsEnabledMessage, fIsEnabledMessage);
            }
        };
        private static final ContentScale FlutterError = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$FillWidth$1
            @Override // androidx.compose.ui.layout.ContentScale
            public final long ColorUtils(long p0, long p1) {
                float fFlutterError = ContentScaleKt.FlutterError(p0, p1);
                return ScaleFactorKt.ColorUtilsCompanion(fFlutterError, fFlutterError);
            }
        };

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private static final ContentScale WakelockPlusApiCompanion = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$Inside$1
            @Override // androidx.compose.ui.layout.ContentScale
            public final long ColorUtils(long p0, long p1) {
                if (Size.IsEnabledMessage(p0) <= Size.IsEnabledMessage(p1) && Size.FlutterError(p0) <= Size.FlutterError(p1)) {
                    return ScaleFactorKt.ColorUtilsCompanion(1.0f, 1.0f);
                }
                float fMin = Math.min(Size.IsEnabledMessage(p1) / Size.IsEnabledMessage(p0), Size.FlutterError(p1) / Size.FlutterError(p0));
                return ScaleFactorKt.ColorUtilsCompanion(fMin, fMin);
            }
        };
        private static final FixedScale WakelockPlusApi = new FixedScale();

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private static final ContentScale ColorUtilsCompanion = new ContentScale() { // from class: androidx.compose.ui.layout.ContentScale$Companion$FillBounds$1
            @Override // androidx.compose.ui.layout.ContentScale
            public final long ColorUtils(long p0, long p1) {
                return ScaleFactorKt.ColorUtilsCompanion(ContentScaleKt.FlutterError(p0, p1), ContentScaleKt.IsEnabledMessage(p0, p1));
            }
        };

        private Companion() {
        }

        public static ContentScale FlutterError() {
            return WakelockPlusApiCompanion;
        }

        public static ContentScale ColorUtilsCompanion() {
            return IsEnabledMessageCompanion;
        }
    }
}
