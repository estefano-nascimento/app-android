package androidx.media3.extractor.mp4;

import androidx.media3.common.util.ParsableByteArray;
import com.google.android.flexbox.FlexItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
abstract class Atom {
    public final int IsEnabledMessage;

    public static int ColorUtilsCompanion(int i) {
        return (i >> 24) & 255;
    }

    public static int IsEnabledMessageCompanion(int i) {
        return i & FlexItem.MAX_SIZE;
    }

    public Atom(int i) {
        this.IsEnabledMessage = i;
    }

    public String toString() {
        return ColorUtils(this.IsEnabledMessage);
    }

    static final class LeafAtom extends Atom {
        public final ParsableByteArray FlutterError;

        public LeafAtom(int i, ParsableByteArray parsableByteArray) {
            super(i);
            this.FlutterError = parsableByteArray;
        }
    }

    static final class ContainerAtom extends Atom {
        public final List<LeafAtom> ColorUtils;
        public final List<ContainerAtom> FlutterError;
        public final long IsEnabledMessageCompanion;

        public ContainerAtom(int i, long j) {
            super(i);
            this.IsEnabledMessageCompanion = j;
            this.ColorUtils = new ArrayList();
            this.FlutterError = new ArrayList();
        }

        public final LeafAtom FlutterError(int i) {
            int size = this.ColorUtils.size();
            for (int i2 = 0; i2 < size; i2++) {
                LeafAtom leafAtom = this.ColorUtils.get(i2);
                if (leafAtom.IsEnabledMessage == i) {
                    return leafAtom;
                }
            }
            return null;
        }

        public final ContainerAtom IsEnabledMessage(int i) {
            int size = this.FlutterError.size();
            for (int i2 = 0; i2 < size; i2++) {
                ContainerAtom containerAtom = this.FlutterError.get(i2);
                if (containerAtom.IsEnabledMessage == i) {
                    return containerAtom;
                }
            }
            return null;
        }

        @Override // androidx.media3.extractor.mp4.Atom
        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(ColorUtils(this.IsEnabledMessage));
            sb.append(" leaves: ");
            sb.append(Arrays.toString(this.ColorUtils.toArray()));
            sb.append(" containers: ");
            sb.append(Arrays.toString(this.FlutterError.toArray()));
            return sb.toString();
        }
    }

    public static String ColorUtils(int i) {
        StringBuilder sb = new StringBuilder("");
        sb.append((char) ((i >> 24) & 255));
        sb.append((char) ((i >> 16) & 255));
        sb.append((char) ((i >> 8) & 255));
        sb.append((char) (i & 255));
        return sb.toString();
    }
}
