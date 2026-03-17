package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.vector.PathNode;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a;\u0010\n\u001a\u00020\t*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"", "Ljava/util/ArrayList;", "Landroidx/compose/ui/graphics/vector/PathNode;", "Lkotlin/collections/ColorUtilsCompanion;", "p0", "", "p1", "", "p2", "", "IsEnabledMessage", "(CLjava/util/ArrayList;[FI)V"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PathNodeKt {
    public static final void IsEnabledMessage(char c, ArrayList<PathNode> arrayList, float[] fArr, int i) {
        if (c == 'z' || c == 'Z') {
            arrayList.add(PathNode.Close.INSTANCE);
            return;
        }
        int i2 = 0;
        if (c == 'm') {
            while (i2 <= i - 2) {
                int i3 = i2 + 1;
                PathNode.RelativeLineTo relativeMoveTo = new PathNode.RelativeMoveTo(fArr[i2], fArr[i3]);
                ArrayList<PathNode> arrayList2 = arrayList;
                if (i2 > 0) {
                    relativeMoveTo = new PathNode.RelativeLineTo(fArr[i2], fArr[i3]);
                }
                arrayList2.add(relativeMoveTo);
                i2 += 2;
            }
            return;
        }
        if (c == 'M') {
            while (i2 <= i - 2) {
                int i4 = i2 + 1;
                PathNode.LineTo moveTo = new PathNode.MoveTo(fArr[i2], fArr[i4]);
                ArrayList<PathNode> arrayList3 = arrayList;
                if (i2 > 0) {
                    moveTo = new PathNode.LineTo(fArr[i2], fArr[i4]);
                }
                arrayList3.add(moveTo);
                i2 += 2;
            }
            return;
        }
        if (c == 'l') {
            while (i2 <= i - 2) {
                arrayList.add(new PathNode.RelativeLineTo(fArr[i2], fArr[i2 + 1]));
                i2 += 2;
            }
            return;
        }
        if (c == 'L') {
            while (i2 <= i - 2) {
                arrayList.add(new PathNode.LineTo(fArr[i2], fArr[i2 + 1]));
                i2 += 2;
            }
            return;
        }
        if (c == 'h') {
            while (i2 <= i - 1) {
                arrayList.add(new PathNode.RelativeHorizontalTo(fArr[i2]));
                i2++;
            }
            return;
        }
        if (c == 'H') {
            while (i2 <= i - 1) {
                arrayList.add(new PathNode.HorizontalTo(fArr[i2]));
                i2++;
            }
            return;
        }
        if (c == 'v') {
            while (i2 <= i - 1) {
                arrayList.add(new PathNode.RelativeVerticalTo(fArr[i2]));
                i2++;
            }
            return;
        }
        if (c == 'V') {
            while (i2 <= i - 1) {
                arrayList.add(new PathNode.VerticalTo(fArr[i2]));
                i2++;
            }
            return;
        }
        if (c == 'c') {
            while (i2 <= i - 6) {
                arrayList.add(new PathNode.RelativeCurveTo(fArr[i2], fArr[i2 + 1], fArr[i2 + 2], fArr[i2 + 3], fArr[i2 + 4], fArr[i2 + 5]));
                i2 += 6;
            }
            return;
        }
        if (c == 'C') {
            while (i2 <= i - 6) {
                arrayList.add(new PathNode.CurveTo(fArr[i2], fArr[i2 + 1], fArr[i2 + 2], fArr[i2 + 3], fArr[i2 + 4], fArr[i2 + 5]));
                i2 += 6;
            }
            return;
        }
        if (c == 's') {
            while (i2 <= i - 4) {
                arrayList.add(new PathNode.RelativeReflectiveCurveTo(fArr[i2], fArr[i2 + 1], fArr[i2 + 2], fArr[i2 + 3]));
                i2 += 4;
            }
            return;
        }
        if (c == 'S') {
            while (i2 <= i - 4) {
                arrayList.add(new PathNode.ReflectiveCurveTo(fArr[i2], fArr[i2 + 1], fArr[i2 + 2], fArr[i2 + 3]));
                i2 += 4;
            }
            return;
        }
        if (c == 'q') {
            while (i2 <= i - 4) {
                arrayList.add(new PathNode.RelativeQuadTo(fArr[i2], fArr[i2 + 1], fArr[i2 + 2], fArr[i2 + 3]));
                i2 += 4;
            }
            return;
        }
        if (c == 'Q') {
            while (i2 <= i - 4) {
                arrayList.add(new PathNode.QuadTo(fArr[i2], fArr[i2 + 1], fArr[i2 + 2], fArr[i2 + 3]));
                i2 += 4;
            }
            return;
        }
        if (c == 't') {
            while (i2 <= i - 2) {
                arrayList.add(new PathNode.RelativeReflectiveQuadTo(fArr[i2], fArr[i2 + 1]));
                i2 += 2;
            }
            return;
        }
        if (c == 'T') {
            while (i2 <= i - 2) {
                arrayList.add(new PathNode.ReflectiveQuadTo(fArr[i2], fArr[i2 + 1]));
                i2 += 2;
            }
        } else {
            if (c == 'a') {
                for (int i5 = 0; i5 <= i - 7; i5 += 7) {
                    arrayList.add(new PathNode.RelativeArcTo(fArr[i5], fArr[i5 + 1], fArr[i5 + 2], Float.compare(fArr[i5 + 3], 0.0f) != 0, Float.compare(fArr[i5 + 4], 0.0f) != 0, fArr[i5 + 5], fArr[i5 + 6]));
                }
                return;
            }
            if (c != 'A') {
                StringBuilder sb = new StringBuilder("Unknown command for: ");
                sb.append(c);
                throw new IllegalArgumentException(sb.toString());
            }
            for (int i6 = 0; i6 <= i - 7; i6 += 7) {
                arrayList.add(new PathNode.ArcTo(fArr[i6], fArr[i6 + 1], fArr[i6 + 2], Float.compare(fArr[i6 + 3], 0.0f) != 0, Float.compare(fArr[i6 + 4], 0.0f) != 0, fArr[i6 + 5], fArr[i6 + 6]));
            }
        }
    }
}
