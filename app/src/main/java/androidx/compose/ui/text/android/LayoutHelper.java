package androidx.compose.ui.text.android;

import android.text.Layout;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u000f¢\u0006\u0004\b\n\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0013R\u0014\u0010\u0011\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u0016R\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001aR\u0011\u0010\n\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 "}, d2 = {"Landroidx/compose/ui/text/android/LayoutHelper;", "", "Landroid/text/Layout;", "p0", "<init>", "(Landroid/text/Layout;)V", "", "", "p1", "", "IsEnabledMessage", "(IZ)F", "p2", "IsEnabledMessageCompanion", "(IZZ)F", "", "(C)Z", "FlutterError", "(I)Z", "(II)I", "", "[Z", "Landroid/text/Layout;", "ColorUtilsCompanion", "", "Ljava/text/Bidi;", "Ljava/util/List;", "I", "", "ColorUtils", "", "Messages_gKt", "[C", "ToggleMessageCompanion", "BidiRun"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LayoutHelper {
    private final List<Integer> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;
    private final boolean[] FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Layout ColorUtilsCompanion;
    private final List<Bidi> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private char[] ToggleMessageCompanion;

    public LayoutHelper(Layout layout) {
        this.ColorUtilsCompanion = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iIndexOf$default = StringsKt.indexOf$default(this.ColorUtilsCompanion.getText(), '\n', length, false, 4, (Object) null);
            length = iIndexOf$default < 0 ? this.ColorUtilsCompanion.getText().length() : iIndexOf$default + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.ColorUtilsCompanion.getText().length());
        this.ColorUtils = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        this.IsEnabledMessageCompanion = arrayList2;
        this.FlutterError = new boolean[this.ColorUtils.size()];
        this.IsEnabledMessage = this.ColorUtils.size();
    }

    private boolean FlutterError(int p0) {
        return this.ColorUtilsCompanion.getParagraphDirection(this.ColorUtilsCompanion.getLineForOffset(p0 == 0 ? 0 : this.ColorUtils.get(p0 - 1).intValue())) == -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float IsEnabledMessageCompanion(int r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instruction units count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.android.LayoutHelper.IsEnabledMessageCompanion(int, boolean, boolean):float");
    }

    private final float IsEnabledMessage(int p0, boolean p1) {
        int iCoerceAtMost = RangesKt.coerceAtMost(p0, this.ColorUtilsCompanion.getLineEnd(this.ColorUtilsCompanion.getLineForOffset(p0)));
        if (p1) {
            return this.ColorUtilsCompanion.getPrimaryHorizontal(iCoerceAtMost);
        }
        return this.ColorUtilsCompanion.getSecondaryHorizontal(iCoerceAtMost);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\fR\u001a\u0010\u0012\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\f"}, d2 = {"Landroidx/compose/ui/text/android/LayoutHelper$BidiRun;", "", "", "p0", "p1", "", "p2", "<init>", "(IIZ)V", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Z", "()Z", "IsEnabledMessage", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final /* data */ class BidiRun {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final boolean IsEnabledMessageCompanion;
        private final int FlutterError;
        private final int IsEnabledMessage;

        public BidiRun(int i, int i2, boolean z) {
            this.IsEnabledMessage = i;
            this.FlutterError = i2;
            this.IsEnabledMessageCompanion = z;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BidiRun(IsEnabledMessage=");
            sb.append(this.IsEnabledMessage);
            sb.append(", FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(')');
            return sb.toString();
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final boolean getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        public final int hashCode() {
            return (((this.IsEnabledMessage * 31) + this.FlutterError) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final int getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final int getFlutterError() {
            return this.FlutterError;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof BidiRun)) {
                return false;
            }
            BidiRun bidiRun = (BidiRun) p0;
            return this.IsEnabledMessage == bidiRun.IsEnabledMessage && this.FlutterError == bidiRun.FlutterError && this.IsEnabledMessageCompanion == bidiRun.IsEnabledMessageCompanion;
        }
    }

    public final int IsEnabledMessage(int p0, int p1) {
        while (p0 > p1 && IsEnabledMessage(this.ColorUtilsCompanion.getText().charAt(p0 - 1))) {
            p0--;
        }
        return p0;
    }

    private static boolean IsEnabledMessage(char p0) {
        return p0 == ' ' || p0 == '\n' || p0 == 5760 || (Intrinsics.compare((int) p0, 8192) >= 0 && Intrinsics.compare((int) p0, 8202) <= 0 && p0 != 8199) || p0 == 8287 || p0 == 12288;
    }
}
