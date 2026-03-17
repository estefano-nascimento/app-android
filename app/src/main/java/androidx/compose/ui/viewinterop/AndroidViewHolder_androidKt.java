package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.LayoutNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder_androidKt$NoOpScrollConnection$1;", "FlutterError", "Landroidx/compose/ui/viewinterop/AndroidViewHolder_androidKt$NoOpScrollConnection$1;", "ColorUtils"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidViewHolder_androidKt {
    private static final AndroidViewHolder_androidKt$NoOpScrollConnection$1 FlutterError = new NestedScrollConnection() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt$NoOpScrollConnection$1
        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        public final /* synthetic */ long ColorUtils(long j, int i) {
            return NestedScrollConnection.CC.FlutterError();
        }

        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        public final /* synthetic */ Object ColorUtils(long j, Continuation continuation) {
            return NestedScrollConnection.CC.ColorUtilsCompanion();
        }

        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        public final /* synthetic */ long ColorUtilsCompanion(long j, long j2, int i) {
            return NestedScrollConnection.CC.ColorUtils();
        }

        @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
        public final /* synthetic */ Object ColorUtils(long j, long j2, Continuation continuation) {
            return NestedScrollConnection.CC.IsEnabledMessage();
        }
    };

    public static final /* synthetic */ float IsEnabledMessage(int i) {
        return i * (-1.0f);
    }

    public static final /* synthetic */ float IsEnabledMessageCompanion(float f) {
        return f * (-1.0f);
    }

    public static final /* synthetic */ void ColorUtils(View view, LayoutNode layoutNode) {
        long jColorUtilsCompanion = LayoutCoordinatesKt.ColorUtilsCompanion(layoutNode.ICustomTabsCallback_Parcel.getIsEnabledMessage());
        int iRoundToInt = MathKt.roundToInt(Offset.ToggleMessage(jColorUtilsCompanion));
        int iRoundToInt2 = MathKt.roundToInt(Offset.Messages_gKt(jColorUtilsCompanion));
        view.layout(iRoundToInt, iRoundToInt2, view.getMeasuredWidth() + iRoundToInt, view.getMeasuredHeight() + iRoundToInt2);
    }

    public static final /* synthetic */ int FlutterError(int i) {
        if (i == 0) {
            NestedScrollSource.Companion companion = NestedScrollSource.INSTANCE;
            return NestedScrollSource.Companion.ColorUtilsCompanion();
        }
        NestedScrollSource.Companion companion2 = NestedScrollSource.INSTANCE;
        return NestedScrollSource.Companion.FlutterError();
    }
}
