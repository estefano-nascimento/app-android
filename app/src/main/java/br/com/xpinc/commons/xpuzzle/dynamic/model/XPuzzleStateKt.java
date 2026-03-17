package br.com.xpinc.commons.xpuzzle.dynamic.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleState;", "Lcom/xpinc/soma/view/StateComponent$State;", "FlutterError", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleState;)Lcom/xpinc/soma/view/StateComponent$State;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class XPuzzleStateKt {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c A[PHI: r4
      0x002c: PHI (r4v3 int) = (r4v2 int), (r4v11 int) binds: [B:8:0x002a, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.xpinc.soma.view.StateComponent.State FlutterError(br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt.IsEnabledMessage
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            if (r1 == 0) goto L1f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            int[] r1 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r1[r4]
            if (r4 == r2) goto L57
            goto L2c
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            int[] r1 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r1[r4]
            if (r4 == r2) goto L57
        L2c:
            if (r4 == r0) goto L57
            int r1 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt.IsEnabledMessageCompanion
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 3
            if (r1 != 0) goto L3d
            if (r4 == r2) goto L54
            goto L3f
        L3d:
            if (r4 == r2) goto L54
        L3f:
            r1 = 4
            if (r4 != r1) goto L4e
            com.xpinc.soma.view.StateComponent$State r4 = com.xpinc.soma.view.StateComponent.State.ColorUtils
            int r1 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt.IsEnabledMessageCompanion
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            goto L59
        L4e:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L54:
            com.xpinc.soma.view.StateComponent$State r4 = com.xpinc.soma.view.StateComponent.State.WakelockPlusApi
            goto L59
        L57:
            com.xpinc.soma.view.StateComponent$State r4 = com.xpinc.soma.view.StateComponent.State.ColorUtilsCompanion
        L59:
            int r1 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt.IsEnabledMessageCompanion
            int r1 = r1 + 103
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L65
            return r4
        L65:
            r4 = 0
            r4.hashCode()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt.FlutterError(br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState):com.xpinc.soma.view.StateComponent$State");
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[XPuzzleState.values().length];
            try {
                iArr[XPuzzleState.SUCCESS.ordinal()] = 1;
                int i = ColorUtilsCompanion + 75;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XPuzzleState.STATIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[XPuzzleState.LOADING.ordinal()] = 3;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[XPuzzleState.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 117;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }
}
