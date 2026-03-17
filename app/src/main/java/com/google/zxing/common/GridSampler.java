package com.google.zxing.common;

import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes10.dex */
public abstract class GridSampler {
    private static GridSampler gridSampler = new DefaultGridSampler();

    public abstract BitMatrix sampleGrid(BitMatrix bitMatrix, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) throws NotFoundException;

    public abstract BitMatrix sampleGrid(BitMatrix bitMatrix, int i, int i2, PerspectiveTransform perspectiveTransform) throws NotFoundException;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected static void checkAndNudgePoints(com.google.zxing.common.BitMatrix r10, float[] r11) throws com.google.zxing.NotFoundException {
        /*
            int r0 = r10.getWidth()
            int r10 = r10.getHeight()
            int r1 = r11.length
            r2 = 1
            r3 = 0
            r5 = r2
            r4 = r3
        Ld:
            int r6 = r1 + (-1)
            r7 = 0
            r8 = -1
            if (r4 >= r6) goto L49
            if (r5 == 0) goto L49
            r5 = r11[r4]
            int r5 = (int) r5
            int r6 = r4 + 1
            r9 = r11[r6]
            int r9 = (int) r9
            if (r5 < r8) goto L44
            if (r5 > r0) goto L44
            if (r9 < r8) goto L44
            if (r9 > r10) goto L44
            if (r5 != r8) goto L2a
            r11[r4] = r7
            goto L31
        L2a:
            if (r5 != r0) goto L33
            int r5 = r0 + (-1)
            float r5 = (float) r5
            r11[r4] = r5
        L31:
            r5 = r2
            goto L34
        L33:
            r5 = r3
        L34:
            if (r9 != r8) goto L39
            r11[r6] = r7
            goto L40
        L39:
            if (r9 != r10) goto L41
            int r5 = r10 + (-1)
            float r5 = (float) r5
            r11[r6] = r5
        L40:
            r5 = r2
        L41:
            int r4 = r4 + 2
            goto Ld
        L44:
            com.google.zxing.NotFoundException r10 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r10
        L49:
            int r1 = r11.length
            int r1 = r1 + (-2)
            r4 = r2
        L4d:
            if (r1 < 0) goto L85
            if (r4 == 0) goto L85
            r4 = r11[r1]
            int r4 = (int) r4
            int r5 = r1 + 1
            r6 = r11[r5]
            int r6 = (int) r6
            if (r4 < r8) goto L80
            if (r4 > r0) goto L80
            if (r6 < r8) goto L80
            if (r6 > r10) goto L80
            if (r4 != r8) goto L66
            r11[r1] = r7
            goto L6d
        L66:
            if (r4 != r0) goto L6f
            int r4 = r0 + (-1)
            float r4 = (float) r4
            r11[r1] = r4
        L6d:
            r4 = r2
            goto L70
        L6f:
            r4 = r3
        L70:
            if (r6 != r8) goto L75
            r11[r5] = r7
            goto L7c
        L75:
            if (r6 != r10) goto L7d
            int r4 = r10 + (-1)
            float r4 = (float) r4
            r11[r5] = r4
        L7c:
            r4 = r2
        L7d:
            int r1 = r1 + (-2)
            goto L4d
        L80:
            com.google.zxing.NotFoundException r10 = com.google.zxing.NotFoundException.getNotFoundInstance()
            throw r10
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.common.GridSampler.checkAndNudgePoints(com.google.zxing.common.BitMatrix, float[]):void");
    }

    public static void setGridSampler(GridSampler gridSampler2) {
        gridSampler = gridSampler2;
    }

    public static GridSampler getInstance() {
        return gridSampler;
    }
}
