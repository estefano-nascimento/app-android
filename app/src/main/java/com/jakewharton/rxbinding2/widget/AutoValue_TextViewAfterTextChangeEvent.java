package com.jakewharton.rxbinding2.widget;

import android.text.Editable;
import android.widget.TextView;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes10.dex */
final class AutoValue_TextViewAfterTextChangeEvent extends TextViewAfterTextChangeEvent {
    private static final byte[] $$d = {75, -15, 104, -30, Ascii.VT, -3, -64, 59, -10, 9, -7, 17, -16, -8, 16, 1, -6, -2, ByteSourceJsonBootstrapper.UTF8_BOM_3, 67, 5, -23, 6, 4, -11, 4, 4, -8, -54, -5, 72, -15, -6, 2, -3, Ascii.SO, -71, 37, 16, Ascii.DC2, -5, -31, Ascii.DC2, -5, 17, -55, 36, Ascii.CR, -16, Ascii.FF, -31, 16, Ascii.DC2, -5, -50, 36, -8, Ascii.FF, -8, -3, -33, 48, -18, 8, 5};
    private static final int $$e = 144;
    private final TextView ColorUtils;
    private final Editable IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 2
            int r0 = r7 + 62
            int r6 = r6 * 4
            int r6 = r6 + 99
            int r8 = r8 * 3
            int r8 = 3 - r8
            byte[] r1 = com.jakewharton.rxbinding2.widget.AutoValue_TextViewAfterTextChangeEvent.$$d
            byte[] r0 = new byte[r0]
            int r7 = r7 + 61
            r2 = 0
            if (r1 != 0) goto L18
            r3 = r8
            r4 = r2
            goto L30
        L18:
            r3 = r2
        L19:
            int r8 = r8 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L2a
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L2a:
            r3 = r1[r8]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r5
        L30:
            int r8 = r8 + r6
            int r6 = r8 + 1
            r8 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jakewharton.rxbinding2.widget.AutoValue_TextViewAfterTextChangeEvent.a(short, int, byte, java.lang.Object[]):void");
    }

    AutoValue_TextViewAfterTextChangeEvent(TextView textView, Editable editable) {
        if (textView == null) {
            throw new NullPointerException("Null view");
        }
        this.ColorUtils = textView;
        this.IsEnabledMessageCompanion = editable;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextViewAfterTextChangeEvent{view=");
        sb.append(this.ColorUtils);
        sb.append(", editable=");
        sb.append((Object) this.IsEnabledMessageCompanion);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        byte b = (byte) ($$d[15] - 1);
        byte b2 = b;
        Object[] objArr = new Object[1];
        a(b, b2, b2, objArr);
        if (!Class.forName((String) objArr[0]).isInstance(obj)) {
            return false;
        }
        TextViewAfterTextChangeEvent textViewAfterTextChangeEvent = (TextViewAfterTextChangeEvent) obj;
        if (this.ColorUtils.equals(textViewAfterTextChangeEvent.ColorUtilsCompanion())) {
            Editable editable = this.IsEnabledMessageCompanion;
            if (editable == null) {
                if (textViewAfterTextChangeEvent.IsEnabledMessage() == null) {
                    return true;
                }
            } else if (editable.equals(textViewAfterTextChangeEvent.IsEnabledMessage())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtils.hashCode();
        Editable editable = this.IsEnabledMessageCompanion;
        return ((iHashCode ^ 1000003) * 1000003) ^ (editable == null ? 0 : editable.hashCode());
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewAfterTextChangeEvent
    public final TextView ColorUtilsCompanion() {
        return this.ColorUtils;
    }

    @Override // com.jakewharton.rxbinding2.widget.TextViewAfterTextChangeEvent
    public final Editable IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
