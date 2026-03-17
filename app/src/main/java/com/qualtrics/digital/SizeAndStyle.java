package com.qualtrics.digital;

/* JADX INFO: loaded from: classes10.dex */
class SizeAndStyle implements Cloneable {
    String BackgroundScreen;
    int BorderRadius;
    String ContentSpacing;
    String DropShadow;
    String InterceptColor;

    SizeAndStyle() {
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public SizeAndStyle m1248clone() {
        try {
            return (SizeAndStyle) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    int getContentSpacing() {
        String str = this.ContentSpacing;
        if (str == null) {
            return 7;
        }
        str.hashCode();
        if (str.equals("compact")) {
            return 3;
        }
        return !str.equals("spacious") ? 10 : 15;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    float getDropShadow() {
        /*
            r6 = this;
            java.lang.String r0 = r6.DropShadow
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            r0.hashCode()
            int r2 = r0.hashCode()
            r3 = -618857213(0xffffffffdb1cfd03, float:-4.4188286E16)
            r4 = 2
            r5 = 1
            if (r2 == r3) goto L33
            r3 = 99152071(0x5e8f0c7, float:2.1905623E-35)
            if (r2 == r3) goto L29
            r3 = 102970646(0x6233516, float:3.0695894E-35)
            if (r2 == r3) goto L1f
            goto L3d
        L1f:
            java.lang.String r2 = "light"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L3d
            r0 = r4
            goto L3e
        L29:
            java.lang.String r2 = "heavy"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L3d
            r0 = r5
            goto L3e
        L33:
            java.lang.String r2 = "moderate"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L3d
            r0 = 0
            goto L3e
        L3d:
            r0 = -1
        L3e:
            if (r0 == 0) goto L4b
            if (r0 == r5) goto L48
            if (r0 == r4) goto L45
            return r1
        L45:
            r0 = 1090519040(0x41000000, float:8.0)
            return r0
        L48:
            r0 = 1098907648(0x41800000, float:16.0)
            return r0
        L4b:
            r0 = 1094713344(0x41400000, float:12.0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.SizeAndStyle.getDropShadow():float");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    int getShadowBoxColor() {
        /*
            r6 = this;
            java.lang.String r0 = r6.BackgroundScreen
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            r0.hashCode()
            int r2 = r0.hashCode()
            r3 = -1078030475(0xffffffffbfbe8f75, float:-1.488753)
            r4 = 2
            r5 = 1
            if (r2 == r3) goto L33
            r3 = 3075958(0x2eef76, float:4.310335E-39)
            if (r2 == r3) goto L29
            r3 = 102970646(0x6233516, float:3.0695894E-35)
            if (r2 == r3) goto L1f
            goto L3d
        L1f:
            java.lang.String r2 = "light"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L3d
            r0 = r4
            goto L3e
        L29:
            java.lang.String r2 = "dark"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L3d
            r0 = r5
            goto L3e
        L33:
            java.lang.String r2 = "medium"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L3d
            r0 = r1
            goto L3e
        L3d:
            r0 = -1
        L3e:
            if (r0 == 0) goto L53
            if (r0 == r5) goto L4c
            if (r0 == r4) goto L45
            return r1
        L45:
            r0 = 26
            int r0 = android.graphics.Color.argb(r0, r1, r1, r1)
            return r0
        L4c:
            r0 = 153(0x99, float:2.14E-43)
            int r0 = android.graphics.Color.argb(r0, r1, r1, r1)
            return r0
        L53:
            r0 = 64
            int r0 = android.graphics.Color.argb(r0, r1, r1, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.SizeAndStyle.getShadowBoxColor():int");
    }
}
