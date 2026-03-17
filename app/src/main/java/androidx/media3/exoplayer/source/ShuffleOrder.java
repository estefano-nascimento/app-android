package androidx.media3.exoplayer.source;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public interface ShuffleOrder {
    int ColorUtilsCompanion();

    int ColorUtilsCompanion(int i);

    ShuffleOrder ColorUtilsCompanion(int i, int i2);

    int FlutterError();

    int IsEnabledMessage();

    int IsEnabledMessage(int i);

    ShuffleOrder IsEnabledMessage(int i, int i2);

    ShuffleOrder IsEnabledMessageCompanion();

    public static class DefaultShuffleOrder implements ShuffleOrder {
        private final Random ColorUtils;
        private final int[] ColorUtilsCompanion;
        private final int[] IsEnabledMessageCompanion;

        public DefaultShuffleOrder() {
            this(0, new Random());
        }

        public DefaultShuffleOrder(int[] iArr, long j) {
            this(Arrays.copyOf(iArr, iArr.length), new Random(j));
        }

        private DefaultShuffleOrder(int i, Random random) {
            this(ColorUtilsCompanion(0, random), random);
        }

        private DefaultShuffleOrder(int[] iArr, Random random) {
            this.ColorUtilsCompanion = iArr;
            this.ColorUtils = random;
            this.IsEnabledMessageCompanion = new int[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                this.IsEnabledMessageCompanion[iArr[i]] = i;
            }
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final int FlutterError() {
            return this.ColorUtilsCompanion.length;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final int ColorUtilsCompanion(int i) {
            int i2 = this.IsEnabledMessageCompanion[i] + 1;
            int[] iArr = this.ColorUtilsCompanion;
            if (i2 < iArr.length) {
                return iArr[i2];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final int IsEnabledMessage(int i) {
            int i2 = this.IsEnabledMessageCompanion[i] - 1;
            if (i2 >= 0) {
                return this.ColorUtilsCompanion[i2];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final int IsEnabledMessage() {
            int[] iArr = this.ColorUtilsCompanion;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final int ColorUtilsCompanion() {
            int[] iArr = this.ColorUtilsCompanion;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final ShuffleOrder IsEnabledMessage(int i, int i2) {
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int i3 = 0;
            int i4 = 0;
            while (i4 < i2) {
                iArr[i4] = this.ColorUtils.nextInt(this.ColorUtilsCompanion.length + 1);
                int i5 = i4 + 1;
                int iNextInt = this.ColorUtils.nextInt(i5);
                iArr2[i4] = iArr2[iNextInt];
                iArr2[iNextInt] = i4 + i;
                i4 = i5;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.ColorUtilsCompanion.length + i2];
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int[] iArr4 = this.ColorUtilsCompanion;
                if (i3 < iArr4.length + i2) {
                    if (i6 < i2 && i7 == iArr[i6]) {
                        iArr3[i3] = iArr2[i6];
                        i6++;
                    } else {
                        int i8 = iArr4[i7];
                        iArr3[i3] = i8;
                        if (i8 >= i) {
                            iArr3[i3] = i8 + i2;
                        }
                        i7++;
                    }
                    i3++;
                } else {
                    return new DefaultShuffleOrder(iArr3, new Random(this.ColorUtils.nextLong()));
                }
            }
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final ShuffleOrder ColorUtilsCompanion(int i, int i2) {
            int i3 = i2 - i;
            int[] iArr = new int[this.ColorUtilsCompanion.length - i3];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int[] iArr2 = this.ColorUtilsCompanion;
                if (i4 < iArr2.length) {
                    int i6 = iArr2[i4];
                    if (i6 < i || i6 >= i2) {
                        if (i6 >= i) {
                            i6 -= i3;
                        }
                        iArr[i4 - i5] = i6;
                    } else {
                        i5++;
                    }
                    i4++;
                } else {
                    return new DefaultShuffleOrder(iArr, new Random(this.ColorUtils.nextLong()));
                }
            }
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final ShuffleOrder IsEnabledMessageCompanion() {
            return new DefaultShuffleOrder(0, new Random(this.ColorUtils.nextLong()));
        }

        private static int[] ColorUtilsCompanion(int i, Random random) {
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = i2 + 1;
                int iNextInt = random.nextInt(i3);
                iArr[i2] = iArr[iNextInt];
                iArr[iNextInt] = i2;
                i2 = i3;
            }
            return iArr;
        }
    }

    public static final class UnshuffledShuffleOrder implements ShuffleOrder {
        private final int IsEnabledMessageCompanion;

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final int IsEnabledMessage(int i) {
            int i2 = i - 1;
            if (i2 >= 0) {
                return i2;
            }
            return -1;
        }

        public UnshuffledShuffleOrder(int i) {
            this.IsEnabledMessageCompanion = i;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final ShuffleOrder IsEnabledMessage(int i, int i2) {
            return new UnshuffledShuffleOrder(this.IsEnabledMessageCompanion + i2);
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final ShuffleOrder ColorUtilsCompanion(int i, int i2) {
            return new UnshuffledShuffleOrder((this.IsEnabledMessageCompanion - i2) + i);
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final ShuffleOrder IsEnabledMessageCompanion() {
            return new UnshuffledShuffleOrder(0);
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final int ColorUtilsCompanion(int i) {
            int i2 = i + 1;
            if (i2 >= this.IsEnabledMessageCompanion) {
                return -1;
            }
            return i2;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final int FlutterError() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final int IsEnabledMessage() {
            int i = this.IsEnabledMessageCompanion;
            if (i > 0) {
                return (-1) + i;
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.source.ShuffleOrder
        public final int ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion > 0 ? 0 : -1;
        }
    }
}
