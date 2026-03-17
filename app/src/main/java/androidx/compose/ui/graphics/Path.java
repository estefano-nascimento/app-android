package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 %2\u00020\u0001:\u0001%J\"\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\bH&¢\u0006\u0004\b\u0006\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H&¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\r\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH&¢\u0006\u0004\b\r\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH&¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000fH&¢\u0006\u0004\b\r\u0010\u0017J\u001f\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000fH&¢\u0006\u0004\b\u0015\u0010\u0017J*\u0010\u0006\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0018H&ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u001aJ/\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH&¢\u0006\u0004\b\u0006\u0010\u001bJ?\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH&¢\u0006\u0004\b\u0006\u0010\u0014J\u001f\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000fH&¢\u0006\u0004\b\u001c\u0010\u0017J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000fH&¢\u0006\u0004\b\u0006\u0010\u0017J/\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH&¢\u0006\u0004\b\u000b\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0005H&¢\u0006\u0004\b\u001d\u0010\u000eJ\u000f\u0010\u001e\u001a\u00020\u0005H&¢\u0006\u0004\b\u001e\u0010\u000eJ\u001a\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u001fR\u001f\u0010\u001c\u001a\u00020 8'@'X¦\u000eø\u0001\u0001¢\u0006\f\u001a\u0004\b\u000b\u0010!\"\u0004\b\r\u0010\"R\u0014\u0010\r\u001a\u00020\u00198'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010#R\u0014\u0010\u0006\u001a\u00020\u00198'X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010#ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/Path;", "", "p0", "Landroidx/compose/ui/geometry/Offset;", "p1", "", "ColorUtils", "(Landroidx/compose/ui/graphics/Path;J)V", "Landroidx/compose/ui/geometry/Rect;", "(Landroidx/compose/ui/geometry/Rect;)V", "Landroidx/compose/ui/geometry/RoundRect;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/geometry/RoundRect;)V", "ColorUtilsCompanion", "()V", "", "p2", "p3", "p4", "p5", "(FFFFFF)V", "IsEnabledMessage", "()Landroidx/compose/ui/geometry/Rect;", "(FF)V", "Landroidx/compose/ui/graphics/PathOperation;", "", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Path;I)Z", "(FFFF)V", "FlutterError", "WakelockPlusApi", "WakelockPlusApiCompanion", "(J)V", "Landroidx/compose/ui/graphics/PathFillType;", "()I", "(I)V", "()Z", "ToggleMessage", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Path {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.FlutterError;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void ColorUtils(float p0, float p1);

    void ColorUtils(float p0, float p1, float p2, float p3);

    void ColorUtils(float p0, float p1, float p2, float p3, float p4, float p5);

    void ColorUtils(Rect p0);

    void ColorUtils(Path p0, long p1);

    boolean ColorUtils();

    boolean ColorUtils(Path p0, Path p1, int p2);

    void ColorUtilsCompanion();

    void ColorUtilsCompanion(float p0, float p1);

    void ColorUtilsCompanion(float p0, float p1, float p2, float p3, float p4, float p5);

    void ColorUtilsCompanion(int i);

    void FlutterError(float p0, float p1);

    Rect IsEnabledMessage();

    void IsEnabledMessage(float p0, float p1);

    int IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(float p0, float p1, float p2, float p3);

    void IsEnabledMessageCompanion(long p0);

    void IsEnabledMessageCompanion(RoundRect p0);

    boolean ToggleMessage();

    void WakelockPlusApi();

    void WakelockPlusApiCompanion();

    /* JADX INFO: renamed from: androidx.compose.ui.graphics.Path$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ void FlutterError(Path path, Path path2) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            path.ColorUtils(path2, Offset.Companion.IsEnabledMessageCompanion());
        }

        static {
            Companion companion = Path.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/Path$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion FlutterError = new Companion();

        private Companion() {
        }
    }
}
