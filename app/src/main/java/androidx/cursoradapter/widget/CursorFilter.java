package androidx.cursoradapter.widget;

import android.database.Cursor;
import android.widget.Filter;

/* JADX INFO: loaded from: classes6.dex */
class CursorFilter extends Filter {
    CursorFilterClient IsEnabledMessage;

    interface CursorFilterClient {
        Cursor ColorUtilsCompanion();

        void ColorUtilsCompanion(Cursor cursor);

        Cursor FlutterError(CharSequence charSequence);

        CharSequence IsEnabledMessage(Cursor cursor);
    }

    CursorFilter(CursorFilterClient cursorFilterClient) {
        this.IsEnabledMessage = cursorFilterClient;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.IsEnabledMessage.IsEnabledMessage((Cursor) obj);
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorFlutterError = this.IsEnabledMessage.FlutterError(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorFlutterError != null) {
            filterResults.count = cursorFlutterError.getCount();
            filterResults.values = cursorFlutterError;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor cursorColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
        if (filterResults.values == null || filterResults.values == cursorColorUtilsCompanion) {
            return;
        }
        this.IsEnabledMessage.ColorUtilsCompanion((Cursor) filterResults.values);
    }
}
