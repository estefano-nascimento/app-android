package androidx.customview.widget;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
class FocusStrategy {

    public interface BoundsAdapter<T> {
        void IsEnabledMessageCompanion(T t, Rect rect);
    }

    public interface CollectionAdapter<T, V> {
        int ColorUtilsCompanion(T t);

        V IsEnabledMessageCompanion(T t, int i);
    }

    public static <L, T> T FlutterError(L l, CollectionAdapter<L, T> collectionAdapter, BoundsAdapter<T> boundsAdapter, T t, int i, boolean z) {
        int iColorUtilsCompanion = collectionAdapter.ColorUtilsCompanion(l);
        ArrayList arrayList = new ArrayList(iColorUtilsCompanion);
        for (int i2 = 0; i2 < iColorUtilsCompanion; i2++) {
            arrayList.add(collectionAdapter.IsEnabledMessageCompanion(l, i2));
        }
        Collections.sort(arrayList, new SequentialComparator(z, boundsAdapter));
        if (i != 1) {
            if (i != 2) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
            }
            int size = arrayList.size();
            int iLastIndexOf = (t != null ? arrayList.lastIndexOf(t) : -1) + 1;
            if (iLastIndexOf < size) {
                return (T) arrayList.get(iLastIndexOf);
            }
            return null;
        }
        int size2 = arrayList.size();
        if (t != null) {
            size2 = arrayList.indexOf(t);
        }
        int i3 = size2 - 1;
        if (i3 >= 0) {
            return (T) arrayList.get(i3);
        }
        return null;
    }

    static class SequentialComparator<T> implements Comparator<T> {
        private final BoundsAdapter<T> FlutterError;
        private final boolean IsEnabledMessage;
        private final Rect IsEnabledMessageCompanion = new Rect();
        private final Rect ColorUtilsCompanion = new Rect();

        SequentialComparator(boolean z, BoundsAdapter<T> boundsAdapter) {
            this.IsEnabledMessage = z;
            this.FlutterError = boundsAdapter;
        }

        @Override // java.util.Comparator
        public int compare(T t, T t2) {
            Rect rect = this.IsEnabledMessageCompanion;
            Rect rect2 = this.ColorUtilsCompanion;
            this.FlutterError.IsEnabledMessageCompanion(t, rect);
            this.FlutterError.IsEnabledMessageCompanion(t2, rect2);
            if (rect.top < rect2.top) {
                return -1;
            }
            if (rect.top > rect2.top) {
                return 1;
            }
            if (rect.left < rect2.left) {
                return this.IsEnabledMessage ? 1 : -1;
            }
            if (rect.left > rect2.left) {
                return !this.IsEnabledMessage ? 1 : -1;
            }
            if (rect.bottom < rect2.bottom) {
                return -1;
            }
            if (rect.bottom > rect2.bottom) {
                return 1;
            }
            if (rect.right < rect2.right) {
                return this.IsEnabledMessage ? 1 : -1;
            }
            if (rect.right > rect2.right) {
                return !this.IsEnabledMessage ? 1 : -1;
            }
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <L, T> T IsEnabledMessage(L r17, androidx.customview.widget.FocusStrategy.CollectionAdapter<L, T> r18, androidx.customview.widget.FocusStrategy.BoundsAdapter<T> r19, T r20, android.graphics.Rect r21, int r22) {
        /*
            r0 = r17
            r1 = r18
            r2 = r21
            r3 = r22
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>(r2)
            r5 = 17
            r6 = 0
            if (r3 == r5) goto L46
            r5 = 33
            if (r3 == r5) goto L3c
            r5 = 66
            if (r3 == r5) goto L31
            r5 = 130(0x82, float:1.82E-43)
            if (r3 != r5) goto L29
            int r5 = r21.height()
            int r5 = r5 + 1
            int r5 = -r5
            r4.offset(r6, r5)
            goto L4f
        L29:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r0.<init>(r1)
            throw r0
        L31:
            int r5 = r21.width()
            int r5 = r5 + 1
            int r5 = -r5
            r4.offset(r5, r6)
            goto L4f
        L3c:
            int r5 = r21.height()
            int r5 = r5 + 1
            r4.offset(r6, r5)
            goto L4f
        L46:
            int r5 = r21.width()
            int r5 = r5 + 1
            r4.offset(r5, r6)
        L4f:
            int r5 = r1.ColorUtilsCompanion(r0)
            android.graphics.Rect r7 = new android.graphics.Rect
            r7.<init>()
            r8 = 0
            r9 = r6
        L5a:
            if (r9 >= r5) goto Lb2
            java.lang.Object r10 = r1.IsEnabledMessageCompanion(r0, r9)
            r11 = r20
            r12 = r19
            if (r10 == r11) goto Laf
            r12.IsEnabledMessageCompanion(r10, r7)
            boolean r13 = ColorUtils(r2, r7, r3)
            if (r13 != 0) goto L70
            goto Laf
        L70:
            boolean r13 = ColorUtils(r2, r4, r3)
            if (r13 != 0) goto L77
            goto Lab
        L77:
            boolean r13 = ColorUtilsCompanion(r3, r2, r7, r4)
            if (r13 == 0) goto L7e
            goto Lab
        L7e:
            boolean r13 = ColorUtilsCompanion(r3, r2, r4, r7)
            if (r13 == 0) goto L85
            goto Laf
        L85:
            int r13 = ColorUtilsCompanion(r3, r2, r7)
            int r13 = java.lang.Math.max(r6, r13)
            int r14 = IsEnabledMessage(r3, r2, r7)
            int r15 = r13 * 13
            int r15 = r15 * r13
            int r14 = r14 * r14
            int r15 = r15 + r14
            int r13 = ColorUtilsCompanion(r3, r2, r4)
            int r13 = java.lang.Math.max(r6, r13)
            int r14 = IsEnabledMessage(r3, r2, r4)
            int r16 = r13 * 13
            int r16 = r16 * r13
            int r14 = r14 * r14
            int r13 = r16 + r14
            if (r15 >= r13) goto Laf
        Lab:
            r4.set(r7)
            r8 = r10
        Laf:
            int r9 = r9 + 1
            goto L5a
        Lb2:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.IsEnabledMessage(java.lang.Object, androidx.customview.widget.FocusStrategy$CollectionAdapter, androidx.customview.widget.FocusStrategy$BoundsAdapter, java.lang.Object, android.graphics.Rect, int):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean ColorUtilsCompanion(int r9, android.graphics.Rect r10, android.graphics.Rect r11, android.graphics.Rect r12) {
        /*
            boolean r0 = FlutterError(r9, r10, r11)
            boolean r1 = FlutterError(r9, r10, r12)
            r2 = 0
            if (r1 != 0) goto L78
            if (r0 == 0) goto L78
            java.lang.String r0 = "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."
            r1 = 130(0x82, float:1.82E-43)
            r3 = 33
            r4 = 66
            r5 = 17
            r6 = 1
            if (r9 == r5) goto L3b
            if (r9 == r3) goto L34
            if (r9 == r4) goto L2d
            if (r9 != r1) goto L27
            int r7 = r10.bottom
            int r8 = r12.top
            if (r7 <= r8) goto L41
            goto L77
        L27:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r0)
            throw r9
        L2d:
            int r7 = r10.right
            int r8 = r12.left
            if (r7 > r8) goto L77
            goto L41
        L34:
            int r7 = r10.top
            int r8 = r12.bottom
            if (r7 < r8) goto L77
            goto L41
        L3b:
            int r7 = r10.left
            int r8 = r12.right
            if (r7 < r8) goto L77
        L41:
            if (r9 == r5) goto L77
            if (r9 == r4) goto L77
            int r11 = ColorUtilsCompanion(r9, r10, r11)
            int r11 = java.lang.Math.max(r2, r11)
            if (r9 == r5) goto L6a
            if (r9 == r3) goto L65
            if (r9 == r4) goto L60
            if (r9 != r1) goto L5a
            int r9 = r12.bottom
            int r10 = r10.bottom
            goto L6e
        L5a:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r0)
            throw r9
        L60:
            int r9 = r12.right
            int r10 = r10.right
            goto L6e
        L65:
            int r9 = r10.top
            int r10 = r12.top
            goto L6e
        L6a:
            int r9 = r10.left
            int r10 = r12.left
        L6e:
            int r9 = r9 - r10
            int r9 = java.lang.Math.max(r6, r9)
            if (r11 >= r9) goto L76
            r2 = r6
        L76:
            return r2
        L77:
            return r6
        L78:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.FocusStrategy.ColorUtilsCompanion(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect):boolean");
    }

    private static boolean ColorUtils(Rect rect, Rect rect2, int i) {
        if (i == 17) {
            return (rect.right > rect2.right || rect.left >= rect2.right) && rect.left > rect2.left;
        }
        if (i == 33) {
            return (rect.bottom > rect2.bottom || rect.top >= rect2.bottom) && rect.top > rect2.top;
        }
        if (i == 66) {
            return (rect.left < rect2.left || rect.right <= rect2.left) && rect.right < rect2.right;
        }
        if (i == 130) {
            return (rect.top < rect2.top || rect.bottom <= rect2.top) && rect.bottom < rect2.bottom;
        }
        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
    }

    private static boolean FlutterError(int i, Rect rect, Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    private static int ColorUtilsCompanion(int i, Rect rect, Rect rect2) {
        int i2;
        int i3;
        if (i == 17) {
            i2 = rect.left;
            i3 = rect2.right;
        } else if (i == 33) {
            i2 = rect.top;
            i3 = rect2.bottom;
        } else if (i == 66) {
            i2 = rect2.left;
            i3 = rect.right;
        } else if (i == 130) {
            i2 = rect2.top;
            i3 = rect.bottom;
        } else {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        return i2 - i3;
    }

    private static int IsEnabledMessage(int i, Rect rect, Rect rect2) {
        if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }

    private FocusStrategy() {
    }
}
