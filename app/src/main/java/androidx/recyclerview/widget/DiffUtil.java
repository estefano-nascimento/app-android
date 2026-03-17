package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DiffUtil {
    private static final Comparator<Diagonal> FlutterError = new Comparator<Diagonal>() { // from class: androidx.recyclerview.widget.DiffUtil.1
        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Diagonal diagonal, Diagonal diagonal2) {
            return diagonal.ColorUtilsCompanion - diagonal2.ColorUtilsCompanion;
        }
    };

    public static abstract class Callback {
        public abstract boolean areContentsTheSame(int i, int i2);

        public abstract boolean areItemsTheSame(int i, int i2);

        public Object getChangePayload(int i, int i2) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    public static abstract class ItemCallback<T> {
        public abstract boolean areContentsTheSame(T t, T t2);

        public abstract boolean areItemsTheSame(T t, T t2);

        public Object getChangePayload(T t, T t2) {
            return null;
        }
    }

    private DiffUtil() {
    }

    public static DiffResult IsEnabledMessageCompanion(Callback callback) {
        return ColorUtilsCompanion(callback);
    }

    public static DiffResult ColorUtilsCompanion(Callback callback) {
        int oldListSize = callback.getOldListSize();
        int newListSize = callback.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new Range(oldListSize, newListSize));
        int i = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        CenteredArray centeredArray = new CenteredArray(i);
        CenteredArray centeredArray2 = new CenteredArray(i);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            Range range = (Range) arrayList2.remove(arrayList2.size() - 1);
            Snake snakeColorUtilsCompanion = ColorUtilsCompanion(range, callback, centeredArray, centeredArray2);
            if (snakeColorUtilsCompanion == null) {
                arrayList3.add(range);
            } else {
                if (Math.min(snakeColorUtilsCompanion.ColorUtils - snakeColorUtilsCompanion.FlutterError, snakeColorUtilsCompanion.IsEnabledMessageCompanion - snakeColorUtilsCompanion.IsEnabledMessage) > 0) {
                    arrayList.add(snakeColorUtilsCompanion.IsEnabledMessage());
                }
                Range range2 = arrayList3.isEmpty() ? new Range() : (Range) arrayList3.remove(arrayList3.size() - 1);
                range2.FlutterError = range.FlutterError;
                range2.IsEnabledMessage = range.IsEnabledMessage;
                range2.ColorUtils = snakeColorUtilsCompanion.FlutterError;
                range2.IsEnabledMessageCompanion = snakeColorUtilsCompanion.IsEnabledMessage;
                arrayList2.add(range2);
                range.ColorUtils = range.ColorUtils;
                range.IsEnabledMessageCompanion = range.IsEnabledMessageCompanion;
                range.FlutterError = snakeColorUtilsCompanion.ColorUtils;
                range.IsEnabledMessage = snakeColorUtilsCompanion.IsEnabledMessageCompanion;
                arrayList2.add(range);
            }
        }
        Collections.sort(arrayList, FlutterError);
        return new DiffResult(callback, arrayList, centeredArray.FlutterError, centeredArray2.FlutterError, true);
    }

    static class Diagonal {
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final int IsEnabledMessage;

        Diagonal(int i, int i2, int i3) {
            this.ColorUtilsCompanion = i;
            this.ColorUtils = i2;
            this.IsEnabledMessage = i3;
        }
    }

    static class Snake {
        public int ColorUtils;
        public boolean ColorUtilsCompanion;
        public int FlutterError;
        public int IsEnabledMessage;
        public int IsEnabledMessageCompanion;

        Snake() {
        }

        final Diagonal IsEnabledMessage() {
            int i = this.IsEnabledMessageCompanion;
            int i2 = this.IsEnabledMessage;
            int i3 = i - i2;
            int i4 = this.ColorUtils;
            int i5 = this.FlutterError;
            if (i3 != i4 - i5) {
                if (this.ColorUtilsCompanion) {
                    return new Diagonal(i5, i2, Math.min(i4 - i5, i - i2));
                }
                if (i - i2 > i4 - i5) {
                    return new Diagonal(i5, i2 + 1, Math.min(i4 - i5, i - i2));
                }
                return new Diagonal(i5 + 1, i2, Math.min(i4 - i5, i - i2));
            }
            return new Diagonal(i5, i2, i4 - i5);
        }
    }

    static class Range {
        int ColorUtils;
        int FlutterError;
        int IsEnabledMessage;
        int IsEnabledMessageCompanion;

        public Range() {
        }

        public Range(int i, int i2) {
            this.FlutterError = 0;
            this.ColorUtils = i;
            this.IsEnabledMessage = 0;
            this.IsEnabledMessageCompanion = i2;
        }
    }

    public static class DiffResult {
        private final int[] ColorUtils;
        private final int ColorUtilsCompanion;
        private final boolean FlutterError;
        private final List<Diagonal> IsEnabledMessage;
        private final Callback IsEnabledMessageCompanion;
        private final int[] Messages_gKt;
        private final int WakelockPlusApiCompanion;

        DiffResult(Callback callback, List<Diagonal> list, int[] iArr, int[] iArr2, boolean z) {
            this.IsEnabledMessage = list;
            this.Messages_gKt = iArr;
            this.ColorUtils = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.IsEnabledMessageCompanion = callback;
            int oldListSize = callback.getOldListSize();
            this.WakelockPlusApiCompanion = oldListSize;
            int newListSize = callback.getNewListSize();
            this.ColorUtilsCompanion = newListSize;
            this.FlutterError = true;
            Diagonal diagonal = list.isEmpty() ? null : list.get(0);
            if (diagonal == null || diagonal.ColorUtilsCompanion != 0 || diagonal.ColorUtils != 0) {
                list.add(0, new Diagonal(0, 0, 0));
            }
            list.add(new Diagonal(oldListSize, newListSize, 0));
            for (Diagonal diagonal2 : list) {
                for (int i = 0; i < diagonal2.IsEnabledMessage; i++) {
                    int i2 = diagonal2.ColorUtilsCompanion + i;
                    int i3 = diagonal2.ColorUtils + i;
                    int i4 = this.IsEnabledMessageCompanion.areContentsTheSame(i2, i3) ? 1 : 2;
                    this.Messages_gKt[i2] = (i3 << 4) | i4;
                    this.ColorUtils[i3] = (i2 << 4) | i4;
                }
            }
            if (this.FlutterError) {
                int i5 = 0;
                for (Diagonal diagonal3 : this.IsEnabledMessage) {
                    while (i5 < diagonal3.ColorUtilsCompanion) {
                        if (this.Messages_gKt[i5] == 0) {
                            int size = this.IsEnabledMessage.size();
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                if (i6 < size) {
                                    Diagonal diagonal4 = this.IsEnabledMessage.get(i6);
                                    while (i7 < diagonal4.ColorUtils) {
                                        if (this.ColorUtils[i7] == 0 && this.IsEnabledMessageCompanion.areItemsTheSame(i5, i7)) {
                                            int i8 = this.IsEnabledMessageCompanion.areContentsTheSame(i5, i7) ? 8 : 4;
                                            this.Messages_gKt[i5] = (i7 << 4) | i8;
                                            this.ColorUtils[i7] = i8 | (i5 << 4);
                                        } else {
                                            i7++;
                                        }
                                    }
                                    i7 = diagonal4.ColorUtils + diagonal4.IsEnabledMessage;
                                    i6++;
                                }
                            }
                        }
                        i5++;
                    }
                    i5 = diagonal3.ColorUtilsCompanion + diagonal3.IsEnabledMessage;
                }
            }
        }

        public final int IsEnabledMessage(int i) {
            if (i < 0 || i >= this.WakelockPlusApiCompanion) {
                StringBuilder sb = new StringBuilder("Index out of bounds - passed position = ");
                sb.append(i);
                sb.append(", old list size = ");
                sb.append(this.WakelockPlusApiCompanion);
                throw new IndexOutOfBoundsException(sb.toString());
            }
            int i2 = this.Messages_gKt[i];
            if ((i2 & 15) == 0) {
                return -1;
            }
            return i2 >> 4;
        }

        public final void IsEnabledMessage(ListUpdateCallback listUpdateCallback) {
            BatchingListUpdateCallback batchingListUpdateCallback;
            int i;
            if (listUpdateCallback instanceof BatchingListUpdateCallback) {
                batchingListUpdateCallback = (BatchingListUpdateCallback) listUpdateCallback;
            } else {
                batchingListUpdateCallback = new BatchingListUpdateCallback(listUpdateCallback);
            }
            int i2 = this.WakelockPlusApiCompanion;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i3 = this.WakelockPlusApiCompanion;
            int i4 = this.ColorUtilsCompanion;
            for (int size = this.IsEnabledMessage.size() - 1; size >= 0; size--) {
                Diagonal diagonal = this.IsEnabledMessage.get(size);
                int i5 = diagonal.ColorUtilsCompanion + diagonal.IsEnabledMessage;
                int i6 = diagonal.ColorUtils + diagonal.IsEnabledMessage;
                while (true) {
                    if (i3 <= i5) {
                        break;
                    }
                    i3--;
                    int i7 = this.Messages_gKt[i3];
                    if ((i7 & 12) != 0) {
                        int i8 = i7 >> 4;
                        PostponedUpdate postponedUpdateFlutterError = FlutterError(arrayDeque, i8, false);
                        if (postponedUpdateFlutterError != null) {
                            int i9 = (i2 - postponedUpdateFlutterError.FlutterError) - 1;
                            batchingListUpdateCallback.ColorUtilsCompanion();
                            batchingListUpdateCallback.ColorUtils.IsEnabledMessageCompanion(i3, i9);
                            if ((i7 & 4) != 0) {
                                batchingListUpdateCallback.IsEnabledMessage(i9, 1, this.IsEnabledMessageCompanion.getChangePayload(i3, i8));
                            }
                        } else {
                            arrayDeque.add(new PostponedUpdate(i3, (i2 - i3) - 1, true));
                        }
                    } else {
                        batchingListUpdateCallback.ColorUtilsCompanion(i3, 1);
                        i2--;
                    }
                }
                while (i4 > i6) {
                    i4--;
                    int i10 = this.ColorUtils[i4];
                    if ((i10 & 12) != 0) {
                        int i11 = i10 >> 4;
                        PostponedUpdate postponedUpdateFlutterError2 = FlutterError(arrayDeque, i11, true);
                        if (postponedUpdateFlutterError2 == null) {
                            arrayDeque.add(new PostponedUpdate(i4, i2 - i3, false));
                        } else {
                            int i12 = (i2 - postponedUpdateFlutterError2.FlutterError) - 1;
                            batchingListUpdateCallback.ColorUtilsCompanion();
                            batchingListUpdateCallback.ColorUtils.IsEnabledMessageCompanion(i12, i3);
                            if ((i10 & 4) != 0) {
                                batchingListUpdateCallback.IsEnabledMessage(i3, 1, this.IsEnabledMessageCompanion.getChangePayload(i11, i4));
                            }
                        }
                    } else {
                        batchingListUpdateCallback.FlutterError(i3, 1);
                        i2++;
                    }
                }
                int i13 = diagonal.ColorUtilsCompanion;
                int i14 = diagonal.ColorUtils;
                for (i = 0; i < diagonal.IsEnabledMessage; i++) {
                    if ((this.Messages_gKt[i13] & 15) == 2) {
                        batchingListUpdateCallback.IsEnabledMessage(i13, 1, this.IsEnabledMessageCompanion.getChangePayload(i13, i14));
                    }
                    i13++;
                    i14++;
                }
                i3 = diagonal.ColorUtilsCompanion;
                i4 = diagonal.ColorUtils;
            }
            batchingListUpdateCallback.ColorUtilsCompanion();
        }

        private static PostponedUpdate FlutterError(Collection<PostponedUpdate> collection, int i, boolean z) {
            PostponedUpdate next;
            Iterator<PostponedUpdate> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.IsEnabledMessage == i && next.ColorUtils == z) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                PostponedUpdate next2 = it.next();
                if (z) {
                    next2.FlutterError--;
                } else {
                    next2.FlutterError++;
                }
            }
            return next;
        }
    }

    static class PostponedUpdate {
        boolean ColorUtils;
        int FlutterError;
        int IsEnabledMessage;

        PostponedUpdate(int i, int i2, boolean z) {
            this.IsEnabledMessage = i;
            this.FlutterError = i2;
            this.ColorUtils = z;
        }
    }

    static class CenteredArray {
        final int[] FlutterError;
        final int IsEnabledMessage;

        CenteredArray(int i) {
            this.FlutterError = new int[i];
            this.IsEnabledMessage = i / 2;
        }
    }

    private static Snake ColorUtilsCompanion(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2, int i) {
        int i2;
        int i3;
        int i4;
        Range range2 = range;
        boolean z = ((range2.ColorUtils - range2.FlutterError) - (range2.IsEnabledMessageCompanion - range2.IsEnabledMessage)) % 2 == 0;
        int i5 = range2.ColorUtils - range2.FlutterError;
        int i6 = range2.IsEnabledMessageCompanion - range2.IsEnabledMessage;
        int i7 = -i;
        int i8 = i7;
        while (i8 <= i) {
            if (i8 != i7 && (i8 == i || centeredArray2.FlutterError[i8 + 1 + centeredArray2.IsEnabledMessage] >= centeredArray2.FlutterError[(i8 - 1) + centeredArray2.IsEnabledMessage])) {
                i2 = centeredArray2.FlutterError[(i8 - 1) + centeredArray2.IsEnabledMessage];
                i3 = i2 - 1;
            } else {
                i2 = centeredArray2.FlutterError[i8 + 1 + centeredArray2.IsEnabledMessage];
                i3 = i2;
            }
            int i9 = range2.IsEnabledMessageCompanion - ((range2.ColorUtils - i3) - i8);
            int i10 = (i == 0 || i3 != i2) ? i9 : i9 + 1;
            while (i3 > range2.FlutterError && i9 > range2.IsEnabledMessage) {
                if (!callback.areItemsTheSame(i3 - 1, i9 - 1)) {
                    break;
                }
                i3--;
                i9--;
            }
            centeredArray2.FlutterError[centeredArray2.IsEnabledMessage + i8] = i3;
            if (z && (i4 = (i5 - i6) - i8) >= i7 && i4 <= i && centeredArray.FlutterError[i4 + centeredArray.IsEnabledMessage] >= i3) {
                Snake snake = new Snake();
                snake.FlutterError = i3;
                snake.IsEnabledMessage = i9;
                snake.ColorUtils = i2;
                snake.IsEnabledMessageCompanion = i10;
                snake.ColorUtilsCompanion = true;
                return snake;
            }
            i8 += 2;
            range2 = range;
        }
        return null;
    }

    private static Snake IsEnabledMessage(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2, int i) {
        int i2;
        int i3;
        int i4;
        Range range2 = range;
        boolean z = Math.abs((range2.ColorUtils - range2.FlutterError) - (range2.IsEnabledMessageCompanion - range2.IsEnabledMessage)) % 2 == 1;
        int i5 = range2.ColorUtils - range2.FlutterError;
        int i6 = range2.IsEnabledMessageCompanion - range2.IsEnabledMessage;
        int i7 = -i;
        int i8 = i7;
        while (i8 <= i) {
            if (i8 != i7 && (i8 == i || centeredArray.FlutterError[i8 + 1 + centeredArray.IsEnabledMessage] <= centeredArray.FlutterError[(i8 - 1) + centeredArray.IsEnabledMessage])) {
                i2 = centeredArray.FlutterError[(i8 - 1) + centeredArray.IsEnabledMessage];
                i3 = i2 + 1;
            } else {
                i2 = centeredArray.FlutterError[i8 + 1 + centeredArray.IsEnabledMessage];
                i3 = i2;
            }
            int i9 = (range2.IsEnabledMessage + (i3 - range2.FlutterError)) - i8;
            int i10 = (i == 0 || i3 != i2) ? i9 : i9 - 1;
            while (i3 < range2.ColorUtils && i9 < range2.IsEnabledMessageCompanion) {
                if (!callback.areItemsTheSame(i3, i9)) {
                    break;
                }
                i3++;
                i9++;
            }
            centeredArray.FlutterError[centeredArray.IsEnabledMessage + i8] = i3;
            if (z && (i4 = (i5 - i6) - i8) >= i7 + 1 && i4 <= i - 1 && centeredArray2.FlutterError[i4 + centeredArray2.IsEnabledMessage] <= i3) {
                Snake snake = new Snake();
                snake.FlutterError = i2;
                snake.IsEnabledMessage = i10;
                snake.ColorUtils = i3;
                snake.IsEnabledMessageCompanion = i9;
                snake.ColorUtilsCompanion = false;
                return snake;
            }
            i8 += 2;
            range2 = range;
        }
        return null;
    }

    private static Snake ColorUtilsCompanion(Range range, Callback callback, CenteredArray centeredArray, CenteredArray centeredArray2) {
        if (range.ColorUtils - range.FlutterError <= 0 || range.IsEnabledMessageCompanion - range.IsEnabledMessage <= 0) {
            return null;
        }
        int i = (((range.ColorUtils - range.FlutterError) + (range.IsEnabledMessageCompanion - range.IsEnabledMessage)) + 1) / 2;
        centeredArray.FlutterError[centeredArray.IsEnabledMessage + 1] = range.FlutterError;
        centeredArray2.FlutterError[centeredArray2.IsEnabledMessage + 1] = range.ColorUtils;
        for (int i2 = 0; i2 < i; i2++) {
            Snake snakeIsEnabledMessage = IsEnabledMessage(range, callback, centeredArray, centeredArray2, i2);
            if (snakeIsEnabledMessage != null) {
                return snakeIsEnabledMessage;
            }
            Snake snakeColorUtilsCompanion = ColorUtilsCompanion(range, callback, centeredArray, centeredArray2, i2);
            if (snakeColorUtilsCompanion != null) {
                return snakeColorUtilsCompanion;
            }
        }
        return null;
    }
}
