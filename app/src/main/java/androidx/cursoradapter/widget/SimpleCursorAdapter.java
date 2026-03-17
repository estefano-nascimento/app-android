package androidx.cursoradapter.widget;

import android.database.Cursor;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleCursorAdapter extends ResourceCursorAdapter {
    protected int[] ArtificialStackFrames;
    protected int[] IsEnabledMessage;
    private int WakelockPlusApiCodec;
    private CursorToStringConverter WakelockPlusApiCompanionExternalSyntheticLambda0;
    String[] WakelockPlusApiCompanionExternalSyntheticLambda1;
    private ViewBinder WakelockPlusApiCompanioncodec2;

    public interface CursorToStringConverter {
        CharSequence IsEnabledMessageCompanion();
    }

    public interface ViewBinder {
        boolean IsEnabledMessage();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    @Override // androidx.cursoradapter.widget.CursorAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(android.view.View r9, android.database.Cursor r10) {
        /*
            r8 = this;
            androidx.cursoradapter.widget.SimpleCursorAdapter$ViewBinder r0 = r8.WakelockPlusApiCompanioncodec2
            int[] r1 = r8.ArtificialStackFrames
            int r2 = r1.length
            int[] r3 = r8.IsEnabledMessage
            r4 = 0
        L8:
            if (r4 >= r2) goto L68
            r5 = r1[r4]
            android.view.View r5 = r9.findViewById(r5)
            if (r5 == 0) goto L65
            if (r0 == 0) goto L1c
            r6 = r3[r4]
            boolean r6 = r0.IsEnabledMessage()
            if (r6 != 0) goto L65
        L1c:
            r6 = r3[r4]
            java.lang.String r6 = r10.getString(r6)
            if (r6 != 0) goto L26
            java.lang.String r6 = ""
        L26:
            boolean r7 = r5 instanceof android.widget.TextView
            if (r7 == 0) goto L30
            android.widget.TextView r5 = (android.widget.TextView) r5
            r5.setText(r6)
            goto L65
        L30:
            boolean r7 = r5 instanceof android.widget.ImageView
            if (r7 == 0) goto L46
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            int r7 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.NumberFormatException -> L3e
            r5.setImageResource(r7)     // Catch: java.lang.NumberFormatException -> L3e
            goto L65
        L3e:
            android.net.Uri r6 = android.net.Uri.parse(r6)
            r5.setImageURI(r6)
            goto L65
        L46:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.Class r10 = r5.getClass()
            java.lang.String r10 = r10.getName()
            r9.append(r10)
            java.lang.String r10 = " is not a  view that can be bounds by this SimpleCursorAdapter"
            r9.append(r10)
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L65:
            int r4 = r4 + 1
            goto L8
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.cursoradapter.widget.SimpleCursorAdapter.IsEnabledMessage(android.view.View, android.database.Cursor):void");
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public final CharSequence IsEnabledMessage(Cursor cursor) {
        CursorToStringConverter cursorToStringConverter = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (cursorToStringConverter != null) {
            return cursorToStringConverter.IsEnabledMessageCompanion();
        }
        int i = this.WakelockPlusApiCodec;
        if (i >= 0) {
            return cursor.getString(i);
        }
        return super.IsEnabledMessage(cursor);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    public final Cursor ColorUtils(Cursor cursor) {
        String[] strArr = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (cursor != null) {
            int length = strArr.length;
            int[] iArr = this.IsEnabledMessage;
            if (iArr == null || iArr.length != length) {
                this.IsEnabledMessage = new int[length];
            }
            for (int i = 0; i < length; i++) {
                this.IsEnabledMessage[i] = cursor.getColumnIndexOrThrow(strArr[i]);
            }
        } else {
            this.IsEnabledMessage = null;
        }
        return super.ColorUtils(cursor);
    }
}
